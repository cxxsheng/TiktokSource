package X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import defpackage.ECShopBackgroundModuleV2;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.185c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212689185c<E> extends AbstractCollection<E> {
    public final Collection<E> a;
    public final Predicate<? super E> b;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it = this.a.iterator();
        Predicate<? super E> predicate = this.b;
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(predicate);
        return new C212724186l(it, predicate);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator<E> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.b.apply(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        Iterators.LIZ(arrayList, it);
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        Collection<E> collection = this.a;
        Predicate<? super E> predicate = this.b;
        Iterator<E> it = collection.iterator();
        Preconditions.checkNotNull(predicate, "predicate");
        boolean z = false;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (predicate.apply(it.next())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            z = true;
        }
        return true ^ z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        Collection<E> collection = this.a;
        Predicate<? super E> predicate = this.b;
        if ((collection instanceof RandomAccess) && (collection instanceof List)) {
            List list = (List) collection;
            Preconditions.checkNotNull(predicate);
            Predicate<? super E> predicate2 = predicate;
            int i = 0;
            int i2 = 0;
            while (i < list.size()) {
                ECShopBackgroundModuleV2 eCShopBackgroundModuleV2 = (Object) list.get(i);
                if (!predicate2.apply(eCShopBackgroundModuleV2)) {
                    if (i > i2) {
                        try {
                            list.set(i2, eCShopBackgroundModuleV2);
                        } catch (IllegalArgumentException unused) {
                            C212688185b.LIZ(list, predicate2, i2, i);
                            return;
                        } catch (UnsupportedOperationException unused2) {
                            C212688185b.LIZ(list, predicate2, i2, i);
                            return;
                        }
                    }
                    i2++;
                }
                i++;
            }
            list.subList(i2, list.size()).clear();
            return;
        }
        Iterator<E> it = collection.iterator();
        Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                it.remove();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e) {
        Preconditions.checkArgument(this.b.apply(e));
        return this.a.add(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            Preconditions.checkArgument(this.b.apply(it.next()));
        }
        return this.a.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        Collection<E> collection = this.a;
        Preconditions.checkNotNull(collection);
        try {
            if (collection.contains(obj)) {
                return this.b.apply(obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        if (contains(obj) && this.a.remove(obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        Iterator<E> it = this.a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.b.apply(next) && collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        Iterator<E> it = this.a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.b.apply(next) && !collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        Iterators.LIZ(arrayList, it);
        return (T[]) arrayList.toArray(tArr);
    }

    public C212689185c(Collection<E> collection, Predicate<? super E> predicate) {
        this.a = collection;
        this.b = predicate;
    }
}
