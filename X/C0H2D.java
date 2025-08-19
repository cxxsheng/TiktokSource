package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H2D, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2D {
    public static final C0H2E LIZJ = new C0H2E();
    public static volatile C0H2D LIZLLL;
    public final ConcurrentHashMap<Runnable, Long> LIZ = new ConcurrentHashMap<>();
    public volatile Handler LIZIZ;

    public C0H2D() {
        ThreadMethodProxy.start(new TransmitHandlerThread() { // from class: X.0H2C
            public CallbackRunnable _d_p;

            {
                super("ClientChannel");
            }

            @Override // android.os.HandlerThread
            public final void onLooperPrepared() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() {
                Object objCreateFailure;
                super.onLooperPrepared();
                C0H2D c0h2d = this.b;
                try {
                    synchronized (C0H2D.class) {
                        C0H58.LIZ("onLooperPrepared.");
                        TransmitHandler transmitHandler = new TransmitHandler(getLooper());
                        QmiHandler.setName2(transmitHandler, "e$b_com_oplus_channel_client_d_e$b_fork_by_async_onLooperPrepared");
                        c0h2d.LIZIZ = transmitHandler;
                        for (Map.Entry<Runnable, Long> entry : c0h2d.LIZ.entrySet()) {
                            Handler handler = c0h2d.LIZIZ;
                            if (handler != null) {
                                handler.postDelayed(entry.getKey(), entry.getValue().longValue());
                            }
                        }
                        c0h2d.LIZ.clear();
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C0H58.LIZJ(Intrinsics.stringPlus("onLooperPrepared, error: ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        });
    }
}
