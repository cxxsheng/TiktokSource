package com.bytedance.android.live.gson;

import X.InterfaceC2479609gt;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LynxPassthroughSaasAdapter implements JsonSerializer<InterfaceC2479609gt> {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JsonElement jsonElement, JsonElement jsonElement2) {
        if (jsonElement.isJsonObject() && jsonElement2.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonObject asJsonObject2 = jsonElement2.getAsJsonObject();
            Set<String> setKeySet = asJsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                JsonElement jsonElement3 = asJsonObject.get(str);
                asJsonObject2.add(str, jsonElement3.deepCopy());
                Intrinsics.areEqual(str, str);
                if (jsonElement3.isJsonObject()) {
                    Intrinsics.checkNotNull(jsonElement3);
                    JsonElement jsonElement4 = asJsonObject2.get(str);
                    Intrinsics.checkNotNullExpressionValue(jsonElement4, "get(...)");
                    LIZ(jsonElement3, jsonElement4);
                }
            }
        }
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(InterfaceC2479609gt src, Type typeOfSrc, JsonSerializationContext context) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(GsonHelper.get(), src);
        JsonObject jsonObject = new JsonObject();
        typeOfSrc.getClass();
        Intrinsics.checkNotNull(jsonTree);
        LIZ(jsonTree, jsonObject);
        return jsonObject;
    }
}
