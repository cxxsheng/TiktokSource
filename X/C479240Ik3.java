package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ik3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479240Ik3 {
    @JvmStatic
    public static C479260Ik5 LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String uriPm = JSONObjectProtectorUtils.getString(jSONObject, "uri");
        Intrinsics.checkNotNullExpressionValue(uriPm, "uriPm");
        if (uriPm.length() == 0) {
            throw new RespParamError("server data:uri is empty!");
        }
        String imageurlPm = JSONObjectProtectorUtils.getString(jSONObject, "image_url");
        Intrinsics.checkNotNullExpressionValue(imageurlPm, "imageurlPm");
        if (imageurlPm.length() == 0) {
            throw new RespParamError("server data:image_url is empty!");
        }
        C479260Ik5 c479260Ik5 = new C479260Ik5(new C479250Ik4(uriPm, imageurlPm, jSONObject), json);
        json.optString("err_tips", null);
        json.optString("message", null);
        return c479260Ik5;
    }
}
