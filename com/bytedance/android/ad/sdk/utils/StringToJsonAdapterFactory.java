package com.bytedance.android.ad.sdk.utils;

import X.C345430DZi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Type;

/* loaded from: classes53.dex */
public final class StringToJsonAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> typeToken) {
        return new TypeAdapter<T>() { // from class: com.bytedance.android.ad.sdk.utils.StringToJsonAdapterFactory.create.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
                JsonToken jsonTokenPeek;
                if (this == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
                }
                Type type = null;
                if (jsonReader != null && (jsonTokenPeek = jsonReader.peek()) != null) {
                    int i = C345430DZi.LIZ[jsonTokenPeek.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                Gson gson2 = gson;
                                if (gson2 == null) {
                                    return null;
                                }
                                TypeToken<T> typeToken2 = typeToken;
                                if (typeToken2 != null) {
                                    type = typeToken2.getType();
                                }
                                return GsonProtectorUtils.fromJson(gson2, jsonReader, type);
                            }
                        } else {
                            Gson gson3 = gson;
                            if (gson3 == null) {
                                return null;
                            }
                            String strNextString = jsonReader.nextString();
                            TypeToken<T> typeToken3 = typeToken;
                            if (typeToken3 != null) {
                                type = typeToken3.getType();
                            }
                            return GsonProtectorUtils.fromJson(gson3, strNextString, type);
                        }
                    } else {
                        jsonReader.nextNull();
                        return null;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupported json type ");
                TypeToken<T> typeToken4 = typeToken;
                if (typeToken4 != null) {
                    type = typeToken4.getType();
                }
                sb.append(type);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                String json;
                if (jsonWriter != null) {
                    Gson gson2 = gson;
                    if (gson2 != null) {
                        json = GsonProtectorUtils.toJson(gson2, t2);
                    } else {
                        json = null;
                    }
                    jsonWriter.value(json);
                }
            }
        };
    }
}
