package X;

/* renamed from: X.0wJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780050wJU {
    public static final C1780050wJU LJII = new C1780050wJU(4201, 4096, 1);
    public static final C1780050wJU LJIIIIZZ = new C1780050wJU(1033, 1024, 1);
    public static final C1780050wJU LJIIIZ;
    public static final C1780050wJU LJIIJ;
    public static final C1780050wJU LJIIJJI;
    public static final C1780050wJU LJIIL;
    public static final C1780050wJU LJIILIIL;
    public static final C1780050wJU LJIILJJIL;
    public final int[] LIZ;
    public final int[] LIZIZ;
    public final C1780070wJW LIZJ;
    public final C1780070wJW LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.LJFF) + ',' + this.LJ + ')';
    }

    static {
        C1780050wJU c1780050wJU = new C1780050wJU(67, 64, 1);
        LJIIIZ = c1780050wJU;
        LJIIJ = new C1780050wJU(19, 16, 1);
        LJIIJJI = new C1780050wJU(285, 256, 0);
        C1780050wJU c1780050wJU2 = new C1780050wJU(301, 256, 1);
        LJIIL = c1780050wJU2;
        LJIILIIL = c1780050wJU2;
        LJIILJJIL = c1780050wJU;
    }

    public final int LIZIZ(int i) {
        if (i != 0) {
            return this.LIZ[(this.LJ - this.LIZIZ[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public final C1780070wJW LIZ(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.LIZJ;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C1780070wJW(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    public final int LIZJ(int i, int i2) {
        if (i != 0 && i2 != 0) {
            int[] iArr = this.LIZ;
            int[] iArr2 = this.LIZIZ;
            return iArr[(iArr2[i] + iArr2[i2]) % (this.LJ - 1)];
        }
        return 0;
    }

    public C1780050wJU(int i, int i2, int i3) {
        this.LJFF = i;
        this.LJ = i2;
        this.LJI = i3;
        this.LIZ = new int[i2];
        this.LIZIZ = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.LIZ[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.LIZIZ[this.LIZ[i6]] = i6;
        }
        this.LIZJ = new C1780070wJW(this, new int[]{0});
        this.LIZLLL = new C1780070wJW(this, new int[]{1});
    }
}
