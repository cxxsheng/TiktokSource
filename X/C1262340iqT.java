package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262340iqT extends AbstractC1261590ipG {
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtTotalMem", this.LIZIZ);
            jSONObject.put("rtFreeMem", this.LIZJ);
            jSONObject.put("rtMaxMem", this.LIZLLL);
            jSONObject.put("mallMMap", this.LJ);
            jSONObject.put("mallTotalAlloc", this.LJFF);
            jSONObject.put("mallTotalFree", this.LJI);
            jSONObject.put("mallMaxTotalAlloc", this.LJII);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.mem17.LightMemoryItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
