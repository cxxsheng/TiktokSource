package X;

/* renamed from: X.1HfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367471HfC {
    public final String LIZ;
    public final String LIZIZ;
    public final double LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final double LJFF;
    public final double LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final double LJIIIZ;
    public final boolean LJIIJ;

    public final int hashCode() {
        int iHashCode = (((((int) ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ)) * 31) + this.LIZLLL) * 31) + this.LJ;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJFF);
        return (((iHashCode * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LJII;
    }

    public C2367471HfC(String str, String str2, double d, int i, int i2, double d2, double d3, int i3, int i4, double d4, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = d;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = d2;
        this.LJI = d3;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = d4;
        this.LJIIJ = z;
    }
}
