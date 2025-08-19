package X;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class ThreadFactoryC436350Gx4 implements ThreadFactory {
    public final AtomicInteger a = new AtomicInteger(1);
    public final String b;

    public ThreadFactoryC436350Gx4(String str) {
        this.b = "ApiExecutor";
        if (!TextUtils.isEmpty(str)) {
            this.b = str;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append("#");
        sb.append(this.a.getAndIncrement());
        final String strRelease = StringBuilderCache.release(sb);
        TransmitThread transmitThread = new TransmitThread(runnable, strRelease) { // from class: X.0Gx3
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    Process.setThreadPriority(10);
                    super.run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }
        };
        transmitThread.setDaemon(false);
        return transmitThread;
    }
}
