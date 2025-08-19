package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227911C1q {
    @JvmStatic
    public static C2227901C1p LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C2227901C1p c2227901C1p = new C2227901C1p(json);
        Long lValueOf = null;
        c2227901C1p.LIZ = json.optString("out_order_no", null);
        c2227901C1p.LIZIZ = json.optString(MiPushMessage.KEY_TITLE, null);
        if (json.has("order_system")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "order_system"));
        }
        c2227901C1p.LIZJ = lValueOf;
        return c2227901C1p;
    }
}
