package X;

/* renamed from: X.1Ho5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372981Ho5 extends AbstractC2372991Ho6 {
    public final C2372971Ho4 LIZ;
    public int LIZIZ;

    public C2372981Ho5(int i) {
        this.LIZ = new C2372971Ho4(i);
    }

    public final C2372881Hnv LIZIZ(C2372881Hnv c2372881Hnv) {
        if (c2372881Hnv == null) {
            return null;
        }
        try {
            int iLJ = this.LIZ.LJ(c2372881Hnv.a);
            if (iLJ >= 0) {
                return c2372881Hnv.LJII(iLJ);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        throw new RuntimeException("no mapping specified for register");
    }

    public final void LIZ(int i, int i2) {
        int i3 = this.LIZ.c;
        if (i >= i3) {
            for (int i4 = i - i3; i4 >= 0; i4--) {
                this.LIZ.LIZLLL(-1);
            }
        }
        this.LIZ.LJFF(i, i2);
        int i5 = i2 + 1;
        if (this.LIZIZ < i5) {
            this.LIZIZ = i5;
        }
    }
}
