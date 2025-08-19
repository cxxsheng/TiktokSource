package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.01yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C553001yv {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object LIZ(JsonElement jsonElement, boolean z) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10)), 16));
            for (Object obj : setKeySet) {
                JsonElement jsonElement2 = jsonObject.get((String) obj);
                Intrinsics.checkNotNullExpressionValue(jsonElement2, "get(...)");
                linkedHashMap.put(obj, LIZ(jsonElement2, z));
            }
            return linkedHashMap;
        }
        if (jsonElement instanceof JsonArray) {
            Iterable<JsonElement> iterable = (Iterable) jsonElement;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (JsonElement jsonElement3 : iterable) {
                Intrinsics.checkNotNull(jsonElement3);
                arrayList.add(LIZ(jsonElement3, z));
            }
            return arrayList;
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (jsonPrimitive.isNumber()) {
                BigDecimal asBigDecimal = jsonPrimitive.getAsBigDecimal();
                if (asBigDecimal.stripTrailingZeros().scale() == 0) {
                    long jLongValue = asBigDecimal.longValue();
                    if (jLongValue < 2147483647L && jLongValue > -2147483648L) {
                        return Integer.valueOf((int) jLongValue);
                    }
                    return String.valueOf(jLongValue);
                }
                return Double.valueOf(asBigDecimal.doubleValue());
            }
            return jsonPrimitive.getAsString();
        }
        return null;
    }
}
