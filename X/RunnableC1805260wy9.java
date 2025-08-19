package X;

import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1805260wy9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1805310wyE a;
    public final /* synthetic */ C1805250wy8 b;

    @Override // java.lang.Runnable
    public final void run() {
        VideoInspireManager videoInspireManagerLIZ = VideoInspireManager.LJIIIZ.LIZ();
        InterfaceC1805310wyE interfaceC1805310wyE = this.a;
        C1805250wy8 c1805250wy8 = this.b;
        interfaceC1805310wyE.operateVideoAd(c1805250wy8.LIZIZ, c1805250wy8.LIZJ, new C1805280wyB(this, videoInspireManagerLIZ));
    }

    public RunnableC1805260wy9(C1805250wy8 c1805250wy8, InterfaceC1805310wyE interfaceC1805310wyE) {
        this.b = c1805250wy8;
        this.a = interfaceC1805310wyE;
    }
}
