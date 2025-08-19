package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478900IjV {
    @JvmStatic
    public static C478910IjW LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C478910IjW c478910IjW = new C478910IjW(json);
        c478910IjW.LIZ = json.optString("data", null);
        if (json.has("err_no")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "err_no"));
        } else {
            lValueOf = null;
        }
        c478910IjW.LIZIZ = lValueOf;
        c478910IjW.LIZJ = json.optString("err_msg", null);
        return c478910IjW;
    }
}
