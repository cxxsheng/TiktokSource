package X;

/* renamed from: X.08tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2302508tQ {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;

    public final C2302508tQ LIZ() {
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new C2302508tQ(false, 2, false, 30);
                }
                return new C2302508tQ(false, 0, false, 30);
            }
            return new C2302508tQ(false, 0, false, 30);
        }
        return new C2302508tQ(false, 2, false, 30);
    }

    public C2302508tQ(boolean z, int i, boolean z2, int i2) {
        z = (i2 & 2) != 0 ? true : z;
        boolean z3 = (i2 & 4) != 0;
        z2 = (i2 & 16) != 0 ? false : z2;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z3;
        this.LIZLLL = false;
        this.LJ = z2;
    }
}
