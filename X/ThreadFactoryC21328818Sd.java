package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.18Sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ThreadFactoryC21328818Sd implements ThreadFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.18Se
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = this.b.a;
                AtomicInteger atomicInteger = C2355441H2d.LIZ;
                try {
                    Process.setThreadPriority(i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.thr2.new49", "sethpri2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                runnable.run();
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(C2355441H2d.LIZ.incrementAndGet());
        ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
        transmitThread.setDaemon(this.c);
        return transmitThread;
    }

    public ThreadFactoryC21328818Sd(int i, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }
}
