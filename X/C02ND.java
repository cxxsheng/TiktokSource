package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ND, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ND<K, V> {
    public final int LIZ;
    public final Function2<K, V, Boolean> LIZIZ;
    public final Function2<K, V, Unit> LIZJ;
    public final LinkedHashMap<K, V> LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    public final synchronized void LIZLLL() {
        Iterator<Map.Entry<K, V>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (this.LIZIZ.invoke(next.getKey(), next.getValue()).booleanValue()) {
                it.remove();
                this.LIZJ.invoke(next.getKey(), next.getValue());
                int i = this.LJ;
                next.getKey();
                next.getValue();
                this.LJ = i - 1;
            }
        }
    }

    public final synchronized String toString() {
        int i;
        StringBuilder sb;
        int i2 = this.LJFF;
        int i3 = this.LJI + i2;
        if (i3 != 0) {
            i = (i2 * 100) / i3;
        } else {
            i = 0;
        }
        sb = StringBuilderCache.get();
        sb.append("LruCache[maxSize=");
        sb.append(this.LIZ);
        sb.append(",hits=");
        sb.append(this.LJFF);
        sb.append(",misses=");
        sb.append(this.LJI);
        sb.append(",hitRate=");
        sb.append(i);
        sb.append("%%]");
        return StringBuilderCache.release(sb);
    }

    public final V LIZ(K k) {
        synchronized (this) {
            V v = this.LIZLLL.get(k);
            if (v != null) {
                this.LJFF++;
                return v;
            }
            this.LJI++;
            return null;
        }
    }

    public final V LIZJ(K k) {
        V vRemove;
        synchronized (this) {
            vRemove = this.LIZLLL.remove(k);
            if (vRemove != null) {
                this.LJ--;
            }
        }
        return vRemove;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(X.C02ND.class.getName());
        r1.append(".sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        throw new java.lang.IllegalStateException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.LJ     // Catch: java.lang.Throwable -> L65
            if (r0 < 0) goto L49
            java.util.LinkedHashMap<K, V> r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L65
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L11
            int r0 = r3.LJ     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L49
        L11:
            int r0 = r3.LJ     // Catch: java.lang.Throwable -> L65
            if (r0 > r4) goto L16
            goto L45
        L16:
            java.util.LinkedHashMap<K, V> r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L65
            java.util.Set r1 = r0.entrySet()     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "map.entries"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r1)     // Catch: java.lang.Throwable -> L65
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L2a
            goto L47
        L2a:
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L65
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L65
            java.util.LinkedHashMap<K, V> r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L65
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> L65
            r0.remove(r2)     // Catch: java.lang.Throwable -> L65
            int r0 = r3.LJ     // Catch: java.lang.Throwable -> L65
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L65
            int r0 = r0 + (-1)
            r3.LJ = r0     // Catch: java.lang.Throwable -> L65
            monitor-exit(r3)
            goto L0
        L45:
            monitor-exit(r3)
            return
        L47:
            monitor-exit(r3)
            return
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L65
            java.lang.Class<X.02ND> r0 = X.C02ND.class
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L65
            r1.append(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = ".sizeOf() is reporting inconsistent results!"
            r1.append(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L65
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L65
            throw r2     // Catch: java.lang.Throwable -> L65
        L65:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02ND.LJ(int):void");
    }

    public final void LIZIZ(Object obj, Object obj2) {
        synchronized (this) {
            this.LJ++;
            if (this.LIZLLL.put(obj, obj2) != null) {
                this.LJ--;
            }
        }
        LJ(this.LIZ);
    }

    public C02ND(Function2 expireRule, Function2 onValueTrimmed) {
        Intrinsics.checkNotNullParameter(expireRule, "expireRule");
        Intrinsics.checkNotNullParameter(onValueTrimmed, "onValueTrimmed");
        this.LIZ = 4;
        this.LIZIZ = expireRule;
        this.LIZJ = onValueTrimmed;
        this.LIZLLL = new LinkedHashMap<>(0, 0.75f, true);
    }
}
