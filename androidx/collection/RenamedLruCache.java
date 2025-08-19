package androidx.collection;

import androidx.collection.internal.Lock;
import androidx.collection.internal.LruHashMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class RenamedLruCache<K, V> {
    public int createCount;
    public int evictionCount;
    public int hitCount;
    public final Lock lock;
    public final LruHashMap<K, V> map;
    public int maxSize;
    public int missCount;
    public int putCount;
    public int size;

    public V create(K key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public void entryRemoved(boolean z, K key, V oldValue, V v) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public int sizeOf(K key, V value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 1;
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int createCount() {
        int i;
        synchronized (this.lock) {
            i = this.createCount;
        }
        return i;
    }

    public final int evictionCount() {
        int i;
        synchronized (this.lock) {
            i = this.evictionCount;
        }
        return i;
    }

    public final int hitCount() {
        int i;
        synchronized (this.lock) {
            i = this.hitCount;
        }
        return i;
    }

    public final int maxSize() {
        int i;
        synchronized (this.lock) {
            i = this.maxSize;
        }
        return i;
    }

    public final int missCount() {
        int i;
        synchronized (this.lock) {
            i = this.missCount;
        }
        return i;
    }

    public final int putCount() {
        int i;
        synchronized (this.lock) {
            i = this.putCount;
        }
        return i;
    }

    public final int size() {
        int i;
        synchronized (this.lock) {
            i = this.size;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<K, V> snapshot() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.lock) {
            Iterator<T> it = this.map.getEntries().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public String toString() {
        int i;
        String strRelease;
        synchronized (this.lock) {
            int i2 = this.hitCount;
            int i3 = this.missCount + i2;
            if (i3 != 0) {
                i = (i2 * 100) / i3;
            } else {
                i = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LruCache[maxSize=");
            sb.append(this.maxSize);
            sb.append(",hits=");
            sb.append(this.hitCount);
            sb.append(",misses=");
            sb.append(this.missCount);
            sb.append(",hitRate=");
            sb.append(i);
            sb.append("%]");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public void resize(int i) {
        if (i > 0) {
            synchronized (this.lock) {
                this.maxSize = i;
            }
            trimToSize(i);
            return;
        }
        "maxSize <= 0".toString();
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public RenamedLruCache(int i) {
        this.maxSize = i;
        if (i > 0) {
            this.map = new LruHashMap<>(0, 0.75f);
            this.lock = new Lock();
        } else {
            "maxSize <= 0".toString();
            throw new IllegalArgumentException("maxSize <= 0");
        }
    }

    public final V remove(K key) {
        V vRemove;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            vRemove = this.map.remove(key);
            if (vRemove != null) {
                this.size -= safeSizeOf(key, vRemove);
            }
        }
        if (vRemove != null) {
            entryRemoved(false, key, vRemove, null);
        }
        return vRemove;
    }

    public final V get(K key) {
        V v;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            V v2 = this.map.get(key);
            if (v2 != null) {
                this.hitCount++;
                return v2;
            }
            this.missCount++;
            V vCreate = create(key);
            if (vCreate == null) {
                return null;
            }
            synchronized (this.lock) {
                this.createCount++;
                v = (V) this.map.put(key, vCreate);
                if (v != null) {
                    this.map.put(key, v);
                } else {
                    this.size += safeSizeOf(key, vCreate);
                }
            }
            if (v != null) {
                entryRemoved(false, key, vCreate, v);
                return v;
            }
            trimToSize(this.maxSize);
            return vCreate;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        "LruCache.sizeOf() is reporting inconsistent results!".toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void trimToSize(int r7) {
        /*
            r6 = this;
        L0:
            androidx.collection.internal.Lock r4 = r6.lock
            monitor-enter(r4)
            int r0 = r6.size     // Catch: java.lang.Throwable -> L60
            r5 = 1
            if (r0 < 0) goto L55
            androidx.collection.internal.LruHashMap<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L60
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r0 == 0) goto L14
            int r0 = r6.size     // Catch: java.lang.Throwable -> L60
            if (r0 != 0) goto L55
        L14:
            int r0 = r6.size     // Catch: java.lang.Throwable -> L60
            if (r0 <= r7) goto L53
            androidx.collection.internal.LruHashMap<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L60
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r0 != 0) goto L53
            androidx.collection.internal.LruHashMap<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L60
            java.util.Set r0 = r0.getEntries()     // Catch: java.lang.Throwable -> L60
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L60
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L60
            if (r0 != 0) goto L2f
            goto L51
        L2f:
            java.lang.Object r3 = r0.getKey()     // Catch: java.lang.Throwable -> L60
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> L60
            androidx.collection.internal.LruHashMap<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L60
            r0.remove(r3)     // Catch: java.lang.Throwable -> L60
            int r1 = r6.size     // Catch: java.lang.Throwable -> L60
            int r0 = r6.safeSizeOf(r3, r2)     // Catch: java.lang.Throwable -> L60
            int r1 = r1 - r0
            r6.size = r1     // Catch: java.lang.Throwable -> L60
            int r0 = r6.evictionCount     // Catch: java.lang.Throwable -> L60
            int r0 = r0 + 1
            r6.evictionCount = r0     // Catch: java.lang.Throwable -> L60
            monitor-exit(r4)
            r0 = 0
            r6.entryRemoved(r5, r3, r2, r0)
            goto L0
        L51:
            monitor-exit(r4)
            return
        L53:
            monitor-exit(r4)
            return
        L55:
            java.lang.String r1 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L60
            r1.toString()     // Catch: java.lang.Throwable -> L60
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L60:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.RenamedLruCache.trimToSize(int):void");
    }

    private final int safeSizeOf(K k, V v) {
        int iSizeOf = sizeOf(k, v);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Negative size: ");
        sb.append(k);
        sb.append('=');
        sb.append(v);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final V put(K key, V value) {
        V vPut;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.lock) {
            this.putCount++;
            this.size += safeSizeOf(key, value);
            vPut = this.map.put(key, value);
            if (vPut != null) {
                this.size -= safeSizeOf(key, vPut);
            }
        }
        if (vPut != null) {
            entryRemoved(false, key, vPut, value);
        }
        trimToSize(this.maxSize);
        return vPut;
    }
}
