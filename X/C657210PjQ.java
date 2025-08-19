package X;

/* renamed from: X.0PjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657210PjQ {
    public final float LIZ = C1621630sBy.LJJI();
    public final float LIZIZ = C1621630sBy.LIZJ(15.0f);
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public int LJI;
    public int LJII;
    public float LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public float LJIIL;
    public int LJIILIIL;

    public C657210PjQ() {
        int iLIZJ = C1621630sBy.LIZJ(16.0f);
        int iLIZJ2 = C1621630sBy.LIZJ(56.0f);
        this.LIZJ = iLIZJ2;
        int i = iLIZJ2 - iLIZJ;
        this.LIZLLL = i;
        this.LJ = C1621630sBy.LIZJ(5.0f);
        this.LJFF = i + C1621630sBy.LIZJ(5.0f);
        this.LJI = 58;
        this.LJII = 90;
        this.LJIIIZ = 1180L;
        this.LJIIJ = 4720L;
        this.LJIIJJI = 5900L;
        C1621630sBy.LIZJ(7.0f);
    }

    public final int LIZ(float f, int i) {
        int i2;
        int i3;
        int i4;
        float f2 = f - this.LIZJ;
        if (i >= this.LJII) {
            i4 = this.LJ;
        } else {
            int i5 = this.LJI;
            if (i == i5) {
                i2 = this.LJ;
                i3 = this.LIZLLL;
            } else if (i < i5) {
                i4 = this.LJFF;
            } else {
                i2 = (int) (this.LJIIIIZZ * (r2 - i));
                i3 = this.LJ;
            }
            i4 = i2 + i3;
        }
        return (int) (i4 + f2);
    }
}
