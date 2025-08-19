package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445450HSa extends AbstractC1261590ipG {
    public long LIZIZ;
    public long LIZJ;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mobile", this.LIZIZ);
            jSONObject.put("wifi", this.LIZJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.tra6.TrafficItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
