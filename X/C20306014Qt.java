package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.14Qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20306014Qt {
    public final HashMap<String, Object> LIZ = new HashMap<>();

    public final synchronized JSONObject LIZ() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uti.eve14", "bu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
        return new JSONObject(this.LIZ);
    }
}
