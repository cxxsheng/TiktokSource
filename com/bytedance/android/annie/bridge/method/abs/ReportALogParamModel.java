package com.bytedance.android.annie.bridge.method.abs;

import X.C1431100nEf;
import X.C1IF4;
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
public final class ReportALogParamModel implements IParamModel {

    @SerializedName("message")
    public String LIZ;

    @SerializedName("level")
    @JsonAdapter(LevelAdapter.class)
    public Level LIZIZ;

    @SerializedName("tag")
    public String LIZJ;

    @SerializedName("codePosition")
    public C1431100nEf LIZLLL;

    public final C1431100nEf LIZ() {
        return this.LIZLLL;
    }

    public final Level LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }

    /* loaded from: classes49.dex */
    public enum Level {
        Error,
        Warn,
        Debug,
        Verbose,
        Info;

        public static final C1IF4 Companion = new Object() { // from class: X.1IF4
        };

        @Override // java.lang.Enum
        public String toString() {
            if (this == Error) {
                return "error";
            }
            if (this == Warn) {
                return "warn";
            }
            if (this == Debug) {
                return "debug";
            }
            if (this == Verbose) {
                return "verbose";
            }
            if (this == Info) {
                return "info";
            }
            return "";
        }
    }

    /* loaded from: classes49.dex */
    public static final class LevelAdapter extends EnumJsonAdapter<Level> {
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
                C1IF4 c1if4 = Level.Companion;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                c1if4.getClass();
                if (StringsKt__StringsJVMKt.equals(value, "error", true)) {
                    return Level.Error;
                }
                if (StringsKt__StringsJVMKt.equals(value, "warn", true)) {
                    return Level.Warn;
                }
                if (StringsKt__StringsJVMKt.equals(value, "debug", true)) {
                    return Level.Debug;
                }
                if (StringsKt__StringsJVMKt.equals(value, "verbose", true)) {
                    return Level.Verbose;
                }
                if (!StringsKt__StringsJVMKt.equals(value, "info", true)) {
                    return null;
                }
                return Level.Info;
            }
            return null;
        }
    }
}
