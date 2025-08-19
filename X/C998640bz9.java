package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0bz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998640bz9 {
    public static final C960910b0I LIZ(JSONObject jSONObject) {
        int i;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                String strOptString = jSONObject2.optString("url");
                if (strOptString != null && strOptString.length() != 0) {
                    String strOptString2 = jSONObject2.optString("url");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString2, "item.optString(\"url\")");
                    int iOptInt = jSONObject2.optInt("priority", 0);
                    if (iOptInt != 0) {
                        if (iOptInt != 1) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                    arrayList.add(new C962010b24(strOptString2, i, jSONObject2.optBoolean("serial", false), jSONObject2.optBoolean("enableMemory", true)));
                }
            }
        }
        return new C960910b0I(arrayList);
    }
}
