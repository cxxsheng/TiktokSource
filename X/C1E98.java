package X;

import androidx.fragment.app.Fragment;

/* renamed from: X.1E98, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E98 implements InterfaceC2269311DlG {
    public final boolean LIZ;
    public final C2280761E8x LIZIZ;
    public int LIZJ;

    public final void LIZ() {
        boolean z;
        if (this.LIZJ > 0) {
            z = true;
        } else {
            z = false;
        }
        for (Fragment fragment : this.LIZIZ.LIZ.getFragments()) {
            fragment.setOnStartEnterTransitionListener(null);
            if (z && fragment.isPostponed()) {
                fragment.startPostponedEnterTransition();
            }
        }
        this.LIZIZ.LIZ.completeExecute(this.LIZIZ, this.LIZ, !z, true);
    }

    public C1E98(C2280761E8x c2280761E8x, boolean z) {
        this.LIZ = z;
        this.LIZIZ = c2280761E8x;
    }
}
