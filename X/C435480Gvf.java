package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0Gvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435480Gvf implements InterfaceC435500Gvh {
    public final HandlerThreadC435460Gvd LIZ;
    public final C435530Gvk LIZIZ = new C435530Gvk();

    public C435480Gvf() {
        HandlerThreadC435460Gvd handlerThreadC435460Gvd = new HandlerThreadC435460Gvd(C435480Gvf.class.getSimpleName());
        this.LIZ = handlerThreadC435460Gvd;
        ThreadMethodProxy.start(handlerThreadC435460Gvd);
    }

    @Override // X.InterfaceC435500Gvh
    public final void LIZ(final C435590Gvq c435590Gvq, final Object obj) {
        HandlerThreadC435460Gvd handlerThreadC435460Gvd = this.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0Gvg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZIZ.LIZ(c435590Gvq, obj);
            }
        };
        TransmitHandler transmitHandler = handlerThreadC435460Gvd.b;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        }
    }
}
