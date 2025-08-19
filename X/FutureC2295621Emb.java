package X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Emb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FutureC2295621Emb<V> implements Future<V> {
    public final Future<V> a;

    @Override // java.util.concurrent.Future
    public final V get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.a.cancel(z);
    }

    public FutureC2295621Emb(Future<V> future) {
        Intrinsics.checkNotNullParameter(future, "future");
        this.a = future;
    }
}
