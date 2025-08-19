package com.bytedance.android.ad.sdk.utils;

import X.C345860DaP;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JsonToStringAdapter extends TypeAdapter<String> {
    /* JADX WARN: Type inference failed for: r0v12, types: [com.google.gson.JsonElement, java.lang.String] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final String com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader readIn) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(readIn);
        }
        Intrinsics.checkNotNullParameter(readIn, "readIn");
        JsonToken jsonTokenPeek = readIn.peek();
        if (jsonTokenPeek != null) {
            int i = C345860DaP.LIZ[jsonTokenPeek.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return readIn.nextString();
                }
            } else {
                readIn.nextNull();
                return null;
            }
        }
        JsonElement jsonElement = Streams.parse(readIn);
        if (jsonElement != null) {
            return jsonElement.toString();
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(out, "out");
        if (str2 == null) {
            out.nullValue();
        } else {
            TypeAdapters.JSON_ELEMENT.write(out, GsonProtectorUtils.parse(new JsonParser(), str2));
        }
    }
}
