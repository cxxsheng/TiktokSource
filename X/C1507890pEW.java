package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeDefaultValue;
import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.utils.ThreadPool;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0pEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507890pEW {
    public static final Map<Class<? extends IDLXBridgeMethod>, String> LIZ = new LinkedHashMap();
    public static final ConcurrentHashMap<Class<? extends IDLXBridgeMethod>, C1506140pBh> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class<?>, Class<?>> LIZJ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final String LIZ(final Class<? extends IDLXBridgeMethod> clazz) {
        String str;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Map<Class<? extends IDLXBridgeMethod>, String> map = LIZ;
            str = (String) ((LinkedHashMap) map).get(clazz);
            if (str == null) {
                ExecutorService executorService = ThreadPool.LIZ;
                Runnable runnable = new Runnable() { // from class: X.0pBi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Class clsLIZIZ;
                        Class<? extends IDLXBridgeMethod> cls = clazz;
                        Class clsLIZIZ2 = C1507890pEW.LIZIZ(cls, XBridgeParamModel.class);
                        if (clsLIZIZ2 != null && (clsLIZIZ = C1507890pEW.LIZIZ(cls, XBridgeResultModel.class)) != null) {
                            HashMap map2 = new HashMap();
                            C1506140pBh c1506140pBh = new C1506140pBh(clsLIZIZ2, clsLIZIZ, C1507890pEW.LIZJ(clsLIZIZ2, map2), C1507890pEW.LIZJ(clsLIZIZ, map2), map2);
                            C1507890pEW.LIZIZ.put(cls, c1506140pBh);
                            C1507890pEW.LIZJ.put(c1506140pBh.LIZIZ, cls);
                        }
                    }
                };
                if (ThreadPool.LIZ == null) {
                    int iAvailableProcessors = Runtime.getRuntime().availableProcessors() / 2;
                    if (iAvailableProcessors == 0) {
                        iAvailableProcessors = 1;
                    }
                    ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(iAvailableProcessors);
                    Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "newFixedThreadPool(threadPoolSize)");
                    ThreadPool.LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
                }
                ExecutorService executorService2 = ThreadPool.LIZ;
                Intrinsics.checkNotNull(executorService2);
                executorService2.submit(runnable);
                map.put(clazz, clazz.newInstance().getName());
                str = (String) ((LinkedHashMap) map).get(clazz);
                C1499270p0c.LIZIZ(O.C("Register local idl_bridge named :", str));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.IDLXBridgeRegistryCache", "fin", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static Class LIZIZ(Class cls, Class cls2) {
        try {
            Class<?>[] declaredClasses = cls.getSuperclass().getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses, "clazz.superclass.declaredClasses");
            for (Class<?> cls3 : declaredClasses) {
                if (cls3.getAnnotation(cls2) != null) {
                    return cls3;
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
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.IDLXBridgeRegistryCache", "finmodclabann3", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static C1507860pET LIZJ(Class cls, HashMap map) throws SecurityException {
        List listEmptyList;
        List listEmptyList2;
        int[] iArrOption;
        String[] strArrOption;
        Method[] methods = cls.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "methods");
        C1507860pET c1507860pET = new C1507860pET(null);
        for (Method method : methods) {
            XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
            if (xBridgeParamField != null) {
                XBridgeDefaultValue xBridgeDefaultValueDefaultValue = xBridgeParamField.defaultValue();
                XBridgeStringEnum xBridgeStringEnum = (XBridgeStringEnum) method.getAnnotation(XBridgeStringEnum.class);
                XBridgeIntEnum xBridgeIntEnum = (XBridgeIntEnum) method.getAnnotation(XBridgeIntEnum.class);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField.nestedClassType());
                String strKeyPath = xBridgeParamField.keyPath();
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(C601002Fx.class)) && !map.containsKey(JvmClassMappingKt.getJavaClass(orCreateKotlinClass)) && !c1507860pET.LIZIZ.containsKey(strKeyPath)) {
                    map.put(JvmClassMappingKt.getJavaClass(orCreateKotlinClass), LIZJ(JvmClassMappingKt.getJavaClass(orCreateKotlinClass), map));
                }
                boolean zRequired = xBridgeParamField.required();
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(xBridgeParamField.primitiveClassType());
                boolean zIsEnum = xBridgeParamField.isEnum();
                boolean zIsGetter = xBridgeParamField.isGetter();
                C1507920pEZ c1507920pEZ = new C1507920pEZ(xBridgeDefaultValueDefaultValue.type(), xBridgeDefaultValueDefaultValue.doubleValue(), xBridgeDefaultValueDefaultValue.stringValue(), xBridgeDefaultValueDefaultValue.intValue(), xBridgeDefaultValueDefaultValue.boolValue(), xBridgeDefaultValueDefaultValue.longValue());
                Class<?> returnType = method.getReturnType();
                Intrinsics.checkNotNullExpressionValue(returnType, "method.returnType");
                if (xBridgeStringEnum == null || (strArrOption = xBridgeStringEnum.option()) == null || (listEmptyList = ArraysKt___ArraysKt.toList(strArrOption)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (xBridgeIntEnum == null || (iArrOption = xBridgeIntEnum.option()) == null || (listEmptyList2 = ArraysKt___ArraysKt.toList(iArrOption)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                C1507910pEY c1507910pEY = new C1507910pEY(zRequired, strKeyPath, orCreateKotlinClass, orCreateKotlinClass2, zIsEnum, zIsGetter, c1507920pEZ, returnType, listEmptyList, listEmptyList2);
                c1507860pET.LIZ.put(method, c1507910pEY);
                if (xBridgeParamField.isGetter()) {
                    c1507860pET.LIZIZ.put(strKeyPath, c1507910pEY);
                }
            }
        }
        return c1507860pET;
    }
}
