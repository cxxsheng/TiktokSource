package X;

import android.os.Message;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: X.1EIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2283311EIs extends TransmitThread {
    public static final C2283311EIs w;
    public CallbackRunnable _d_p;
    public final ArrayBlockingQueue<C2283331EIu> u = new ArrayBlockingQueue<>(10);
    public final Pools.SynchronizedPool<C2283331EIu> v = new Pools.SynchronizedPool<>(10);

    static {
        C2283311EIs c2283311EIs = new C2283311EIs();
        w = c2283311EIs;
        ThreadMethodProxy.start(c2283311EIs);
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            while (true) {
                runInner();
            }
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    public void runInner() throws InterruptedException {
        try {
            C2283331EIu c2283331EIuTake = this.u.take();
            if (c2283331EIuTake.LIZ == null) {
                return;
            }
            try {
                c2283331EIuTake.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(c2283331EIuTake.LIZ.LIZ, c2283331EIuTake.LIZJ, c2283331EIuTake.LIZIZ, false);
            } catch (RuntimeException unused) {
                if (c2283331EIuTake.LIZ == null) {
                    return;
                }
            }
            Message.obtain(c2283331EIuTake.LIZ.LIZIZ, 0, c2283331EIuTake).sendToTarget();
        } catch (InterruptedException unused2) {
        }
    }
}
