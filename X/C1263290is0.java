package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0is0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263290is0 extends AbstractC1261590ipG {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public JSONObject LJFF;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gcCount", this.LIZIZ);
            jSONObject.put("gcTime", this.LIZJ);
            jSONObject.put("blkGcCount", this.LIZLLL);
            jSONObject.put("blkGcTime", this.LJ);
            JSONObject jSONObject2 = this.LJFF;
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.gc.GcItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
