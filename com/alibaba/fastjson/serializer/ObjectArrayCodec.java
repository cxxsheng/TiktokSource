package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes49.dex */
public class ObjectArrayCodec implements ObjectSerializer, ObjectDeserializer {
    public static final ObjectArrayCodec instance = new ObjectArrayCodec();

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 14;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T toObjectArray(com.alibaba.fastjson.parser.DefaultJSONParser r10, java.lang.Class<?> r11, com.alibaba.fastjson.JSONArray r12) throws java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException {
        /*
            r9 = this;
            r0 = 0
            if (r12 != 0) goto L4
            return r0
        L4:
            int r8 = r12.size()
            java.lang.Object r7 = java.lang.reflect.Array.newInstance(r11, r8)
            r6 = 0
        Ld:
            if (r6 >= r8) goto L61
            java.lang.Object r5 = r12.get(r6)
            if (r5 != r12) goto L1b
            java.lang.reflect.Array.set(r7, r6, r7)
        L18:
            int r6 = r6 + 1
            goto Ld
        L1b:
            boolean r0 = r11.isArray()
            if (r0 == 0) goto L31
            boolean r0 = r11.isInstance(r5)
            if (r0 != 0) goto L2d
            com.alibaba.fastjson.JSONArray r5 = (com.alibaba.fastjson.JSONArray) r5
            java.lang.Object r5 = r9.toObjectArray(r10, r11, r5)
        L2d:
            java.lang.reflect.Array.set(r7, r6, r5)
            goto L18
        L31:
            boolean r0 = r5 instanceof com.alibaba.fastjson.JSONArray
            if (r0 == 0) goto L55
            r4 = r5
            com.alibaba.fastjson.JSONArray r4 = (com.alibaba.fastjson.JSONArray) r4
            int r3 = r4.size()
            r2 = 0
            r1 = 0
        L3e:
            if (r2 >= r3) goto L4d
            java.lang.Object r0 = r4.get(r2)
            if (r0 != r12) goto L4a
            r4.set(r6, r7)
            r1 = 1
        L4a:
            int r2 = r2 + 1
            goto L3e
        L4d:
            if (r1 == 0) goto L55
            java.lang.Object[] r0 = r4.toArray()
            if (r0 != 0) goto L5d
        L55:
            com.alibaba.fastjson.parser.ParserConfig r0 = r10.getConfig()
            java.lang.Object r0 = com.alibaba.fastjson.util.TypeUtils.cast(r5, r11, r0)
        L5d:
            java.lang.reflect.Array.set(r7, r6, r0)
            goto L18
        L61:
            r12.setRelatedArray(r7)
            r12.setComponentType(r11)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.ObjectArrayCodec.toObjectArray(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.Class, com.alibaba.fastjson.JSONArray):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, byte[]] */
    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        Class<?> cls;
        Type type2;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i = jSONLexer.token();
        Type type3 = null;
        if (i == 8) {
            jSONLexer.nextToken(16);
            return null;
        }
        if (i != 4 && i != 26) {
            if (type instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                if (genericComponentType instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) genericComponentType;
                    Type type4 = defaultJSONParser.getContext().type;
                    if (type4 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) type4;
                        Type rawType = parameterizedType.getRawType();
                        if (rawType instanceof Class) {
                            TypeVariable<Class<T>>[] typeParameters = ((Class) rawType).getTypeParameters();
                            for (int i2 = 0; i2 < typeParameters.length; i2++) {
                                if (typeParameters[i2].getName().equals(typeVariable.getName())) {
                                    type3 = parameterizedType.getActualTypeArguments()[i2];
                                }
                            }
                        }
                        if (type3 instanceof Class) {
                            cls = (Class) type3;
                            type2 = genericComponentType;
                        } else {
                            cls = Object.class;
                            type2 = genericComponentType;
                        }
                    } else {
                        cls = TypeUtils.getClass(typeVariable.getBounds()[0]);
                        type2 = genericComponentType;
                    }
                } else {
                    cls = TypeUtils.getClass(genericComponentType);
                    type2 = genericComponentType;
                }
            } else {
                Class<?> componentType = ((Class) type).getComponentType();
                cls = componentType;
                type2 = componentType;
            }
            JSONArray jSONArray = new JSONArray();
            defaultJSONParser.parseArray(type2, jSONArray, obj);
            return (T) toObjectArray(defaultJSONParser, cls, jSONArray);
        }
        ?? r1 = (T) jSONLexer.bytesValue();
        jSONLexer.nextToken(16);
        if (r1.length == 0 && type != byte[].class) {
            return null;
        }
        return r1;
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public final void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter serializeWriter = jSONSerializer.out;
        Object[] objArr = (Object[]) obj;
        if (obj == null) {
            serializeWriter.writeNull(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        int length = objArr.length;
        int i2 = length - 1;
        if (i2 == -1) {
            serializeWriter.append((CharSequence) "[]");
            return;
        }
        SerialContext serialContext = jSONSerializer.context;
        jSONSerializer.setContext(serialContext, obj, obj2, 0);
        try {
            serializeWriter.append('[');
            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                jSONSerializer.incrementIndent();
                jSONSerializer.println();
                for (int i3 = 0; i3 < length; i3++) {
                    if (i3 != 0) {
                        serializeWriter.write(44);
                        jSONSerializer.println();
                    }
                    jSONSerializer.write(objArr[i3]);
                }
                jSONSerializer.decrementIdent();
                jSONSerializer.println();
                serializeWriter.write(93);
                return;
            }
            Class<?> cls = null;
            ObjectSerializer objectWriter = null;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj3 = objArr[i4];
                if (obj3 == null) {
                    serializeWriter.append((CharSequence) "null,");
                } else {
                    if (jSONSerializer.containsReference(obj3)) {
                        jSONSerializer.writeReference(obj3);
                    } else {
                        Class<?> cls2 = obj3.getClass();
                        if (cls2 == cls) {
                            objectWriter.write(jSONSerializer, obj3, Integer.valueOf(i4), null, 0);
                        } else {
                            objectWriter = jSONSerializer.getObjectWriter(cls2);
                            objectWriter.write(jSONSerializer, obj3, Integer.valueOf(i4), null, 0);
                            cls = cls2;
                        }
                    }
                    serializeWriter.append(',');
                }
            }
            Object obj4 = objArr[i2];
            if (obj4 == null) {
                serializeWriter.append((CharSequence) "null]");
            } else {
                if (jSONSerializer.containsReference(obj4)) {
                    jSONSerializer.writeReference(obj4);
                } else {
                    jSONSerializer.writeWithFieldName(obj4, Integer.valueOf(i2));
                }
                serializeWriter.append(']');
            }
        } finally {
            jSONSerializer.context = serialContext;
        }
    }
}
