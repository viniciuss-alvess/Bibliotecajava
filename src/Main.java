import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> titulo = new ArrayList<>();
        ArrayList<String> autor = new ArrayList<>();
        ArrayList<String> leitor = new ArrayList<>();
        ArrayList<String> ano = new ArrayList<>();
        ArrayList<Integer> codigo = new ArrayList<>();
        HashMap<Integer, Boolean> disponibilidade = new HashMap<>();

        int Atual = 1;
        int opcao = 0;

        while (opcao != 9) {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    """
					Menu Principal:
					1 - Cadastrar novo livro
					2 - Listar todos os livros
					3 - Buscar livro por título
					4 - Realizar empréstimo de livro
					5 - Registrar devolução de livro
					6 - Excluir livro do sistema
					7 - Listar livros emprestados
					8 - Contar livros disponíveis e emprestados
					9 - Sair

					"""));

            int emprestimo;

            switch (opcao){
                case 1:
                    String tituloLivro = JOptionPane.showInputDialog("Informe o título do livro:");
                    titulo.add(tituloLivro);

                    String autorLivro = JOptionPane.showInputDialog("Informe autor do livro:");
                    autor.add(autorLivro);

                    String anoLivro = JOptionPane.showInputDialog("Informe o ano do livro: ");
                    ano.add(anoLivro);

                    int codigoLivro = Atual;
                    codigo.add(codigoLivro);
                    Atual++;

                    leitor.add("");

                    disponibilidade.put(codigoLivro,true);

                    JOptionPane.showMessageDialog(null,
                            "Livro cadastrado com sucesso!\n" + "Nome do Livro: " + tituloLivro + "\n" + "Autor do Livro: "
                                    + autorLivro + "\n" + "Ano do Livro: " + anoLivro + "\n" + "Código do Livro: "
                                    + codigoLivro);

                    break;

                case 2:
                    StringBuilder livros = new StringBuilder("Livros cadastrados:\n");

                    if (titulo.isEmpty()) {
                        livros.append("Nenhum livro cadastrado!");
                    } else {
                        for (int i = 0; i < titulo.size(); i++) {
                            int codStatus = codigo.get(i);
                            String statusLivro = disponibilidade.get(codStatus) ? "Disponível" : "Emprestado";

                            livros.append("Título: ").append(titulo.get(i))
                                    .append(", Autor: ").append(autor.get(i))
                                    .append(", Ano: ").append(ano.get(i))
                                    .append(", Código: ").append(codigo.get(i))
                                    .append(", Status: ").append(statusLivro)
                                    .append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, livros.toString());
                    break;

                case 3:
                    String busca = JOptionPane.showInputDialog("Digite parte do título para buscar:");
                    StringBuilder termo = new StringBuilder();
                    for (int i = 0; i < titulo.size(); i++) {
                        if (titulo.get(i).contains(busca)) {String statusLivro;
                            if (disponibilidade.get(codigo.get(i))) {statusLivro = "Disponível";
                            } else {statusLivro = "Emprestado";
                            }
                            termo.append("Código: ").append(codigo.get(i)).append(", Título: ").append(titulo.get(i)).append(", Autor: ").append(autor.get(i)).append(", Ano: ").append(ano.get(i)).append(", Status: ").append(statusLivro).append("\n");
                        }
                    }
                    if (!termo.toString().equals("")) {
                        JOptionPane.showMessageDialog(null, "Livros encontrados: \n" + termo);
                    } else {
                        JOptionPane.showMessageDialog(null, "Não há nenhum livro com esse termo.");
                    }
                    break;

                case 4:
                    emprestimo = Integer.parseInt(JOptionPane.showInputDialog("Informe o código do livro para emprestar:"));

                    if (disponibilidade.containsKey(emprestimo)) {
                        if (disponibilidade.get(emprestimo)) {
                            String nomeLeitor = JOptionPane.showInputDialog("Qual o nome do leitor do livro: ");
                            int index = codigo.indexOf((emprestimo));
                            leitor.set(index,nomeLeitor);
                            disponibilidade.put(emprestimo, false);
                            JOptionPane.showMessageDialog(null, "Empréstimo realizado!");

                        } else {
                            JOptionPane.showMessageDialog(null, "O Livro atualmente está emprestado!");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Livro não encontrado na nossa biblioteca!");
                    }
                    break;

                case 5:
                    emprestimo = Integer.parseInt(JOptionPane.showInputDialog("Informe o código do livro para devolução:"));
                    if (disponibilidade.containsKey(emprestimo)) {
                        if (disponibilidade.get(emprestimo)) {
                            JOptionPane.showMessageDialog(null, "Livro já está disponível!");
                        } else {
                            disponibilidade.put(emprestimo, true);
                            int indexDevolucao = codigo.indexOf(emprestimo);
                            if (indexDevolucao != -1) {
                                leitor.set(indexDevolucao, "");
                            }
                            JOptionPane.showMessageDialog(null, "Devolução registrada com sucesso!");}
                    } else {JOptionPane.showMessageDialog(null, "Livro não encontrado na nossa biblioteca!");
                    }
                    break;

                case 6:
                    codigoLivro = Integer.parseInt(JOptionPane.showInputDialog("Informe o codigo do livro:"));
                    if(codigo.contains(codigoLivro)){
                        if(disponibilidade.get(codigoLivro)){
                            Object[] opcoes = {"Sim, desejo excluir. ", "Não!", "Cancelar ação."};
                            int resposta = JOptionPane.showInternalOptionDialog(null, "Escolha uma opção:", "Excluir livro?",
                                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opcoes, opcoes[2]);
                            if (resposta == 0){
                                int indice = codigo.indexOf(codigoLivro);
                                titulo.remove(indice);
                                autor.remove(indice);
                                ano.remove(indice);
                                codigo.remove(indice);
                                disponibilidade.remove(codigoLivro);
                                JOptionPane.showMessageDialog(null, "Livro excluido com sucesso!");
                            }else if (resposta == 1){
                                JOptionPane.showMessageDialog(null, "Livro não excluido!");
                            }else if (resposta == 2){
                                JOptionPane.showMessageDialog(null, "Operação cancelada!");
                            }
                        }else{
                            JOptionPane.showMessageDialog(null, "Livro está emprestado e não pode ser excluído!");
                        }
                    }else{
                        JOptionPane.showMessageDialog(null, "Livro não encontrado!");
                    }

                    break;

                case 7:
                    StringBuilder livrosEmprestados = new StringBuilder("Livros Emprestados:\n");
                    if (titulo.isEmpty()){
                        livrosEmprestados.append("Nenhum livro cadastrado!");
                    }else {
                        for (int i = 0; i < titulo.size(); i++) {
                            Integer codStatus = codigo.get(i);
                            String statusLivro = disponibilidade.get(codStatus) ? "Disponível" : "Emprestado";
                            if (!disponibilidade.get(codStatus)) {
                                livrosEmprestados.append("Título: ").append(titulo.get(i))
                                        .append(", Leitor: ").append(leitor.get(i))
                                        .append(", Status: Emprestado\n");
                            }
                        }
                    }
                    JOptionPane.showMessageDialog(null, livrosEmprestados.toString());
                    break;

                case 8:
                    int disponiveis = 0;
                    int emprestados = 0;
                    for (int i = 0; i < titulo.size(); i++) {
                        Integer codStatus = codigo.get(i);
                        if (disponibilidade.get(codStatus)){
                            disponiveis++;
                        }else{
                            emprestados++;
                        }
                    }
                    int total = disponiveis + emprestados;
                    JOptionPane.showMessageDialog(null, "Quantidade de livros disponíveis para emprestimo: " + disponiveis +
                            "\nQuantidade de livros emprestados: " + emprestados +
                            "\nQuantidade total: " + total);
                    break;

                case 9:
                    JOptionPane.showMessageDialog(null , "Obrigado por usar a nossa biblioteca! \n" + " Saindo do sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida! \n" + "Digite novamente. ");

            }
        }
    }
}
