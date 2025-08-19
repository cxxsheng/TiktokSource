package X;

import Y.AActionS418S0200000_43;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21118917dw extends AbstractC1651150sxa {
    public final TransmitHandler d;
    public final LinkedList<C21119217dz> e;
    public final CompositeDisposable f;
    public volatile boolean g;
    public volatile Boolean h;
    public volatile boolean i;
    public volatile boolean j;
    public final Lazy k;
    public final Scheduler l;

    /* renamed from: m, reason: collision with root package name */
    public final String f4432m;
    public final int o;
    public final InterfaceC21119317e0 p;
    public final int n = 0;
    public final ReentrantLock b = new ReentrantLock(true);
    public final ExecutorService c = null;

    @Override // X.AbstractC1651150sxa
    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispose ");
        sb.append(LJII());
        LJIIIZ(StringBuilderCache.release(sb));
        while (!this.b.tryLock()) {
        }
        try {
            this.f.clear();
            ExecutorService executorService = this.c;
            if (executorService != null) {
                executorService.shutdown();
            }
            QmiHandler.removeCallbacksAndMessages2(this.d, null);
            synchronized (this.e) {
                this.e.clear();
            }
            this.g = false;
            this.h = null;
        } finally {
            this.b.unlock();
        }
    }

    public final void LJFF() {
        if (!this.g && !this.e.isEmpty()) {
            if (this.h == null) {
                C21119217dz c21119217dzPollFirst = this.e.pollFirst();
                LIZLLL(c21119217dzPollFirst.LIZ, c21119217dzPollFirst.LIZIZ);
                return;
            }
            Iterator<C21119217dz> it = this.e.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "actionQueue.iterator()");
            while (it.hasNext()) {
                C21119217dz next = it.next();
                Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                C21119217dz c21119217dz = next;
                if (Intrinsics.areEqual(Boolean.valueOf(c21119217dz.LIZIZ), this.h)) {
                    it.remove();
                    LIZLLL(c21119217dz.LIZ, c21119217dz.LIZIZ);
                    return;
                }
            }
        }
    }

    public final String LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Executor");
        sb.append((String) this.k.getValue());
        sb.append('{');
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (this.i) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initBarrier=");
            sb3.append(this.i);
            sb3.append(',');
            sb2.append(StringBuilderCache.release(sb3));
        }
        if (this.j) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("batchReducing=");
            sb4.append(this.j);
            sb4.append(',');
            sb2.append(StringBuilderCache.release(sb4));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("consuming=");
        sb5.append(this.g);
        sb5.append(',');
        sb2.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("nextJobShouldBeOnUI=");
        sb6.append(this.h);
        sb6.append(',');
        sb2.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("actionQueue=");
        sb7.append(this.e.size());
        sb2.append(StringBuilderCache.release(sb7));
        if (this.b.isLocked()) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(",lock=");
            sb8.append(this.b);
            sb2.append(StringBuilderCache.release(sb8));
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "builder.append(\"}\").toString()");
        return string;
    }

    public final void LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f4432m);
        sb.append(' ');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
        if (interfaceC21115717dQ != null) {
            interfaceC21115717dQ.logW("ttlive_anya_executor", strRelease);
        }
    }

    public final void LJIILIIL(Function0<Unit> function0) {
        if (this.i) {
            synchronized (this.e) {
                this.e.add(new C21119217dz(0, false, function0));
            }
            return;
        }
        LJIIJJI(function0, false);
    }

    public final void LJIIIIZZ(Exception exc, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f4432m);
        sb.append(' ');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
        if (interfaceC21115717dQ != null) {
            interfaceC21115717dQ.LIZ(strRelease, exc);
        }
    }

    public final void LIZLLL(Function0<Unit> function0, boolean z) {
        this.g = true;
        if (z) {
            RunnableC21119017dx runnableC21119017dx = new RunnableC21119017dx(this, function0);
            CompositeDisposable compositeDisposable = this.f;
            Disposable disposableLIZ = Disposables.LIZ(new AActionS418S0200000_43(this, runnableC21119017dx, 4));
            runnableC21119017dx.a = disposableLIZ;
            compositeDisposable.add(disposableLIZ);
            if (this.o != 1) {
                this.d.post(runnableC21119017dx);
                return;
            } else {
                this.d.postAtTime(runnableC21119017dx, 2L);
                return;
            }
        }
        CallableC21119117dy callableC21119117dy = new CallableC21119117dy(this, function0);
        if (this.n == 1) {
            ExecutorService executorService = this.c;
            if (executorService == null) {
                return;
            }
            executorService.submit(callableC21119117dy);
            return;
        }
        ObjectHelper.requireNonNull(callableC21119117dy, "callable is null");
        Disposable disposableLJIIL = new CallableC1629380sOT(callableC21119117dy).subscribeOn(this.l).LJIIL();
        callableC21119117dy.a = disposableLJIIL;
        Intrinsics.checkExpressionValueIsNotNull(disposableLJIIL, "Maybe.fromCallable(calla…le = it\n                }");
        CompositeDisposable compositeDisposable2 = this.f;
        TransmitHandler transmitHandler = C1996007l5.LIZ;
        compositeDisposable2.add(disposableLJIIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x0010, B:12:0x0017, B:14:0x0023, B:15:0x0027), top: B:21:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(kotlin.jvm.functions.Function0 r5, boolean r6) {
        /*
            r4 = this;
            java.util.LinkedList<X.17dz> r2 = r4.e
            monitor-enter(r2)
            boolean r0 = r4.g     // Catch: java.lang.Throwable -> L4e
            r3 = 0
            if (r0 != 0) goto L27
            java.util.LinkedList<X.17dz> r0 = r4.e     // Catch: java.lang.Throwable -> L4e
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L27
            java.lang.Boolean r1 = r4.h     // Catch: java.lang.Throwable -> L4e
            if (r6 != 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L4e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L4e
            r0 = r0 ^ 1
            if (r0 == 0) goto L27
            r4.LIZLLL(r5, r6)     // Catch: java.lang.Throwable -> L4e
            goto L4c
        L27:
            java.util.LinkedList<X.17dz> r1 = r4.e     // Catch: java.lang.Throwable -> L4e
            X.17dz r0 = new X.17dz     // Catch: java.lang.Throwable -> L4e
            r0.<init>(r3, r6, r5)     // Catch: java.lang.Throwable -> L4e
            r1.add(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "append action ui="
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            r1.append(r6)     // Catch: java.lang.Throwable -> L4e
            r0 = 32
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = r4.LJII()     // Catch: java.lang.Throwable -> L4e
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4e
        L4c:
            monitor-exit(r2)
            return
        L4e:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21118917dw.LJIIJJI(kotlin.jvm.functions.Function0, boolean):void");
    }

    public final void LJIIJ(Function0 function0, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batch reduce start, ");
        sb.append(LJII());
        LJIIIZ(StringBuilderCache.release(sb));
        synchronized (this.e) {
            ArrayList arrayList = new ArrayList();
            Iterator<C21119217dz> it = this.e.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "actionQueue.iterator()");
            while (it.hasNext()) {
                C21119217dz next = it.next();
                Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                C21119217dz c21119217dz = next;
                if (c21119217dz.LIZIZ) {
                    LJIIIIZZ(null, "unexpected ui action in batch");
                } else {
                    arrayList.add(c21119217dz);
                }
                if (c21119217dz.LIZJ == 2) {
                    break;
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((C21119217dz) it2.next()).LIZ.invoke();
            }
            this.e.removeAll(arrayList);
        }
        boolean z2 = true;
        if (z && (!this.e.isEmpty())) {
            do {
                LinkedList<C21119217dz> linkedList = this.e;
                ArrayList arrayList2 = new ArrayList();
                Iterator<C21119217dz> it3 = linkedList.iterator();
                while (it3.hasNext()) {
                    C21119217dz next2 = it3.next();
                    if (!next2.LIZIZ) {
                        arrayList2.add(next2);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handle extra init barrier actions, size=");
                sb2.append(arrayList2.size());
                LJIIIZ(StringBuilderCache.release(sb2));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    ((C21119217dz) it4.next()).LIZ.invoke();
                }
                this.e.removeAll(arrayList2);
                LJIIIIZZ(null, "handle extra init barrier actions done, currentQueueSize=" + this.e.size());
                CollectionsKt__MutableCollectionsKt.removeAll((List) this.e, (Function1) AFLambdaS402S0000000_43.get$arr$(6));
            } while (!this.e.isEmpty());
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("batch reduce finished, notify diff ");
        if (function0 == null) {
            z2 = false;
        }
        sb3.append(z2);
        sb3.append(", ");
        sb3.append(LJII());
        LJIIIIZZ(null, StringBuilderCache.release(sb3));
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C21118917dw(Scheduler scheduler, String str, int i, InterfaceC21119317e0 interfaceC21119317e0) {
        this.l = scheduler;
        this.f4432m = str;
        this.o = i;
        this.p = interfaceC21119317e0;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnyaExecutor_<init>_uiHandler");
        this.d = transmitHandler;
        this.e = new LinkedList<>();
        this.f = new CompositeDisposable();
        this.k = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.anya.internal.AnyaExecutor$objLabel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String string = this.this$0.toString();
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "@", 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    if (string != null) {
                        String strSubstring = string.substring(iIndexOf$default);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        return strSubstring;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                return String.valueOf(this.this$0.hashCode());
            }
        });
    }
}
