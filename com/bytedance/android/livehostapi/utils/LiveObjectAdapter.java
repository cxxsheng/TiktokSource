package com.bytedance.android.livehostapi.utils;

import X.C0DZP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LiveObjectAdapter extends TypeAdapter<Object> {
    public final TypeAdapter<Object> LIZ;

    public LiveObjectAdapter() {
        TypeAdapter<Object> adapter = new Gson().getAdapter(Object.class);
        Intrinsics.checkNotNullExpressionValue(adapter, "getAdapter(...)");
        this.LIZ = adapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZ(jsonReader);
    }

    public final Object LIZ(JsonReader in) throws IOException, NumberFormatException {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(in, "in");
        JsonToken jsonTokenPeek = in.peek();
        if (jsonTokenPeek == null) {
            i = -1;
        } else {
            i = C0DZP.LIZ[jsonTokenPeek.ordinal()];
        }
        switch (i) {
            case 1:
                ArrayList arrayList = new ArrayList();
                in.beginArray();
                while (in.hasNext()) {
                    arrayList.add(com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(in));
                }
                in.endArray();
                break;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                in.beginObject();
                while (in.hasNext()) {
                    linkedTreeMap.put(in.nextName(), com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(in));
                }
                in.endObject();
                break;
            case 4:
                double dNextDouble = in.nextDouble();
                if (dNextDouble <= 9.223372036854776E18d) {
                    long j = (long) dNextDouble;
                    if (dNextDouble == j) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        break;
                    } else {
                        try {
                            break;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv33.ut.liv734", "com_bytedance_android_livehostapi_utils_LiveObjectAdapter__read$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            return Long.valueOf(j);
                        }
                    }
                } else {
                    break;
                }
            case 6:
                in.nextNull();
                break;
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZ.write(jsonWriter, obj);
    }
}
