package X;

import android.os.Parcel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LazilyParsedNumber;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283831EKs {
    public static final InterfaceC2283791EKo<?>[] LIZ = {new InterfaceC2283791EKo<JsonObject>() { // from class: X.1EKq
        @Override // X.InterfaceC2283791EKo
        public final JsonElement LIZ(Parcel parcel) {
            JsonObject jsonObject = new JsonObject();
            int i = parcel.readInt();
            if (i > 0) {
                int i2 = 0;
                do {
                    String string = parcel.readString();
                    InterfaceC2283791EKo<?> interfaceC2283791EKo = C2283831EKs.LIZ[parcel.readInt()];
                    if (interfaceC2283791EKo != null) {
                        jsonObject.add(string, interfaceC2283791EKo.LIZ(parcel));
                        i2++;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                    }
                } while (i2 < i);
            }
            return jsonObject;
        }

        @Override // X.InterfaceC2283791EKo
        public final void LIZIZ(Parcel parcel, JsonElement jsonElement) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            int size = jsonObject.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    parcel.writeString(entry.getKey());
                    JsonElement item = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    int iLIZ = C2283831EKs.LIZ(item);
                    parcel.writeInt(iLIZ);
                    InterfaceC2283791EKo<?> interfaceC2283791EKo = C2283831EKs.LIZ[iLIZ];
                    if (interfaceC2283791EKo != null) {
                        interfaceC2283791EKo.LIZIZ(parcel, item);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                    }
                }
            }
        }
    }, new InterfaceC2283791EKo<JsonArray>() { // from class: X.1EKr
        @Override // X.InterfaceC2283791EKo
        public final JsonElement LIZ(Parcel parcel) {
            JsonArray jsonArray = new JsonArray();
            int i = parcel.readInt();
            if (i > 0) {
                int i2 = parcel.readInt();
                int i3 = i2 >> 16;
                int i4 = 65535 & i2;
                int i5 = 0;
                if (1 != i3) {
                    if (i3 != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mode&type value invalid: ");
                        sb.append(i2);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    loop0: while (true) {
                        int i6 = i4;
                        while (true) {
                            InterfaceC2283791EKo<?> interfaceC2283791EKo = C2283831EKs.LIZ[i6];
                            if (interfaceC2283791EKo != null) {
                                jsonArray.add(interfaceC2283791EKo.LIZ(parcel));
                                i5++;
                                if (i5 >= i) {
                                    break loop0;
                                }
                                if (i5 != 0) {
                                    i6 = parcel.readInt();
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                            }
                        }
                    }
                } else {
                    do {
                        InterfaceC2283791EKo<?> interfaceC2283791EKo2 = C2283831EKs.LIZ[i4];
                        if (interfaceC2283791EKo2 != null) {
                            jsonArray.add(interfaceC2283791EKo2.LIZ(parcel));
                            i5++;
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                        }
                    } while (i5 < i);
                }
            }
            return jsonArray;
        }

        @Override // X.InterfaceC2283791EKo
        public final void LIZIZ(Parcel parcel, JsonElement jsonElement) {
            int i;
            JsonArray jsonArray = (JsonArray) jsonElement;
            int size = jsonArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                int size2 = jsonArray.size();
                int i2 = 0;
                if (size2 > 1) {
                    JsonElement jsonElement2 = jsonArray.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "value[0]");
                    int iLIZ = C2283831EKs.LIZ(jsonElement2);
                    int i3 = 1;
                    do {
                        JsonElement jsonElement3 = jsonArray.get(i3);
                        Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "value[i]");
                        if (C2283831EKs.LIZ(jsonElement3) != iLIZ) {
                            i = 0;
                            break;
                        }
                        i3++;
                    } while (i3 < size2);
                    i = 1;
                } else {
                    i = 1;
                }
                JsonElement jsonElement4 = jsonArray.get(0);
                Intrinsics.checkExpressionValueIsNotNull(jsonElement4, "value[0]");
                int iLIZ2 = C2283831EKs.LIZ(jsonElement4);
                parcel.writeInt((i << 16) | iLIZ2);
                if (1 == i) {
                    do {
                        InterfaceC2283791EKo<?> interfaceC2283791EKo = C2283831EKs.LIZ[iLIZ2];
                        if (interfaceC2283791EKo != null) {
                            JsonElement jsonElement5 = jsonArray.get(i2);
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "value[i]");
                            interfaceC2283791EKo.LIZIZ(parcel, jsonElement5);
                            i2++;
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                        }
                    } while (i2 < size);
                    return;
                }
                do {
                    JsonElement item = jsonArray.get(i2);
                    if (i2 > 0) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        parcel.writeInt(C2283831EKs.LIZ(item));
                    }
                    InterfaceC2283791EKo<?> interfaceC2283791EKo2 = C2283831EKs.LIZ[iLIZ2];
                    if (interfaceC2283791EKo2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        interfaceC2283791EKo2.LIZIZ(parcel, item);
                        i2++;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                    }
                } while (i2 < size);
            }
        }
    }, new InterfaceC2283791EKo<JsonNull>() { // from class: X.1EKw
        @Override // X.InterfaceC2283791EKo
        public final JsonElement LIZ(Parcel parcel) {
            JsonNull jsonNull = JsonNull.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(jsonNull, "JsonNull.INSTANCE");
            return jsonNull;
        }

        @Override // X.InterfaceC2283791EKo
        public final /* bridge */ /* synthetic */ void LIZIZ(Parcel parcel, JsonElement jsonElement) {
        }
    }, new InterfaceC2283791EKo<JsonPrimitive>() { // from class: X.1EKt
        @Override // X.InterfaceC2283791EKo
        public final JsonElement LIZ(Parcel parcel) {
            boolean z = true;
            if (1 != parcel.readInt()) {
                z = false;
            }
            return new JsonPrimitive(Boolean.valueOf(z));
        }

        @Override // X.InterfaceC2283791EKo
        public final void LIZIZ(Parcel parcel, JsonElement jsonElement) {
            parcel.writeInt(jsonElement.getAsBoolean() ? 1 : 0);
        }
    }, new InterfaceC2283791EKo<JsonPrimitive>() { // from class: X.1EKu
        @Override // X.InterfaceC2283791EKo
        public final JsonElement LIZ(Parcel parcel) {
            return new JsonPrimitive((Number) new LazilyParsedNumber(parcel.readString()));
        }

        @Override // X.InterfaceC2283791EKo
        public final void LIZIZ(Parcel parcel, JsonElement jsonElement) {
            parcel.writeString(jsonElement.getAsString());
        }
    }, new InterfaceC2283791EKo<JsonPrimitive>() { // from class: X.1EKv
        @Override // X.InterfaceC2283791EKo
        public final JsonElement LIZ(Parcel parcel) {
            return new JsonPrimitive(parcel.readString());
        }

        @Override // X.InterfaceC2283791EKo
        public final void LIZIZ(Parcel parcel, JsonElement jsonElement) {
            parcel.writeString(jsonElement.getAsString());
        }
    }};

    @JvmStatic
    public static final int LIZ(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            return 0;
        }
        if (jsonElement instanceof JsonArray) {
            return 1;
        }
        if (jsonElement instanceof JsonNull) {
            return 2;
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isBoolean()) {
                return 3;
            }
            if (jsonPrimitive.isNumber()) {
                return 4;
            }
            if (jsonPrimitive.isString()) {
                return 5;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported type: ");
        sb.append(jsonElement);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
