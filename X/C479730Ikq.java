package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ikq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479730Ikq {
    @JvmStatic
    public static C479750Iks LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C479750Iks c479750Iks = new C479750Iks(json);
        C479740Ikr c479740Ikr = null;
        Long lValueOf = null;
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C479740Ikr c479740Ikr2 = new C479740Ikr(jSONObject);
            if (jSONObject.has("status")) {
                lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "status"));
            }
            c479740Ikr2.LIZ = lValueOf;
            c479740Ikr = c479740Ikr2;
        }
        c479750Iks.LIZ = c479740Ikr;
        return c479750Iks;
    }
}
