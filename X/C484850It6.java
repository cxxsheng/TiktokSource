package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0It6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484850It6 {
    @JvmStatic
    public static C478430Iik LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "userInfo");
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"userInfo\")");
        String nickNamePm = JSONObjectProtectorUtils.getString(jSONObject2, "nickName");
        Intrinsics.checkNotNullExpressionValue(nickNamePm, "nickNamePm");
        if (nickNamePm.length() == 0) {
            throw new RespParamError("server data:nickName is empty!");
        }
        String avatarUrlPm = JSONObjectProtectorUtils.getString(jSONObject2, "avatarUrl");
        Intrinsics.checkNotNullExpressionValue(avatarUrlPm, "avatarUrlPm");
        if (avatarUrlPm.length() == 0) {
            throw new RespParamError("server data:avatarUrl is empty!");
        }
        C484890ItA c484890ItA = new C484890ItA(nickNamePm, avatarUrlPm, jSONObject2);
        if (jSONObject2.has("gender")) {
            JSONObjectProtectorUtils.getLong(jSONObject2, "gender");
        }
        jSONObject2.optString("city", null);
        jSONObject2.optString("province", null);
        jSONObject2.optString("country", null);
        jSONObject2.optString("language", null);
        String rawDataPm = JSONObjectProtectorUtils.getString(jSONObject, "rawData");
        Intrinsics.checkNotNullExpressionValue(rawDataPm, "rawDataPm");
        if (rawDataPm.length() == 0) {
            throw new RespParamError("server data:rawData is empty!");
        }
        C484880It9 c484880It9 = new C484880It9(c484890ItA, rawDataPm, jSONObject);
        c484880It9.LIZJ = jSONObject.optString("signature", null);
        c484880It9.LIZLLL = jSONObject.optString("encryptedData", null);
        c484880It9.LJ = jSONObject.optString("iv", null);
        c484880It9.LJFF = jSONObject.optString("cloudId", null);
        C478430Iik c478430Iik = new C478430Iik(c484880It9, json);
        json.optString("err_tips", null);
        return c478430Iik;
    }
}
