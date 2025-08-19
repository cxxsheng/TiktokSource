package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283710jOw extends C1283700jOv {
    public final String e;
    public final long f;
    public final int g;
    public final long h;
    public final /* synthetic */ C1283680jOt i;

    private String LIZIZ() {
        String str = this.e;
        String strLJI = this.i.LJI(str);
        if (strLJI != null) {
            str = strLJI;
        }
        if (str.contains(this.i.LIZ)) {
            return str.replace(this.i.LIZ, "internal");
        }
        if (!str.contains(this.i.LIZJ)) {
            return str;
        }
        return str.replace(this.i.LIZJ, "external");
    }

    @Override // X.C1283700jOv
    public final JSONObject LIZJ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", LIZIZ());
            jSONObject.put("size", this.f);
            int i = this.g;
            if (i > 0) {
                jSONObject.put("num", i);
            }
            jSONObject.put("outdate_interval", this.h);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.dis4.DiskStatistics$OutdatedNode", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C1283700jOv, java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.h;
        long j2 = ((C1283710jOw) obj).h;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return 1;
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1283710jOw(C1283680jOt c1283680jOt, String str, long j, int i, long j2) {
        super(c1283680jOt);
        this.i = c1283680jOt;
        this.e = str;
        this.f = j;
        this.g = i;
        this.h = j2;
    }
}
