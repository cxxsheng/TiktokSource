package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C441201gt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String scene, final String value, final String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Task.callInBackground(new Callable() { // from class: X.01gs
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure;
                String str = scene;
                String str2 = value;
                String str3 = msg;
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(Scene.SCENE_SERVICE, str);
                    linkedHashMap.put("value", str2);
                    linkedHashMap.put("msg", str3);
                    C1002310c54.LIZJ("nearby_tti_tech_event", linkedHashMap);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.f.TtiTechEventUtil$sendTechEvent$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1865boximpl(objCreateFailure);
            }
        });
    }
}
