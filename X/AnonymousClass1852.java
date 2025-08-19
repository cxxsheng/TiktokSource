package X;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Set;

/* renamed from: X.1852, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class AnonymousClass1852<E> extends AnonymousClass1857<E> implements Set<E> {
    @Override // X.AnonymousClass1857, X.AnonymousClass1856
    public abstract Set<E> delegate();

    public int standardHashCode() {
        return AnonymousClass1851.LIZIZ(this);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return AnonymousClass1851.LIZ(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj != this && !delegate().equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // X.AnonymousClass1857
    public boolean standardRemoveAll(Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        return AnonymousClass1851.LIZLLL(this, collection);
    }
}
