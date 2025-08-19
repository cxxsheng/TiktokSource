package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0nqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454750nqo {
    public final List<InterfaceC1454800nqt> LIZ = new ArrayList();

    public final C1454630nqc LIZ() {
        C1454630nqc c1454630nqcLIZ = C1454590nqY.LIZ();
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            C1454630nqc c1454630nqcExecute = ((InterfaceC1454800nqt) it.next()).execute();
            if (!c1454630nqcExecute.LIZ) {
                c1454630nqcLIZ.LIZ = false;
            }
            if (!c1454630nqcExecute.LIZIZ) {
                c1454630nqcLIZ.LIZIZ = false;
            }
        }
        return c1454630nqcLIZ;
    }
}
