package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0isv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263860isv extends AbstractC1261590ipG {
    public C1263870isw LIZIZ;
    public C1263880isx LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            C1263870isw c1263870isw = this.LIZIZ;
            if (c1263870isw != null) {
                jSONObject.put("dalvikPss", c1263870isw.LIZ);
                jSONObject.put("nativePss", this.LIZIZ.LIZIZ);
                jSONObject.put("otherPss", this.LIZIZ.LIZJ);
                jSONObject.put("totalPss", this.LIZIZ.LIZLLL);
                jSONObject.put("javaHeap", this.LIZIZ.LJ);
                jSONObject.put("nativeHeap", this.LIZIZ.LJFF);
                jSONObject.put("code", this.LIZIZ.LJI);
                jSONObject.put("graphicPss", this.LIZIZ.LJII);
                jSONObject.put("privateOther", this.LIZIZ.LJIIIIZZ);
            }
            C1263880isx c1263880isx = this.LIZJ;
            if (c1263880isx != null) {
                jSONObject.put("rtTotalMem", c1263880isx.LIZ);
                jSONObject.put("rtFreeMem", this.LIZJ.LIZIZ);
                jSONObject.put("rtMaxMem", this.LIZJ.LIZJ);
            }
            JSONObject jSONObject2 = this.LIZLLL;
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, this.LIZLLL.opt(next));
                }
            }
            JSONObject jSONObject3 = this.LJ;
            if (jSONObject3 != null) {
                Iterator<String> itKeys2 = jSONObject3.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, this.LJ.opt(next2));
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.mem17.MemoryItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
