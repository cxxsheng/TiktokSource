package X;

import Y.ARunnableS376S0100000_40;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0H4O, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H4O implements Runnable {
    public static final TransmitThreadPoolExecutor f = new TransmitThreadPoolExecutor(3, 3, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), new ThreadPoolExecutor.DiscardOldestPolicy());
    public CallbackRunnable _d_p;
    public final int a;
    public final Runnable b;
    public final TransmitHandler c;
    public boolean d;
    public boolean e;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e) {
            f.execute(this.b);
            this.e = false;
        }
        this.c.postDelayed(this, this.a);
    }

    public C0H4O(ARunnableS376S0100000_40 aRunnableS376S0100000_40, int i) {
        this.b = aRunnableS376S0100000_40;
        this.a = i;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IntervalHandler_<init>_handler");
        this.c = transmitHandler;
    }
}
