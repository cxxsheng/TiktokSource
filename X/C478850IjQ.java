package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478850IjQ {
    @JvmStatic
    public static C478860IjR LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C478870IjS c478870IjS = new C478870IjS(JSONObjectProtectorUtils.getBoolean(jSONObject, "need_privacy_phone_confirm"), jSONObject);
        c478870IjS.LIZIZ = jSONObject.optString("schema", null);
        return new C478860IjR(c478870IjS, json);
    }
}
