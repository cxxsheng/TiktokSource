package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0993, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0993 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String schema, boolean z, Integer num, String str) {
        int iIntValue;
        String aid;
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", z ? 1 : 0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        jSONObject.put("error_code", iIntValue);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("error_desc", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("schema", aid);
        jSONObject.put("aweme_id", schema);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        jSONObject.put("aweme_logid", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("load_cost", 0L);
        ApmAgent.monitorEvent("ent_repurchase_anniex_load_status", jSONObject, jSONObject2, null);
    }

    public static void LIZIZ(Aweme aweme, boolean z, long j, Integer num, String str) {
        int iIntValue;
        String aid;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", z ? 1 : 0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        jSONObject.put("error_code", iIntValue);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("error_desc", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("aweme_id", aid);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        jSONObject.put("aweme_logid", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("request_cost", j);
        ApmAgent.monitorEvent("ent_repurchase_order_buy_status", jSONObject, jSONObject2, null);
    }

    public static void LIZJ(Aweme aweme, boolean z, long j, Integer num, String str) throws JSONException {
        int iIntValue;
        String aid;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", z ? 1 : 0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        jSONObject.put("error_code", iIntValue);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("error_desc", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("aweme_id", aid);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        jSONObject.put("aweme_logid", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("request_cost", j);
        ApmAgent.monitorEvent("ent_repurchase_panel_get_status", jSONObject, jSONObject2, null);
    }
}
