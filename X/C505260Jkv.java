package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Jkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505260Jkv {
    public static final void LIZIZ(int i, String activityId, String str) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        LIZ(i, "aweme_commercial_shooter_preload", MapsKt__MapsKt.mapOf(TuplesKt.to("activity_id", activityId), TuplesKt.to("error", str)));
    }

    public static final void LIZJ(int i, String activityId, String str) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        LIZ(i, "aweme_dynamic_publish_load_lynx", MapsKt__MapsKt.mapOf(TuplesKt.to("activity_id", activityId), TuplesKt.to("error", str)));
    }

    public static final void LIZLLL(int i, String activityId, String str) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        LIZ(i, "aweme_dynamic_record_load_lynx", MapsKt__MapsKt.mapOf(TuplesKt.to("activity_id", activityId), TuplesKt.to("error", str)));
    }

    public static final void LIZ(int i, String str, Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            TerminalMonitor.monitorStatusRate(str, i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.dy.ckl.dyn44", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LJ(int i, long j, String templateId, String str) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        LIZ(i, "aweme_dynamic_structual_record_synthesis", MapsKt__MapsKt.mapOf(TuplesKt.to("templateid", templateId), TuplesKt.to("duration", String.valueOf(j)), TuplesKt.to("error", str)));
    }
}
