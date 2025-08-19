package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466140I9p extends AbstractC466300IAf {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;

    @Override // X.AbstractC466300IAf
    public final void LIZIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = false;
        this.LJI = false;
    }

    @Override // X.AbstractC466300IAf
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("duration", this.LIZIZ - this.LIZ);
            jSONObject.put("retry_count", this.LIZJ);
            jSONObject.put("is_first", this.LIZLLL);
            jSONObject.put("is_new_user_mode", this.LJ);
            jSONObject.put(Scene.SCENE_SERVICE, this.LJFF);
            jSONObject.put("result", this.LJI);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.ev.ActivateMonitor", "getEventParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
