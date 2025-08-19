package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478340Iib {
    @JvmStatic
    public static C478330Iia LIZ(JSONObject json) throws RespParamError {
        boolean z;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String openidPm = JSONObjectProtectorUtils.getString(jSONObject, "openid");
        Intrinsics.checkNotNullExpressionValue(openidPm, "openidPm");
        if (openidPm.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C478350Iic c478350Iic = new C478350Iic(openidPm, jSONObject);
            String openidPm2 = JSONObjectProtectorUtils.getString(json, "openid");
            Intrinsics.checkNotNullExpressionValue(openidPm2, "openidPm");
            if (openidPm2.length() == 0) {
                throw new RespParamError("server data:openid is empty!");
            }
            C478330Iia c478330Iia = new C478330Iia(c478350Iic, openidPm2, json);
            json.optString("err_tips", null);
            return c478330Iia;
        }
        throw new RespParamError("server data:openid is empty!");
    }
}
