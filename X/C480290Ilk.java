package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ilk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480290Ilk {
    @JvmStatic
    public static C480300Ill LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C480300Ill c480300Ill = new C480300Ill(json);
        if (json.has("err_no")) {
            JSONObjectProtectorUtils.getLong(json, "err_no");
        }
        C480310Ilm c480310Ilm = null;
        json.optString("err_tips", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            c480310Ilm = new C480310Ilm(JSONObjectProtectorUtils.getBoolean(jSONObject, "is_valid"), jSONObject);
        }
        c480300Ill.LIZ = c480310Ilm;
        return c480300Ill;
    }
}
