package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319820kLB implements QModel, InterfaceC2178808Yt {
    public final HotSpotDetailPageFragment a;
    public final FragmentActivity b;
    public final FeedParam c;
    public final HotSpotParam d;
    public final C0LMC e;
    public final HotSpotMainViewModel f;
    public final C1320070kLa g;
    public final C1319610kKq h;
    public final C1319720kL1 i;
    public final InterfaceC1319810kLA j;
    public final C1319830kLC k;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        return this.k;
    }

    public C1319820kLB(HotSpotDetailPageFragment fragment, FragmentActivity fragmentActivity, FeedParam feedParam, HotSpotParam hotspotParam, C0LMC detailFragmentPanel, HotSpotMainViewModel mainViewModel, C1320070kLa fopViewModel, C1319610kKq stateViewModel, C1319720kL1 quickViewModel, C1319890kLI awemeGetter) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(hotspotParam, "hotspotParam");
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(fopViewModel, "fopViewModel");
        Intrinsics.checkNotNullParameter(stateViewModel, "stateViewModel");
        Intrinsics.checkNotNullParameter(quickViewModel, "quickViewModel");
        Intrinsics.checkNotNullParameter(awemeGetter, "awemeGetter");
        this.a = fragment;
        this.b = fragmentActivity;
        this.c = feedParam;
        this.d = hotspotParam;
        this.e = detailFragmentPanel;
        this.f = mainViewModel;
        this.g = fopViewModel;
        this.h = stateViewModel;
        this.i = quickViewModel;
        this.j = awemeGetter;
        this.k = new C1319830kLC(this);
    }
}
