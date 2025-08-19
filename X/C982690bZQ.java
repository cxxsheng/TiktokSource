package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982690bZQ {
    public final Fragment LIZ;
    public final C983450bae LIZIZ;
    public final InterfaceC973680bKt LIZJ;
    public final C984690bce LIZLLL;
    public final LifecycleOwner LJ;
    public InterfaceC984800bcp LJFF;
    public final int LJI;
    public final NearbyContainerViewModel LJII;
    public final C980760bWJ LJIIIIZZ;
    public final C983130ba8 LJIIIZ;
    public final NearbyDiamondVM LJIIJ;
    public final NearbyC2HomepageRequestViewModel LJIIJJI;
    public final C984610bcW LJIIL;
    public final InterfaceC983250baK LJIILIIL;
    public C2Feed LJIILJJIL;
    public final List<NearbyC2CardData> LJIILL;
    public final NearbyC2FeedPlayStrategy LJIILLIIL;
    public boolean LJIIZILJ;
    public C985910bec LJIJ;
    public final NearbyC2BridgeViewModel LJIJI;

    public C982690bZQ(Fragment c2Fragment, C983450bae viewModel, InterfaceC973680bKt interfaceC973680bKt, C984690bce c984690bce, C990460blx lifecycleOwner, int i, String tabName, InterfaceC983250baK c2Ability, C2Feed c2Feed, List dataList, NearbyC2FeedPlayStrategy playStrategy) {
        NearbyContainerViewModel nearbyContainerViewModelLJII = interfaceC973680bKt.LJII();
        C980760bWJ c980760bWJ = (C980760bWJ) interfaceC973680bKt.LIZJ(C980760bWJ.class);
        C983130ba8 c983130ba8 = (C983130ba8) ViewModelProviders.of(interfaceC973680bKt.getFragment()).get(C983130ba8.class);
        NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(interfaceC973680bKt.getFragment());
        NearbyC2HomepageRequestViewModel feedRequestVM = C981910bYA.LIZ(interfaceC973680bKt.getFragment(), interfaceC973680bKt.getPageType());
        Intrinsics.checkNotNull(feedRequestVM);
        C984610bcW c984610bcWLIZ = C976310bP8.LIZ(interfaceC973680bKt.getFragment());
        ViewModelProviders.of(interfaceC973680bKt.getFragment()).get(C987930bhs.class);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModelLIZ = C982680bZP.LIZ(interfaceC973680bKt.getFragment(), interfaceC973680bKt.getPageType());
        Intrinsics.checkNotNullParameter(c2Fragment, "c2Fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(feedRequestVM, "feedRequestVM");
        Intrinsics.checkNotNullParameter(c2Ability, "c2Ability");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(playStrategy, "playStrategy");
        this.LIZ = c2Fragment;
        this.LIZIZ = viewModel;
        this.LIZJ = interfaceC973680bKt;
        this.LIZLLL = c984690bce;
        this.LJ = lifecycleOwner;
        this.LJFF = null;
        this.LJI = i;
        this.LJII = nearbyContainerViewModelLJII;
        this.LJIIIIZZ = c980760bWJ;
        this.LJIIIZ = c983130ba8;
        this.LJIIJ = nearbyDiamondVMLIZ;
        this.LJIIJJI = feedRequestVM;
        this.LJIIL = c984610bcWLIZ;
        this.LJIILIIL = c2Ability;
        this.LJIILJJIL = c2Feed;
        this.LJIILL = dataList;
        this.LJIILLIIL = playStrategy;
        this.LJIIZILJ = false;
        this.LJIJ = null;
        this.LJIJI = nearbyC2BridgeViewModelLIZ;
    }
}
