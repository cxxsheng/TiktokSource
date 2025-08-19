package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0NBW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NBW {
    public static void LIZ(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("preload_state", Integer.valueOf(i));
            jSONObject.putOpt("enter_from", ECFeedProductCardClick.g);
            jSONObject.putOpt("type", "feed_product_card_click");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("commerce_preload_mall_enter_event", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick", "com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick$Companion", "reportPrefetchUseEvent", "(I)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion", "reportPrefetchUseEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
