package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0pEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507960pEd {
    public static final ConcurrentHashMap<Class<? extends IDLXBridgeMethod>, C1506130pBg> LIZ;
    public static final ConcurrentHashMap<Class<?>, Class<? extends IDLXBridgeMethod>> LIZIZ;

    static {
        new LinkedHashMap();
        LIZ = new ConcurrentHashMap<>();
        LIZIZ = new ConcurrentHashMap<>();
    }

    public static Class LIZ(Class cls, Class cls2) {
        Class<?>[] declaredClasses;
        try {
            Class superclass = cls.getSuperclass();
            if (superclass != null && (declaredClasses = superclass.getDeclaredClasses()) != null) {
                for (Class<?> cls3 : declaredClasses) {
                    if (cls3.getAnnotation(cls2) != null) {
                        return cls3;
                    }
                }
            }
            Class<?>[] declaredClasses2 = cls.getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses2, "clazz.declaredClasses");
            for (Class<?> cls4 : declaredClasses2) {
                if (cls4.getAnnotation(cls2) != null) {
                    return cls4;
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.reg1.co.xbr11", "finmodclabann3", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static C1507870pEU LIZIZ(Class cls, HashMap map) throws SecurityException {
        List listEmptyList;
        List listEmptyList2;
        int[] iArrOption;
        String[] strArrOption;
        Method[] methods = cls.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "methods");
        C1507870pEU c1507870pEU = new C1507870pEU(null);
        for (Method method : methods) {
            XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
            if (xBridgeParamField != null) {
                XBridgeDefaultValue xBridgeDefaultValueDefaultValue = xBridgeParamField.defaultValue();
                XBridgeStringEnum xBridgeStringEnum = (XBridgeStringEnum) method.getAnnotation(XBridgeStringEnum.class);
                XBridgeIntEnum xBridgeIntEnum = (XBridgeIntEnum) method.getAnnotation(XBridgeIntEnum.class);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField.nestedClassType());
                String strKeyPath = xBridgeParamField.keyPath();
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(C405801bB.class)) && !map.containsKey(JvmClassMappingKt.getJavaClass(orCreateKotlinClass)) && !c1507870pEU.LIZIZ.containsKey(strKeyPath)) {
                    map.put(JvmClassMappingKt.getJavaClass(orCreateKotlinClass), LIZIZ(JvmClassMappingKt.getJavaClass(orCreateKotlinClass), map));
                }
                boolean zRequired = xBridgeParamField.required();
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(xBridgeParamField.primitiveClassType());
                boolean zIsEnum = xBridgeParamField.isEnum();
                boolean zIsGetter = xBridgeParamField.isGetter();
                C1508020pEj c1508020pEj = new C1508020pEj(xBridgeDefaultValueDefaultValue.type(), xBridgeDefaultValueDefaultValue.doubleValue(), xBridgeDefaultValueDefaultValue.stringValue(), xBridgeDefaultValueDefaultValue.intValue(), xBridgeDefaultValueDefaultValue.boolValue(), xBridgeDefaultValueDefaultValue.longValue());
                Class<?> returnType = method.getReturnType();
                Intrinsics.checkNotNullExpressionValue(returnType, "method.returnType");
                if (xBridgeStringEnum == null || (strArrOption = xBridgeStringEnum.option()) == null || (listEmptyList = ArraysKt___ArraysKt.toList(strArrOption)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (xBridgeIntEnum == null || (iArrOption = xBridgeIntEnum.option()) == null || (listEmptyList2 = ArraysKt___ArraysKt.toList(iArrOption)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                C1507970pEe c1507970pEe = new C1507970pEe(zRequired, strKeyPath, orCreateKotlinClass, orCreateKotlinClass2, zIsEnum, zIsGetter, c1508020pEj, returnType, listEmptyList, listEmptyList2);
                c1507870pEU.LIZ.put(method, c1507970pEe);
                if (xBridgeParamField.isGetter()) {
                    c1507870pEU.LIZIZ.put(strKeyPath, c1507970pEe);
                }
            }
        }
        return c1507870pEU;
    }
}
