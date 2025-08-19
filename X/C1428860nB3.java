package X;

import com.bytedance.android.annie.service.data.DataProviderService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428860nB3 {
    public static Pair LIZIZ(String keyParam) {
        Intrinsics.checkNotNullParameter(keyParam, "keyParam");
        Iterator it = ((ConcurrentHashMap) C1428430nAM.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) keyParam, new char[]{((Character) ((Map.Entry) it.next()).getKey()).charValue()}, false, 2, 2, (Object) null);
            if (((ConcurrentHashMap) C1428430nAM.LIZIZ).containsKey(listSplit$default.get(0))) {
                if (listSplit$default.size() == 1) {
                    return new Pair(listSplit$default.get(0), "");
                }
                return new Pair(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        return null;
    }

    public static JsonObject LIZ(JsonObject jsonObject, JsonObject jsonObject2) {
        Set<String> setKeySet = jsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet()");
        for (String str : setKeySet) {
            JsonElement thisValue = jsonObject.get(str);
            JsonElement targetValue = jsonObject2.get(str);
            if (thisValue instanceof JsonObject) {
                if (targetValue instanceof JsonObject) {
                    DataProviderService.ImitateRedisEngine imitateRedisEngine = DataProviderService.LJI;
                    Intrinsics.checkNotNullExpressionValue(thisValue, "thisValue");
                    Intrinsics.checkNotNullExpressionValue(targetValue, "targetValue");
                    JsonObject jsonObject3 = (JsonObject) targetValue;
                    LIZ((JsonObject) thisValue, jsonObject3);
                    jsonObject2.add(str, jsonObject3);
                } else {
                    jsonObject2.add(str, thisValue);
                }
            } else if (thisValue instanceof JsonArray) {
                if (targetValue instanceof JsonArray) {
                    JsonArray jsonArray = new JsonArray();
                    jsonArray.addAll((JsonArray) targetValue);
                    jsonArray.addAll((JsonArray) thisValue);
                    jsonObject2.add(str, jsonArray);
                } else {
                    jsonObject2.add(str, thisValue);
                }
            } else {
                jsonObject2.add(str, thisValue);
            }
        }
        return jsonObject2;
    }
}
