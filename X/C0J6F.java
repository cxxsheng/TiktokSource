package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J6F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J6F {
    @JvmStatic
    public static C0J6I LIZ(JSONObject json) {
        Boolean boolValueOf;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C0J6H c0j6h = new C0J6H(jSONObject);
        Long lValueOf2 = null;
        if (jSONObject.has("is_off")) {
            boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "is_off"));
        } else {
            boolValueOf = null;
        }
        c0j6h.LIZ = boolValueOf;
        if (jSONObject.has("daily_rec")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "daily_rec"));
        } else {
            lValueOf = null;
        }
        c0j6h.LIZIZ = lValueOf;
        if (jSONObject.has("msg_interval")) {
            lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "msg_interval"));
        }
        c0j6h.LIZJ = lValueOf2;
        return new C0J6I(c0j6h, json);
    }
}
