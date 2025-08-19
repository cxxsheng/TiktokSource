package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.14CB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CB {
    public static void LIZ(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            C2178221A6n c2178221A6n = C14CC.LIZ;
            jSONObject.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
            jSONObject.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
            jSONObject.put("errorDesc", str3);
            jSONObject.put("errorUrl", str4);
            C1271630j5S.monitorCommonLog(str, str2, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ev.awe49", "ler", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
