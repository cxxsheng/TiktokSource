package com.benchmark.port;

import X.C1293030jdy;
import com.benchmark.port.BTCFeature;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;

/* loaded from: classes21.dex */
public class BXFeatureParamAdapter extends TypeAdapter<C1293030jdy> {
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0jdy, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final C1293030jdy com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, C1293030jdy c1293030jdy) throws IOException {
        float fFloatValue;
        C1293030jdy c1293030jdy2 = c1293030jdy;
        jsonWriter.beginObject();
        jsonWriter.name("key");
        jsonWriter.value(c1293030jdy2.LIZ);
        jsonWriter.name("value_type");
        jsonWriter.value(c1293030jdy2.LIZIZ.ordinal());
        BTCFeature.BTCFeatureKind bTCFeatureKind = c1293030jdy2.LIZIZ;
        if (bTCFeatureKind == BTCFeature.BTCFeatureKind.FLOAT) {
            Object obj = c1293030jdy2.LIZJ;
            if (obj instanceof Number) {
                fFloatValue = ((Number) obj).floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            jsonWriter.name("value");
            jsonWriter.value(fFloatValue);
        } else if (bTCFeatureKind == BTCFeature.BTCFeatureKind.BOOLEAN) {
            jsonWriter.name("value");
            jsonWriter.value(((Boolean) c1293030jdy2.LIZJ).booleanValue());
        } else if (bTCFeatureKind == BTCFeature.BTCFeatureKind.STRING) {
            jsonWriter.name("value");
            jsonWriter.value((String) c1293030jdy2.LIZJ);
        }
        jsonWriter.endObject();
    }
}
