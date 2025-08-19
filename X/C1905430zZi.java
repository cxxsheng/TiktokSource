package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import java.util.concurrent.Executor;

/* renamed from: X.0zZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905430zZi extends Scheduler {
    public static final C1905430zZi a = new C1905430zZi();
    public static final TransmitHandler b;

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        return new ExecutorScheduler.ExecutorWorker(new Executor() { // from class: X.0zZo
            @Override // java.util.concurrent.Executor
            public final void execute(final Runnable runnable) {
                C1905430zZi.b.post(new Runnable() { // from class: X.0zZn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TransmitHandler transmitHandler = C1905430zZi.b;
                        final Runnable runnable2 = runnable;
                        transmitHandler.post(new Runnable() { // from class: X.0zZm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("POST两次开始执行 hash:");
                                sb.append(runnable2.hashCode());
                                c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
                                runnable2.run();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[Done]POST两次执行 hash:");
                                sb2.append(runnable2.hashCode());
                                c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb2));
                            }
                        });
                    }
                });
            }
        }, true);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainDoublePostScheduler_<clinit>_handler");
        b = transmitHandler;
    }
}
