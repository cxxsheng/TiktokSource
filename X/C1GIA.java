package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1GIA, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GIA {
    public ArrayList<C1GIA> LIZ = new ArrayList<>();
    public int LIZIZ = Integer.MIN_VALUE;

    public Object LIZLLL(C1GI8 c1gi8) {
        return Boolean.TRUE;
    }

    public void LJFF(int i) {
        this.LIZIZ = Math.max(this.LIZIZ, i);
    }

    public final void LIZ(C1GIA c1gia) {
        Iterator<C1GIA> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next() == c1gia) {
                return;
            }
        }
        this.LIZ.add(c1gia);
    }

    public boolean LIZIZ(C1GI8 c1gi8) {
        if (c1gi8.LIZIZ) {
            int i = this.LIZIZ;
            int i2 = c1gi8.LIZJ;
            if (i <= i2 && i2 != Integer.MIN_VALUE) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void LIZJ(C1GI8 c1gi8) {
        if (LIZIZ(c1gi8)) {
            Iterator<C1GIA> it = this.LIZ.iterator();
            while (it.hasNext()) {
                C1GIA next = it.next();
                next.LJ(c1gi8, this);
                next.LIZJ(c1gi8);
            }
        }
    }

    public void LJ(C1GI8 c1gi8, C1GIA c1gia) {
        c1gi8.LIZ(this).LIZ = true;
    }
}
