package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718002kR {
    public static final void LIZ(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        try {
            synchronized (jsonObject) {
                JsonElement jsonElement = jsonObject.get("signature");
                Intrinsics.checkExpressionValueIsNotNull(jsonElement, "obj.get(\"signature\")");
                String strC = O.C(" signature: ", jsonElement.getAsString());
                JsonElement strategies = jsonObject.get("strategy_set");
                Intrinsics.checkExpressionValueIsNotNull(strategies, "strategies");
                Set<Map.Entry<String, JsonElement>> setEntrySet = strategies.getAsJsonObject().entrySet();
                Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "strategies.asJsonObject.entrySet()");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object value = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                    JsonObject asJsonObject = ((JsonElement) value).getAsJsonObject();
                    if (!asJsonObject.has("sub_signature")) {
                        String strMd5Hex = DigestUtils.md5Hex(((JsonElement) entry.getValue()).toString());
                        Intrinsics.checkExpressionValueIsNotNull(strMd5Hex, "DigestUtils.md5Hex(it.value.toString())");
                        String string = StringsKt__StringsKt.trim((CharSequence) strMd5Hex).toString();
                        new StringBuilder();
                        strC = O.C(strC, "; ", (String) entry.getKey(), ", calculate sub_signature: ", string);
                        asJsonObject.addProperty("sub_signature", string);
                    } else {
                        new StringBuilder();
                        String str = (String) entry.getKey();
                        JsonElement jsonElement2 = asJsonObject.get("sub_signature");
                        Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "strategy.get(\"sub_signature\")");
                        strC = O.C(strC, "; ", str, ", sub_signature: ", jsonElement2.getAsString());
                    }
                }
                jsonObject.toString();
            }
            Result.m1866constructorimpl(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.UtilsKt", "calculateSignature", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZIZ(JsonArray jsonArray, Function1<? super JsonObject, Unit> function1) {
        synchronized (jsonArray) {
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement it2 = it.next();
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                if (it2.isJsonObject()) {
                    JsonObject asJsonObject = it2.getAsJsonObject();
                    Intrinsics.checkExpressionValueIsNotNull(asJsonObject, "it.asJsonObject");
                    LIZJ(asJsonObject, function1);
                } else if (it2.isJsonArray()) {
                    JsonArray asJsonArray = it2.getAsJsonArray();
                    Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "it.asJsonArray");
                    LIZIZ(asJsonArray, function1);
                }
            }
        }
    }

    public static final void LIZJ(JsonObject jsonObject, Function1<? super JsonObject, Unit> function1) {
        synchronized (jsonObject) {
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "obj.entrySet()");
            Iterator<T> it = setEntrySet.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((String) entry.getKey()).equals("cel")) {
                    Object value = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                    if (((JsonElement) value).isJsonPrimitive()) {
                        Object value2 = entry.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value2, "it.value");
                        JsonPrimitive asJsonPrimitive = ((JsonElement) value2).getAsJsonPrimitive();
                        Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive, "it.value.asJsonPrimitive");
                        if (asJsonPrimitive.isString()) {
                            z = true;
                        }
                    }
                }
                Object value3 = entry.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value3, "it.value");
                if (((JsonElement) value3).isJsonObject()) {
                    Object value4 = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value4, "it.value");
                    JsonObject asJsonObject = ((JsonElement) value4).getAsJsonObject();
                    Intrinsics.checkExpressionValueIsNotNull(asJsonObject, "it.value.asJsonObject");
                    LIZJ(asJsonObject, function1);
                } else {
                    Object value5 = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value5, "it.value");
                    if (((JsonElement) value5).isJsonArray()) {
                        Object value6 = entry.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value6, "it.value");
                        JsonArray asJsonArray = ((JsonElement) value6).getAsJsonArray();
                        Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "it.value.asJsonArray");
                        LIZIZ(asJsonArray, function1);
                    }
                }
            }
            if (z) {
                function1.invoke(jsonObject);
            }
        }
    }
}
