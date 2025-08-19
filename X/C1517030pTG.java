package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517030pTG {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object LIZ(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            JsonObject jsonObject = (JsonObject) jsonElement;
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                JsonElement jsonElement2 = jsonObject.get(str);
                Intrinsics.checkNotNullExpressionValue(jsonElement2, "get(...)");
                javaOnlyMap.put(str, LIZ(jsonElement2));
            }
            return javaOnlyMap;
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (jsonPrimitive.isNumber()) {
                return jsonPrimitive.getAsNumber();
            }
            if (jsonPrimitive.isString()) {
                return jsonPrimitive.getAsString();
            }
            "unsupportable type".toString();
            throw new IllegalStateException("unsupportable type");
        }
        if (jsonElement instanceof JsonArray) {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            for (JsonElement jsonElement3 : (Iterable) jsonElement) {
                Intrinsics.checkNotNull(jsonElement3);
                Object objLIZ = LIZ(jsonElement3);
                if (objLIZ instanceof JavaOnlyArray) {
                    javaOnlyArray.pushArray((WritableArray) objLIZ);
                } else if (objLIZ instanceof JavaOnlyMap) {
                    javaOnlyArray.pushMap((WritableMap) objLIZ);
                } else if (objLIZ instanceof String) {
                    javaOnlyArray.pushString((String) objLIZ);
                } else if (objLIZ instanceof Number) {
                    Number number = (Number) objLIZ;
                    if (StringsKt__StringsKt.contains$default((CharSequence) number.toString(), (CharSequence) ".", false, 2, (Object) null)) {
                        javaOnlyArray.pushDouble(number.doubleValue());
                    } else if (number.longValue() <= 2147483647L && number.longValue() >= -2147483647L) {
                        javaOnlyArray.pushInt(number.intValue());
                    } else {
                        javaOnlyArray.pushLong(number.longValue());
                    }
                } else if (objLIZ instanceof Boolean) {
                    javaOnlyArray.pushBoolean(((Boolean) objLIZ).booleanValue());
                } else {
                    "unsupportable type".toString();
                    throw new IllegalStateException("unsupportable type");
                }
            }
            return javaOnlyArray;
        }
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        "unsupportable json type".toString();
        throw new IllegalStateException("unsupportable json type");
    }
}
