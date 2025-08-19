package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ide, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475270Ide {
    @JvmStatic
    public static C475280Idf LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C475260Idd c475260Idd = new C475260Idd(jSONObject);
        jSONObject.optString("backend_features", null);
        jSONObject.optString("scene_list", null);
        return new C475280Idf(c475260Idd, json);
    }
}
