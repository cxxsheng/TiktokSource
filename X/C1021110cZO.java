package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021110cZO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_name", eventName);
            jSONObject.put("event_value", i);
            jSONObject.put("message", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.uti.fol45", "tra1e", "java/lang/Exception", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_experience_tag", jSONObject, "com.ss.android.ugc.aweme.follow.util.FollowExperienceEventHelper", "com.ss.android.ugc.aweme.follow.util.FollowExperienceEventHelper", "traceEvent", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
