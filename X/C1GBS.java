package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.monitor.VmSdkMonitor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.1GBS, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GBS {
    public static final AtomicBoolean LIZ = new AtomicBoolean();
    public static boolean LIZIZ = false;

    public static void LIZ(Boolean bool) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("use_vmsdk_worker", bool);
            VmSdkMonitor.monitorEvent("pia_worker", jSONObject, (JSONObject) null, (JSONObject) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.Worker$VmSdkUtil", "reportVmSdk", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
