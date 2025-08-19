package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0W7C, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0W7C implements Runnable {
    public CallbackRunnable _d_p;
    public long a;

    @Override // java.lang.Runnable
    public final void run() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getStackTrace();
        ((ConcurrentHashMap) C1287950jVm.LJI.LIZJ).put(Long.valueOf(this.a), stackTrace);
    }
}
