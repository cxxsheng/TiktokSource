package X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.185e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212691185e<F, T> extends AbstractCollection<T> {
    public final Collection<F> a;
    public final Function<? super F, ? extends T> b;

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        Iterator<F> it = this.a.iterator();
        Function<? super F, ? extends T> function = this.b;
        Preconditions.checkNotNull(function);
        return new C185W(it, function);
    }

    public C212691185e(Collection<F> collection, Function<? super F, ? extends T> function) {
        Preconditions.checkNotNull(collection);
        this.a = collection;
        Preconditions.checkNotNull(function);
        this.b = function;
    }
}
