package com.bytedance.android.ad.bridges.utils;

import X.C345640Da3;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;

/* loaded from: classes53.dex */
public final class BooleanTypeAdapter extends TypeAdapter<Boolean> {
    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.gson.JsonElement, java.lang.Boolean] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Boolean com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        if (jsonReader == null) {
            return Boolean.FALSE;
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != null) {
            int i = C345640Da3.LIZ[jsonTokenPeek.ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (jsonReader.nextInt() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                } else {
                    jsonReader.nextNull();
                    return null;
                }
            } else {
                return Boolean.valueOf(jsonReader.nextBoolean());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected BOOLEAN or NUMBER but was ");
        sb.append(jsonTokenPeek);
        throw new JsonParseException(StringBuilderCache.release(sb));
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Boolean bool) {
        Boolean bool2 = bool;
        if (jsonWriter != null) {
            if (bool2 == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(bool2.booleanValue());
            }
        }
    }
}
