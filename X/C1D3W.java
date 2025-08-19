package X;

/* renamed from: X.1D3W, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3W {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C1D3W(boolean z, boolean z2, int i) {
        boolean z3;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? true : z2;
        this.LIZ = z3;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = false;
    }
}
