package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477600IhP {
    @JvmStatic
    public static C477620IhR LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C477620IhR c477620IhR = new C477620IhR(json);
        C477630IhS c477630IhS = null;
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C477630IhS c477630IhS2 = new C477630IhS(jSONObject);
            c477630IhS2.LIZ = jSONObject.optString("schema", null);
            c477630IhS = c477630IhS2;
        }
        c477620IhR.LIZ = c477630IhS;
        return c477620IhR;
    }
}
