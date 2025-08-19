package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479960IlD {
    @JvmStatic
    public static C479990IlG LIZ(JSONObject json) {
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
            arrayList.add(C479950IlC.LIZ(jSONObject2));
        }
        C479990IlG c479990IlG = new C479990IlG(new C479970IlE(arrayList, jSONObject), json);
        json.optString("err_tips", null);
        return c479990IlG;
    }
}
