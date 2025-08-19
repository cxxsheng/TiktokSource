package X;

import com.bytedance.minigame.merge.appbase.base.thread.Scheduler;

/* renamed from: X.0wvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803860wvt<T> extends AbstractC484100Irt {
    public final Runnable LIZJ;
    public final InterfaceC1793710wfW<T> LIZLLL;
    public AbstractRunnableC1237530iCS<T> LJ;

    public C1803860wvt(Runnable runnable) {
        this.LIZJ = runnable;
    }

    public C1803860wvt(InterfaceC1793710wfW<T> interfaceC1793710wfW) {
        this.LIZLLL = interfaceC1793710wfW;
    }

    public final synchronized void LIZ(AbstractC484300IsD abstractC484300IsD) {
        if (this.LJ == null) {
            Runnable runnable = this.LIZJ;
            if (runnable != null) {
                this.LJ = new C1803870wvu(this, new CallableC1803890wvw(runnable), abstractC484300IsD);
            }
            InterfaceC1793710wfW<T> interfaceC1793710wfW = this.LIZLLL;
            if (interfaceC1793710wfW != null) {
                this.LJ = new C1803880wvv(this, new CallableC1803890wvw(interfaceC1793710wfW), abstractC484300IsD);
            }
            Scheduler scheduler = this.LIZ;
            if (scheduler == null) {
                this.LJ.run();
            } else {
                scheduler.execute(this.LJ);
            }
        } else {
            throw new IllegalStateException("Observable has subscribed");
        }
    }
}
