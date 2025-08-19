package X;

import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396930mLY extends MomentSyncPresenter implements ByteXGenericLifecycleObserver {
    public ViewGroup n;
    public String o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public C1396930mLY() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        Lifecycle lifecycle;
        this.d.mFeedContext.feedPlayerContext().LJJIJIL(this.l, false);
        Fragment fragment = this.g;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        QArchLiveData<Boolean> qArchLiveData;
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            this.d.mFeedContext.feedPlayerContext().LJJIJIL(this.l, true);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C1401650mTA c1401650mTA;
        QArchLiveData<Boolean> qArchLiveData;
        C1396940mLZ c1396940mLZLIZIZ;
        Fragment fragment = this.g;
        if (fragment != null && (c1401650mTA = this.a.LIZIZ) != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            InterfaceC1402700mUr interfaceC1402700mUr = this.a.LIZLLL;
            if (interfaceC1402700mUr != null && (c1396940mLZLIZIZ = interfaceC1402700mUr.LIZIZ()) != null && c1396940mLZLIZIZ.b && c1396940mLZLIZIZ.a.getValue() == null) {
                C979103lS.LIZ(c1396940mLZLIZIZ.a, fragment, new AObjectS166S0100000_29(this, 75));
            } else {
                Z();
            }
        }
    }

    public final void Z() {
        QArchLiveData<Boolean> qArchLiveData;
        String aid;
        QArchLiveData<Boolean> qArchLiveData2;
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            C1401650mTA c1401650mTA2 = this.a.LIZIZ;
            if ((c1401650mTA2 != null && (qArchLiveData2 = c1401650mTA2.g) != null && Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.TRUE)) || this.d.mFeedContext.feedPlayerContext().LIZIZ.checkIfShouldNotResumePlayP() || (this.a.LJI instanceof InterfaceC1400810mRo)) {
                return;
            }
            FeedPlayerContext feedPlayerContext = this.d.mFeedContext.feedPlayerContext();
            if (this.o == null) {
                Aweme aweme = this.l;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                this.o = aid;
                if (C21629519e6.LJJI(this.l)) {
                    feedPlayerContext.LJIIJ().LLIIJLIL().getConfigSetter().mute();
                }
                feedPlayerContext.LJJIJL(this.l, true, this.d.mFeedContext.getCurrentViewHolderP());
                return;
            }
            feedPlayerContext.LJJIL(this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pr2);
        this.n = viewGroup;
        float fLJ = MomentUtilsInnerKt.LJ();
        if (viewGroup != null) {
            viewGroup.setOutlineProvider(new C08J7(fLJ));
            viewGroup.setClipToOutline(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        View videoView;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        VerticalViewPager verticalViewPagerLJFF = this.d.mFeedContext.feedViewPagerContext().LJFF();
        MomentResizeUtil.LJ(this.n, verticalViewPagerLJFF, this.a.LJI);
        BaseFeedPlayerView feedPlayerView = this.d.getFeedPlayerAbility().getFeedPlayerView();
        if (feedPlayerView != null) {
            videoView = feedPlayerView.getVideoView();
        } else {
            videoView = null;
        }
        MomentResizeUtil.LJI(videoView, verticalViewPagerLJFF, this.a.LJI);
        ViewGroup viewGroup = this.n;
        float fLJ = MomentUtilsInnerKt.LJ();
        if (viewGroup != null) {
            viewGroup.setOutlineProvider(new C08J7(fLJ));
            viewGroup.setClipToOutline(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<PlayerEvent> qLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData2 = c1401650mTA.a) != null) {
            qArchLiveData2.observe(fragment, new C508140JpZ(new ALambdaS913S0100000_29(this, 198)));
        }
        fragment.getLifecycle().addObserver(this);
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData = c1401650mTA2.g) != null) {
            qArchLiveData.observe(fragment, new C508140JpZ(new ALambdaS913S0100000_29(this, 197)));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.p1) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 50));
        }
    }
}
