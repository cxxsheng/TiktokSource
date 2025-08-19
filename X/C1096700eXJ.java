package X;

import com.bytedance.ies.nlemediajava.utils.concurrent.NLETaskType;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eXJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096700eXJ implements InterfaceExecutorC1096430eWs {
    public final CopyOnWriteArrayList<C778170UXs> a = new CopyOnWriteArrayList<>();
    public final Object b = new Object();
    public volatile boolean c;

    public final void finalize() {
        this.c = true;
        synchronized (this.b) {
            this.b.notifyAll();
        }
    }

    public C1096700eXJ() {
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.0eXK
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

            public final void LIZLLL() {
                while (true) {
                    C1096700eXJ c1096700eXJ = this.u;
                    synchronized (c1096700eXJ.b) {
                        if (!c1096700eXJ.c) {
                            while (c1096700eXJ.a.isEmpty()) {
                                c1096700eXJ.b.wait();
                            }
                            c1096700eXJ.a.remove(0).LIZJ.run();
                        } else {
                            return;
                        }
                    }
                }
            }
        });
    }

    @Override // X.InterfaceExecutorC1096430eWs
    public final void LJIIJ(C778170UXs task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZJ.run();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        LJIIJ(new C778170UXs("DEFAULT", NLETaskType.DEFAULT, command));
    }
}
