package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1DuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274921DuJ extends AbstractC2274681Dtv {
    public final InterfaceC2275021DuT LJIIJ;
    public final boolean LJIIJJI;
    public final View LJIIL;
    public final ViewGroup LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;

    @Override // X.AbstractC2274681Dtv
    public final void LIZIZ(boolean z) {
        if (!z || !this.LJIILJJIL) {
            return;
        }
        this.LJIILL = this.LJIIL.getVisibility();
        this.LJIIL.setVisibility(0);
    }

    @Override // X.AbstractC2274681Dtv
    public final void LIZJ(boolean z) {
        final C2275281Dut c2275281DutLIZ;
        if (!z || !this.LJIIJJI || (c2275281DutLIZ = this.LJIIJ.LIZ()) == null) {
            return;
        }
        if (this.LJIILIIL != null && (this.LJIIL.getWidth() == 0 || this.LJIIL.getHeight() == 0)) {
            return;
        }
        c2275281DutLIZ.LIZ(new Runnable() { // from class: X.1DuL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2274661Dtt.LJIIIZ.remove(this.a.LIZ);
                C2274921DuJ c2274921DuJ = this.a;
                c2274921DuJ.LJIILIIL.endViewTransition(c2274921DuJ.LJIIL);
                C2274921DuJ c2274921DuJ2 = this.a;
                c2274921DuJ2.LJIIL.setVisibility(c2274921DuJ2.LJIILL);
            }
        });
        C2274661Dtt.LJIIIZ.put(this.LIZ, new C2275201Dul() { // from class: X.1DuR
            @Override // X.C2275201Dul
            public final void LIZ() {
                super.LIZ();
                c2275281DutLIZ.LIZIZ();
            }
        });
        this.LJIILIIL.startViewTransition(this.LJIIL);
        c2275281DutLIZ.LJ(this.LJIIL);
        this.LJIILJJIL = true;
    }

    public C2274921DuJ(C2274661Dtt c2274661Dtt, Scene scene, InterfaceC2275021DuT interfaceC2275021DuT) {
        boolean z;
        super(c2274661Dtt, scene, -1, null, State.NONE, false, false, true);
        this.LJIIJ = interfaceC2275021DuT;
        if (scene.getView() != null && scene.getView().getParent() != null) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIJJI = z;
        if (z) {
            View view = scene.getView();
            this.LJIIL = view;
            this.LJIILIIL = (ViewGroup) view.getParent();
        } else {
            this.LJIIL = null;
            this.LJIILIIL = null;
        }
    }
}
