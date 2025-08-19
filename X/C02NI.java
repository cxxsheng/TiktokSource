package X;

import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.02NI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NI<K, V> {
    public final LinkedHashMap<K, V> LIZ = new LinkedHashMap<>(0, 0.75f, true);
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final synchronized Set<K> LIZ() {
        return this.LIZ.keySet();
    }

    public final synchronized String toString() {
        int i;
        int i2 = this.LIZJ;
        int i3 = this.LIZLLL + i2;
        if (i3 != 0) {
            i = (i2 * 100) / i3;
        } else {
            i = 0;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", 30, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Object obj) {
        Object obj2 = C459880Htv.LJI;
        if (obj != null) {
            synchronized (this) {
                this.LIZIZ++;
                if (this.LIZ.put(obj, obj2) != null) {
                    this.LIZIZ--;
                }
            }
            LIZJ(30);
            return;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(X.C02NI.class.getName());
        r1.append(".sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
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
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L65
            if (r0 < 0) goto L49
            java.util.LinkedHashMap<K, V> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L65
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L11
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L49
        L11:
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L65
            if (r0 > r4) goto L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            goto L46
        L17:
            java.util.LinkedHashMap<K, V> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L65
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L65
            r0 = 0
        L22:
            boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r1 == 0) goto L2f
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L65
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L65
            goto L22
        L2f:
            if (r0 != 0) goto L32
            goto L47
        L32:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L65
            r0.getValue()     // Catch: java.lang.Throwable -> L65
            java.util.LinkedHashMap<K, V> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L65
            r0.remove(r1)     // Catch: java.lang.Throwable -> L65
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L65
            int r0 = r0 + (-1)
            r3.LIZIZ = r0     // Catch: java.lang.Throwable -> L65
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            goto L0
        L46:
            return
        L47:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            return
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L65
            java.lang.Class<X.02NI> r0 = X.C02NI.class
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
        throw new UnsupportedOperationException("Method not decompiled: X.C02NI.LIZJ(int):void");
    }
}
