package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475810IeW {
    @JvmStatic
    public static C475830IeY LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C475820IeX c475820IeX = new C475820IeX(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
            c475820IeX.LIZ = arrayList;
        }
        return new C475830IeY(c475820IeX, json);
    }
}
