package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20157213nD {
    public long LIZ;
    public int LIZIZ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public final /* synthetic */ C20157913nK LJIIIIZZ;
    public String LIZJ = "";
    public final Map<String, C1355380lGX> LJII = new LinkedHashMap();

    public void LIZJ() {
        this.LIZ = 0L;
        this.LIZIZ = 0;
        this.LIZJ = "";
        this.LIZLLL = 0.0f;
        this.LJ = 0.0f;
        this.LJFF = 0.0f;
        this.LJI = 0.0f;
        ((LinkedHashMap) this.LJII).clear();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatInfo{startTime=");
        sb.append(this.LIZ);
        sb.append(",collectCnt=");
        sb.append(this.LIZIZ);
        sb.append(",cpuUsage=");
        sb.append(this.LIZLLL);
        sb.append(",cpuSpeed=");
        sb.append(this.LJ);
        sb.append(",cpuUsageNormalized:");
        sb.append(this.LJFF);
        sb.append(",cpuSpeedNormalized:");
        sb.append(this.LJI);
        sb.append(",sceneStat:");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public JSONObject LIZIZ() throws JSONException {
        if (this.LIZIZ == 0) {
            return null;
        }
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("proc_name", this.LIZJ);
        c1289540jYL.LIZ(Long.valueOf(System.currentTimeMillis() - this.LIZ), "duration");
        c1289540jYL.LIZ(Integer.valueOf(this.LIZIZ), "power_collect_cnt");
        c1289540jYL.LIZ(Float.valueOf(this.LIZLLL / this.LIZIZ), "cpu_usage");
        c1289540jYL.LIZ(Float.valueOf(this.LJ / this.LIZIZ), "cpu_speed");
        if (ABConfig.LIZIZ()) {
            c1289540jYL.LIZ(Float.valueOf(this.LJFF / this.LIZIZ), "cpu_usage_standard");
            c1289540jYL.LIZ(Float.valueOf(this.LJI / this.LIZIZ), "cpu_speed_standard");
        }
        if (!this.LJII.isEmpty()) {
            C1289540jYL c1289540jYL2 = new C1289540jYL();
            for (Map.Entry entry : ((LinkedHashMap) this.LJII).entrySet()) {
                String str = (String) entry.getKey();
                C1355380lGX c1355380lGX = (C1355380lGX) entry.getValue();
                JSONObject jSONObjectLIZ = c1355380lGX.LIZ.LIZ();
                if (!c1355380lGX.LIZIZ.isEmpty()) {
                    C1289540jYL c1289540jYL3 = new C1289540jYL();
                    for (Map.Entry entry2 : ((LinkedHashMap) c1355380lGX.LIZIZ).entrySet()) {
                        c1289540jYL3.LIZ(((C20157113nC) entry2.getValue()).LIZ(), (String) entry2.getKey());
                    }
                    jSONObjectLIZ.put("thread_cpu", c1289540jYL3.LIZJ());
                }
                c1289540jYL2.LIZ(jSONObjectLIZ, str);
            }
            c1289540jYL.LIZ(c1289540jYL2.LIZJ(), "cpu_speed_by_scene");
        }
        return c1289540jYL.LIZJ();
    }

    public C20157213nD(C20157913nK c20157913nK) {
        this.LJIIIIZZ = c20157913nK;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C20156813n9 r12) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20157213nD.LIZ(X.13n9):void");
    }
}
