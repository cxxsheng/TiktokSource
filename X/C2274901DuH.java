package X;

import android.view.View;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1DuH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274901DuH extends AbstractC2274681Dtv {
    public final int LJIIJ;
    public final String LJIIJJI;
    public final InterfaceC2275021DuT LJIIL;

    @Override // X.AbstractC2274681Dtv
    public final void LIZIZ(boolean z) {
        final C2275281Dut c2275281DutLIZ;
        View view;
        if (!z || (c2275281DutLIZ = this.LJIIL.LIZ()) == null || (view = this.LIZ.getView()) == null) {
            return;
        }
        c2275281DutLIZ.LIZ(new Runnable() { // from class: X.1DuN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2274661Dtt.LJIIIZ.remove(this.a.LIZ);
            }
        });
        C2274661Dtt.LJIIIZ.put(this.LIZ, new C2275201Dul() { // from class: X.1DuP
            @Override // X.C2275201Dul
            public final void LIZ() {
                super.LIZ();
                c2275281DutLIZ.LIZIZ();
            }
        });
        c2275281DutLIZ.LJ(view);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2274901DuH(C2274661Dtt c2274661Dtt, int i, Scene scene, String str, InterfaceC2275021DuT interfaceC2275021DuT) {
        State state = State.RESUMED;
        State state2 = c2274661Dtt.LIZ.getState();
        super(c2274661Dtt, scene, i, str, state.value >= state2.value ? state2 : state, true, false, false);
        this.LJIIJ = i;
        this.LJIIJJI = str;
        this.LJIIL = interfaceC2275021DuT;
    }
}
