package com.bytedance.android.live.network.gson;

import X.C1478160oSZ;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes25.dex */
public final class LazyDataJsonAdapter implements JsonDeserializer<List<C1478160oSZ>> {
    @Override // com.google.gson.JsonDeserializer
    public final List<C1478160oSZ> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return CollectionsKt__CollectionsKt.mutableListOf(new C1478160oSZ(jsonElement, null));
    }
}
