package com.bytedance.android.live.utility;

import X.C155L;
import X.C937180aO1;
import X.C937190aO2;
import X.InterfaceC20459114uo;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.utility.plugin_adapter.ExternalPluginAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ServiceManager {
    public static final ConcurrentHashMap<Class<? extends IService>, Object> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class<?>, Object> LIZIZ = new ConcurrentHashMap<>();
    public static InterfaceC20459114uo LIZJ;

    public static <T> boolean LJFF(Class<T> cls) {
        return LIZ.containsKey(cls);
    }

    public static <T extends IService> void LJIIJJI(Class<T> cls) {
        LIZ.remove(cls);
    }

    public static <T extends IService> T getService(Class<T> cls) {
        return (T) LJ(cls, false);
    }

    public static <T extends IService> T LJIIJ(Class<T> cls) {
        T t2 = (T) getService(cls);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取Service失败：未注册[");
        sb.append(cls.getName());
        sb.append("]的接口类");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (((java.util.concurrent.ConcurrentHashMap) X.C1358320lLH.LIZ.LIZ).containsKey(r5) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        X.C1358310lLG.LIZ(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T extends com.bytedance.android.live.base.IService> T LIZ(java.lang.Class<T> r5) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<? extends com.bytedance.android.live.base.IService>, java.lang.Object> r2 = com.bytedance.android.live.utility.ServiceManager.LIZ
            java.lang.Object r3 = r2.get(r5)
            com.bytedance.android.live.base.IService r3 = (com.bytedance.android.live.base.IService) r3
            kotlin.Lazy r0 = com.bytedance.android.live.base.LiveServiceProviderManager.LIZ
            r4 = 0
            if (r3 != 0) goto L7e
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.Lazy r1 = com.bytedance.android.live.base.LiveServiceProviderManager.LIZ
            java.lang.Object r0 = r1.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7c
            java.lang.Object r3 = r0.invoke()
            com.bytedance.android.live.base.IService r3 = (com.bytedance.android.live.base.IService) r3
        L28:
            boolean r0 = r3 instanceof com.bytedance.android.live.base.IService
            if (r0 != 0) goto L2d
            r3 = r4
        L2d:
            java.lang.Object r0 = r1.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.remove(r5)
            if (r3 == 0) goto L3b
            registerService(r5, r3)
        L3b:
            if (r3 != 0) goto L7e
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getValue()
            java.lang.Class r0 = r0.getClass()
            boolean r0 = r5.isAssignableFrom(r0)
            if (r0 == 0) goto L45
            java.lang.Object r3 = r1.getValue()
            com.bytedance.android.live.base.IService r3 = (com.bytedance.android.live.base.IService) r3
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<? extends com.bytedance.android.live.base.IService>, java.lang.Object> r0 = com.bytedance.android.live.utility.ServiceManager.LIZ
            r0.put(r5, r3)
            if (r3 != 0) goto L7e
        L6c:
            X.0lLG r0 = X.C1358320lLH.LIZ
            java.util.Map<java.lang.Class<?>, X.0lCL<?>> r0 = r0.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L7e
            X.C1358310lLG.LIZ(r5)
            return r4
        L7c:
            r3 = r4
            goto L28
        L7e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.utility.ServiceManager.LIZ(java.lang.Class):com.bytedance.android.live.base.IService");
    }

    public static Object LIZLLL(Class cls) {
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(canonicalName.replace('.', '_'));
        sb.append("$$Impl");
        String strRelease = StringBuilderCache.release(sb);
        try {
            if (!name.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append(".");
                sb2.append(strRelease);
                strRelease = StringBuilderCache.release(sb2);
            }
            return LJII(cls, strRelease).newInstance();
        } catch (Exception e) {
            C155L c155l = (C155L) LIZ(C155L.class);
            if (c155l != null) {
                c155l.W0();
                if (!(e instanceof ClassCastException) && !(e instanceof ClassNotFoundException)) {
                    boolean z = e instanceof IllegalAccessException;
                }
                c155l.p();
                return null;
            }
            return null;
        }
    }

    public static boolean LJI(String str) {
        boolean z;
        Boolean bool = Boolean.FALSE;
        Gson gson = C937190aO2.LIZ;
        boolean zBooleanValue = ((Boolean) C937180aO1.LJ("live_service_lookup_opt_strategy_enable", Boolean.class, bool, false)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) C937180aO1.LJ("live_service_lookup_opt_other_strategy", Boolean.class, bool, false)).booleanValue();
        if (!"com.bytedance.android.live.impl.StrategyService".equals(str) && !"com.bytedance.android.live.impl.FeatureService".equals(str) && !"com.bytedance.android.livesdk.chatroom.resolution.newresolution.ResolutionService".equals(str)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf.booleanValue() && zBooleanValue) {
            return true;
        }
        if (boolValueOf.booleanValue() || !zBooleanValue2) {
            return false;
        }
        return true;
    }

    public static Object LIZJ(Class cls) {
        Package r0 = cls.getPackage();
        Objects.requireNonNull(r0);
        String name = r0.getName();
        String canonicalName = cls.getCanonicalName();
        Objects.requireNonNull(canonicalName);
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(canonicalName.replace('.', '_'));
        sb.append("$$Impl");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("com.bytedance.android.live.misc.sv.impl.");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        try {
            return ExternalPluginAdapter.LIZ(cls, strRelease2).newInstance();
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (ExceptionInInitializerError e) {
            e.getException();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("The static initializer of ");
            sb3.append(strRelease2);
            sb3.append("failed.");
            StringBuilderCache.release(sb3);
            return null;
        } catch (IllegalAccessException unused2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Cannot access the constructor: ");
            sb4.append(strRelease2);
            StringBuilderCache.release(sb4);
            return null;
        } catch (InstantiationException unused3) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("The instantiation of ");
            sb5.append(strRelease2);
            sb5.append("failed.");
            StringBuilderCache.release(sb5);
            return null;
        }
    }

    public static <T extends IService> void LJIIIZ(Class<T> cls, Function0<? extends T> function0) {
        LiveServiceProviderManager.LIZ(cls, function0);
    }

    public static <T extends IService> void registerService(Class<T> cls, T t2) {
        LIZ.put(cls, t2);
    }

    public static <T extends IService> void LJIIIIZZ(Class<T> cls, Callable<T> callable) {
        try {
            ConcurrentHashMap<Class<? extends IService>, Object> concurrentHashMap = LIZ;
            if (!concurrentHashMap.containsKey(cls)) {
                concurrentHashMap.put(cls, callable.call());
            }
        } catch (Exception unused) {
        }
    }

    public static <T extends IService> T LJ(Class<T> cls, boolean z) throws Exception {
        try {
            T t2 = (T) LIZ(cls);
            if (t2 == null) {
                t2 = (T) LIZJ(cls);
                if (t2 != null || (t2 = (T) LIZIZ(cls, Boolean.valueOf(z))) != null || (t2 = (T) LIZLLL(cls)) != null) {
                    registerService(cls, t2);
                    return t2;
                }
                InterfaceC20459114uo interfaceC20459114uo = LIZJ;
                if (interfaceC20459114uo != null) {
                    interfaceC20459114uo.LIZ(cls);
                }
            }
            return t2;
        } catch (Exception e) {
            throw e;
        }
    }

    public static <T> Class<T> LJII(Class<?> cls, String str) throws ClassNotFoundException {
        try {
            ClassLoader classLoader = ServiceManager.class.getClassLoader();
            if (classLoader != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str);
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            ClassLoader classLoader2 = cls.getClassLoader();
            if (classLoader2 != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader2, str);
            }
        } catch (ClassNotFoundException unused2) {
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cannot find for class");
        sb.append(str);
        sb.append(" does not exist");
        throw new ClassNotFoundException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T LIZIZ(java.lang.Class<T> r5, java.lang.Boolean r6) {
        /*
            boolean r0 = r6.booleanValue()
            r4 = 0
            if (r0 != 0) goto L1d
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            com.google.gson.Gson r0 = X.C937190aO2.LIZ
            java.lang.String r1 = "live_service_lookup_opt"
            r0 = 0
            java.lang.Object r0 = X.C937180aO1.LJ(r1, r3, r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1d
            return r4
        L1d:
            java.lang.Class<X.155L> r0 = X.C155L.class
            com.bytedance.android.live.base.IService r3 = LIZ(r0)
            X.155L r3 = (X.C155L) r3
            java.lang.Class<com.bytedance.android.live.utility.ServiceLookup> r0 = com.bytedance.android.live.utility.ServiceLookup.class
            java.lang.annotation.Annotation r0 = r5.getAnnotation(r0)     // Catch: java.lang.Exception -> L56
            com.bytedance.android.live.utility.ServiceLookup r0 = (com.bytedance.android.live.utility.ServiceLookup) r0     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L54
            java.lang.String r1 = r0.value()     // Catch: java.lang.Exception -> L56
            if (r1 == 0) goto L54
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> L56
            if (r0 != 0) goto L54
            boolean r0 = r6.booleanValue()     // Catch: java.lang.Exception -> L56
            if (r0 != 0) goto L47
            boolean r0 = LJI(r1)     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L54
        L47:
            java.lang.Class r0 = com.bytedance.android.live.utility.plugin_adapter.ExternalPluginAdapter.LIZ(r5, r1)     // Catch: java.lang.Exception -> L56
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Exception -> L56
            java.lang.Object r1 = r5.cast(r0)     // Catch: java.lang.Exception -> L56
            goto L75
        L54:
            r1 = r4
            goto L75
        L56:
            r2 = move-exception
            java.lang.Class<com.bytedance.android.live.utility.ServiceDummyLookup> r0 = com.bytedance.android.live.utility.ServiceDummyLookup.class
            java.lang.annotation.Annotation r0 = r5.getAnnotation(r0)
            com.bytedance.android.live.utility.ServiceDummyLookup r0 = (com.bytedance.android.live.utility.ServiceDummyLookup) r0
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.value()     // Catch: java.lang.Exception -> L72
            java.lang.Class r0 = com.bytedance.android.live.utility.plugin_adapter.ExternalPluginAdapter.LIZ(r5, r0)     // Catch: java.lang.Exception -> L72
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Exception -> L72
            java.lang.Object r1 = r5.cast(r0)     // Catch: java.lang.Exception -> L72
            goto L75
        L72:
            r2 = move-exception
        L73:
            r1 = r4
            r4 = r2
        L75:
            if (r3 == 0) goto L8f
            if (r4 == 0) goto L89
            r5.getClass()
            r3.W0()
            boolean r0 = r4 instanceof java.lang.ClassCastException
            if (r0 != 0) goto L89
            boolean r0 = r4 instanceof java.lang.ClassNotFoundException
            if (r0 != 0) goto L89
            boolean r0 = r4 instanceof java.lang.IllegalAccessException
        L89:
            r5.getClass()
            r3.p()
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.utility.ServiceManager.LIZIZ(java.lang.Class, java.lang.Boolean):java.lang.Object");
    }
}
