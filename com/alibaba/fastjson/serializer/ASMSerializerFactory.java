package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.asm.ClassWriter;
import com.alibaba.fastjson.asm.FieldWriter;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.asm.MethodVisitor;
import com.alibaba.fastjson.asm.MethodWriter;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes49.dex */
public class ASMSerializerFactory implements Opcodes {
    public static final String JSONSerializer = ASMUtils.type(JSONSerializer.class);
    public static final String JavaBeanSerializer;
    public static final String JavaBeanSerializer_desc;
    public static final String ObjectSerializer;
    public static final String ObjectSerializer_desc;
    public static final String SerialContext_desc;
    public static final String SerializeFilterable_desc;
    public static final String SerializeWriter;
    public static final String SerializeWriter_desc;
    public final ASMClassLoader classLoader = new ASMClassLoader();
    public final AtomicLong seed = new AtomicLong();

    private void generateWriteAsArray(Class<?> cls, MethodVisitor methodVisitor, FieldInfo[] fieldInfoArr, Context context) {
        int i;
        Type type;
        Class<?> cls2;
        int i2;
        int i3;
        int i4;
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 0);
        String str = JSONSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(");
        sb.append(SerializeFilterable_desc);
        sb.append(")Z");
        methodVisitor.visitMethodInsn(182, str, "hasPropertyFilters", StringBuilderCache.release(sb));
        methodVisitor.visitJumpInsn(154, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(25, 3);
        methodVisitor.visitVarInsn(25, 4);
        methodVisitor.visitVarInsn(21, 5);
        String str2 = JavaBeanSerializer;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(L");
        sb2.append(str);
        sb2.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        methodVisitor.visitMethodInsn(183, str2, "writeNoneASM", StringBuilderCache.release(sb2));
        methodVisitor.visitInsn(177);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(16, 91);
        String str3 = SerializeWriter;
        methodVisitor.visitMethodInsn(182, str3, "write", "(I)V");
        int length = fieldInfoArr.length;
        if (length == 0) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(16, 93);
            methodVisitor.visitMethodInsn(182, str3, "write", "(I)V");
            return;
        }
        int i5 = 0;
        do {
            int i6 = i5 == length + (-1) ? 93 : 44;
            FieldInfo fieldInfo = fieldInfoArr[i5];
            Class<?> cls3 = fieldInfo.fieldClass;
            methodVisitor.visitLdcInsn(fieldInfo.name);
            methodVisitor.visitVarInsn(58, Context.fieldName);
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitInsn(89);
                _get(methodVisitor, context, fieldInfo);
                String str4 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str4, "writeInt", "(I)V");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, str4, "write", "(I)V");
            } else if (cls3 == Long.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitInsn(89);
                _get(methodVisitor, context, fieldInfo);
                String str5 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str5, "writeLong", "(J)V");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, str5, "write", "(I)V");
            } else if (cls3 == Float.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitInsn(89);
                _get(methodVisitor, context, fieldInfo);
                methodVisitor.visitInsn(4);
                String str6 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str6, "writeFloat", "(FZ)V");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, str6, "write", "(I)V");
            } else if (cls3 == Double.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitInsn(89);
                _get(methodVisitor, context, fieldInfo);
                methodVisitor.visitInsn(4);
                String str7 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str7, "writeDouble", "(DZ)V");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, str7, "write", "(I)V");
            } else if (cls3 == Boolean.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitInsn(89);
                _get(methodVisitor, context, fieldInfo);
                String str8 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str8, "write", "(Z)V");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, str8, "write", "(I)V");
            } else if (cls3 == Character.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                _get(methodVisitor, context, fieldInfo);
                methodVisitor.visitMethodInsn(184, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
            } else if (cls3 == String.class) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                _get(methodVisitor, context, fieldInfo);
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
            } else if (cls3.isEnum()) {
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitInsn(89);
                _get(methodVisitor, context, fieldInfo);
                String str9 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str9, "writeEnum", "(Ljava/lang/Enum;)V");
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(182, str9, "write", "(I)V");
            } else if (List.class.isAssignableFrom(cls3)) {
                Type type2 = fieldInfo.fieldType;
                if (type2 instanceof Class) {
                    type = Object.class;
                } else {
                    type = ((ParameterizedType) type2).getActualTypeArguments()[0];
                }
                if (!(type instanceof Class) || (cls2 = (Class) type) == Object.class) {
                    cls2 = null;
                }
                _get(methodVisitor, context, fieldInfo);
                methodVisitor.visitTypeInsn(192, "java/util/List");
                methodVisitor.visitVarInsn(58, context.var("list"));
                if (cls2 == String.class && context.writeDirect) {
                    methodVisitor.visitVarInsn(25, context.var("out"));
                    methodVisitor.visitVarInsn(25, context.var("list"));
                    methodVisitor.visitMethodInsn(182, SerializeWriter, "write", "(Ljava/util/List;)V");
                    i4 = 182;
                    i2 = 25;
                    i3 = 16;
                } else {
                    Label label2 = new Label();
                    Label label3 = new Label();
                    methodVisitor.visitVarInsn(25, context.var("list"));
                    methodVisitor.visitJumpInsn(199, label3);
                    methodVisitor.visitVarInsn(25, context.var("out"));
                    String str10 = SerializeWriter;
                    methodVisitor.visitMethodInsn(182, str10, "writeNull", "()V");
                    methodVisitor.visitJumpInsn(167, label2);
                    methodVisitor.visitLabel(label3);
                    methodVisitor.visitVarInsn(25, context.var("list"));
                    methodVisitor.visitMethodInsn(185, "java/util/List", "size", "()I");
                    methodVisitor.visitVarInsn(54, context.var("size"));
                    methodVisitor.visitVarInsn(25, context.var("out"));
                    methodVisitor.visitVarInsn(16, 91);
                    methodVisitor.visitMethodInsn(182, str10, "write", "(I)V");
                    Label label4 = new Label();
                    Label label5 = new Label();
                    Label label6 = new Label();
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitVarInsn(54, context.var("i"));
                    methodVisitor.visitLabel(label4);
                    methodVisitor.visitVarInsn(21, context.var("i"));
                    methodVisitor.visitVarInsn(21, context.var("size"));
                    methodVisitor.visitJumpInsn(162, label6);
                    methodVisitor.visitVarInsn(21, context.var("i"));
                    methodVisitor.visitJumpInsn(153, label5);
                    methodVisitor.visitVarInsn(25, context.var("out"));
                    methodVisitor.visitVarInsn(16, 44);
                    methodVisitor.visitMethodInsn(182, str10, "write", "(I)V");
                    methodVisitor.visitLabel(label5);
                    methodVisitor.visitVarInsn(25, context.var("list"));
                    methodVisitor.visitVarInsn(21, context.var("i"));
                    methodVisitor.visitMethodInsn(185, "java/util/List", FetchV3Method.METHOD_GET, "(I)Ljava/lang/Object;");
                    methodVisitor.visitVarInsn(58, context.var("list_item"));
                    Label label7 = new Label();
                    Label label8 = new Label();
                    methodVisitor.visitVarInsn(25, context.var("list_item"));
                    methodVisitor.visitJumpInsn(199, label8);
                    methodVisitor.visitVarInsn(25, context.var("out"));
                    methodVisitor.visitMethodInsn(182, str10, "writeNull", "()V");
                    methodVisitor.visitJumpInsn(167, label7);
                    methodVisitor.visitLabel(label8);
                    Label label9 = new Label();
                    Label label10 = new Label();
                    if (cls2 != null && Modifier.isPublic(cls2.getModifiers())) {
                        methodVisitor.visitVarInsn(25, context.var("list_item"));
                        methodVisitor.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls2)));
                        methodVisitor.visitJumpInsn(166, label10);
                        _getListFieldItemSer(context, methodVisitor, fieldInfo, cls2);
                        methodVisitor.visitVarInsn(58, context.var("list_item_desc"));
                        Label label11 = new Label();
                        Label label12 = new Label();
                        if (context.writeDirect) {
                            methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                            String str11 = JavaBeanSerializer;
                            methodVisitor.visitTypeInsn(193, str11);
                            methodVisitor.visitJumpInsn(153, label11);
                            methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                            methodVisitor.visitTypeInsn(192, str11);
                            methodVisitor.visitVarInsn(25, 1);
                            methodVisitor.visitVarInsn(25, context.var("list_item"));
                            if (!context.nonContext) {
                                methodVisitor.visitVarInsn(21, context.var("i"));
                                methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                            } else {
                                methodVisitor.visitInsn(1);
                            }
                            methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls2)));
                            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("(L");
                            sb3.append(JSONSerializer);
                            sb3.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                            methodVisitor.visitMethodInsn(182, str11, "writeAsArrayNonContext", StringBuilderCache.release(sb3));
                            methodVisitor.visitJumpInsn(167, label12);
                            methodVisitor.visitLabel(label11);
                        }
                        methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                        methodVisitor.visitVarInsn(25, 1);
                        methodVisitor.visitVarInsn(25, context.var("list_item"));
                        if (!context.nonContext) {
                            methodVisitor.visitVarInsn(21, context.var("i"));
                            methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                        } else {
                            methodVisitor.visitInsn(1);
                        }
                        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls2)));
                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                        String str12 = ObjectSerializer;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("(L");
                        sb4.append(JSONSerializer);
                        sb4.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                        methodVisitor.visitMethodInsn(185, str12, "write", StringBuilderCache.release(sb4));
                        methodVisitor.visitLabel(label12);
                        methodVisitor.visitJumpInsn(167, label9);
                    }
                    methodVisitor.visitLabel(label10);
                    methodVisitor.visitVarInsn(25, 1);
                    methodVisitor.visitVarInsn(25, context.var("list_item"));
                    if (!context.nonContext) {
                        methodVisitor.visitVarInsn(21, context.var("i"));
                        methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    } else {
                        methodVisitor.visitInsn(1);
                    }
                    if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                        methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                    } else {
                        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc((Class<?>) type)));
                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                        methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    }
                    methodVisitor.visitLabel(label9);
                    methodVisitor.visitLabel(label7);
                    methodVisitor.visitIincInsn(context.var("i"), 1);
                    methodVisitor.visitJumpInsn(167, label4);
                    methodVisitor.visitLabel(label6);
                    i2 = 25;
                    methodVisitor.visitVarInsn(25, context.var("out"));
                    i3 = 16;
                    methodVisitor.visitVarInsn(16, 93);
                    i4 = 182;
                    methodVisitor.visitMethodInsn(182, str10, "write", "(I)V");
                    methodVisitor.visitLabel(label2);
                }
                methodVisitor.visitVarInsn(i2, context.var("out"));
                methodVisitor.visitVarInsn(i3, i6);
                methodVisitor.visitMethodInsn(i4, SerializeWriter, "write", "(I)V");
            } else {
                Label label13 = new Label();
                Label label14 = new Label();
                _get(methodVisitor, context, fieldInfo);
                methodVisitor.visitInsn(89);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("field_");
                sb5.append(fieldInfo.fieldClass.getName());
                methodVisitor.visitVarInsn(58, context.var(StringBuilderCache.release(sb5)));
                methodVisitor.visitJumpInsn(199, label14);
                methodVisitor.visitVarInsn(25, context.var("out"));
                String str13 = SerializeWriter;
                methodVisitor.visitMethodInsn(182, str13, "writeNull", "()V");
                methodVisitor.visitJumpInsn(167, label13);
                methodVisitor.visitLabel(label14);
                Label label15 = new Label();
                Label label16 = new Label();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("field_");
                sb6.append(fieldInfo.fieldClass.getName());
                methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb6)));
                methodVisitor.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                methodVisitor.visitJumpInsn(166, label16);
                _getFieldSer(context, methodVisitor, fieldInfo);
                methodVisitor.visitVarInsn(58, context.var("fied_ser"));
                Label label17 = new Label();
                Label label18 = new Label();
                if (context.writeDirect && Modifier.isPublic(cls3.getModifiers())) {
                    methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                    String str14 = JavaBeanSerializer;
                    methodVisitor.visitTypeInsn(193, str14);
                    methodVisitor.visitJumpInsn(153, label17);
                    methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                    methodVisitor.visitTypeInsn(192, str14);
                    methodVisitor.visitVarInsn(25, 1);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("field_");
                    sb7.append(fieldInfo.fieldClass.getName());
                    methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb7)));
                    methodVisitor.visitVarInsn(25, Context.fieldName);
                    methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                    methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("(L");
                    sb8.append(JSONSerializer);
                    sb8.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    methodVisitor.visitMethodInsn(182, str14, "writeAsArrayNonContext", StringBuilderCache.release(sb8));
                    methodVisitor.visitJumpInsn(167, label18);
                    methodVisitor.visitLabel(label17);
                }
                methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                methodVisitor.visitVarInsn(25, 1);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("field_");
                sb9.append(fieldInfo.fieldClass.getName());
                methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb9)));
                methodVisitor.visitVarInsn(25, Context.fieldName);
                methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                String str15 = ObjectSerializer;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("(L");
                String str16 = JSONSerializer;
                sb10.append(str16);
                sb10.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                methodVisitor.visitMethodInsn(185, str15, "write", StringBuilderCache.release(sb10));
                methodVisitor.visitLabel(label18);
                methodVisitor.visitJumpInsn(167, label15);
                methodVisitor.visitLabel(label16);
                String format = fieldInfo.getFormat();
                methodVisitor.visitVarInsn(25, 1);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("field_");
                sb11.append(fieldInfo.fieldClass.getName());
                methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb11)));
                if (format != null) {
                    methodVisitor.visitLdcInsn(format);
                    i = 182;
                    methodVisitor.visitMethodInsn(182, str16, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                } else {
                    i = 182;
                    methodVisitor.visitVarInsn(25, Context.fieldName);
                    Type type3 = fieldInfo.fieldType;
                    if ((type3 instanceof Class) && ((Class) type3).isPrimitive()) {
                        methodVisitor.visitMethodInsn(182, str16, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                    } else {
                        methodVisitor.visitVarInsn(25, 0);
                        String str17 = context.className;
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append(fieldInfo.name);
                        sb12.append("_asm_fieldType");
                        methodVisitor.visitFieldInsn(180, str17, StringBuilderCache.release(sb12), "Ljava/lang/reflect/Type;");
                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                        i = 182;
                        methodVisitor.visitMethodInsn(182, str16, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    }
                }
                methodVisitor.visitLabel(label15);
                methodVisitor.visitLabel(label13);
                methodVisitor.visitVarInsn(25, context.var("out"));
                methodVisitor.visitVarInsn(16, i6);
                methodVisitor.visitMethodInsn(i, str13, "write", "(I)V");
            }
            i5++;
        } while (i5 < length);
    }

    static {
        String strType = ASMUtils.type(ObjectSerializer.class);
        ObjectSerializer = strType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("L");
        sb.append(strType);
        sb.append(";");
        ObjectSerializer_desc = StringBuilderCache.release(sb);
        String strType2 = ASMUtils.type(SerializeWriter.class);
        SerializeWriter = strType2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("L");
        sb2.append(strType2);
        sb2.append(";");
        SerializeWriter_desc = StringBuilderCache.release(sb2);
        JavaBeanSerializer = ASMUtils.type(JavaBeanSerializer.class);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("L");
        sb3.append(ASMUtils.type(JavaBeanSerializer.class));
        sb3.append(";");
        JavaBeanSerializer_desc = StringBuilderCache.release(sb3);
        SerialContext_desc = ASMUtils.desc((Class<?>) SerialContext.class);
        SerializeFilterable_desc = ASMUtils.desc((Class<?>) SerializeFilterable.class);
    }

    public static class Context {
        public static int fieldName = 6;
        public static int original = 7;
        public static int processValue = 8;
        public final SerializeBeanInfo beanInfo;
        public final String className;
        public final FieldInfo[] getters;
        public final boolean nonContext;
        public final boolean writeDirect;
        public Map<String, Integer> variants = new HashMap();
        public int variantIndex = 9;

        public int getFieldOrinal(String str) {
            int length = this.getters.length;
            for (int i = 0; i < length; i++) {
                if (this.getters[i].name.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        public int var(String str) {
            if (this.variants.get(str) == null) {
                Map<String, Integer> map = this.variants;
                int i = this.variantIndex;
                this.variantIndex = i + 1;
                map.put(str, Integer.valueOf(i));
            }
            return this.variants.get(str).intValue();
        }

        public int var(String str, int i) {
            if (this.variants.get(str) == null) {
                this.variants.put(str, Integer.valueOf(this.variantIndex));
                this.variantIndex += i;
            }
            return this.variants.get(str).intValue();
        }

        public Context(FieldInfo[] fieldInfoArr, SerializeBeanInfo serializeBeanInfo, String str, boolean z, boolean z2) {
            boolean z3;
            this.getters = fieldInfoArr;
            this.className = str;
            this.beanInfo = serializeBeanInfo;
            this.writeDirect = z;
            if (!z2 && !serializeBeanInfo.beanType.isEnum()) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.nonContext = z3;
        }
    }

    public JavaBeanSerializer createJavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        boolean z;
        String strRelease;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        int i;
        Method method;
        Class<?> cls = serializeBeanInfo.beanType;
        if (!cls.isPrimitive()) {
            JSONType jSONType = (JSONType) TypeUtils.getAnnotation(cls, JSONType.class);
            FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
            for (FieldInfo fieldInfo : fieldInfoArr) {
                if (fieldInfo.field == null && (method = fieldInfo.method) != null && method.getDeclaringClass().isInterface()) {
                    return new JavaBeanSerializer(serializeBeanInfo);
                }
            }
            FieldInfo[] fieldInfoArr2 = serializeBeanInfo.sortedFields;
            if (fieldInfoArr2 == serializeBeanInfo.fields) {
                z = true;
            } else {
                z = false;
            }
            if (fieldInfoArr2.length > 256) {
                return new JavaBeanSerializer(serializeBeanInfo);
            }
            for (FieldInfo fieldInfo2 : fieldInfoArr2) {
                if (!ASMUtils.checkName(fieldInfo2.getMember().getName())) {
                    return new JavaBeanSerializer(serializeBeanInfo);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ASMSerializer_");
            sb.append(this.seed.incrementAndGet());
            sb.append("_");
            sb.append(cls.getSimpleName());
            String strRelease2 = StringBuilderCache.release(sb);
            Package r0 = ASMSerializerFactory.class.getPackage();
            if (r0 != null) {
                String name = r0.getName();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name.replace('.', '/'));
                sb2.append("/");
                sb2.append(strRelease2);
                strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(name);
                sb3.append(".");
                sb3.append(strRelease2);
                strRelease2 = StringBuilderCache.release(sb3);
            } else {
                strRelease = strRelease2;
            }
            ASMSerializerFactory.class.getPackage().getName();
            ClassWriter classWriter = new ClassWriter();
            String str2 = strRelease;
            classWriter.visit(49, 33, str2, JavaBeanSerializer, new String[]{ObjectSerializer});
            for (FieldInfo fieldInfo3 : fieldInfoArr2) {
                if (!fieldInfo3.fieldClass.isPrimitive() && fieldInfo3.fieldClass != String.class) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(fieldInfo3.name);
                    sb4.append("_asm_fieldType");
                    new FieldWriter(classWriter, 1, StringBuilderCache.release(sb4), "Ljava/lang/reflect/Type;").visitEnd();
                    if (List.class.isAssignableFrom(fieldInfo3.fieldClass)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(fieldInfo3.name);
                        sb5.append("_asm_list_item_ser_");
                        new FieldWriter(classWriter, 1, StringBuilderCache.release(sb5), ObjectSerializer_desc).visitEnd();
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(fieldInfo3.name);
                    sb6.append("_asm_ser_");
                    new FieldWriter(classWriter, 1, StringBuilderCache.release(sb6), ObjectSerializer_desc).visitEnd();
                }
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("(");
            sb7.append(ASMUtils.desc((Class<?>) SerializeBeanInfo.class));
            sb7.append(")V");
            MethodWriter methodWriter = new MethodWriter(classWriter, 1, "<init>", StringBuilderCache.release(sb7), null, null);
            int i2 = 25;
            methodWriter.visitVarInsn(25, 0);
            methodWriter.visitVarInsn(25, 1);
            String str3 = JavaBeanSerializer;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("(");
            sb8.append(ASMUtils.desc((Class<?>) SerializeBeanInfo.class));
            sb8.append(")V");
            methodWriter.visitMethodInsn(183, str3, "<init>", StringBuilderCache.release(sb8));
            int i3 = 0;
            while (i3 < fieldInfoArr2.length) {
                FieldInfo fieldInfo4 = fieldInfoArr2[i3];
                if (!fieldInfo4.fieldClass.isPrimitive() && fieldInfo4.fieldClass != String.class) {
                    methodWriter.visitVarInsn(i2, 0);
                    if (fieldInfo4.method != null) {
                        methodWriter.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(fieldInfo4.declaringClass)));
                        methodWriter.visitLdcInsn(fieldInfo4.method.getName());
                        methodWriter.visitMethodInsn(184, ASMUtils.type(ASMUtils.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
                    } else {
                        methodWriter.visitVarInsn(i2, 0);
                        methodWriter.visitLdcInsn(Integer.valueOf(i3));
                        methodWriter.visitMethodInsn(183, JavaBeanSerializer, "getFieldType", "(I)Ljava/lang/reflect/Type;");
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(fieldInfo4.name);
                    sb9.append("_asm_fieldType");
                    methodWriter.visitFieldInsn(181, str2, StringBuilderCache.release(sb9), "Ljava/lang/reflect/Type;");
                }
                i3++;
                i2 = 25;
            }
            methodWriter.visitInsn(177);
            methodWriter.visitMaxs(4, 4);
            methodWriter.visitEnd();
            if (jSONType != null) {
                for (SerializerFeature serializerFeature : jSONType.serialzeFeatures()) {
                    if (serializerFeature == SerializerFeature.DisableCircularReferenceDetect) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            } else {
                z2 = false;
            }
            int i4 = 0;
            while (i4 < 3) {
                if (i4 == 0) {
                    str = "write";
                    z4 = z2;
                    z3 = true;
                } else if (i4 == 1) {
                    str = "writeNormal";
                    z4 = z2;
                    z3 = false;
                } else {
                    str = "writeDirectNonContext";
                    z3 = true;
                    z4 = true;
                }
                String str4 = str2;
                Context context = new Context(fieldInfoArr2, serializeBeanInfo, str2, z3, z4);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("(L");
                String str5 = JSONSerializer;
                sb10.append(str5);
                sb10.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                MethodWriter methodWriter2 = new MethodWriter(classWriter, 1, str, StringBuilderCache.release(sb10), null, new String[]{"java/io/IOException"});
                Label label = new Label();
                methodWriter2.visitVarInsn(25, 2);
                methodWriter2.visitJumpInsn(199, label);
                methodWriter2.visitVarInsn(25, 1);
                methodWriter2.visitMethodInsn(182, str5, "writeNull", "()V");
                methodWriter2.visitInsn(177);
                methodWriter2.visitLabel(label);
                methodWriter2.visitVarInsn(25, 1);
                methodWriter2.visitFieldInsn(180, str5, "out", SerializeWriter_desc);
                methodWriter2.visitVarInsn(58, context.var("out"));
                if (!z && !context.writeDirect && (jSONType == null || jSONType.alphabetic())) {
                    Label label2 = new Label();
                    methodWriter2.visitVarInsn(25, context.var("out"));
                    methodWriter2.visitMethodInsn(182, SerializeWriter, "isSortField", "()Z");
                    methodWriter2.visitJumpInsn(154, label2);
                    methodWriter2.visitVarInsn(25, 0);
                    methodWriter2.visitVarInsn(25, 1);
                    methodWriter2.visitVarInsn(25, 2);
                    methodWriter2.visitVarInsn(25, 3);
                    methodWriter2.visitVarInsn(25, 4);
                    methodWriter2.visitVarInsn(21, 5);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("(L");
                    sb11.append(str5);
                    sb11.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    methodWriter2.visitMethodInsn(182, str4, "writeUnsorted", StringBuilderCache.release(sb11));
                    methodWriter2.visitInsn(177);
                    methodWriter2.visitLabel(label2);
                }
                if (context.writeDirect && !z4) {
                    Label label3 = new Label();
                    Label label4 = new Label();
                    methodWriter2.visitVarInsn(25, 0);
                    methodWriter2.visitVarInsn(25, 1);
                    String str6 = JavaBeanSerializer;
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("(L");
                    sb12.append(str5);
                    sb12.append(";)Z");
                    methodWriter2.visitMethodInsn(182, str6, "writeDirect", StringBuilderCache.release(sb12));
                    methodWriter2.visitJumpInsn(154, label4);
                    methodWriter2.visitVarInsn(25, 0);
                    methodWriter2.visitVarInsn(25, 1);
                    methodWriter2.visitVarInsn(25, 2);
                    methodWriter2.visitVarInsn(25, 3);
                    methodWriter2.visitVarInsn(25, 4);
                    methodWriter2.visitVarInsn(21, 5);
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("(L");
                    sb13.append(str5);
                    sb13.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    methodWriter2.visitMethodInsn(182, str4, "writeNormal", StringBuilderCache.release(sb13));
                    methodWriter2.visitInsn(177);
                    methodWriter2.visitLabel(label4);
                    methodWriter2.visitVarInsn(25, context.var("out"));
                    methodWriter2.visitLdcInsn(Integer.valueOf(SerializerFeature.DisableCircularReferenceDetect.mask));
                    methodWriter2.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
                    methodWriter2.visitJumpInsn(153, label3);
                    methodWriter2.visitVarInsn(25, 0);
                    methodWriter2.visitVarInsn(25, 1);
                    methodWriter2.visitVarInsn(25, 2);
                    methodWriter2.visitVarInsn(25, 3);
                    methodWriter2.visitVarInsn(25, 4);
                    methodWriter2.visitVarInsn(21, 5);
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("(L");
                    sb14.append(str5);
                    sb14.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    methodWriter2.visitMethodInsn(182, str4, "writeDirectNonContext", StringBuilderCache.release(sb14));
                    i = 177;
                    methodWriter2.visitInsn(177);
                    methodWriter2.visitLabel(label3);
                } else {
                    i = 177;
                }
                methodWriter2.visitVarInsn(25, 2);
                methodWriter2.visitTypeInsn(192, ASMUtils.type(cls));
                methodWriter2.visitVarInsn(58, context.var("entity"));
                generateWriteMethod(cls, methodWriter2, fieldInfoArr2, context);
                methodWriter2.visitInsn(i);
                methodWriter2.visitMaxs(7, context.variantIndex + 2);
                methodWriter2.visitEnd();
                i4++;
                str2 = str4;
            }
            if (!z) {
                Context context2 = new Context(fieldInfoArr2, serializeBeanInfo, str2, false, z2);
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append("(L");
                String str7 = JSONSerializer;
                sb15.append(str7);
                sb15.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                MethodWriter methodWriter3 = new MethodWriter(classWriter, 1, "writeUnsorted", StringBuilderCache.release(sb15), null, new String[]{"java/io/IOException"});
                methodWriter3.visitVarInsn(25, 1);
                methodWriter3.visitFieldInsn(180, str7, "out", SerializeWriter_desc);
                methodWriter3.visitVarInsn(58, context2.var("out"));
                methodWriter3.visitVarInsn(25, 2);
                methodWriter3.visitTypeInsn(192, ASMUtils.type(cls));
                methodWriter3.visitVarInsn(58, context2.var("entity"));
                generateWriteMethod(cls, methodWriter3, fieldInfoArr, context2);
                methodWriter3.visitInsn(177);
                methodWriter3.visitMaxs(7, context2.variantIndex + 2);
                methodWriter3.visitEnd();
            }
            int i5 = 0;
            while (true) {
                String str8 = "writeAsArray";
                boolean z5 = z2;
                boolean z6 = true;
                while (true) {
                    str2 = str2;
                    Context context3 = new Context(fieldInfoArr2, serializeBeanInfo, str2, z6, z5);
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("(L");
                    String str9 = JSONSerializer;
                    sb16.append(str9);
                    sb16.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    MethodWriter methodWriter4 = new MethodWriter(classWriter, 1, str8, StringBuilderCache.release(sb16), null, new String[]{"java/io/IOException"});
                    methodWriter4.visitVarInsn(25, 1);
                    methodWriter4.visitFieldInsn(180, str9, "out", SerializeWriter_desc);
                    methodWriter4.visitVarInsn(58, context3.var("out"));
                    methodWriter4.visitVarInsn(25, 2);
                    methodWriter4.visitTypeInsn(192, ASMUtils.type(cls));
                    methodWriter4.visitVarInsn(58, context3.var("entity"));
                    generateWriteAsArray(cls, methodWriter4, fieldInfoArr2, context3);
                    methodWriter4.visitInsn(177);
                    methodWriter4.visitMaxs(7, context3.variantIndex + 2);
                    methodWriter4.visitEnd();
                    i5++;
                    if (i5 < 3) {
                        if (i5 != 0) {
                            if (i5 == 1) {
                                str8 = "writeAsArrayNormal";
                                z5 = z2;
                                z6 = false;
                            } else {
                                str8 = "writeAsArrayNonContext";
                                z6 = true;
                                z5 = true;
                            }
                        }
                    } else {
                        byte[] byteArray = classWriter.toByteArray();
                        return (JavaBeanSerializer) this.classLoader.defineClassPublic(strRelease2, byteArray, 0, byteArray.length).getConstructor(SerializeBeanInfo.class).newInstance(serializeBeanInfo);
                    }
                }
            }
        } else {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("unsupportd class ");
            sb17.append(cls.getName());
            throw new JSONException(StringBuilderCache.release(sb17));
        }
    }

    private void _seperator(MethodVisitor methodVisitor, Context context) {
        methodVisitor.visitVarInsn(16, 44);
        methodVisitor.visitVarInsn(54, context.var("seperator"));
    }

    private void _writeFieldName(MethodVisitor methodVisitor, Context context) {
        if (context.writeDirect) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldNameDirect", "(Ljava/lang/String;)V");
        } else {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitInsn(3);
            methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldName", "(Ljava/lang/String;Z)V");
        }
    }

    private void _after(MethodVisitor methodVisitor, Context context) {
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        String str = JavaBeanSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(JSONSerializer);
        sb.append(";Ljava/lang/Object;C)C");
        methodVisitor.visitMethodInsn(182, str, "writeAfter", StringBuilderCache.release(sb));
        methodVisitor.visitVarInsn(54, context.var("seperator"));
    }

    private void _before(MethodVisitor methodVisitor, Context context) {
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        String str = JavaBeanSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(JSONSerializer);
        sb.append(";Ljava/lang/Object;C)C");
        methodVisitor.visitMethodInsn(182, str, "writeBefore", StringBuilderCache.release(sb));
        methodVisitor.visitVarInsn(54, context.var("seperator"));
    }

    private void _get(MethodVisitor methodVisitor, Context context, FieldInfo fieldInfo) {
        int i;
        Method method = fieldInfo.method;
        if (method != null) {
            methodVisitor.visitVarInsn(25, context.var("entity"));
            Class<?> declaringClass = method.getDeclaringClass();
            if (declaringClass.isInterface()) {
                i = 185;
            } else {
                i = 182;
            }
            methodVisitor.visitMethodInsn(i, ASMUtils.type(declaringClass), method.getName(), ASMUtils.desc(method));
            if (!method.getReturnType().equals(fieldInfo.fieldClass)) {
                methodVisitor.visitTypeInsn(192, ASMUtils.type(fieldInfo.fieldClass));
                return;
            }
            return;
        }
        methodVisitor.visitVarInsn(25, context.var("entity"));
        Field field = fieldInfo.field;
        methodVisitor.visitFieldInsn(180, ASMUtils.type(fieldInfo.declaringClass), field.getName(), ASMUtils.desc(field.getType()));
        if (field.getType().equals(fieldInfo.fieldClass)) {
            return;
        }
        methodVisitor.visitTypeInsn(192, ASMUtils.type(fieldInfo.fieldClass));
    }

    private void _getFieldSer(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        String str = context.className;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fieldInfo.name);
        sb.append("_asm_ser_");
        String strRelease = StringBuilderCache.release(sb);
        String str2 = ObjectSerializer_desc;
        methodVisitor.visitFieldInsn(180, str, strRelease, str2);
        methodVisitor.visitJumpInsn(199, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        String str3 = JSONSerializer;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(Ljava/lang/Class;)");
        sb2.append(str2);
        methodVisitor.visitMethodInsn(182, str3, "getObjectWriter", StringBuilderCache.release(sb2));
        String str4 = context.className;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(fieldInfo.name);
        sb3.append("_asm_ser_");
        methodVisitor.visitFieldInsn(181, str4, StringBuilderCache.release(sb3), str2);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        String str5 = context.className;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(fieldInfo.name);
        sb4.append("_asm_ser_");
        methodVisitor.visitFieldInsn(180, str5, StringBuilderCache.release(sb4), str2);
    }

    private void _apply(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Class<?> cls = fieldInfo.fieldClass;
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(25, Context.fieldName);
        if (cls == Byte.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("byte"));
            methodVisitor.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        } else if (cls == Short.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("short"));
            methodVisitor.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        } else if (cls == Integer.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("int"));
            methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        } else if (cls == Character.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("char"));
            methodVisitor.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
        } else if (cls == Long.TYPE) {
            methodVisitor.visitVarInsn(22, context.var("long", 2));
            methodVisitor.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        } else if (cls == Float.TYPE) {
            methodVisitor.visitVarInsn(23, context.var("float"));
            methodVisitor.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        } else if (cls == Double.TYPE) {
            methodVisitor.visitVarInsn(24, context.var("double", 2));
            methodVisitor.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        } else if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("boolean"));
            methodVisitor.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
        } else if (cls == BigDecimal.class) {
            methodVisitor.visitVarInsn(25, context.var("decimal"));
        } else if (cls == String.class) {
            methodVisitor.visitVarInsn(25, context.var("string"));
        } else if (cls.isEnum()) {
            methodVisitor.visitVarInsn(25, context.var("enum"));
        } else if (List.class.isAssignableFrom(cls)) {
            methodVisitor.visitVarInsn(25, context.var("list"));
        } else {
            methodVisitor.visitVarInsn(25, context.var("object"));
        }
        String str = JavaBeanSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(JSONSerializer);
        sb.append(";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
        methodVisitor.visitMethodInsn(182, str, "apply", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void _if_write_null(com.alibaba.fastjson.asm.MethodVisitor r13, com.alibaba.fastjson.util.FieldInfo r14, com.alibaba.fastjson.serializer.ASMSerializerFactory.Context r15) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.ASMSerializerFactory._if_write_null(com.alibaba.fastjson.asm.MethodVisitor, com.alibaba.fastjson.util.FieldInfo, com.alibaba.fastjson.serializer.ASMSerializerFactory$Context):void");
    }

    private void _processKey(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        methodVisitor.visitVarInsn(21, context.var("hasNameFilters"));
        methodVisitor.visitJumpInsn(153, label);
        Class<?> cls = fieldInfo.fieldClass;
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(25, Context.fieldName);
        if (cls == Byte.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("byte"));
            methodVisitor.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        } else if (cls == Short.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("short"));
            methodVisitor.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        } else if (cls == Integer.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("int"));
            methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        } else if (cls == Character.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("char"));
            methodVisitor.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
        } else if (cls == Long.TYPE) {
            methodVisitor.visitVarInsn(22, context.var("long", 2));
            methodVisitor.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        } else if (cls == Float.TYPE) {
            methodVisitor.visitVarInsn(23, context.var("float"));
            methodVisitor.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        } else if (cls == Double.TYPE) {
            methodVisitor.visitVarInsn(24, context.var("double", 2));
            methodVisitor.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        } else if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("boolean"));
            methodVisitor.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
        } else if (cls == BigDecimal.class) {
            methodVisitor.visitVarInsn(25, context.var("decimal"));
        } else if (cls == String.class) {
            methodVisitor.visitVarInsn(25, context.var("string"));
        } else if (cls.isEnum()) {
            methodVisitor.visitVarInsn(25, context.var("enum"));
        } else if (List.class.isAssignableFrom(cls)) {
            methodVisitor.visitVarInsn(25, context.var("list"));
        } else {
            methodVisitor.visitVarInsn(25, context.var("object"));
        }
        String str = JavaBeanSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(JSONSerializer);
        sb.append(";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;");
        methodVisitor.visitMethodInsn(182, str, "processKey", StringBuilderCache.release(sb));
        methodVisitor.visitVarInsn(58, Context.fieldName);
        methodVisitor.visitLabel(label);
    }

    private void _object(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(58, context.var("object"));
        _filters(methodVisitor, fieldInfo, context, label);
        _writeObject(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitLabel(label);
    }

    private void _labelApply(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(fieldInfo.label);
        String str = JavaBeanSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(JSONSerializer);
        sb.append(";Ljava/lang/String;)Z");
        methodVisitor.visitMethodInsn(182, str, "applyLabel", StringBuilderCache.release(sb));
        methodVisitor.visitJumpInsn(153, label);
    }

    private void _decimal(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(58, context.var("decimal"));
        _filters(methodVisitor, fieldInfo, context, label);
        Label label2 = new Label();
        Label label3 = new Label();
        Label label4 = new Label();
        methodVisitor.visitLabel(label2);
        methodVisitor.visitVarInsn(25, context.var("decimal"));
        methodVisitor.visitJumpInsn(199, label3);
        _if_write_null(methodVisitor, fieldInfo, context);
        methodVisitor.visitJumpInsn(167, label4);
        methodVisitor.visitLabel(label3);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        methodVisitor.visitVarInsn(25, Context.fieldName);
        methodVisitor.visitVarInsn(25, context.var("decimal"));
        methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
        _seperator(methodVisitor, context);
        methodVisitor.visitJumpInsn(167, label4);
        methodVisitor.visitLabel(label4);
        methodVisitor.visitLabel(label);
    }

    private void _double(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(57, context.var("double", 2));
        _filters(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        methodVisitor.visitVarInsn(25, Context.fieldName);
        methodVisitor.visitVarInsn(24, context.var("double", 2));
        methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;D)V");
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label);
    }

    private void _filters(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
        if (fieldInfo.fieldTransient) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.SkipTransientField.mask));
            methodVisitor.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
            methodVisitor.visitJumpInsn(154, label);
        }
        _notWriteDefault(methodVisitor, fieldInfo, context, label);
        if (context.writeDirect) {
            return;
        }
        _apply(methodVisitor, fieldInfo, context);
        methodVisitor.visitJumpInsn(153, label);
        _processKey(methodVisitor, fieldInfo, context);
        _processValue(methodVisitor, fieldInfo, context, label);
    }

    private void _float(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(56, context.var("float"));
        _filters(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        methodVisitor.visitVarInsn(25, Context.fieldName);
        methodVisitor.visitVarInsn(23, context.var("float"));
        methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;F)V");
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label);
    }

    private void _long(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(55, context.var("long", 2));
        _filters(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        methodVisitor.visitVarInsn(25, Context.fieldName);
        methodVisitor.visitVarInsn(22, context.var("long", 2));
        methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;J)V");
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label);
    }

    private void _nameApply(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
        if (!context.writeDirect) {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitVarInsn(25, Context.fieldName);
            String str = JavaBeanSerializer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("(L");
            sb.append(JSONSerializer);
            sb.append(";Ljava/lang/Object;Ljava/lang/String;)Z");
            methodVisitor.visitMethodInsn(182, str, "applyName", StringBuilderCache.release(sb));
            methodVisitor.visitJumpInsn(153, label);
            _labelApply(methodVisitor, fieldInfo, context, label);
        }
        if (fieldInfo.field == null) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.IgnoreNonFieldGetter.mask));
            methodVisitor.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
            methodVisitor.visitJumpInsn(154, label);
        }
    }

    private void _enum(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label3);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitTypeInsn(192, "java/lang/Enum");
        methodVisitor.visitVarInsn(58, context.var("enum"));
        _filters(methodVisitor, fieldInfo, context, label3);
        methodVisitor.visitVarInsn(25, context.var("enum"));
        methodVisitor.visitJumpInsn(199, label);
        _if_write_null(methodVisitor, fieldInfo, context);
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label);
        if (context.writeDirect) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(21, context.var("seperator"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitVarInsn(25, context.var("enum"));
            methodVisitor.visitMethodInsn(182, "java/lang/Enum", "name", "()Ljava/lang/String;");
            methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValueStringWithDoubleQuote", "(CLjava/lang/String;Ljava/lang/String;)V");
        } else {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(21, context.var("seperator"));
            String str = SerializeWriter;
            methodVisitor.visitMethodInsn(182, str, "write", "(I)V");
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitInsn(3);
            methodVisitor.visitMethodInsn(182, str, "writeFieldName", "(Ljava/lang/String;Z)V");
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, context.var("enum"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
            methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        }
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label2);
        methodVisitor.visitLabel(label3);
    }

    private void _getListFieldItemSer(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        String str = context.className;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fieldInfo.name);
        sb.append("_asm_list_item_ser_");
        String strRelease = StringBuilderCache.release(sb);
        String str2 = ObjectSerializer_desc;
        methodVisitor.visitFieldInsn(180, str, strRelease, str2);
        methodVisitor.visitJumpInsn(199, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls)));
        String str3 = JSONSerializer;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(Ljava/lang/Class;)");
        sb2.append(str2);
        methodVisitor.visitMethodInsn(182, str3, "getObjectWriter", StringBuilderCache.release(sb2));
        String str4 = context.className;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(fieldInfo.name);
        sb3.append("_asm_list_item_ser_");
        methodVisitor.visitFieldInsn(181, str4, StringBuilderCache.release(sb3), str2);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        String str5 = context.className;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(fieldInfo.name);
        sb4.append("_asm_list_item_ser_");
        methodVisitor.visitFieldInsn(180, str5, StringBuilderCache.release(sb4), str2);
    }

    private void _notWriteDefault(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
        if (context.writeDirect) {
            return;
        }
        Label label2 = new Label();
        methodVisitor.visitVarInsn(21, context.var("notWriteDefaultValue"));
        methodVisitor.visitJumpInsn(153, label2);
        Class<?> cls = fieldInfo.fieldClass;
        if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("boolean"));
            methodVisitor.visitJumpInsn(153, label);
        } else if (cls == Byte.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("byte"));
            methodVisitor.visitJumpInsn(153, label);
        } else if (cls == Short.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("short"));
            methodVisitor.visitJumpInsn(153, label);
        } else if (cls == Integer.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("int"));
            methodVisitor.visitJumpInsn(153, label);
        } else if (cls == Long.TYPE) {
            methodVisitor.visitVarInsn(22, context.var("long"));
            methodVisitor.visitInsn(9);
            methodVisitor.visitInsn(148);
            methodVisitor.visitJumpInsn(153, label);
        } else if (cls == Float.TYPE) {
            methodVisitor.visitVarInsn(23, context.var("float"));
            methodVisitor.visitInsn(11);
            methodVisitor.visitInsn(149);
            methodVisitor.visitJumpInsn(153, label);
        } else if (cls == Double.TYPE) {
            methodVisitor.visitVarInsn(24, context.var("double"));
            methodVisitor.visitInsn(14);
            methodVisitor.visitInsn(151);
            methodVisitor.visitJumpInsn(153, label);
        }
        methodVisitor.visitLabel(label2);
    }

    private void _string(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Label label = new Label();
        if (fieldInfo.name.equals(context.beanInfo.typeKey)) {
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, 4);
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitMethodInsn(182, JSONSerializer, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
            methodVisitor.visitJumpInsn(154, label);
        }
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(58, context.var("string"));
        _filters(methodVisitor, fieldInfo, context, label);
        Label label2 = new Label();
        Label label3 = new Label();
        methodVisitor.visitVarInsn(25, context.var("string"));
        methodVisitor.visitJumpInsn(199, label2);
        _if_write_null(methodVisitor, fieldInfo, context);
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label2);
        if ("trim".equals(fieldInfo.format)) {
            methodVisitor.visitVarInsn(25, context.var("string"));
            methodVisitor.visitMethodInsn(182, "java/lang/String", "trim", "()Ljava/lang/String;");
            methodVisitor.visitVarInsn(58, context.var("string"));
        }
        if (context.writeDirect) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(21, context.var("seperator"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitVarInsn(25, context.var("string"));
            methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValueStringWithDoubleQuoteCheck", "(CLjava/lang/String;Ljava/lang/String;)V");
        } else {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(21, context.var("seperator"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitVarInsn(25, context.var("string"));
            methodVisitor.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/lang/String;)V");
        }
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label3);
        methodVisitor.visitLabel(label);
    }

    private void _processValue(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
        Label label2 = new Label();
        Class<?> cls = fieldInfo.fieldClass;
        if (cls.isPrimitive()) {
            Label label3 = new Label();
            methodVisitor.visitVarInsn(21, context.var("checkValue"));
            methodVisitor.visitJumpInsn(154, label3);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
            methodVisitor.visitVarInsn(58, Context.processValue);
            methodVisitor.visitJumpInsn(167, label2);
            methodVisitor.visitLabel(label3);
        }
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitLdcInsn(Integer.valueOf(context.getFieldOrinal(fieldInfo.name)));
        String str = JavaBeanSerializer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(I)");
        sb.append(ASMUtils.desc((Class<?>) BeanContext.class));
        methodVisitor.visitMethodInsn(182, str, "getBeanContext", StringBuilderCache.release(sb));
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(25, Context.fieldName);
        if (cls == Byte.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("byte"));
            methodVisitor.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Short.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("short"));
            methodVisitor.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Integer.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("int"));
            methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Character.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("char"));
            methodVisitor.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Long.TYPE) {
            methodVisitor.visitVarInsn(22, context.var("long", 2));
            methodVisitor.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Float.TYPE) {
            methodVisitor.visitVarInsn(23, context.var("float"));
            methodVisitor.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Double.TYPE) {
            methodVisitor.visitVarInsn(24, context.var("double", 2));
            methodVisitor.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(21, context.var("boolean"));
            methodVisitor.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(58, Context.original);
        } else if (cls == BigDecimal.class) {
            methodVisitor.visitVarInsn(25, context.var("decimal"));
            methodVisitor.visitVarInsn(58, Context.original);
            methodVisitor.visitVarInsn(25, Context.original);
        } else if (cls == String.class) {
            methodVisitor.visitVarInsn(25, context.var("string"));
            methodVisitor.visitVarInsn(58, Context.original);
            methodVisitor.visitVarInsn(25, Context.original);
        } else if (cls.isEnum()) {
            methodVisitor.visitVarInsn(25, context.var("enum"));
            methodVisitor.visitVarInsn(58, Context.original);
            methodVisitor.visitVarInsn(25, Context.original);
        } else if (List.class.isAssignableFrom(cls)) {
            methodVisitor.visitVarInsn(25, context.var("list"));
            methodVisitor.visitVarInsn(58, Context.original);
            methodVisitor.visitVarInsn(25, Context.original);
        } else {
            methodVisitor.visitVarInsn(25, context.var("object"));
            methodVisitor.visitVarInsn(58, Context.original);
            methodVisitor.visitVarInsn(25, Context.original);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(L");
        sb2.append(JSONSerializer);
        sb2.append(";");
        sb2.append(ASMUtils.desc((Class<?>) BeanContext.class));
        sb2.append("Ljava/lang/Object;Ljava/lang/String;");
        sb2.append("Ljava/lang/Object;");
        sb2.append(")Ljava/lang/Object;Ljava/lang/Integer;");
        methodVisitor.visitMethodInsn(182, str, "processValue", StringBuilderCache.release(sb2));
        methodVisitor.visitVarInsn(58, Context.processValue);
        methodVisitor.visitVarInsn(25, Context.original);
        methodVisitor.visitVarInsn(25, Context.processValue);
        methodVisitor.visitJumpInsn(165, label2);
        _writeObject(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitJumpInsn(167, label);
        methodVisitor.visitLabel(label2);
    }

    private void _writeObject(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
        boolean z;
        boolean z2;
        String str;
        String format = fieldInfo.getFormat();
        Class<?> cls = fieldInfo.fieldClass;
        Label label2 = new Label();
        if (context.writeDirect) {
            methodVisitor.visitVarInsn(25, context.var("object"));
        } else {
            methodVisitor.visitVarInsn(25, Context.processValue);
        }
        methodVisitor.visitInsn(89);
        methodVisitor.visitVarInsn(58, context.var("object"));
        methodVisitor.visitJumpInsn(199, label2);
        _if_write_null(methodVisitor, fieldInfo, context);
        methodVisitor.visitJumpInsn(167, label);
        methodVisitor.visitLabel(label2);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        methodVisitor.visitMethodInsn(182, SerializeWriter, "write", "(I)V");
        _writeFieldName(methodVisitor, context);
        Label label3 = new Label();
        Label label4 = new Label();
        if (Modifier.isPublic(cls.getModifiers()) && !ParserConfig.isPrimitive2(cls)) {
            methodVisitor.visitVarInsn(25, context.var("object"));
            methodVisitor.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls)));
            methodVisitor.visitJumpInsn(166, label4);
            _getFieldSer(context, methodVisitor, fieldInfo);
            methodVisitor.visitVarInsn(58, context.var("fied_ser"));
            Label label5 = new Label();
            Label label6 = new Label();
            methodVisitor.visitVarInsn(25, context.var("fied_ser"));
            String str2 = JavaBeanSerializer;
            methodVisitor.visitTypeInsn(193, str2);
            methodVisitor.visitJumpInsn(153, label5);
            int i = fieldInfo.serialzeFeatures;
            if ((SerializerFeature.DisableCircularReferenceDetect.mask & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((SerializerFeature.BeanToArray.mask & i) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z || (context.nonContext && context.writeDirect)) {
                if (z2) {
                    str = "writeAsArrayNonContext";
                } else {
                    str = "writeDirectNonContext";
                }
            } else if (!z2) {
                str = "write";
            } else {
                str = "writeAsArray";
            }
            methodVisitor.visitVarInsn(25, context.var("fied_ser"));
            methodVisitor.visitTypeInsn(192, str2);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, context.var("object"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitVarInsn(25, 0);
            String str3 = context.className;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fieldInfo.name);
            sb.append("_asm_fieldType");
            methodVisitor.visitFieldInsn(180, str3, StringBuilderCache.release(sb), "Ljava/lang/reflect/Type;");
            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("(L");
            String str4 = JSONSerializer;
            sb2.append(str4);
            sb2.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            methodVisitor.visitMethodInsn(182, str2, str, StringBuilderCache.release(sb2));
            methodVisitor.visitJumpInsn(167, label6);
            methodVisitor.visitLabel(label5);
            methodVisitor.visitVarInsn(25, context.var("fied_ser"));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, context.var("object"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitVarInsn(25, 0);
            String str5 = context.className;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(fieldInfo.name);
            sb3.append("_asm_fieldType");
            methodVisitor.visitFieldInsn(180, str5, StringBuilderCache.release(sb3), "Ljava/lang/reflect/Type;");
            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
            String str6 = ObjectSerializer;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("(L");
            sb4.append(str4);
            sb4.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            methodVisitor.visitMethodInsn(185, str6, "write", StringBuilderCache.release(sb4));
            methodVisitor.visitLabel(label6);
            methodVisitor.visitJumpInsn(167, label3);
        }
        methodVisitor.visitLabel(label4);
        methodVisitor.visitVarInsn(25, 1);
        if (context.writeDirect) {
            methodVisitor.visitVarInsn(25, context.var("object"));
        } else {
            methodVisitor.visitVarInsn(25, Context.processValue);
        }
        if (format != null) {
            methodVisitor.visitLdcInsn(format);
            methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
        } else {
            methodVisitor.visitVarInsn(25, Context.fieldName);
            Type type = fieldInfo.fieldType;
            if ((type instanceof Class) && ((Class) type).isPrimitive()) {
                methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            } else {
                if (fieldInfo.fieldClass == String.class) {
                    methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc((Class<?>) String.class)));
                } else {
                    methodVisitor.visitVarInsn(25, 0);
                    String str7 = context.className;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(fieldInfo.name);
                    sb5.append("_asm_fieldType");
                    methodVisitor.visitFieldInsn(180, str7, StringBuilderCache.release(sb5), "Ljava/lang/reflect/Type;");
                }
                methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            }
        }
        methodVisitor.visitLabel(label3);
        _seperator(methodVisitor, context);
    }

    private void _list(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
        Class<?> cls2;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        Type collectionItemType = TypeUtils.getCollectionItemType(fieldInfo.fieldType);
        Class<?> cls3 = null;
        if (collectionItemType instanceof Class) {
            cls2 = (Class) collectionItemType;
        } else {
            cls2 = null;
        }
        if (cls2 != Object.class && cls2 != Serializable.class) {
            cls3 = cls2;
        }
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitTypeInsn(192, "java/util/List");
        methodVisitor.visitVarInsn(58, context.var("list"));
        _filters(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitVarInsn(25, context.var("list"));
        methodVisitor.visitJumpInsn(199, label2);
        _if_write_null(methodVisitor, fieldInfo, context);
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label2);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        String str2 = SerializeWriter;
        methodVisitor.visitMethodInsn(182, str2, "write", "(I)V");
        _writeFieldName(methodVisitor, context);
        methodVisitor.visitVarInsn(25, context.var("list"));
        methodVisitor.visitMethodInsn(185, "java/util/List", "size", "()I");
        methodVisitor.visitVarInsn(54, context.var("size"));
        Label label4 = new Label();
        Label label5 = new Label();
        methodVisitor.visitVarInsn(21, context.var("size"));
        methodVisitor.visitInsn(3);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label4);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitLdcInsn("[]");
        methodVisitor.visitMethodInsn(182, str2, "write", "(Ljava/lang/String;)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label4);
        if (!context.nonContext) {
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, context.var("list"));
            methodVisitor.visitVarInsn(25, Context.fieldName);
            methodVisitor.visitMethodInsn(182, JSONSerializer, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)V");
        }
        if (collectionItemType == String.class && context.writeDirect) {
            i = 25;
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(25, context.var("list"));
            methodVisitor.visitMethodInsn(182, str2, "write", "(Ljava/util/List;)V");
            i4 = 182;
            i3 = 1;
        } else {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(16, 91);
            methodVisitor.visitMethodInsn(182, str2, "write", "(I)V");
            Label label6 = new Label();
            Label label7 = new Label();
            Label label8 = new Label();
            methodVisitor.visitInsn(3);
            methodVisitor.visitVarInsn(54, context.var("i"));
            methodVisitor.visitLabel(label6);
            methodVisitor.visitVarInsn(21, context.var("i"));
            methodVisitor.visitVarInsn(21, context.var("size"));
            methodVisitor.visitJumpInsn(162, label8);
            methodVisitor.visitVarInsn(21, context.var("i"));
            methodVisitor.visitJumpInsn(153, label7);
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(16, 44);
            methodVisitor.visitMethodInsn(182, str2, "write", "(I)V");
            methodVisitor.visitLabel(label7);
            methodVisitor.visitVarInsn(25, context.var("list"));
            methodVisitor.visitVarInsn(21, context.var("i"));
            methodVisitor.visitMethodInsn(185, "java/util/List", FetchV3Method.METHOD_GET, "(I)Ljava/lang/Object;");
            methodVisitor.visitVarInsn(58, context.var("list_item"));
            Label label9 = new Label();
            Label label10 = new Label();
            methodVisitor.visitVarInsn(25, context.var("list_item"));
            methodVisitor.visitJumpInsn(199, label10);
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitMethodInsn(182, str2, "writeNull", "()V");
            methodVisitor.visitJumpInsn(167, label9);
            methodVisitor.visitLabel(label10);
            Label label11 = new Label();
            Label label12 = new Label();
            if (cls3 != null && Modifier.isPublic(cls3.getModifiers())) {
                methodVisitor.visitVarInsn(25, context.var("list_item"));
                methodVisitor.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                methodVisitor.visitJumpInsn(166, label12);
                _getListFieldItemSer(context, methodVisitor, fieldInfo, cls3);
                methodVisitor.visitVarInsn(58, context.var("list_item_desc"));
                Label label13 = new Label();
                Label label14 = new Label();
                if (context.writeDirect) {
                    if (!context.nonContext) {
                        str = "write";
                    } else {
                        str = "writeDirectNonContext";
                    }
                    methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                    String str3 = JavaBeanSerializer;
                    methodVisitor.visitTypeInsn(193, str3);
                    methodVisitor.visitJumpInsn(153, label13);
                    methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                    methodVisitor.visitTypeInsn(192, str3);
                    methodVisitor.visitVarInsn(25, 1);
                    methodVisitor.visitVarInsn(25, context.var("list_item"));
                    if (context.nonContext) {
                        methodVisitor.visitInsn(1);
                    } else {
                        methodVisitor.visitVarInsn(21, context.var("i"));
                        methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    }
                    methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                    methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("(L");
                    sb.append(JSONSerializer);
                    sb.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    methodVisitor.visitMethodInsn(182, str3, str, StringBuilderCache.release(sb));
                    methodVisitor.visitJumpInsn(167, label14);
                    methodVisitor.visitLabel(label13);
                }
                methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                methodVisitor.visitVarInsn(25, 1);
                methodVisitor.visitVarInsn(25, context.var("list_item"));
                if (context.nonContext) {
                    methodVisitor.visitInsn(1);
                } else {
                    methodVisitor.visitVarInsn(21, context.var("i"));
                    methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                }
                methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                String str4 = ObjectSerializer;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("(L");
                sb2.append(JSONSerializer);
                sb2.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                methodVisitor.visitMethodInsn(185, str4, "write", StringBuilderCache.release(sb2));
                methodVisitor.visitLabel(label14);
                methodVisitor.visitJumpInsn(167, label11);
            }
            methodVisitor.visitLabel(label12);
            i = 25;
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, context.var("list_item"));
            if (context.nonContext) {
                methodVisitor.visitInsn(1);
            } else {
                methodVisitor.visitVarInsn(21, context.var("i"));
                methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            }
            if (cls3 != null && Modifier.isPublic(cls3.getModifiers())) {
                methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc((Class<?>) collectionItemType)));
                methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                i2 = 182;
                methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            } else {
                i2 = 182;
                methodVisitor.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            }
            methodVisitor.visitLabel(label11);
            methodVisitor.visitLabel(label9);
            i3 = 1;
            methodVisitor.visitIincInsn(context.var("i"), 1);
            methodVisitor.visitJumpInsn(167, label6);
            methodVisitor.visitLabel(label8);
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(16, 93);
            i4 = 182;
            methodVisitor.visitMethodInsn(i2, str2, "write", "(I)V");
        }
        methodVisitor.visitVarInsn(i, i3);
        methodVisitor.visitMethodInsn(i4, JSONSerializer, "popContext", "()V");
        methodVisitor.visitLabel(label5);
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label3);
        methodVisitor.visitLabel(label);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0496  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void generateWriteMethod(java.lang.Class<?> r25, com.alibaba.fastjson.asm.MethodVisitor r26, com.alibaba.fastjson.util.FieldInfo[] r27, com.alibaba.fastjson.serializer.ASMSerializerFactory.Context r28) {
        /*
            Method dump skipped, instructions count: 1212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.ASMSerializerFactory.generateWriteMethod(java.lang.Class, com.alibaba.fastjson.asm.MethodVisitor, com.alibaba.fastjson.util.FieldInfo[], com.alibaba.fastjson.serializer.ASMSerializerFactory$Context):void");
    }

    private void _int(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, int i, char c) {
        Label label = new Label();
        _nameApply(methodVisitor, fieldInfo, context, label);
        _get(methodVisitor, context, fieldInfo);
        methodVisitor.visitVarInsn(54, i);
        _filters(methodVisitor, fieldInfo, context, label);
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(21, context.var("seperator"));
        methodVisitor.visitVarInsn(25, Context.fieldName);
        methodVisitor.visitVarInsn(21, i);
        String str = SerializeWriter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(CLjava/lang/String;");
        sb.append(c);
        sb.append(")V");
        methodVisitor.visitMethodInsn(182, str, "writeFieldValue", StringBuilderCache.release(sb));
        _seperator(methodVisitor, context);
        methodVisitor.visitLabel(label);
    }
}
