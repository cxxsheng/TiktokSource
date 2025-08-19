package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0AzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284810AzE {
    public final HashMap<String, Object> LIZ = new HashMap<>();

    public final synchronized JSONObject LIZ() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.t.JsonBuilder", "bu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
        return new JSONObject(this.LIZ);
    }
}
