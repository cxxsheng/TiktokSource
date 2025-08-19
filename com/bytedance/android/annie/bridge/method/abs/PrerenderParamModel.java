package com.bytedance.android.annie.bridge.method.abs;

import X.C1553480qQ3;
import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.android.annie.bridge.method.util.EnumJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class PrerenderParamModel implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("strategy")
    @JsonAdapter(StrategyAdapter.class)
    public Strategy LIZIZ = Strategy.Onidle;

    @SerializedName("expiredTime")
    public Integer LIZJ = 10;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Strategy LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }

    /* loaded from: classes26.dex */
    public enum Strategy {
        Immediately,
        Onidle;

        public static final C1553480qQ3 Companion = new Object() { // from class: X.0qQ3
        };

        @Override // java.lang.Enum
        public String toString() {
            if (this == Immediately) {
                return "immediately";
            }
            if (this == Onidle) {
                return "onidle";
            }
            return "";
        }
    }

    /* loaded from: classes49.dex */
    public static final class StrategyAdapter extends EnumJsonAdapter<Strategy> {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }
            if (jsonReader != null) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String value = jsonReader.nextString();
                C1553480qQ3 c1553480qQ3 = Strategy.Companion;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                c1553480qQ3.getClass();
                if (StringsKt__StringsJVMKt.equals(value, "immediately", true)) {
                    return Strategy.Immediately;
                }
                if (!StringsKt__StringsJVMKt.equals(value, "onidle", true)) {
                    return null;
                }
                return Strategy.Onidle;
            }
            return null;
        }
    }
}
