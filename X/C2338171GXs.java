package X;

import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.1GXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338171GXs {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;

    public C2338171GXs(String str) {
        JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(str);
        this.LIZ = C1GVX.LIZJ(jSONObjectLJIIIZ, "apmReportConfig");
        this.LIZIZ = C1GVX.LIZJ(jSONObjectLJIIIZ, "performanceReportConfig");
        this.LIZJ = C1GVX.LIZJ(jSONObjectLJIIIZ, "errorMsgReportConfig");
        this.LIZLLL = C1GVX.LIZJ(jSONObjectLJIIIZ, "resourceTimingReportConfig");
        this.LJ = C1GVX.LIZJ(jSONObjectLJIIIZ, "commonReportConfig");
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C1GVX.LJII(jSONObject, next, C1GVX.LIZLLL(jSONObject2, next));
            }
        }
    }
}
