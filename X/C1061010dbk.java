package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.0dbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061010dbk {
    public String LIZ;
    public boolean LIZIZ;
    public final ArrayList<C1061160dbz> LIZJ = new ArrayList<>();
    public Integer LIZLLL;

    public final C1061080dbr LIZIZ() {
        C1061080dbr c1061080dbr = new C1061080dbr();
        c1061080dbr.LIZ = this.LIZ;
        c1061080dbr.LIZIZ = this.LIZIZ;
        c1061080dbr.LIZJ.addAll(this.LIZJ);
        c1061080dbr.LIZLLL = this.LIZLLL;
        return c1061080dbr;
    }

    public final void LIZJ(int i) {
        if (i <= 0) {
            return;
        }
        this.LIZLLL = Integer.valueOf(i);
    }

    public final void LIZ(int i, int i2) {
        if (i > 0 && i2 > 0) {
            ArrayList<C1061160dbz> arrayList = this.LIZJ;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator<C1061160dbz> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZIZ == i2) {
                        return;
                    }
                }
            }
            this.LIZJ.add(new C1061160dbz(i, i2));
        }
    }
}
