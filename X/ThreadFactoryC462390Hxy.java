package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC462390Hxy implements ThreadFactory {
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

    public ThreadFactoryC462390Hxy(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
        this.b = i;
    }
}
