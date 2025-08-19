package com.bytedance.android.live.browser.jsbridge;

import X.C345800DaJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JsFloatTypeAdapter extends TypeAdapter<Float> {
    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.gson.JsonElement, java.lang.Float] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Float com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(reader);
        }
        Intrinsics.checkNotNullParameter(reader, "reader");
        JsonToken jsonTokenPeek = reader.peek();
        if (jsonTokenPeek != null) {
            int i = C345800DaJ.LIZ[jsonTokenPeek.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    reader.nextNull();
                    return null;
                }
            } else {
                return Float.valueOf((float) reader.nextDouble());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected NUMBER but was ");
        sb.append(jsonTokenPeek);
        throw new JsonParseException(StringBuilderCache.release(sb));
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter writer, Float f) {
        Float f2 = f;
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (f2 == null) {
            writer.nullValue();
        } else if (Intrinsics.areEqual(f2, 0.0f)) {
            writer.value(f2);
        } else {
            writer.value(f2.toString());
        }
    }
}
