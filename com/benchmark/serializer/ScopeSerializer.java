package com.benchmark.serializer;

import X.C622602Of;
import com.benchmark.entity.Scope;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class ScopeSerializer implements JsonSerializer<Scope> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Scope scope, Type type, JsonSerializationContext jsonSerializationContext) {
        return C622602Of.LIZ(scope, jsonSerializationContext);
    }
}
