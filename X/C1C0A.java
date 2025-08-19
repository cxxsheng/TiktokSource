package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C0A, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0A {
    @JvmStatic
    public static C1C09 LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C1C09 c1c09 = new C1C09(json);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("styleDetail");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                arrayList.add(C1C0B.LIZ(jSONObject));
            }
            c1c09.LIZIZ = arrayList;
        }
        return c1c09;
    }
}
