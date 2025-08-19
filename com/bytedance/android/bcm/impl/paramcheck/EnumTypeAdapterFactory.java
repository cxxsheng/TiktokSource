package com.bytedance.android.bcm.impl.paramcheck;

import X.C1290960jad;
import X.C1290970jae;
import X.C1290980jaf;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class EnumTypeAdapterFactory implements TypeAdapterFactory {

    public enum BasicType {
        INT("int"),
        STRING("java.lang.String"),
        LONG("long"),
        DOUBLE("double"),
        BOOLEAN("boolean");

        public static final C1290980jaf Companion = new Object() { // from class: X.0jaf
        };
        public String value;

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            this.value = str;
        }

        BasicType(String str) {
            this.value = str;
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objValueOf;
        Class<? super T> rawType = typeToken.getRawType();
        Intrinsics.checkExpressionValueIsNotNull(rawType, "type.rawType");
        if (!rawType.isEnum()) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Class<? super T> rawType2 = typeToken.getRawType();
        Intrinsics.checkExpressionValueIsNotNull(rawType2, "type.rawType");
        Object[] enumConstants = rawType2.getEnumConstants();
        if (enumConstants != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : enumConstants) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next == null) {
                    Intrinsics.throwNpe();
                    throw new TypeCastException("null cannot be cast to non-null type T");
                }
                SerializedName serializedName = (SerializedName) next.getClass().getField(next.toString()).getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    linkedHashMap.put(next, new C1290960jad(serializedName.value(), BasicType.STRING));
                } else {
                    Field[] declaredFields = next.getClass().getDeclaredFields();
                    Intrinsics.checkExpressionValueIsNotNull(declaredFields, "tt.javaClass.declaredFields");
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            Field it2 = declaredFields[i];
                            C1290980jaf c1290980jaf = BasicType.Companion;
                            Intrinsics.checkExpressionValueIsNotNull(it2, "it2");
                            Class<?> type = it2.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type, "it2.type");
                            String name = type.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "it2.type.name");
                            c1290980jaf.getClass();
                            for (BasicType basicType : BasicType.values()) {
                                if (Intrinsics.areEqual(basicType.getValue(), name)) {
                                    it2.setAccessible(true);
                                    C1290980jaf c1290980jaf2 = BasicType.Companion;
                                    Class<?> type2 = it2.getType();
                                    Intrinsics.checkExpressionValueIsNotNull(type2, "field.type");
                                    String name2 = type2.getName();
                                    Intrinsics.checkExpressionValueIsNotNull(name2, "field.type.name");
                                    c1290980jaf2.getClass();
                                    for (BasicType basicType2 : BasicType.values()) {
                                        if (Intrinsics.areEqual(basicType2.getValue(), name2)) {
                                            int i2 = C1290970jae.LIZ[basicType2.ordinal()];
                                            if (i2 != 1) {
                                                if (i2 != 2) {
                                                    if (i2 != 3) {
                                                        if (i2 != 4) {
                                                            if (i2 == 5) {
                                                                objValueOf = Boolean.valueOf(it2.getBoolean(next));
                                                            } else {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        } else {
                                                            objValueOf = Double.valueOf(it2.getDouble(next));
                                                        }
                                                    } else {
                                                        objValueOf = Long.valueOf(it2.getLong(next));
                                                    }
                                                } else {
                                                    objValueOf = it2.get(next);
                                                    if (objValueOf == null) {
                                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                                                    }
                                                }
                                            } else {
                                                objValueOf = Integer.valueOf(it2.getInt(next));
                                            }
                                            linkedHashMap.put(next, new C1290960jad(objValueOf, basicType2));
                                        }
                                    }
                                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                                }
                            }
                            i++;
                        } else {
                            linkedHashMap.put(next, new C1290960jad(next.toString(), BasicType.STRING));
                            break;
                        }
                    }
                }
            }
        }
        return new TypeAdapter<T>() { // from class: com.bytedance.android.bcm.impl.paramcheck.EnumTypeAdapterFactory.create.3
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
                if (this == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
                }
                Object obj2 = null;
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    if (Intrinsics.areEqual(((C1290960jad) entry.getValue()).LIZ.toString(), strNextString)) {
                        obj2 = key;
                    }
                }
                return obj2;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) throws IOException {
                if (t2 == null) {
                    jsonWriter.nullValue();
                    return;
                }
                C1290960jad c1290960jad = (C1290960jad) linkedHashMap.get(t2);
                if (c1290960jad == null || c1290960jad.LIZIZ == null) {
                    return;
                }
                int i3 = C1290970jae.LIZIZ[c1290960jad.LIZIZ.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 != 5) {
                                    return;
                                }
                                Object obj2 = c1290960jad.LIZ;
                                if (obj2 != null) {
                                    jsonWriter.value(((Boolean) obj2).booleanValue());
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                            Object obj3 = c1290960jad.LIZ;
                            if (obj3 != null) {
                                jsonWriter.value(((Double) obj3).doubleValue());
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
                        }
                        Object obj4 = c1290960jad.LIZ;
                        if (obj4 != null) {
                            jsonWriter.value(((Long) obj4).longValue());
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                    }
                    Object obj5 = c1290960jad.LIZ;
                    if (obj5 != null) {
                        jsonWriter.value((String) obj5);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                Object obj6 = c1290960jad.LIZ;
                if (obj6 != null) {
                    jsonWriter.value((Number) obj6);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
        };
    }
}
