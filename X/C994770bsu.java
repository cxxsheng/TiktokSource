package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994770bsu {
    public static final C994770bsu LIZ = new C994770bsu();

    public static void LIZ(String scene, String value, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Scene.SCENE_SERVICE, scene);
            linkedHashMap.put("value", value);
            linkedHashMap.put("msg", msg);
            c1001060c33LIZIZ.LIZ("nearby_common_resource_tech_event", linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.ut.com280", "sentece", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
