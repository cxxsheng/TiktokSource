package com.bytedance.android.live.network.gson;

import X.C1430970nES;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public final class LazyExtraJsonAdapter implements JsonDeserializer<C1430970nES> {
    @Override // com.google.gson.JsonDeserializer
    public final C1430970nES deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return new C1430970nES(jsonElement, null);
    }
}
