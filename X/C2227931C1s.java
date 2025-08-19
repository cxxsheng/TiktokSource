package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227931C1s {
    @JvmStatic
    public static C2227961C1v LIZ(JSONObject json) {
        Boolean boolValueOf;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C2227961C1v c2227961C1v = new C2227961C1v(json);
        Long lValueOf2 = null;
        if (json.has("can_comment")) {
            boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "can_comment"));
        } else {
            boolValueOf = null;
        }
        c2227961C1v.LIZ = boolValueOf;
        if (json.has("can_comment_time")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "can_comment_time"));
        } else {
            lValueOf = null;
        }
        c2227961C1v.LIZIZ = lValueOf;
        c2227961C1v.LIZJ = json.optString("order_title", null);
        if (json.has("order_system")) {
            lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "order_system"));
        }
        c2227961C1v.LIZLLL = lValueOf2;
        return c2227961C1v;
    }
}
