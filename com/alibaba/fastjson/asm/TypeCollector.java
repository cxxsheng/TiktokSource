package com.alibaba.fastjson.asm;

import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.ASMUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class TypeCollector {
    public static String JSONType = ASMUtils.desc((Class<?>) JSONType.class);
    public static final Map<String, String> primitives = new HashMap<String, String>() { // from class: com.alibaba.fastjson.asm.TypeCollector.1
        {
            put("int", "I");
            put("boolean", "Z");
            put("byte", "B");
            put("char", "C");
            put("short", "S");
            put("float", "F");
            put("long", "J");
            put("double", "D");
        }
    };
    public MethodCollector collector;
    public boolean jsonType;
    public final String methodName;
    public final Class<?>[] parameterTypes;

    public boolean hasJsonType() {
        return this.jsonType;
    }

    public boolean matched() {
        if (this.collector != null) {
            return true;
        }
        return false;
    }

    public String[] getParameterNamesForMethod() {
        MethodCollector methodCollector = this.collector;
        if (methodCollector != null && methodCollector.debugInfoPresent) {
            return methodCollector.getResult().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return new String[0];
    }

    public void visitAnnotation(String str) {
        if (JSONType.equals(str)) {
            this.jsonType = true;
        }
    }

    public TypeCollector(String str, Class<?>[] clsArr) {
        this.methodName = str;
        this.parameterTypes = clsArr;
    }

    private boolean correctTypeName(Type type, String str) {
        String className = type.getClassName();
        String strRelease = "";
        while (className.endsWith("[]")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("[");
            strRelease = StringBuilderCache.release(sb);
            className = className.substring(0, className.length() - 2);
        }
        if (!strRelease.equals("")) {
            Map<String, String> map = primitives;
            if (map.containsKey(className)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(map.get(className));
                className = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("L");
                sb3.append(className);
                sb3.append(";");
                className = StringBuilderCache.release(sb3);
            }
        }
        return className.equals(str);
    }

    public MethodCollector visitMethod(int i, String str, String str2) {
        if (this.collector != null || !str.equals(this.methodName)) {
            return null;
        }
        Type[] argumentTypes = Type.getArgumentTypes(str2);
        int i2 = 0;
        for (Type type : argumentTypes) {
            String className = type.getClassName();
            if (className.equals("long") || className.equals("double")) {
                i2++;
            }
        }
        if (argumentTypes.length != this.parameterTypes.length) {
            return null;
        }
        for (int i3 = 0; i3 < argumentTypes.length; i3++) {
            if (!correctTypeName(argumentTypes[i3], this.parameterTypes[i3].getName())) {
                return null;
            }
        }
        MethodCollector methodCollector = new MethodCollector(!Modifier.isStatic(i) ? 1 : 0, argumentTypes.length + i2);
        this.collector = methodCollector;
        return methodCollector;
    }
}
