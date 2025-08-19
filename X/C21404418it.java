package X;

import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21404418it extends AbstractC21404118iq {
    public C1673740tY1 LJ;
    public final AObjectS181S0100000_44 LJFF = new AObjectS181S0100000_44(this, 154);

    @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<Boolean> c1673830tYA;
        super.release();
        C1673740tY1 c1673740tY1 = this.LJ;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
            c1673830tYA.removeObserver(this.LJFF);
        }
        this.LJ = null;
    }

    @Override // X.AbstractC21404118iq
    public final void LIZIZ(C146D provider) {
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Fragment fragment = provider.getFragment();
        if (fragment == null) {
            return;
        }
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
        this.LJ = c1673740tY1LIZ;
        if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.d) != null) {
            c1673830tYA.observe(fragment, this.LJFF, false);
        }
    }
}
