package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475930Iei {
    @JvmStatic
    public static C475940Iej LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C475940Iej c475940Iej = new C475940Iej(json);
        C475950Iek c475950Iek = null;
        json.optString("err_msg", null);
        if (json.has("err_no")) {
            JSONObjectProtectorUtils.getLong(json, "err_no");
        }
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            c475950Iek = new C475950Iek(JSONObjectProtectorUtils.getBoolean(jSONObject, "is_get"), jSONObject);
        }
        c475940Iej.LIZ = c475950Iek;
        return c475940Iej;
    }
}
