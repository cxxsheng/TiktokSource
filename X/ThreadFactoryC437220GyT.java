package X;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC437220GyT implements ThreadFactory {
    public final AtomicInteger a;
    public final String b;
    public final int c;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append('#');
        sb.append(this.a.getAndIncrement());
        final String strRelease = StringBuilderCache.release(sb);
        TransmitThread transmitThread = new TransmitThread(r, strRelease) { // from class: X.0GyU
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() throws SecurityException, IllegalArgumentException {
                if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("feed_thread_priority_core_v3", "com/ss/android/ugc/aweme/net/experiment/FeedPriorityThreadV2Exp", "default", false)) {
                    ThreadMethodProxy.setPriority(ThreadMethodProxy.currentThread(), 10);
                    Process.setThreadPriority(this.c);
                    JatoXL.bindBigCore();
                } else {
                    Process.setThreadPriority(this.c);
                }
                super.run();
            }
        };
        transmitThread.setDaemon(false);
        return transmitThread;
    }

    public ThreadFactoryC437220GyT(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = new AtomicInteger(1);
        this.b = "ApiExecutor";
        this.c = -19;
        if (!TextUtils.isEmpty(name)) {
            this.b = name;
        }
        if (i >= -20 && i <= 19) {
            this.c = i;
        }
    }
}
