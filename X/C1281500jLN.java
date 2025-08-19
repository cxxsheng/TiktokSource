package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281500jLN {
    @JvmStatic
    public static final void LIZ(Context context, String str) {
        String couponVerificationResultUrl;
        if (context == null || str == null) {
            return;
        }
        try {
            couponVerificationResultUrl = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getCouponVerificationResultUrl();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.gro81", "gotvercou1respag", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            couponVerificationResultUrl = "aweme://webview?url=https%3a%2f%2fdypay.douyin.com%2fcoupon%2faweme_v2%2fVerificationResult%3fhide_nav_bar%3d1";
        }
        List<String> list = C028L.LIZ;
        SmartRouter.buildRoute(context, C028L.LIZ(couponVerificationResultUrl, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code_id", str)), 10)).open();
    }
}
