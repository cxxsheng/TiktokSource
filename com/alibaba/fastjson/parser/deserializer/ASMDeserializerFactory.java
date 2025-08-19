package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.asm.ClassWriter;
import com.alibaba.fastjson.asm.FieldWriter;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.asm.MethodVisitor;
import com.alibaba.fastjson.asm.MethodWriter;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.SymbolTable;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes49.dex */
public class ASMDeserializerFactory implements Opcodes {
    public static final String DefaultJSONParser = ASMUtils.type(DefaultJSONParser.class);
    public static final String JSONLexerBase = ASMUtils.type(JSONLexerBase.class);
    public final ASMClassLoader classLoader;
    public final AtomicLong seed = new AtomicLong();

    private void _deserialzeArrayMapping(ClassWriter classWriter, Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(DefaultJSONParser);
        sb.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "deserialzeArrayMapping", StringBuilderCache.release(sb), null, null);
        defineVarLexer(context, methodWriter);
        _createInstance(context, methodWriter);
        FieldInfo[] fieldInfoArr = context.beanInfo.sortedFields;
        int length = fieldInfoArr.length;
        int i4 = 0;
        while (i4 < length) {
            if (i4 == length - 1) {
                z = true;
                i = 93;
            } else {
                z = false;
                i = 44;
            }
            FieldInfo fieldInfo = fieldInfoArr[i4];
            Class<?> cls = fieldInfo.fieldClass;
            Type type = fieldInfo.fieldType;
            if (cls != Byte.TYPE && cls != Short.TYPE && cls != Integer.TYPE) {
                if (cls == Byte.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String str = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(fieldInfo.name);
                    sb2.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb2)));
                    Label label = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
                    methodWriter.visitInsn(1);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(fieldInfo.name);
                    sb3.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb3)));
                    methodWriter.visitLabel(label);
                } else if (cls == Short.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String str2 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str2, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(fieldInfo.name);
                    sb4.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb4)));
                    Label label2 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str2, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label2);
                    methodWriter.visitInsn(1);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(fieldInfo.name);
                    sb5.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb5)));
                    methodWriter.visitLabel(label2);
                } else if (cls == Integer.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String str3 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str3, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(fieldInfo.name);
                    sb6.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb6)));
                    Label label3 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str3, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label3);
                    methodWriter.visitInsn(1);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(fieldInfo.name);
                    sb7.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb7)));
                    methodWriter.visitLabel(label3);
                } else if (cls == Long.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanLong", "(C)J");
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(fieldInfo.name);
                    sb8.append("_asm");
                    methodWriter.visitVarInsn(55, context.var(StringBuilderCache.release(sb8), 2));
                } else if (cls == Long.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String str4 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str4, "scanLong", "(C)J");
                    methodWriter.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(fieldInfo.name);
                    sb9.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb9)));
                    Label label4 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str4, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label4);
                    methodWriter.visitInsn(1);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(fieldInfo.name);
                    sb10.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb10)));
                    methodWriter.visitLabel(label4);
                } else if (cls == Boolean.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanBoolean", "(C)Z");
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(fieldInfo.name);
                    sb11.append("_asm");
                    methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb11)));
                } else if (cls == Float.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFloat", "(C)F");
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(fieldInfo.name);
                    sb12.append("_asm");
                    methodWriter.visitVarInsn(56, context.var(StringBuilderCache.release(sb12)));
                } else if (cls == Float.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String str5 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str5, "scanFloat", "(C)F");
                    methodWriter.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(fieldInfo.name);
                    sb13.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb13)));
                    Label label5 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str5, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label5);
                    methodWriter.visitInsn(1);
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append(fieldInfo.name);
                    sb14.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb14)));
                    methodWriter.visitLabel(label5);
                } else if (cls == Double.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanDouble", "(C)D");
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append(fieldInfo.name);
                    sb15.append("_asm");
                    methodWriter.visitVarInsn(57, context.var(StringBuilderCache.release(sb15), 2));
                } else if (cls == Double.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String str6 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str6, "scanDouble", "(C)D");
                    methodWriter.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append(fieldInfo.name);
                    sb16.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb16)));
                    Label label6 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str6, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label6);
                    methodWriter.visitInsn(1);
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append(fieldInfo.name);
                    sb17.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb17)));
                    methodWriter.visitLabel(label6);
                } else if (cls == Character.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
                    methodWriter.visitInsn(3);
                    methodWriter.visitMethodInsn(182, "java/lang/String", "charAt", "(I)C");
                    StringBuilder sb18 = StringBuilderCache.get();
                    sb18.append(fieldInfo.name);
                    sb18.append("_asm");
                    methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb18)));
                } else if (cls == String.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
                    StringBuilder sb19 = StringBuilderCache.get();
                    sb19.append(fieldInfo.name);
                    sb19.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb19)));
                } else if (cls == BigDecimal.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanDecimal", "(C)Ljava/math/BigDecimal;");
                    StringBuilder sb20 = StringBuilderCache.get();
                    sb20.append(fieldInfo.name);
                    sb20.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb20)));
                } else if (cls == Date.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanDate", "(C)Ljava/util/Date;");
                    StringBuilder sb21 = StringBuilderCache.get();
                    sb21.append(fieldInfo.name);
                    sb21.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb21)));
                } else if (cls == UUID.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanUUID", "(C)Ljava/util/UUID;");
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append(fieldInfo.name);
                    sb22.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb22)));
                } else if (cls.isEnum()) {
                    Label label7 = new Label();
                    Label label8 = new Label();
                    Label label9 = new Label();
                    Label label10 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    String str7 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str7, "getCurrent", "()C");
                    methodWriter.visitInsn(89);
                    methodWriter.visitVarInsn(54, context.var("ch"));
                    methodWriter.visitLdcInsn(110);
                    methodWriter.visitJumpInsn(159, label10);
                    methodWriter.visitVarInsn(21, context.var("ch"));
                    methodWriter.visitLdcInsn(34);
                    methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label7);
                    methodWriter.visitLabel(label10);
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls)));
                    methodWriter.visitVarInsn(25, 1);
                    String str8 = DefaultJSONParser;
                    StringBuilder sb23 = StringBuilderCache.get();
                    sb23.append("()");
                    sb23.append(ASMUtils.desc((Class<?>) SymbolTable.class));
                    methodWriter.visitMethodInsn(182, str8, "getSymbolTable", StringBuilderCache.release(sb23));
                    methodWriter.visitVarInsn(16, i);
                    StringBuilder sb24 = StringBuilderCache.get();
                    sb24.append("(Ljava/lang/Class;");
                    sb24.append(ASMUtils.desc((Class<?>) SymbolTable.class));
                    sb24.append("C)Ljava/lang/Enum;");
                    methodWriter.visitMethodInsn(182, str7, "scanEnum", StringBuilderCache.release(sb24));
                    methodWriter.visitJumpInsn(167, label9);
                    methodWriter.visitLabel(label7);
                    methodWriter.visitVarInsn(21, context.var("ch"));
                    methodWriter.visitLdcInsn(48);
                    methodWriter.visitJumpInsn(161, label8);
                    methodWriter.visitVarInsn(21, context.var("ch"));
                    methodWriter.visitLdcInsn(57);
                    methodWriter.visitJumpInsn(163, label8);
                    _getFieldDeser(context, methodWriter, fieldInfo);
                    methodWriter.visitTypeInsn(192, ASMUtils.type(EnumDeserializer.class));
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    methodWriter.visitMethodInsn(182, str7, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(182, ASMUtils.type(EnumDeserializer.class), "valueOf", "(I)Ljava/lang/Enum;");
                    methodWriter.visitJumpInsn(167, label9);
                    methodWriter.visitLabel(label8);
                    methodWriter.visitVarInsn(25, 0);
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i);
                    String strType = ASMUtils.type(JavaBeanDeserializer.class);
                    StringBuilder sb25 = StringBuilderCache.get();
                    sb25.append("(L");
                    sb25.append(str7);
                    sb25.append(";C)Ljava/lang/Enum;");
                    methodWriter.visitMethodInsn(182, strType, "scanEnum", StringBuilderCache.release(sb25));
                    methodWriter.visitLabel(label9);
                    methodWriter.visitTypeInsn(192, ASMUtils.type(cls));
                    StringBuilder sb26 = StringBuilderCache.get();
                    sb26.append(fieldInfo.name);
                    sb26.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb26)));
                } else if (Collection.class.isAssignableFrom(cls)) {
                    Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(type);
                    if (collectionItemClass == String.class) {
                        if (cls == List.class || cls == Collections.class || cls == ArrayList.class) {
                            methodWriter.visitTypeInsn(187, ASMUtils.type(ArrayList.class));
                            methodWriter.visitInsn(89);
                            methodWriter.visitMethodInsn(183, ASMUtils.type(ArrayList.class), "<init>", "()V");
                        } else {
                            methodWriter.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls)));
                            methodWriter.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                        }
                        StringBuilder sb27 = StringBuilderCache.get();
                        sb27.append(fieldInfo.name);
                        sb27.append("_asm");
                        methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb27)));
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        StringBuilder sb28 = StringBuilderCache.get();
                        sb28.append(fieldInfo.name);
                        sb28.append("_asm");
                        methodWriter.visitVarInsn(25, context.var(StringBuilderCache.release(sb28)));
                        methodWriter.visitVarInsn(16, i);
                        String str9 = JSONLexerBase;
                        methodWriter.visitMethodInsn(182, str9, "scanStringArray", "(Ljava/util/Collection;C)V");
                        Label label11 = new Label();
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitFieldInsn(180, str9, "matchStat", "I");
                        methodWriter.visitLdcInsn(5);
                        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label11);
                        methodWriter.visitInsn(1);
                        StringBuilder sb29 = StringBuilderCache.get();
                        sb29.append(fieldInfo.name);
                        sb29.append("_asm");
                        methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb29)));
                        methodWriter.visitLabel(label11);
                    } else {
                        Label label12 = new Label();
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        String str10 = JSONLexerBase;
                        methodWriter.visitMethodInsn(182, str10, "token", "()I");
                        methodWriter.visitVarInsn(54, context.var("token"));
                        methodWriter.visitVarInsn(21, context.var("token"));
                        int i5 = i4 == 0 ? 14 : 16;
                        methodWriter.visitLdcInsn(Integer.valueOf(i5));
                        methodWriter.visitJumpInsn(159, label12);
                        methodWriter.visitVarInsn(25, 1);
                        methodWriter.visitLdcInsn(Integer.valueOf(i5));
                        String str11 = DefaultJSONParser;
                        methodWriter.visitMethodInsn(182, str11, "throwException", "(I)V");
                        methodWriter.visitLabel(label12);
                        Label label13 = new Label();
                        Label label14 = new Label();
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitMethodInsn(182, str10, "getCurrent", "()C");
                        methodWriter.visitVarInsn(16, 91);
                        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label13);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitMethodInsn(182, str10, "next", "()C");
                        methodWriter.visitInsn(87);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitLdcInsn(14);
                        methodWriter.visitMethodInsn(182, str10, "setToken", "(I)V");
                        methodWriter.visitJumpInsn(167, label14);
                        methodWriter.visitLabel(label13);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitLdcInsn(14);
                        methodWriter.visitMethodInsn(182, str10, "nextToken", "(I)V");
                        methodWriter.visitLabel(label14);
                        _newCollection(methodWriter, cls, i4, false);
                        methodWriter.visitInsn(89);
                        StringBuilder sb30 = StringBuilderCache.get();
                        sb30.append(fieldInfo.name);
                        sb30.append("_asm");
                        methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb30)));
                        _getCollectionFieldItemDeser(context, methodWriter, fieldInfo, collectionItemClass);
                        methodWriter.visitVarInsn(25, 1);
                        methodWriter.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(collectionItemClass)));
                        methodWriter.visitVarInsn(25, 3);
                        String strType2 = ASMUtils.type(JavaBeanDeserializer.class);
                        StringBuilder sb31 = StringBuilderCache.get();
                        sb31.append("(Ljava/util/Collection;");
                        sb31.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
                        sb31.append("L");
                        sb31.append(str11);
                        sb31.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                        methodWriter.visitMethodInsn(184, strType2, "parseArray", StringBuilderCache.release(sb31));
                    }
                } else if (cls.isArray()) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitLdcInsn(14);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "nextToken", "(I)V");
                    methodWriter.visitVarInsn(25, 1);
                    methodWriter.visitVarInsn(25, 0);
                    methodWriter.visitLdcInsn(Integer.valueOf(i4));
                    methodWriter.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
                    methodWriter.visitMethodInsn(182, DefaultJSONParser, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
                    methodWriter.visitTypeInsn(192, ASMUtils.type(cls));
                    StringBuilder sb32 = StringBuilderCache.get();
                    sb32.append(fieldInfo.name);
                    sb32.append("_asm");
                    methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb32)));
                } else {
                    Label label15 = new Label();
                    Label label16 = new Label();
                    if (cls == Date.class) {
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        String str12 = JSONLexerBase;
                        methodWriter.visitMethodInsn(182, str12, "getCurrent", "()C");
                        methodWriter.visitLdcInsn(49);
                        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label15);
                        methodWriter.visitTypeInsn(187, ASMUtils.type(Date.class));
                        methodWriter.visitInsn(89);
                        i2 = 25;
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i);
                        i3 = 182;
                        methodWriter.visitMethodInsn(182, str12, "scanLong", "(C)J");
                        methodWriter.visitMethodInsn(183, ASMUtils.type(Date.class), "<init>", "(J)V");
                        StringBuilder sb33 = StringBuilderCache.get();
                        sb33.append(fieldInfo.name);
                        sb33.append("_asm");
                        methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb33)));
                        methodWriter.visitJumpInsn(167, label16);
                    } else {
                        i2 = 25;
                        i3 = 182;
                    }
                    methodWriter.visitLabel(label15);
                    _quickNextToken(context, methodWriter, 14);
                    _deserObject(context, methodWriter, fieldInfo, cls, i4);
                    methodWriter.visitVarInsn(i2, context.var("lexer"));
                    methodWriter.visitMethodInsn(i3, JSONLexerBase, "token", "()I");
                    methodWriter.visitLdcInsn(15);
                    methodWriter.visitJumpInsn(159, label16);
                    methodWriter.visitVarInsn(i2, 0);
                    methodWriter.visitVarInsn(i2, context.var("lexer"));
                    if (!z) {
                        methodWriter.visitLdcInsn(16);
                    } else {
                        methodWriter.visitLdcInsn(15);
                    }
                    String strType3 = ASMUtils.type(JavaBeanDeserializer.class);
                    StringBuilder sb34 = StringBuilderCache.get();
                    sb34.append("(");
                    sb34.append(ASMUtils.desc((Class<?>) JSONLexer.class));
                    sb34.append("I)V");
                    methodWriter.visitMethodInsn(183, strType3, "check", StringBuilderCache.release(sb34));
                    methodWriter.visitLabel(label16);
                }
            } else {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(16, i);
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanInt", "(C)I");
                StringBuilder sb35 = StringBuilderCache.get();
                sb35.append(fieldInfo.name);
                sb35.append("_asm");
                methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb35)));
            }
            i4++;
        }
        _batchSet(context, methodWriter, false);
        Label label17 = new Label();
        Label label18 = new Label();
        Label label19 = new Label();
        Label label20 = new Label();
        methodWriter.visitVarInsn(25, context.var("lexer"));
        String str13 = JSONLexerBase;
        methodWriter.visitMethodInsn(182, str13, "getCurrent", "()C");
        methodWriter.visitInsn(89);
        methodWriter.visitVarInsn(54, context.var("ch"));
        methodWriter.visitVarInsn(16, 44);
        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label18);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(182, str13, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(16);
        methodWriter.visitMethodInsn(182, str13, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label20);
        methodWriter.visitLabel(label18);
        methodWriter.visitVarInsn(21, context.var("ch"));
        methodWriter.visitVarInsn(16, 93);
        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label19);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(182, str13, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(15);
        methodWriter.visitMethodInsn(182, str13, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label20);
        methodWriter.visitLabel(label19);
        methodWriter.visitVarInsn(21, context.var("ch"));
        methodWriter.visitVarInsn(16, 26);
        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label17);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(182, str13, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(20);
        methodWriter.visitMethodInsn(182, str13, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label20);
        methodWriter.visitLabel(label17);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(16);
        methodWriter.visitMethodInsn(182, str13, "nextToken", "(I)V");
        methodWriter.visitLabel(label20);
        methodWriter.visitVarInsn(25, context.var("instance"));
        methodWriter.visitInsn(176);
        methodWriter.visitMaxs(5, context.variantIndex);
        methodWriter.visitEnd();
    }

    private void _deserialze(ClassWriter classWriter, Context context) {
        FieldInfo[] fieldInfoArr = context.fieldInfoList;
        if (fieldInfoArr.length == 0) {
            return;
        }
        for (FieldInfo fieldInfo : fieldInfoArr) {
            Class<?> cls = fieldInfo.fieldClass;
            Type type = fieldInfo.fieldType;
            if (cls == Character.TYPE) {
                return;
            }
            if (Collection.class.isAssignableFrom(cls) && (!(type instanceof ParameterizedType) || !(((ParameterizedType) type).getActualTypeArguments()[0] instanceof Class))) {
                return;
            }
        }
        JavaBeanInfo javaBeanInfo = context.beanInfo;
        context.fieldInfoList = javaBeanInfo.sortedFields;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        String str = DefaultJSONParser;
        sb.append(str);
        sb.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "deserialze", StringBuilderCache.release(sb), null, null);
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        Label label4 = new Label();
        defineVarLexer(context, methodWriter);
        Label label5 = new Label();
        methodWriter.visitVarInsn(25, context.var("lexer"));
        String str2 = JSONLexerBase;
        methodWriter.visitMethodInsn(182, str2, "token", "()I");
        methodWriter.visitLdcInsn(14);
        methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label5);
        int i = javaBeanInfo.parserFeatures;
        Feature feature = Feature.SupportArrayToBean;
        if ((i & feature.mask) == 0) {
            methodWriter.visitVarInsn(25, context.var("lexer"));
            methodWriter.visitVarInsn(21, 4);
            methodWriter.visitLdcInsn(Integer.valueOf(feature.mask));
            methodWriter.visitMethodInsn(182, str2, "isEnabled", "(II)Z");
            methodWriter.visitJumpInsn(153, label5);
        }
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitInsn(1);
        String str3 = context.className;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(L");
        sb2.append(str);
        sb2.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        methodWriter.visitMethodInsn(183, str3, "deserialzeArrayMapping", StringBuilderCache.release(sb2));
        methodWriter.visitInsn(176);
        methodWriter.visitLabel(label5);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(Integer.valueOf(Feature.SortFeidFastMatch.mask));
        methodWriter.visitMethodInsn(182, str2, "isEnabled", "(I)Z");
        methodWriter.visitJumpInsn(153, label2);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(context.clazz.getName());
        methodWriter.visitMethodInsn(182, str2, "scanType", "(Ljava/lang/String;)I");
        methodWriter.visitLdcInsn(-1);
        methodWriter.visitJumpInsn(159, label2);
        methodWriter.visitVarInsn(25, 1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("()");
        sb3.append(ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter.visitMethodInsn(182, str, "getContext", StringBuilderCache.release(sb3));
        methodWriter.visitVarInsn(58, context.var("mark_context"));
        methodWriter.visitInsn(3);
        methodWriter.visitVarInsn(54, context.var("matchedCount"));
        _createInstance(context, methodWriter);
        methodWriter.visitVarInsn(25, 1);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("()");
        sb4.append(ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter.visitMethodInsn(182, str, "getContext", StringBuilderCache.release(sb4));
        methodWriter.visitVarInsn(58, context.var("context"));
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, context.var("context"));
        methodWriter.visitVarInsn(25, context.var("instance"));
        methodWriter.visitVarInsn(25, 3);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("(");
        sb5.append(ASMUtils.desc((Class<?>) ParseContext.class));
        sb5.append("Ljava/lang/Object;Ljava/lang/Object;)");
        sb5.append(ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter.visitMethodInsn(182, str, "setContext", StringBuilderCache.release(sb5));
        methodWriter.visitVarInsn(58, context.var("childContext"));
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitFieldInsn(180, str2, "matchStat", "I");
        methodWriter.visitLdcInsn(4);
        methodWriter.visitJumpInsn(159, label3);
        int i2 = 3;
        methodWriter.visitInsn(3);
        methodWriter.visitIntInsn(54, context.var("matchStat"));
        int length = context.fieldInfoList.length;
        int i3 = 0;
        while (i3 < length) {
            methodWriter.visitInsn(i2);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("_asm_flag_");
            sb6.append(i3 / 32);
            methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb6)));
            i3 += 32;
            i2 = 3;
        }
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(Integer.valueOf(Feature.InitStringFieldAsEmpty.mask));
        methodWriter.visitMethodInsn(182, JSONLexerBase, "isEnabled", "(I)Z");
        methodWriter.visitIntInsn(54, context.var("initStringFieldAsEmpty"));
        for (int i4 = 0; i4 < length; i4++) {
            FieldInfo fieldInfo2 = context.fieldInfoList[i4];
            Class<?> cls2 = fieldInfo2.fieldClass;
            if (cls2 == Boolean.TYPE || cls2 == Byte.TYPE || cls2 == Short.TYPE || cls2 == Integer.TYPE) {
                methodWriter.visitInsn(3);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(fieldInfo2.name);
                sb7.append("_asm");
                methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb7)));
            } else if (cls2 == Long.TYPE) {
                methodWriter.visitInsn(9);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(fieldInfo2.name);
                sb8.append("_asm");
                methodWriter.visitVarInsn(55, context.var(StringBuilderCache.release(sb8), 2));
            } else if (cls2 == Float.TYPE) {
                methodWriter.visitInsn(11);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(fieldInfo2.name);
                sb9.append("_asm");
                methodWriter.visitVarInsn(56, context.var(StringBuilderCache.release(sb9)));
            } else if (cls2 == Double.TYPE) {
                methodWriter.visitInsn(14);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(fieldInfo2.name);
                sb10.append("_asm");
                methodWriter.visitVarInsn(57, context.var(StringBuilderCache.release(sb10), 2));
            } else {
                if (cls2 == String.class) {
                    Label label6 = new Label();
                    Label label7 = new Label();
                    methodWriter.visitVarInsn(21, context.var("initStringFieldAsEmpty"));
                    methodWriter.visitJumpInsn(153, label7);
                    _setFlag(methodWriter, context, i4);
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "stringDefaultValue", "()Ljava/lang/String;");
                    methodWriter.visitJumpInsn(167, label6);
                    methodWriter.visitLabel(label7);
                    methodWriter.visitInsn(1);
                    methodWriter.visitLabel(label6);
                } else {
                    methodWriter.visitInsn(1);
                }
                methodWriter.visitTypeInsn(192, ASMUtils.type(cls2));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(fieldInfo2.name);
                sb11.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb11)));
            }
        }
        for (int i5 = 0; i5 < length; i5++) {
            FieldInfo fieldInfo3 = context.fieldInfoList[i5];
            Class<?> cls3 = fieldInfo3.fieldClass;
            Type type2 = fieldInfo3.fieldType;
            Label label8 = new Label();
            if (cls3 == Boolean.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str4 = context.className;
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(fieldInfo3.name);
                sb12.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str4, StringBuilderCache.release(sb12), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldBoolean", "([C)Z");
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(fieldInfo3.name);
                sb13.append("_asm");
                methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb13)));
            } else if (cls3 == Byte.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str5 = context.className;
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append(fieldInfo3.name);
                sb14.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str5, StringBuilderCache.release(sb14), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append(fieldInfo3.name);
                sb15.append("_asm");
                methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb15)));
            } else if (cls3 == Byte.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str6 = context.className;
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(fieldInfo3.name);
                sb16.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str6, StringBuilderCache.release(sb16), "[C");
                String str7 = JSONLexerBase;
                methodWriter.visitMethodInsn(182, str7, "scanFieldInt", "([C)I");
                methodWriter.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append(fieldInfo3.name);
                sb17.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb17)));
                Label label9 = new Label();
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str7, "matchStat", "I");
                methodWriter.visitLdcInsn(5);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label9);
                methodWriter.visitInsn(1);
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(fieldInfo3.name);
                sb18.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb18)));
                methodWriter.visitLabel(label9);
            } else if (cls3 == Short.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str8 = context.className;
                StringBuilder sb19 = StringBuilderCache.get();
                sb19.append(fieldInfo3.name);
                sb19.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str8, StringBuilderCache.release(sb19), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
                StringBuilder sb20 = StringBuilderCache.get();
                sb20.append(fieldInfo3.name);
                sb20.append("_asm");
                methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb20)));
            } else if (cls3 == Short.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str9 = context.className;
                StringBuilder sb21 = StringBuilderCache.get();
                sb21.append(fieldInfo3.name);
                sb21.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str9, StringBuilderCache.release(sb21), "[C");
                String str10 = JSONLexerBase;
                methodWriter.visitMethodInsn(182, str10, "scanFieldInt", "([C)I");
                methodWriter.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append(fieldInfo3.name);
                sb22.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb22)));
                Label label10 = new Label();
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str10, "matchStat", "I");
                methodWriter.visitLdcInsn(5);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label10);
                methodWriter.visitInsn(1);
                StringBuilder sb23 = StringBuilderCache.get();
                sb23.append(fieldInfo3.name);
                sb23.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb23)));
                methodWriter.visitLabel(label10);
            } else if (cls3 == Integer.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str11 = context.className;
                StringBuilder sb24 = StringBuilderCache.get();
                sb24.append(fieldInfo3.name);
                sb24.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str11, StringBuilderCache.release(sb24), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
                StringBuilder sb25 = StringBuilderCache.get();
                sb25.append(fieldInfo3.name);
                sb25.append("_asm");
                methodWriter.visitVarInsn(54, context.var(StringBuilderCache.release(sb25)));
            } else if (cls3 == Integer.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str12 = context.className;
                StringBuilder sb26 = StringBuilderCache.get();
                sb26.append(fieldInfo3.name);
                sb26.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str12, StringBuilderCache.release(sb26), "[C");
                String str13 = JSONLexerBase;
                methodWriter.visitMethodInsn(182, str13, "scanFieldInt", "([C)I");
                methodWriter.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                StringBuilder sb27 = StringBuilderCache.get();
                sb27.append(fieldInfo3.name);
                sb27.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb27)));
                Label label11 = new Label();
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str13, "matchStat", "I");
                methodWriter.visitLdcInsn(5);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label11);
                methodWriter.visitInsn(1);
                StringBuilder sb28 = StringBuilderCache.get();
                sb28.append(fieldInfo3.name);
                sb28.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb28)));
                methodWriter.visitLabel(label11);
            } else if (cls3 == Long.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str14 = context.className;
                StringBuilder sb29 = StringBuilderCache.get();
                sb29.append(fieldInfo3.name);
                sb29.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str14, StringBuilderCache.release(sb29), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldLong", "([C)J");
                StringBuilder sb30 = StringBuilderCache.get();
                sb30.append(fieldInfo3.name);
                sb30.append("_asm");
                methodWriter.visitVarInsn(55, context.var(StringBuilderCache.release(sb30), 2));
            } else if (cls3 == Long.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str15 = context.className;
                StringBuilder sb31 = StringBuilderCache.get();
                sb31.append(fieldInfo3.name);
                sb31.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str15, StringBuilderCache.release(sb31), "[C");
                String str16 = JSONLexerBase;
                methodWriter.visitMethodInsn(182, str16, "scanFieldLong", "([C)J");
                methodWriter.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append(fieldInfo3.name);
                sb32.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb32)));
                Label label12 = new Label();
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str16, "matchStat", "I");
                methodWriter.visitLdcInsn(5);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label12);
                methodWriter.visitInsn(1);
                StringBuilder sb33 = StringBuilderCache.get();
                sb33.append(fieldInfo3.name);
                sb33.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb33)));
                methodWriter.visitLabel(label12);
            } else if (cls3 == Float.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str17 = context.className;
                StringBuilder sb34 = StringBuilderCache.get();
                sb34.append(fieldInfo3.name);
                sb34.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str17, StringBuilderCache.release(sb34), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldFloat", "([C)F");
                StringBuilder sb35 = StringBuilderCache.get();
                sb35.append(fieldInfo3.name);
                sb35.append("_asm");
                methodWriter.visitVarInsn(56, context.var(StringBuilderCache.release(sb35)));
            } else if (cls3 == Float.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str18 = context.className;
                StringBuilder sb36 = StringBuilderCache.get();
                sb36.append(fieldInfo3.name);
                sb36.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str18, StringBuilderCache.release(sb36), "[C");
                String str19 = JSONLexerBase;
                methodWriter.visitMethodInsn(182, str19, "scanFieldFloat", "([C)F");
                methodWriter.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                StringBuilder sb37 = StringBuilderCache.get();
                sb37.append(fieldInfo3.name);
                sb37.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb37)));
                Label label13 = new Label();
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str19, "matchStat", "I");
                methodWriter.visitLdcInsn(5);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label13);
                methodWriter.visitInsn(1);
                StringBuilder sb38 = StringBuilderCache.get();
                sb38.append(fieldInfo3.name);
                sb38.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb38)));
                methodWriter.visitLabel(label13);
            } else if (cls3 == Double.TYPE) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str20 = context.className;
                StringBuilder sb39 = StringBuilderCache.get();
                sb39.append(fieldInfo3.name);
                sb39.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str20, StringBuilderCache.release(sb39), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldDouble", "([C)D");
                StringBuilder sb40 = StringBuilderCache.get();
                sb40.append(fieldInfo3.name);
                sb40.append("_asm");
                methodWriter.visitVarInsn(57, context.var(StringBuilderCache.release(sb40), 2));
            } else if (cls3 == Double.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str21 = context.className;
                StringBuilder sb41 = StringBuilderCache.get();
                sb41.append(fieldInfo3.name);
                sb41.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str21, StringBuilderCache.release(sb41), "[C");
                String str22 = JSONLexerBase;
                methodWriter.visitMethodInsn(182, str22, "scanFieldDouble", "([C)D");
                methodWriter.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                StringBuilder sb42 = StringBuilderCache.get();
                sb42.append(fieldInfo3.name);
                sb42.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb42)));
                Label label14 = new Label();
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str22, "matchStat", "I");
                methodWriter.visitLdcInsn(5);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label14);
                methodWriter.visitInsn(1);
                StringBuilder sb43 = StringBuilderCache.get();
                sb43.append(fieldInfo3.name);
                sb43.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb43)));
                methodWriter.visitLabel(label14);
            } else if (cls3 == String.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str23 = context.className;
                StringBuilder sb44 = StringBuilderCache.get();
                sb44.append(fieldInfo3.name);
                sb44.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str23, StringBuilderCache.release(sb44), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldString", "([C)Ljava/lang/String;");
                StringBuilder sb45 = StringBuilderCache.get();
                sb45.append(fieldInfo3.name);
                sb45.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb45)));
            } else if (cls3 == Date.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str24 = context.className;
                StringBuilder sb46 = StringBuilderCache.get();
                sb46.append(fieldInfo3.name);
                sb46.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str24, StringBuilderCache.release(sb46), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldDate", "([C)Ljava/util/Date;");
                StringBuilder sb47 = StringBuilderCache.get();
                sb47.append(fieldInfo3.name);
                sb47.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb47)));
            } else if (cls3 == UUID.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str25 = context.className;
                StringBuilder sb48 = StringBuilderCache.get();
                sb48.append(fieldInfo3.name);
                sb48.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str25, StringBuilderCache.release(sb48), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldUUID", "([C)Ljava/util/UUID;");
                StringBuilder sb49 = StringBuilderCache.get();
                sb49.append(fieldInfo3.name);
                sb49.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb49)));
            } else if (cls3 == BigDecimal.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str26 = context.className;
                StringBuilder sb50 = StringBuilderCache.get();
                sb50.append(fieldInfo3.name);
                sb50.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str26, StringBuilderCache.release(sb50), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldDecimal", "([C)Ljava/math/BigDecimal;");
                StringBuilder sb51 = StringBuilderCache.get();
                sb51.append(fieldInfo3.name);
                sb51.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb51)));
            } else if (cls3 == BigInteger.class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str27 = context.className;
                StringBuilder sb52 = StringBuilderCache.get();
                sb52.append(fieldInfo3.name);
                sb52.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str27, StringBuilderCache.release(sb52), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldBigInteger", "([C)Ljava/math/BigInteger;");
                StringBuilder sb53 = StringBuilderCache.get();
                sb53.append(fieldInfo3.name);
                sb53.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb53)));
            } else if (cls3 == int[].class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str28 = context.className;
                StringBuilder sb54 = StringBuilderCache.get();
                sb54.append(fieldInfo3.name);
                sb54.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str28, StringBuilderCache.release(sb54), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldIntArray", "([C)[I");
                StringBuilder sb55 = StringBuilderCache.get();
                sb55.append(fieldInfo3.name);
                sb55.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb55)));
            } else if (cls3 == float[].class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str29 = context.className;
                StringBuilder sb56 = StringBuilderCache.get();
                sb56.append(fieldInfo3.name);
                sb56.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str29, StringBuilderCache.release(sb56), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldFloatArray", "([C)[F");
                StringBuilder sb57 = StringBuilderCache.get();
                sb57.append(fieldInfo3.name);
                sb57.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb57)));
            } else if (cls3 == float[][].class) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str30 = context.className;
                StringBuilder sb58 = StringBuilderCache.get();
                sb58.append(fieldInfo3.name);
                sb58.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str30, StringBuilderCache.release(sb58), "[C");
                methodWriter.visitMethodInsn(182, JSONLexerBase, "scanFieldFloatArray2", "([C)[[F");
                StringBuilder sb59 = StringBuilderCache.get();
                sb59.append(fieldInfo3.name);
                sb59.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb59)));
            } else if (cls3.isEnum()) {
                methodWriter.visitVarInsn(25, 0);
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(25, 0);
                String str31 = context.className;
                StringBuilder sb60 = StringBuilderCache.get();
                sb60.append(fieldInfo3.name);
                sb60.append("_asm_prefix__");
                methodWriter.visitFieldInsn(180, str31, StringBuilderCache.release(sb60), "[C");
                _getFieldDeser(context, methodWriter, fieldInfo3);
                String strType = ASMUtils.type(JavaBeanDeserializer.class);
                StringBuilder sb61 = StringBuilderCache.get();
                sb61.append("(L");
                sb61.append(JSONLexerBase);
                sb61.append(";[C");
                sb61.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
                sb61.append(")Ljava/lang/Enum;");
                methodWriter.visitMethodInsn(182, strType, "scanEnum", StringBuilderCache.release(sb61));
                methodWriter.visitTypeInsn(192, ASMUtils.type(cls3));
                StringBuilder sb62 = StringBuilderCache.get();
                sb62.append(fieldInfo3.name);
                sb62.append("_asm");
                methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb62)));
            } else {
                if (Collection.class.isAssignableFrom(cls3)) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(25, 0);
                    String str32 = context.className;
                    StringBuilder sb63 = StringBuilderCache.get();
                    sb63.append(fieldInfo3.name);
                    sb63.append("_asm_prefix__");
                    methodWriter.visitFieldInsn(180, str32, StringBuilderCache.release(sb63), "[C");
                    Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(type2);
                    if (collectionItemClass == String.class) {
                        methodWriter.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls3)));
                        String str33 = JSONLexerBase;
                        StringBuilder sb64 = StringBuilderCache.get();
                        sb64.append("([CLjava/lang/Class;)");
                        sb64.append(ASMUtils.desc((Class<?>) Collection.class));
                        methodWriter.visitMethodInsn(182, str33, "scanFieldStringArray", StringBuilderCache.release(sb64));
                        StringBuilder sb65 = StringBuilderCache.get();
                        sb65.append(fieldInfo3.name);
                        sb65.append("_asm");
                        methodWriter.visitVarInsn(58, context.var(StringBuilderCache.release(sb65)));
                    } else {
                        _deserialze_list_obj(context, methodWriter, label, fieldInfo3, cls3, collectionItemClass, i5);
                        if (i5 == length - 1) {
                            _deserialize_endCheck(context, methodWriter, label);
                        }
                    }
                } else {
                    _deserialze_obj(context, methodWriter, label, fieldInfo3, cls3, i5);
                    if (i5 == length - 1) {
                        _deserialize_endCheck(context, methodWriter, label);
                    }
                }
            }
            methodWriter.visitVarInsn(25, context.var("lexer"));
            String str34 = JSONLexerBase;
            methodWriter.visitFieldInsn(180, str34, "matchStat", "I");
            Label label15 = new Label();
            methodWriter.visitJumpInsn(158, label15);
            _setFlag(methodWriter, context, i5);
            methodWriter.visitLabel(label15);
            methodWriter.visitVarInsn(25, context.var("lexer"));
            methodWriter.visitFieldInsn(180, str34, "matchStat", "I");
            methodWriter.visitInsn(89);
            methodWriter.visitVarInsn(54, context.var("matchStat"));
            methodWriter.visitLdcInsn(-1);
            methodWriter.visitJumpInsn(159, label);
            methodWriter.visitVarInsn(25, context.var("lexer"));
            methodWriter.visitFieldInsn(180, str34, "matchStat", "I");
            methodWriter.visitJumpInsn(158, label8);
            methodWriter.visitVarInsn(21, context.var("matchedCount"));
            methodWriter.visitInsn(4);
            methodWriter.visitInsn(96);
            methodWriter.visitVarInsn(54, context.var("matchedCount"));
            methodWriter.visitVarInsn(25, context.var("lexer"));
            methodWriter.visitFieldInsn(180, str34, "matchStat", "I");
            methodWriter.visitLdcInsn(4);
            methodWriter.visitJumpInsn(159, label4);
            methodWriter.visitLabel(label8);
            if (i5 == length - 1) {
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitFieldInsn(180, str34, "matchStat", "I");
                methodWriter.visitLdcInsn(4);
                methodWriter.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
            }
        }
        methodWriter.visitLabel(label4);
        if (!context.clazz.isInterface() && !Modifier.isAbstract(context.clazz.getModifiers())) {
            _batchSet(context, methodWriter);
        }
        methodWriter.visitLabel(label3);
        _setContext(context, methodWriter);
        methodWriter.visitVarInsn(25, context.var("instance"));
        Method method = context.beanInfo.buildMethod;
        if (method != null) {
            String strType2 = ASMUtils.type(context.getInstClass());
            String name = method.getName();
            StringBuilder sb66 = StringBuilderCache.get();
            sb66.append("()");
            sb66.append(ASMUtils.desc(method.getReturnType()));
            methodWriter.visitMethodInsn(182, strType2, name, StringBuilderCache.release(sb66));
        }
        methodWriter.visitInsn(176);
        methodWriter.visitLabel(label);
        _batchSet(context, methodWriter);
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitVarInsn(25, context.var("instance"));
        methodWriter.visitVarInsn(21, 4);
        int i6 = length / 32;
        if (length != 0 && length % 32 != 0) {
            i6++;
        }
        if (i6 == 1) {
            methodWriter.visitInsn(4);
        } else {
            methodWriter.visitIntInsn(16, i6);
        }
        methodWriter.visitIntInsn(188, 10);
        for (int i7 = 0; i7 < i6; i7++) {
            methodWriter.visitInsn(89);
            if (i7 == 0) {
                methodWriter.visitInsn(3);
            } else if (i7 == 1) {
                methodWriter.visitInsn(4);
            } else {
                methodWriter.visitIntInsn(16, i7);
            }
            StringBuilder sb67 = StringBuilderCache.get();
            sb67.append("_asm_flag_");
            sb67.append(i7);
            methodWriter.visitVarInsn(21, context.var(StringBuilderCache.release(sb67)));
            methodWriter.visitInsn(79);
        }
        String strType3 = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sb68 = StringBuilderCache.get();
        sb68.append("(L");
        String str35 = DefaultJSONParser;
        sb68.append(str35);
        sb68.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;");
        methodWriter.visitMethodInsn(182, strType3, "parseRest", StringBuilderCache.release(sb68));
        methodWriter.visitTypeInsn(192, ASMUtils.type(context.clazz));
        methodWriter.visitInsn(176);
        methodWriter.visitLabel(label2);
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitVarInsn(21, 4);
        String strType4 = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sb69 = StringBuilderCache.get();
        sb69.append("(L");
        sb69.append(str35);
        sb69.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
        methodWriter.visitMethodInsn(183, strType4, "deserialze", StringBuilderCache.release(sb69));
        methodWriter.visitInsn(176);
        methodWriter.visitMaxs(10, context.variantIndex);
        methodWriter.visitEnd();
    }

    public static class Context {
        public static final int type = 2;
        public final JavaBeanInfo beanInfo;
        public final String className;
        public final Class<?> clazz;
        public FieldInfo[] fieldInfoList;
        public int variantIndex;
        public final Map<String, Integer> variants = new HashMap();

        public Class<?> getInstClass() {
            Class<?> cls = this.beanInfo.builderClass;
            if (cls == null) {
                return this.clazz;
            }
            return cls;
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

        public Context(String str, ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, int i) {
            this.variantIndex = -1;
            this.className = str;
            this.clazz = javaBeanInfo.clazz;
            this.variantIndex = i;
            this.beanInfo = javaBeanInfo;
            this.fieldInfoList = javaBeanInfo.fields;
        }
    }

    public ASMDeserializerFactory(ClassLoader classLoader) {
        ASMClassLoader aSMClassLoader;
        if (classLoader instanceof ASMClassLoader) {
            aSMClassLoader = (ASMClassLoader) classLoader;
        } else {
            aSMClassLoader = new ASMClassLoader(classLoader);
        }
        this.classLoader = aSMClassLoader;
    }

    private void _batchSet(Context context, MethodVisitor methodVisitor) {
        _batchSet(context, methodVisitor, true);
    }

    private void defineVarLexer(Context context, MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitFieldInsn(180, DefaultJSONParser, "lexer", ASMUtils.desc((Class<?>) JSONLexer.class));
        methodVisitor.visitTypeInsn(192, JSONLexerBase);
        methodVisitor.visitVarInsn(58, context.var("lexer"));
    }

    private void _createInstance(ClassWriter classWriter, Context context) {
        if (!Modifier.isPublic(context.beanInfo.defaultConstructor.getModifiers())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(DefaultJSONParser);
        sb.append(";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "createInstance", StringBuilderCache.release(sb), null, null);
        methodWriter.visitTypeInsn(187, ASMUtils.type(context.getInstClass()));
        methodWriter.visitInsn(89);
        methodWriter.visitMethodInsn(183, ASMUtils.type(context.getInstClass()), "<init>", "()V");
        methodWriter.visitInsn(176);
        methodWriter.visitMaxs(3, 3);
        methodWriter.visitEnd();
    }

    private void _setContext(Context context, MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var("context"));
        String str = DefaultJSONParser;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(");
        sb.append(ASMUtils.desc((Class<?>) ParseContext.class));
        sb.append(")V");
        methodVisitor.visitMethodInsn(182, str, "setContext", StringBuilderCache.release(sb));
        Label label = new Label();
        methodVisitor.visitVarInsn(25, context.var("childContext"));
        methodVisitor.visitJumpInsn(198, label);
        methodVisitor.visitVarInsn(25, context.var("childContext"));
        methodVisitor.visitVarInsn(25, context.var("instance"));
        methodVisitor.visitFieldInsn(181, ASMUtils.type(ParseContext.class), "object", "Ljava/lang/Object;");
        methodVisitor.visitLabel(label);
    }

    private void _createInstance(Context context, MethodVisitor methodVisitor) {
        Constructor<?> constructor = context.beanInfo.defaultConstructor;
        if (Modifier.isPublic(constructor.getModifiers())) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(context.getInstClass()));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(constructor.getDeclaringClass()), "<init>", "()V");
            methodVisitor.visitVarInsn(58, context.var("instance"));
            return;
        }
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, ASMUtils.type(JavaBeanDeserializer.class), "clazz", "Ljava/lang/Class;");
        String strType = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(L");
        sb.append(DefaultJSONParser);
        sb.append(";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
        methodVisitor.visitMethodInsn(183, strType, "createInstance", StringBuilderCache.release(sb));
        methodVisitor.visitTypeInsn(192, ASMUtils.type(context.getInstClass()));
        methodVisitor.visitVarInsn(58, context.var("instance"));
    }

    public ObjectDeserializer createJavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        String strRelease;
        Class<?> cls = javaBeanInfo.clazz;
        if (!cls.isPrimitive()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FastjsonASMDeserializer_");
            sb.append(this.seed.incrementAndGet());
            sb.append("_");
            sb.append(cls.getSimpleName());
            String strRelease2 = StringBuilderCache.release(sb);
            Package r0 = ASMDeserializerFactory.class.getPackage();
            if (r0 != null) {
                String name = r0.getName();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name.replace('.', '/'));
                sb2.append("/");
                sb2.append(strRelease2);
                String strRelease3 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(name);
                sb3.append(".");
                sb3.append(strRelease2);
                strRelease = StringBuilderCache.release(sb3);
                strRelease2 = strRelease3;
            } else {
                strRelease = strRelease2;
            }
            ClassWriter classWriter = new ClassWriter();
            classWriter.visit(49, 33, strRelease2, ASMUtils.type(JavaBeanDeserializer.class), null);
            _init(classWriter, new Context(strRelease2, parserConfig, javaBeanInfo, 3));
            _createInstance(classWriter, new Context(strRelease2, parserConfig, javaBeanInfo, 3));
            _deserialze(classWriter, new Context(strRelease2, parserConfig, javaBeanInfo, 5));
            _deserialzeArrayMapping(classWriter, new Context(strRelease2, parserConfig, javaBeanInfo, 4));
            byte[] byteArray = classWriter.toByteArray();
            return (ObjectDeserializer) this.classLoader.defineClassPublic(strRelease, byteArray, 0, byteArray.length).getConstructor(ParserConfig.class, JavaBeanInfo.class).newInstance(parserConfig, javaBeanInfo);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not support type :");
        sb4.append(cls.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb4));
    }

    private void _init(ClassWriter classWriter, Context context) {
        int length = context.fieldInfoList.length;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo = context.fieldInfoList[i];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fieldInfo.name);
            sb.append("_asm_prefix__");
            new FieldWriter(classWriter, 1, StringBuilderCache.release(sb), "[C").visitEnd();
        }
        int length2 = context.fieldInfoList.length;
        for (int i2 = 0; i2 < length2; i2++) {
            FieldInfo fieldInfo2 = context.fieldInfoList[i2];
            Class<?> cls = fieldInfo2.fieldClass;
            if (!cls.isPrimitive()) {
                if (Collection.class.isAssignableFrom(cls)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(fieldInfo2.name);
                    sb2.append("_asm_list_item_deser__");
                    new FieldWriter(classWriter, 1, StringBuilderCache.release(sb2), ASMUtils.desc((Class<?>) ObjectDeserializer.class)).visitEnd();
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(fieldInfo2.name);
                    sb3.append("_asm_deser__");
                    new FieldWriter(classWriter, 1, StringBuilderCache.release(sb3), ASMUtils.desc((Class<?>) ObjectDeserializer.class)).visitEnd();
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("(");
        sb4.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        sb4.append(ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        sb4.append(")V");
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "<init>", StringBuilderCache.release(sb4), null, null);
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        String strType = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("(");
        sb5.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        sb5.append(ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        sb5.append(")V");
        methodWriter.visitMethodInsn(183, strType, "<init>", StringBuilderCache.release(sb5));
        int length3 = context.fieldInfoList.length;
        for (int i3 = 0; i3 < length3; i3++) {
            FieldInfo fieldInfo3 = context.fieldInfoList[i3];
            methodWriter.visitVarInsn(25, 0);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("\"");
            sb6.append(fieldInfo3.name);
            sb6.append("\":");
            methodWriter.visitLdcInsn(StringBuilderCache.release(sb6));
            methodWriter.visitMethodInsn(182, "java/lang/String", "toCharArray", "()[C");
            String str = context.className;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(fieldInfo3.name);
            sb7.append("_asm_prefix__");
            methodWriter.visitFieldInsn(181, str, StringBuilderCache.release(sb7), "[C");
        }
        methodWriter.visitInsn(177);
        methodWriter.visitMaxs(4, 4);
        methodWriter.visitEnd();
    }

    private void _quickNextTokenComma(Context context, MethodVisitor methodVisitor) {
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        Label label4 = new Label();
        Label label5 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(182, str, "getCurrent", "()C");
        methodVisitor.visitInsn(89);
        methodVisitor.visitVarInsn(54, context.var("ch"));
        methodVisitor.visitVarInsn(16, 44);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label2);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label2);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 125);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label3);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(13);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label3);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 93);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label4);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label4);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 26);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(20);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "nextToken", "()V");
        methodVisitor.visitLabel(label5);
    }

    private void _batchSet(Context context, MethodVisitor methodVisitor, boolean z) {
        int length = context.fieldInfoList.length;
        for (int i = 0; i < length; i++) {
            Label label = new Label();
            if (z) {
                _isFlag(methodVisitor, context, i, label);
            }
            _loadAndSet(context, methodVisitor, context.fieldInfoList[i]);
            if (z) {
                methodVisitor.visitLabel(label);
            }
        }
    }

    private void _deserialize_endCheck(Context context, MethodVisitor methodVisitor, Label label) {
        methodVisitor.visitIntInsn(21, context.var("matchedCount"));
        methodVisitor.visitJumpInsn(158, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, JSONLexerBase, "token", "()I");
        methodVisitor.visitLdcInsn(13);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
        _quickNextTokenComma(context, methodVisitor);
    }

    private void _setFlag(MethodVisitor methodVisitor, Context context, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_asm_flag_");
        sb.append(i / 32);
        String strRelease = StringBuilderCache.release(sb);
        methodVisitor.visitVarInsn(21, context.var(strRelease));
        methodVisitor.visitLdcInsn(Integer.valueOf(1 << i));
        methodVisitor.visitInsn(128);
        methodVisitor.visitVarInsn(54, context.var(strRelease));
    }

    private void _set(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        int i;
        Method method = fieldInfo.method;
        if (method != null) {
            if (method.getDeclaringClass().isInterface()) {
                i = 185;
            } else {
                i = 182;
            }
            methodVisitor.visitMethodInsn(i, ASMUtils.type(fieldInfo.declaringClass), method.getName(), ASMUtils.desc(method));
            if (!fieldInfo.method.getReturnType().equals(Void.TYPE)) {
                methodVisitor.visitInsn(87);
                return;
            }
            return;
        }
        methodVisitor.visitFieldInsn(181, ASMUtils.type(fieldInfo.declaringClass), fieldInfo.field.getName(), ASMUtils.desc(fieldInfo.fieldClass));
    }

    private void _getFieldDeser(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        String str = context.className;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fieldInfo.name);
        sb.append("_asm_deser__");
        methodVisitor.visitFieldInsn(180, str, StringBuilderCache.release(sb), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitJumpInsn(199, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        String str2 = DefaultJSONParser;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("()");
        sb2.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        methodVisitor.visitMethodInsn(182, str2, "getConfig", StringBuilderCache.release(sb2));
        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        String strType = ASMUtils.type(ParserConfig.class);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("(Ljava/lang/reflect/Type;)");
        sb3.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitMethodInsn(182, strType, "getDeserializer", StringBuilderCache.release(sb3));
        String str3 = context.className;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(fieldInfo.name);
        sb4.append("_asm_deser__");
        methodVisitor.visitFieldInsn(181, str3, StringBuilderCache.release(sb4), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        String str4 = context.className;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(fieldInfo.name);
        sb5.append("_asm_deser__");
        methodVisitor.visitFieldInsn(180, str4, StringBuilderCache.release(sb5), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
    }

    private void _quickNextToken(Context context, MethodVisitor methodVisitor, int i) {
        Label label = new Label();
        Label label2 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(182, str, "getCurrent", "()C");
        if (i == 12) {
            methodVisitor.visitVarInsn(16, 123);
        } else if (i == 14) {
            methodVisitor.visitVarInsn(16, 91);
        } else {
            throw new IllegalStateException();
        }
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(Integer.valueOf(i));
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(Integer.valueOf(i));
        methodVisitor.visitMethodInsn(182, str, "nextToken", "(I)V");
        methodVisitor.visitLabel(label2);
    }

    private void _loadAndSet(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Class<?> cls = fieldInfo.fieldClass;
        Type type = fieldInfo.fieldType;
        if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fieldInfo.name);
            sb.append("_asm");
            methodVisitor.visitVarInsn(21, context.var(StringBuilderCache.release(sb)));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls != Byte.TYPE && cls != Short.TYPE && cls != Integer.TYPE && cls != Character.TYPE) {
            if (cls == Long.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("instance"));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(fieldInfo.name);
                sb2.append("_asm");
                methodVisitor.visitVarInsn(22, context.var(StringBuilderCache.release(sb2), 2));
                if (fieldInfo.method != null) {
                    methodVisitor.visitMethodInsn(182, ASMUtils.type(context.getInstClass()), fieldInfo.method.getName(), ASMUtils.desc(fieldInfo.method));
                    if (fieldInfo.method.getReturnType().equals(Void.TYPE)) {
                        return;
                    }
                    methodVisitor.visitInsn(87);
                    return;
                }
                methodVisitor.visitFieldInsn(181, ASMUtils.type(fieldInfo.declaringClass), fieldInfo.field.getName(), ASMUtils.desc(fieldInfo.fieldClass));
                return;
            }
            if (cls == Float.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("instance"));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(fieldInfo.name);
                sb3.append("_asm");
                methodVisitor.visitVarInsn(23, context.var(StringBuilderCache.release(sb3)));
                _set(context, methodVisitor, fieldInfo);
                return;
            }
            if (cls == Double.TYPE) {
                methodVisitor.visitVarInsn(25, context.var("instance"));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(fieldInfo.name);
                sb4.append("_asm");
                methodVisitor.visitVarInsn(24, context.var(StringBuilderCache.release(sb4), 2));
                _set(context, methodVisitor, fieldInfo);
                return;
            }
            if (cls == String.class) {
                methodVisitor.visitVarInsn(25, context.var("instance"));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(fieldInfo.name);
                sb5.append("_asm");
                methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb5)));
                _set(context, methodVisitor, fieldInfo);
                return;
            }
            if (cls.isEnum()) {
                methodVisitor.visitVarInsn(25, context.var("instance"));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(fieldInfo.name);
                sb6.append("_asm");
                methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb6)));
                _set(context, methodVisitor, fieldInfo);
                return;
            }
            if (Collection.class.isAssignableFrom(cls)) {
                methodVisitor.visitVarInsn(25, context.var("instance"));
                if (TypeUtils.getCollectionItemClass(type) == String.class) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(fieldInfo.name);
                    sb7.append("_asm");
                    methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb7)));
                    methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(fieldInfo.name);
                    sb8.append("_asm");
                    methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb8)));
                }
                _set(context, methodVisitor, fieldInfo);
                return;
            }
            methodVisitor.visitVarInsn(25, context.var("instance"));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(fieldInfo.name);
            sb9.append("_asm");
            methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb9)));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        methodVisitor.visitVarInsn(25, context.var("instance"));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(fieldInfo.name);
        sb10.append("_asm");
        methodVisitor.visitVarInsn(21, context.var(StringBuilderCache.release(sb10)));
        _set(context, methodVisitor, fieldInfo);
    }

    private void _isFlag(MethodVisitor methodVisitor, Context context, int i, Label label) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_asm_flag_");
        sb.append(i / 32);
        methodVisitor.visitVarInsn(21, context.var(StringBuilderCache.release(sb)));
        methodVisitor.visitLdcInsn(Integer.valueOf(1 << i));
        methodVisitor.visitInsn(126);
        methodVisitor.visitJumpInsn(153, label);
    }

    private void _getCollectionFieldItemDeser(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        String str = context.className;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fieldInfo.name);
        sb.append("_asm_list_item_deser__");
        methodVisitor.visitFieldInsn(180, str, StringBuilderCache.release(sb), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitJumpInsn(199, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        String str2 = DefaultJSONParser;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("()");
        sb2.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        methodVisitor.visitMethodInsn(182, str2, "getConfig", StringBuilderCache.release(sb2));
        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls)));
        String strType = ASMUtils.type(ParserConfig.class);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("(Ljava/lang/reflect/Type;)");
        sb3.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitMethodInsn(182, strType, "getDeserializer", StringBuilderCache.release(sb3));
        String str3 = context.className;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(fieldInfo.name);
        sb4.append("_asm_list_item_deser__");
        methodVisitor.visitFieldInsn(181, str3, StringBuilderCache.release(sb4), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        String str4 = context.className;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(fieldInfo.name);
        sb5.append("_asm_list_item_deser__");
        methodVisitor.visitFieldInsn(180, str4, StringBuilderCache.release(sb5), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
    }

    private void _newCollection(MethodVisitor methodVisitor, Class<?> cls, int i, boolean z) {
        if (cls.isAssignableFrom(ArrayList.class) && !z) {
            methodVisitor.visitTypeInsn(187, "java/util/ArrayList");
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, "java/util/ArrayList", "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedList.class) && !z) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(LinkedList.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(LinkedList.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(HashSet.class)) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(HashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(HashSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(TreeSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(TreeSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(LinkedHashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(LinkedHashSet.class), "<init>", "()V");
        } else if (z) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(HashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(HashSet.class), "<init>", "()V");
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(Integer.valueOf(i));
            methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            methodVisitor.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        }
        methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
    }

    private void _deserObject(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls, int i) {
        _getFieldDeser(context, methodVisitor, fieldInfo);
        Label label = new Label();
        Label label2 = new Label();
        if ((fieldInfo.parserFeatures & Feature.SupportArrayToBean.mask) != 0) {
            methodVisitor.visitInsn(89);
            methodVisitor.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
            methodVisitor.visitJumpInsn(153, label);
            methodVisitor.visitTypeInsn(192, ASMUtils.type(JavaBeanDeserializer.class));
            methodVisitor.visitVarInsn(25, 1);
            if (fieldInfo.fieldType instanceof Class) {
                methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
            } else {
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitLdcInsn(Integer.valueOf(i));
                methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            }
            methodVisitor.visitLdcInsn(fieldInfo.name);
            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.parserFeatures));
            String strType = ASMUtils.type(JavaBeanDeserializer.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("(L");
            sb.append(DefaultJSONParser);
            sb.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
            methodVisitor.visitMethodInsn(182, strType, "deserialze", StringBuilderCache.release(sb));
            methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(fieldInfo.name);
            sb2.append("_asm");
            methodVisitor.visitVarInsn(58, context.var(StringBuilderCache.release(sb2)));
            methodVisitor.visitJumpInsn(167, label2);
            methodVisitor.visitLabel(label);
        }
        methodVisitor.visitVarInsn(25, 1);
        if (fieldInfo.fieldType instanceof Class) {
            methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(Integer.valueOf(i));
            methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        }
        methodVisitor.visitLdcInsn(fieldInfo.name);
        String strType2 = ASMUtils.type(ObjectDeserializer.class);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("(L");
        sb3.append(DefaultJSONParser);
        sb3.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        methodVisitor.visitMethodInsn(185, strType2, "deserialze", StringBuilderCache.release(sb3));
        methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(fieldInfo.name);
        sb4.append("_asm");
        methodVisitor.visitVarInsn(58, context.var(StringBuilderCache.release(sb4)));
        methodVisitor.visitLabel(label2);
    }

    private void _deserialze_obj(Context context, MethodVisitor methodVisitor, Label label, FieldInfo fieldInfo, Class<?> cls, int i) {
        Label label2 = new Label();
        Label label3 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitVarInsn(25, 0);
        String str = context.className;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fieldInfo.name);
        sb.append("_asm_prefix__");
        methodVisitor.visitFieldInsn(180, str, StringBuilderCache.release(sb), "[C");
        methodVisitor.visitMethodInsn(182, JSONLexerBase, "matchField", "([C)Z");
        methodVisitor.visitJumpInsn(154, label2);
        methodVisitor.visitInsn(1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(fieldInfo.name);
        sb2.append("_asm");
        methodVisitor.visitVarInsn(58, context.var(StringBuilderCache.release(sb2)));
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label2);
        _setFlag(methodVisitor, context, i);
        methodVisitor.visitVarInsn(21, context.var("matchedCount"));
        methodVisitor.visitInsn(4);
        methodVisitor.visitInsn(96);
        methodVisitor.visitVarInsn(54, context.var("matchedCount"));
        _deserObject(context, methodVisitor, fieldInfo, cls, i);
        methodVisitor.visitVarInsn(25, 1);
        String str2 = DefaultJSONParser;
        methodVisitor.visitMethodInsn(182, str2, "getResolveStatus", "()I");
        methodVisitor.visitLdcInsn(1);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label3);
        methodVisitor.visitVarInsn(25, 1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("()");
        sb3.append(ASMUtils.desc((Class<?>) DefaultJSONParser.ResolveTask.class));
        methodVisitor.visitMethodInsn(182, str2, "getLastResolveTask", StringBuilderCache.release(sb3));
        methodVisitor.visitVarInsn(58, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, 1);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("()");
        sb4.append(ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitMethodInsn(182, str2, "getContext", StringBuilderCache.release(sb4));
        methodVisitor.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "ownerContext", ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitVarInsn(25, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitLdcInsn(fieldInfo.name);
        String strType = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("(Ljava/lang/String;)");
        sb5.append(ASMUtils.desc((Class<?>) FieldDeserializer.class));
        methodVisitor.visitMethodInsn(182, strType, "getFieldDeserializer", StringBuilderCache.release(sb5));
        methodVisitor.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "fieldDeserializer", ASMUtils.desc((Class<?>) FieldDeserializer.class));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(0);
        methodVisitor.visitMethodInsn(182, str2, "setResolveStatus", "(I)V");
        methodVisitor.visitLabel(label3);
    }

    private void _deserialze_list_obj(Context context, MethodVisitor methodVisitor, Label label, FieldInfo fieldInfo, Class<?> cls, Class<?> cls2, int i) {
        int i2;
        Label label2 = new Label();
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(182, str, "matchField", "([C)Z");
        methodVisitor.visitJumpInsn(153, label2);
        _setFlag(methodVisitor, context, i);
        Label label3 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(8);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label3);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitMethodInsn(182, str, "nextToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label3);
        Label label4 = new Label();
        Label label5 = new Label();
        Label label6 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(21);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label5);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(14);
        methodVisitor.visitMethodInsn(182, str, "nextToken", "(I)V");
        _newCollection(methodVisitor, cls, i, true);
        methodVisitor.visitJumpInsn(167, label4);
        methodVisitor.visitLabel(label5);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(14);
        methodVisitor.visitJumpInsn(159, label6);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(12);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
        _newCollection(methodVisitor, cls, i, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fieldInfo.name);
        sb.append("_asm");
        methodVisitor.visitVarInsn(58, context.var(StringBuilderCache.release(sb)));
        _getCollectionFieldItemDeser(context, methodVisitor, fieldInfo, cls2);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls2)));
        methodVisitor.visitInsn(3);
        methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String strType = ASMUtils.type(ObjectDeserializer.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(L");
        String str2 = DefaultJSONParser;
        sb2.append(str2);
        sb2.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        methodVisitor.visitMethodInsn(185, strType, "deserialze", StringBuilderCache.release(sb2));
        methodVisitor.visitVarInsn(58, context.var("list_item_value"));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(fieldInfo.name);
        sb3.append("_asm");
        methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb3)));
        methodVisitor.visitVarInsn(25, context.var("list_item_value"));
        if (cls.isInterface()) {
            methodVisitor.visitMethodInsn(185, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        } else {
            methodVisitor.visitMethodInsn(182, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        }
        methodVisitor.visitInsn(87);
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label6);
        _newCollection(methodVisitor, cls, i, false);
        methodVisitor.visitLabel(label4);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(fieldInfo.name);
        sb4.append("_asm");
        methodVisitor.visitVarInsn(58, context.var(StringBuilderCache.release(sb4)));
        boolean zIsPrimitive2 = ParserConfig.isPrimitive2(fieldInfo.fieldClass);
        _getCollectionFieldItemDeser(context, methodVisitor, fieldInfo, cls2);
        if (zIsPrimitive2) {
            methodVisitor.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "getFastMatchToken", "()I");
            methodVisitor.visitVarInsn(54, context.var("fastMatchToken"));
            methodVisitor.visitVarInsn(25, context.var("lexer"));
            methodVisitor.visitVarInsn(21, context.var("fastMatchToken"));
            methodVisitor.visitMethodInsn(182, str, "nextToken", "(I)V");
        } else {
            methodVisitor.visitInsn(87);
            methodVisitor.visitLdcInsn(12);
            methodVisitor.visitVarInsn(54, context.var("fastMatchToken"));
            _quickNextToken(context, methodVisitor, 12);
        }
        methodVisitor.visitVarInsn(25, 1);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("()");
        sb5.append(ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitMethodInsn(182, str2, "getContext", StringBuilderCache.release(sb5));
        methodVisitor.visitVarInsn(58, context.var("listContext"));
        methodVisitor.visitVarInsn(25, 1);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(fieldInfo.name);
        sb6.append("_asm");
        methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb6)));
        methodVisitor.visitLdcInsn(fieldInfo.name);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("(Ljava/lang/Object;Ljava/lang/Object;)");
        sb7.append(ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitMethodInsn(182, str2, "setContext", StringBuilderCache.release(sb7));
        methodVisitor.visitInsn(87);
        Label label7 = new Label();
        Label label8 = new Label();
        methodVisitor.visitInsn(3);
        methodVisitor.visitVarInsn(54, context.var("i"));
        methodVisitor.visitLabel(label7);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitJumpInsn(159, label8);
        methodVisitor.visitVarInsn(25, 0);
        String str3 = context.className;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(fieldInfo.name);
        sb8.append("_asm_list_item_deser__");
        methodVisitor.visitFieldInsn(180, str3, StringBuilderCache.release(sb8), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(com.alibaba.fastjson.asm.Type.getType(ASMUtils.desc(cls2)));
        methodVisitor.visitVarInsn(21, context.var("i"));
        methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String strType2 = ASMUtils.type(ObjectDeserializer.class);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("(L");
        sb9.append(str2);
        sb9.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        methodVisitor.visitMethodInsn(185, strType2, "deserialze", StringBuilderCache.release(sb9));
        methodVisitor.visitVarInsn(58, context.var("list_item_value"));
        methodVisitor.visitIincInsn(context.var("i"), 1);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(fieldInfo.name);
        sb10.append("_asm");
        methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb10)));
        methodVisitor.visitVarInsn(25, context.var("list_item_value"));
        if (cls.isInterface()) {
            methodVisitor.visitMethodInsn(185, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        } else {
            methodVisitor.visitMethodInsn(182, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        }
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, 1);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(fieldInfo.name);
        sb11.append("_asm");
        methodVisitor.visitVarInsn(25, context.var(StringBuilderCache.release(sb11)));
        methodVisitor.visitMethodInsn(182, str2, "checkListResolve", "(Ljava/util/Collection;)V");
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label7);
        if (zIsPrimitive2) {
            methodVisitor.visitVarInsn(25, context.var("lexer"));
            methodVisitor.visitVarInsn(21, context.var("fastMatchToken"));
            methodVisitor.visitMethodInsn(182, str, "nextToken", "(I)V");
            i2 = 167;
        } else {
            _quickNextToken(context, methodVisitor, 12);
            i2 = 167;
        }
        methodVisitor.visitJumpInsn(i2, label7);
        methodVisitor.visitLabel(label8);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var("listContext"));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("(");
        sb12.append(ASMUtils.desc((Class<?>) ParseContext.class));
        sb12.append(")V");
        methodVisitor.visitMethodInsn(182, str2, "setContext", StringBuilderCache.release(sb12));
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "token", "()I");
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitJumpInsn(BalanceExecutionNormalLow.ID, label);
        _quickNextTokenComma(context, methodVisitor);
        methodVisitor.visitLabel(label2);
    }
}
