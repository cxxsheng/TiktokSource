package X;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Iterator;

/* renamed from: X.186g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212719186g<E> implements Iterable<E> {
    public final Optional<Iterable<E>> a;

    public AbstractC212719186g() {
        this.a = Optional.absent();
    }

    public final String toString() {
        Iterator<E> it = this.a.or((Optional<Iterable<E>>) this).iterator();
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static <E> AbstractC212719186g<E> LIZLLL(final Iterable<E> iterable) {
        if (iterable instanceof AbstractC212719186g) {
            return (AbstractC212719186g) iterable;
        }
        return new AbstractC212719186g<E>(iterable) { // from class: X.186j
            @Override // java.lang.Iterable
            public final Iterator<E> iterator() {
                return iterable.iterator();
            }
        };
    }

    public AbstractC212719186g(Iterable<E> iterable) {
        Preconditions.checkNotNull(iterable);
        this.a = Optional.fromNullable(this == iterable ? null : iterable);
    }

    public final AbstractC212719186g<E> LIZ(Predicate<? super E> predicate) {
        Iterable<E> iterableOr = this.a.or((Optional<Iterable<E>>) this);
        Preconditions.checkNotNull(iterableOr);
        Preconditions.checkNotNull(predicate);
        return LIZLLL(new C212720186h(iterableOr, predicate));
    }
}
