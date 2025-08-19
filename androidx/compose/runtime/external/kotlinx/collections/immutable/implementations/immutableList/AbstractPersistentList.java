package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import X.C181A;
import X.InterfaceC394220FQz;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.ALambdaS897S0100000_13;

/* loaded from: classes39.dex */
public abstract class AbstractPersistentList<E> extends AbstractList<E> implements InterfaceC394220FQz<E> {
    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List, X.InterfaceC394220FQz
    public InterfaceC394220FQz<E> addAll(Collection<? extends E> collection) {
        PersistentVectorBuilder persistentVectorBuilderBuilder = builder();
        persistentVectorBuilderBuilder.addAll(collection);
        return persistentVectorBuilderBuilder.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> remove(E e) {
        int iIndexOf = indexOf(e);
        if (iIndexOf != -1) {
            return LIZJ(iIndexOf);
        }
        return this;
    }

    @Override // java.util.Collection, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> removeAll(Collection<? extends E> collection) {
        return LJFF(new ALambdaS897S0100000_13(collection, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection<? extends Object> collection) {
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        return new C181A(this, i, i2);
    }
}
