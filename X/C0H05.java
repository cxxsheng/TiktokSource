package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H05, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H05 implements C0H08 {
    public static final C0H05 LIZ = new C0H05();
    public static final TransmitThreadPoolExecutor LIZIZ;
    public static final TransmitThreadPoolExecutor LIZJ;
    public static final C0H07 LIZLLL;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H07] */
    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        LIZIZ = new TransmitThreadPoolExecutor(1, 1, 0L, timeUnit, new LinkedBlockingQueue());
        LIZJ = new TransmitThreadPoolExecutor(1, 1, 0L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GyZ
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                ThreadMethodProxy.setPriority(transmitThread, 10);
                return transmitThread;
            }
        });
        LIZLLL = new C0H08() { // from class: X.0H07
            @Override // X.C0H08
            public final void LIZ(Function0 block, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(block, "block");
                block.invoke();
            }
        };
    }

    @Override // X.C0H08
    public final void LIZ(final Function0 block, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!z || (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread())) {
            if (z2) {
                LIZJ.execute(new Runnable(block) { // from class: X.0H06
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(block, "function");
                        this.a = block;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                return;
            } else {
                LIZIZ.execute(new Runnable(block) { // from class: X.0H06
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(block, "function");
                        this.a = block;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                return;
            }
        }
        block.invoke();
    }
}
