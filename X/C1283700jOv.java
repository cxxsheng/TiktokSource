package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283700jOv implements Comparable {
    public final String a;
    public final long b;
    public final int c;
    public final /* synthetic */ C1283680jOt d;

    public final String LIZIZ() {
        String str = this.a;
        String strLJI = this.d.LJI(str);
        if (strLJI != null) {
            str = strLJI;
        }
        if (str.contains(this.d.LIZ)) {
            return str.replace(this.d.LIZ, "internal");
        }
        if (!str.contains(this.d.LIZJ)) {
            return str;
        }
        return str.replace(this.d.LIZJ, "external");
    }

    public JSONObject LIZJ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", LIZIZ());
            jSONObject.put("size", this.b);
            int i = this.c;
            if (i > 0) {
                jSONObject.put("num", i);
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.dis4.DiskStatistics$FileNode", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C1283700jOv(C1283680jOt c1283680jOt) {
        this.d = c1283680jOt;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j = this.b;
        long j2 = ((C1283700jOv) obj).b;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return 1;
        }
        return -1;
    }

    public C1283700jOv(C1283680jOt c1283680jOt, String str, long j, int i) {
        this.d = c1283680jOt;
        this.a = str;
        this.b = j;
        this.c = i;
    }
}
