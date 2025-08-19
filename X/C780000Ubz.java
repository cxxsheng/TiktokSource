package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ubz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780000Ubz {
    public final JSONObject LIZ = new JSONObject();

    public final void LIZ(Object obj, String str) throws JSONException {
        try {
            this.LIZ.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.ly.JsonBuilder", "pu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.LIZ.remove(str);
        }
    }
}
