package X;

import com.bytedance.android.live.core.utils.rxutils.rxlifecycle.LifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Predicate;

/* renamed from: X.0sZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636400sZn<T, R> implements ObservableTransformer<T, T> {
    public final Observable<R> a;
    public final R b;

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UntilEventObservableTransformer{lifecycle=");
        sb.append(this.a);
        sb.append(", event=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        Observable<R> observable2 = this.a;
        final R r = this.b;
        return observable.takeUntil(observable2.filter(new Predicate() { // from class: X.0sZo
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return obj.equals(r);
            }
        }).take(1L));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1636400sZn.class != obj.getClass()) {
            return false;
        }
        C1636400sZn c1636400sZn = (C1636400sZn) obj;
        if (!this.a.equals(c1636400sZn.a)) {
            return false;
        }
        return this.b.equals(c1636400sZn.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1636400sZn(Observable observable, LifecycleEvent lifecycleEvent) {
        this.a = observable;
        this.b = lifecycleEvent;
    }
}
