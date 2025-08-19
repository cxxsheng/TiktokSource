package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IMV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IMV {
    public final String LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public C0IMV() {
    }

    public C0IMV(String str) {
        this.LIZ = str;
    }

    public static JSONObject LIZ(C0IMV c0imv) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", c0imv.LIZ);
            jSONObject.put("stage", c0imv.LIZIZ);
            jSONObject.put("start", c0imv.LIZJ);
            jSONObject.put("end", c0imv.LIZLLL);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.mo.fir2", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
