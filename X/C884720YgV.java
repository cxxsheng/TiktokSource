package X;

/* renamed from: X.0YgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884720YgV {
    public final int LIZ;
    public final AbstractC1331840keZ LIZIZ;
    public int LIZJ;
    public final C0YWK LJ;
    public int LIZLLL = 1;
    public int LJFF = Integer.MIN_VALUE;

    public final void LIZ(int i, int i2) {
        int i3;
        if (i > this.LJFF) {
            this.LJFF = i;
            if (this.LIZIZ.isShowFooter()) {
                int i4 = this.LIZIZ.a;
                if ((i4 == -1 || i4 == 0) && (i3 = this.LIZJ) > 0 && this.LIZIZ.a != 0 && (i2 - i) - 1 <= i3) {
                    this.LJ.loadMore();
                }
            }
        }
    }

    public C884720YgV(int i, C0YWK c0ywk, AbstractC1331840keZ abstractC1331840keZ) {
        this.LIZ = i;
        this.LIZJ = i;
        this.LJ = c0ywk;
        this.LIZIZ = abstractC1331840keZ;
    }
}
