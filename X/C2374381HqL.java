package X;

/* renamed from: X.1HqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374381HqL extends AbstractC2374091Hps {
    public static final C2374381HqL LIZ = new C2374381HqL();

    @Override // X.AbstractC2374091Hps
    public final int LIZLLL() {
        return 3;
    }

    @Override // X.AbstractC2374091Hps
    public final String LJII(AbstractC2373351Hog abstractC2373351Hog) {
        return AbstractC2374091Hps.LIZJ(abstractC2373351Hog);
    }

    @Override // X.AbstractC2374091Hps
    public final String LJIIIIZZ(AbstractC2373351Hog abstractC2373351Hog) {
        return AbstractC2374091Hps.LIZ(abstractC2373351Hog);
    }

    @Override // X.AbstractC2374091Hps
    public final boolean LJIIIZ(AbstractC2373351Hog abstractC2373351Hog) {
        if ((abstractC2373351Hog instanceof C2373521Hox) && abstractC2373351Hog.LIZLLL.b.length == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2374091Hps
    public final void LJIJJLI(C2373391Hok c2373391Hok, AbstractC2373351Hog abstractC2373351Hog) {
        int iLJIILIIL = ((C2373521Hox) abstractC2373351Hog).LJIILIIL();
        c2373391Hok.LJIIJJI(AbstractC2374091Hps.LJIILJJIL(0, abstractC2373351Hog));
        c2373391Hok.LJIIJJI((short) iLJIILIIL);
        c2373391Hok.LJIIJJI((short) (iLJIILIIL >> 16));
    }
}
