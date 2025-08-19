package com.benchmark.serializer;

import X.C622602Of;
import com.benchmark.entity.Group;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class GroupSerializer implements JsonSerializer<Group> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Group group, Type type, JsonSerializationContext jsonSerializationContext) {
        return C622602Of.LIZ(group, jsonSerializationContext);
    }
}
