package X;

import Y.ARunnableS347S0100000_11;
import android.os.Process;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XHO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XHO implements InterfaceC471220ITd {
    public final TransmitScheduledThreadPoolExecutor LIZ;

    @Override // X.InterfaceC471220ITd
    public final boolean LIZIZ(ARunnableS347S0100000_11 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ.execute(runnable);
        return true;
    }

    @Override // X.InterfaceC471220ITd
    public final boolean LIZ(ARunnableS347S0100000_11 runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ.schedule(runnable, j, TimeUnit.MILLISECONDS);
        return true;
    }

    public C0XHO(final String name, final int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = new TransmitScheduledThreadPoolExecutor(4, new ThreadFactory(i, name) { // from class: X.0GxI
            public final int a;
            public final String b;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable r) throws SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(r, "r");
                TransmitThread transmitThread = new TransmitThread(r);
                Process.setThreadPriority(this.a);
                ThreadMethodProxy.setName(transmitThread, this.b);
                transmitThread.setDaemon(true);
                return transmitThread;
            }

            {
                Intrinsics.checkNotNullParameter(name, "name");
                this.a = i;
                this.b = name;
            }
        });
    }
}
