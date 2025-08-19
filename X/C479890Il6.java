package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Il6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479890Il6 {
    @JvmStatic
    public static C479900Il7 LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "app_test_infos");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(i1)");
            String versionPm = JSONObjectProtectorUtils.getString(jSONObject2, "version");
            Intrinsics.checkNotNullExpressionValue(versionPm, "versionPm");
            if (versionPm.length() == 0) {
                throw new RespParamError("server data:version is empty!");
            }
            C479920Il9 c479920Il9 = new C479920Il9(versionPm, jSONObject2);
            if (jSONObject2.has("has_audit")) {
                JSONObjectProtectorUtils.getLong(jSONObject2, "has_audit");
            }
            jSONObject2.optString("tag", null);
            arrayList.add(c479920Il9);
        }
        C479900Il7 c479900Il7 = new C479900Il7(new C479910Il8(arrayList, jSONObject), json);
        json.optString("err_tips", null);
        return c479900Il7;
    }
}
