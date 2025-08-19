package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J05, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J05 {
    @JvmStatic
    public static C0J04 LIZ(JSONObject json) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C0J04 c0j04 = new C0J04(JSONObjectProtectorUtils.getLong(json, "err_no"), JSONObjectProtectorUtils.getLong(json, "action"), json);
        JSONObject jSONObject = null;
        json.optString("err_tips", null);
        c0j04.LIZJ = json.optString("toast", null);
        if (json.has("is_report_point")) {
            boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "is_report_point"));
        } else {
            boolValueOf = null;
        }
        c0j04.LIZLLL = boolValueOf;
        if (json.has("log_extra")) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "log_extra");
        }
        c0j04.LJ = jSONObject;
        return c0j04;
    }
}
