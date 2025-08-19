package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ijq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479110Ijq {
    @JvmStatic
    public static C479120Ijr LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        long j = JSONObjectProtectorUtils.getLong(json, "err_no");
        String errtipsPm = JSONObjectProtectorUtils.getString(json, "err_tips");
        Intrinsics.checkNotNullExpressionValue(errtipsPm, "errtipsPm");
        if (errtipsPm.length() == 0) {
            throw new RespParamError("server data:err_tips is empty!");
        }
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479130Ijs c479130Ijs = new C479130Ijs(jSONObject);
        c479130Ijs.LIZ = jSONObject.optString(MiPushMessage.KEY_TITLE, null);
        c479130Ijs.LIZIZ = jSONObject.optString("share_extra", null);
        C479120Ijr c479120Ijr = new C479120Ijr(j, errtipsPm, c479130Ijs, json);
        json.optString("message", null);
        return c479120Ijr;
    }
}
