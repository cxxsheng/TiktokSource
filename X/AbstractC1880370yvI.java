package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yvI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1880370yvI<T> implements C0QQ5<T> {
    public boolean LIZIZ;
    public float LIZJ;
    public T LIZLLL;
    public Throwable LJ;
    public TarotDataSourceStatusV2 LIZ = TarotDataSourceStatusV2.SYNC_PROGRESS;
    public final ConcurrentLinkedQueue<InterfaceC1880400yvL<T>> LJFF = new ConcurrentLinkedQueue<>();

    @Override // X.C0QQ5
    @Deprecated(message = "")
    public final int getStatus() {
        return 0;
    }

    @Override // X.C0QQ5
    public final Throwable getFailureCause() {
        return this.LJ;
    }

    @Override // X.C0QQ5
    public final float getProgress() {
        return this.LIZJ;
    }

    @Override // X.C0QQ5
    public final T getResult() {
        return this.LIZLLL;
    }

    @Override // X.C0QQ5
    public final boolean hasResult() {
        if (this.LIZLLL != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0QQ5
    public final boolean LIZLLL() {
        if (this.LIZ != TarotDataSourceStatusV2.SYNC_PROGRESS) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJII() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            boolean r0 = r1.LIZLLL()     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1880370yvI.LJII():boolean");
    }

    @Override // X.C0QQ5
    public final void close() {
        synchronized (this) {
            if (this.LIZIZ) {
                return;
            }
            this.LIZIZ = true;
            this.LIZLLL = null;
            if (!LIZLLL()) {
                LJI(false, false);
            }
            synchronized (this) {
                this.LJFF.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    @Override // X.C0QQ5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.InterfaceC1880400yvL<T> r8) {
        /*
            r7 = this;
            r4 = r7
            monitor-enter(r4)
            boolean r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L8
            monitor-exit(r4)
            return
        L8:
            X.0UAS r2 = X.C0UAS.LIZIZ     // Catch: java.lang.Throwable -> L6c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = "before add subscribe, sourceStatus:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L6c
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2 r0 = r4.LIZ     // Catch: java.lang.Throwable -> L6c
            r1.append(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L6c
            X.C1G59.LJIILIIL(r2, r0)     // Catch: java.lang.Throwable -> L6c
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2 r1 = r4.LIZ     // Catch: java.lang.Throwable -> L6c
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2 r0 = com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2.SYNC_PROGRESS     // Catch: java.lang.Throwable -> L6c
            r3 = r8
            if (r1 == r0) goto L2a
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2 r0 = com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2.ASYNC_PROGRESS     // Catch: java.lang.Throwable -> L6c
            if (r1 != r0) goto L2f
        L2a:
            java.util.concurrent.ConcurrentLinkedQueue<X.0yvL<T>> r0 = r4.LJFF     // Catch: java.lang.Throwable -> L6c
            r0.add(r3)     // Catch: java.lang.Throwable -> L6c
        L2f:
            boolean r0 = r4.hasResult()     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L42
            boolean r0 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L42
            boolean r0 = r4.LJII()     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L42
            goto L44
        L42:
            r0 = 1
            goto L45
        L44:
            r0 = 0
        L45:
            monitor-exit(r4)
            if (r0 == 0) goto L69
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Throwable r0 = r4.LJ
            if (r0 == 0) goto L6a
            r2 = 1
        L50:
            boolean r5 = r4.LJII()
            boolean r6 = r4.LIZLLL()
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2 r0 = com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2.SYNC_PROGRESS
            java.lang.System.currentTimeMillis()
            X.0yvK r1 = new X.0yvK
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZ()
            r0.execute(r1)
        L69:
            return
        L6a:
            r2 = 0
            goto L50
        L6c:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1880370yvI.LIZJ(X.0yvL):void");
    }

    @Override // X.C0QQ5
    public final void LJFF(LifecycleOwner lifecycleOwner, InterfaceC1880400yvL<T> interfaceC1880400yvL) {
        if (lifecycleOwner != null) {
            interfaceC1880400yvL = new C1880450yvQ(lifecycleOwner, interfaceC1880400yvL);
        }
        LIZJ(interfaceC1880400yvL);
    }

    public final void LJI(boolean z, boolean z2) {
        boolean z3;
        if (this.LJ != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zLJII = LJII();
        Iterator<InterfaceC1880400yvL<T>> it = this.LJFF.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1880400yvL<T> next = it.next();
            Intrinsics.checkNotNull(next);
            System.currentTimeMillis();
            DefaultSchedules.LIZ().execute(new RunnableC1880390yvK(z3, next, this, zLJII, z));
        }
    }
}
