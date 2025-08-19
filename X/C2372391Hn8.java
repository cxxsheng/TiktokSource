package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372391Hn8 extends AbstractC1261590ipG {
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("LeakVCnt", this.LIZIZ);
            jSONObject.put("CreRNCnt", this.LIZJ);
            jSONObject.put("ActRNCnt", this.LIZLLL);
            jSONObject.put("CreRNCntMain", this.LJ);
            jSONObject.put("CreHVCnt", this.LJFF);
            jSONObject.put("ActVCnt", this.LJI);
            jSONObject.put("AttVCnt", this.LJII);
            jSONObject.put("AttHVCnt", this.LJIIIIZZ);
            jSONObject.put("DetHVCnt", this.LJIIIZ);
            jSONObject.put("AttOHVCnt", this.LJIIJ);
            jSONObject.put("ActDetVCnt", this.LJIIJJI);
            jSONObject.put("ActNotAttVCnt", this.LJIIL);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ja.mon.v.ViewItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
