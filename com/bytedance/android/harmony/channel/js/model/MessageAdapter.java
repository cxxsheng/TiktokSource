package com.bytedance.android.harmony.channel.js.model;

import X.C21136717go;
import X.C21138517h6;
import X.C21138617h7;
import X.C21138717h8;
import X.C21138817h9;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MessageAdapter implements JsonDeserializer<C21136717go>, JsonSerializer<C21136717go> {
    public final HashMap<String, Type> LIZ;
    public final HashMap<Type, String> LIZIZ;

    public MessageAdapter() {
        HashMap<String, Type> map = new HashMap<>();
        this.LIZ = map;
        HashMap<Type, String> map2 = new HashMap<>();
        this.LIZIZ = map2;
        map.put("create_channel", C21138517h6.class);
        map2.put(C21138517h6.class, "create_channel");
        map.put("write_channel", C21138617h7.class);
        map2.put(C21138617h7.class, "write_channel");
        map.put("close_channel", C21138717h8.class);
        map2.put(C21138717h8.class, "close_channel");
        map.put("register_service", C21138817h9.class);
        map2.put(C21138817h9.class, "register_service");
    }

    @Override // com.google.gson.JsonDeserializer
    public final C21136717go deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object next;
        JsonArray operations = jsonElement.getAsJsonObject().getAsJsonArray("operations");
        Intrinsics.checkExpressionValueIsNotNull(operations, "operations");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(operations, 10));
        Iterator<JsonElement> it = operations.iterator();
        while (it.hasNext()) {
            JsonElement element = it.next();
            Intrinsics.checkExpressionValueIsNotNull(element, "element");
            JsonObject asJsonObject = element.getAsJsonObject();
            Set<String> setKeySet = asJsonObject.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "oneOfOperation.keySet()");
            Iterator<T> it2 = setKeySet.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (this.LIZ.containsKey(next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                arrayList.add(jsonDeserializationContext.deserialize(asJsonObject.getAsJsonObject(str), this.LIZ.get(str)));
            } else {
                throw new IllegalArgumentException("object does not match any operation types");
            }
        }
        C21136717go c21136717go = new C21136717go();
        c21136717go.LIZIZ(arrayList);
        return c21136717go;
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(C21136717go c21136717go, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonArray jsonArray = new JsonArray();
        for (Object obj : c21136717go.LIZ()) {
            String str = this.LIZIZ.get(obj.getClass());
            if (str != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add(str, jsonSerializationContext.serialize(obj));
                jsonArray.add(jsonObject);
            } else {
                throw new IllegalArgumentException("object type does not match any field names");
            }
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("operations", jsonArray);
        return jsonObject2;
    }
}
