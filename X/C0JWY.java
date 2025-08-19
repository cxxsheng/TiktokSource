package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JWY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JWY {
    @JvmStatic
    public static C497450JWa LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C497450JWa c497450JWa = new C497450JWa(json);
        C0JWZ c0jwz = null;
        Long lValueOf2 = null;
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C0JWZ c0jwz2 = new C0JWZ(jSONObject);
            c0jwz2.LIZ = jSONObject.optString("rit_id", null);
            if (jSONObject.has("width")) {
                lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "width"));
            } else {
                lValueOf = null;
            }
            c0jwz2.LIZIZ = lValueOf;
            if (jSONObject.has("height")) {
                lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "height"));
            }
            c0jwz2.LIZJ = lValueOf2;
            c0jwz = c0jwz2;
        }
        c497450JWa.LIZ = c0jwz;
        return c497450JWa;
    }
}
