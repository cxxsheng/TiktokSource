package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Igq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477250Igq {
    @JvmStatic
    public static C477260Igr LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        long j = JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C477270Igs c477270Igs = new C477270Igs(jSONObject);
        c477270Igs.LIZ = jSONObject.optString(MiPushMessage.KEY_CONTENT, null);
        C477260Igr c477260Igr = new C477260Igr(j, c477270Igs, json);
        json.optString("err_tips", null);
        c477260Igr.LIZJ = json.optString("message", null);
        return c477260Igr;
    }
}
