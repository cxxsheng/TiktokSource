package X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394210FQy<T> implements List<T>, KMutableList {
    public final SnapshotStateList<T> a;
    public final int b;
    public int c;
    public int d;

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.d;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.d == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return listIterator(0);
    }

    public final void LIZ() {
        if (this.a.LIZLLL() == this.c) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        C0FR4 c0fr4LJFF;
        boolean z;
        if (this.d > 0) {
            LIZ();
            SnapshotStateList<T> snapshotStateList = this.a;
            int i2 = this.b;
            int i3 = this.d + i2;
            snapshotStateList.getClass();
            do {
                Object obj = C392870FLu.LIZ;
                synchronized (obj) {
                    C0FR1 c0fr1 = snapshotStateList.a;
                    Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                    i = c0fr12.LIZLLL;
                    interfaceC394220FQz = c0fr12.LIZJ;
                }
                Intrinsics.checkNotNull(interfaceC394220FQz);
                PersistentVectorBuilder persistentVectorBuilderBuilder = interfaceC394220FQz.builder();
                persistentVectorBuilderBuilder.subList(i2, i3).clear();
                InterfaceC394220FQz<? extends T> interfaceC394220FQzLIZ = persistentVectorBuilderBuilder.LIZ();
                if (Intrinsics.areEqual(interfaceC394220FQzLIZ, interfaceC394220FQz)) {
                    break;
                }
                C0FR1 c0fr13 = snapshotStateList.a;
                Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (SnapshotKt.LIZJ) {
                    c0fr4LJFF = SnapshotKt.LJFF();
                    C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, snapshotStateList, c0fr4LJFF);
                    synchronized (obj) {
                        int i4 = c0fr14.LIZLLL;
                        if (i4 == i) {
                            c0fr14.LIZJ = interfaceC394220FQzLIZ;
                            c0fr14.LIZLLL = i4 + 1;
                            z = true;
                            c0fr14.LJ++;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.LJIIJ(c0fr4LJFF, snapshotStateList);
            } while (!z);
            this.d = 0;
            this.c = this.a.LIZLLL();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        return addAll(this.d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final T get(int i) {
        LIZ();
        C392870FLu.LIZ(i, this.d);
        return this.a.get(this.b + i);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        LIZ();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i - 1;
        return new C0FR0(intRef, this);
    }

    @Override // java.util.List
    public final T remove(int i) {
        LIZ();
        T tRemove = this.a.remove(this.b + i);
        this.d--;
        this.c = this.a.LIZLLL();
        return tRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        Iterator<? extends Object> it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t2) {
        LIZ();
        this.a.add(this.b + this.d, t2);
        this.d++;
        this.c = this.a.LIZLLL();
        return true;
    }

    @Override // java.util.List, java.util.Collection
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

    @Override // java.util.List
    public final int indexOf(Object obj) {
        LIZ();
        int i = this.b;
        Iterator<Integer> it = RangesKt___RangesKt.until(i, this.d + i).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (Intrinsics.areEqual(obj, this.a.get(iNextInt))) {
                return iNextInt - this.b;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        LIZ();
        int i = this.b + this.d;
        do {
            i--;
            if (i < this.b) {
                return -1;
            }
        } while (!Intrinsics.areEqual(obj, this.a.get(i)));
        return i - this.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        C0FR4 c0fr4LJFF;
        boolean z;
        LIZ();
        SnapshotStateList<T> snapshotStateList = this.a;
        int i2 = this.b;
        int i3 = this.d + i2;
        int size = snapshotStateList.size();
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = snapshotStateList.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            PersistentVectorBuilder persistentVectorBuilderBuilder = interfaceC394220FQz.builder();
            persistentVectorBuilderBuilder.subList(i2, i3).retainAll(collection);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzLIZ = persistentVectorBuilderBuilder.LIZ();
            if (Intrinsics.areEqual(interfaceC394220FQzLIZ, interfaceC394220FQz)) {
                break;
            }
            C0FR1 c0fr13 = snapshotStateList.a;
            Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, snapshotStateList, c0fr4LJFF);
                synchronized (obj) {
                    int i4 = c0fr14.LIZLLL;
                    if (i4 == i) {
                        c0fr14.LIZJ = interfaceC394220FQzLIZ;
                        c0fr14.LIZLLL = i4 + 1;
                        c0fr14.LJ++;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, snapshotStateList);
        } while (!z);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.c = this.a.LIZLLL();
            this.d -= size2;
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final void add(int i, T t2) {
        LIZ();
        this.a.add(this.b + i, t2);
        this.d++;
        this.c = this.a.LIZLLL();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        LIZ();
        boolean zAddAll = this.a.addAll(i + this.b, collection);
        if (zAddAll) {
            this.d += collection.size();
            this.c = this.a.LIZLLL();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final T set(int i, T t2) {
        C392870FLu.LIZ(i, this.d);
        LIZ();
        T t3 = this.a.set(i + this.b, t2);
        this.c = this.a.LIZLLL();
        return t3;
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= this.d) {
            LIZ();
            SnapshotStateList<T> snapshotStateList = this.a;
            int i3 = this.b;
            return new C394210FQy(snapshotStateList, i + i3, i2 + i3);
        }
        "fromIndex or toIndex are out of bounds".toString();
        throw new IllegalArgumentException("fromIndex or toIndex are out of bounds");
    }

    public C394210FQy(SnapshotStateList<T> snapshotStateList, int i, int i2) {
        this.a = snapshotStateList;
        this.b = i;
        this.c = snapshotStateList.LIZLLL();
        this.d = i2 - i;
    }
}
