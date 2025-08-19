package X;

import Y.ARunnableS346S0100000_10;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;

/* renamed from: X.0H28, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H28 extends TransmitHandlerThread {
    public static volatile C0H28 d;
    public CallbackRunnable _d_p;
    public List<Runnable> b;
    public TransmitHandler c;

    public C0H28() {
        super("Lynx_image");
        ThreadMethodProxy.start(this);
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            super.onLooperPrepared();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ImageRequestJobScheduler_com_bytedance_locallife_tempo2_view_image_ImageRequestJobScheduler_fork_by_async_onLooperPrepared");
            transmitHandler.post(new ARunnableS346S0100000_10(this, 16));
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }
}
