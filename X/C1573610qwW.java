package X;

import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573610qwW extends AbstractC21404118iq {
    public AdFeedUIControlVM LJ;
    public final AObjectS168S0100000_31 LJFF = new AObjectS168S0100000_31(this, 73);

    @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
    public final void release() {
        C1673830tYA<C1673230tXC> c1673830tYA;
        super.release();
        AdFeedUIControlVM adFeedUIControlVM = this.LJ;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.h) != null) {
            c1673830tYA.removeObserver(this.LJFF);
        }
        this.LJ = null;
    }

    @Override // X.AbstractC21404118iq
    public final void LIZIZ(C146D provider) {
        C1673830tYA<C1673230tXC> c1673830tYA;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Fragment fragment = provider.getFragment();
        if (fragment == null) {
            return;
        }
        AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragment);
        this.LJ = adFeedUIControlVMLIZ;
        if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.h) != null) {
            c1673830tYA.observe(fragment, this.LJFF, false);
        }
    }
}
