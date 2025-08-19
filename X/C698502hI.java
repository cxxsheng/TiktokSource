package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: X.02hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C698502hI<K, V> {
    public int createCount;
    public int evictionCount;
    public int hitCount;
    public final LinkedHashMap<K, V> map;
    public int maxSize;
    public int missCount;
    public int putCount;
    public int size;

    public int LJIIIZ(Object obj) {
        return 1;
    }

    public final synchronized int LIZIZ() {
        return this.evictionCount;
    }

    public final synchronized int LIZLLL() {
        return this.hitCount;
    }

    public final synchronized int LJ() {
        return this.missCount;
    }

    public final synchronized int LJI() {
        return this.putCount;
    }

    public final synchronized int LJIIIIZZ() {
        return this.size;
    }

    public final synchronized int LIZ() {
        return this.map.size();
    }

    public final synchronized String toString() {
        int i;
        int i2 = this.hitCount;
        int i3 = this.missCount + i2;
        if (i3 != 0) {
            i = (i2 * 100) / i3;
        } else {
            i = 0;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.maxSize), Integer.valueOf(this.hitCount), Integer.valueOf(this.missCount), Integer.valueOf(i));
    }

    public C698502hI(int i) {
        if (i > 0) {
            this.maxSize = i;
            this.map = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final V LIZJ(K k) {
        synchronized (this) {
            V v = this.map.get(k);
            if (v != null) {
                this.hitCount++;
                return v;
            }
            this.missCount++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(getClass().getName());
        r1.append(".sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        throw new java.lang.IllegalStateException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.size     // Catch: java.lang.Throwable -> L6b
            if (r0 < 0) goto L4d
            java.util.LinkedHashMap<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L6b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L11
            int r0 = r4.size     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L4d
        L11:
            int r0 = r4.size     // Catch: java.lang.Throwable -> L6b
            if (r0 <= r5) goto L4b
            java.util.LinkedHashMap<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L6b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L4b
            java.util.LinkedHashMap<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L6b
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L6b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L6b
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r3 = r0.getKey()     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> L6b
            java.util.LinkedHashMap<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L6b
            r0.remove(r3)     // Catch: java.lang.Throwable -> L6b
            int r1 = r4.size     // Catch: java.lang.Throwable -> L6b
            int r0 = r4.LJII(r3, r2)     // Catch: java.lang.Throwable -> L6b
            int r1 = r1 - r0
            r4.size = r1     // Catch: java.lang.Throwable -> L6b
            int r0 = r4.evictionCount     // Catch: java.lang.Throwable -> L6b
            int r0 = r0 + 1
            r4.evictionCount = r0     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            goto L0
        L4b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            return
        L4d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L6b
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L6b
            r1.append(r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = ".sizeOf() is reporting inconsistent results!"
            r1.append(r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6b
            throw r2     // Catch: java.lang.Throwable -> L6b
        L6b:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C698502hI.LJIIJ(int):void");
    }

    public final void LJFF(Object obj, C1597080rYN c1597080rYN) {
        synchronized (this) {
            this.putCount++;
            this.size += LJII(obj, c1597080rYN);
            V vPut = this.map.put(obj, c1597080rYN);
            if (vPut != null) {
                this.size -= LJII(obj, vPut);
            }
        }
        LJIIJ(this.maxSize);
    }

    public final int LJII(K k, V v) {
        int iLJIIIZ = LJIIIZ(v);
        if (iLJIIIZ >= 0) {
            return iLJIIIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Negative size: ");
        sb.append(k);
        sb.append("=");
        sb.append(v);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
