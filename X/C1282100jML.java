package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jML, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282100jML extends AbstractC1261590ipG {
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public int LJFF;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.LIZIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("charge", str);
            jSONObject.put("psm", this.LIZJ);
            jSONObject.put("batLevel", this.LIZLLL);
            jSONObject.put("batTemp", this.LJ);
            jSONObject.put("thermal", this.LJFF);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.cpu5.im.PowerItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
