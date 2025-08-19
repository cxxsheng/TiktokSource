package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JAH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JAH {
    @JvmStatic
    public static C0JAJ LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "status_code");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        JSONObjectProtectorUtils.getLong(jSONObject, "status_code");
        C0JAI c0jai = new C0JAI(jSONObject);
        Long lValueOf = null;
        jSONObject.optString("status_msg", null);
        if (jSONObject.has("coupon_num")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "coupon_num"));
        }
        c0jai.LIZ = lValueOf;
        return new C0JAJ(c0jai, json);
    }
}
