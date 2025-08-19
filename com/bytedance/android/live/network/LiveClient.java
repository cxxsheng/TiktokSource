package com.bytedance.android.live.network;

import O.O;
import X.C1479150oUA;
import X.InterfaceC1479160oUB;
import com.GlobalProxyLancet;
import com.bytedance.android.live.IRetrofitProvider;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveClient {
    public static volatile IRetrofitProvider LJ;
    public static volatile LiveClient LJFF;
    public static volatile boolean LJI;
    public final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class, Object> LIZIZ = new ConcurrentHashMap<>();
    public volatile Retrofit LIZJ;
    public volatile InterfaceC1479160oUB LIZLLL;

    public static boolean getIsRetrofitProviderSet() {
        return LJI;
    }

    public static LiveClient get() {
        if (LJFF == null) {
            synchronized (LiveClient.class) {
                if (LJFF == null) {
                    LJFF = new LiveClient();
                }
            }
        }
        return LJFF;
    }

    public static IRetrofitProvider LIZ() {
        if (LJ == null) {
            try {
                LJ = (IRetrofitProvider) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.network.impl.utils.RetrofitProvider").newInstance();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.n.liv340", "gret2pro8", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.i("NetWorkService_", O.C("LiveClient getRetrofitProvider   sRetrofitProvider = null  ", th.getMessage()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return LJ;
    }

    public Retrofit getRetrofit() {
        IRetrofitProvider iRetrofitProviderLIZ;
        if (this.LIZJ == null && (iRetrofitProviderLIZ = LIZ()) != null) {
            try {
                this.LIZJ = iRetrofitProviderLIZ.getRetrofitInstance();
                if (this.LIZJ == null) {
                    ALogger.i("NetWorkService_", "LiveClient getRetrofit   retrofit = null  ");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.n.liv340", "gret2", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.i("NetWorkService_", O.C("LiveClient getRetrofit   retrofit = null  err ", th.getMessage()));
            }
        }
        return this.LIZJ;
    }

    public static void setRetrofitProvider(IRetrofitProvider iRetrofitProvider) {
        LJ = iRetrofitProvider;
        if (LJ != null) {
            LJI = true;
        }
    }

    public <T> T getService(Class<T> cls) {
        if (!this.LIZ.contains(cls)) {
            Retrofit retrofit = getRetrofit();
            if (retrofit != null) {
                this.LIZ.putIfAbsent(cls, retrofit.create(cls));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveClient getService   getRetrofit = null  ");
                sb.append(cls.getName());
                ALogger.i("NetWorkService_", StringBuilderCache.release(sb));
            }
        }
        return (T) this.LIZ.get(cls);
    }

    public <T> T getServiceV2(Class<T> service) {
        IRetrofitProvider iRetrofitProviderLIZ;
        T t2 = (T) this.LIZIZ.get(service);
        if (t2 == null) {
            if (this.LIZLLL == null && (iRetrofitProviderLIZ = LIZ()) != null) {
                this.LIZLLL = iRetrofitProviderLIZ.getRetrofitInstanceV2();
            }
            InterfaceC1479160oUB interfaceC1479160oUB = this.LIZLLL;
            if (interfaceC1479160oUB != null) {
                Intrinsics.checkNotNullParameter(service, "service");
                T t3 = (T) ((C1479150oUA) interfaceC1479160oUB).LIZ.create(service);
                this.LIZIZ.putIfAbsent(service, t3);
                return t3;
            }
            return t2;
        }
        return t2;
    }
}
