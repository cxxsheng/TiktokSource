package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ik7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479280Ik7 {
    @JvmStatic
    public static C479290Ik8 LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479300Ik9 c479300Ik9 = new C479300Ik9(jSONObject);
        c479300Ik9.LIZ = jSONObject.optString("status", null);
        C479290Ik8 c479290Ik8 = new C479290Ik8(c479300Ik9, json);
        json.optString("err_tips", null);
        json.optString("message", null);
        return c479290Ik8;
    }
}
