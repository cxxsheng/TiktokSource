package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02GQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GQ {
    public final Set<String> LIZ;
    public final HashMap<String, List<List<String>>> LIZIZ;
    public final HashMap<String, List<HashMap<String, String>>> LIZJ;

    public C02GQ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = new LinkedHashSet();
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("events");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String e = jSONArrayOptJSONArray.optString(i);
                if (e != null && e.length() != 0) {
                    Set<String> set = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(e, "e");
                    set.add(e);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("param_keys");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(key);
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i2);
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray3 != null) {
                            int length3 = jSONArrayOptJSONArray3.length();
                            for (int i3 = 0; i3 < length3; i3++) {
                                String value = jSONArrayOptJSONArray3.optString(i3);
                                if (value != null && value.length() != 0) {
                                    Intrinsics.checkNotNullExpressionValue(value, "value");
                                    arrayList2.add(value);
                                }
                            }
                        }
                        arrayList.add(arrayList2);
                    }
                }
                HashMap<String, List<List<String>>> map = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, arrayList);
            }
        }
        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("param_key_values");
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "it.keys()");
            while (itKeys2.hasNext()) {
                String key2 = itKeys2.next();
                ArrayList arrayList3 = new ArrayList();
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray(key2);
                if (jSONArrayOptJSONArray4 != null) {
                    int length4 = jSONArrayOptJSONArray4.length();
                    for (int i4 = 0; i4 < length4; i4++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray4.optJSONObject(i4);
                        HashMap map2 = new HashMap();
                        if (jSONObjectOptJSONObject3 != null) {
                            Iterator<String> itKeys3 = jSONObjectOptJSONObject3.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys3, "v.keys()");
                            while (itKeys3.hasNext()) {
                                String k = itKeys3.next();
                                Intrinsics.checkNotNullExpressionValue(k, "k");
                                String strOptString = jSONObjectOptJSONObject3.optString(k);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "v.optString(k)");
                                map2.put(k, strOptString);
                            }
                        }
                        arrayList3.add(map2);
                    }
                }
                HashMap<String, List<HashMap<String, String>>> map3 = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                map3.put(key2, arrayList3);
            }
        }
    }
}
