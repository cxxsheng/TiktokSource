package X;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0icO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253610icO {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public String LJFF;
    public Intent LJI;
    public final String LJII;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session", this.LIZ);
        jSONObject.put("report_reason", this.LIZIZ);
        jSONObject.put("back_cost_time", this.LIZJ);
        jSONObject.put("target_app", this.LIZLLL);
        jSONObject.put("back_timestamp", this.LJ);
        jSONObject.put("back_page_name", this.LJFF);
        jSONObject.put("route_out_type", this.LJII);
        jSONObject.put("back_page_data", C1250890iY0.LJI(this.LJI));
        return jSONObject;
    }

    public C1253610icO(C1253680icV c1253680icV) {
        this.LJFF = "";
        this.LJII = "";
        this.LIZ = c1253680icV.LIZ;
        this.LIZIZ = 1;
        this.LIZJ = c1253680icV.LJIIIZ;
        this.LIZLLL = c1253680icV.LIZIZ;
        this.LJ = c1253680icV.LJFF;
        this.LJII = c1253680icV.LJIILL;
    }

    public C1253610icO(JSONObject jSONObject) {
        this.LJFF = "";
        this.LJII = "";
        String strOptString = jSONObject.optString("session", "");
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "routeOutInfoData.optString(\"session\", \"\")");
        this.LIZ = strOptString;
        this.LIZIZ = 0;
        this.LIZJ = jSONObject.optLong("back_cost_time", 0L);
        String strOptString2 = jSONObject.optString("target_app", "");
        Intrinsics.checkExpressionValueIsNotNull(strOptString2, "routeOutInfoData.optString(\"target_app\", \"\")");
        this.LIZLLL = strOptString2;
        this.LJ = jSONObject.optLong("back_timestamp", 0L);
        String strOptString3 = jSONObject.optString("route_out_type", "");
        Intrinsics.checkExpressionValueIsNotNull(strOptString3, "routeOutInfoData.optString(\"route_out_type\", \"\")");
        this.LJII = strOptString3;
    }
}
