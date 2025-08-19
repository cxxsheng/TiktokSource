package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479770Iku {
    @JvmStatic
    public static C479790Ikw LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C479790Ikw c479790Ikw = new C479790Ikw(json);
        C479780Ikv c479780Ikv = null;
        Long lValueOf = null;
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C479780Ikv c479780Ikv2 = new C479780Ikv(jSONObject);
            if (jSONObject.has("status")) {
                lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "status"));
            }
            c479780Ikv2.LIZ = lValueOf;
            c479780Ikv = c479780Ikv2;
        }
        c479790Ikw.LIZ = c479780Ikv;
        return c479790Ikw;
    }
}
