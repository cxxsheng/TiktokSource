package com.benchmark.serializer;

import X.C622602Of;
import com.benchmark.entity.Language;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class LanguageSerializer implements JsonSerializer<Language> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Language language, Type type, JsonSerializationContext jsonSerializationContext) {
        return C622602Of.LIZ(language, jsonSerializationContext);
    }
}
