package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466130I9o extends AbstractC466300IAf {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;

    @Override // X.AbstractC466300IAf
    public final void LIZIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJII = false;
    }

    @Override // X.AbstractC466300IAf
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("duration", this.LIZIZ - this.LIZ);
            jSONObject.put("retry_count", this.LIZJ);
            jSONObject.put("is_first", this.LJ);
            jSONObject.put("did_change", this.LIZLLL);
            jSONObject.put("is_new_user_mode", this.LJFF);
            jSONObject.put(Scene.SCENE_SERVICE, this.LJI);
            jSONObject.put("result", this.LJII);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.ev.RegisterMonitor", "getEventParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
