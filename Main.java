import java.util.ArrayList;

abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;
    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }
    public String getPlateNumber() { return plateNumber; }
    public int getRentalDays() { return rentalDays; }
    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) throw new IllegalArgumentException("Rental period below one day.");
        this.rentalDays = rentalDays;
    }
    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private double dailyRate = 1500;
    public Car(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }
    @Override
    public double calculateRentalCost() { return getRentalDays() * dailyRate; }
}

class Motorcycle extends RentalVehicle {
    private double dailyRate = 600;
    public Motorcycle(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }
    @Override
    public double calculateRentalCost() {
        double cost = getRentalDays() * dailyRate;
        if (getRentalDays() >= 3) cost = cost * 0.90;
        return cost;
    }
}

class Van extends RentalVehicle {
    private double dailyRate = 2000;
    private double cleaningFee = 500;
    public Van(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }
    @Override
    public double calculateRentalCost() { return (getRentalDays() * dailyRate) + cleaningFee; }
}

class RentalDemo {
    public static void main(String[] args) {
        RentalVehicle[] vehicles = { new Car("CAR1", 3), new Motorcycle("MOTO1", 3), new Van("VAN1", 3) };
        double total = 0;
        for (int i = 0; i < vehicles.length; i++) {
            total += vehicles[i].calculateRentalCost();
        }
        System.out.println("Three days each: Car PHP " + vehicles[0].calculateRentalCost() +
                " | Motorcycle PHP " + vehicles[1].calculateRentalCost() +
                " | Van PHP " + vehicles[2].calculateRentalCost());
        System.out.println("Combined total: PHP " + total);
    }
}

abstract class BankAccount {
    private String accountNumber;
    private double balance;
    public BankAccount(String accountNumber, double balance) {
        if (balance < 0) throw new IllegalArgumentException("Negative opening balance.");
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Positive deposit only.");
        balance += amount;
    }
    protected boolean debit(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNumber, double balance) { super(accountNumber, balance); }
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && getBalance() - amount >= 500) return debit(amount);
        return false;
    }
}

class CheckingAccount extends BankAccount {
    public CheckingAccount(String accountNumber, double balance) { super(accountNumber, balance); }
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && getBalance() >= amount + 20) return debit(amount + 20);
        return false;
    }
}

class BankDemo {
    public static void main(String[] args) {
        BankAccount[] accounts = { new SavingsAccount("S001", 1000), new CheckingAccount("C001", 1000) };
        accounts[0].withdraw(400);
        double s1 = accounts[0].getBalance();
        boolean sOk = accounts[0].withdraw(200);
        double s2 = accounts[0].getBalance();

        accounts[1].withdraw(400);
        double c1 = accounts[1].getBalance();
        accounts[1].withdraw(200);
        double c2 = accounts[1].getBalance();

        System.out.println("Savings: PHP " + s1 + " after the first attempt | PHP " + s2 + " after the second" + (sOk ? "" : " (rejected)"));
        System.out.println("Checking: PHP " + c1 + " after the first attempt | PHP " + c2 + " after the second");
    }
}

abstract class LibraryItem {
    private String itemId, title;
    private int daysOverdue;
    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }
    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public int getDaysOverdue() { return daysOverdue; }
    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) throw new IllegalArgumentException("Negative days.");
        this.daysOverdue = daysOverdue;
    }
    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    public Book(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }
    @Override
    public double calculateLateFee() { return getDaysOverdue() * 5; }
}

class Magazine extends LibraryItem {
    public Magazine(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }
    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * 3;
        if (fee > 30) fee = 30;
        return fee;
    }
}

class DVD extends LibraryItem {
    public DVD(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }
    @Override
    public double calculateLateFee() { return getDaysOverdue() * 10; }
}

class LibraryDemo {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("B101", "Book", 4));
        items.add(new Magazine("M101", "Magazine", 12));
        items.add(new DVD("D101", "DVD", 0));

        double total = 0;
        int count = 0;
        for (int i = 0; i < items.size(); i++) {
            double fee = items.get(i).calculateLateFee();
            total += fee;
            if (fee > 0) count++;
        }
        System.out.println("Book (4 days): PHP " + items.get(0).calculateLateFee() +
                " | Magazine (12 days): PHP " + items.get(1).calculateLateFee() +
                " | DVD (0 days): PHP " + items.get(2).calculateLateFee());
        System.out.println("Total: PHP " + total + " across " + count + " items");
    }
}

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;
    public Product(String name, double unitPrice, int quantity) {
        this.name = name;
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }
    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) throw new IllegalArgumentException("Negative price.");
        this.unitPrice = unitPrice;
    }
    public void setQuantity(int quantity) {
        if (quantity < 1) throw new IllegalArgumentException("Quantity below 1.");
        this.quantity = quantity;
    }
    public double getBaseSubtotal() { return unitPrice * quantity; }
    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) { super(name, unitPrice, quantity); }
    @Override
    public double calculateSubtotal() { return getBaseSubtotal(); }
}

class DiscountedProduct extends Product {
    private double discountPercentage;
    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercentage) {
        super(name, unitPrice, quantity);
        this.discountPercentage = discountPercentage;
    }
    @Override
    public double calculateSubtotal() {
        double base = getBaseSubtotal();
        return base - (base * discountPercentage / 100.0);
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) { super(name, unitPrice, quantity); }
    @Override
    public double calculateSubtotal() {
        int payItems = ((getQuantity() / 3) * 2) + (getQuantity() % 3);
        return payItems * getUnitPrice();
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new RegularProduct("Regular", 100, 2));
        products.add(new DiscountedProduct("Discounted", 200, 3, 10));
        products.add(new BundleProduct("Bundle", 50, 7));

        double grandTotal = 0;
        for (int i = 0; i < products.size(); i++) {
            grandTotal += products.get(i).calculateSubtotal();
        }
        System.out.println("Regular (2 x PHP 100): PHP " + products.get(0).calculateSubtotal() +
                " | Discounted (3 x PHP 200, 10% off): PHP " + products.get(1).calculateSubtotal());
        System.out.println("Bundle (7 x PHP 50): PHP " + products.get(2).calculateSubtotal() +
                " | Grand total: PHP " + grandTotal);
    }
}

abstract class UtilityAccount {
    private String accountNumber, accountHolder;
    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kWhUsage;
    public ElectricityAccount(String accountNumber, String accountHolder, double kWhUsage) {

