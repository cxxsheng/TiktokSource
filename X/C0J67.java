package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J67, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J67 {
    @JvmStatic
    public static C0J68 LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C0J68 c0j68 = new C0J68(JSONObjectProtectorUtils.getBoolean(json, "can_comment"), json);
        if (json.has("err_no")) {
            JSONObjectProtectorUtils.getLong(json, "err_no");
        }
        Long lValueOf2 = null;
        json.optString("err_tips", null);
        json.optString("comment_type", null);
        if (json.has("comment_write_open_type")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "comment_write_open_type"));
        } else {
            lValueOf = null;
        }
        c0j68.LIZIZ = lValueOf;
        c0j68.LIZJ = json.optString("comment_write_open_path", null);
        if (json.has("need_user_stay_time")) {
            lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "need_user_stay_time"));
        }
        c0j68.LIZLLL = lValueOf2;
        return c0j68;
    }
}
