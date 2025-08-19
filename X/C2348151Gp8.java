package X;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.1Gp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2348151Gp8 {
    public final HashSet<C2348151Gp8> LIZ = new HashSet<>(2);
    public int LIZIZ = 0;

    public void LJ() {
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        this.LIZIZ = 1;
        Iterator<C2348151Gp8> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    public final void LIZJ() {
        this.LIZIZ = 0;
        Iterator<C2348151Gp8> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    public final void LIZ(C2348151Gp8 c2348151Gp8) {
        this.LIZ.add(c2348151Gp8);
    }
}
