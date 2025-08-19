package X;

/* renamed from: X.0wIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779510wIc {
    public static final C1779510wIc LJ = new C1779510wIc();
    public final int[] LIZ = new int[929];
    public final int[] LIZIZ = new int[929];
    public final C1779460wIX LIZJ;
    public final C1779460wIX LIZLLL;

    public C1779510wIc() {
        int i = 1;
        int i2 = 0;
        do {
            this.LIZ[i2] = i;
            i = (i * 3) % 929;
            i2++;
        } while (i2 < 929);
        int i3 = 0;
        do {
            this.LIZIZ[this.LIZ[i3]] = i3;
            i3++;
        } while (i3 < 928);
        this.LIZJ = new C1779460wIX(this, new int[]{0});
        this.LIZLLL = new C1779460wIX(this, new int[]{1});
    }

    public final int LIZ(int i) {
        if (i != 0) {
            return this.LIZ[(929 - this.LIZIZ[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public final int LIZIZ(int i, int i2) {
        if (i != 0 && i2 != 0) {
            int[] iArr = this.LIZ;
            int[] iArr2 = this.LIZIZ;
            return iArr[(iArr2[i] + iArr2[i2]) % 928];
        }
        return 0;
    }
}
