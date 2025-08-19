package X;

import Y.AObjectS151S0100000_13;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.DisallowInterceptRelativeLayout;
import com.ss.android.ugc.aweme.feed.ui.DisallowInterceptRelativeLayout2;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.pinch.experiment.PinchEnableSlideExp;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659030tAI extends C1231970i3U {
    public final AObjectS170S0100000_33 C2;
    public final AObjectS170S0100000_33 G2;
    public PinchDetailFeedParam b2;
    public ImageView g2;
    public View p2;
    public View u2;
    public IPinchViewModel v2;
    public QPlayVM x2;
    public final AObjectS170S0100000_33 y2;

    @Override // X.C1231970i3U
    public final boolean LLL() {
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        return false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final DmtStatusView getStatusViewSafely(boolean z) {
        return null;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C1231970i3U
    public final void LLLLLLZZ() {
        super.LLLLLLZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final IFeedViewHolder getCurViewHolder() {
        return super.getCurViewHolder();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onPause() {
        if (feedPlayerContext().LJIJI(getCurrentAweme())) {
            C1658870tA2.LJIIJ = true;
        } else {
            C1658870tA2.LJIIJ = false;
        }
        super.onPause();
    }

    public final IFeedViewHolder LLLZZ() {
        if (AggregatedPlayerRefactorExperiment.LIZJ(super.getCurViewHolder())) {
            return getCurFeedViewHolder();
        }
        if (C21621719cq.LJJ(getCurFeedViewHolder())) {
            IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
            if (curFeedViewHolder != null) {
                return curFeedViewHolder.getCurrentViewHolder();
            }
            return null;
        }
        return getCurFeedViewHolder();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    @kotlin.Deprecated(message = "播控标准化重构后，不要直接访问BaseFeedPlayerView，推荐通过videoItemParams#feedPlayerAbility操作播放器")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1674120tYd LLLZLZ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r3.getCurFeedViewHolder()
            boolean r0 = X.C21621719cq.LJJ(r0)
            r2 = 0
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r3.getCurFeedViewHolder()
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolder()
        L15:
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r1 = r0.mBaseFeedPlayerView
        L1f:
            boolean r0 = r1 instanceof X.C1674120tYd
            if (r0 == 0) goto L2d
            X.0tYd r1 = (X.C1674120tYd) r1
            return r1
        L26:
            r1 = r2
            goto L1f
        L28:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r3.getCurFeedViewHolder()
            goto L15
        L2d:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r3.getCurFeedViewHolder()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r0 = r0.mBaseFeedPlayerView
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.LIZJ()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r1 = r0.mBaseFeedPlayerView
        L4b:
            boolean r0 = r1 instanceof X.C1674120tYd
            if (r0 == 0) goto L52
            r2 = r1
            X.0tYd r2 = (X.C1674120tYd) r2
        L52:
            return r2
        L53:
            r1 = r2
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1659030tAI.LLLZLZ():X.0tYd");
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        VideoItemParams videoItemParams;
        IFeedPlayerAbility feedPlayerAbility;
        FeedItemFragmentVM feedVM;
        MutableLiveData<Boolean> mutableLiveData;
        super.onPageSelected();
        View view = this.u2;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View view3 = this.u2;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view2 = view3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j8a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        IPinchViewModel iPinchViewModel = this.v2;
        if (iPinchViewModel != null && iPinchViewModel.qr()) {
            if (AggregatedPlayerRefactorExperiment.LJFF()) {
                InterfaceC1657860t8P interfaceC1657860t8P = this.mStoryFeedViewModel;
                if (interfaceC1657860t8P != null) {
                    Fragment fragment = getFragment();
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    interfaceC1657860t8P.CK0(fragment, this.C2);
                }
            } else {
                IFeedViewHolder iFeedViewHolderLLLZZ = LLLZZ();
                if (iFeedViewHolderLLLZZ != null && (feedVM = iFeedViewHolderLLLZZ.getFeedVM()) != null && (mutableLiveData = feedVM.Q5) != null) {
                    mutableLiveData.observe(getFragment(), this.y2);
                }
            }
            InterfaceC1657860t8P interfaceC1657860t8P2 = this.mStoryFeedViewModel;
            if (interfaceC1657860t8P2 != null) {
                Fragment fragment2 = getFragment();
                Intrinsics.checkNotNullExpressionValue(fragment2, "getFragment(...)");
                interfaceC1657860t8P2.fs(fragment2, this.G2);
            }
        }
        InterfaceC20176913qO interfaceC20176913qO = new InterfaceC20176913qO() { // from class: X.0tAJ
            public int a;

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                throw null;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                this.b.LLLZZIL(this);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                Aweme aweme;
                if (this.a == 1) {
                    View view4 = this.b.p2;
                    String newSourceId = null;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCoverBg");
                        view4 = null;
                    }
                    final C1659030tAI c1659030tAI = this.b;
                    TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0tAK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!C21629519e6.LJJJIL(c1659030tAI.getCurrentAweme())) {
                                View view5 = c1659030tAI.p2;
                                if (view5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCoverBg");
                                    view5 = null;
                                }
                                view5.setVisibility(8);
                            }
                        }
                    });
                    FeedPlayerContext feedPlayerContext = this.b.feedPlayerContext();
                    IFeedViewHolder curViewHolder = this.b.getCurViewHolder();
                    if (curViewHolder != null && (aweme = curViewHolder.getAweme()) != null) {
                        newSourceId = aweme.getNewSourceId();
                    }
                    ((PlayerControllerV2) feedPlayerContext.LIZIZ.mPlayerController).l.onRenderFirstFrameFromResume(newSourceId);
                    this.b.LLLZZIL(this);
                }
                this.a++;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                onSurfaceTextureUpdated(surfaceTexture);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                boolean zRU0 = false;
                this.a = 0;
                C1659080tAN.LIZ(System.currentTimeMillis(), "on_surface_available");
                IPinchViewModel iPinchViewModel2 = this.b.v2;
                if (iPinchViewModel2 != null && iPinchViewModel2.qr()) {
                    C1659030tAI c1659030tAI = this.b;
                    if (c1659030tAI.mPlayStateHelper.LIZ == 3) {
                        String eventType = c1659030tAI.getEventType();
                        IPinchViewModel iPinchViewModel3 = this.b.v2;
                        if (iPinchViewModel3 != null) {
                            zRU0 = iPinchViewModel3.rU0();
                        }
                        C1659080tAN.LIZIZ(eventType, true, zRU0);
                    }
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        if (!AggregatedPlayerRefactorExperiment.LIZJ(getCurFeedViewHolder())) {
            C1674120tYd c1674120tYdLLLZLZ = LLLZLZ();
            if (c1674120tYdLLLZLZ != null) {
                c1674120tYdLLLZLZ.LIZ(interfaceC20176913qO);
                return;
            }
            return;
        }
        IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
        if (curFeedViewHolder == null || (videoItemParams = curFeedViewHolder.getVideoItemParams()) == null || (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) == null) {
            return;
        }
        feedPlayerAbility.LJ(interfaceC20176913qO);
    }

    @Override // X.C1231970i3U
    public final void onResumeVideoPlay(C1080450e76 c1080450e76) {
        super.onResumeVideoPlay(c1080450e76);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadError(Exception exc) {
        super.showLoadError(exc);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean canPlayOnVideoReady(Aweme aweme) {
        PinchDetailFeedParam pinchDetailFeedParam = this.b2;
        if (!pinchDetailFeedParam.o) {
            pinchDetailFeedParam.o = true;
            PlayStatusHelper playStatusHelper = this.mPlayStateHelper;
            if (playStatusHelper != null) {
                playStatusHelper.LIZ = 3;
                return false;
            }
            return false;
        }
        FeedPinchService.INSTANCE.setSlidesLoopingBeforePinchPage(true);
        return super.canPlayOnVideoReady(aweme);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleVideoEvent(C21629419e5 c21629419e5) {
        super.handleVideoEvent(c21629419e5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleVideoEvent ");
        sb.append(Integer.valueOf(c21629419e5.LIZ));
        StringBuilderCache.release(sb);
    }

    public final void LLLZZIL(InterfaceC20176913qO interfaceC20176913qO) {
        VideoItemParams videoItemParams;
        IFeedPlayerAbility feedPlayerAbility;
        if (!AggregatedPlayerRefactorExperiment.LIZJ(getCurFeedViewHolder())) {
            C1674120tYd c1674120tYdLLLZLZ = LLLZLZ();
            if (c1674120tYdLLLZLZ != null) {
                c1674120tYdLLLZLZ.LJJIFFI(interfaceC20176913qO);
                return;
            }
            return;
        }
        IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
        if (curFeedViewHolder == null || (videoItemParams = curFeedViewHolder.getVideoItemParams()) == null || (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) == null) {
            return;
        }
        feedPlayerAbility.LJII(interfaceC20176913qO);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Aweme aweme = this.b2.w;
        if (aweme != null && aweme.isSeriesAweme() && ABManager.getInstance().getIntValue(true, "playlet_pinch_view_exit_mob_play_time", 31744, 0) == 1) {
            setReportPlayTimeWhenFinishingWithSharedPlayer(true);
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        boolean zRU0;
        super.onVideoPlayerEvent(c871930Y2i);
        if (c871930Y2i != null) {
            if (c871930Y2i.LIZJ == 5 || c871930Y2i.LIZJ == 3) {
                IPinchViewModel iPinchViewModel = this.v2;
                if (iPinchViewModel != null && iPinchViewModel.qr()) {
                    C1659080tAN.LIZ(System.currentTimeMillis(), "launch_surface_render");
                    String eventType = getEventType();
                    IPinchViewModel iPinchViewModel2 = this.v2;
                    if (iPinchViewModel2 != null) {
                        zRU0 = iPinchViewModel2.rU0();
                    } else {
                        zRU0 = false;
                    }
                    C1659080tAN.LIZIZ(eventType, false, zRU0);
                }
                IPinchViewModel iPinchViewModel3 = this.v2;
                if (iPinchViewModel3 != null) {
                    iPinchViewModel3.OG(false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryResumePlay(Aweme aweme, boolean z) {
        super.tryResumePlay(aweme, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659030tAI(PinchDetailFeedParam pinchParam, FeedParam param) {
        super(param);
        Intrinsics.checkNotNullParameter(pinchParam, "pinchParam");
        Intrinsics.checkNotNullParameter(param, "param");
        this.b2 = pinchParam;
        ScreenUtils.getScreenHeight(getContext());
        this.y2 = new AObjectS170S0100000_33(this, 423);
        this.C2 = new AObjectS170S0100000_33(this, 424);
        this.G2 = new AObjectS170S0100000_33(this, 425);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        String aid;
        super.onRefreshResult(list, z);
        if (PinchEnableSlideExp.LIZ()) {
            getFeedContext();
            IFeedDataContext iFeedDataContextFeedDataContext = feedDataContext();
            Aweme aweme = this.b2.w;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            int awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid);
            getFeedContext();
            feedViewPagerContext().LJIILJJIL(awemePosition);
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        C1680020ti9 c1680020ti9;
        FragmentActivity fragmentActivity3;
        IPinchViewModel iPinchViewModel;
        int fullScreenHeight;
        String aid;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNull(view);
        this.u2 = view;
        Activity activity = getActivity();
        String aid2 = null;
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            this.x2 = (QPlayVM) ViewModelProviders.of(getFragment()).get(QPlayVM.class);
            IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivity, this.param.getEventType());
            this.v2 = pinchViewModel;
            if (pinchViewModel != null) {
                pinchViewModel.Jp();
            }
            IPinchViewModel iPinchViewModel2 = this.v2;
            if (iPinchViewModel2 != null) {
                iPinchViewModel2.OG(true);
            }
            AbstractC21647719h2 scrollSwitchStateManager = getScrollSwitchStateManager(fragmentActivity);
            PinchDetailFeedParam pinchDetailFeedParam = this.b2;
            String str = pinchDetailFeedParam.a;
            String str2 = "pinch_detail";
            if (str == null) {
                str = "pinch_detail";
            }
            String str3 = pinchDetailFeedParam.e;
            if (str3 != null) {
                str2 = str3;
            }
            scrollSwitchStateManager.Il1("page_feed", new TabRouteConfig(str, str2, "PinchDetailFeedPanel_onViewCreated", 0));
        }
        super.onViewCreated(view, bundle);
        View view2 = this.u2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.u2;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4d5_res_0x7f0ac54e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        PinchDetailFeedParam pinchDetailFeedParam2 = this.b2;
        final Bitmap bitmap = pinchDetailFeedParam2.A;
        if (bitmap != null && !bitmap.isRecycled()) {
            final ImageView imageView = this.g2;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoCover");
                imageView = null;
            }
            View view4 = this.p2;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoCoverBg");
                view4 = null;
            }
            view4.setVisibility(0);
            PinchDetailFeedParam pinchDetailFeedParam3 = this.b2;
            if (pinchDetailFeedParam3.h > 0 && pinchDetailFeedParam3.i > 0 && (layoutParams = imageView.getLayoutParams()) != null) {
                layoutParams.width = pinchDetailFeedParam3.h;
                layoutParams.height = pinchDetailFeedParam3.i;
                C1214150hak.LJIIIIZZ(imageView, (int) pinchDetailFeedParam3.g);
            }
            C1656050t5U.LIZIZ(pinchDetailFeedParam3, imageView, new Runnable() { // from class: X.0QMt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(bitmap);
                }
            });
            Aweme aweme = pinchDetailFeedParam3.w;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C1363840lUB c1363840lUB = new C1363840lUB(aid);
            c1363840lUB.LIZIZ = Float.valueOf(pinchDetailFeedParam3.g);
            c1363840lUB.LIZJ = pinchDetailFeedParam3.l;
            IPinchViewModel iPinchViewModel3 = this.v2;
            if (iPinchViewModel3 != null) {
                iPinchViewModel3.pS(c1363840lUB);
            }
            IPinchViewModel iPinchViewModel4 = this.v2;
            if (iPinchViewModel4 != null) {
                iPinchViewModel4.mG0();
            }
        }
        PinchDetailFeedParam pinchDetailFeedParam4 = this.b2;
        if (pinchDetailFeedParam4 != null && pinchDetailFeedParam4.j > 0) {
            if (Build.VERSION.SDK_INT >= 24 && getActivity().isInMultiWindowMode()) {
                fullScreenHeight = 0;
            } else {
                fullScreenHeight = ScreenUtils.getFullScreenHeight(getActivity()) - pinchDetailFeedParam4.j;
                if (IRelatedVideoService.Companion.get().LJIIJJI(getEventType())) {
                    fullScreenHeight -= ScreenUtils.getStatusBarHeight();
                }
            }
            View view5 = this.u2;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view5 = null;
            }
            C1214150hak.LJFF(view5, fullScreenHeight);
        }
        if (!pinchDetailFeedParam2.o && (iPinchViewModel = this.v2) != null) {
            iPinchViewModel.ze1(C1658870tA2.LIZ);
        }
        C1658870tA2.LIZ = null;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        Activity activity2 = getActivity();
        if ((activity2 instanceof FragmentActivity) && (fragmentActivity3 = (FragmentActivity) activity2) != null) {
            View view6 = this.u2;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view6 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4tz_res_0x7f0ac7ce);
            ViewOnTouchListenerC1661210tDo viewOnTouchListenerC1661210tDo = new ViewOnTouchListenerC1661210tDo(fragmentActivity3, getEventType(), this);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof DisallowInterceptRelativeLayout) {
                ((DisallowInterceptRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).setOnPinchFlingInterceptor(viewOnTouchListenerC1661210tDo);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof DisallowInterceptRelativeLayout2) {
                ((DisallowInterceptRelativeLayout2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).setOnPinchFlingInterceptor(viewOnTouchListenerC1661210tDo);
            }
        }
        IPinchViewModel iPinchViewModel5 = this.v2;
        if (iPinchViewModel5 != null) {
            iPinchViewModel5.Da0(getFragment(), new AObjectS170S0100000_33(this, 426));
        }
        IPinchViewModel iPinchViewModel6 = this.v2;
        if (iPinchViewModel6 != null) {
            iPinchViewModel6.KC(getFragment(), new AObjectS170S0100000_33(this, 427));
        }
        QPlayVM qPlayVM = this.x2;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.g) != null) {
            c1680020ti9.observe(getFragment().getViewLifecycleOwner(), new AObjectS170S0100000_33(this, 428));
        }
        IPinchViewModel iPinchViewModel7 = this.v2;
        if (iPinchViewModel7 != null) {
            iPinchViewModel7.TI0(getFragment(), new AObjectS151S0100000_13(this, 122));
        }
        if (PinchEnableSlideExp.LIZ()) {
            getFeedContext();
            feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0tpF
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str4, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str4, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.B0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    C1659030tAI c1659030tAI = this.a;
                    if (c1659030tAI.b2.x != null) {
                        c1659030tAI.getFeedContext();
                        c1659030tAI.feedPlayerContext().LJJIIZI(C19892812lf.LJI, true);
                    }
                    C1659030tAI c1659030tAI2 = this.a;
                    if (c1659030tAI2.b2.y != null) {
                        c1659030tAI2.getFeedContext();
                        c1659030tAI2.feedPlayerContext().LJJIIZI(C19892812lf.LJI, false);
                    }
                    C1659030tAI c1659030tAI3 = this.a;
                    c1659030tAI3.getFeedContext();
                    c1659030tAI3.feedPlayerContext().removeObserverForever(this);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str4) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str4);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str4, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        int iLJIIJJI = C14HE.LJIIJJI();
        int i = C14HE.LJIJ;
        if (iLJIIJJI > 0) {
            this.mTopSpace.setVisibility(0);
            this.mTopSpace.getLayoutParams().height = iLJIIJJI;
        }
        if (i > 0) {
            this.mBottomSpace.setVisibility(0);
            this.mBottomSpace.getLayoutParams().height = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PinchDetail set bottomHeight: ");
            sb.append(i);
            ALog.i("MainPage_BottomSpace", StringBuilderCache.release(sb));
        }
        Activity activity3 = getActivity();
        if ((activity3 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activity3) != null) {
            C1656390t62 c1656390t62 = (C1656390t62) ViewModelProviders.of(fragmentActivity2).get(C1656390t62.class);
            if (!C1669500tRB.LIZJ(this.b2.w, getEventType())) {
                c1656390t62.a.setValue(new Triple<>(null, null, Float.valueOf(1.0f)));
                return;
            }
            PinchDetailFeedParam pinchDetailFeedParam5 = this.b2;
            float f = pinchDetailFeedParam5.u;
            if (C21629519e6.LJJLIIIJLJLI(pinchDetailFeedParam5.w)) {
                Aweme aweme2 = pinchDetailFeedParam5.z;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
            } else {
                Aweme aweme3 = pinchDetailFeedParam5.w;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                }
            }
            c1656390t62.a.setValue(new Triple<>(aid2, pinchDetailFeedParam5.c, Float.valueOf(f)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void mobScroll(boolean z, Aweme aweme, Aweme aweme2, int i, int i2) {
        if (!PinchEnableSlideExp.LIZ()) {
            super.mobScroll(z, aweme, aweme2, i, i2);
        }
    }
}
