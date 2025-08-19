package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import org.json.JSONObject;

/* renamed from: X.0LPC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPC {
    public static void LIZ(String str, Object obj, JSONObject jSONObject) {
        try {
            jSONObject.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.monitorV3.PandaProfileMonitorV3$Companion", "jsonSet", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }
}
