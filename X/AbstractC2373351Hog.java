package X;

/* renamed from: X.1Hog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373351Hog {
    public int LIZ;
    public final C2373421Hon LIZIZ;
    public final C2373121HoJ LIZJ;
    public final C2373401Hol LIZLLL;

    public abstract String LIZ();

    public abstract int LIZIZ();

    public abstract String LJI();

    public abstract AbstractC2373351Hog LJIIIZ(C2373421Hon c2373421Hon);

    public abstract AbstractC2373351Hog LJIIJ(int i);

    public abstract AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol);

    public abstract void LJIIL(C2373391Hok c2373391Hok);

    public String LIZJ() {
        throw new UnsupportedOperationException("Not supported.");
    }

    public String LIZLLL() {
        throw new UnsupportedOperationException("Not supported.");
    }

    public final int LJ() {
        int i = this.LIZ;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("address not yet known");
    }

    public final String LJFF() {
        int i = this.LIZ;
        if (i != -1) {
            return String.format("%04x", Integer.valueOf(i));
        }
        return C2374501HqX.LJ(System.identityHashCode(this));
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder(100);
        sb.append(LJFF());
        sb.append(' ');
        sb.append(this.LIZJ);
        sb.append(": ");
        sb.append(C2374461HqT.LIZ(this.LIZIZ.LIZ).LIZIZ);
        C2373401Hol c2373401Hol = this.LIZLLL;
        if (c2373401Hol.b.length != 0) {
            z = true;
            sb.append(c2373401Hol.LJFF(" ", null, true));
        } else {
            z = false;
        }
        String strLIZ = LIZ();
        if (strLIZ != null) {
            if (z) {
                sb.append(',');
            }
            sb.append(' ');
            sb.append(strLIZ);
        }
        return sb.toString();
    }

    public AbstractC2373351Hog LJIIIIZZ(C2372981Ho5 c2372981Ho5) {
        C2373401Hol c2373401Hol = this.LIZLLL;
        int length = c2373401Hol.b.length;
        C2373401Hol c2373401Hol2 = new C2373401Hol(length);
        for (int i = 0; i < length; i++) {
            c2373401Hol2.LJ(i, c2372981Ho5.LIZIZ(c2373401Hol.LJI(i)));
        }
        c2373401Hol2.a = false;
        if (!c2373401Hol2.equals(c2373401Hol)) {
            c2373401Hol = c2373401Hol2;
        }
        return LJIIJJI(c2373401Hol);
    }

    public AbstractC2373351Hog(C2373421Hon c2373421Hon, C2373121HoJ c2373121HoJ, C2373401Hol c2373401Hol) {
        if (c2373421Hon != null) {
            if (c2373121HoJ != null) {
                if (c2373401Hol != null) {
                    this.LIZ = -1;
                    this.LIZIZ = c2373421Hon;
                    this.LIZJ = c2373121HoJ;
                    this.LIZLLL = c2373401Hol;
                    return;
                }
                throw new NullPointerException("registers == null");
            }
            throw new NullPointerException("position == null");
        }
        throw new NullPointerException("opcode == null");
    }

    public static C2373441Hop LJII(C2373121HoJ c2373121HoJ, C2372881Hnv c2372881Hnv, C2372881Hnv c2372881Hnv2) {
        boolean z;
        C2373421Hon c2373421Hon;
        boolean z2 = false;
        if (c2372881Hnv.LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (c2372881Hnv.getType().b == 9) {
            z2 = true;
        }
        int i = c2372881Hnv.a;
        if ((c2372881Hnv2.a | i) < 16) {
            if (z2) {
                c2373421Hon = C2374431HqQ.LJIIIZ;
            } else if (z) {
                c2373421Hon = C2374431HqQ.LIZLLL;
            } else {
                c2373421Hon = C2374431HqQ.LJI;
            }
        } else if (i < 256) {
            if (z2) {
                c2373421Hon = C2374431HqQ.LJIIJ;
            } else if (z) {
                c2373421Hon = C2374431HqQ.LJ;
            } else {
                c2373421Hon = C2374431HqQ.LJII;
            }
        } else if (z2) {
            c2373421Hon = C2374431HqQ.LJIIJJI;
        } else if (z) {
            c2373421Hon = C2374431HqQ.LJFF;
        } else {
            c2373421Hon = C2374431HqQ.LJIIIIZZ;
        }
        return new C2373441Hop(c2373421Hon, c2373121HoJ, C2373401Hol.LJIIIIZZ(c2372881Hnv, c2372881Hnv2));
    }
}
