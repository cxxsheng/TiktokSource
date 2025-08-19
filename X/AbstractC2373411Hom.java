package X;

/* renamed from: X.1Hom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373411Hom extends AbstractC2373351Hog {
    @Override // X.AbstractC2373351Hog
    public final int LIZIZ() {
        return this.LIZIZ.LIZLLL.LIZLLL();
    }

    @Override // X.AbstractC2373351Hog
    public final String LJI() {
        AbstractC2374091Hps abstractC2374091Hps = this.LIZIZ.LIZLLL;
        abstractC2374091Hps.getClass();
        String str = C2374461HqT.LIZ(this.LIZIZ.LIZ).LIZIZ;
        String strLJII = abstractC2374091Hps.LJII(this);
        String strLJIIIIZZ = abstractC2374091Hps.LJIIIIZZ(this);
        StringBuilder sb = new StringBuilder(100);
        sb.append(str);
        if (strLJII.length() != 0) {
            sb.append(' ');
            sb.append(strLJII);
        }
        if (strLJIIIIZZ.length() != 0) {
            sb.append(" // ");
            sb.append(strLJIIIIZZ);
        }
        return sb.toString();
    }

    @Override // X.AbstractC2373351Hog
    public final void LJIIL(C2373391Hok c2373391Hok) {
        this.LIZIZ.LIZLLL.LJIJJLI(c2373391Hok, this);
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJ(int i) {
        return LJIIJJI(this.LIZLLL.LJIIJ(i));
    }

    public AbstractC2373411Hom(C2373421Hon c2373421Hon, C2373121HoJ c2373121HoJ, C2373401Hol c2373401Hol) {
        super(c2373421Hon, c2373121HoJ, c2373401Hol);
    }
}
