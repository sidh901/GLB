import java.util.Scanner;

public class SumOfAllNumbers{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        while (n != 0) {
            sum += Math.abs(n % 10);
            n /= 10;
        }

        System.out.println(sum);
    }
}