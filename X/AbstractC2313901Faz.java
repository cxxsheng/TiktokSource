package X;

/* renamed from: X.1Faz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2313901Faz extends AbstractC2313591FaU {
    public boolean LJIIIZ() {
        return false;
    }

    @Override // X.AbstractC2313591FaU
    public final long LJII() {
        C426950Ghu c426950Ghu = new C426950Ghu(C751650TTs.LIZIZ(), C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ());
        if (LIZIZ().exists()) {
            C761360Tn1 c761360Tn1 = new C761360Tn1();
            c761360Tn1.LIZ(c426950Ghu);
            c761360Tn1.LIZIZ(LIZIZ(), true);
        }
        return c426950Ghu.LIZJ;
    }

    @Override // X.AbstractC2313591FaU
    public final void LIZLLL() {
        if (!LIZIZ().exists()) {
            return;
        }
        C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ(), LJIIIZ(), null, 8);
        c2313961Fb5.LJ = true;
        C761360Tn1 c761360Tn1 = new C761360Tn1();
        c761360Tn1.LIZ(c2313961Fb5);
        c761360Tn1.LIZIZ(LIZIZ(), true ^ LJIIIZ());
        c2313961Fb5.LIZIZ();
    }
}
