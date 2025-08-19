package X;

import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0ebU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099290ebU {
    public final C1099320ebX<HandlerC1098230eZm> LIZ = new C1099320ebX<>();
    public HandlerC1098230eZm LIZIZ;

    public final HandlerC1098230eZm LIZ() {
        HandlerC1098230eZm handlerC1098230eZm = (HandlerC1098230eZm) ((InterfaceC1098240eZn) ((LinkedBlockingQueue) this.LIZ.LIZ).poll());
        if (handlerC1098230eZm != null) {
            handlerC1098230eZm.r = new WeakReference<>(null);
            HandlerThread handlerThread = handlerC1098230eZm.s;
            if (handlerThread != null) {
                ThreadMethodProxy.setName(handlerThread, "ssdk_handler");
            }
            return handlerC1098230eZm;
        }
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ssdk_handler");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            return new HandlerC1098230eZm(pthreadHandlerThreadV2);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
