package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826110WMc {
    public long LIZ;
    public int LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;

    public final C826110WMc LIZ() {
        C826110WMc c826110WMc = new C826110WMc();
        c826110WMc.LIZ = this.LIZ;
        c826110WMc.LIZIZ = this.LIZIZ;
        c826110WMc.LIZJ = this.LIZJ;
        c826110WMc.LIZLLL = this.LIZLLL;
        c826110WMc.LJ = this.LJ;
        c826110WMc.LJFF = this.LJFF;
        return c826110WMc;
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.LIZ);
            jSONObject.put("p", this.LIZIZ);
            jSONObject.put("x", this.LIZJ);
            jSONObject.put("y", this.LIZLLL);
            jSONObject.put("r", this.LJ);
            jSONObject.put("f", this.LJFF);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.TouchEvent", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
