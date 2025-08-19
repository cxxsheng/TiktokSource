package androidx.compose.runtime.snapshots;

import X.C0FOC;
import X.C0FOK;
import X.C0FR4;
import X.C392820FLp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes54.dex */
public final class SnapshotStateObserver {
    public final Function1<Function0<Unit>, Unit> LIZ;
    public boolean LIZJ;
    public C0FOC LJI;
    public boolean LJII;
    public C0FOK LJIIIIZZ;
    public final AtomicReference<Object> LIZIZ = new AtomicReference<>(null);
    public final Function2<Set<? extends Object>, C0FR4, Unit> LIZLLL = new ALambdaS945S0100000_8(this, 7);
    public final Function1<Object, Unit> LJ = new ALambdaS892S0100000_8(this, 54);
    public final C392820FLp<C0FOK> LJFF = new C392820FLp<>(new C0FOK[16]);
    public long LJIIIZ = -1;

    public final void LIZ() {
        synchronized (this.LJFF) {
            C392820FLp<C0FOK> c392820FLp = this.LJFF;
            int i = c392820FLp.c;
            if (i > 0) {
                C0FOK[] c0fokArr = c392820FLp.a;
                int i2 = 0;
                do {
                    C0FOK c0fok = c0fokArr[i2];
                    c0fok.LJ.LIZ.clear();
                    c0fok.LJFF.clear();
                    c0fok.LJIIJ.LIZ.clear();
                    c0fok.LJIIJJI.clear();
                    i2++;
                } while (i2 < i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x007f, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r9 = this;
            X.0FLp<X.0FOK> r1 = r9.LJFF
            monitor-enter(r1)
            boolean r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L80
            monitor-exit(r1)
            r5 = 0
            if (r0 == 0) goto La
            return r5
        La:
            r8 = 0
        Lb:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r9.LIZIZ
            java.lang.Object r7 = r0.get()
            r4 = 1
            r3 = 0
            if (r7 == 0) goto L7f
            boolean r0 = r7 instanceof java.util.Set
            if (r0 == 0) goto L4e
            r6 = r7
            java.util.Set r6 = (java.util.Set) r6
        L1c:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r9.LIZIZ
        L1e:
            boolean r0 = r1.compareAndSet(r7, r3)
            if (r0 == 0) goto L47
            if (r6 == 0) goto L7f
            X.0FLp<X.0FOK> r4 = r9.LJFF
            monitor-enter(r4)
            X.0FLp<X.0FOK> r0 = r9.LJFF     // Catch: java.lang.Throwable -> L76
            int r3 = r0.c     // Catch: java.lang.Throwable -> L76
            if (r3 <= 0) goto L43
            T[] r2 = r0.a     // Catch: java.lang.Throwable -> L76
            r1 = 0
        L32:
            r0 = r2[r1]     // Catch: java.lang.Throwable -> L76
            X.0FOK r0 = (X.C0FOK) r0     // Catch: java.lang.Throwable -> L76
            boolean r0 = r0.LIZIZ(r6)     // Catch: java.lang.Throwable -> L76
            if (r0 != 0) goto L45
            if (r8 != 0) goto L45
            r8 = 0
        L3f:
            int r1 = r1 + 1
            if (r1 < r3) goto L32
        L43:
            monitor-exit(r4)
            goto Lb
        L45:
            r8 = 1
            goto L3f
        L47:
            java.lang.Object r0 = r1.get()
            if (r0 == r7) goto L1e
            goto Lb
        L4e:
            boolean r0 = r7 instanceof java.util.List
            if (r0 == 0) goto L79
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r6 = r2.get(r5)
            java.util.Set r6 = (java.util.Set) r6
            int r0 = r2.size()
            r1 = 2
            if (r0 != r1) goto L67
            java.lang.Object r3 = r2.get(r4)
            goto L1c
        L67:
            int r0 = r2.size()
            if (r0 <= r1) goto L1c
            int r0 = r2.size()
            java.util.List r3 = r2.subList(r4, r0)
            goto L1c
        L76:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L79:
            java.lang.String r0 = "Unexpected notification"
            X.C2386691IOi.LIZIZ(r0)
            throw r3
        L7f:
            return r8
        L80:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.LIZIZ():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotStateObserver(Function1<? super Function0<Unit>, Unit> function1) {
        this.LIZ = function1;
    }

    public final <T> C0FOK LIZJ(Function1<? super T, Unit> function1) {
        C0FOK c0fok;
        C392820FLp<C0FOK> c392820FLp = this.LJFF;
        int i = c392820FLp.c;
        if (i > 0) {
            C0FOK[] c0fokArr = c392820FLp.a;
            int i2 = 0;
            do {
                c0fok = c0fokArr[i2];
                if (c0fok.LIZ == function1) {
                    break;
                }
                i2++;
            } while (i2 < i);
            c0fok = null;
        } else {
            c0fok = null;
        }
        C0FOK c0fok2 = c0fok;
        if (c0fok2 == null) {
            Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
            C0FOK c0fok3 = new C0FOK(function1);
            this.LJFF.LIZIZ(c0fok3);
            return c0fok3;
        }
        return c0fok2;
    }

    public final void LIZLLL(Object obj, Function0 function0, Function1 function1) {
        C0FOK c0fokLIZJ;
        synchronized (this.LJFF) {
            c0fokLIZJ = LIZJ(function1);
        }
        boolean z = this.LJII;
        C0FOK c0fok = this.LJIIIIZZ;
        long j = this.LJIIIZ;
        if (j != -1 && j != ThreadMethodProxy.currentThread().getId()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Detected multithreaded access to SnapshotStateObserver: previousThreadId=");
            sb.append(j);
            sb.append("), currentThread={id=");
            sb.append(ThreadMethodProxy.currentThread().getId());
            sb.append(", name=");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        try {
            this.LJII = false;
            this.LJIIIIZZ = c0fokLIZJ;
            this.LJIIIZ = ThreadMethodProxy.currentThread().getId();
            c0fokLIZJ.LIZ(obj, function0, this.LJ);
        } finally {
            this.LJIIIIZZ = c0fok;
            this.LJII = z;
            this.LJIIIZ = j;
        }
    }
}
