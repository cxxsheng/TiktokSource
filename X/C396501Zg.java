package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C396501Zg {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object value = jsonArray.get(i);
            if (value instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZIZ((JSONObject) value);
            } else if (value instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZ((JSONArray) value);
            }
            Intrinsics.checkNotNullExpressionValue(value, "when (value) {\n         …se -> value\n            }");
            arrayList.add(value);
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jsonObject.get(key);
            Intrinsics.checkNotNullExpressionValue(key, "key");
            if (value instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZIZ((JSONObject) value);
            } else if (value instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZ((JSONArray) value);
            }
            Intrinsics.checkNotNullExpressionValue(value, "when (value) {\n         …se -> value\n            }");
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }
}
