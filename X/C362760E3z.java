package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.utils.taskmanager.WindowExecutorType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362760E3z {
    public static final /* synthetic */ int LIZJ = 0;
    public final HashMap<String, ThreadPoolExecutor> LIZ = new HashMap<>();
    public final int LIZIZ = Runtime.getRuntime().availableProcessors();

    public final void LIZ(WindowExecutorType type, final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ThreadPoolExecutor transmitThreadPoolExecutor = this.LIZ.get(type.getValue());
        if (transmitThreadPoolExecutor == null) {
            final String value = type.getValue();
            if (Intrinsics.areEqual(value, WindowExecutorType.COMPUTE_HIGH_LEVEL.getValue())) {
                int i = this.LIZIZ + 1;
                final int i2 = 10;
                transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(value, i2) { // from class: X.0Guh
                    public final String a;
                    public final int b;

                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable r) {
                        Intrinsics.checkNotNullParameter(r, "r");
                        TransmitThread transmitThread = new TransmitThread(r, this.a);
                        transmitThread.setDaemon(false);
                        ThreadMethodProxy.setPriority(transmitThread, this.b);
                        return transmitThread;
                    }

                    {
                        Intrinsics.checkNotNullParameter(value, "name");
                        this.a = value;
                        this.b = i2;
                    }
                });
            } else {
                final int i3 = 5;
                if (Intrinsics.areEqual(value, WindowExecutorType.COMPUTE.getValue())) {
                    int i4 = this.LIZIZ + 1;
                    transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i4, i4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(value, i3) { // from class: X.0Guh
                        public final String a;
                        public final int b;

                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable r) {
                            Intrinsics.checkNotNullParameter(r, "r");
                            TransmitThread transmitThread = new TransmitThread(r, this.a);
                            transmitThread.setDaemon(false);
                            ThreadMethodProxy.setPriority(transmitThread, this.b);
                            return transmitThread;
                        }

                        {
                            Intrinsics.checkNotNullParameter(value, "name");
                            this.a = value;
                            this.b = i3;
                        }
                    });
                } else if (Intrinsics.areEqual(value, WindowExecutorType.IO.getValue())) {
                    int i5 = this.LIZIZ * 2;
                    transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i5, i5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(value, i3) { // from class: X.0Guh
                        public final String a;
                        public final int b;

                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable r) {
                            Intrinsics.checkNotNullParameter(r, "r");
                            TransmitThread transmitThread = new TransmitThread(r, this.a);
                            transmitThread.setDaemon(false);
                            ThreadMethodProxy.setPriority(transmitThread, this.b);
                            return transmitThread;
                        }

                        {
                            Intrinsics.checkNotNullParameter(value, "name");
                            this.a = value;
                            this.b = i3;
                        }
                    });
                } else {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    final String value2 = WindowExecutorType.DEFAULT.getValue();
                    transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(2, 2, 60L, timeUnit, linkedBlockingQueue, new ThreadFactory(value2, i3) { // from class: X.0Guh
                        public final String a;
                        public final int b;

                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable r) {
                            Intrinsics.checkNotNullParameter(r, "r");
                            TransmitThread transmitThread = new TransmitThread(r, this.a);
                            transmitThread.setDaemon(false);
                            ThreadMethodProxy.setPriority(transmitThread, this.b);
                            return transmitThread;
                        }

                        {
                            Intrinsics.checkNotNullParameter(value2, "name");
                            this.a = value2;
                            this.b = i3;
                        }
                    });
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
            this.LIZ.put(type.getValue(), transmitThreadPoolExecutor);
        }
        transmitThreadPoolExecutor.execute(new Runnable(runnable) { // from class: X.0E40
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(runnable, "function");
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }
}
