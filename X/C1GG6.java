package X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1GG6, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GG6<V> extends AnonymousClass1856 implements Future<V> {
    @Override // java.util.concurrent.Future
    public final V get() {
        return ((C1GG5) this).a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return ((C1GG5) this).a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return ((C1GG5) this).a.isDone();
    }

    public boolean cancel(boolean z) {
        return ((C1GG5) this).a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        return ((C1GG5) this).a.get(j, timeUnit);
    }
}
