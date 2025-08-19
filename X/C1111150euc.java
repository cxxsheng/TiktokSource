package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener;
import com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService;
import com.ss.android.ugc.aweme.marketing.impl.preload.MarketingPreloadServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0euc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111150euc extends UGPopupListener {
    public static final C1111150euc h = new C1111150euc();

    @Override // com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener
    public final void LIZ() {
        final MarketingPreloadServiceImpl marketingPreloadServiceImpl = this.a;
        if (marketingPreloadServiceImpl != null) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0eud
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AbstractPreloadService) marketingPreloadServiceImpl.LIZIZ.getValue()).LJ();
                    }
                });
            } else {
                ((AbstractPreloadService) marketingPreloadServiceImpl.LIZIZ.getValue()).LJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener, X.InterfaceC1110430etS
    public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        long jOptLong;
        long jOptLong2;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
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
        super.LJII(sceneInfo, desktopAppStrategyInfo);
    }
}
