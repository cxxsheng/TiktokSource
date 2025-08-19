package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0zBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890650zBs<K, V> {
    public final InterfaceC1890710zBy<V> LIZ;
    public final LinkedHashMap<K, V> LIZIZ = new LinkedHashMap<>();
    public int LIZJ = 0;

    public synchronized int getSizeInBytes() {
        return this.LIZJ;
    }

    public synchronized int getCount() {
        return this.LIZIZ.size();
    }

    public synchronized ArrayList<V> clear() {
        ArrayList<V> arrayList;
        arrayList = new ArrayList<>((Collection<? extends V>) this.LIZIZ.values());
        this.LIZIZ.clear();
        this.LIZJ = 0;
        return arrayList;
    }

    public synchronized K getFirstKey() {
        K next;
        if (!this.LIZIZ.isEmpty()) {
            next = this.LIZIZ.keySet().iterator().next();
        } else {
            next = null;
        }
        return next;
    }

    public C1890650zBs(InterfaceC1890710zBy<V> interfaceC1890710zBy) {
        this.LIZ = interfaceC1890710zBy;
    }

    public synchronized boolean contains(K k) {
        return this.LIZIZ.containsKey(k);
    }

    public synchronized V get(K k) {
        return this.LIZIZ.get(k);
    }

    public synchronized V remove(K k) {
        V vRemove;
        int sizeInBytes;
        vRemove = this.LIZIZ.remove(k);
        int i = this.LIZJ;
        if (vRemove == null) {
            sizeInBytes = 0;
        } else {
            sizeInBytes = this.LIZ.getSizeInBytes(vRemove);
        }
        this.LIZJ = i - sizeInBytes;
        return vRemove;
    }

    public synchronized ArrayList<Map.Entry<K, V>> getMatchingEntries(InterfaceC1885200z35<K> interfaceC1885200z35) {
        ArrayList<Map.Entry<K, V>> arrayList;
        arrayList = new ArrayList<>(this.LIZIZ.entrySet().size());
        for (Map.Entry<K, V> entry : this.LIZIZ.entrySet()) {
            if (interfaceC1885200z35 == null || interfaceC1885200z35.apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    public synchronized ArrayList<V> removeAll(InterfaceC1885200z35<K> interfaceC1885200z35) {
        ArrayList<V> arrayList;
        int sizeInBytes;
        arrayList = new ArrayList<>();
        Iterator<Map.Entry<K, V>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (interfaceC1885200z35 == null || interfaceC1885200z35.apply(next.getKey())) {
                arrayList.add(next.getValue());
                int i = this.LIZJ;
                V value = next.getValue();
                if (value == null) {
                    sizeInBytes = 0;
                } else {
                    sizeInBytes = this.LIZ.getSizeInBytes(value);
                }
                this.LIZJ = i - sizeInBytes;
                it.remove();
            }
        }
        return arrayList;
    }

    public synchronized V put(K k, V v) {
        V vRemove;
        int sizeInBytes;
        vRemove = this.LIZIZ.remove(k);
        int i = this.LIZJ;
        int sizeInBytes2 = 0;
        if (vRemove == null) {
            sizeInBytes = 0;
        } else {
            sizeInBytes = this.LIZ.getSizeInBytes(vRemove);
        }
        this.LIZJ = i - sizeInBytes;
        this.LIZIZ.put(k, v);
        int i2 = this.LIZJ;
        if (v != null) {
            sizeInBytes2 = this.LIZ.getSizeInBytes(v);
        }
        this.LIZJ = i2 + sizeInBytes2;
        return vRemove;
    }
}
