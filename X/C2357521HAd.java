package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.schedulers.GenericScheduledExecutorServiceFactory;

/* renamed from: X.1HAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357521HAd implements InterfaceC2357691HAu {
    public static final ScheduledExecutorService[] b = new ScheduledExecutorService[0];
    public static final ScheduledExecutorService c;
    public static final C2357521HAd d;
    public static int e;
    public final AtomicReference<ScheduledExecutorService[]> a = new AtomicReference<>(b);

    public C2357521HAd() {
        start();
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(0);
        c = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.shutdown();
        d = new C2357521HAd();
    }

    @Override // X.InterfaceC2357691HAu
    public final void shutdown() {
        while (true) {
            ScheduledExecutorService[] scheduledExecutorServiceArr = this.a.get();
            ScheduledExecutorService[] scheduledExecutorServiceArr2 = b;
            if (scheduledExecutorServiceArr == scheduledExecutorServiceArr2) {
                return;
            }
            AtomicReference<ScheduledExecutorService[]> atomicReference = this.a;
            do {
                if (atomicReference.compareAndSet(scheduledExecutorServiceArr, scheduledExecutorServiceArr2)) {
                    for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
                        C2357491HAa.e.remove(scheduledExecutorService);
                        scheduledExecutorService.shutdownNow();
                    }
                    return;
                }
            } while (atomicReference.get() == scheduledExecutorServiceArr);
        }
    }

    @Override // X.InterfaceC2357691HAu
    public final void start() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 4 && (iAvailableProcessors = iAvailableProcessors / 2) > 8) {
            iAvailableProcessors = 8;
        }
        ScheduledExecutorService[] scheduledExecutorServiceArr = new ScheduledExecutorService[iAvailableProcessors];
        int i = 0;
        for (int i2 = 0; i2 < iAvailableProcessors; i2++) {
            scheduledExecutorServiceArr[i2] = GenericScheduledExecutorServiceFactory.create();
        }
        AtomicReference<ScheduledExecutorService[]> atomicReference = this.a;
        ScheduledExecutorService[] scheduledExecutorServiceArr2 = b;
        while (!atomicReference.compareAndSet(scheduledExecutorServiceArr2, scheduledExecutorServiceArr)) {
            if (atomicReference.get() != scheduledExecutorServiceArr2) {
                while (i < iAvailableProcessors) {
                    scheduledExecutorServiceArr[i].shutdownNow();
                    i++;
                }
                return;
            }
        }
        while (i < iAvailableProcessors) {
            ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceArr[i];
            if (!C2357491HAa.LJII(scheduledExecutorService) && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
                C2357491HAa.LJFF((ScheduledThreadPoolExecutor) scheduledExecutorService);
            }
            i++;
        }
    }
}
