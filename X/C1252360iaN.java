package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1252360iaN {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public final JSONObject LIZ() throws JSONException {
        if (this.LIZ != 0) {
            int i = this.LIZJ;
            if (i != 2 && i != 4) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cost", this.LIZ);
                jSONObject.put("longMsgEnd", this.LIZIZ);
                if (this.LIZJ == 4) {
                    jSONObject.put("when", this.LIZLLL);
                    jSONObject.put("what", this.LJ);
                    jSONObject.put("target", this.LJFF);
                    C1265410ivQ.LJIIIZ(jSONObject, this.LJI, this.LJII);
                    return jSONObject;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.Logcat$AnrLogInfo", "tj", "org/json/JSONException", ProfileManager.VERSION);
            }
            return jSONObject;
        }
        return null;
    }
}
