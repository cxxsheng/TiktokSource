package X;

import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.experiment.FixSearchLeakExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671060tTh extends C0LMC {
    public boolean C2;
    public final C1397510mMU G2;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = FixSearchLeakExp.LIZ;
        if (((Boolean) FixSearchLeakExp.LIZ.getValue()).booleanValue()) {
            this.B = null;
            this.mViewModel = null;
        }
    }

    public final void u() {
        FragmentActivity fragmentActivity;
        if (AppMonitor.INSTANCE.isAppBackground() || getViewPager().getScrollState() != 0) {
            return;
        }
        if (C21629519e6.LJJJIL(getCurrentAweme()) && !this.C2) {
            return;
        }
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        Context context = getContext();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
        if (autoNextViewModelLIZ != null && !autoNextViewModelLIZ.Zk1()) {
            return;
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            Context context2 = getContext();
            if (context2 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context2;
            } else {
                fragmentActivity = null;
            }
            if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity)) {
                return;
            }
            Fragment fragment = getFragment();
            if (fragment != null) {
                List listLIZJ = C1328480kZ9.LIZ(fragment).LIZJ(InterfaceC1670850tTM.class);
                if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                    Iterator it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC1670850tTM) it.next()).canMoveToNext()) {
                            return;
                        }
                    }
                }
            }
            DialogShowingManager dialogShowingManager = this.mDialogShowingManager;
            if (dialogShowingManager != null && dialogShowingManager.isSharePanelShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager2 = this.mDialogShowingManager;
            if (dialogShowingManager2 != null && dialogShowingManager2.isLongPressLayerShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager3 = this.mDialogShowingManager;
            if (dialogShowingManager3 != null && dialogShowingManager3.isPadControlPlaySpeedShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager4 = this.mDialogShowingManager;
            if (dialogShowingManager4 != null && dialogShowingManager4.isDownloadDialogShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager5 = this.mDialogShowingManager;
            if (dialogShowingManager5 != null && dialogShowingManager5.isDownloadedVideoShareDialogShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager6 = this.mDialogShowingManager;
            if (dialogShowingManager6 != null && dialogShowingManager6.isPrivacyDialogShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager7 = this.mDialogShowingManager;
            if (dialogShowingManager7 != null && dialogShowingManager7.isSwipeUpGuideShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager8 = this.mDialogShowingManager;
            if (dialogShowingManager8 != null && dialogShowingManager8.isCoCreatorPanelShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager9 = this.mDialogShowingManager;
            if (dialogShowingManager9 != null && dialogShowingManager9.isAnyDanmakuPanelShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager10 = this.mDialogShowingManager;
            if (dialogShowingManager10 != null && dialogShowingManager10.isPadSplitScreenDialogShowing(true)) {
                return;
            }
            DialogShowingManager dialogShowingManager11 = this.mDialogShowingManager;
            if (dialogShowingManager11 != null && dialogShowingManager11.isVideoAnalPanelShowing(true)) {
                return;
            }
        }
        if (getAdapter().getCount() - 1 > getCurIndex()) {
            getViewPager().setCanTouch(false);
            getViewPager().setDisableScroll(true);
            setEnterMethodValue("slide");
            getViewPager().LJJIL(getViewPager().getCurrentItem() + 1, true);
        }
    }

    @Override // X.C0LMC
    public final void LLZZZIL(List<Aweme> list) {
        super.LLZZZIL(list);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mMU] */
    public C1671060tTh(FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.G2 = new FeedPlayContextObserver() { // from class: X.0mMU
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.F0;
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
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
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
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a.u();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // X.C0LMC
    public final int LLLLIILLL(List<Aweme> list) {
        if (list == null) {
            return -1;
        }
        C1694890u68.LIZLLL((Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list));
        return super.LLLLIILLL(list);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        getViewPager().LJIIIZ(new C1979607iR() { // from class: X.085h
            @Override // X.C1979607iR, X.InterfaceC2287261EXx
            public final void onCurrentPageDataChanged() {
                VideoItemParams videoItemParams;
                C1025120cfr c1025120cfr;
                QLiveData<String> qLiveData;
                C1671060tTh c1671060tTh = this.a;
                IFeedViewHolder curFeedViewHolder = c1671060tTh.getCurFeedViewHolder();
                if (curFeedViewHolder != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                    c1671060tTh.C2 = !C21629519e6.LJJJIL(c1671060tTh.getCurrentAweme());
                    FeedItemFragmentVM feedVM = curFeedViewHolder.getFeedVM();
                    if (feedVM != null && (qLiveData = feedVM.P3) != null) {
                        qLiveData.observe(c1025120cfr, new AObserverS238S0100000_4(c1671060tTh, 99));
                    }
                }
            }
        });
        getFeedContext();
        FeedPlayerContext feedPlayerContext = feedPlayerContext();
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        feedPlayerContext.observer(fragment, this.G2);
    }
}
