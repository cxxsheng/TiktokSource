package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1ILU, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILU<K, V> extends AnonymousClass1829<K, V, Map.Entry<K, V>> {
    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        C1ILX<K, V> c1ilx = this.a;
        return new C1ILR(c1ilx, c1ilx.LIZ().LIZJ.entrySet().iterator());
    }

    public C1ILU(C1ILX<K, V> c1ilx) {
        super(c1ilx);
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
        if (!TypeIntrinsics.isMutableMapEntry(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Intrinsics.areEqual(this.a.get(entry.getKey()), entry.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        if (!TypeIntrinsics.isMutableMapEntry(obj) || this.a.remove(((Map.Entry) obj).getKey()) == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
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

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        Iterator<? extends Object> it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (this.a.remove(((Map.Entry) it.next()).getKey()) != null || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        InterfaceC212591181i<K, ? extends V> interfaceC212591181i;
        int i;
        boolean z;
        C0FR4 c0fr4LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10)), 16));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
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
            Object it2 = c1ilx.b.iterator();
            while (true) {
                z = true;
                if (!((C1ILS) it2).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((C1ILR) it2).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !Intrinsics.areEqual(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    c181wBuilder.remove(entry2.getKey());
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
}
