package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873290Y7o implements InterfaceC873080Y6t {
    public final SearchVideoView a;
    public final InterfaceC872300Y3t b;
    public final C0Y11 c;
    public final View d;
    public InterfaceC871950Y2k e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC873080Y6t
    public final InterfaceC871950Y2k LJJJJL() {
        return this.e;
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        LIZ().LJIIIIZZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        LIZ().LJIIIZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        LIZ().LJJLI();
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        LIZ().onDestroy();
    }

    public final C873300Y7p LIZ() {
        return (C873300Y7p) this.f.getValue();
    }

    @Override // X.InterfaceC873080Y6t
    public final C0Y82 LLJL() {
        return (C0Y82) this.g.getValue();
    }

    @Override // X.InterfaceC873080Y6t
    public final SearchVideoDataProvider T0() {
        return (SearchVideoDataProvider) this.h.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        LIZ().LJLJLLL(j);
    }

    @Override // X.InterfaceC873080Y6t
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        this.e = interfaceC871950Y2k;
        SearchVideoDataProvider searchVideoDataProviderT0 = T0();
        if (searchVideoDataProviderT0 != null) {
            searchVideoDataProviderT0.p = this.e;
        }
    }

    public C873290Y7o(SearchVideoView searchVideoView, LinearGradientDraweeView coverView, InterfaceC872300Y3t mContainerStatusProvider, a0 scrollManager, C0Y11 mPlayVideoObserver, View itemView) {
        SearchPlayerCore searchPlayerCore;
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = searchVideoView;
        this.b = mContainerStatusProvider;
        this.c = mPlayVideoObserver;
        this.d = itemView;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1062));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1061));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1060));
        if (searchVideoView != null) {
            InterfaceC872040Y2t core = searchVideoView.getCore();
            if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
                searchPlayerCore.setUseFitType(false);
            }
            SearchVideoDataProvider dataProvider = searchVideoView.getDataProvider();
            if (dataProvider != null) {
                dataProvider.n = LLJL();
            }
            SearchVideoDataProvider dataProvider2 = searchVideoView.getDataProvider();
            if (dataProvider2 != null) {
                dataProvider2.f12094m = scrollManager;
            }
            SearchVideoDataProvider dataProvider3 = searchVideoView.getDataProvider();
            if (dataProvider3 != null) {
                dataProvider3.k = mPlayVideoObserver;
            }
            SearchVideoDataProvider dataProvider4 = searchVideoView.getDataProvider();
            if (dataProvider4 != null) {
                dataProvider4.LJ(mContainerStatusProvider);
            }
            SearchVideoDataProvider dataProvider5 = searchVideoView.getDataProvider();
            if (dataProvider5 != null) {
                dataProvider5.LJFF(itemView);
            }
            SearchVideoDataProvider dataProvider6 = searchVideoView.getDataProvider();
            if (dataProvider6 != null) {
                dataProvider6.o = LIZ();
            }
            SearchVideoDataProvider dataProvider7 = searchVideoView.getDataProvider();
            if (dataProvider7 != null) {
                dataProvider7.p = this.e;
            }
            SearchVideoDataProvider dataProvider8 = searchVideoView.getDataProvider();
            if (dataProvider8 != null) {
                dataProvider8.v = "general_search";
            }
            searchVideoView.setMCoverView(coverView);
        }
    }
}
