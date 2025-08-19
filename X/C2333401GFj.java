package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;

/* renamed from: X.1GFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333401GFj<V> extends AbstractC2333461GFp<V> {
    public ListenableFuture<V> h;
    public Future<?> i;

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void LIZIZ() {
        LJIIIIZZ(this.h);
        Future<?> future = this.i;
        if (future != null) {
            future.cancel(false);
        }
        this.h = null;
        this.i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String LJIIIZ() {
        ListenableFuture<V> listenableFuture = this.h;
        if (listenableFuture != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inputFuture=[");
            sb.append(listenableFuture);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public C2333401GFj(ListenableFuture<V> listenableFuture) {
        Preconditions.checkNotNull(listenableFuture);
        this.h = listenableFuture;
    }
}
