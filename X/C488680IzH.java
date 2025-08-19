package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488680IzH {
    @JvmStatic
    public static C488700IzJ LIZ(JSONObject json) {
        Long lValueOf;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(json, "json");
        C488700IzJ c488700IzJ = new C488700IzJ(json);
        C488690IzI c488690IzI = null;
        Long lValueOf3 = null;
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C488690IzI c488690IzI2 = new C488690IzI(jSONObject);
            c488690IzI2.LIZ = jSONObject.optString("schema", null);
            c488690IzI2.LIZIZ = jSONObject.optString("anchor_schema", null);
            c488690IzI2.LIZJ = jSONObject.optString("avatar_url", null);
            c488690IzI2.LIZLLL = jSONObject.optString("booking_title", null);
            c488690IzI2.LJ = jSONObject.optString("live_time", null);
            if (jSONObject.has("living_status")) {
                lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "living_status"));
            } else {
                lValueOf = null;
            }
            c488690IzI2.LJFF = lValueOf;
            c488690IzI2.LJI = jSONObject.optString("booking_schema", null);
            if (jSONObject.has("booking_status")) {
                lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "booking_status"));
            } else {
                lValueOf2 = null;
            }
            c488690IzI2.LJII = lValueOf2;
            if (jSONObject.has("booking_type")) {
                lValueOf3 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "booking_type"));
            }
            c488690IzI2.LJIIIIZZ = lValueOf3;
            c488690IzI = c488690IzI2;
        }
        c488700IzJ.LIZ = c488690IzI;
        return c488700IzJ;
    }
}
