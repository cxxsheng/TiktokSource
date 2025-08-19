package com.benchmark.serializer;

import X.C622602Of;
import com.benchmark.entity.ABMockModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class ABMockSerializer implements JsonSerializer<ABMockModel> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(ABMockModel aBMockModel, Type type, JsonSerializationContext jsonSerializationContext) {
        return C622602Of.LIZ(aBMockModel, jsonSerializationContext);
    }
}
