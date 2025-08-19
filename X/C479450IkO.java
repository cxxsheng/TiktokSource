package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479450IkO {
    @JvmStatic
    public static C479520IkV LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        long j = JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479500IkT c479500IkT = new C479500IkT(jSONObject);
        c479500IkT.LIZ = jSONObject.optString("token", null);
        c479500IkT.LIZIZ = jSONObject.optString("ug_url", null);
        c479500IkT.LIZJ = jSONObject.optString(MiPushMessage.KEY_TITLE, null);
        c479500IkT.LIZLLL = jSONObject.optString(MiPushMessage.KEY_DESC, null);
        c479500IkT.LJ = jSONObject.optString("image_url", null);
        c479500IkT.LJFF = jSONObject.optString("mini_image_url", null);
        c479500IkT.LJI = jSONObject.optString("share_extra", null);
        if (jSONObject.has("im_share_type")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "im_share_type"));
        } else {
            lValueOf = null;
        }
        c479500IkT.LJII = lValueOf;
        C479520IkV c479520IkV = new C479520IkV(j, c479500IkT, json);
        json.optString("err_tips", null);
        c479520IkV.LIZJ = json.optString("message", null);
        return c479520IkV;
    }
}
