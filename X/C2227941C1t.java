package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227941C1t {
    @JvmStatic
    public static C2227951C1u LIZ(JSONObject json) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C2227951C1u c2227951C1u = new C2227951C1u(json);
        Long lValueOf = null;
        if (json.has("can_comment")) {
            boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "can_comment"));
        } else {
            boolValueOf = null;
        }
        c2227951C1u.LIZ = boolValueOf;
        if (json.has("can_comment_time")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "can_comment_time"));
        }
        c2227951C1u.LIZIZ = lValueOf;
        return c2227951C1u;
    }
}
