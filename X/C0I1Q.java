package X;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0I1Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I1Q {
    public static final Object LIZ = new Object();
    public static final ConcurrentHashMap<Type, ConcurrentHashMap<InterfaceC453850HkC, Object>> LIZIZ = new ConcurrentHashMap<>();
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UgCallbackCenter_<clinit>_MAIN_HANDLER");
        LIZJ = transmitHandler;
    }

    public static <Event> void LIZ(final Event event) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZJ.post(new Runnable() { // from class: X.0I1S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0I1Q.LIZ(event);
                }
            });
            return;
        }
        ConcurrentHashMap<InterfaceC453850HkC, Object> concurrentHashMap = LIZIZ.get(event.getClass());
        if (concurrentHashMap != null) {
            for (InterfaceC453850HkC interfaceC453850HkC : concurrentHashMap.keySet()) {
                if (interfaceC453850HkC != null) {
                    interfaceC453850HkC.onCall(event);
                }
            }
        }
    }

    public static <EVENT> void LIZIZ(final LifecycleOwner lifecycleOwner, final InterfaceC453850HkC<EVENT> interfaceC453850HkC) {
        if (interfaceC453850HkC == null) {
            return;
        }
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZJ.post(new Runnable() { // from class: X.0I1P
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0I1Q.LIZIZ(lifecycleOwner, interfaceC453850HkC);
                }
            });
            return;
        }
        final Type type = ((ParameterizedType) interfaceC453850HkC.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
        ConcurrentHashMap<Type, ConcurrentHashMap<InterfaceC453850HkC, Object>> concurrentHashMap = LIZIZ;
        final ConcurrentHashMap<InterfaceC453850HkC, Object> concurrentHashMap2 = concurrentHashMap.get(type);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(type, concurrentHashMap2);
        }
        concurrentHashMap2.put(interfaceC453850HkC, LIZ);
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0I1R
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    concurrentHashMap2.remove(interfaceC453850HkC);
                    if (concurrentHashMap2.isEmpty()) {
                        C0I1Q.LIZIZ.remove(type);
                    }
                }
            });
        }
    }
}
