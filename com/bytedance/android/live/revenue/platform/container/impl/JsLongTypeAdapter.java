package com.bytedance.android.live.revenue.platform.container.impl;

import X.C345820DaL;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JsLongTypeAdapter extends TypeAdapter<Long> {
    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.gson.JsonElement, java.lang.Long] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Long com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(reader);
        }
        Intrinsics.checkNotNullParameter(reader, "reader");
        JsonToken jsonTokenPeek = reader.peek();
        if (jsonTokenPeek != null) {
            int i = C345820DaL.LIZ[jsonTokenPeek.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    reader.nextNull();
                    return null;
                }
            } else {
                return Long.valueOf(reader.nextLong());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected NUMBER but was ");
        sb.append(jsonTokenPeek);
        throw new JsonParseException(StringBuilderCache.release(sb));
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter writer, Long l) throws IOException {
        Long l2 = l;
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (l2 == null) {
            writer.nullValue();
        } else if (l2.longValue() <= 2147483647L && l2.longValue() >= -2147483647L) {
            writer.value(l2.longValue());
        } else {
            writer.value(l2.toString());
        }
    }
}
