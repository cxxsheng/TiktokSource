package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0It7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484860It7 {
    @JvmStatic
    public static C484910ItC LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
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
        C484900ItB c484900ItB = new C484900ItB(nickNamePm, avatarUrlPm, jSONObject2);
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
        C484870It8 c484870It8 = new C484870It8(c484900ItB, rawDataPm, jSONObject);
        c484870It8.LIZJ = jSONObject.optString("signature", null);
        c484870It8.LIZLLL = jSONObject.optString("encryptedData", null);
        c484870It8.LJ = jSONObject.optString("iv", null);
        c484870It8.LJFF = jSONObject.optString("phoneNumber", null);
        c484870It8.LJI = jSONObject.optString("cloudId", null);
        return new C484910ItC(c484870It8, json);
    }
}
