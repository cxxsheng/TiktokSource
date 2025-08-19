package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282090jMK extends AbstractC1261590ipG {
    public double LIZIZ;
    public double LIZJ;
    public double LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public String LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;
    public C1282120jMN[] LJIIL;

    @Override // X.AbstractC1261590ipG
    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pCpuUsage", this.LIZIZ);
            jSONObject.put("sCpuUsage", this.LIZJ);
            jSONObject.put("mtCpuUsage", this.LIZLLL);
            jSONObject.put("pCpuTime", this.LJ);
            jSONObject.put("mtCpuTime", this.LJFF);
            jSONObject.put("mtNice", this.LJI);
            jSONObject.put("mtState", this.LJII);
            jSONObject.put("mtProc", this.LJIIIIZZ);
            long j = this.LJIIIZ;
            if (j > 0 || this.LJIIJ > 0) {
                jSONObject.put("mtVcx", j);
                jSONObject.put("mtIcx", this.LJIIJ);
            }
            Object obj = this.LJIIJJI;
            if (obj != null) {
                jSONObject.put("mtSched", obj);
            }
            if (this.LJIIL != null) {
                JSONArray jSONArray = new JSONArray();
                int i = 0;
                while (true) {
                    C1282120jMN[] c1282120jMNArr = this.LJIIL;
                    if (i >= c1282120jMNArr.length) {
                        break;
                    }
                    C1282120jMN c1282120jMN = c1282120jMNArr[i];
                    if (c1282120jMN != null && i < 10) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("tid", c1282120jMN.LIZ);
                        jSONObject2.put("name", c1282120jMN.LIZIZ);
                        jSONObject2.put("usage", c1282120jMN.LIZJ);
                        jSONObject2.put("cpu", c1282120jMN.LIZLLL);
                        jSONObject2.put("nice", c1282120jMN.LJ);
                        jSONObject2.put("minFlt", c1282120jMN.LJFF);
                        jSONObject2.put("majFlt", c1282120jMN.LJI);
                        jSONObject2.put("state", c1282120jMN.LJII);
                        jSONObject2.put("proc", c1282120jMN.LJIIIIZZ);
                        jSONObject2.put("policy", c1282120jMN.LJIIIZ);
                        jSONArray.put(jSONObject2);
                    }
                    i++;
                }
                jSONObject.put("threads", jSONArray);
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.mon.cap.cpu5.im.CpuItem", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
