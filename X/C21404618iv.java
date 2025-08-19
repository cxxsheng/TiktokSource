package X;

import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21404618iv extends AbstractC21404118iq {
    public boolean LJ;
    public boolean LJFF;
    public AdFeedPlayerVM LJI;
    public C1673720tXz LJII;
    public final AObjectS181S0100000_44 LJIIIIZZ = new AObjectS181S0100000_44(this, 159);
    public final AObjectS181S0100000_44 LJIIIZ = new AObjectS181S0100000_44(this, BalanceExecutionNormalLow.ID);

    @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.release();
        C1673720tXz c1673720tXz = this.LJII;
        if (c1673720tXz != null && (c1673830tYA2 = c1673720tXz.a) != null) {
            c1673830tYA2.removeObserver(this.LJIIIIZZ);
        }
        this.LJII = null;
        AdFeedPlayerVM adFeedPlayerVM = this.LJI;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.d) != null) {
            c1673830tYA.removeObserver(this.LJIIIZ);
        }
        this.LJI = null;
        this.LJ = false;
        this.LJFF = false;
    }

    @Override // X.AbstractC21404118iq
    public final void LIZIZ(C146D provider) {
        C1673720tXz c1673720tXz;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Fragment fragment = provider.getFragment();
        if (fragment == null) {
            return;
        }
        AdFeedPlayerVM adFeedPlayerVM = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class);
        } else {
            c1673720tXz = null;
        }
        this.LJII = c1673720tXz;
        if (c1673720tXz != null && (c1673830tYA2 = c1673720tXz.a) != null) {
            c1673830tYA2.observe(fragment, this.LJIIIIZZ, false);
        }
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(provider.getFragment(), null, true);
        if (viewModelProviderLIZ2 != null) {
            adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ2.get(AdFeedPlayerVM.class);
        }
        this.LJI = adFeedPlayerVM;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.d) != null) {
            c1673830tYA.observe(fragment, this.LJIIIZ, false);
        }
    }
}
