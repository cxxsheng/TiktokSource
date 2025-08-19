package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479560IkZ {
    @JvmStatic
    public static C479580Ikb LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479570Ika c479570Ika = new C479570Ika(jSONObject);
        c479570Ika.LIZ = jSONObject.optString(MiPushMessage.KEY_TITLE, null);
        c479570Ika.LIZIZ = jSONObject.optString(MiPushMessage.KEY_DESC, null);
        c479570Ika.LIZJ = jSONObject.optString("image_url", null);
        C479580Ikb c479580Ikb = new C479580Ikb(c479570Ika, json);
        json.optString("err_tips", null);
        json.optString("message", null);
        return c479580Ikb;
    }
}
