package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ily, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480430Ily {
    @JvmStatic
    public static C480440Ilz LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C480440Ilz c480440Ilz = new C480440Ilz(json);
        C480450Im0 c480450Im0 = null;
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C480450Im0 c480450Im02 = new C480450Im0(jSONObject);
            c480450Im02.LIZ = jSONObject.optString("url", null);
            c480450Im0 = c480450Im02;
        }
        c480440Ilz.LIZ = c480450Im0;
        return c480440Ilz;
    }
}
