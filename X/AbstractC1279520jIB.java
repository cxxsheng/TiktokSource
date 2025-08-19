package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0jIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1279520jIB {
    public abstract boolean LIZ(C1389610m9k c1389610m9k);

    public abstract String LIZIZ(C1389610m9k c1389610m9k);

    public static void LIZJ(JsonObject jsonObject, String str) {
        Map<String, String> defaultMapForMoment;
        if (jsonObject == null) {
            return;
        }
        Unit unit = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "moment", false, 2, (Object) null)) {
            defaultMapForMoment = AnonymousClass1164.LIZIZ.getDefaultMapForMoment();
        } else {
            defaultMapForMoment = null;
        }
        try {
            Set<String> setKeySet = jsonObject.keySet();
            if (setKeySet != null) {
                for (String str2 : setKeySet) {
                    JsonElement jsonElement = jsonObject.get(str2);
                    if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
                        jsonObject.addProperty(str2, AnonymousClass1164.LIZIZ.replaceBrand(jsonElement.getAsString(), defaultMapForMoment));
                    } else if (jsonElement.isJsonObject()) {
                        LIZJ(jsonElement.getAsJsonObject(), str);
                    } else if (jsonElement.isJsonArray()) {
                        Intrinsics.checkNotNull(jsonElement);
                        LIZLLL(str, jsonElement, defaultMapForMoment);
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.per.description.v2.fet.BasePermissionConfigFetcher", "replaceBrand", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZLLL(String str, JsonElement jsonElement, Map map) {
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        Intrinsics.checkNotNull(asJsonArray);
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(asJsonArray)) {
            if (((JsonElement) indexedValue.getValue()).isJsonObject()) {
                LIZJ(((JsonElement) indexedValue.getValue()).getAsJsonObject(), str);
            } else if (((JsonElement) indexedValue.getValue()).isJsonPrimitive() && ((JsonElement) indexedValue.getValue()).getAsJsonPrimitive().isString()) {
                asJsonArray.set(indexedValue.getIndex(), new JsonPrimitive(AnonymousClass1164.LIZIZ.replaceBrand(((JsonElement) indexedValue.getValue()).getAsString(), map)));
            }
        }
    }
}
