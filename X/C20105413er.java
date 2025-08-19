package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.13er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20105413er {
    public final ISimPlayer LIZ;
    public final InterfaceC20105613et LIZIZ;
    public RunnableC20104913em LIZJ;
    public RunnableC20105213ep LIZLLL;
    public RunnableC20105513es LJ;
    public boolean LJFF;

    public final void LIZ(boolean z) {
        this.LJFF = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSurface: useForSharePlayer:");
        sb.append(this.LJFF);
        sb.append(", surfaceHolder.isSurfaceAvailable() = ");
        sb.append(this.LIZIZ.LIZIZ());
        StringBuilderCache.release(sb);
        if (this.LIZIZ.LIZIZ()) {
            new RunnableC20105513es(this).run();
        } else {
            this.LJ = new RunnableC20105513es(this);
        }
    }

    public C20105413er(ISimPlayer iSimPlayer, InterfaceC20105613et interfaceC20105613et) {
        this.LIZ = iSimPlayer;
        this.LIZIZ = interfaceC20105613et;
        interfaceC20105613et.LJ(new InterfaceC20177513qU() { // from class: X.13eq
            @Override // X.InterfaceC20177513qU
            public final void onSurfaceDestroy() {
            }

            @Override // X.InterfaceC20177513qU
            public final void LIZIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRefreshSurface: useForSharePlayer:");
                sb.append(this.LIZ.LJFF);
                StringBuilderCache.release(sb);
                C20105413er c20105413er = this.LIZ;
                c20105413er.LIZ(c20105413er.LJFF);
            }

            @Override // X.InterfaceC20177513qU
            public final void LIZ() {
                RunnableC20105513es runnableC20105513es;
                RunnableC20105513es runnableC20105513es2;
                RunnableC20104913em runnableC20104913em = this.LIZ.LIZJ;
                if (runnableC20104913em != null) {
                    runnableC20104913em.run();
                    this.LIZ.LIZJ = null;
                }
                C20105413er c20105413er = this.LIZ;
                if (c20105413er.LJFF && (runnableC20105513es2 = c20105413er.LJ) != null) {
                    runnableC20105513es2.run();
                    this.LIZ.LJ = null;
                }
                RunnableC20105213ep runnableC20105213ep = this.LIZ.LIZLLL;
                if (runnableC20105213ep != null) {
                    runnableC20105213ep.run();
                    this.LIZ.LIZLLL = null;
                }
                C20105413er c20105413er2 = this.LIZ;
                if (!c20105413er2.LJFF && (runnableC20105513es = c20105413er2.LJ) != null) {
                    runnableC20105513es.run();
                    this.LIZ.LJ = null;
                }
            }
        });
    }
}
