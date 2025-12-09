import java.util.*;

public class CalcAdvanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("num1: ");
        double a = sc.nextDouble();
        System.out.print("op(+ - * / % ^ sqrt): ");
        String op = sc.next();
        double b = 0;
        if (!op.equals("sqrt")) {
            System.out.print("num2: ");
            b = sc.nextDouble();
        }

        double r = switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            case "%" -> a % b;
            case "^" -> Math.pow(a, b);
            case "sqrt" -> Math.sqrt(a);
            default -> 0;
        };

        System.out.println("Result: " + r);
    }
}
