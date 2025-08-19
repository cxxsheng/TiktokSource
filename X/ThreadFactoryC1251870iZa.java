package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0iZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ThreadFactoryC1251870iZa implements ThreadFactory {
    public final /* synthetic */ int a;

    public ThreadFactoryC1251870iZa(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        TransmitThread transmitThread = new TransmitThread((ThreadGroup) null, runnable);
        ThreadMethodProxy.setPriority(transmitThread, this.a);
        return transmitThread;
    }
}
