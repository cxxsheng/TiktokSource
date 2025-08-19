package X;

/* renamed from: X.1D3U, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3U {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final boolean LJI;

    public C1D3U(boolean z, boolean z2, long j, boolean z3, long j2, int i) {
        boolean z4;
        if ((i & 1) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? true : z2;
        z3 = (i & 8) != 0 ? true : z3;
        j = (i & 16) != 0 ? 300L : j;
        j2 = (i & 32) != 0 ? 300L : j2;
        this.LIZ = z4;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = false;
    }
}
