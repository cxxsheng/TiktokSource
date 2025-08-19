package com.bytedance.android.ec.base.service;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECServiceManager {
    public static volatile boolean hasTryInitBySelf;
    public static final ECServiceManager INSTANCE = new ECServiceManager();
    public static final ConcurrentHashMap<Class<?>, Object> SERVICE_HOLDER = new ConcurrentHashMap<>();
    public static final Lazy DEFAULT_SERVICE$delegate = LazyKt__LazyJVMKt.lazy((ECServiceManager$DEFAULT_SERVICE$2) new Function0<ConcurrentHashMap<Class<?>, Object>>() { // from class: com.bytedance.android.ec.base.service.ECServiceManager$DEFAULT_SERVICE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<Class<?>, Object> invoke() {
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = new ConcurrentHashMap<>();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ecom_service.generated.DefaultServiceCollector").getDeclaredMethod("inject", Map.class), null, new Object[]{concurrentHashMap});
                return concurrentHashMap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.ba.se.ECServiceManager$DEFAULT_SERVICE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return concurrentHashMap;
            }
        }
    });

    private final ConcurrentHashMap<Class<?>, Object> getDEFAULT_SERVICE() {
        return (ConcurrentHashMap) DEFAULT_SERVICE$delegate.getValue();
    }

    private final void initService() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.sdk.initalizer.ECInitializer");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("init", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ba.se.ecs48", "inser", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final <T> T getHookResources(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) SERVICE_HOLDER.get(clazz);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final <T> T getPluginService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) SERVICE_HOLDER.get(clazz);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public <T> void registerServices(Map<Class<T>, ? extends Object> services) {
        Intrinsics.checkNotNullParameter(services, "services");
        SERVICE_HOLDER.putAll(services);
    }

    public final <T> boolean hasService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (SERVICE_HOLDER.get(clazz) != null) {
            return true;
        }
        return false;
    }

    public <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = SERVICE_HOLDER;
        T t2 = (T) concurrentHashMap.get(clazz);
        if (t2 == null) {
            if (!hasTryInitBySelf) {
                hasTryInitBySelf = true;
                initService();
                T t3 = (T) concurrentHashMap.get(clazz);
                if (t3 != null) {
                    return t3;
                }
            }
            return (T) getDEFAULT_SERVICE().get(clazz);
        }
        return t2;
    }

    public <T> void registerService(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        SERVICE_HOLDER.put(clazz, t2);
    }
}
