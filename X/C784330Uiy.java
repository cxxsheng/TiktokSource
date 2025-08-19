package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784330Uiy {
    public static void LIZ(C784330Uiy c784330Uiy, String eventName, String position, String scene) {
        c784330Uiy.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            jSONObject.put("position", position);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, jSONObject, "com.ss.android.ugc.aweme.goldbooster.taskpage.core_event.IncentiveCoreEventMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskpage.core_event.IncentiveCoreEventMobHelper", "mobEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.cor1.inc17", "me", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
