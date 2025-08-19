package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.14cE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractRunnableC20343914cE implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;

    public abstract void LIZ();

    @Override // java.lang.Runnable
    public final void run() {
        String name = ThreadMethodProxy.currentThread().getName();
        ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), this.a);
        try {
            LIZ();
        } finally {
            ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), name);
        }
    }

    public AbstractRunnableC20343914cE(String str, Object... objArr) {
        this.a = String.format(str, objArr);
    }
}
