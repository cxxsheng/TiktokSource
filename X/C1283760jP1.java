package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283760jP1 implements Comparable {
    public final String a;
    public final long b;
    public final int c;

    public C1283760jP1() {
    }

    public JSONObject LIZIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            String strReplace = this.a;
            if (strReplace.contains(C1283730jOy.D)) {
                strReplace = strReplace.replace(C1283730jOy.D, "internal");
            } else if (strReplace.contains(C1283730jOy.E)) {
                strReplace = strReplace.replace(C1283730jOy.E, "external");
            }
            jSONObject.put("name", strReplace);
            jSONObject.put("size", this.b);
            int i = this.c;
            if (i > 0) {
                jSONObject.put("num", i);
                return jSONObject;
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.StorageCollector$FileNode", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j = this.b;
        long j2 = ((C1283760jP1) obj).b;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return 1;
        }
        return -1;
    }

    public C1283760jP1(String str, long j, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
    }
}
