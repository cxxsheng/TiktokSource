package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478380Iif {
    @JvmStatic
    public static C478390Iig LIZ(JSONObject json) {
        C478400Iih c478400Iih;
        Intrinsics.checkNotNullParameter(json, "json");
        C478390Iig c478390Iig = new C478390Iig(json);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            c478400Iih = new C478400Iih(JSONObjectProtectorUtils.getLong(jSONObject, "auth_status"), jSONObject);
        } else {
            c478400Iih = null;
        }
        c478390Iig.LIZ = c478400Iih;
        return c478390Iig;
    }
}
