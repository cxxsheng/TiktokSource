package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes49.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* renamed from: kotlin, reason: collision with root package name */
    public boolean f5133kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (constructor2.getAnnotation(JSONCreator.class) != null) {
                if (constructor == null) {
                    constructor = constructor2;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        for (Annotation annotation : parameterAnnotations[i]) {
                            if (annotation instanceof JSONField) {
                                break;
                            }
                        }
                    } else if (constructor == null) {
                        constructor = constructor3;
                    } else {
                        throw new JSONException("multi-JSONCreator");
                    }
                    i++;
                }
            }
        }
        return constructor;
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }

    public static FieldInfo getField(List<FieldInfo> list, String str) {
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str)) {
                return fieldInfo;
            }
            Field field = fieldInfo.field;
            if (field != null && fieldInfo.getAnnotation() != null && field.getName().equals(str)) {
                return fieldInfo;
            }
        }
        return null;
    }

    public static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) < 0) {
                    list.set(size, fieldInfo);
                    return true;
                }
                return false;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        for (Constructor<?> constructor : constructorArr) {
            if (constructor.getParameterTypes().length == 0) {
                return constructor;
            }
        }
        if (cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            for (Constructor<?> constructor2 : constructorArr) {
                Class<?>[] parameterTypes = constructor2.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                    return constructor2;
                }
            }
        }
        return null;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    public static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && TypeUtils.getAnnotation(method2, JSONCreator.class) != null) {
                if (method == null) {
                    method = method2;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        if (method == null && z) {
            for (Method method3 : methodArr) {
                if (TypeUtils.isJacksonCreator(method3)) {
                    return method3;
                }
            }
        }
        return method;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void computeFields(java.lang.Class<?> r17, java.lang.reflect.Type r18, com.alibaba.fastjson.PropertyNamingStrategy r19, java.util.List<com.alibaba.fastjson.util.FieldInfo> r20, java.lang.reflect.Field[] r21) {
        /*
            r3 = r21
            int r2 = r3.length
            r1 = 0
        L4:
            if (r1 >= r2) goto Lb5
            r8 = r3[r1]
            int r4 = r8.getModifiers()
            r0 = r4 & 8
            if (r0 != 0) goto L5e
            r0 = r4 & 16
            if (r0 == 0) goto L40
            java.lang.Class r4 = r8.getType()
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            boolean r0 = r0.isAssignableFrom(r4)
            if (r0 != 0) goto L40
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            boolean r0 = r0.isAssignableFrom(r4)
            if (r0 != 0) goto L40
            java.lang.Class<java.util.concurrent.atomic.AtomicLong> r0 = java.util.concurrent.atomic.AtomicLong.class
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L40
            java.lang.Class<java.util.concurrent.atomic.AtomicInteger> r0 = java.util.concurrent.atomic.AtomicInteger.class
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L40
            java.lang.Class<java.util.concurrent.atomic.AtomicBoolean> r0 = java.util.concurrent.atomic.AtomicBoolean.class
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L5e
        L40:
            r4 = r20
            java.util.Iterator r6 = r4.iterator()
        L46:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r6.next()
            com.alibaba.fastjson.util.FieldInfo r0 = (com.alibaba.fastjson.util.FieldInfo) r0
            java.lang.String r5 = r0.name
            java.lang.String r0 = r8.getName()
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L46
        L5e:
            int r1 = r1 + 1
            goto L4
        L61:
            java.lang.String r6 = r8.getName()
            java.lang.Class<com.alibaba.fastjson.annotation.JSONField> r0 = com.alibaba.fastjson.annotation.JSONField.class
            java.lang.annotation.Annotation r15 = com.alibaba.fastjson.util.TypeUtils.getAnnotation(r8, r0)
            com.alibaba.fastjson.annotation.JSONField r15 = (com.alibaba.fastjson.annotation.JSONField) r15
            if (r15 == 0) goto Lb1
            boolean r0 = r15.deserialize()
            if (r0 == 0) goto L5e
            int r11 = r15.ordinal()
            com.alibaba.fastjson.serializer.SerializerFeature[] r0 = r15.serialzeFeatures()
            int r12 = com.alibaba.fastjson.serializer.SerializerFeature.of(r0)
            com.alibaba.fastjson.parser.Feature[] r0 = r15.parseFeatures()
            int r13 = com.alibaba.fastjson.parser.Feature.of(r0)
            java.lang.String r0 = r15.name()
            int r0 = r0.length()
            if (r0 == 0) goto L97
            java.lang.String r6 = r15.name()
        L97:
            r0 = r19
            if (r0 == 0) goto L9f
            java.lang.String r6 = r0.translate(r6)
        L9f:
            com.alibaba.fastjson.util.FieldInfo r5 = new com.alibaba.fastjson.util.FieldInfo
            r7 = 0
            r0 = r5
            r10 = r18
            r9 = r17
            r14 = r7
            r16 = r7
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            add(r4, r0)
            goto L5e
        Lb1:
            r11 = 0
            r12 = 0
            r13 = 0
            goto L97
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.util.JavaBeanInfo.computeFields(java.lang.Class, java.lang.reflect.Type, com.alibaba.fastjson.PropertyNamingStrategy, java.util.List, java.lang.reflect.Field[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0502 A[PHI: r3 r24 r25 r26
      0x0502: PHI (r3v23 com.alibaba.fastjson.annotation.JSONField) = (r3v22 com.alibaba.fastjson.annotation.JSONField), (r3v24 com.alibaba.fastjson.annotation.JSONField) binds: [B:307:0x0611, B:270:0x0500] A[DONT_GENERATE, DONT_INLINE]
      0x0502: PHI (r24v3 int) = (r24v2 int), (r24v1 int) binds: [B:307:0x0611, B:270:0x0500] A[DONT_GENERATE, DONT_INLINE]
      0x0502: PHI (r25v3 int) = (r25v2 int), (r25v1 int) binds: [B:307:0x0611, B:270:0x0500] A[DONT_GENERATE, DONT_INLINE]
      0x0502: PHI (r26v3 int) = (r26v2 int), (r26v1 int) binds: [B:307:0x0611, B:270:0x0500] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x054e A[PHI: r2
      0x054e: PHI (r2v54 java.lang.reflect.Field) = (r2v53 java.lang.reflect.Field), (r2v63 java.lang.reflect.Field) binds: [B:280:0x051f, B:284:0x054c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0631 A[PHI: r2 r5 r24 r25 r26
      0x0631: PHI (r2v55 java.lang.reflect.Field) = (r2v54 java.lang.reflect.Field), (r2v54 java.lang.reflect.Field), (r2v56 java.lang.reflect.Field) binds: [B:286:0x0556, B:290:0x057a, B:309:0x062f] A[DONT_GENERATE, DONT_INLINE]
      0x0631: PHI (r5v9 com.alibaba.fastjson.annotation.JSONField) = 
      (r5v8 com.alibaba.fastjson.annotation.JSONField)
      (r5v8 com.alibaba.fastjson.annotation.JSONField)
      (r5v11 com.alibaba.fastjson.annotation.JSONField)
     binds: [B:286:0x0556, B:290:0x057a, B:309:0x062f] A[DONT_GENERATE, DONT_INLINE]
      0x0631: PHI (r24v5 int) = (r24v3 int), (r24v4 int), (r24v3 int) binds: [B:286:0x0556, B:290:0x057a, B:309:0x062f] A[DONT_GENERATE, DONT_INLINE]
      0x0631: PHI (r25v5 int) = (r25v3 int), (r25v4 int), (r25v3 int) binds: [B:286:0x0556, B:290:0x057a, B:309:0x062f] A[DONT_GENERATE, DONT_INLINE]
      0x0631: PHI (r26v5 int) = (r26v3 int), (r26v4 int), (r26v3 int) binds: [B:286:0x0556, B:290:0x057a, B:309:0x062f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0716 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v31, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.alibaba.fastjson.util.JavaBeanInfo build(java.lang.Class<?> r46, java.lang.reflect.Type r47, com.alibaba.fastjson.PropertyNamingStrategy r48, boolean r49, boolean r50, boolean r51) {
        /*
            Method dump skipped, instructions count: 1962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.util.JavaBeanInfo.build(java.lang.Class, java.lang.reflect.Type, com.alibaba.fastjson.PropertyNamingStrategy, boolean, boolean, boolean):com.alibaba.fastjson.util.JavaBeanInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i = 0;
            for (String str : this.orders) {
                Object obj = linkedHashMap.get(str);
                if (obj != null) {
                    fieldInfoArr2[i] = obj;
                    linkedHashMap.remove(str);
                    i++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i] = it.next();
                i++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f5133kotlin = zIsKotlin;
            if (zIsKotlin) {
                this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                try {
                    this.kotlinDefaultConstructor = cls.getConstructor(new Class[0]);
                } catch (Throwable unused) {
                }
                Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
                for (int i2 = 0; i2 < this.creatorConstructorParameters.length && i2 < parameterAnnotations.length; i2++) {
                    Annotation[] annotationArr = parameterAnnotations[i2];
                    int length = annotationArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            Annotation annotation = annotationArr[i3];
                            if (annotation instanceof JSONField) {
                                JSONField jSONField = (JSONField) annotation;
                                if (jSONField != null) {
                                    String strName = jSONField.name();
                                    if (strName.length() > 0) {
                                        this.creatorConstructorParameters[i2] = strName;
                                    }
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                return;
            }
            if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                int i4 = 0;
                while (true) {
                    Type[] typeArr = this.creatorConstructorParameterTypes;
                    if (i4 < typeArr.length) {
                        if (typeArr[i4] != this.fields[i4].fieldClass) {
                            break;
                        } else {
                            i4++;
                        }
                    } else {
                        return;
                    }
                }
            }
            this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
        }
    }
}
