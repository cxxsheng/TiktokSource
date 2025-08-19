package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HNI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNI {
    public static void LIZIZ(String str) {
        if (ApmContext.isDebugMode()) {
            Logger.i("AlogUploadTag", str, "");
        }
    }

    public static JSONObject LIZ(boolean z, int i, Exception exc, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("success", z);
            jSONObject.put("code", i);
            if (exc != null) {
                new StringBuilder();
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, O.C(exc.getMessage(), C1249450iVg.LIZ(30, exc)));
                jSONObject.put("exception_object", exc);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.alo.AlogMonitor", "gres", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }
}
