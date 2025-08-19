package X;

import com.bytedance.android.monitorV2.util.JsonUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338181GXt {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;

    public C2338181GXt(String str) {
        JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(str);
        this.LIZ = JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "apmReportConfig");
        this.LIZIZ = JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "performanceReportConfig");
        this.LIZJ = JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "errorMsgReportConfig");
        this.LIZLLL = JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "resourceTimingReportConfig");
        this.LJ = JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "commonReportConfig");
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JsonUtils.safePut(jSONObject, next, JsonUtils.safeOptObj(jSONObject2, next));
            }
        }
    }
}
