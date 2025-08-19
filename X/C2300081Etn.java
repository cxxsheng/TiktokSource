package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;

/* renamed from: X.1Etn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300081Etn implements InterfaceC2328761Fyx, InterfaceC2328791Fz0 {
    @Override // X.InterfaceC2328761Fyx
    public final void LIZ(C2300031Eti c2300031Eti) {
        c2300031Eti.LIZ(new AbstractC2329211Fzg() { // from class: X.1Fz8
            @Override // X.InterfaceC2329181Fzd
            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                boolean z;
                TableCell.Alignment alignment;
                C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                CharSequence charSequence = c2328811Fz2.LIZ;
                CharSequence charSequenceLIZ = ((C2329091FzU) interfaceC2329231Fzi).LIZ();
                if (charSequenceLIZ != null) {
                    StringBuilder sb = (StringBuilder) charSequenceLIZ;
                    if (sb.toString().contains("|") && !sb.toString().contains("\n")) {
                        CharSequence charSequenceSubSequence = charSequence.subSequence(c2328811Fz2.LIZIZ, charSequence.length());
                        ArrayList arrayList = new ArrayList();
                        int i = 0;
                        boolean z2 = false;
                        int i2 = 0;
                        while (true) {
                            boolean z3 = true;
                            if (i < charSequenceSubSequence.length()) {
                                char cCharAt = charSequenceSubSequence.charAt(i);
                                if (cCharAt != '\t' && cCharAt != ' ') {
                                    if (cCharAt != '-' && cCharAt != ':') {
                                        if (cCharAt != '|') {
                                            break;
                                        }
                                        i++;
                                        i2++;
                                        if (i2 > 1) {
                                            break;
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
                                        while (i < charSequenceSubSequence.length() && charSequenceSubSequence.charAt(i) == '-') {
                                            i++;
                                            z4 = true;
                                        }
                                        if (!z4) {
                                            break;
                                        }
                                        if (i < charSequenceSubSequence.length() && charSequenceSubSequence.charAt(i) == ':') {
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
                                        } else {
                                            alignment = null;
                                        }
                                        arrayList.add(alignment);
                                        i2 = 0;
                                    }
                                } else {
                                    i++;
                                }
                            } else if (z2 && !arrayList.isEmpty()) {
                                List<String> listLJIIIIZZ = C2328621Fyj.LJIIIIZZ(charSequenceLIZ);
                                if (arrayList.size() >= ((ArrayList) listLJIIIIZZ).size()) {
                                    C2329111FzW c2329111FzW = new C2329111FzW(new AbstractC2328741Fyv(arrayList, listLJIIIIZZ) { // from class: X.1Fyj
                                        public final List<TableCell.Alignment> LIZJ;
                                        public final List<String> LIZLLL;
                                        public final TableBlock LIZ = new TableBlock();
                                        public final List<CharSequence> LIZIZ = new ArrayList();
                                        public boolean LJ = true;

                                        @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                                        public final boolean LIZJ() {
                                            return true;
                                        }

                                        @Override // X.InterfaceC2329071FzS
                                        public final AbstractC2328551Fyc LJ() {
                                            return this.LIZ;
                                        }

                                        @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                                        public final void LJFF(CharSequence charSequence2) {
                                            if (this.LJ) {
                                                this.LJ = false;
                                            } else {
                                                ((ArrayList) this.LIZIZ).add(charSequence2);
                                            }
                                        }

                                        @Override // X.InterfaceC2329071FzS
                                        public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn2) {
                                            C2328811Fz2 c2328811Fz22 = (C2328811Fz2) interfaceC2328661Fyn2;
                                            if (c2328811Fz22.LIZ.toString().contains("|")) {
                                                return C2329171Fzc.LIZ(c2328811Fz22.LIZIZ);
                                            }
                                            return null;
                                        }

                                        public static List<String> LJIIIIZZ(CharSequence charSequence2) {
                                            String strTrim = charSequence2.toString().trim();
                                            if (strTrim.startsWith("|")) {
                                                strTrim = strTrim.substring(1);
                                            }
                                            ArrayList arrayList2 = new ArrayList();
                                            StringBuilder sb2 = new StringBuilder();
                                            int i3 = 0;
                                            while (i3 < strTrim.length()) {
                                                char cCharAt2 = strTrim.charAt(i3);
                                                if (cCharAt2 != '\\') {
                                                    if (cCharAt2 != '|') {
                                                        sb2.append(cCharAt2);
                                                    } else {
                                                        arrayList2.add(sb2.toString());
                                                        sb2.setLength(0);
                                                    }
                                                } else {
                                                    int i4 = i3 + 1;
                                                    if (i4 < strTrim.length() && strTrim.charAt(i4) == '|') {
                                                        sb2.append('|');
                                                        i3 = i4;
                                                    } else {
                                                        sb2.append('\\');
                                                    }
                                                }
                                                i3++;
                                            }
                                            if (sb2.length() > 0) {
                                                arrayList2.add(sb2.toString());
                                            }
                                            return arrayList2;
                                        }

                                        @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                                        public final void LIZIZ(InterfaceC2328651Fym interfaceC2328651Fym) {
                                            String str;
                                            int size = this.LIZLLL.size();
                                            TableHead tableHead = new TableHead();
                                            this.LIZ.appendChild(tableHead);
                                            TableRow tableRow = new TableRow();
                                            tableHead.appendChild(tableRow);
                                            for (int i3 = 0; i3 < size; i3++) {
                                                TableCell tableCellLJII = LJII(this.LIZLLL.get(i3), i3, interfaceC2328651Fym);
                                                tableCellLJII.LIZLLL = true;
                                                tableRow.appendChild(tableCellLJII);
                                            }
                                            Iterator it = ((ArrayList) this.LIZIZ).iterator();
                                            TableBody tableBody = null;
                                            while (it.hasNext()) {
                                                List<String> listLJIIIIZZ2 = LJIIIIZZ((CharSequence) it.next());
                                                TableRow tableRow2 = new TableRow();
                                                for (int i4 = 0; i4 < size; i4++) {
                                                    ArrayList arrayList2 = (ArrayList) listLJIIIIZZ2;
                                                    if (i4 < arrayList2.size()) {
                                                        str = (String) arrayList2.get(i4);
                                                    } else {
                                                        str = "";
                                                    }
                                                    tableRow2.appendChild(LJII(str, i4, interfaceC2328651Fym));
                                                }
                                                if (tableBody == null) {
                                                    tableBody = new TableBody();
                                                    this.LIZ.appendChild(tableBody);
                                                }
                                                tableBody.appendChild(tableRow2);
                                            }
                                        }

                                        {
                                            this.LIZJ = arrayList;
                                            this.LIZLLL = listLJIIIIZZ;
                                        }

                                        public final TableCell LJII(String str, int i3, InterfaceC2328651Fym interfaceC2328651Fym) {
                                            TableCell tableCell = new TableCell();
                                            if (i3 < this.LIZJ.size()) {
                                                tableCell.setAlignment(this.LIZJ.get(i3));
                                            }
                                            interfaceC2328651Fym.LIZ(tableCell, str.trim());
                                            return tableCell;
                                        }
                                    });
                                    c2329111FzW.LIZIZ = c2328811Fz2.LIZIZ;
                                    c2329111FzW.LIZLLL = true;
                                    return c2329111FzW;
                                }
                            }
                        }
                    }
                }
                return null;
            }
        });
    }
}
