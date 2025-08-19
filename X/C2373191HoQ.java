package X;

/* renamed from: X.1HoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373191HoQ extends AbstractC2373281HoZ {
    public C2373441Hop[] LJ;

    @Override // X.AbstractC2373351Hog
    public final String LIZ() {
        return null;
    }

    @Override // X.AbstractC2373351Hog
    public final int LIZIZ() {
        LJIILIIL();
        int iLIZIZ = 0;
        for (C2373441Hop c2373441Hop : this.LJ) {
            iLIZIZ += c2373441Hop.LIZIZ();
        }
        return iLIZIZ;
    }

    @Override // X.AbstractC2373351Hog
    public final String LJI() {
        C2373401Hol c2373401Hol = this.LIZLLL;
        int length = c2373401Hol.b.length;
        StringBuilder sb = new StringBuilder(100);
        int iLIZJ = 0;
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881HnvLJI = c2373401Hol.LJI(i);
            C2373441Hop c2373441HopLJII = AbstractC2373351Hog.LJII(C2373121HoJ.LIZLLL, C2372881Hnv.LIZLLL(iLIZJ, c2372881HnvLJI.getType()), c2372881HnvLJI);
            if (i != 0) {
                sb.append('\n');
            }
            sb.append(c2373441HopLJII.LJI());
            iLIZJ += c2372881HnvLJI.LIZJ();
        }
        return sb.toString();
    }

    public final void LJIILIIL() {
        if (this.LJ != null) {
            return;
        }
        C2373401Hol c2373401Hol = this.LIZLLL;
        int length = c2373401Hol.b.length;
        this.LJ = new C2373441Hop[length];
        int iLIZJ = 0;
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881HnvLJI = c2373401Hol.LJI(i);
            this.LJ[i] = AbstractC2373351Hog.LJII(C2373121HoJ.LIZLLL, C2372881Hnv.LIZLLL(iLIZJ, c2372881HnvLJI.getType()), c2372881HnvLJI);
            iLIZJ += c2372881HnvLJI.LIZJ();
        }
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol) {
        return new C2373191HoQ(this.LIZJ, c2373401Hol);
    }

    @Override // X.AbstractC2373351Hog
    public final void LJIIL(C2373391Hok c2373391Hok) {
        LJIILIIL();
        for (C2373441Hop c2373441Hop : this.LJ) {
            c2373441Hop.LJIIL(c2373391Hok);
        }
    }

    public C2373191HoQ(final C2373121HoJ c2373121HoJ, final C2373401Hol c2373401Hol) {
        new AbstractC2373351Hog(c2373121HoJ, c2373401Hol) { // from class: X.1HoZ
            @Override // X.AbstractC2373351Hog
            public final AbstractC2373351Hog LJIIIZ(C2373421Hon c2373421Hon) {
                throw new RuntimeException("unsupported");
            }

            @Override // X.AbstractC2373351Hog
            public final AbstractC2373351Hog LJIIJ(int i) {
                return LJIIJJI(this.LIZLLL.LJIIJ(i));
            }

            {
                C2373421Hon c2373421Hon = C2374431HqQ.LIZIZ;
            }
        };
        if (c2373401Hol.b.length != 0) {
            this.LJ = null;
            return;
        }
        throw new IllegalArgumentException("registers.size() == 0");
    }
}
