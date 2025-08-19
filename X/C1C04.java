package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C04, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C04 {
    @JvmStatic
    public static C1C05 LIZ(JSONObject json) throws RespParamError {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String idPm = JSONObjectProtectorUtils.getString(jSONObject, "id");
        Intrinsics.checkNotNullExpressionValue(idPm, "idPm");
        if (idPm.length() == 0) {
            throw new RespParamError("server data:id is empty!");
        }
        C2227481Bzz c2227481Bzz = new C2227481Bzz(idPm, JSONObjectProtectorUtils.getLong(jSONObject, "status"), jSONObject);
        if (jSONObject.has("retry_interval")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "retry_interval"));
        } else {
            lValueOf = null;
        }
        c2227481Bzz.LIZJ = lValueOf;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image_url_list");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
            c2227481Bzz.LIZLLL = arrayList;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("text_list");
        if (jSONArrayOptJSONArray2 != null) {
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList2.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i2));
            }
            c2227481Bzz.LJ = arrayList2;
        }
        C1C05 c1c05 = new C1C05(c2227481Bzz, json);
        c1c05.LIZIZ = json.optString("log_id", null);
        return c1c05;
    }
}
