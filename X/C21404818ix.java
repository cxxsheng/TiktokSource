package X;

import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21404818ix extends AbstractC21404118iq {
    public C1567830qnC LJ;
    public final AObjectS181S0100000_44 LJFF = new AObjectS181S0100000_44(this, 150);

    @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<Long> c1673830tYA;
        super.release();
        C1567830qnC c1567830qnC = this.LJ;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
            c1673830tYA.removeObserver(this.LJFF);
        }
        this.LJ = null;
    }

    @Override // X.AbstractC21404118iq
    public final void LIZIZ(C146D provider) {
        C1673830tYA<Long> c1673830tYA;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Fragment fragment = provider.getFragment();
        if (fragment == null) {
            return;
        }
        C1567830qnC c1567830qnC = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1567830qnC = (C1567830qnC) viewModelProviderLIZ.get(C1567830qnC.class);
        }
        this.LJ = c1567830qnC;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
            c1673830tYA.observe(fragment, this.LJFF, false);
        }
        this.LIZLLL = new C21404918iy();
    }
}
