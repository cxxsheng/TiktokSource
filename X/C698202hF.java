package X;

import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: X.02hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C698202hF<K, V> {
    public int createCount;
    public int evictionCount;
    public int hitCount;
    public int missCount;
    public int putCount;
    public int size;
    public int maxSize = 31;
    public final LinkedHashMap<K, V> map = new LinkedHashMap<>(0, 0.75f, true);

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

    public final V LIZ(K k) {
        if (k != null) {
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
        throw new NullPointerException("key == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(X.C698202hF.class.getName());
        r1.append(".sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        throw new java.lang.IllegalStateException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.size     // Catch: java.lang.Throwable -> L65
            if (r0 < 0) goto L49
            java.util.LinkedHashMap<K, V> r0 = r3.map     // Catch: java.lang.Throwable -> L65
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L11
            int r0 = r3.size     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L49
        L11:
            int r0 = r3.size     // Catch: java.lang.Throwable -> L65
            if (r0 <= r4) goto L47
            java.util.LinkedHashMap<K, V> r0 = r3.map     // Catch: java.lang.Throwable -> L65
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L47
            java.util.LinkedHashMap<K, V> r0 = r3.map     // Catch: java.lang.Throwable -> L65
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L65
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L65
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L65
            r0.getValue()     // Catch: java.lang.Throwable -> L65
            java.util.LinkedHashMap<K, V> r0 = r3.map     // Catch: java.lang.Throwable -> L65
            r0.remove(r1)     // Catch: java.lang.Throwable -> L65
            int r0 = r3.size     // Catch: java.lang.Throwable -> L65
            int r0 = r0 + (-1)
            r3.size = r0     // Catch: java.lang.Throwable -> L65
            int r0 = r3.evictionCount     // Catch: java.lang.Throwable -> L65
            int r0 = r0 + 1
            r3.evictionCount = r0     // Catch: java.lang.Throwable -> L65
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            goto L0
        L47:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            return
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L65
            java.lang.Class<X.02hF> r0 = X.C698202hF.class
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L65
            r1.append(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = ".sizeOf() is reporting inconsistent results!"
            r1.append(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L65
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L65
            throw r2     // Catch: java.lang.Throwable -> L65
        L65:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C698202hF.LIZJ(int):void");
    }

    public final void LIZIZ(Object obj, C1051220dLx c1051220dLx) {
        synchronized (this) {
            this.putCount++;
            this.size++;
            if (this.map.put(obj, c1051220dLx) != null) {
                this.size--;
            }
        }
        LIZJ(this.maxSize);
    }
}
