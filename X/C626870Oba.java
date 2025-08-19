package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C626870Oba {
    public final int LIZ;
    public final JSONObject LIZIZ;

    public C626870Oba(String str) {
        this.LIZ = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.LIZ = jSONObject.optInt("adm_type");
            this.LIZIZ = jSONObject.optJSONObject("adm_server_cfg");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.con1.byt13", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
