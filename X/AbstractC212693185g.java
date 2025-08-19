package X;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: X.185g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212693185g<F, T> implements Iterator<T> {
    public final Iterator<? extends F> a;

    public abstract T LIZ(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }

    @Override // java.util.Iterator
    public final T next() {
        return LIZ(this.a.next());
    }

    public AbstractC212693185g(Iterator<? extends F> it) {
        Preconditions.checkNotNull(it);
        this.a = it;
    }
}
