package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0T0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class RunnableC744120T0t implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C744060T0n a;

    @Override // java.lang.Runnable
    public final void run() {
        boolean hasReadTextAudio;
        C744060T0n c744060T0n = this.a;
        c744060T0n.LJIIIIZZ = false;
        C744010T0i c744010T0i = c744060T0n.LJIILLIIL;
        if (c744010T0i != null) {
            c744010T0i.invalidate();
        }
        C744060T0n c744060T0n2 = this.a;
        if (c744060T0n2.LJIILLIIL.getData() != null) {
            hasReadTextAudio = c744060T0n2.LJIILLIIL.getData().getHasReadTextAudio();
        } else {
            hasReadTextAudio = false;
        }
        InterfaceC744190T1a interfaceC744190T1a = this.a.LJIJI;
        if (interfaceC744190T1a != null) {
            ((C744090T0q) interfaceC744190T1a).LIZ(false, true, hasReadTextAudio);
        }
    }

    public RunnableC744120T0t(C744060T0n c744060T0n) {
        this.a = c744060T0n;
    }
}
