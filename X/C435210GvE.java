package X;

import com.GlobalProxyLancet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435210GvE {
    public static JSONObject LIZ(JSONObject jSONObject, JSONObject jSONObject2, Integer num) throws JSONException {
        int iIntValue;
        if (num != null && num.intValue() == 0) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        if (num != null && num.intValue() > 0) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 2;
        }
        if (iIntValue == 1) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "config.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject.get(next));
            }
        } else {
            Iterator<String> itKeys2 = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "config.keys()");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Object obj = jSONObject.get(next2);
                if (jSONObject2.has(next2)) {
                    Object obj2 = jSONObject2.get(next2);
                    if ((obj2 instanceof JSONObject) && (obj instanceof JSONObject)) {
                        jSONObject3.put(next2, LIZ((JSONObject) obj, (JSONObject) obj2, Integer.valueOf(iIntValue - 1)));
                    } else if ((obj2 instanceof JSONArray) && (obj instanceof JSONArray)) {
                        JSONArray jSONArray = (JSONArray) obj2;
                        JSONArray jSONArray2 = (JSONArray) obj;
                        JSONArray jSONArray3 = new JSONArray();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            jSONArray3.put(jSONArray.get(i));
                        }
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            jSONArray3.put(jSONArray2.get(i2));
                        }
                        jSONObject3.put(next2, jSONArray3);
                    } else {
                        jSONObject3.put(next2, obj);
                    }
                } else {
                    jSONObject3.put(next2, obj);
                }
            }
        }
        return jSONObject3;
    }
}
