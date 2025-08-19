package X;

import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21404318is extends AbstractC21404118iq {
    public C1673720tXz LJ;
    public final AObjectS181S0100000_44 LJFF = new AObjectS181S0100000_44(this, 155);

    @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
        super.release();
        C1673720tXz c1673720tXz = this.LJ;
        if (c1673720tXz != null && (c1673830tYA = c1673720tXz.f) != null) {
            c1673830tYA.removeObserver(this.LJFF);
        }
        this.LJ = null;
    }

    @Override // X.AbstractC21404118iq
    public final void LIZIZ(C146D provider) {
        C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Fragment fragment = provider.getFragment();
        if (fragment == null) {
            return;
        }
        C1673720tXz c1673720tXz = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class);
        }
        this.LJ = c1673720tXz;
        if (c1673720tXz != null && (c1673830tYA = c1673720tXz.f) != null) {
            c1673830tYA.observe(fragment, this.LJFF, false);
        }
    }
}
