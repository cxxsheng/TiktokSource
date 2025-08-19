package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C03, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C03 {
    @JvmStatic
    public static C1C02 LIZ(JSONObject json) throws RespParamError {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "result");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(i1)");
            String idPm = JSONObjectProtectorUtils.getString(jSONObject2, "id");
            Intrinsics.checkNotNullExpressionValue(idPm, "idPm");
            if (idPm.length() == 0) {
                throw new RespParamError("server data:id is empty!");
            }
            C1C01 c1c01 = new C1C01(idPm, JSONObjectProtectorUtils.getLong(jSONObject2, "status"), jSONObject2);
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("image_url_list");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList2.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2));
                }
                c1c01.LIZJ = arrayList2;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("text_list");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                int length3 = jSONArrayOptJSONArray2.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    arrayList3.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i3));
                }
                c1c01.LIZLLL = arrayList3;
            }
            arrayList.add(c1c01);
        }
        C1C00 c1c00 = new C1C00(arrayList, jSONObject);
        if (jSONObject.has("retry_interval")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "retry_interval"));
        } else {
            lValueOf = null;
        }
        c1c00.LIZIZ = lValueOf;
        C1C02 c1c02 = new C1C02(c1c00, json);
        c1c02.LIZIZ = json.optString("log_id", null);
        return c1c02;
    }
}
