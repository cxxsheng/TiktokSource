package X;

import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573300qw1 extends AbstractC21404118iq {
    public C1572910qvO LJ;
    public final AObjectS168S0100000_31 LJFF = new AObjectS168S0100000_31(this, 75);

    @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<C1572950qvS> c1673830tYA;
        super.release();
        C1572910qvO c1572910qvO = this.LJ;
        if (c1572910qvO != null && (c1673830tYA = c1572910qvO.o) != null) {
            c1673830tYA.removeObserver(this.LJFF);
        }
        this.LJ = null;
    }

    @Override // X.AbstractC21404118iq
    public final void LIZIZ(C146D provider) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Fragment fragment = provider.getFragment();
        if (fragment == null) {
            return;
        }
        C1572910qvO c1572910qvO = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
        }
        this.LJ = c1572910qvO;
        if (c1572910qvO != null && (c1673830tYA = c1572910qvO.o) != null) {
            c1673830tYA.observe(fragment, this.LJFF, false);
        }
    }
}
