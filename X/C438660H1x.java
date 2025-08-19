package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0H1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438660H1x {
    public static final C438660H1x LIZLLL = new C438660H1x();
    public final ExecutorService LIZ;
    public final ScheduledExecutorService LIZIZ;
    public final ExecutorC437240GyV LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0GyV] */
    public C438660H1x() {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        String property = System.getProperty("java.runtime.name");
        if (property != null && property.toLowerCase(Locale.US).contains("android")) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(C438670H1y.LIZJ, C438670H1y.LIZLLL, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = transmitThreadPoolExecutor;
        } else {
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        }
        this.LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        this.LIZJ = new Executor() { // from class: X.0GyV
            public final ThreadLocal<Integer> a = new ThreadLocal<>();

            public final void LIZ() {
                Integer num = this.a.get();
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() - 1;
                if (iIntValue == 0) {
                    this.a.remove();
                } else {
                    this.a.set(Integer.valueOf(iIntValue));
                }
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Integer num = this.a.get();
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() + 1;
                this.a.set(Integer.valueOf(iIntValue));
                try {
                    if (iIntValue <= 15) {
                        runnable.run();
                    } else {
                        ThreadPoolHelper.getDefaultExecutor().execute(runnable);
                    }
                } finally {
                    LIZ();
                }
            }
        };
    }
}
