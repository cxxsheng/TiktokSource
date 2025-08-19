package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0im9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259660im9<V> extends FutureTask<V> implements Comparable<Object> {
    public CallbackRunnable _d_p;
    public final Comparable<?> a;

    @Override // java.lang.Comparable
    public final int compareTo(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof C1259660im9) {
            other = ((C1259660im9) other).a;
        }
        Comparable<?> comparable = this.a;
        if (comparable != null && other != null) {
            Intrinsics.checkNotNull(comparable, "null cannot be cast to non-null type kotlin.Comparable<kotlin.Any>");
            return comparable.compareTo(other);
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1259660im9(Callable<V> callable, Comparable<?> comparable) {
        super(callable);
        Intrinsics.checkNotNullParameter(callable, "callable");
        this.a = comparable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1259660im9(Runnable runnable, V v, Comparable<?> comparable) {
        super(runnable, v);
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.a = comparable;
    }
}
