package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.1GFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractRunnableC2333371GFg<I, O, F, T> extends AbstractC2333461GFp<O> implements Runnable {
    public static final /* synthetic */ int j = 0;
    public CallbackRunnable _d_p;
    public ListenableFuture<? extends I> h;
    public F i;

    public abstract T LJIILJJIL(F f, I i);

    public abstract void LJIILL(T t2);

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void LIZIZ() {
        LJIIIIZZ(this.h);
        this.h = null;
        this.i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String LJIIIZ() {
        String strRelease;
        ListenableFuture<? extends I> listenableFuture = this.h;
        F f = this.i;
        String strLJIIIZ = super.LJIIIZ();
        if (listenableFuture != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inputFuture=[");
            sb.append(listenableFuture);
            sb.append("], ");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        if (f != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("function=[");
            sb2.append(f);
            sb2.append("]");
            return StringBuilderCache.release(sb2);
        }
        if (strLJIIIZ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(strLJIIIZ);
            return StringBuilderCache.release(sb3);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ListenableFuture<? extends I> listenableFuture = this.h;
        F f = this.i;
        boolean z2 = this.a instanceof C2333501GFt;
        boolean z3 = true;
        if (listenableFuture == null) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z2 | z;
        if (f != null) {
            z3 = false;
        }
        if (z4 | z3) {
            return;
        }
        this.h = null;
        try {
            try {
                try {
                    Object objLJIILJJIL = LJIILJJIL(f, Futures.LIZIZ(listenableFuture));
                    this.i = null;
                    LJIILL(objLJIILJJIL);
                } catch (UndeclaredThrowableException e) {
                    LJIIL(e.getCause());
                } catch (Throwable th) {
                    LJIIL(th);
                }
            } finally {
                this.i = null;
            }
        } catch (Error e2) {
            LJIIL(e2);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e3) {
            LJIIL(e3);
        } catch (ExecutionException e4) {
            LJIIL(e4.getCause());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractRunnableC2333371GFg(C2333421GFl c2333421GFl, C2333411GFk c2333411GFk) {
        Preconditions.checkNotNull(c2333421GFl);
        this.h = c2333421GFl;
        Preconditions.checkNotNull(c2333411GFk);
        this.i = c2333411GFk;
    }
}
