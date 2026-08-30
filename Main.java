import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double weight, height, tableimc;
        String continuar = "sim";

        while (continuar.equalsIgnoreCase("sim")) {

            System.out.print("Digite seu peso em kg: ");
            try {
                weight = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.next();
                continue;
            }
            if (weight <= 0) {
                System.out.println("Peso inválido");
                continue;
            }

            System.out.print("Digite sua altura em metros: ");
            try {
                height = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.next();
                continue;
            }
            if (height <= 0) {
                System.out.println("Altura inválida");
                continue;
            }

            tableimc = weight / (height * height);

            if (tableimc < 18.5) {
                System.out.println("Abaixo do peso");
            } else if (tableimc <= 24.9) {
                System.out.println("Peso normal");
            } else if (tableimc <= 29.9) {
                System.out.println("Sobrepeso");
            } else {
                System.out.println("Obesidade");
            }

            System.out.printf("Seu IMC é %.2f%n", tableimc);
            try {
                FileWriter arquivo = new FileWriter("historico.txt", true);
                arquivo.write("Peso: " + weight + " | Altura: " + height + " | IMC: " + tableimc + "\n");
                arquivo.close();
            } catch (IOException e) {
                System.out.println("Erro ao salvar histórico: " + e.getMessage());
            }
            System.out.print("Deseja calcular novamente? (sim/não): ");
            continuar = scanner.next();
        }

        scanner.close();
    }
}
