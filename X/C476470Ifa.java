package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ifa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476470Ifa {
    @JvmStatic
    public static C476460IfZ LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        return new C476460IfZ(new C476480Ifb(jSONObject, JSONObjectProtectorUtils.getLong(jSONObject, "user_type"), JSONObjectProtectorUtils.getBoolean(jSONObject, "is_visible")), json);
    }
}
