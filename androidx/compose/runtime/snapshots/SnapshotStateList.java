package androidx.compose.runtime.snapshots;

import X.C0FR1;
import X.C0FR2;
import X.C0FR4;
import X.C0FRD;
import X.C181B;
import X.C392860FLt;
import X.C392870FLu;
import X.C394210FQy;
import X.InterfaceC394220FQz;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0101000_6;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* loaded from: classes54.dex */
public final class SnapshotStateList<T> implements C0FRD, List<T>, RandomAccess, KMutableList {
    public C0FR1 a = new C0FR1(C181B.b);

    @Override // X.C0FRD
    public final /* synthetic */ C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        return null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.a;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return new C392860FLt(this, 0);
    }

    public final C0FR1<T> LIZ() {
        C0FR1 c0fr1 = this.a;
        Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (C0FR1) SnapshotKt.LJIIZILJ(c0fr1, this);
    }

    public final int LIZLLL() {
        C0FR1 c0fr1 = this.a;
        Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((C0FR1) SnapshotKt.LJ(c0fr1)).LJ;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return LIZ().LIZJ.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return LIZ().LIZJ.size();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        C0FR4 c0fr4LJFF;
        C0FR1 c0fr1 = this.a;
        Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (SnapshotKt.LIZJ) {
            c0fr4LJFF = SnapshotKt.LJFF();
            C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJIJJLI(c0fr1, this, c0fr4LJFF);
            synchronized (C392870FLu.LIZ) {
                c0fr12.LIZJ = C181B.b;
                c0fr12.LIZLLL++;
                c0fr12.LJ++;
            }
        }
        SnapshotKt.LJIIJ(c0fr4LJFF, this);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        c0fr2.LIZIZ = this.a;
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.a = (C0FR1) c0fr2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return LIZ().LIZJ.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        return LIZ().LIZJ.containsAll(collection);
    }

    @Override // java.util.List
    public final T get(int i) {
        return LIZ().LIZJ.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return LIZ().LIZJ.indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return LIZ().LIZJ.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new C392860FLt(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        return LJ(new ALambdaS892S0100000_8((Collection) collection, 53));
    }

    public final boolean LJ(Function1<? super List<T>, Boolean> function1) {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        Boolean boolInvoke;
        C0FR4 c0fr4LJFF;
        boolean z;
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            PersistentVectorBuilder persistentVectorBuilderBuilder = interfaceC394220FQz.builder();
            boolInvoke = function1.invoke(persistentVectorBuilderBuilder);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzLIZ = persistentVectorBuilderBuilder.LIZ();
            if (Intrinsics.areEqual(interfaceC394220FQzLIZ, interfaceC394220FQz)) {
                break;
            }
            C0FR1 c0fr13 = this.a;
            Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                synchronized (obj) {
                    int i2 = c0fr14.LIZLLL;
                    if (i2 == i) {
                        c0fr14.LIZJ = interfaceC394220FQzLIZ;
                        c0fr14.LIZLLL = i2 + 1;
                        z = true;
                        c0fr14.LJ++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return boolInvoke.booleanValue();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t2) {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        boolean z;
        C0FR4 c0fr4LJFF;
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzAdd = interfaceC394220FQz.add((InterfaceC394220FQz<? extends T>) t2);
            z = false;
            if (Intrinsics.areEqual(interfaceC394220FQzAdd, interfaceC394220FQz)) {
                return false;
            }
            C0FR1 c0fr13 = this.a;
            Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                synchronized (obj) {
                    int i2 = c0fr14.LIZLLL;
                    if (i2 == i) {
                        c0fr14.LIZJ = interfaceC394220FQzAdd;
                        c0fr14.LJ++;
                        c0fr14.LIZLLL = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        boolean z;
        C0FR4 c0fr4LJFF;
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzAddAll = interfaceC394220FQz.addAll((Collection<? extends Object>) collection);
            z = false;
            if (Intrinsics.areEqual(interfaceC394220FQzAddAll, interfaceC394220FQz)) {
                return false;
            }
            C0FR1 c0fr13 = this.a;
            Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                synchronized (obj) {
                    int i2 = c0fr14.LIZLLL;
                    if (i2 == i) {
                        c0fr14.LIZJ = interfaceC394220FQzAddAll;
                        c0fr14.LJ++;
                        c0fr14.LIZLLL = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        boolean z;
        C0FR4 c0fr4LJFF;
        do {
            Object obj2 = C392870FLu.LIZ;
            synchronized (obj2) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzRemove = interfaceC394220FQz.remove((InterfaceC394220FQz<? extends T>) obj);
            z = false;
            if (Intrinsics.areEqual(interfaceC394220FQzRemove, interfaceC394220FQz)) {
                return false;
            }
            C0FR1 c0fr13 = this.a;
            Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                synchronized (obj2) {
                    int i2 = c0fr14.LIZLLL;
                    if (i2 == i) {
                        c0fr14.LIZJ = interfaceC394220FQzRemove;
                        c0fr14.LJ++;
                        c0fr14.LIZLLL = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        int i;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        boolean z;
        C0FR4 c0fr4LJFF;
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzRemoveAll = interfaceC394220FQz.removeAll((Collection<? extends Object>) collection);
            z = false;
            if (Intrinsics.areEqual(interfaceC394220FQzRemoveAll, interfaceC394220FQz)) {
                return false;
            }
            C0FR1 c0fr13 = this.a;
            Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                synchronized (obj) {
                    int i2 = c0fr14.LIZLLL;
                    if (i2 == i) {
                        c0fr14.LIZJ = interfaceC394220FQzRemoveAll;
                        c0fr14.LJ++;
                        c0fr14.LIZLLL = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List
    public final T remove(int i) {
        int i2;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        C0FR4 c0fr4LJFF;
        boolean z;
        T t2 = get(i);
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i2 = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzLIZJ = interfaceC394220FQz.LIZJ(i);
            if (!Intrinsics.areEqual(interfaceC394220FQzLIZJ, interfaceC394220FQz)) {
                C0FR1 c0fr13 = this.a;
                Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (SnapshotKt.LIZJ) {
                    c0fr4LJFF = SnapshotKt.LJFF();
                    C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                    synchronized (obj) {
                        int i3 = c0fr14.LIZLLL;
                        if (i3 == i2) {
                            c0fr14.LIZJ = interfaceC394220FQzLIZJ;
                            z = true;
                            c0fr14.LJ++;
                            c0fr14.LIZLLL = i3 + 1;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.LJIIJ(c0fr4LJFF, this);
            } else {
                return t2;
            }
        } while (!z);
        return t2;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        return LJ(new ALambdaS111S0101000_6(i, (int) collection, 0));
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= size()) {
            return new C394210FQy(this, i, i2);
        }
        "fromIndex or toIndex are out of bounds".toString();
        throw new IllegalArgumentException("fromIndex or toIndex are out of bounds");
    }

    @Override // java.util.List
    public final T set(int i, T t2) {
        int i2;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        C0FR4 c0fr4LJFF;
        boolean z;
        T t3 = get(i);
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i2 = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQz2 = interfaceC394220FQz.set(i, (int) t2);
            if (!Intrinsics.areEqual(interfaceC394220FQz2, interfaceC394220FQz)) {
                C0FR1 c0fr13 = this.a;
                Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (SnapshotKt.LIZJ) {
                    c0fr4LJFF = SnapshotKt.LJFF();
                    C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                    synchronized (obj) {
                        int i3 = c0fr14.LIZLLL;
                        if (i3 == i2) {
                            c0fr14.LIZJ = interfaceC394220FQz2;
                            c0fr14.LIZLLL = i3 + 1;
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.LJIIJ(c0fr4LJFF, this);
            } else {
                return t3;
            }
        } while (!z);
        return t3;
    }

    @Override // java.util.List
    public final void add(int i, T t2) {
        int i2;
        InterfaceC394220FQz<? extends T> interfaceC394220FQz;
        C0FR4 c0fr4LJFF;
        boolean z;
        do {
            Object obj = C392870FLu.LIZ;
            synchronized (obj) {
                C0FR1 c0fr1 = this.a;
                Intrinsics.checkNotNull(c0fr1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C0FR1 c0fr12 = (C0FR1) SnapshotKt.LJ(c0fr1);
                i2 = c0fr12.LIZLLL;
                interfaceC394220FQz = c0fr12.LIZJ;
            }
            Intrinsics.checkNotNull(interfaceC394220FQz);
            InterfaceC394220FQz<? extends T> interfaceC394220FQzAdd = interfaceC394220FQz.add(i, (int) t2);
            if (!Intrinsics.areEqual(interfaceC394220FQzAdd, interfaceC394220FQz)) {
                C0FR1 c0fr13 = this.a;
                Intrinsics.checkNotNull(c0fr13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (SnapshotKt.LIZJ) {
                    c0fr4LJFF = SnapshotKt.LJFF();
                    C0FR1 c0fr14 = (C0FR1) SnapshotKt.LJIJJLI(c0fr13, this, c0fr4LJFF);
                    synchronized (obj) {
                        int i3 = c0fr14.LIZLLL;
                        if (i3 == i2) {
                            c0fr14.LIZJ = interfaceC394220FQzAdd;
                            z = true;
                            c0fr14.LJ++;
                            c0fr14.LIZLLL = i3 + 1;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.LJIIJ(c0fr4LJFF, this);
            } else {
                return;
            }
        } while (!z);
    }
}
