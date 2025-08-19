package com.bytedance.android.ec.yata.common.jsonadapter;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataFieldsAdapter extends TypeAdapter<Object> {
    public final TypeAdapter<Object> LIZ;
    public final YataFieldsReader LIZIZ;

    public YataFieldsAdapter() {
        TypeAdapter<Object> adapter = new Gson().getAdapter(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(adapter, "Gson().getAdapter(Any::class.java)");
        this.LIZ = adapter;
        this.LIZIZ = new YataFieldsReader(true);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return this.LIZIZ.LIZ(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZ.write(jsonWriter, obj);
    }
}
