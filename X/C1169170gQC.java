package X;

import Y.AObjectS82S0200000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;

/* renamed from: X.0gQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169170gQC implements InterfaceC1169330gQS {
    public final Fragment LIZ;
    public final BulletContainerView LIZIZ;
    public final String LIZJ = "keyboardStatusChange";

    @Override // X.InterfaceC1169330gQS
    public final void removeListener() {
    }

    @Override // X.InterfaceC1169330gQS
    public final void LIZ() {
        Fragment fragment = this.LIZ;
        if (fragment != null) {
            SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
            FragmentActivity activity = fragment.getActivity();
            companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity).Al1().observe(fragment, new AObjectS82S0200000_26(fragment, this, 26), true);
        }
    }

    public C1169170gQC(ContainerIntermediateFragment containerIntermediateFragment, BulletContainerView bulletContainerView) {
        this.LIZ = containerIntermediateFragment;
        this.LIZIZ = bulletContainerView;
    }
}
