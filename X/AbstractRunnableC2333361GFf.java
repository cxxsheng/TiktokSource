package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.Throwable;

/* renamed from: X.1GFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractRunnableC2333361GFf<V, X extends Throwable, F, T> extends AbstractC2333461GFp<V> implements Runnable {
    public static final /* synthetic */ int k = 0;
    public CallbackRunnable _d_p;
    public ListenableFuture<? extends V> h;
    public Class<X> i;
    public F j;

    public abstract ListenableFuture LJIILJJIL(Object obj, Throwable th);

    public abstract void LJIILL(T t2);

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void LIZIZ() {
        LJIIIIZZ(this.h);
        this.h = null;
        this.i = null;
        this.j = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String LJIIIZ() {
        String strRelease;
        ListenableFuture<? extends V> listenableFuture = this.h;
        Class<X> cls = this.i;
        F f = this.j;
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
        if (cls != null && f != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("exceptionType=[");
            sb2.append(cls);
            sb2.append("], fallback=[");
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

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            com.google.common.util.concurrent.ListenableFuture<? extends V> r5 = r6.h
            java.lang.Class<X extends java.lang.Throwable> r4 = r6.i
            F r3 = r6.j
            r2 = 1
            if (r5 != 0) goto L1c
            r1 = 1
        La:
            if (r4 != 0) goto L1a
            r0 = 1
        Ld:
            r1 = r1 | r0
            if (r3 == 0) goto L11
            r2 = 0
        L11:
            r2 = r2 | r1
            java.lang.Object r0 = r6.a
            boolean r0 = r0 instanceof X.C2333501GFt
            r2 = r2 | r0
            if (r2 == 0) goto L1e
            return
        L1a:
            r0 = 0
            goto Ld
        L1c:
            r1 = 0
            goto La
        L1e:
            r2 = 0
            r6.h = r2
            java.lang.Object r2 = com.google.common.util.concurrent.Futures.LIZIZ(r5)     // Catch: java.util.concurrent.ExecutionException -> L26 java.lang.Throwable -> L36
            goto L32
        L26:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            com.google.common.base.Preconditions.checkNotNull(r1)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 != 0) goto L37
        L32:
            r6.LJIIJJI(r2)
            return
        L36:
            r1 = move-exception
        L37:
            boolean r0 = r4.isInstance(r1)
            if (r0 != 0) goto L41
            r6.LJIIL(r1)
            return
        L41:
            com.google.common.util.concurrent.ListenableFuture r0 = r6.LJIILJJIL(r3, r1)     // Catch: java.lang.Throwable -> L4d
            r6.i = r2
            r6.j = r2
            r6.LJIILL(r0)
            return
        L4d:
            r0 = move-exception
            r6.LJIIL(r0)     // Catch: java.lang.Throwable -> L56
            r6.i = r2
            r6.j = r2
            return
        L56:
            r0 = move-exception
            r6.i = r2
            r6.j = r2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractRunnableC2333361GFf.run():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractRunnableC2333361GFf(ListenableFuture listenableFuture, Class cls, C2333331GFc c2333331GFc) {
        Preconditions.checkNotNull(listenableFuture);
        this.h = listenableFuture;
        Preconditions.checkNotNull(cls);
        this.i = cls;
        Preconditions.checkNotNull(c2333331GFc);
        this.j = c2333331GFc;
    }
}
