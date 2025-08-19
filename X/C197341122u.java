package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.122u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197341122u extends C127H {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197341122u(C197407125i cgCoreMonitor) {
        super(cgCoreMonitor);
        Intrinsics.checkNotNullParameter(cgCoreMonitor, "cgCoreMonitor");
    }

    public final void LJFF(String type, String stage, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stage, "stage");
        C197407125i c197407125i = this.a;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", type);
            jSONObject2.put("stage", stage);
            Result.m1866constructorimpl(jSONObject2.put("result", z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGCameraMonitor", "monitorCameraPermissionResult", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("camera", "permission_result", null, null, jSONObject, jSONObject2);
    }
}
