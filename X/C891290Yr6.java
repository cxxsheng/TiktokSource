package X;

/* renamed from: X.0Yr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891290Yr6 {
    public final int LIZ;
    public final C0YWK LIZIZ;
    public final AbstractC1331840keZ<?> LIZJ;
    public int LIZLLL;
    public int LJ = 1;
    public int LJFF = Integer.MIN_VALUE;

    public final void LIZ(int i, int i2) {
        AbstractC1331840keZ<?> abstractC1331840keZ;
        int i3;
        C0YWK c0ywk;
        if (i > this.LJFF) {
            this.LJFF = i;
            AbstractC1331840keZ<?> abstractC1331840keZ2 = this.LIZJ;
            if (abstractC1331840keZ2 != null && abstractC1331840keZ2.isShowFooter() && (abstractC1331840keZ = this.LIZJ) != null) {
                if ((abstractC1331840keZ.a == -1 || abstractC1331840keZ.a == 0) && (i3 = this.LIZLLL) > 0) {
                    AbstractC1331840keZ<?> abstractC1331840keZ3 = this.LIZJ;
                    if ((abstractC1331840keZ3 != null && abstractC1331840keZ3.a == 0) || (i2 - i) - 1 > i3 || (c0ywk = this.LIZIZ) == null) {
                        return;
                    }
                    c0ywk.loadMore();
                }
            }
        }
    }

    public C891290Yr6(int i, C0YWK c0ywk, AbstractC1331840keZ<?> abstractC1331840keZ) {
        this.LIZ = i;
        this.LIZIZ = c0ywk;
        this.LIZJ = abstractC1331840keZ;
        this.LIZLLL = i;
    }
}
