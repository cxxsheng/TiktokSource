package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478300IiX {
    @JvmStatic
    public static C478310IiY LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String signaturePm = JSONObjectProtectorUtils.getString(jSONObject, "signature");
        Intrinsics.checkNotNullExpressionValue(signaturePm, "signaturePm");
        if (signaturePm.length() == 0) {
            throw new RespParamError("server data:signature is empty!");
        }
        String encrypteddataPm = JSONObjectProtectorUtils.getString(jSONObject, "encrypted_data");
        Intrinsics.checkNotNullExpressionValue(encrypteddataPm, "encrypteddataPm");
        if (encrypteddataPm.length() == 0) {
            throw new RespParamError("server data:encrypted_data is empty!");
        }
        String ivPm = JSONObjectProtectorUtils.getString(jSONObject, "iv");
        Intrinsics.checkNotNullExpressionValue(ivPm, "ivPm");
        if (ivPm.length() == 0) {
            throw new RespParamError("server data:iv is empty!");
        }
        C478290IiW c478290IiW = new C478290IiW(signaturePm, encrypteddataPm, ivPm, jSONObject);
        c478290IiW.LIZLLL = jSONObject.optString("safe_code", null);
        c478290IiW.LJ = jSONObject.optString("cloudId", null);
        return new C478310IiY(c478290IiW, json);
    }
}
