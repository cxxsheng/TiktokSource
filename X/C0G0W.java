package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.AdEffectFetchCouponApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.effect.CouponInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0G0W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0W {
    public static final HashMap<String, String> LIZ = new HashMap<>();

    public static void LIZ(View view, Aweme aweme, CouponInfo couponInfo, C0G0X c0g0x) throws ExecutionException, InterruptedException {
        AwemeRawAd awemeRawAdLIZIZ;
        String awardId;
        String str = "";
        if (couponInfo != null && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String aid = aweme.getAid();
            if ((!StringUtilsKt.isNonNullOrEmpty(aid) || !LIZ.containsKey(aid)) && StringUtilsKt.isNonNullOrEmpty(couponInfo.getAwardId())) {
                try {
                    AdEffectFetchCouponApi.RealApi realApi = AdEffectFetchCouponApi.LIZ;
                    BaseResponse baseResponse = AdEffectFetchCouponApi.LIZ.fetchCoupon(1, couponInfo.getAwardId(), 3, couponInfo.getActivityId(), couponInfo.getSceneId()).get();
                    Intrinsics.checkNotNullExpressionValue(baseResponse, "get(...)");
                    BaseResponse baseResponse2 = baseResponse;
                    if (baseResponse2.status_code == 0) {
                        c0g0x.LIZ();
                    } else {
                        c0g0x.LIZIZ(Integer.valueOf(baseResponse2.error_code));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.adf13", "fetcou1", "java/lang/Exception", ProfileManager.VERSION);
                    if (e instanceof ApiServerException) {
                        c0g0x.LIZIZ(Integer.valueOf(((ApiException) e).getErrorCode()));
                    } else {
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        c0g0x.LIZIZ(message);
                    }
                }
                String openUrl = awemeRawAdLIZIZ.getOpenUrl();
                if (openUrl != null && (awardId = couponInfo.getAwardId()) != null && awardId.length() != 0) {
                    HashMap<String, String> map = LIZ;
                    if (aid != null) {
                        str = aid;
                    }
                    map.put(str, openUrl);
                    if (view != null) {
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.07q7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "优惠券已领取到卡包").show();
                            }
                        }, 1000L);
                    } else {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "优惠券已领取到卡包").show();
                    }
                }
            }
        }
    }
}
