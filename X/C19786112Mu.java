package X;

import Y.AOSubscribeS28S0100100_39;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19786112Mu {
    public static volatile C19786112Mu LIZJ;
    public final ConcurrentHashMap<Class<?>, Object> LIZ = new ConcurrentHashMap<>();
    public final Map<Method, C12Z5<?>> LIZIZ = new LinkedHashMap();

    public static C19786112Mu LIZIZ() {
        if (LIZJ == null) {
            synchronized (LiveClient.class) {
                if (LIZJ == null) {
                    LIZJ = new C19786112Mu();
                }
            }
        }
        return LIZJ;
    }

    public C19786112Mu() {
        C2257881DIx c2257881DIx = C19865912hK.LIZIZ;
        C1618190s6Q.LIZJ(c2257881DIx.l, "uplink client start");
        c2257881DIx.i.LJFF(c2257881DIx);
        C1DJE c1dje = new C1DJE(c2257881DIx);
        ThreadMethodProxy.start(c1dje);
        c2257881DIx.b = c1dje;
    }

    public final <T> T LIZ(Class<T> cls) {
        if (!this.LIZ.contains(cls)) {
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = this.LIZ;
            C19882212jx.LJIIIIZZ(cls);
            concurrentHashMap.putIfAbsent(cls, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.12Mq
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    C12Z5<?> c12z5LIZ;
                    C19786112Mu c19786112Mu = this.a;
                    c19786112Mu.getClass();
                    try {
                        Retrofit retrofit = LiveClient.get().getRetrofit();
                        synchronized (c19786112Mu.LIZIZ) {
                            c12z5LIZ = (C12Z5) ((LinkedHashMap) c19786112Mu.LIZIZ).get(method);
                            if (c12z5LIZ == null) {
                                c12z5LIZ = new C19877512jC(retrofit, method).LIZ();
                                c19786112Mu.LIZIZ.put(method, c12z5LIZ);
                            }
                        }
                        C12Z6 httpRequest = c12z5LIZ.LIZJ(objArr);
                        long j = c12z5LIZ.LIZ;
                        C1DGB c1dgb = C19865912hK.LIZ;
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Observable observableCreate = Observable.create(new AOSubscribeS28S0100100_39(j, httpRequest, 0));
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                        return observableCreate;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.int.se.upl3.GlobalUplinkClient", "lambda$createUplinkService$0", "java/lang/Throwable", ProfileManager.VERSION);
                        return Observable.error(th);
                    }
                }
            }));
        }
        return (T) this.LIZ.get(cls);
    }
}
