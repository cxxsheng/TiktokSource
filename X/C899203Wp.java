package X;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.03Wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C899203Wp<K, V> implements Map<K, V>, KMutableMap {
    public final int a;
    public final Map<K, V> b;
    public final Comparator<K> c;
    public final PriorityQueue<K> d;
    public final ConcurrentHashMap<K, Long> e;
    public final Lock f;

    @Override // java.util.Map
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.b.containsValue(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.b.putAll(from);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return this.b.entrySet();
    }

    @Override // java.util.Map
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return this.b.values();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        try {
            ((ReentrantLock) this.f).lock();
            return CollectionsKt___CollectionsJvmKt.toSortedSet(this.d, this.c);
        } finally {
            ((ReentrantLock) this.f).unlock();
        }
    }

    public final boolean LIZ() {
        if (this.b.size() <= this.a) {
            return true;
        }
        while (this.b.size() > this.a) {
            K kPeek = this.d.peek();
            if (kPeek == null) {
                return false;
            }
            this.e.remove(kPeek);
            this.d.remove(kPeek);
            this.b.remove(kPeek);
        }
        return true;
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            ((ReentrantLock) this.f).lock();
            return this.b.get(obj);
        } finally {
            ((ReentrantLock) this.f).unlock();
        }
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            ((ReentrantLock) this.f).lock();
            this.e.remove(obj);
            this.d.remove(obj);
            return this.b.remove(obj);
        } finally {
            ((ReentrantLock) this.f).unlock();
        }
    }

    @Override // java.util.Map
    public final V put(K k, V v) {
        if (k == null) {
            return null;
        }
        try {
            ((ReentrantLock) this.f).lock();
            if (this.b.size() >= this.a && !this.b.containsKey(k) && !LIZ()) {
                return null;
            }
            V vPut = this.b.put(k, v);
            this.e.put(k, Long.valueOf(System.currentTimeMillis()));
            while (this.d.contains(k)) {
                this.d.remove(k);
            }
            this.d.add(k);
            LIZ();
            return vPut;
        } finally {
            ((ReentrantLock) this.f).unlock();
        }
    }

    public C899203Wp(int i, Map map, C03TJ comparator) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.a = i;
        this.b = map;
        this.c = comparator;
        this.d = new PriorityQueue<>(i, comparator);
        this.e = new ConcurrentHashMap<>(i);
        this.f = new ReentrantLock();
    }
}
