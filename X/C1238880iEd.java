package X;

import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238880iEd extends DelayWorkManager.GroupWork {
    public CallbackRunnable _d_p;
    public volatile boolean g;
    public volatile Thread h;
    public final /* synthetic */ DelayWorkManager i;

    @Override // com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork
    public final synchronized boolean LIZJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork
    public final DelayWorkManager.GroupWork LIZLLL() {
        return new C1238880iEd(this.i, this.a);
    }

    @Override // com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork
    public final void LJFF() {
        if (LIZJ()) {
            return;
        }
        ExecutorService executorService = (ExecutorService) this.i.LIZJ.getValue();
        final DelayWorkManager delayWorkManager = this.i;
        executorService.submit(new Runnable(delayWorkManager) { // from class: X.0iEf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnableLJ;
                boolean z;
                while (!this.a.d) {
                    C1238880iEd c1238880iEd = this.a;
                    synchronized (c1238880iEd) {
                        if (!c1238880iEd.LJI()) {
                            runnableLJ = c1238880iEd.LJ();
                            if (!c1238880iEd.g) {
                                c1238880iEd.h = ThreadMethodProxy.currentThread();
                            }
                            if (runnableLJ != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1238880iEd.g = z;
                            if (!c1238880iEd.g) {
                                c1238880iEd.h = null;
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    if (runnableLJ != null) {
                        runnableLJ.run();
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJI() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.g     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L13
            java.lang.Thread r1 = r2.h     // Catch: java.lang.Throwable -> L16
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Throwable -> L16
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            monitor-exit(r2)
            return r0
        L16:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1238880iEd.LJI():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1238880iEd(DelayWorkManager delayWorkManager, String groupName) {
        super(delayWorkManager, groupName);
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.i = delayWorkManager;
    }
}
