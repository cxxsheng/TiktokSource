package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0euZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111120euZ implements InterfaceC1110430etS {
    public static final C1111120euZ a = new C1111120euZ();

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK c1110350etK, String str) {
        C1105450elQ.LJFF(c1110350etK, str);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LJ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        C1105450elQ.LIZ(c1110350etK, c1110250etA);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        long jOptLong;
        long jOptLong2;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "ecom_desktop_icon") && Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "ecom_live_room")) {
            String strLIZIZ = sceneInfo.LIZIZ.LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, "coupon_half_screen") || Intrinsics.areEqual(strLIZIZ, "coupon_retain_popup")) {
                JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                if (jSONObject != null) {
                    jOptLong = jSONObject.optLong("prize_activity_id", 0L);
                } else {
                    jOptLong = 0;
                }
                JSONObject jSONObject2 = sceneInfo.LIZLLL.LJI;
                if (jSONObject2 != null) {
                    jOptLong2 = jSONObject2.optLong("coupon_meta_id", 0L);
                } else {
                    jOptLong2 = 0;
                }
                JSONObject jSONObject3 = sceneInfo.LIZLLL.LJI;
                int i = 1;
                if (jSONObject3 == null || jSONObject3.optLong("coupon_id", 0L) != 0) {
                    i = 2;
                }
                if (jOptLong != 0) {
                    CouponUtils.LIZLLL(i, jOptLong, jOptLong2);
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    ShoppingAppWidgetKeva.LJFF(System.currentTimeMillis(), curUserId);
                }
            }
        }
    }
}
