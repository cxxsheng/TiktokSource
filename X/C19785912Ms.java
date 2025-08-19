package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.retrofit2.Retrofit;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19785912Ms {
    public final IMessageManager LIZ;
    public final ConcurrentHashMap<Class<?>, Object> LIZIZ = new ConcurrentHashMap<>();
    public final Map<Method, C12Z5<?>> LIZJ = new LinkedHashMap();

    public C19785912Ms(IMessageManager iMessageManager) {
        this.LIZ = iMessageManager;
    }

    public final <T> T LIZ(Class<T> cls) {
        IMessageManager iMessageManager = this.LIZ;
        if (!(iMessageManager instanceof IMessageManagerV2)) {
            return (T) LiveClient.get().getService(cls);
        }
        IMessageManagerV2 iMessageManagerV2 = (IMessageManagerV2) iMessageManager;
        if (!C19866212hN.LIZJ()) {
            return (T) LiveClient.get().getService(cls);
        }
        if (C19866212hN.LJ()) {
            return (T) C19786112Mu.LIZIZ().LIZ(cls);
        }
        if (iMessageManagerV2.isRunning()) {
            if (!this.LIZIZ.contains(cls)) {
                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = this.LIZIZ;
                C19882212jx.LJIIIIZZ(cls);
                concurrentHashMap.putIfAbsent(cls, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.12Mr
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) throws UnsupportedEncodingException {
                        C12Z5<?> c12z5LIZ;
                        C19785912Ms c19785912Ms = this.a;
                        c19785912Ms.getClass();
                        Retrofit retrofit = LiveClient.get().getRetrofit();
                        synchronized (c19785912Ms.LIZJ) {
                            c12z5LIZ = (C12Z5) ((LinkedHashMap) c19785912Ms.LIZJ).get(method);
                            if (c12z5LIZ == null) {
                                c12z5LIZ = new C19877512jC(retrofit, method).LIZ();
                                c19785912Ms.LIZJ.put(method, c12z5LIZ);
                            }
                        }
                        final C12Z6 httpRequest = c12z5LIZ.LIZJ(objArr);
                        final IMessageManagerV2 messageManager = (IMessageManagerV2) c19785912Ms.LIZ;
                        final long j = c12z5LIZ.LIZ;
                        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0s0C
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(final ObservableEmitter<T> emitter) {
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                IMessageManagerV2 iMessageManagerV22 = messageManager;
                                long j2 = j;
                                final C12Z6 c12z6 = httpRequest;
                                iMessageManagerV22.sendRequest(j2, c12z6, new InterfaceC1626610sK0() { // from class: X.12ND
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
                                    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
                                    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
                                    @Override // X.InterfaceC1626610sK0
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void LIZ(X.AbstractC1607270roo<X.C19867812hd, ? extends java.lang.Exception> r17) {
                                        /*
                                            Method dump skipped, instructions count: 246
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C12ND.LIZ(X.0roo):void");
                                    }
                                });
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                        return observableCreate;
                    }
                }));
            }
            return (T) this.LIZIZ.get(cls);
        }
        return (T) LiveClient.get().getService(cls);
    }
}
