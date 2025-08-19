package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSourceStatus;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1880420yvN<T> implements C0QQ5<T> {
    public boolean LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public T LJ;
    public Throwable LJFF;
    public TarotDataSourceStatus LIZ = TarotDataSourceStatus.IN_PROGRESS;
    public final ConcurrentLinkedQueue<InterfaceC1880400yvL<T>> LJI = new ConcurrentLinkedQueue<>();

    @Override // X.C0QQ5
    public final boolean LJ(List<? extends TarotProcessorScene> tarotProcessorSceneList) {
        Intrinsics.checkNotNullParameter(tarotProcessorSceneList, "tarotProcessorSceneList");
        return false;
    }

    @Override // X.C0QQ5
    public final Throwable getFailureCause() {
        return this.LJFF;
    }

    @Override // X.C0QQ5
    public final float getProgress() {
        return this.LIZJ;
    }

    @Override // X.C0QQ5
    public final T getResult() {
        return this.LJ;
    }

    @Override // X.C0QQ5
    public final int getStatus() {
        return this.LIZLLL;
    }

    @Override // X.C0QQ5
    public final boolean hasResult() {
        if (this.LJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0QQ5
    public final boolean LIZLLL() {
        if (this.LIZ != TarotDataSourceStatus.IN_PROGRESS) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJIIIIZZ() {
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1880420yvN.LJIIIIZZ():boolean");
    }

    public final void LJI() {
        boolean z;
        if (this.LJFF != null) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJIIIIZZ = LJIIIIZZ();
        Iterator<InterfaceC1880400yvL<T>> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1880400yvL<T> next = it.next();
            Intrinsics.checkNotNull(next);
            System.currentTimeMillis();
            DefaultSchedules.LIZ().execute(new RunnableC1880470yvS(z, next, this, zLJIIIIZZ));
        }
    }

    @Override // X.C0QQ5
    public void close() {
        synchronized (this) {
            if (this.LIZIZ) {
                return;
            }
            this.LIZIZ = true;
            this.LJ = null;
            if (!LIZLLL()) {
                LJI();
            }
            synchronized (this) {
                this.LJI.clear();
            }
        }
    }

    @Override // X.C0QQ5
    public final void LIZ(BarrierType barrierType) {
        Intrinsics.checkNotNullParameter(barrierType, "barrierType");
    }

    public void LJII(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        synchronized (this) {
            if (!this.LIZIZ && this.LIZ == TarotDataSourceStatus.IN_PROGRESS) {
                this.LIZ = TarotDataSourceStatus.FAILURE;
                this.LJFF = throwable;
                LJI();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038 A[Catch: all -> 0x0073, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x002e, B:11:0x0034, B:14:0x003d, B:16:0x0044, B:18:0x004a, B:13:0x0038), top: B:33:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    @Override // X.C0QQ5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.InterfaceC1880400yvL<T> r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L7
            monitor-exit(r3)
            return
        L7:
            X.0UAS r2 = X.C0UAS.LIZIZ     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "before add subscribe, sourceStatus:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSourceStatus r0 = r3.LIZ     // Catch: java.lang.Throwable -> L73
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = ", stageStatue:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            int r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L73
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L73
            X.C1G59.LJIILIIL(r2, r0)     // Catch: java.lang.Throwable -> L73
            com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSourceStatus r1 = r3.LIZ     // Catch: java.lang.Throwable -> L73
            com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSourceStatus r0 = com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSourceStatus.IN_PROGRESS     // Catch: java.lang.Throwable -> L73
            if (r1 == r0) goto L38
            int r1 = r3.LIZLLL     // Catch: java.lang.Throwable -> L73
            r0 = r1 & 4
            if (r0 == 0) goto L38
            r0 = r1 & 32
            if (r0 != 0) goto L3d
        L38:
            java.util.concurrent.ConcurrentLinkedQueue<X.0yvL<T>> r0 = r3.LJI     // Catch: java.lang.Throwable -> L73
            r0.add(r4)     // Catch: java.lang.Throwable -> L73
        L3d:
            boolean r0 = r3.hasResult()     // Catch: java.lang.Throwable -> L73
            r2 = 0
            if (r0 != 0) goto L51
            boolean r0 = r3.LIZLLL()     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L51
            boolean r0 = r3.LJIIIIZZ()     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L51
            goto L53
        L51:
            r0 = 1
            goto L54
        L53:
            r0 = 0
        L54:
            monitor-exit(r3)
            if (r0 == 0) goto L72
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Throwable r0 = r3.LJFF
            if (r0 == 0) goto L5f
            r2 = 1
        L5f:
            boolean r0 = r3.LJIIIIZZ()
            java.lang.System.currentTimeMillis()
            X.0yvS r1 = new X.0yvS
            r1.<init>(r2, r4, r3, r0)
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZ()
            r0.execute(r1)
        L72:
            return
        L73:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880420yvN.LIZJ(X.0yvL):void");
    }

    @Override // X.C0QQ5
    public final boolean LIZIZ(int i, TarotProcessorScene tarotProcessorScene) {
        if ((i & this.LIZLLL) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0QQ5
    public final void LJFF(LifecycleOwner lifecycleOwner, InterfaceC1880400yvL<T> interfaceC1880400yvL) {
        if (lifecycleOwner != null) {
            interfaceC1880400yvL = new C1880450yvQ(lifecycleOwner, interfaceC1880400yvL);
        }
        LIZJ(interfaceC1880400yvL);
    }
}
