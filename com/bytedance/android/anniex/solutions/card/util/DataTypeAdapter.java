package com.bytedance.android.anniex.solutions.card.util;

import X.C0DZL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes53.dex */
public class DataTypeAdapter extends TypeAdapter<Object> {
    public final TypeAdapter<Object> LIZ = new Gson().getAdapter(Object.class);

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZ(jsonReader);
    }

    public final Object LIZ(JsonReader jsonReader) throws IOException, NumberFormatException {
        switch (C0DZL.LIZ[jsonReader.peek().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList.add(com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader));
                }
                jsonReader.endArray();
                return arrayList;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    linkedTreeMap.put(jsonReader.nextName(), com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader));
                }
                jsonReader.endObject();
                return linkedTreeMap;
            case 3:
                return jsonReader.nextString();
            case 4:
                double dNextDouble = jsonReader.nextDouble();
                if (dNextDouble > 9.223372036854776E18d) {
                    return Double.valueOf(dNextDouble);
                }
                long j = (long) dNextDouble;
                if (dNextDouble == j) {
                    try {
                        return Integer.valueOf((int) j);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann1.sol3.car.uti.dat38", "com_bytedance_android_anniex_solutions_card_util_DataTypeAdapter__read$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        return Long.valueOf(j);
                    }
                }
                return Double.valueOf(dNextDouble);
            case 5:
                return Boolean.valueOf(jsonReader.nextBoolean());
            case 6:
                jsonReader.nextNull();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZ.write(jsonWriter, obj);
    }
}
