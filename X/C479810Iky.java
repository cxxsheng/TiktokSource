package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479810Iky {
    @JvmStatic
    public static C479820Ikz LIZ(JSONObject json) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479830Il0 c479830Il0 = new C479830Il0(JSONObjectProtectorUtils.getBoolean(jSONObject, "debug_ok"), jSONObject);
        if (jSONObject.has("is_sandbox")) {
            boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "is_sandbox"));
        } else {
            boolValueOf = null;
        }
        c479830Il0.LIZIZ = boolValueOf;
        return new C479820Ikz(c479830Il0, json);
    }
}
