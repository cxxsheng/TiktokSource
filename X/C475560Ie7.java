package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ie7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475560Ie7 {
    @JvmStatic
    public static C474470IcM LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        C474470IcM c474470IcM = new C474470IcM(json);
        if (json.has("err_no")) {
            JSONObjectProtectorUtils.getLong(json, "err_no");
        }
        C474480IcN c474480IcN = null;
        json.optString("err_tips", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            String accessKeyIdPm = JSONObjectProtectorUtils.getString(jSONObject, "AccessKeyId");
            Intrinsics.checkNotNullExpressionValue(accessKeyIdPm, "accessKeyIdPm");
            if (accessKeyIdPm.length() == 0) {
                throw new RespParamError("server data:AccessKeyId is empty!");
            }
            String secretAccessKeyPm = JSONObjectProtectorUtils.getString(jSONObject, "SecretAccessKey");
            Intrinsics.checkNotNullExpressionValue(secretAccessKeyPm, "secretAccessKeyPm");
            if (secretAccessKeyPm.length() == 0) {
                throw new RespParamError("server data:SecretAccessKey is empty!");
            }
            String serviceIDPm = JSONObjectProtectorUtils.getString(jSONObject, "ServiceID");
            Intrinsics.checkNotNullExpressionValue(serviceIDPm, "serviceIDPm");
            if (serviceIDPm.length() == 0) {
                throw new RespParamError("server data:ServiceID is empty!");
            }
            String sessionTokenPm = JSONObjectProtectorUtils.getString(jSONObject, "SessionToken");
            Intrinsics.checkNotNullExpressionValue(sessionTokenPm, "sessionTokenPm");
            if (sessionTokenPm.length() == 0) {
                throw new RespParamError("server data:SessionToken is empty!");
            }
            c474480IcN = new C474480IcN(accessKeyIdPm, secretAccessKeyPm, serviceIDPm, sessionTokenPm, jSONObject);
        }
        c474470IcM.LIZ = c474480IcN;
        return c474470IcM;
    }
}
