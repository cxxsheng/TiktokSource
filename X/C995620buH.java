package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_c2_lynx_screen_shot_exp_precise")
/* renamed from: X.0buH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995620buH {
    public static final C995640buJ LIZ = (C995640buJ) ABManager.getInstance().getValueSafely(true, "nearby_c2_lynx_screen_shot_exp_precise", 31744, C995640buJ.class, new C995640buJ(null, null, null, null, null, null, null, null));

    public static boolean LIZ() {
        Integer numLIZ;
        C995640buJ c995640buJ = LIZ;
        if (c995640buJ != null && (numLIZ = c995640buJ.LIZ()) != null && numLIZ.intValue() != 0) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        C995640buJ c995640buJ;
        C1002460c5J c1002460c5JLJI;
        C995630buI c995630buILIZ;
        if (!LJ() || (c995640buJ = LIZ) == null || (c1002460c5JLJI = c995640buJ.LJI()) == null || (c995630buILIZ = C1002470c5K.LIZ(c1002460c5JLJI)) == null) {
            return 0;
        }
        return c995630buILIZ.LIZ();
    }

    public static int LIZJ() {
        C995640buJ c995640buJ;
        C1002460c5J c1002460c5JLJI;
        C995630buI c995630buILIZ;
        if (!LJ() || (c995640buJ = LIZ) == null || (c1002460c5JLJI = c995640buJ.LJI()) == null || (c995630buILIZ = C1002470c5K.LIZ(c1002460c5JLJI)) == null) {
            return 0;
        }
        return c995630buILIZ.LIZIZ();
    }

    public static boolean LIZLLL() {
        Integer numLJFF;
        C995640buJ c995640buJ = LIZ;
        if (c995640buJ == null || (numLJFF = c995640buJ.LJFF()) == null || numLJFF.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        C995640buJ c995640buJ;
        Integer numLIZLLL;
        if (!LIZLLL() || (c995640buJ = LIZ) == null || (numLIZLLL = c995640buJ.LIZLLL()) == null || numLIZLLL.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int LJIIIZ() {
        Integer numLJ;
        C995640buJ c995640buJ = LIZ;
        if (c995640buJ != null && (numLJ = c995640buJ.LJ()) != null && numLJ.intValue() != 0) {
            return numLJ.intValue();
        }
        return 4;
    }

    public static C995630buI LJIIJ() {
        C1002460c5J c1002460c5JLJI;
        C995640buJ c995640buJ = LIZ;
        if (c995640buJ != null && (c1002460c5JLJI = c995640buJ.LJI()) != null) {
            return C1002470c5K.LIZ(c1002460c5JLJI);
        }
        return null;
    }

    public static boolean LJ() {
        C995640buJ c995640buJ;
        Integer numLJFF;
        if (!LIZLLL() || (c995640buJ = LIZ) == null) {
            return false;
        }
        Integer numLJFF2 = c995640buJ.LJFF();
        if ((numLJFF2 == null || numLJFF2.intValue() != 1) && ((numLJFF = c995640buJ.LJFF()) == null || numLJFF.intValue() != 2)) {
            return false;
        }
        return true;
    }

    public static boolean LJI() {
        C995640buJ c995640buJ;
        Integer numLJFF;
        if (!LIZLLL() || (c995640buJ = LIZ) == null) {
            return false;
        }
        Integer numLJFF2 = c995640buJ.LJFF();
        if ((numLJFF2 == null || numLJFF2.intValue() != 1) && ((numLJFF = c995640buJ.LJFF()) == null || numLJFF.intValue() != 3)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI() {
        C1002460c5J c1002460c5JLJI;
        C1002460c5J c1002460c5JLJI2;
        int iIntValue;
        C995640buJ c995640buJ = LIZ;
        if (c995640buJ == null || (c1002460c5JLJI = c995640buJ.LJI()) == null) {
            return false;
        }
        int iLJII = c1002460c5JLJI.LJII();
        C995630buI c995630buILJIIJ = LJIIJ();
        if (c995630buILJIIJ == null || !c995630buILJIIJ.LIZJ() || (c1002460c5JLJI2 = c995640buJ.LJI()) == null) {
            return false;
        }
        if (c1002460c5JLJI2.LJIIJJI == null) {
            c1002460c5JLJI2.LJIIJJI = Integer.valueOf(C533500KpN.LIZ());
        }
        Integer num = c1002460c5JLJI2.LJIIJJI;
        if (num == null || (iIntValue = num.intValue()) == 0 || iIntValue > iLJII) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(NearbyPageType pageType) {
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C995630buI c995630buILJIIJ = LJIIJ();
        if (c995630buILJIIJ != null && (numLIZLLL = c995630buILJIIJ.LIZLLL()) != null) {
            int iIntValue = numLIZLLL.intValue();
            if (LJIIL(pageType)) {
                return true;
            }
            if (LJ()) {
                if ((iIntValue == 1 || iIntValue == 2) && !LJIIJJI()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJII(NearbyPageType pageType) {
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C995630buI c995630buILJIIJ = LJIIJ();
        if (c995630buILJIIJ != null && (numLIZLLL = c995630buILJIIJ.LIZLLL()) != null) {
            int iIntValue = numLIZLLL.intValue();
            if (LJIIL(pageType)) {
                return true;
            }
            if (LJI()) {
                if ((iIntValue == 1 || iIntValue == 3) && !LJIIJJI()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIL(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r2) {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager r0 = com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager.Companion.LIZ(r2)
            r2 = 0
            r1 = 0
            if (r0 == 0) goto L2e
            X.0c3o r0 = r0.LJII
            if (r0 == 0) goto L33
            X.0buJ r0 = X.C995620buH.LIZ
            if (r0 == 0) goto L23
            X.0c5J r0 = r0.LJI()
            if (r0 == 0) goto L23
            boolean r0 = r0.LIZ()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L23:
            boolean r0 = X.C547560LSt.LIZLLL(r1, r2)
            if (r0 == 0) goto L33
            r0 = 1
        L2a:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L2e:
            boolean r0 = X.C547560LSt.LIZLLL(r1, r2)
            return r0
        L33:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C995620buH.LJIIL(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):boolean");
    }

    public static boolean LJIILIIL(NearbyPageType pageType) {
        Integer numLJ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C995630buI c995630buILJIIJ = LJIIJ();
        if (c995630buILJIIJ != null && (numLJ = c995630buILJIIJ.LJ()) != null) {
            int iIntValue = numLJ.intValue();
            if (LJFF(pageType)) {
                if (iIntValue == 1 || iIntValue == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIILJJIL(NearbyPageType pageType) {
        Integer numLJ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C995630buI c995630buILJIIJ = LJIIJ();
        if (c995630buILJIIJ != null && (numLJ = c995630buILJIIJ.LJ()) != null) {
            int iIntValue = numLJ.intValue();
            if (LJII(pageType)) {
                if (iIntValue == 1 || iIntValue == 3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
