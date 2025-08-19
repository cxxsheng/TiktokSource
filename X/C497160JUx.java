package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497160JUx {
    @JvmStatic
    public static C0JV0 LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C0JV0 c0jv0 = new C0JV0(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
        C497180JUz c497180JUz = null;
        json.optString("err_msg", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            c497180JUz = new C497180JUz(jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("video_format");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
                c497180JUz.LIZ = arrayList;
            }
        }
        c0jv0.LIZIZ = c497180JUz;
        return c0jv0;
    }
}
