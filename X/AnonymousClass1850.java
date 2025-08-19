package X;

import com.google.common.base.Preconditions;
import java.util.AbstractSet;
import java.util.Collection;

/* renamed from: X.1850, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class AnonymousClass1850<E> extends AbstractSet<E> {
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        return AnonymousClass1851.LIZLLL(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        return super.retainAll(collection);
    }
}
