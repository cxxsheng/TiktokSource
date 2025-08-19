package com.bytedance.android.ec.yata.common.jsonadapter;

import X.C0E3B;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PatchInfoFieldsAdapter extends TypeAdapter<Object> {
    public final TypeAdapter<Object> LIZ;
    public final YataFieldsReader LIZIZ;

    public PatchInfoFieldsAdapter() {
        TypeAdapter<Object> adapter = new Gson().getAdapter(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(adapter, "Gson().getAdapter(Any::class.java)");
        this.LIZ = adapter;
        this.LIZIZ = new YataFieldsReader(false);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != null && C0E3B.LIZ[jsonTokenPeek.ordinal()] == 1) {
            PatchInfo patchInfo = new PatchInfo();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                Intrinsics.checkExpressionValueIsNotNull(strNextName, "reader.nextName()");
                patchInfo.put(strNextName, this.LIZIZ.LIZ(jsonReader));
            }
            jsonReader.endObject();
            return patchInfo;
        }
        JsonParseException jsonParseException = new JsonParseException("Yata内部PatchInfo解析异常");
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        JsonParseException jsonParseException2 = new JsonParseException("Yata内部PatchInfo解析异常");
        yaTaLog.getClass();
        YaTaLog.LJ("PatchInfoFieldsAdapter", "Yata内部PatchInfo解析异常", jsonParseException2);
        throw jsonParseException;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZ.write(jsonWriter, obj);
    }
}
