package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: X.02N7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02N7<K, V> {
    public final LinkedHashMap<K, V> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final int LJ;
    public final Function2<K, V, Boolean> LJFF;
    public final Function2<K, V, Unit> LJI;

    public final synchronized String toString() {
        int i;
        StringBuilder sb;
        int i2 = this.LIZJ;
        int i3 = this.LIZLLL + i2;
        if (i3 != 0) {
            i = (i2 * 100) / i3;
        } else {
            i = 0;
        }
        sb = StringBuilderCache.get();
        sb.append("LruCache[maxSize=");
        sb.append(this.LJ);
        sb.append(",hits=");
        sb.append(this.LIZJ);
        sb.append(",misses=");
        sb.append(this.LIZLLL);
        sb.append(",hitRate=");
        sb.append(i);
        sb.append("%%]");
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start trimming, entry count: ");
        sb.append(this.LIZ.size());
        sb.append('.');
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        Iterator<Map.Entry<K, V>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (this.LJFF.invoke(next.getKey(), next.getValue()).booleanValue()) {
                it.remove();
                this.LJI.invoke(next.getKey(), next.getValue());
                int i = this.LIZIZ;
                next.getKey();
                next.getValue();
                this.LIZIZ = i - 1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Entry removed: ");
                sb2.append(next.getKey());
                sb2.append('.');
                C617602Mh.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LIZIZ(Object obj) {
        new Ref.ObjectRef();
        synchronized (this) {
            if (this.LIZ.remove(obj) != null) {
                this.LIZIZ--;
            }
        }
    }

    public final V LIZ(K k) {
        new Ref.ObjectRef();
        synchronized (this) {
            V v = this.LIZ.get(k);
            if (v != null) {
                this.LIZJ++;
                return v;
            }
            this.LIZLLL++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(X.C02N7.class.getName());
        r1.append(".sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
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
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L68
            if (r0 < 0) goto L4c
            java.util.LinkedHashMap<K, V> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L11
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L4c
        L11:
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L68
            if (r0 > r4) goto L16
            goto L48
        L16:
            java.util.LinkedHashMap<K, V> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L68
            java.util.Set r1 = r0.entrySet()     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = "map.entries"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r1)     // Catch: java.lang.Throwable -> L68
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L4a
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L68
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L68
            java.util.LinkedHashMap<K, V> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L68
            if (r2 != 0) goto L38
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L68
        L38:
            r0.remove(r2)     // Catch: java.lang.Throwable -> L68
            int r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L68
            if (r1 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L68
        L42:
            int r0 = r0 + (-1)
            r3.LIZIZ = r0     // Catch: java.lang.Throwable -> L68
            monitor-exit(r3)
            goto L0
        L48:
            monitor-exit(r3)
            return
        L4a:
            monitor-exit(r3)
            return
        L4c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L68
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L68
            java.lang.Class<X.02N7> r0 = X.C02N7.class
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L68
            r1.append(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = ".sizeOf() is reporting inconsistent results!"
            r1.append(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L68
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L68
            throw r2     // Catch: java.lang.Throwable -> L68
        L68:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02N7.LJ(int):void");
    }

    public final void LIZJ(K k, V v) {
        new Ref.ObjectRef();
        synchronized (this) {
            this.LIZIZ++;
            if (this.LIZ.put(k, v) != null) {
                this.LIZIZ--;
            }
        }
        LJ(this.LJ);
    }

    public C02N7(Function2 function2, int i, Function2 function22) {
        this.LJ = i;
        this.LJFF = function2;
        this.LJI = function22;
        if (i > 0) {
            this.LIZ = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
