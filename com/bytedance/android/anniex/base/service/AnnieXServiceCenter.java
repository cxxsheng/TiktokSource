package com.bytedance.android.anniex.base.service;

import X.C1529170pmq;
import X.InterfaceC1529160pmp;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXServiceCenter {
    public static final AnnieXServiceCenter LIZ = new AnnieXServiceCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(48));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(50));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(49));

    public static ConcurrentHashMap LIZIZ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    public static ConcurrentHashMap LJ() {
        return (ConcurrentHashMap) LIZJ.getValue();
    }

    public static IAnnieXService LIZJ(String str) {
        AnnieXServiceProvider annieXServiceProviderCreateServiceProvider;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ().get("default_bid");
        if (concurrentHashMap != null) {
            C1529170pmq c1529170pmq = (C1529170pmq) concurrentHashMap.get(str);
            if (c1529170pmq != null) {
                return c1529170pmq.LIZ;
            }
            LIZ.getClass();
            AnnieXServiceProvider annieXServiceProvider = (AnnieXServiceProvider) LJ().get("default_bid");
            if (annieXServiceProvider != null) {
                IAnnieXService iAnnieXServiceLIZ = LIZ(str, annieXServiceProvider);
                concurrentHashMap.put(str, new C1529170pmq(iAnnieXServiceLIZ));
                return iAnnieXServiceLIZ;
            }
            HybridLogger.INSTANCE.e("XInit", "miss AnnieXServiceProvider on default bid", null, null);
            concurrentHashMap.put(str, new C1529170pmq(null));
            return null;
        }
        InterfaceC1529160pmp interfaceC1529160pmp = (InterfaceC1529160pmp) AnnieXRuntime.LIZ.getValue();
        if (interfaceC1529160pmp != null && (annieXServiceProviderCreateServiceProvider = interfaceC1529160pmp.createServiceProvider("default_bid")) != null) {
            LJ().put("default_bid", annieXServiceProviderCreateServiceProvider);
            IAnnieXService iAnnieXServiceLIZ2 = LIZ(str, annieXServiceProviderCreateServiceProvider);
            ConcurrentHashMap concurrentHashMapLIZIZ = LIZIZ();
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap2.put(str, new C1529170pmq(iAnnieXServiceLIZ2));
            concurrentHashMapLIZIZ.put("default_bid", concurrentHashMap2);
            return iAnnieXServiceLIZ2;
        }
        HybridLogger.INSTANCE.e("XInit", "miss AnnieXServiceProvider on default bid", null, null);
        ConcurrentHashMap concurrentHashMapLIZIZ2 = LIZIZ();
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        concurrentHashMap3.put(str, new C1529170pmq(null));
        concurrentHashMapLIZIZ2.put("default_bid", concurrentHashMap3);
        return null;
    }

    public static IAnnieXService LIZ(String str, AnnieXServiceProvider annieXServiceProvider) {
        Lazy lazy = LIZLLL;
        String strConcat = (String) ((ConcurrentHashMap) lazy.getValue()).get(str);
        if (strConcat == null) {
            strConcat = "create".concat(str);
            LIZ.getClass();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(strConcat, "this");
            concurrentHashMap.put(str, strConcat);
        }
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(annieXServiceProvider.getClass().getMethod(strConcat, new Class[0]), annieXServiceProvider, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof IAnnieXService) {
                return (IAnnieXService) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.ba.se.AnnieXServiceCenter", "createServiceByProvider", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createServiceByProvider failed: methodName=");
            sb.append(strConcat);
            sb.append(", message=");
            sb.append(e.getMessage());
            hybridLogger.e("XInit", StringBuilderCache.release(sb), null, null);
            return null;
        }
    }

    public static IAnnieXService LIZLLL(Class clazz, String bid) {
        AnnieXServiceProvider annieXServiceProviderCreateServiceProvider;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String clazzName = clazz.getSimpleName();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ().get(bid);
        if (concurrentHashMap != null) {
            C1529170pmq c1529170pmq = (C1529170pmq) concurrentHashMap.get(clazzName);
            if (c1529170pmq != null) {
                IAnnieXService iAnnieXService = c1529170pmq.LIZ;
                if (iAnnieXService != null) {
                    return iAnnieXService;
                }
                AnnieXServiceCenter annieXServiceCenter = LIZ;
                Intrinsics.checkNotNullExpressionValue(clazzName, "clazzName");
                annieXServiceCenter.getClass();
                IAnnieXService iAnnieXServiceLIZJ = LIZJ(clazzName);
                if (!(iAnnieXServiceLIZJ instanceof IAnnieXService)) {
                    return null;
                }
                return iAnnieXServiceLIZJ;
            }
            LIZ.getClass();
            AnnieXServiceProvider annieXServiceProvider = (AnnieXServiceProvider) LJ().get(bid);
            if (annieXServiceProvider != null) {
                Intrinsics.checkNotNullExpressionValue(clazzName, "clazzName");
                IAnnieXService iAnnieXServiceLIZ = LIZ(clazzName, annieXServiceProvider);
                concurrentHashMap.put(clazzName, new C1529170pmq(iAnnieXServiceLIZ));
                if (iAnnieXServiceLIZ != null) {
                    return iAnnieXServiceLIZ;
                }
                IAnnieXService iAnnieXServiceLIZJ2 = LIZJ(clazzName);
                if (!(iAnnieXServiceLIZJ2 instanceof IAnnieXService)) {
                    return null;
                }
                return iAnnieXServiceLIZJ2;
            }
            Intrinsics.checkNotNullExpressionValue(clazzName, "clazzName");
            concurrentHashMap.put(clazzName, new C1529170pmq(null));
            IAnnieXService iAnnieXServiceLIZJ3 = LIZJ(clazzName);
            if (!(iAnnieXServiceLIZJ3 instanceof IAnnieXService)) {
                return null;
            }
            return iAnnieXServiceLIZJ3;
        }
        InterfaceC1529160pmp interfaceC1529160pmp = (InterfaceC1529160pmp) AnnieXRuntime.LIZ.getValue();
        if (interfaceC1529160pmp != null && (annieXServiceProviderCreateServiceProvider = interfaceC1529160pmp.createServiceProvider(bid)) != null) {
            LJ().put(bid, annieXServiceProviderCreateServiceProvider);
            Intrinsics.checkNotNullExpressionValue(clazzName, "clazzName");
            IAnnieXService iAnnieXServiceLIZ2 = LIZ(clazzName, annieXServiceProviderCreateServiceProvider);
            ConcurrentHashMap concurrentHashMapLIZIZ = LIZIZ();
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap2.put(clazzName, new C1529170pmq(iAnnieXServiceLIZ2));
            concurrentHashMapLIZIZ.put(bid, concurrentHashMap2);
            if (iAnnieXServiceLIZ2 != null) {
                return iAnnieXServiceLIZ2;
            }
            IAnnieXService iAnnieXServiceLIZJ4 = LIZJ(clazzName);
            if (!(iAnnieXServiceLIZJ4 instanceof IAnnieXService)) {
                return null;
            }
            return iAnnieXServiceLIZJ4;
        }
        ConcurrentHashMap concurrentHashMapLIZIZ2 = LIZIZ();
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        Intrinsics.checkNotNullExpressionValue(clazzName, "clazzName");
        concurrentHashMap3.put(clazzName, new C1529170pmq(null));
        concurrentHashMapLIZIZ2.put(bid, concurrentHashMap3);
        IAnnieXService iAnnieXServiceLIZJ5 = LIZJ(clazzName);
        if (!(iAnnieXServiceLIZJ5 instanceof IAnnieXService)) {
            return null;
        }
        return iAnnieXServiceLIZJ5;
    }
}
