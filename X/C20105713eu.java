package X;

import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20105713eu extends RunnableC20105913ew {
    public CallbackRunnable _d_p;
    public RunnableC20105813ev d;

    @Override // X.RunnableC20105913ew, java.lang.Runnable
    public final void run() {
        this.b.LJ(new InterfaceC20177513qU() { // from class: X.13ey
            @Override // X.InterfaceC20177513qU
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC20177513qU
            public final void onSurfaceDestroy() {
            }

            @Override // X.InterfaceC20177513qU
            public final void LIZ() {
                RunnableC20105813ev runnableC20105813ev = this.LIZ.d;
                if (runnableC20105813ev != null) {
                    runnableC20105813ev.run();
                }
            }
        });
        if (this.b.LIZIZ()) {
            this.b.LIZJ();
            new RunnableC20105813ev(this).run();
        } else {
            this.d = new RunnableC20105813ev(this);
        }
    }

    public C20105713eu(ISimPlayer iSimPlayer, InterfaceC20105613et interfaceC20105613et, InterfaceC20076613aD interfaceC20076613aD) {
        super(iSimPlayer, interfaceC20105613et, interfaceC20076613aD);
    }
}
