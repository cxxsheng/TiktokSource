package X;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMap;
import androidx.collection.ScatterSet;
import androidx.compose.runtime.ComposableSingletons$CompositionKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.InvalidationResult;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceLancet;
import com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceTask;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOU, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOU implements C0FQQ, InterfaceC391580FGv, C1IOY {
    public final AbstractC2386651IOe a;
    public final C1IP8<?> b;
    public final AtomicReference<Object> c;
    public final Object d;
    public final HashSet<InterfaceC2386311IMw> e;
    public final C1IOS f;
    public final C0FOL<C1IOV> g;
    public final HashSet<C1IOV> h;
    public final C0FOL<C0FOM<?>> i;
    public final C1IOX j;
    public final C1IOX k;
    public final C0FOL<C1IOV> l;

    /* renamed from: m, reason: collision with root package name */
    public C1ION<C1IOV, IdentityArraySet<Object>> f5036m;
    public boolean n;
    public C1IOU o;
    public int p;
    public final C1IOZ q;
    public final ComposerImpl r;
    public final CoroutineContext s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5037t;
    public Function2<? super C0F5S, ? super Integer, Unit> u;

    public C1IOU() {
        throw null;
    }

    @Override // X.C1IOY
    public final void LJIILL() {
        this.n = true;
    }

    @Override // X.InterfaceC391560FGt
    public final boolean isDisposed() {
        return this.f5037t;
    }

    @Override // X.C0FQQ
    public final boolean LJIILJJIL() {
        return this.r.LJJIIZI;
    }

    @Override // X.InterfaceC391560FGt
    public final boolean LIZLLL() {
        boolean z;
        synchronized (this.d) {
            if (this.f5036m.LIZJ <= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public final void LJIJI() {
        this.c.set(null);
        this.j.LIZ.LIZ();
        this.k.LIZ.LIZ();
        this.e.clear();
    }

    @Override // X.C0FQQ
    public final void invalidateAll() {
        C1IOV c1iov;
        synchronized (this.d) {
            for (Object obj : this.f.c) {
                if ((obj instanceof C1IOV) && (c1iov = (C1IOV) obj) != null) {
                    c1iov.invalidate();
                }
            }
        }
    }

    @Override // X.C0FQQ
    public final void LIZJ() {
        synchronized (this.d) {
            try {
                C1IOX c1iox = this.k;
                if (c1iox.LIZ.LIZIZ != 0) {
                    LJIL(c1iox);
                }
            } catch (Throwable th) {
                try {
                    if (true ^ this.e.isEmpty()) {
                        new C2386301IMv(this.e).LIZIZ();
                    }
                    throw th;
                } catch (Exception e) {
                    LJIJI();
                    throw e;
                }
            }
        }
    }

    @Override // X.C0FQQ
    public final void LJIIIIZZ() {
        synchronized (this.d) {
            try {
                LJIL(this.j);
                LJJIFFI();
            } catch (Throwable th) {
                try {
                    if (!this.e.isEmpty()) {
                        new C2386301IMv(this.e).LIZIZ();
                    }
                    throw th;
                } catch (Exception e) {
                    LJIJI();
                    throw e;
                }
            }
        }
    }

    @Override // X.C0FQQ
    public final void LJIIJJI() {
        synchronized (this.d) {
            try {
                this.r.LJIJJLI = null;
                if (!this.e.isEmpty()) {
                    new C2386301IMv(this.e).LIZIZ();
                }
            } catch (Throwable th) {
                try {
                    if (!this.e.isEmpty()) {
                        new C2386301IMv(this.e).LIZIZ();
                    }
                    throw th;
                } catch (Exception e) {
                    LJIJI();
                    throw e;
                }
            }
        }
    }

    @Override // X.C0FQQ
    public final boolean LIZIZ() {
        boolean zLJJL;
        long jNanoTime = System.nanoTime();
        synchronized (this.d) {
            LJJI();
            try {
                C1ION<C1IOV, IdentityArraySet<Object>> c1ion = this.f5036m;
                this.f5036m = new C1ION<>();
                try {
                    if (!this.q.LIZ) {
                        this.a.LJIIIIZZ();
                        Intrinsics.areEqual((Object) null, (Object) null);
                    }
                    zLJJL = this.r.LJJL(c1ion);
                    if (!zLJJL) {
                        LJJIFFI();
                    }
                } catch (Exception e) {
                    this.f5036m = c1ion;
                    throw e;
                }
            } finally {
            }
        }
        ByteKmpPerformanceTask byteKmpPerformanceTask = ByteKmpPerformanceLancet.enableRecomposeCost;
        if (byteKmpPerformanceTask != null && !byteKmpPerformanceTask.hasReport) {
            ByteKmpPerformanceLancet.enableRecomposeCost.onEventListener.onEvent(System.nanoTime() - jNanoTime);
            ByteKmpPerformanceLancet.enableRecomposeCost.hasReport = true;
        }
        return zLJJL;
    }

    public final void LJJI() {
        AtomicReference<Object> atomicReference = this.c;
        Object obj = C2386611IOa.LIZ;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (!Intrinsics.areEqual(andSet, obj)) {
                if (andSet instanceof Set) {
                    LJIJJLI((Set) andSet, true);
                    return;
                }
                if (andSet instanceof Object[]) {
                    for (Set<? extends Object> set : (Set[]) andSet) {
                        LJIJJLI(set, true);
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("corrupt pendingModifications drain: ");
                sb.append(this.c);
                C2386691IOi.LIZIZ(StringBuilderCache.release(sb));
                throw null;
            }
            C2386691IOi.LIZIZ("pending composition has not been applied");
            throw null;
        }
    }

    public final void LJJIFFI() {
        Object andSet = this.c.getAndSet(null);
        if (!Intrinsics.areEqual(andSet, C2386611IOa.LIZ)) {
            if (andSet instanceof Set) {
                LJIJJLI((Set) andSet, false);
                return;
            }
            if (andSet instanceof Object[]) {
                for (Set<? extends Object> set : (Set[]) andSet) {
                    LJIJJLI(set, false);
                }
                return;
            }
            if (andSet == null) {
                C2386691IOi.LIZIZ("calling recordModificationsOf and applyChanges concurrently is not supported");
                throw null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("corrupt pendingModifications drain: ");
            sb.append(this.c);
            C2386691IOi.LIZIZ(StringBuilderCache.release(sb));
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.LJJ():void");
    }

    @Override // X.InterfaceC391580FGv
    public final void deactivate() {
        boolean z;
        C0FQV c0fqv;
        Object objCom_bytedance_kmp_performance_LancetTrace_beginSection;
        try {
            if (this.f.b > 0) {
                z = true;
            } else {
                z = false;
                if (true ^ this.e.isEmpty()) {
                }
                this.g.LIZ.clear();
                this.i.LIZ.clear();
                C1ION<C1IOV, IdentityArraySet<Object>> c1ion = this.f5036m;
                c1ion.LIZJ = 0;
                ArraysKt___ArraysJvmKt.fill$default(c1ion.LIZ, (Object) null, 0, 0, 6, (Object) null);
                ArraysKt___ArraysJvmKt.fill$default(c1ion.LIZIZ, (Object) null, 0, 0, 6, (Object) null);
                this.j.LIZ.LIZ();
                ComposerImpl composerImpl = this.r;
                composerImpl.LJJIIZ.LIZ.clear();
                ((ArrayList) composerImpl.LJIJ).clear();
                composerImpl.LJFF.LIZ.LIZ();
                composerImpl.LJIJJLI = null;
                return;
            }
            C2386301IMv c2386301IMv = new C2386301IMv(this.e);
            if (z) {
                this.b.LJFF();
                C2386701IOj c2386701IOjLJ = this.f.LJ();
                try {
                    C2386691IOi.LIZJ(c2386701IOjLJ, c2386301IMv);
                    c2386701IOjLJ.LIZLLL();
                    this.b.LIZLLL();
                    c2386301IMv.LIZJ();
                } catch (Throwable th) {
                    c2386701IOjLJ.LIZLLL();
                    throw th;
                }
            }
            c2386301IMv.LIZIZ();
            GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_endSection(c0fqv, objCom_bytedance_kmp_performance_LancetTrace_beginSection);
            this.g.LIZ.clear();
            this.i.LIZ.clear();
            C1ION<C1IOV, IdentityArraySet<Object>> c1ion2 = this.f5036m;
            c1ion2.LIZJ = 0;
            ArraysKt___ArraysJvmKt.fill$default(c1ion2.LIZ, (Object) null, 0, 0, 6, (Object) null);
            ArraysKt___ArraysJvmKt.fill$default(c1ion2.LIZIZ, (Object) null, 0, 0, 6, (Object) null);
            this.j.LIZ.LIZ();
            ComposerImpl composerImpl2 = this.r;
            composerImpl2.LJJIIZ.LIZ.clear();
            ((ArrayList) composerImpl2.LJIJ).clear();
            composerImpl2.LJFF.LIZ.LIZ();
            composerImpl2.LJIJJLI = null;
            return;
        } catch (Throwable th2) {
            GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_endSection(C0FQV.LIZ, objCom_bytedance_kmp_performance_LancetTrace_beginSection);
            throw th2;
        }
        c0fqv = C0FQV.LIZ;
        objCom_bytedance_kmp_performance_LancetTrace_beginSection = GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_beginSection(c0fqv, "Compose:deactivate");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if ((!r5.e.isEmpty()) != false) goto L16;
     */
    @Override // X.InterfaceC391560FGt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispose() {
        /*
            r5 = this;
            java.lang.Object r3 = r5.d
            monitor-enter(r3)
            androidx.compose.runtime.ComposerImpl r2 = r5.r     // Catch: java.lang.Throwable -> Lac
            boolean r0 = r2.LJJIIZI     // Catch: java.lang.Throwable -> Lac
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto La1
            boolean r0 = r5.f5037t     // Catch: java.lang.Throwable -> Lac
            if (r0 != 0) goto L9a
            r5.f5037t = r1     // Catch: java.lang.Throwable -> Lac
            androidx.compose.runtime.internal.ComposableLambdaImpl r0 = androidx.compose.runtime.ComposableSingletons$CompositionKt.LIZIZ     // Catch: java.lang.Throwable -> Lac
            r5.u = r0     // Catch: java.lang.Throwable -> Lac
            X.1IOX r0 = r2.LJJIJLIJ     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L1d
            r5.LJIL(r0)     // Catch: java.lang.Throwable -> Lac
        L1d:
            X.1IOS r0 = r5.f     // Catch: java.lang.Throwable -> Lac
            int r0 = r0.b     // Catch: java.lang.Throwable -> Lac
            if (r0 <= 0) goto L25
            r1 = 1
            goto L30
        L25:
            r1 = 0
            java.util.HashSet<X.1IMw> r0 = r5.e     // Catch: java.lang.Throwable -> Lac
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lac
            r0 = r0 ^ 1
            if (r0 == 0) goto L60
        L30:
            X.1IMv r2 = new X.1IMv     // Catch: java.lang.Throwable -> Lac
            java.util.HashSet<X.1IMw> r0 = r5.e     // Catch: java.lang.Throwable -> Lac
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lac
            if (r1 == 0) goto L5d
            X.1IP8<?> r0 = r5.b     // Catch: java.lang.Throwable -> Lac
            r0.LJFF()     // Catch: java.lang.Throwable -> Lac
            X.1IOS r0 = r5.f     // Catch: java.lang.Throwable -> Lac
            X.1IOj r1 = r0.LJ()     // Catch: java.lang.Throwable -> Lac
            X.C2386691IOi.LJ(r1, r2)     // Catch: java.lang.Throwable -> L48
            goto L4d
        L48:
            r0 = move-exception
            r1.LIZLLL()     // Catch: java.lang.Throwable -> Lac
            throw r0     // Catch: java.lang.Throwable -> Lac
        L4d:
            r1.LIZLLL()     // Catch: java.lang.Throwable -> Lac
            X.1IP8<?> r0 = r5.b     // Catch: java.lang.Throwable -> Lac
            r0.clear()     // Catch: java.lang.Throwable -> Lac
            X.1IP8<?> r0 = r5.b     // Catch: java.lang.Throwable -> Lac
            r0.LIZLLL()     // Catch: java.lang.Throwable -> Lac
            r2.LIZJ()     // Catch: java.lang.Throwable -> Lac
        L5d:
            r2.LIZIZ()     // Catch: java.lang.Throwable -> Lac
        L60:
            androidx.compose.runtime.ComposerImpl r4 = r5.r     // Catch: java.lang.Throwable -> Lac
            r4.getClass()     // Catch: java.lang.Throwable -> Lac
            X.0FQV r1 = X.C0FQV.LIZ     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "Compose:Composer.dispose"
            java.lang.Object r2 = com.GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_beginSection(r1, r0)     // Catch: java.lang.Throwable -> Lac
            X.1IOe r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L93
            r0.LJIILLIIL(r4)     // Catch: java.lang.Throwable -> L93
            X.19nd<X.1IOV> r0 = r4.LJJIIZ     // Catch: java.lang.Throwable -> L93
            java.util.ArrayList<T> r0 = r0.LIZ     // Catch: java.lang.Throwable -> L93
            r0.clear()     // Catch: java.lang.Throwable -> L93
            java.util.List<X.1IPK> r0 = r4.LJIJ     // Catch: java.lang.Throwable -> L93
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L93
            r0.clear()     // Catch: java.lang.Throwable -> L93
            X.1IOX r0 = r4.LJFF     // Catch: java.lang.Throwable -> L93
            X.1IOo r0 = r0.LIZ     // Catch: java.lang.Throwable -> L93
            r0.LIZ()     // Catch: java.lang.Throwable -> L93
            r0 = 0
            r4.LJIJJLI = r0     // Catch: java.lang.Throwable -> L93
            X.1IP8<?> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L93
            r0.clear()     // Catch: java.lang.Throwable -> L93
            com.GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_endSection(r1, r2)     // Catch: java.lang.Throwable -> Lac
            goto L9a
        L93:
            r1 = move-exception
            X.0FQV r0 = X.C0FQV.LIZ     // Catch: java.lang.Throwable -> Lac
            com.GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_endSection(r0, r2)     // Catch: java.lang.Throwable -> Lac
            throw r1     // Catch: java.lang.Throwable -> Lac
        L9a:
            monitor-exit(r3)
            X.1IOe r0 = r5.a
            r0.LJIIZILJ(r5)
            return
        La1:
            java.lang.String r1 = "Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lac
            r1.toString()     // Catch: java.lang.Throwable -> Lac
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lac
            throw r0     // Catch: java.lang.Throwable -> Lac
        Lac:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.dispose():void");
    }

    @Override // X.InterfaceC391560FGt
    public final void LJ(Function2<? super C0F5S, ? super Integer, Unit> function2) {
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) function2;
        if (!this.f5037t) {
            this.u = composableLambdaImpl;
            this.a.LIZ(this, composableLambdaImpl);
        } else {
            "The composition is disposed".toString();
            throw new IllegalStateException("The composition is disposed");
        }
    }

    @Override // X.C0FQQ
    public final void LJII(Function0<Unit> function0) {
        ComposerImpl composerImpl = this.r;
        if (!composerImpl.LJJIIZI) {
            composerImpl.LJJIIZI = true;
            try {
                function0.invoke();
                return;
            } finally {
                composerImpl.LJJIIZI = false;
            }
        }
        "Preparing a composition while composing is not supported".toString();
        C2386691IOi.LIZIZ("Preparing a composition while composing is not supported");
        throw null;
    }

    @Override // X.C0FQQ
    public final void LJIJ(C2386631IOc c2386631IOc) {
        C2386301IMv c2386301IMv = new C2386301IMv(this.e);
        C2386701IOj c2386701IOjLJ = c2386631IOc.LIZ.LJ();
        try {
            C2386691IOi.LJ(c2386701IOjLJ, c2386301IMv);
            c2386701IOjLJ.LIZLLL();
            c2386301IMv.LIZJ();
        } catch (Throwable th) {
            c2386701IOjLJ.LIZLLL();
            throw th;
        }
    }

    @Override // X.C0FQQ
    public final boolean LJI(IdentityArraySet identityArraySet) {
        Object[] objArr = identityArraySet.b;
        int i = identityArraySet.a;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            if (this.g.LIZIZ(obj) || this.i.LIZIZ(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC391580FGv
    public final void LJIIZILJ(ComposableLambdaImpl composableLambdaImpl) {
        ComposerImpl composerImpl = this.r;
        composerImpl.LJJIFFI = 100;
        composerImpl.LJJI = true;
        if (!this.f5037t) {
            this.u = composableLambdaImpl;
            this.a.LIZ(this, composableLambdaImpl);
            ComposerImpl composerImpl2 = this.r;
            if (!composerImpl2.LJJIIZI && composerImpl2.LJJIFFI == 100) {
                composerImpl2.LJJIFFI = -1;
                composerImpl2.LJJI = false;
                return;
            } else {
                "Cannot disable reuse from root if it was caused by other groups".toString();
                throw new IllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
            }
        }
        "The composition is disposed".toString();
        throw new IllegalStateException("The composition is disposed");
    }

    @Override // X.C0FQQ
    public final void LJFF(ComposableLambdaImpl composableLambdaImpl) {
        try {
            synchronized (this.d) {
                LJJI();
                C1ION<C1IOV, IdentityArraySet<Object>> c1ion = this.f5036m;
                this.f5036m = new C1ION<>();
                try {
                    if (!this.q.LIZ) {
                        this.a.LJIIIIZZ();
                        Intrinsics.areEqual((Object) null, (Object) null);
                    }
                    ComposerImpl composerImpl = this.r;
                    if (composerImpl.LJFF.LIZIZ()) {
                        composerImpl.LJJJI(c1ion, composableLambdaImpl);
                    } else {
                        "Expected applyChanges() to have been called".toString();
                        C2386691IOi.LIZIZ("Expected applyChanges() to have been called");
                        throw null;
                    }
                } catch (Exception e) {
                    this.f5036m = c1ion;
                    throw e;
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // X.C0FQQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Object r16) {
        /*
            r15 = this;
            java.lang.Object r9 = r15.d
            monitor-enter(r9)
            r1 = r16
            r15.LJJIII(r1)     // Catch: java.lang.Throwable -> L63
            X.0FOL<X.0FOM<?>> r0 = r15.i     // Catch: java.lang.Throwable -> L63
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r0.LIZ     // Catch: java.lang.Throwable -> L63
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> L63
            if (r1 == 0) goto L61
            boolean r0 = r1 instanceof androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L5c
            androidx.collection.MutableScatterSet r1 = (androidx.collection.MutableScatterSet) r1     // Catch: java.lang.Throwable -> L63
            java.lang.Object[] r10 = r1.elements     // Catch: java.lang.Throwable -> L63
            long[] r8 = r1.metadata     // Catch: java.lang.Throwable -> L63
            int r0 = r8.length     // Catch: java.lang.Throwable -> L63
            int r7 = r0 + (-2)
            if (r7 < 0) goto L61
            r6 = 0
        L22:
            r3 = r8[r6]     // Catch: java.lang.Throwable -> L63
            long r0 = ~r3     // Catch: java.lang.Throwable -> L63
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r3
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r11
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 == 0) goto L57
            int r0 = r6 - r7
            int r0 = ~r0     // Catch: java.lang.Throwable -> L63
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r5 = 0
        L3c:
            if (r5 >= r11) goto L55
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r3
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 >= 0) goto L51
            int r0 = r6 << 3
            int r0 = r0 + r5
            r0 = r10[r0]     // Catch: java.lang.Throwable -> L63
            X.0FOM r0 = (X.C0FOM) r0     // Catch: java.lang.Throwable -> L63
            r15.LJJIII(r0)     // Catch: java.lang.Throwable -> L63
        L51:
            long r3 = r3 >> r12
            int r5 = r5 + 1
            goto L3c
        L55:
            if (r11 != r12) goto L61
        L57:
            if (r6 == r7) goto L61
            int r6 = r6 + 1
            goto L22
        L5c:
            X.0FOM r1 = (X.C0FOM) r1     // Catch: java.lang.Throwable -> L63
            r15.LJJIII(r1)     // Catch: java.lang.Throwable -> L63
        L61:
            monitor-exit(r9)
            return
        L63:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.LJIIIZ(java.lang.Object):void");
    }

    @Override // X.C0FQQ
    public final void LJIIL(List<Pair<C2386831IOw, C2386831IOw>> list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                if (!Intrinsics.areEqual(((C2386831IOw) ((Pair) arrayList.get(i)).getFirst()).LIZJ, this)) {
                    break;
                } else {
                    i++;
                }
            } else {
                z = true;
                break;
            }
        }
        C2386691IOi.LJII(z);
        try {
            ComposerImpl composerImpl = this.r;
            composerImpl.getClass();
            try {
                composerImpl.LJJJLL(list);
                composerImpl.LJJIJL();
            } catch (Throwable th) {
                composerImpl.LJJIJIIJIL();
                throw th;
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Set[]] */
    @Override // X.C0FQQ
    public final void LJIILIIL(IdentityArraySet identityArraySet) {
        IdentityArraySet identityArraySetPlus;
        while (true) {
            Object obj = this.c.get();
            if (obj != null && !Intrinsics.areEqual(obj, C2386611IOa.LIZ)) {
                if (obj instanceof Set) {
                    identityArraySetPlus = new Set[]{obj, identityArraySet};
                } else if (obj instanceof Object[]) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                    identityArraySetPlus = ArraysKt___ArraysJvmKt.plus((IdentityArraySet[]) obj, identityArraySet);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("corrupt pendingModifications: ");
                    sb.append(this.c);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            } else {
                identityArraySetPlus = identityArraySet;
            }
            AtomicReference<Object> atomicReference = this.c;
            while (!atomicReference.compareAndSet(obj, identityArraySetPlus)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.d) {
                    LJJIFFI();
                }
                return;
            }
            return;
        }
    }

    public final void LJJIII(Object obj) {
        Object obj2 = this.g.LIZ.get(obj);
        if (obj2 != null) {
            if (obj2 instanceof MutableScatterSet) {
                ScatterSet scatterSet = (ScatterSet) obj2;
                Object[] objArr = scatterSet.elements;
                long[] jArr = scatterSet.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    C1IOV c1iov = (C1IOV) objArr[(i << 3) + i3];
                                    if (c1iov.LIZIZ(obj) == InvalidationResult.IMMINENT) {
                                        this.l.LIZ(obj, c1iov);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                return;
                            }
                        }
                        if (i != length) {
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                C1IOV c1iov2 = (C1IOV) obj2;
                if (c1iov2.LIZIZ(obj) == InvalidationResult.IMMINENT) {
                    this.l.LIZ(obj, c1iov2);
                }
            }
        }
    }

    @Override // X.C0FQQ, X.C1IOY
    public final void LIZ(Object obj) {
        C1IOV c1iovLJJJJZI;
        ComposerImpl composerImpl = this.r;
        if (composerImpl.LJJII <= 0 && (c1iovLJJJJZI = composerImpl.LJJJJZI()) != null) {
            int i = c1iovLJJJJZI.LIZ | 1;
            c1iovLJJJJZI.LIZ = i;
            if ((i & 32) == 0) {
                MutableObjectIntMap<Object> mutableObjectIntMap = c1iovLJJJJZI.LJFF;
                if (mutableObjectIntMap == null) {
                    mutableObjectIntMap = new MutableObjectIntMap<>(6);
                    c1iovLJJJJZI.LJFF = mutableObjectIntMap;
                }
                if (mutableObjectIntMap.put(obj, c1iovLJJJJZI.LJ, -1) != c1iovLJJJJZI.LJ) {
                    if (obj instanceof C0FOM) {
                        MutableScatterMap<C0FOM<?>, Object> mutableScatterMap = c1iovLJJJJZI.LJI;
                        if (mutableScatterMap == null) {
                            mutableScatterMap = new MutableScatterMap<>(6);
                            c1iovLJJJJZI.LJI = mutableScatterMap;
                        }
                        mutableScatterMap.set(obj, ((C0FOM) obj).LJIIJ().LJFF);
                    }
                } else {
                    return;
                }
            }
            if (obj instanceof C0FRC) {
                ((C0FRC) obj).LJIIZILJ(1);
            }
            this.g.LIZ(obj, c1iovLJJJJZI);
            if (obj instanceof C0FOM) {
                this.i.LIZLLL(obj);
                ObjectIntMap<C0FRD> objectIntMap = ((C0FOM) obj).LJIIJ().LJ;
                Object[] objArr = objectIntMap.keys;
                long[] jArr = objectIntMap.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    C0FRD c0frd = (C0FRD) objArr[(i2 << 3) + i4];
                                    if (c0frd instanceof C0FRC) {
                                        ((C0FRC) c0frd).LJIIZILJ(1);
                                    }
                                    this.i.LIZ(c0frd, obj);
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                return;
                            }
                        }
                        if (i2 != length) {
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(X.C1IOX r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.LJIL(X.1IOX):void");
    }

    public C1IOU(AbstractC2386651IOe abstractC2386651IOe, C391600FGx c391600FGx) {
        this.a = abstractC2386651IOe;
        this.b = c391600FGx;
        this.c = new AtomicReference<>(null);
        this.d = new Object();
        HashSet<InterfaceC2386311IMw> hashSet = new HashSet<>();
        this.e = hashSet;
        C1IOS c1ios = new C1IOS();
        this.f = c1ios;
        this.g = new C0FOL<>();
        this.h = new HashSet<>();
        this.i = new C0FOL<>();
        C1IOX c1iox = new C1IOX();
        this.j = c1iox;
        C1IOX c1iox2 = new C1IOX();
        this.k = c1iox2;
        this.l = new C0FOL<>();
        this.f5036m = new C1ION<>();
        this.q = new C1IOZ();
        ComposerImpl composerImpl = new ComposerImpl(c391600FGx, abstractC2386651IOe, c1ios, hashSet, c1iox, c1iox2, this);
        abstractC2386651IOe.LJIILIIL(composerImpl);
        this.r = composerImpl;
        this.s = null;
        this.u = ComposableSingletons$CompositionKt.LIZ;
    }

    @Override // X.C1IOY
    public final InvalidationResult LJIIJ(C1IOV c1iov, Object obj) {
        C1IOU c1iou;
        int i = c1iov.LIZ;
        if ((i & 2) != 0) {
            c1iov.LIZ = i | 4;
        }
        C1GOJ c1goj = c1iov.LIZJ;
        if (c1goj != null && c1goj.LIZ != Integer.MIN_VALUE) {
            if (!this.f.LJI(c1goj)) {
                synchronized (this.d) {
                    c1iou = this.o;
                }
                if (c1iou != null) {
                    ComposerImpl composerImpl = c1iou.r;
                    if (composerImpl.LJJIIZI && composerImpl.LJJZZIII(c1iov, obj)) {
                        return InvalidationResult.IMMINENT;
                    }
                }
                return InvalidationResult.IGNORED;
            }
            if (c1iov.LIZLLL != null) {
                return LJJII(c1iov, c1goj, obj);
            }
            return InvalidationResult.IGNORED;
        }
        return InvalidationResult.IGNORED;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[EDGE_INSN: B:27:0x008a->B:154:0x002d BREAK  A[LOOP:1: B:17:0x0056->B:28:0x008c], PHI: r26
      0x008a: PHI (r26v16 java.util.HashSet<X.1IOV>) = (r26v15 java.util.HashSet<X.1IOV>), (r26v17 java.util.HashSet<X.1IOV>) binds: [B:18:0x005f, B:26:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010f A[EDGE_INSN: B:53:0x010f->B:198:0x00a1 BREAK  A[LOOP:12: B:43:0x00d6->B:54:0x0111], PHI: r26
      0x010f: PHI (r26v5 java.util.HashSet<X.1IOV>) = (r26v4 java.util.HashSet<X.1IOV>), (r26v6 java.util.HashSet<X.1IOV>) binds: [B:44:0x00e4, B:52:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(java.util.Set<? extends java.lang.Object> r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.LJIJJLI(java.util.Set, boolean):void");
    }

    @Override // X.C0FQQ
    public final <R> R LJIILLIIL(C0FQQ c0fqq, int i, Function0<? extends R> function0) {
        if (c0fqq != null && !Intrinsics.areEqual(c0fqq, this) && i >= 0) {
            this.o = (C1IOU) c0fqq;
            this.p = i;
            try {
                return function0.invoke();
            } finally {
                this.o = null;
                this.p = 0;
            }
        }
        return function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[PHI: r5
      0x0079: PHI (r5v5 java.util.HashSet<X.1IOV>) = (r5v4 java.util.HashSet<X.1IOV>), (r5v6 java.util.HashSet<X.1IOV>) binds: [B:10:0x002e, B:27:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashSet<X.C1IOV> LJIJJ(java.util.HashSet<X.C1IOV> r19, java.lang.Object r20, boolean r21) {
        /*
            r18 = this;
            r5 = r19
            r6 = r18
            X.0FOL<X.1IOV> r0 = r6.g
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r0.LIZ
            r9 = r20
            java.lang.Object r2 = r0.get(r9)
            if (r2 == 0) goto L9b
            boolean r0 = r2 instanceof androidx.collection.MutableScatterSet
            if (r0 == 0) goto L7e
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            java.lang.Object[] r11 = r2.elements
            long[] r10 = r2.metadata
            int r0 = r10.length
            int r8 = r0 + (-2)
            if (r8 < 0) goto L9b
            r7 = 0
        L20:
            r3 = r10[r7]
            long r0 = ~r3
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r3
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r12
            int r2 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r2 == 0) goto L79
            int r0 = r7 - r8
            int r0 = ~r0
            int r0 = r0 >>> 31
            r13 = 8
            int r12 = 8 - r0
            r2 = 0
        L3a:
            if (r2 >= r12) goto L77
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r16 & r3
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L68
            int r0 = r7 << 3
            int r0 = r0 + r2
            r1 = r11[r0]
            X.1IOV r1 = (X.C1IOV) r1
            X.0FOL<X.1IOV> r0 = r6.l
            boolean r0 = r0.LIZJ(r9, r1)
            if (r0 != 0) goto L68
            androidx.compose.runtime.InvalidationResult r14 = r1.LIZIZ(r9)
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r14 == r0) goto L68
            androidx.collection.MutableScatterMap<X.0FOM<?>, java.lang.Object> r0 = r1.LJI
            if (r0 == 0) goto L6c
            if (r21 != 0) goto L6c
            java.util.HashSet<X.1IOV> r0 = r6.h
            r0.add(r1)
        L68:
            long r3 = r3 >> r13
            int r2 = r2 + 1
            goto L3a
        L6c:
            if (r5 != 0) goto L73
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
        L73:
            r5.add(r1)
            goto L68
        L77:
            if (r12 != r13) goto L9b
        L79:
            if (r7 == r8) goto L9b
            int r7 = r7 + 1
            goto L20
        L7e:
            X.1IOV r2 = (X.C1IOV) r2
            X.0FOL<X.1IOV> r0 = r6.l
            boolean r0 = r0.LIZJ(r9, r2)
            if (r0 != 0) goto L9b
            androidx.compose.runtime.InvalidationResult r1 = r2.LIZIZ(r9)
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r1 == r0) goto L9b
            androidx.collection.MutableScatterMap<X.0FOM<?>, java.lang.Object> r0 = r2.LJI
            if (r0 == 0) goto L9c
            if (r21 != 0) goto L9c
            java.util.HashSet<X.1IOV> r0 = r6.h
            r0.add(r2)
        L9b:
            return r5
        L9c:
            if (r5 != 0) goto La3
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
        La3:
            r5.add(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.LJIJJ(java.util.HashSet, java.lang.Object, boolean):java.util.HashSet");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[Catch: all -> 0x0091, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x0014, B:11:0x0018, B:13:0x001e, B:16:0x002a, B:17:0x0032, B:18:0x0033, B:19:0x003b, B:20:0x003c, B:22:0x0043, B:24:0x0049, B:26:0x004e, B:27:0x0054, B:29:0x005c, B:31:0x0064, B:32:0x0068), top: B:49:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.runtime.InvalidationResult LJJII(X.C1IOV r7, X.C1GOJ r8, java.lang.Object r9) {
        /*
            r6 = this;
            java.lang.Object r2 = r6.d
            monitor-enter(r2)
            X.1IOU r3 = r6.o     // Catch: java.lang.Throwable -> L91
            r4 = 0
            if (r3 == 0) goto L3c
            X.1IOS r1 = r6.f     // Catch: java.lang.Throwable -> L91
            int r5 = r6.p     // Catch: java.lang.Throwable -> L91
            boolean r0 = r1.f     // Catch: java.lang.Throwable -> L91
            r0 = r0 ^ 1
            if (r0 == 0) goto L33
            if (r5 < 0) goto L2a
            int r0 = r1.b     // Catch: java.lang.Throwable -> L91
            if (r5 >= r0) goto L2a
            boolean r0 = r1.LJI(r8)     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L3c
            int[] r0 = r1.a     // Catch: java.lang.Throwable -> L91
            int r1 = X.C2386821IOv.LIZJ(r5, r0)     // Catch: java.lang.Throwable -> L91
            int r1 = r1 + r5
            int r0 = r8.LIZ     // Catch: java.lang.Throwable -> L91
            if (r5 > r0) goto L3c
            goto L74
        L2a:
            java.lang.String r0 = "Invalid group index"
            r0.toString()     // Catch: java.lang.Throwable -> L91
            X.C2386691IOi.LIZIZ(r0)     // Catch: java.lang.Throwable -> L91
            throw r4     // Catch: java.lang.Throwable -> L91
        L33:
            java.lang.String r0 = "Writer is active"
            r0.toString()     // Catch: java.lang.Throwable -> L91
            X.C2386691IOi.LIZIZ(r0)     // Catch: java.lang.Throwable -> L91
            throw r4     // Catch: java.lang.Throwable -> L91
        L3c:
            r3 = r4
            androidx.compose.runtime.ComposerImpl r1 = r6.r     // Catch: java.lang.Throwable -> L91
            boolean r0 = r1.LJJIIZI     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L4c
            boolean r0 = r1.LJJZZIII(r7, r9)     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L4c
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.IMMINENT     // Catch: java.lang.Throwable -> L91
            goto L7e
        L4c:
            if (r9 != 0) goto L54
            X.1ION<X.1IOV, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>> r0 = r6.f5036m     // Catch: java.lang.Throwable -> L91
            r0.LIZJ(r7, r4)     // Catch: java.lang.Throwable -> L91
            goto L76
        L54:
            X.1ION<X.1IOV, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>> r1 = r6.f5036m     // Catch: java.lang.Throwable -> L91
            int r0 = r1.LIZ(r7)     // Catch: java.lang.Throwable -> L91
            if (r0 < 0) goto L68
            java.lang.Object r0 = r1.LIZIZ(r7)     // Catch: java.lang.Throwable -> L91
            androidx.compose.runtime.collection.IdentityArraySet r0 = (androidx.compose.runtime.collection.IdentityArraySet) r0     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L76
            r0.add(r9)     // Catch: java.lang.Throwable -> L91
            goto L76
        L68:
            androidx.compose.runtime.collection.IdentityArraySet r0 = new androidx.compose.runtime.collection.IdentityArraySet     // Catch: java.lang.Throwable -> L91
            r0.<init>()     // Catch: java.lang.Throwable -> L91
            r0.add(r9)     // Catch: java.lang.Throwable -> L91
            r1.LIZJ(r7, r0)     // Catch: java.lang.Throwable -> L91
            goto L76
        L74:
            if (r0 >= r1) goto L3c
        L76:
            monitor-exit(r2)
            if (r3 == 0) goto L80
            androidx.compose.runtime.InvalidationResult r0 = r3.LJJII(r7, r8, r9)
            return r0
        L7e:
            monitor-exit(r2)
            return r0
        L80:
            X.1IOe r0 = r6.a
            r0.LJIIIZ(r6)
            androidx.compose.runtime.ComposerImpl r0 = r6.r
            boolean r0 = r0.LJJIIZI
            if (r0 == 0) goto L8e
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.DEFERRED
            return r0
        L8e:
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.SCHEDULED
            return r0
        L91:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IOU.LJJII(X.1IOV, X.1GOJ, java.lang.Object):androidx.compose.runtime.InvalidationResult");
    }
}
