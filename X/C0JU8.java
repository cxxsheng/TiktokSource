package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JU8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JU8 {
    @JvmStatic
    public static C0JUA LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C0JUA c0jua = new C0JUA(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
        C0JU9 c0ju9 = null;
        json.optString("err_msg", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            c0ju9 = new C0JU9(jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("water_marks");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
                c0ju9.LIZ = arrayList;
            }
        }
        c0jua.LIZIZ = c0ju9;
        return c0jua;
    }
}
