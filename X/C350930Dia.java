package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350930Dia<K, V> implements InterfaceC350910DiY<Pair<? extends K, ? extends V>> {
    public final WeakReference<ITracePoint<Pair<K, V>>> LIZ;

    public C350930Dia(ITracePoint<Pair<K, V>> point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.LIZ = new WeakReference<>(point);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c0, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c1, code lost:
    
        r1 = X.C350950Dic.LIZ;
        r0 = r1.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c9, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cb, code lost:
    
        r0 = new java.util.concurrent.atomic.AtomicBoolean(false);
        r1.put(r4, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d3, code lost:
    
        r0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d6, code lost:
    
        throw r2;
     */
    @Override // X.InterfaceC350910DiY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC350920DiZ<kotlin.Pair<K, V>> r9) {
        /*
            r8 = this;
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.bytedance.jedi.model.cache.PointcutKt.cast, com.bytedance.jedi.model.traceable.ITraceable<kotlin.Pair<K of com.bytedance.jedi.model.cache.PointcutKt.cast, V of com.bytedance.jedi.model.cache.PointcutKt.cast?>>?>"
            java.lang.String r0 = "traceable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.ref.WeakReference<com.bytedance.jedi.model.traceable.ITracePoint<kotlin.Pair<K, V>>> r0 = r8.LIZ
            java.lang.Object r4 = r0.get()
            com.bytedance.jedi.model.traceable.ITracePoint r4 = (com.bytedance.jedi.model.traceable.ITracePoint) r4
            if (r4 == 0) goto Lea
            X.C350970Die.onEvent(r9, r4)
        L14:
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.concurrent.atomic.AtomicBoolean> r5 = X.C350950Dic.LIZ
            java.lang.Object r1 = r5.get(r4)
            java.util.concurrent.atomic.AtomicBoolean r1 = (java.util.concurrent.atomic.AtomicBoolean) r1
            r3 = 0
            if (r1 != 0) goto L27
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>(r3)
            r5.put(r4, r1)
        L27:
            r0 = 1
            boolean r0 = r1.compareAndSet(r3, r0)
            if (r0 == 0) goto L14
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.Map<?, X.0DiZ<?>>> r7 = X.C350940Dib.LIZ     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r7.get(r4)     // Catch: java.lang.Throwable -> Lc0
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L40
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lc0
            r0.<init>()     // Catch: java.lang.Throwable -> Lc0
            r7.put(r4, r0)     // Catch: java.lang.Throwable -> Lc0
        L40:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r6)     // Catch: java.lang.Throwable -> Lc0
            java.util.Map r1 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r9.LJ()     // Catch: java.lang.Throwable -> Lc0
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Throwable -> Lc0
            r1.put(r0, r9)     // Catch: java.lang.Throwable -> Lc0
            boolean r0 = r4 instanceof com.bytedance.jedi.model.cache.ICache     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L94
            r2 = r4
            com.bytedance.jedi.model.cache.ICache r2 = (com.bytedance.jedi.model.cache.ICache) r2     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r9.LJ()     // Catch: java.lang.Throwable -> Lc0
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r1 = r0.getFirst()     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r9.LJ()     // Catch: java.lang.Throwable -> Lc0
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Throwable -> Lc0
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> Lc0
        L72:
            java.lang.Object r0 = r7.get(r4)     // Catch: java.lang.Throwable -> Lc0
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto Ld7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r6)     // Catch: java.lang.Throwable -> Lc0
            java.util.Map r1 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)     // Catch: java.lang.Throwable -> Lc0
            if (r1 == 0) goto Ld7
            java.lang.Object r0 = r9.LJ()     // Catch: java.lang.Throwable -> Lc0
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r1.remove(r0)     // Catch: java.lang.Throwable -> Lc0
            X.0DiZ r0 = (X.InterfaceC350920DiZ) r0     // Catch: java.lang.Throwable -> Lc0
            goto Ld7
        L94:
            boolean r0 = r4 instanceof X.InterfaceC350960Did     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto Lb5
            r2 = r4
            X.0Did r2 = (X.InterfaceC350960Did) r2     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r9.LJ()     // Catch: java.lang.Throwable -> Lc0
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r1 = r0.getFirst()     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r9.LJ()     // Catch: java.lang.Throwable -> Lc0
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Throwable -> Lc0
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lc0
            r2.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> Lc0
            goto L72
        Lb5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = "TraceableObserver should be ICache or IListCache"
            r0.toString()     // Catch: java.lang.Throwable -> Lc0
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lc0
            throw r1     // Catch: java.lang.Throwable -> Lc0
        Lc0:
            r2 = move-exception
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.concurrent.atomic.AtomicBoolean> r1 = X.C350950Dic.LIZ
            java.lang.Object r0 = r1.get(r4)
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            if (r0 != 0) goto Ld3
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r3)
            r1.put(r4, r0)
        Ld3:
            r0.set(r3)
            throw r2
        Ld7:
            java.lang.Object r0 = r5.get(r4)
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            if (r0 != 0) goto Le7
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r3)
            r5.put(r4, r0)
        Le7:
            r0.set(r3)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C350930Dia.LIZIZ(X.0DiZ):void");
    }
}
