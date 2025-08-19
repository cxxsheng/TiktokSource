package X;

import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21331318Tc implements InterfaceC21422818lr {
    public final Function0<Long> LIZ;
    public AdFeedPlayerVM LIZIZ;
    public C1673740tY1 LIZJ;
    public Function0<Unit> LIZLLL;
    public final AObjectS181S0100000_44 LJ;

    @Override // X.InterfaceC21422818lr
    public final InterfaceC951730alU getParams() {
        return null;
    }

    @Override // X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1 = this.LIZJ;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
            c1673830tYA.removeObserver(this.LJ);
        }
        this.LIZJ = null;
        this.LIZIZ = null;
        this.LIZLLL = null;
    }

    public C21331318Tc(Function0<Long> showButtonSecondsMs) {
        Intrinsics.checkNotNullParameter(showButtonSecondsMs, "showButtonSecondsMs");
        this.LIZ = showButtonSecondsMs;
        this.LJ = new AObjectS181S0100000_44(this, 149);
    }

    @Override // X.InterfaceC21422818lr
    public final void LIZ(C146D provider, Function0<Unit> task) {
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZLLL = task;
        Fragment fragment = provider.getFragment();
        if (fragment != null) {
            AdFeedPlayerVM adFeedPlayerVM = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class);
            }
            this.LIZIZ = adFeedPlayerVM;
            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
            this.LIZJ = c1673740tY1LIZ;
            if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.d) != null) {
                c1673830tYA.observe(fragment, this.LJ, true);
            }
        }
    }
}
