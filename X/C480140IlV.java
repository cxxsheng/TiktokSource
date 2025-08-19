package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480140IlV {
    @JvmStatic
    public static C480160IlX LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C480160IlX c480160IlX = new C480160IlX(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
        C480180IlZ c480180IlZ = null;
        json.optString("err_tips", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            JSONObject resultsPm = JSONObjectProtectorUtils.getJSONObject(jSONObject, "results");
            Intrinsics.checkNotNullExpressionValue(resultsPm, "resultsPm");
            c480180IlZ = new C480180IlZ(resultsPm, jSONObject);
        }
        c480160IlX.LIZIZ = c480180IlZ;
        return c480160IlX;
    }
}
