package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.020L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020L {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String action, String pageName, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("is_success", Integer.valueOf(i));
            jSONObject.putOpt(PushMessageHelper.ERROR_TYPE, str);
            jSONObject.putOpt("action", action);
            jSONObject.putOpt("page_name", pageName);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_gyl_fetch_by_action", jSONObject, "com.bytedance.android.shopping.mall.feed.help.FetchByUserBehaviorEvent", "com.bytedance.android.shopping.mall.feed.help.FetchByUserBehaviorEvent", "report", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.fet13", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
