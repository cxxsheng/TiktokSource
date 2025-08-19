package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474420IcH {
    @JvmStatic
    public static C474410IcG LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C474410IcG c474410IcG = new C474410IcG(json);
        Long lValueOf = null;
        c474410IcG.LIZ = json.optString("err_msg", null);
        if (json.has("err_no")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "err_no"));
        }
        c474410IcG.LIZIZ = lValueOf;
        if (json.has("data")) {
            JSONObjectProtectorUtils.getJSONObject(json, "data");
        }
        return c474410IcG;
    }
}
