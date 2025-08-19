package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.EntVideoDetailStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;

/* renamed from: X.0u2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692510u2I {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (C1693080u3D.LJFF(aweme)) {
            if (C1693080u3D.LJ(aweme) || !C1693080u3D.LJIIIIZZ(aweme)) {
                return false;
            }
            return true;
        }
        if ((!PaymentStatusUtils.INSTANCE.isPaymentDisable(aweme) && C1692800u2l.LJ(aweme)) || C1692470u2E.LJI(aweme) || C1690800tzX.LIZJ(aweme) || C1692480u2F.LIZIZ(aweme)) {
            return true;
        }
        if (!C1693080u3D.LJIILIIL(aweme) || C1693090u3E.LJIJI(aweme) || C1693090u3E.LJIJ(aweme)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            r2 = 0
            r1 = 1
            if (r3 == 0) goto L30
            boolean r0 = X.C1693080u3D.LIZLLL(r3)
            if (r0 != r1) goto L14
            com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r0 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
            boolean r0 = r0.hasAwemePaid(r3)
            if (r0 != 0) goto L2e
            if (r3 == 0) goto L30
        L14:
            boolean r0 = X.C1693080u3D.LIZJ(r3)
            if (r0 != r1) goto L22
            boolean r0 = X.C1693090u3E.LJFF(r3)
            if (r0 != 0) goto L2e
            if (r3 == 0) goto L30
        L22:
            boolean r0 = X.C1693080u3D.LJIIJ(r3)
            if (r0 != r1) goto L30
            boolean r0 = X.C1692470u2E.LIZIZ(r3)
            if (r0 == 0) goto L30
        L2e:
            r2 = 1
        L2f:
            return r2
        L30:
            boolean r0 = X.C1693080u3D.LJIILL(r3)
            if (r0 == 0) goto L3d
            boolean r0 = X.C1693090u3E.LJJ(r3)
            if (r0 == 0) goto L3d
            goto L2e
        L3d:
            boolean r0 = X.C1693080u3D.LJIILJJIL(r3)
            if (r0 == 0) goto L4a
            boolean r0 = X.C1693090u3E.LJIJJLI(r3)
            if (r0 == 0) goto L4a
            goto L2e
        L4a:
            if (r3 == 0) goto L57
            boolean r0 = X.C1693080u3D.LJIIL(r3)
            if (r0 != r1) goto L57
            com.ss.ugc.aweme.AdChargeConfig r0 = r3.adChargeConfig
            if (r0 != 0) goto L57
            goto L2e
        L57:
            boolean r0 = X.C1693080u3D.LJIILIIL(r3)
            if (r0 == 0) goto L2f
            boolean r0 = X.C1693090u3E.LJIJI(r3)
            if (r0 == 0) goto L2f
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692510u2I.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (C1693080u3D.LIZLLL(aweme) || C1693080u3D.LIZJ(aweme) || C1693080u3D.LJIIJ(aweme) || C1693080u3D.LJIILL(aweme) || C1693080u3D.LJIILJJIL(aweme)) {
            return true;
        }
        if (C1693080u3D.LJIIL(aweme)) {
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct != null && entertainmentProductStruct.isChargeVideoOrigin) {
                return true;
            }
            EntVideoDetailStruct entVideoDetailStruct = aweme.entVideoDetail;
            if (entVideoDetailStruct != null && entVideoDetailStruct.isEntEncryptVideo) {
                return true;
            }
        }
        if (!C1693080u3D.LJIILIIL(aweme)) {
            return false;
        }
        return true;
    }
}
