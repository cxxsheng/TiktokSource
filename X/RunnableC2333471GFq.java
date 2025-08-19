package X;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2333471GFq<V> implements Runnable {
    public CallbackRunnable _d_p;
    public final AbstractFuture<V> a;
    public final ListenableFuture<? extends V> b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        if (AbstractFuture.f.LIZIZ(this.a, this, AbstractFuture.LJI(this.b))) {
            AbstractFuture.LIZJ(this.a);
        }
    }

    public RunnableC2333471GFq(AbstractFuture<V> abstractFuture, ListenableFuture<? extends V> listenableFuture) {
        this.a = abstractFuture;
        this.b = listenableFuture;
    }
}
