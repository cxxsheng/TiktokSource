package X;

import io.noties.markwon.ext.tables.TableTitle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;

/* renamed from: X.1Fyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328611Fyi extends AbstractC2328741Fyv {
    public final TableBlock LIZ;
    public final List<CharSequence> LIZIZ;
    public final List<TableCell.Alignment> LIZJ;
    public final List<String> LIZLLL;
    public final TableTitle LJ;
    public final StringBuilder LJFF;
    public boolean LJI;

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJI() {
        this.LJ.setInfo("table");
        this.LJ.setLiteral(this.LJFF.toString());
    }

    @Override // X.InterfaceC2329071FzS
    public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        if (c2328811Fz2.LIZ.toString().contains("|")) {
            return C2329171Fzc.LIZ(c2328811Fz2.LIZIZ);
        }
        return null;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJFF(CharSequence charSequence) {
        if (this.LJI) {
            this.LJI = false;
        } else {
            this.LIZIZ.add(charSequence);
        }
        this.LJFF.append(charSequence);
        this.LJFF.append("\n");
    }

    public static List<TableCell.Alignment> LJIIIIZZ(CharSequence charSequence) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            TableCell.Alignment alignment = null;
            if (i < charSequence.length()) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt != '\t' && cCharAt != ' ') {
                    boolean z3 = true;
                    if (cCharAt != '-' && cCharAt != ':') {
                        if (cCharAt != '|') {
                            return null;
                        }
                        i++;
                        i2++;
                        if (i2 > 1) {
                            return null;
                        }
                        z2 = true;
                    } else {
                        if (i2 == 0 && !arrayList.isEmpty()) {
                            return null;
                        }
                        if (cCharAt == ':') {
                            i++;
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean z4 = false;
                        while (i < charSequence.length() && charSequence.charAt(i) == '-') {
                            i++;
                            z4 = true;
                        }
                        if (!z4) {
                            return null;
                        }
                        if (i < charSequence.length() && charSequence.charAt(i) == ':') {
                            i++;
                        } else {
                            z3 = false;
                        }
                        if (z) {
                            if (z3) {
                                alignment = TableCell.Alignment.CENTER;
                            } else {
                                alignment = TableCell.Alignment.LEFT;
                            }
                        } else if (z3) {
                            alignment = TableCell.Alignment.RIGHT;
                        }
                        arrayList.add(alignment);
                        i2 = 0;
                    }
                } else {
                    i++;
                }
            } else {
                if (!z2) {
                    return null;
                }
                return arrayList;
            }
        }
    }

    public static List<String> LJIIIZ(CharSequence charSequence) {
        String strTrim = charSequence.toString().trim();
        if (strTrim.startsWith("|")) {
            strTrim = strTrim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < strTrim.length()) {
            char cCharAt = strTrim.charAt(i);
            if (cCharAt != '\\') {
                if (cCharAt != '|') {
                    sb.append(cCharAt);
                } else {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
            } else {
                int i2 = i + 1;
                if (i2 < strTrim.length() && strTrim.charAt(i2) == '|') {
                    sb.append('|');
                    i = i2;
                } else {
                    sb.append('\\');
                }
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LIZIZ(InterfaceC2328651Fym interfaceC2328651Fym) {
        String str;
        int size = this.LIZLLL.size();
        this.LIZ.appendChild(this.LJ);
        TableHead tableHead = new TableHead();
        this.LIZ.appendChild(tableHead);
        TableRow tableRow = new TableRow();
        tableHead.appendChild(tableRow);
        for (int i = 0; i < size; i++) {
            TableCell tableCellLJII = LJII(this.LIZLLL.get(i), i, interfaceC2328651Fym);
            tableCellLJII.LIZLLL = true;
            tableRow.appendChild(tableCellLJII);
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        TableBody tableBody = null;
        while (it.hasNext()) {
            List<String> listLJIIIZ = LJIIIZ((CharSequence) it.next());
            TableRow tableRow2 = new TableRow();
            for (int i2 = 0; i2 < size; i2++) {
                ArrayList arrayList = (ArrayList) listLJIIIZ;
                if (i2 < arrayList.size()) {
                    str = (String) arrayList.get(i2);
                } else {
                    str = "";
                }
                tableRow2.appendChild(LJII(str, i2, interfaceC2328651Fym));
            }
            if (tableBody == null) {
                tableBody = new TableBody();
                this.LIZ.appendChild(tableBody);
            }
            tableBody.appendChild(tableRow2);
        }
    }

    public C2328611Fyi(List<TableCell.Alignment> list, List<String> list2) {
        this.LIZ = new TableBlock();
        this.LIZIZ = new ArrayList();
        this.LJ = new TableTitle();
        this.LJFF = new StringBuilder();
        this.LJI = true;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }

    public final TableCell LJII(String str, int i, InterfaceC2328651Fym interfaceC2328651Fym) {
        TableCell tableCell = new TableCell();
        if (i < this.LIZJ.size()) {
            tableCell.setAlignment(this.LIZJ.get(i));
        }
        interfaceC2328651Fym.LIZ(tableCell, str.trim());
        return tableCell;
    }

    public C2328611Fyi(List<TableCell.Alignment> list, List<String> list2, String str) {
        this.LIZ = new TableBlock();
        this.LIZIZ = new ArrayList();
        this.LJ = new TableTitle();
        StringBuilder sb = new StringBuilder();
        this.LJFF = sb;
        this.LJI = true;
        this.LIZJ = list;
        this.LIZLLL = list2;
        sb.append(str);
        sb.append("\n");
    }
}
