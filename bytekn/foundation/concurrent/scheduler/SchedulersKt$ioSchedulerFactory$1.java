package bytekn.foundation.concurrent.scheduler;

import X.C14QR;
import X.InterfaceC20349414d7;
import X.InterfaceC20349814dB;
import Y.ARunnableS340S0100000_1;
import com.GlobalProxyLancet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public /* synthetic */ class SchedulersKt$ioSchedulerFactory$1 extends FunctionReferenceImpl implements Function0<InterfaceC20349414d7> {
    public static final SchedulersKt$ioSchedulerFactory$1 INSTANCE = new SchedulersKt$ioSchedulerFactory$1();

    public SchedulersKt$ioSchedulerFactory$1() {
        super(0, SchedulersKt.class, "createIoScheduler", "createIoScheduler()Lbytekn/foundation/concurrent/scheduler/Scheduler;", 1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.14d8] */
    @Override // kotlin.jvm.functions.Function0
    public final InterfaceC20349414d7 invoke() {
        C14QR<Lazy<InterfaceC20349414d7>> c14qr = SchedulersKt.LIZ;
        TimeUnit.MINUTES.toMillis(1L);
        final ThreadFactoryImpl threadFactoryImpl = new ThreadFactoryImpl();
        final ?? r3 = new InterfaceC20349814dB(threadFactoryImpl) { // from class: X.14d8
            public final ThreadFactory LIZ;

            @Override // X.InterfaceC20349814dB
            public final ScheduledExecutorService get() {
                ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(5, this.LIZ);
                Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "newScheduledThreadPool(M…READ_SIZE, threadFactory)");
                return scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
            }

            {
                Intrinsics.checkNotNullParameter(threadFactoryImpl, "threadFactory");
                this.LIZ = threadFactoryImpl;
            }
        };
        return new InterfaceC20349414d7(r3) { // from class: X.14d9
            public final InterfaceC20349814dB LIZ;

            @Override // X.InterfaceC20349414d7
            public final InterfaceC20349314d6 LIZ() {
                final InterfaceC20349814dB interfaceC20349814dB = this.LIZ;
                return new InterfaceC20349314d6(interfaceC20349814dB) { // from class: X.14dA
                    public volatile ScheduledExecutorService LIZ;
                    public final Object LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(interfaceC20349814dB, "executorServiceStrategy");
                        this.LIZ = interfaceC20349814dB.get();
                        this.LIZIZ = new Object();
                    }

                    @Override // X.InterfaceC20349314d6
                    public final void LIZ(long j, Function0<Unit> task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        if (this.LIZ != null) {
                            synchronized (this.LIZIZ) {
                                ScheduledExecutorService scheduledExecutorService = this.LIZ;
                                if (scheduledExecutorService != null) {
                                    scheduledExecutorService.schedule(new ARunnableS340S0100000_1(task, 4), j, TimeUnit.MILLISECONDS);
                                }
                            }
                        }
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(r3, "executorServiceStrategy");
                this.LIZ = r3;
            }
        };
    }
}
