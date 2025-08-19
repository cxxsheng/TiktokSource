package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ip5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261480ip5 extends AbstractC1261590ipG {
    public double LIZIZ;
    public long LIZJ;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pCpuUsage", this.LIZIZ);
            jSONObject.put("pCpuTime", this.LIZJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.cpu5.im.LightCpuItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
