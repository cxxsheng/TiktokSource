package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478520Iit {
    @JvmStatic
    public static C478540Iiv LIZ(JSONObject json) throws RespParamError {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(json, "json");
        C478540Iiv c478540Iiv = new C478540Iiv(json);
        C478530Iiu c478530Iiu = null;
        Boolean boolValueOf = null;
        if (json.has("data")) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"data\")");
            String encrypteddataPm = JSONObjectProtectorUtils.getString(jSONObject2, "encrypted_data");
            Intrinsics.checkNotNullExpressionValue(encrypteddataPm, "encrypteddataPm");
            if (encrypteddataPm.length() == 0) {
                throw new RespParamError("server data:encrypted_data is empty!");
            }
            String ivPm = JSONObjectProtectorUtils.getString(jSONObject2, "iv");
            Intrinsics.checkNotNullExpressionValue(ivPm, "ivPm");
            if (ivPm.length() == 0) {
                throw new RespParamError("server data:iv is empty!");
            }
            C478530Iiu c478530Iiu2 = new C478530Iiu(encrypteddataPm, ivPm, jSONObject2);
            c478530Iiu2.LIZJ = jSONObject2.optString("phone_number", null);
            c478530Iiu2.LIZLLL = jSONObject2.optString("cloudId", null);
            c478530Iiu2.LJ = jSONObject2.optString("safe_code", null);
            if (jSONObject2.has("clue")) {
                jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "clue");
            } else {
                jSONObject = null;
            }
            c478530Iiu2.LJFF = jSONObject;
            if (jSONObject2.has("need_second_confirm")) {
                boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject2, "need_second_confirm"));
            }
            c478530Iiu2.LJI = boolValueOf;
            c478530Iiu = c478530Iiu2;
        }
        c478540Iiv.LIZ = c478530Iiu;
        return c478540Iiv;
    }
}
