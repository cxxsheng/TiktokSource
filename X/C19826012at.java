package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19826012at implements InterfaceC19826312aw {
    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "ttlive_sdk");
            jSONObject2.put("ttlive_sdk_version", String.valueOf(C468020IGv.LIZ));
            if (jSONObject != null) {
                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                return jSONObject2;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.li.im.liv106", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject2;
    }

    public final void LIZLLL(Map map) {
        if (C19826112au.LIZ == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.li.im.liv106", "matj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LIZJ("ttlive_init_non_main_process_error", 1, jSONObject);
    }

    public final void LIZJ(String str, int i, JSONObject jSONObject) {
        if (C19826112au.LIZ == null) {
            return;
        }
        TerminalMonitor.monitorStatusRate(str, i, LIZ(jSONObject));
    }

    public final void LIZIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (C19826112au.LIZ == null) {
            return;
        }
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, LIZ(jSONObject3));
    }
}
