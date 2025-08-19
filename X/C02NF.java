package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* renamed from: X.02NF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NF<K, V> {
    public final C02NG LIZ = new C02NG();
    public final HashMap<K, V> LIZIZ;
    public final LinkedHashSet<K> LIZJ;
    public int LIZLLL;
    public final int LJ;
    public int LJFF;
    public int LJI;

    public final int LIZLLL() {
        int i;
        synchronized (this.LIZ) {
            i = this.LIZLLL;
        }
        return i;
    }

    public final String toString() {
        int i;
        String strRelease;
        synchronized (this.LIZ) {
            int i2 = this.LJFF;
            int i3 = this.LJI + i2;
            if (i3 != 0) {
                i = (i2 * 100) / i3;
            } else {
                i = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LruCache[maxSize=");
            sb.append(this.LJ);
            sb.append(",hits=");
            sb.append(this.LJFF);
            sb.append(",misses=");
            sb.append(this.LJI);
            sb.append(",hitRate=");
            sb.append(i);
            sb.append("%]");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public final V LIZJ(K k) {
        V vRemove;
        k.getClass();
        synchronized (this.LIZ) {
            vRemove = this.LIZIZ.remove(k);
            this.LIZJ.remove(k);
            if (vRemove != null) {
                this.LIZLLL = LIZLLL() - 1;
            }
        }
        return vRemove;
    }

    public C02NF(int i) {
        if (i > 0) {
            this.LJ = i;
            this.LIZIZ = new HashMap<>(0, 0.75f);
            this.LIZJ = new LinkedHashSet<>();
            return;
        }
        "maxSize <= 0".toString();
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final V LIZ(K k) {
        synchronized (this.LIZ) {
            V v = this.LIZIZ.get(k);
            if (v != null) {
                this.LIZJ.remove(k);
                this.LIZJ.add(k);
                this.LJFF++;
                return v;
            }
            this.LJI++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        throw new java.lang.IllegalStateException("map/keySet size inconsistency");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r5) {
        /*
            r4 = this;
        L0:
            X.02NG r2 = r4.LIZ
            monitor-enter(r2)
            int r0 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L81
            if (r0 < 0) goto L79
            java.util.HashMap<K, V> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L81
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L17
            int r0 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L81
            if (r0 != 0) goto L79
        L17:
            java.util.HashMap<K, V> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L81
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L81
            java.util.LinkedHashSet<K> r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L81
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r1 != r0) goto L79
            int r0 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L81
            if (r0 <= r5) goto L62
            java.util.HashMap<K, V> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L81
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r0 != 0) goto L62
            java.util.LinkedHashSet<K> r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L81
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r0)     // Catch: java.lang.Throwable -> L81
            java.util.HashMap<K, V> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L81
            java.lang.Object r1 = r0.get(r3)     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L71
            java.util.HashMap<K, V> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L81
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)     // Catch: java.lang.Throwable -> L81
            r0.remove(r3)     // Catch: java.lang.Throwable -> L81
            java.util.LinkedHashSet<K> r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L81
            java.util.Collection r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r0)     // Catch: java.lang.Throwable -> L81
            r0.remove(r3)     // Catch: java.lang.Throwable -> L81
            int r0 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L81
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> L81
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L81
            int r0 = r0 + (-1)
            r4.LIZLLL = r0     // Catch: java.lang.Throwable -> L81
            goto L64
        L62:
            r3 = 0
            r1 = r3
        L64:
            monitor-exit(r2)
            if (r3 != 0) goto L6a
            if (r1 != 0) goto L6a
            return
        L6a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L0
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "inconsistent state"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L81
            throw r1     // Catch: java.lang.Throwable -> L81
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "map/keySet size inconsistency"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L81
            throw r1     // Catch: java.lang.Throwable -> L81
        L81:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02NF.LJ(int):void");
    }

    public final V LIZIZ(K k, V v) {
        V vPut;
        if (k != null && v != null) {
            synchronized (this.LIZ) {
                this.LIZLLL = LIZLLL() + 1;
                vPut = this.LIZIZ.put(k, v);
                if (vPut != null) {
                    this.LIZLLL = LIZLLL() - 1;
                }
                if (this.LIZJ.contains(k)) {
                    this.LIZJ.remove(k);
                }
                this.LIZJ.add(k);
            }
            LJ(this.LJ);
            return vPut;
        }
        throw null;
    }
}
