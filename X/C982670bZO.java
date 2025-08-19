package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982670bZO {
    public final C983450bae LIZ;
    public final InterfaceC973680bKt LIZIZ;
    public final C984690bce LIZJ;
    public final LifecycleOwner LIZLLL;
    public InterfaceC984800bcp LJ;
    public final int LJFF;
    public final C980760bWJ LJI;
    public final C983130ba8 LJII;
    public final NearbyDiamondVM LJIIIIZZ;
    public final NearbyC2HomepageRequestViewModel LJIIIZ;
    public final C984610bcW LJIIJ;
    public final InterfaceC983250baK LJIIJJI;
    public InterfaceC982810bZc LJIIL;
    public final NearbyC2BridgeViewModel LJIILIIL;

    public C982670bZO(Fragment c2Fragment, C983450bae viewModel, InterfaceC973680bKt interfaceC973680bKt, C984690bce c984690bce, C990460blx lifecycleOwner, int i, String tabName, InterfaceC983250baK c2Ability) {
        interfaceC973680bKt.LJII();
        C980760bWJ c980760bWJ = (C980760bWJ) interfaceC973680bKt.LIZJ(C980760bWJ.class);
        C983130ba8 c983130ba8 = (C983130ba8) ViewModelProviders.of(interfaceC973680bKt.getFragment()).get(C983130ba8.class);
        NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(interfaceC973680bKt.getFragment());
        NearbyC2HomepageRequestViewModel feedRequestVM = C981910bYA.LIZ(interfaceC973680bKt.getFragment(), interfaceC973680bKt.getPageType());
        Intrinsics.checkNotNull(feedRequestVM);
        C984610bcW c984610bcWLIZ = C976310bP8.LIZ(interfaceC973680bKt.getFragment());
        NearbyC2BridgeViewModel nearbyC2BridgeViewModelLIZ = C982680bZP.LIZ(interfaceC973680bKt.getFragment(), interfaceC973680bKt.getPageType());
        Intrinsics.checkNotNullParameter(c2Fragment, "c2Fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(feedRequestVM, "feedRequestVM");
        Intrinsics.checkNotNullParameter(c2Ability, "c2Ability");
        this.LIZ = viewModel;
        this.LIZIZ = interfaceC973680bKt;
        this.LIZJ = c984690bce;
        this.LIZLLL = lifecycleOwner;
        this.LJ = null;
        this.LJFF = i;
        this.LJI = c980760bWJ;
        this.LJII = c983130ba8;
        this.LJIIIIZZ = nearbyDiamondVMLIZ;
        this.LJIIIZ = feedRequestVM;
        this.LJIIJ = c984610bcWLIZ;
        this.LJIIJJI = c2Ability;
        this.LJIIL = null;
        this.LJIILIIL = nearbyC2BridgeViewModelLIZ;
    }
}
