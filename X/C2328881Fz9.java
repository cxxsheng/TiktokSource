package X;

import java.util.ArrayList;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableCell;

/* renamed from: X.1Fz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2328881Fz9 extends AbstractC2329211Fzg {
    @Override // X.InterfaceC2329181Fzd
    public AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
        CharSequence charSequence = ((C2328811Fz2) interfaceC2328661Fyn).LIZ;
        CharSequence charSequenceLIZ = ((C2329091FzU) interfaceC2329231Fzi).LIZ();
        if (charSequenceLIZ != null) {
            StringBuilder sb = (StringBuilder) charSequenceLIZ;
            if (sb.toString().contains("|") && !sb.toString().contains("\n")) {
                C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                List<TableCell.Alignment> listLJIIIIZZ = C2328611Fyi.LJIIIIZZ(charSequence.subSequence(c2328811Fz2.LIZIZ, charSequence.length()));
                if (listLJIIIIZZ != null) {
                    ArrayList arrayList = (ArrayList) listLJIIIIZZ;
                    if (!arrayList.isEmpty()) {
                        List<String> listLJIIIZ = C2328611Fyi.LJIIIZ(charSequenceLIZ);
                        if (arrayList.size() >= ((ArrayList) listLJIIIZ).size()) {
                            C2329111FzW c2329111FzW = new C2329111FzW(new C2328611Fyi(listLJIIIIZZ, listLJIIIZ));
                            c2329111FzW.LIZIZ = c2328811Fz2.LIZIZ;
                            c2329111FzW.LIZLLL = true;
                            return c2329111FzW;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
