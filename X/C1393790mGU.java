package X;

/* renamed from: X.0mGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393790mGU {
    public final boolean LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public int LJFF;
    public final float LJI;
    public int LJII;
    public boolean LJIIIIZZ;

    public C1393790mGU(boolean z, int i, int i2, float f, int i3, float f2, int i4) {
        int i5;
        z = (i4 & 1) != 0 ? false : z;
        if ((i4 & 4) != 0) {
            i5 = 100;
        } else {
            i5 = 0;
        }
        i = (i4 & 16) != 0 ? 100 : i;
        i2 = (i4 & 32) != 0 ? 0 : i2;
        f = (i4 & 64) != 0 ? 0.0f : f;
        i3 = (i4 & 128) != 0 ? 0 : i3;
        f2 = (i4 & 256) != 0 ? 0.0f : f2;
        this.LIZ = z;
        this.LIZIZ = i5;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = f;
        this.LJFF = i3;
        this.LJI = f2;
        this.LJII = 0;
        this.LJIIIIZZ = false;
    }
}
