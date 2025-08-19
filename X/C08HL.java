package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08HL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObject = new JSONObject();
            C0YR2.LIZ(params, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            C0YR2.LIZ(params, jSONObject2);
            ApmAgent.monitorEvent(eventName, jSONObject, jSONObject2, null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jSONObject, "com.ss.android.ugc.aweme.longervideo.landscape.mob.LandscapeEventTracker", "com.ss.android.ugc.aweme.longervideo.landscape.mob.LandscapeEventTracker", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.mob.lan30", "m", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
