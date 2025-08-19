package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ICA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICA extends C0IAU {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI = 1;

    @Override // X.C0IAU
    public final String LIZJ() {
        return "dr_register_param";
    }

    @Override // X.C0IAU
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            long j = this.LIZLLL - this.LIZJ;
            long j2 = this.LIZIZ - this.LIZ;
            if (j < 0) {
                j = 0;
            }
            if (j2 < 0) {
                j2 = 0;
            }
            jSONObject.put("duration", j + j2);
            jSONObject.put("type", this.LJ);
            jSONObject.put("state", this.LJFF);
            jSONObject.put("flag", this.LJI);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.mon.im.DrRegisterParamMonitor", "gp", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
