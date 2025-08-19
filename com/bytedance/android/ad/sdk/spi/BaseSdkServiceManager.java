package com.bytedance.android.ad.sdk.spi;

import X.C19807112Uw;
import X.InterfaceC19807012Uv;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class BaseSdkServiceManager {
    public static final C19807112Uw Companion = new Object() { // from class: X.12Uw
    };
    public final ConcurrentHashMap<Class<?>, InterfaceC19807012Uv<?>> services = new ConcurrentHashMap<>();

    public final <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) getService$default(this, cls, null, 2, null);
    }

    public <T> void onCreateServiceByRefectionError(Class<T> cls, Throwable t2) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    public final void clear() {
        this.services.clear();
    }

    public final <T> void unRegisterServiceFactory(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (this.services.containsKey(cls)) {
            this.services.remove(cls);
        }
    }

    private final <T> T tryCreateServiceByReflection(Class<T> cls) {
        boolean z;
        ReflectServiceFactory reflectServiceFactory = (ReflectServiceFactory) cls.getAnnotation(ReflectServiceFactory.class);
        if (reflectServiceFactory == null) {
            return null;
        }
        if (reflectServiceFactory.implClassName().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                T tCast = cls.cast(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(reflectServiceFactory.implClassName()).newInstance());
                if (tCast == null) {
                    return null;
                }
                if (reflectServiceFactory.singleton()) {
                    registerService(cls, tCast);
                }
                return tCast;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.spi.BaseSdkServiceManager", "tryCreateServiceByReflection", "java/lang/Throwable", ProfileManager.VERSION);
                onCreateServiceByRefectionError(cls, th);
            }
        }
        return null;
    }

    public final <T> void registerService(Class<T> cls, final T t2) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (t2 == null) {
            unRegisterServiceFactory(cls);
        } else {
            registerServiceFactory(cls, new InterfaceC19807012Uv<T>() { // from class: X.12Uu
                @Override // X.InterfaceC19807012Uv
                public final T create(Object obj) {
                    return t2;
                }
            });
        }
    }

    public final <T> void registerServiceFactory(Class<T> cls, InterfaceC19807012Uv<T> provider) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!this.services.containsKey(cls)) {
            this.services.put(cls, provider);
        }
    }

    public <T> T getService(Class<T> cls, Object obj) {
        Object objCreate;
        Intrinsics.checkNotNullParameter(cls, "cls");
        InterfaceC19807012Uv<?> interfaceC19807012Uv = this.services.get(cls);
        if (interfaceC19807012Uv != null) {
            objCreate = interfaceC19807012Uv.create(obj);
        } else {
            objCreate = null;
        }
        if (cls.isInstance(objCreate)) {
            return cls.cast(objCreate);
        }
        if (!cls.isAnnotationPresent(ReflectServiceFactory.class)) {
            return null;
        }
        return (T) tryCreateServiceByReflection(cls);
    }

    public static /* synthetic */ Object getService$default(BaseSdkServiceManager baseSdkServiceManager, Class cls, Object obj, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 2) != 0) {
                obj = null;
            }
            return baseSdkServiceManager.getService(cls, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getService");
    }
}
