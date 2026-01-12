abstract class Account {
    protected int accountNumber;
    protected double balance;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public abstract void withdraw(double amount);

    public void deposit(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
class SavingsAccount extends Account {

    private static final double LIMIT = 10000;

    public SavingsAccount(int accNo, double bal) {
        super(accNo, bal);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance && amount <= LIMIT) {
            balance -= amount;
        } else {
            System.out.println("Transaction limit exceeded or insufficient balance");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        SavingsAccount acc = new SavingsAccount(101, 5000);

        acc.deposit(2000);
        acc.withdraw(3000);

        System.out.println("Current Balance: " + acc.getBalance());
    }
}
