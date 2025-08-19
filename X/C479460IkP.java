package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479460IkP {
    @JvmStatic
    public static C479510IkU LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        long j = JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479490IkS c479490IkS = new C479490IkS(jSONObject);
        c479490IkS.LIZIZ = jSONObject.optString("token", null);
        c479490IkS.LIZJ = jSONObject.optString("ug_url", null);
        c479490IkS.LIZLLL = jSONObject.optString(MiPushMessage.KEY_TITLE, null);
        c479490IkS.LJ = jSONObject.optString(MiPushMessage.KEY_DESC, null);
        c479490IkS.LJFF = jSONObject.optString("image_url", null);
        c479490IkS.LJI = jSONObject.optString("mini_image_url", null);
        c479490IkS.LJII = jSONObject.optString("share_extra", null);
        if (jSONObject.has("im_share_type")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "im_share_type"));
        } else {
            lValueOf = null;
        }
        c479490IkS.LJIIIIZZ = lValueOf;
        C479510IkU c479510IkU = new C479510IkU(j, c479490IkS, json);
        json.optString("err_tips", null);
        c479510IkU.LIZLLL = json.optString("message", null);
        return c479510IkU;
    }
}
