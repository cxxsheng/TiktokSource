package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282110jMM extends AbstractC1261590ipG {
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pMinFlt", this.LIZIZ);
            jSONObject.put("pMajFlt", this.LIZJ);
            jSONObject.put("mtMinFlt", this.LIZLLL);
            jSONObject.put("mtMajFlt", this.LJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.cpu5.im.PageFaultItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
