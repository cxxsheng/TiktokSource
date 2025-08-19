package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Ii6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478030Ii6 {
    @JvmStatic
    public static C478040Ii7 LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C478050Ii8 c478050Ii8 = new C478050Ii8(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("task_info_list");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i));
            }
        }
        C478040Ii7 c478040Ii7 = new C478040Ii7(c478050Ii8, json);
        json.optString("err_msg", null);
        json.optString("log_id", null);
        return c478040Ii7;
    }
}
