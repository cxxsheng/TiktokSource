package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.1ILX, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILX<K, V> implements C0FRD, Map<K, V>, KMutableMap {
    public C1ILY a;
    public final C1ILU b;
    public final C1ILW c;
    public final C1ILV d;

    @Override // X.C0FRD
    public final /* synthetic */ C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        return null;
    }

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.a;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return this.b;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return this.c;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return this.d;
    }

    public final C1ILY<K, V> LIZ() {
        C1ILY c1ily = this.a;
        Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (C1ILY) SnapshotKt.LJIIZILJ(c1ily, this);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return LIZ().LIZJ.isEmpty();
    }

    @Override // java.util.Map
    public final int size() {
        return LIZ().LIZJ.size();
    }

    public C1ILX() {
        C181T c181t = C181T.c;
        Intrinsics.checkNotNull(c181t, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        this.a = new C1ILY(c181t);
        this.b = new C1ILU(this);
        this.c = new AnonymousClass1829<K, V, K>(this) { // from class: X.1ILW
            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public final Iterator iterator() {
                C1ILX<K, V> c1ilx = this.a;
                return new C1ILP(c1ilx, c1ilx.LIZ().LIZJ.entrySet().iterator());
            }

            {
                super(this);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean add(Object obj) {
                C0FRI.LIZ();
                throw null;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean addAll(Collection collection) {
                C0FRI.LIZ();
                throw null;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.a.containsKey(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean remove(Object obj) {
                if (this.a.remove(obj) != null) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean removeAll(Collection<? extends Object> collection) {
                Iterator<T> it = collection.iterator();
                while (true) {
                    boolean z = false;
                    while (it.hasNext()) {
                        if (this.a.remove(it.next()) != null || z) {
                            z = true;
                        }
                    }
                    return z;
                }
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean containsAll(Collection<? extends Object> collection) {
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        if (!this.a.containsKey(it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean retainAll(Collection<? extends Object> collection) {
                InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
                int i;
                boolean z;
                C0FR4 c0fr4LJFF;
                Set set = CollectionsKt___CollectionsKt.toSet(collection);
                C1ILX<K, V> c1ilx = this.a;
                boolean z2 = false;
                do {
                    synchronized (C0FRI.LIZ) {
                        C1ILY c1ily = c1ilx.a;
                        Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
                        interfaceC212591181i = c1ily2.LIZJ;
                        i = c1ily2.LIZLLL;
                    }
                    Intrinsics.checkNotNull(interfaceC212591181i);
                    C181W<K, ? extends V> c181wBuilder = interfaceC212591181i.builder();
                    Object it = c1ilx.b.iterator();
                    while (true) {
                        z = true;
                        if (!((C1ILS) it).hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) ((C1ILR) it).next();
                        if (!set.contains(entry.getKey())) {
                            c181wBuilder.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                    InterfaceC212591181i<K, ? extends V> interfaceC212591181iBuild = c181wBuilder.build();
                    if (Intrinsics.areEqual(interfaceC212591181iBuild, interfaceC212591181i)) {
                        break;
                    }
                    C1ILY c1ily3 = c1ilx.a;
                    Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    synchronized (SnapshotKt.LIZJ) {
                        c0fr4LJFF = SnapshotKt.LJFF();
                        C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, c1ilx, c0fr4LJFF);
                        synchronized (C0FRI.LIZ) {
                            int i2 = c1ily4.LIZLLL;
                            if (i2 == i) {
                                c1ily4.LIZJ = interfaceC212591181iBuild;
                                c1ily4.LIZLLL = i2 + 1;
                            } else {
                                z = false;
                            }
                        }
                    }
                    SnapshotKt.LJIIJ(c0fr4LJFF, c1ilx);
                } while (!z);
                return z2;
            }
        };
        this.d = new AnonymousClass1829<K, V, V>(this) { // from class: X.1ILV
            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public final Iterator iterator() {
                C1ILX<K, V> c1ilx = this.a;
                return new C1ILQ(c1ilx, c1ilx.LIZ().LIZJ.entrySet().iterator());
            }

            {
                super(this);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean add(Object obj) {
                C0FRI.LIZ();
                throw null;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean addAll(Collection collection) {
                C0FRI.LIZ();
                throw null;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.a.containsValue(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean containsAll(Collection<? extends Object> collection) {
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        if (!this.a.containsValue(it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean remove(Object obj) {
                Object next;
                C1ILX<K, V> c1ilx = this.a;
                Object it = c1ilx.b.iterator();
                while (true) {
                    if (((C1ILS) it).hasNext()) {
                        next = ((C1ILR) it).next();
                        if (Intrinsics.areEqual(((Map.Entry) next).getValue(), obj)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    c1ilx.remove(entry.getKey());
                    return true;
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean removeAll(Collection<? extends Object> collection) {
                InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
                int i;
                boolean z;
                C0FR4 c0fr4LJFF;
                Set set = CollectionsKt___CollectionsKt.toSet(collection);
                C1ILX<K, V> c1ilx = this.a;
                boolean z2 = false;
                do {
                    synchronized (C0FRI.LIZ) {
                        C1ILY c1ily = c1ilx.a;
                        Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
                        interfaceC212591181i = c1ily2.LIZJ;
                        i = c1ily2.LIZLLL;
                    }
                    Intrinsics.checkNotNull(interfaceC212591181i);
                    C181W<K, ? extends V> c181wBuilder = interfaceC212591181i.builder();
                    Object it = c1ilx.b.iterator();
                    while (true) {
                        z = true;
                        if (!((C1ILS) it).hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) ((C1ILR) it).next();
                        if (set.contains(entry.getValue())) {
                            c181wBuilder.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                    InterfaceC212591181i<K, ? extends V> interfaceC212591181iBuild = c181wBuilder.build();
                    if (Intrinsics.areEqual(interfaceC212591181iBuild, interfaceC212591181i)) {
                        break;
                    }
                    C1ILY c1ily3 = c1ilx.a;
                    Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    synchronized (SnapshotKt.LIZJ) {
                        c0fr4LJFF = SnapshotKt.LJFF();
                        C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, c1ilx, c0fr4LJFF);
                        synchronized (C0FRI.LIZ) {
                            int i2 = c1ily4.LIZLLL;
                            if (i2 == i) {
                                c1ily4.LIZJ = interfaceC212591181iBuild;
                                c1ily4.LIZLLL = i2 + 1;
                            } else {
                                z = false;
                            }
                        }
                    }
                    SnapshotKt.LJIIJ(c0fr4LJFF, c1ilx);
                } while (!z);
                return z2;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean retainAll(Collection<? extends Object> collection) {
                InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
                int i;
                boolean z;
                C0FR4 c0fr4LJFF;
                Set set = CollectionsKt___CollectionsKt.toSet(collection);
                C1ILX<K, V> c1ilx = this.a;
                boolean z2 = false;
                do {
                    synchronized (C0FRI.LIZ) {
                        C1ILY c1ily = c1ilx.a;
                        Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
                        interfaceC212591181i = c1ily2.LIZJ;
                        i = c1ily2.LIZLLL;
                    }
                    Intrinsics.checkNotNull(interfaceC212591181i);
                    C181W<K, ? extends V> c181wBuilder = interfaceC212591181i.builder();
                    Object it = c1ilx.b.iterator();
                    while (true) {
                        z = true;
                        if (!((C1ILS) it).hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) ((C1ILR) it).next();
                        if (!set.contains(entry.getValue())) {
                            c181wBuilder.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                    InterfaceC212591181i<K, ? extends V> interfaceC212591181iBuild = c181wBuilder.build();
                    if (Intrinsics.areEqual(interfaceC212591181iBuild, interfaceC212591181i)) {
                        break;
                    }
                    C1ILY c1ily3 = c1ilx.a;
                    Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    synchronized (SnapshotKt.LIZJ) {
                        c0fr4LJFF = SnapshotKt.LJFF();
                        C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, c1ilx, c0fr4LJFF);
                        synchronized (C0FRI.LIZ) {
                            int i2 = c1ily4.LIZLLL;
                            if (i2 == i) {
                                c1ily4.LIZJ = interfaceC212591181iBuild;
                                c1ily4.LIZLLL = i2 + 1;
                            } else {
                                z = false;
                            }
                        }
                    }
                    SnapshotKt.LJIIJ(c0fr4LJFF, c1ilx);
                } while (!z);
                return z2;
            }
        };
    }

    @Override // java.util.Map
    public final void clear() {
        C0FR4 c0fr4LJFF;
        C1ILY c1ily = this.a;
        Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
        C181T c181t = C181T.c;
        Intrinsics.checkNotNull(c181t, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        if (c181t != c1ily2.LIZJ) {
            C1ILY c1ily3 = this.a;
            Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, this, c0fr4LJFF);
                synchronized (C0FRI.LIZ) {
                    c1ily4.LIZJ = c181t;
                    c1ily4.LIZLLL++;
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        }
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.a = (C1ILY) c0fr2;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return LIZ().LIZJ.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return LIZ().LIZJ.containsValue(obj);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return LIZ().LIZJ.get(obj);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
        int i;
        C0FR4 c0fr4LJFF;
        boolean z;
        do {
            Object obj = C0FRI.LIZ;
            synchronized (obj) {
                C1ILY c1ily = this.a;
                Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
                interfaceC212591181i = c1ily2.LIZJ;
                i = c1ily2.LIZLLL;
            }
            Intrinsics.checkNotNull(interfaceC212591181i);
            C181W<K, ? extends V> c181wBuilder = interfaceC212591181i.builder();
            c181wBuilder.putAll(map);
            InterfaceC212591181i<K, ? extends V> interfaceC212591181iBuild = c181wBuilder.build();
            if (!Intrinsics.areEqual(interfaceC212591181iBuild, interfaceC212591181i)) {
                C1ILY c1ily3 = this.a;
                Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                synchronized (SnapshotKt.LIZJ) {
                    c0fr4LJFF = SnapshotKt.LJFF();
                    C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, this, c0fr4LJFF);
                    synchronized (obj) {
                        int i2 = c1ily4.LIZLLL;
                        if (i2 == i) {
                            c1ily4.LIZJ = interfaceC212591181iBuild;
                            c1ily4.LIZLLL = i2 + 1;
                            z = true;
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

    @Override // java.util.Map
    public final V remove(Object obj) {
        InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
        int i;
        V vRemove;
        C0FR4 c0fr4LJFF;
        boolean z;
        do {
            Object obj2 = C0FRI.LIZ;
            synchronized (obj2) {
                C1ILY c1ily = this.a;
                Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
                interfaceC212591181i = c1ily2.LIZJ;
                i = c1ily2.LIZLLL;
            }
            Intrinsics.checkNotNull(interfaceC212591181i);
            C181W<K, ? extends V> c181wBuilder = interfaceC212591181i.builder();
            vRemove = c181wBuilder.remove(obj);
            InterfaceC212591181i<K, ? extends V> interfaceC212591181iBuild = c181wBuilder.build();
            if (Intrinsics.areEqual(interfaceC212591181iBuild, interfaceC212591181i)) {
                break;
            }
            C1ILY c1ily3 = this.a;
            Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, this, c0fr4LJFF);
                synchronized (obj2) {
                    int i2 = c1ily4.LIZLLL;
                    if (i2 == i) {
                        c1ily4.LIZJ = interfaceC212591181iBuild;
                        c1ily4.LIZLLL = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return vRemove;
    }

    @Override // java.util.Map
    public final V put(K k, V v) {
        InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
        int i;
        V vPut;
        C0FR4 c0fr4LJFF;
        boolean z;
        do {
            Object obj = C0FRI.LIZ;
            synchronized (obj) {
                C1ILY c1ily = this.a;
                Intrinsics.checkNotNull(c1ily, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1ILY c1ily2 = (C1ILY) SnapshotKt.LJ(c1ily);
                interfaceC212591181i = c1ily2.LIZJ;
                i = c1ily2.LIZLLL;
            }
            Intrinsics.checkNotNull(interfaceC212591181i);
            C181W<K, ? extends V> c181wBuilder = interfaceC212591181i.builder();
            vPut = c181wBuilder.put(k, v);
            InterfaceC212591181i<K, ? extends V> interfaceC212591181iBuild = c181wBuilder.build();
            if (Intrinsics.areEqual(interfaceC212591181iBuild, interfaceC212591181i)) {
                break;
            }
            C1ILY c1ily3 = this.a;
            Intrinsics.checkNotNull(c1ily3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                C1ILY c1ily4 = (C1ILY) SnapshotKt.LJIJJLI(c1ily3, this, c0fr4LJFF);
                synchronized (obj) {
                    int i2 = c1ily4.LIZLLL;
                    if (i2 == i) {
                        c1ily4.LIZJ = interfaceC212591181iBuild;
                        c1ily4.LIZLLL = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        } while (!z);
        return vPut;
    }
}
