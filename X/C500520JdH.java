package X;

/* renamed from: X.0JdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500520JdH {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public C500520JdH(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        int i5 = i3 + i;
        if (i5 == 0) {
            f = 0.0f;
        } else {
            f = i / i5;
        }
        this.LIZ = f;
        int i6 = i4 + i;
        if (i6 == 0) {
            f2 = 0.0f;
        } else {
            f2 = i / i6;
        }
        this.LIZIZ = f2;
        float f3 = f + f2;
        this.LIZJ = f3 >= 1.0E-4f ? ((2 * f) * f2) / f3 : 0.0f;
    }
}
