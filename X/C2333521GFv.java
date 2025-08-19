package X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LocalCache;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.Executor;

/* renamed from: X.1GFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2333521GFv<K, V> implements C1GG8<K, V> {
    public volatile C1GG8<K, V> a;
    public final SettableFuture<V> b;
    public final Stopwatch c;

    @Override // X.C1GG8
    public final C1GGV<K, V> LIZ() {
        return null;
    }

    @Override // X.C1GG8
    public final C1GG8<K, V> LIZLLL(ReferenceQueue<V> referenceQueue, V v, C1GGV<K, V> c1ggv) {
        return this;
    }

    @Override // X.C1GG8
    public final boolean isLoading() {
        return true;
    }

    public C2333521GFv() {
        this(LocalCache.x);
    }

    @Override // X.C1GG8
    public final V LIZJ() {
        return (V) C1634590sWs.LIZ(this.b);
    }

    @Override // X.C1GG8
    public final V get() {
        return this.a.get();
    }

    @Override // X.C1GG8
    public final int getWeight() {
        return this.a.getWeight();
    }

    @Override // X.C1GG8
    public final boolean isActive() {
        return this.a.isActive();
    }

    @Override // X.C1GG8
    public final void LIZIZ(V v) {
        if (v != null) {
            this.b.LJIIJJI(v);
        } else {
            this.a = LocalCache.x;
        }
    }

    public C2333521GFv(C1GG8<K, V> c1gg8) {
        this.b = new SettableFuture<>();
        this.c = Stopwatch.createUnstarted();
        this.a = c1gg8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1GFk, java.lang.Object] */
    public final C0G4Q LJ(Object obj, CacheLoader cacheLoader) {
        C0G4Q c2333391GFi;
        try {
            this.c.start();
            V v = this.a.get();
            if (v == null) {
                Object objCall = ((C2333541GFx) cacheLoader).LIZ.call();
                if (this.b.LJIIJJI(objCall)) {
                    return this.b;
                }
                return Futures.LIZJ(objCall);
            }
            cacheLoader.getClass();
            Preconditions.checkNotNull(obj);
            Preconditions.checkNotNull(v);
            final C2333421GFl c2333421GFlLIZJ = Futures.LIZJ(((C2333541GFx) cacheLoader).LIZ.call());
            if (c2333421GFlLIZJ == null) {
                return Futures.LIZJ(null);
            }
            final ?? r3 = new Function<Object, Object>() { // from class: X.1GFk
                @Override // com.google.common.base.Function
                public final Object apply(Object obj2) {
                    this.a.b.LJIIJJI(obj2);
                    return obj2;
                }
            };
            Executor executorDirectExecutor = MoreExecutors.directExecutor();
            int i = AbstractRunnableC2333371GFg.j;
            Preconditions.checkNotNull(r3);
            AbstractRunnableC2333371GFg<I, O, Function<? super I, ? extends O>, O> abstractRunnableC2333371GFg = new AbstractRunnableC2333371GFg<I, O, Function<? super I, ? extends O>, O>(c2333421GFlLIZJ, r3) { // from class: X.1GFh
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC2333371GFg
                public final void LJIILL(O o) {
                    LJIIJJI(o);
                }

                @Override // X.AbstractRunnableC2333371GFg
                public final Object LJIILJJIL(Object obj2, Object obj3) {
                    return ((Function) obj2).apply(obj3);
                }
            };
            Preconditions.checkNotNull(executorDirectExecutor);
            Preconditions.checkNotNull(abstractRunnableC2333371GFg);
            if (executorDirectExecutor != MoreExecutors.directExecutor()) {
                executorDirectExecutor = new ExecutorC2333551GFy(executorDirectExecutor, abstractRunnableC2333371GFg);
            }
            c2333421GFlLIZJ.LIZLLL(executorDirectExecutor, abstractRunnableC2333371GFg);
            return abstractRunnableC2333371GFg;
        } catch (Throwable th) {
            if (this.b.LJIIL(th)) {
                c2333391GFi = this.b;
            } else {
                Preconditions.checkNotNull(th);
                c2333391GFi = new C2333391GFi(th);
            }
            if (th instanceof InterruptedException) {
                ThreadMethodProxy.currentThread().interrupt();
            }
            return c2333391GFi;
        }
    }
}
