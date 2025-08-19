package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.FixSizeThreadSafeLinkedHashMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.03ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C994703ny<K> implements Set<K>, KMappedMarker {
    public final FixSizeThreadSafeLinkedHashMap<K, Object> a;
    public final ReentrantLock b;
    public final int c;

    @Override // java.util.Set, java.util.Collection
    public final boolean add(K k) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends K> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.c;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<K> iterator() {
        return this.a.keySet().iterator();
    }

    public C994703ny() {
        FixSizeThreadSafeLinkedHashMap<K, Object> fixSizeThreadSafeLinkedHashMap = new FixSizeThreadSafeLinkedHashMap<>(5, 0.75f, false);
        this.a = fixSizeThreadSafeLinkedHashMap;
        this.b = new ReentrantLock();
        this.c = fixSizeThreadSafeLinkedHashMap.keySet().size();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        this.b.lock();
        try {
            return this.a.keySet().contains(obj);
        } finally {
            this.b.unlock();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.b.lock();
        try {
            return this.a.keySet().containsAll(elements);
        } finally {
            this.b.unlock();
        }
    }
}
