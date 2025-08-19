package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478460Iin {
    @JvmStatic
    public static C478440Iil LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C478470Iio c478470Iio = new C478470Iio(JSONObjectProtectorUtils.getBoolean(jSONObject, "isLogin"), jSONObject);
        c478470Iio.LIZIZ = jSONObject.optString("code", null);
        c478470Iio.LIZJ = jSONObject.optString("anonymousCode", null);
        c478470Iio.LIZLLL = jSONObject.optString("session", null);
        c478470Iio.LJ = jSONObject.optString("anonymousid", null);
        c478470Iio.LJFF = jSONObject.optString("open_id", null);
        if (jSONObject.has("session_expires")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "session_expires"));
        } else {
            lValueOf = null;
        }
        c478470Iio.LJI = lValueOf;
        c478470Iio.LJII = jSONObject.optString("cloudCode", null);
        c478470Iio.LJIIIIZZ = jSONObject.optString("cloudAnonymousCode", null);
        C478440Iil c478440Iil = new C478440Iil(c478470Iio, json);
        json.optString("err_tips", null);
        return c478440Iil;
    }
}
