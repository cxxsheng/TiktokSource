package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class ThreadFactoryC435120Gv5 implements ThreadFactory {
    public final String a;
    public final AtomicInteger b = new AtomicInteger();

    public ThreadFactoryC435120Gv5(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int iIncrementAndGet = this.b.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(iIncrementAndGet);
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 1) {
            ThreadMethodProxy.setPriority(transmitThread, 1);
        }
        return transmitThread;
    }
}
