package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fV3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133740fV3 {
    public static void LIZ(String eventName, C1133750fV4 c1133750fV4) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", c1133750fV4.LIZ());
            jSONObject.put("type", c1133750fV4.LIZLLL());
            jSONObject.put("reward_method", c1133750fV4.LIZIZ());
            jSONObject.put("task_status", c1133750fV4.LIZJ());
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, jSONObject, "com.ss.android.ugc.pendant_base.playlet_tab.helper.PlayletTabEventHelper", "com.ss.android.ugc.pendant_base.playlet_tab.helper.PlayletTabEventHelper", "reportPlayletTabEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/pendant_base/playlet_tab/network/TrackParams;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla28.h.pla148", "rpla4tabe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
