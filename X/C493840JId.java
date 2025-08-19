package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493840JId {
    @JvmStatic
    public static C493860JIf LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C493860JIf c493860JIf = new C493860JIf(json);
        C493850JIe c493850JIe = null;
        if (json.has("auth_result")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "auth_result");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"auth_result\")");
            C493850JIe c493850JIe2 = new C493850JIe(JSONObjectProtectorUtils.getBoolean(jSONObject, "allow_auth"), jSONObject);
            c493850JIe2.LIZIZ = jSONObject.optString("show_tips", null);
            if (jSONObject.has("allow_status")) {
                lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "allow_status"));
            } else {
                lValueOf = null;
            }
            c493850JIe2.LIZJ = lValueOf;
            c493850JIe2.LIZLLL = jSONObject.optString("allow_msg", null);
            c493850JIe = c493850JIe2;
        }
        c493860JIf.LIZ = c493850JIe;
        return c493860JIf;
    }
}
