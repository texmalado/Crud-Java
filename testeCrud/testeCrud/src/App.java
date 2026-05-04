import java.util.Scanner;

public class App {

    public static void exibirNotas(double[] notas){
        System.out.println("--- Notas Cadastradas ---");

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] == -1) {
                System.out.println("Aluno " + (i + 1) + ": vazio");
            } else {
                System.out.println("Aluno " + (i + 1) + ": " + notas[i]);
            }
        }
    }

    public static double calcularMedia(double[] notas) {
        double soma = 0;
        int contador = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] != -1) {
                soma += notas[i];
                contador++;
            }
        }

        return contador > 0 ? soma / contador : 0;
    }

    public static double maiorNota(double[] notas) {
        double maior = -1;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] != -1 && notas[i] > maior) {
                maior = notas[i];
            }
        }

        return maior;
    }

    public static double menorNota(double[] notas) {
        double menor = 11;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] != -1 && notas[i] < menor) {
                menor = notas[i];
            }
        }

        return menor == 11 ? 0 : menor;
    }

    public static int contarAprovados(double[] notas) {
        int aprovados = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] != -1 && notas[i] >= 6) { 
                aprovados++;
            }
        }

        return aprovados;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcao;
        boolean cadastrado = false;
        double[] notas = null;

        do {
            System.out.print("\n=== Sistema de Notas ===\n\n1 - Cadastrar notas\n2 - Exibir notas\n3 - Calcular média\n4 - Maior nota\n5 - Menor nota\n6 - Contar aprovados\n7 - Atualizar nota\n8 - Remover nota\n0 - Sair\n");
            System.out.print("\nEscolha: ");
            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    if (cadastrado == true) {
                        System.out.println("As notas já foram cadastradas!");
                    } else {
                        System.out.println("Quantas notas quer cadastrar?");
                        int tamanho = scanner.nextInt();

                        notas = new double[tamanho];

                        for (int i = 0; i < notas.length; i++) {
                            do {
                                System.out.print("Digite a nota do aluno " + (i + 1) + " (0 a 10): ");

                                if (!scanner.hasNextDouble()) {
                                    System.out.println("Digite apenas números!");
                                    scanner.next();
                                    notas[i] = -1;
                                } else {
                                    notas[i] = scanner.nextDouble();

                                    if (notas[i] < 0 || notas[i] > 10) {
                                        System.out.println("Nota inválida! Digite entre 0 e 10.");
                                    }
                                }
                            } while (notas[i] < 0 || notas[i] > 10);
                        }
                    }
                    cadastrado = true;
                    break;

                case 2:
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        exibirNotas(notas);
                    }
                    break;

                case 3:
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        System.out.printf("Média: %.2f\n", calcularMedia(notas));
                    }
                    break;

                case 4:
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        System.out.printf("Maior nota: %.2f\n", maiorNota(notas));
                    }
                    break;

                case 5:
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        System.out.printf("Menor nota: %.2f\n", menorNota(notas));
                    }
                    break;

                case 6:
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        System.out.printf("Aprovados: %d\n", contarAprovados(notas));
                    }
                    break;

                case 7:
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        exibirNotas(notas);
                        System.out.print("Qual aluno deseja atualizar? ");
                        int pos = scanner.nextInt();

                        if (pos < 1 || pos > notas.length) {
                            System.out.println("Posição inválida!");
                        } else {
                            int i = pos - 1;

                            if (notas[i] == -1) {
                                System.out.println("Posição vazia!");
                            } else {
                                double novaNota;
                                do {
                                    System.out.print("Nova nota: ");
                                    novaNota = scanner.nextDouble();

                                    if (novaNota < 0 || novaNota > 10) {
                                        System.out.println("Nota inválida!");
                                    }

                                } while (novaNota < 0 || novaNota > 10);

                                notas[i] = novaNota;
                            }
                        }
                    }
                    break;

                case 8: 
                    if (!cadastrado) {
                        System.out.println("Cadastre primeiro!");
                    } else {
                        exibirNotas(notas);
                        System.out.print("Qual aluno deseja remover? ");
                        int pos = scanner.nextInt();

                        if (pos < 1 || pos > notas.length) {
                            System.out.println("Posição inválida!");
                        } else {
                            int i = pos - 1;

                            if (notas[i] == -1) {
                                System.out.println("Já está vazio!");
                            } else {
                                notas[i] = -1;
                                System.out.println("Removido com sucesso!");
                            }
                        }
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("Encerrando...");
        scanner.close();
    }
}