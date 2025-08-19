package X;

import Y.AConsumerS270S0200000_4;
import Y.AObserverS263S0100000_33;
import Y.ARunnableS77S0300000_4;
import Y.ARunnableS83S0300000_27;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.exp.HpFeedTopViewBgOpt;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.common.widget.SurfaceViewAnchorContainer;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.ColdStartFeedAdaptionAB;
import com.ss.android.ugc.aweme.experiment.FeedFirstPlayOpt;
import com.ss.android.ugc.aweme.experiment.FeedTryPlayTimingOpt;
import com.ss.android.ugc.aweme.experiment.ReduceInvalidateOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.controller.refactor.impl.PlayConditionComponent;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.experiment.DoubleClickTouchEventSendExp;
import com.ss.android.ugc.aweme.feed.experiment.MixSlideOptConfigSettings;
import com.ss.android.ugc.aweme.feed.experiment.TryPlayDelayOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.FeedSharePlayerViewModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.FeedPanelPlayerService;
import com.ss.android.ugc.aweme.feed.panel.ab.FixFirstVideoCannotPause;
import com.ss.android.ugc.aweme.feed.panel.ab.HandlePlayCorrentPlayState;
import com.ss.android.ugc.aweme.feed.panel.ab.PlayerControllerNPEFix;
import com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.feedoverscroll.OverScrollLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.settings.LiveDetailPageShowLiveRepeatOpt;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService;
import com.ss.android.ugc.aweme.ug.guide.SwipeUpGuideServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.aweme.video.simplayer.legacy.FeedPlayWhenIdleExperiment;
import com.ss.android.ugc.aweme.video.simplayer.legacy.FeedPlayWhenIdleTimeOffsetExperiment;
import com.ss.android.ugc.aweme.video.simplayer.legacy.FeedPlayWhenIdleWithPreloadLimitExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0tyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1690370tyq extends C1979107iM {
    public C20013813Cj LJJ;
    public IPlayerManager LJJI;
    public InterfaceC1969607gp LJJIFFI;
    public int LJJII;
    public IFeedViewHolder LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public int LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public QPlayVM LJJIJIIJI;
    public C1656960t6x LJJIJIIJIL;
    public C1232910i50 LJJIJIL;
    public final InterfaceC1690510tz4 LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;
    public boolean LJJJ;
    public InterfaceC1690520tz5 LJJJI;
    public boolean LJJJIL;
    public boolean LJJJJ;
    public final AtomicBoolean LJJJJI;

    @Override // X.C1979107iM
    public final void LJJIJIL() {
    }

    @Override // X.C1979107iM
    public final boolean LJIILIIL() {
        return this.LIZ.isPanelResumed();
    }

    @Override // X.C1979107iM
    public final void LIZ() {
        PreloadStrategyConfig preloadStrategyConfig;
        C20013813Cj c20013813Cj = this.LJJ;
        if (c20013813Cj != null && (preloadStrategyConfig = c20013813Cj.LIZIZ) != null) {
            preloadStrategyConfig.clearFlag();
        }
    }

    @Override // X.C1979107iM
    public final void LJJIII() {
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIIZI();
        }
    }

    @Override // X.C1979107iM
    public final ManualResolution LJ() {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp == null || (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null) {
            return null;
        }
        return c09drLJ.LJI();
    }

    @Override // X.C1979107iM
    public final ManualResolution[] LJIIIIZZ() {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp == null || (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null) {
            return null;
        }
        return c09drLJ.LJII();
    }

    @Override // X.C1979107iM
    public final void LJJI() {
        IFeedPanelPlayerService iFeedPanelPlayerService = this.LJIILIIL;
        if (iFeedPanelPlayerService != null && iFeedPanelPlayerService.LIZ(C21621719cq.LIZJ(LIZLLL()))) {
            LJJIIJ(false);
        }
    }

    @Override // X.C1979107iM
    public final void LJJIL() {
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIZ();
        }
        C927620a8b.LIZ().LIZJ();
    }

    public final boolean LJJJ() {
        if (((Boolean) LiveDetailPageShowLiveRepeatOpt.LIZ.getValue()).booleanValue()) {
            return this.LJJIL;
        }
        return LJJJI();
    }

    public final boolean LJJJJ() {
        String eventType;
        if (C3103012c.LIZ) {
            return this.LJJIZ;
        }
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        if (baseListFragmentPanel != null) {
            eventType = baseListFragmentPanel.getEventType();
        } else {
            eventType = "";
        }
        return C928590aAA.LIZIZ(eventType);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.07i1] */
    @Override // X.C1979107iM
    public final void LJIIL() {
        this.LJJ = new C20013813Cj(this.LJJIFFI, this.LIZ.getBaseVariables(), this.LIZ.getPreloadStrategyConfig());
        this.LJIILIIL = FeedPanelPlayerService.LJ();
        this.LJIILJJIL = new InterfaceC1234030i6o() { // from class: X.07i1
            @Override // X.InterfaceC1234030i6o
            public final void pausePlayer() {
                this.LIZ.LJJIII();
            }

            @Override // X.InterfaceC1234030i6o
            public final boolean isPlaying() {
                InterfaceC1969607gp interfaceC1969607gp = this.LIZ.LJJIFFI;
                if (interfaceC1969607gp != null && ((PlayerControllerV2) interfaceC1969607gp).LJJIFFI()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1234030i6o
            public final void resumePlayer() {
                try {
                    this.LIZ.LJJIJIIJI(C21621719cq.LIZJ(this.LIZ.LIZLLL()), true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pa.BasePanelProxyOrigin$1", "resumePlayer", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // X.C1979107iM
    public final void LJJ() {
        Aweme awemeLIZJ = C21621719cq.LIZJ(LIZLLL());
        IFeedPanelPlayerService iFeedPanelPlayerService = this.LJIILIIL;
        if (iFeedPanelPlayerService != null && iFeedPanelPlayerService.LIZ(awemeLIZJ)) {
            try {
                LJJIJIIJI(awemeLIZJ, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pa.bas249", "ost", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final boolean LJJJI() {
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        if (baseListFragmentPanel == null) {
            return false;
        }
        if ((!C912950Zkw.LIZ(baseListFragmentPanel.param.getEventType()) && !this.LIZ.param.isCommerceHybridPage()) || TTLiveService.getLiveService() == null || !((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_detail_enable_multi_player", Boolean.FALSE)).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.C1979107iM
    public final IPlayerManager LJII() {
        if (this.LJJI == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(" mPlayerManager is null");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" mPlayerController.getPlayerManager");
            StringBuilderCache.release(sb2);
            InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
            if (interfaceC1969607gp != null) {
                this.LJJI = ((PlayerControllerV2) interfaceC1969607gp).LJIJ();
            }
        }
        if (this.LJJI == null && ((Boolean) PlayerControllerNPEFix.LIZ.getValue()).booleanValue()) {
            Context contextLIZJ = LIZJ();
            if (contextLIZJ instanceof FragmentActivity) {
                return DPlayerFeedUtilsKt.LJFF((FragmentActivity) contextLIZJ);
            }
            return DPlayerFeedUtilsKt.LJFF(null);
        }
        IPlayerManager iPlayerManager = this.LJJI;
        if (iPlayerManager != null) {
            iPlayerManager.hashCode();
        }
        return this.LJJI;
    }

    @Override // X.C1979107iM
    public final void LJIILL() {
        TransmitHandler transmitHandler;
        if (((Boolean) TryPlayDelayOpt.LIZ.getValue()).booleanValue() && (transmitHandler = this.LJIIJ) != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        WeakHandler weakHandler = this.LIZ.mHandler;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        this.LJJIFFI = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" mobStayTimeEvent mPlayerController  ==  NULL， eventtype =");
        sb.append(this.LIZ.getEventType());
        CrashlyticsWrapper.log(3, "basepanel", StringBuilderCache.release(sb));
        EventBusWrapper.unregister(this);
        InterfaceC1690560tz9 interfaceC1690560tz9 = this.LIZ.playerManagerMonitor;
        if (interfaceC1690560tz9 != null) {
            interfaceC1690560tz9.onDestroy();
        }
        DialogShowingManager dialogShowingManager = this.LIZ.mDialogShowingManager;
        if (dialogShowingManager != null && dialogShowingManager.isSwipeUpGuideShowing()) {
            this.LIZ.mDialogShowingManager.setSwipeUpGuideShowing(false);
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        InterfaceC1971307h6 interfaceC1971307h6 = this.LIZ.mFeedRecallCallBack;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIZ(interfaceC1971307h6);
    }

    @Override // X.C1979107iM
    public final void LJIJJLI() {
        if (!TextUtils.isEmpty(this.LIZ.getParam().getShareSearchPlayerId()) && C21629219e3.LIZLLL(this.LIZ.getParam().getFrom()) && this.LIZ.getActivity() != null && (this.LIZ.getActivity() instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ.getActivity();
            FeedSharePlayerViewModel.Companion companion = FeedSharePlayerViewModel.Companion;
            companion.getClass();
            if (FeedSharePlayerViewModel.Companion.LIZ(fragmentActivity) == null) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LIZLLL("BasePanelProxyOrigin, onPlayerPaused called. ");
                FragmentActivity fragmentActivity2 = (FragmentActivity) this.LIZ.getActivity();
                companion.getClass();
                FeedSharePlayerViewModel.Companion.LIZIZ(fragmentActivity2).bl1(LJII());
            }
        }
    }

    @Override // X.C1979107iM
    public final void LJJIJ() {
        Aweme aweme;
        InterfaceC1969607gp interfaceC1969607gp;
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        IFeedViewHolder curFeedViewHolder;
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        if (baseListFragmentPanel != null && (curFeedViewHolder = baseListFragmentPanel.getCurFeedViewHolder()) != null) {
            aweme = curFeedViewHolder.getAweme();
        } else {
            aweme = null;
        }
        if (!this.LIZ.checkCanPlay(aweme, 4)) {
            CrashlyticsWrapper.log("BaseListFragmentPanel", "render  intercept by skylight");
            return;
        }
        if ((!C1665200tKF.LIZIZ(LIZIZ()) || this.LJJIJ) && (interfaceC1969607gp = this.LJJIFFI) != null && (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.LJJ();
        }
    }

    @Override // X.C1979107iM
    public final void LJIILLIIL() {
        IPlayerManager iPlayerManagerLJIJ;
        PlayerControllerV2 playerControllerV2;
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        ItemDeletePresenter itemDeletePresenter = this.LIZ.mItemDeletePresenter;
        if (itemDeletePresenter != null) {
            itemDeletePresenter.unBindView();
        }
        InterfaceC19319110bK interfaceC19319110bK = this.LIZ.mFollowPresenter;
        if (interfaceC19319110bK != null) {
            interfaceC19319110bK.unBindView();
        }
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            iPlayerManagerLJIJ = ((PlayerControllerV2) interfaceC1969607gp).LJIJ();
        } else {
            iPlayerManagerLJIJ = null;
        }
        if (iPlayerManagerLJIJ != this.LJJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerManagerNotMatch, ");
            sb.append(LJFF());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        InterfaceC1969607gp interfaceC1969607gp2 = this.LJJIFFI;
        if (interfaceC1969607gp2 != null && (iFeedViewHolderLJIIL = (playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp2).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null && c09drLJ.LJJLIIIIJ()) {
            c09drLJ.LJL(playerControllerV2.l);
        }
        C0JWB c0jwb = this.LIZ.mUnloginDiggToast;
        if (c0jwb != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0jwb);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.unl", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZ.mUnloginDiggToast = null;
        }
        C1030420coP c1030420coPLIZJ = C1030420coP.LIZJ();
        c1030420coPLIZJ.LJFF = null;
        c1030420coPLIZJ.LIZIZ = null;
        QmiHandler.removeCallbacks2(c1030420coPLIZJ.LIZ, c1030420coPLIZJ.LJI);
    }

    @Override // X.C1979107iM
    public final void LJIL() {
        IFeedPanelPlayerService iFeedPanelPlayerService = this.LJIILIIL;
        if (iFeedPanelPlayerService != null) {
            iFeedPanelPlayerService.LIZIZ();
        }
        C927620a8b.LIZLLL = this.LIZ.getPanelId();
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            playerControllerV2.i.getClass();
            Lazy lazy = OVideoResolutionUtils.LIZ;
            OVideoResolutionUtils.LJFF(playerControllerV2.LIZ(), false);
        }
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        baseListFragmentPanel.mPanelResumed = true;
        baseListFragmentPanel.mPanelPaused = false;
        IFeedViewHolder iFeedViewHolderLIZLLL = LIZLLL();
        if (iFeedViewHolderLIZLLL != null) {
            iFeedViewHolderLIZLLL.onResume();
            iFeedViewHolderLIZLLL.onHolderResume(2);
        }
        int i = this.LJJII;
        this.LJJII = i + 1;
        if (i != 0 && this.LIZ.isInHomePage && this.LJ.getChildCount() != 0) {
            InterfaceC1690430tyw interfaceC1690430tyw = this.LIZJ;
            if (interfaceC1690430tyw != null) {
                interfaceC1690430tyw.LJIIIIZZ();
            }
        } else if (this.LIZ.getPreviousPage() != null && this.LIZ.getPreviousPage().equals("related_video_page") && this.LIZ.getListCount() > 1) {
            this.LIZJ.LIZIZ();
        }
        int i2 = C538801wd.LIZ;
        this.LJJIJIIJI = (QPlayVM) ViewModelProviders.of(LJI()).get(QPlayVM.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    @Override // X.C1979107iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1690370tyq.LJIIZILJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a0  */
    @Override // X.C1979107iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1690370tyq.LJIJJ():void");
    }

    @Override // X.C1979107iM
    public final boolean LJIILJJIL(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder == this.LJJIII) {
            return true;
        }
        return false;
    }

    public C1690370tyq(BaseListFragmentPanel baseListFragmentPanel) {
        this(baseListFragmentPanel, new C1690500tz3());
    }

    @Override // X.C1979107iM
    public final void LJJIJIIJIL(ManualResolution manualResolution) {
        C09DR c09drLJ;
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            if (manualResolution != null) {
                IFeedViewHolder iFeedViewHolderLJIIL = playerControllerV2.LJIIL();
                if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
                    c09drLJ.LJIIZILJ(manualResolution);
                    return;
                }
                return;
            }
            playerControllerV2.getClass();
        }
    }

    @Override // X.C1979107iM
    public final void LJJIJLIJ(String str) {
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        baseListFragmentPanel.getFeedContext();
        baseListFragmentPanel.feedMobContext().LJII(str);
        VerticalViewPager verticalViewPager = this.LJ;
        if (verticalViewPager != null) {
            Aweme awemeLJJL = this.LJIJJ.LJJL(verticalViewPager.getCurrentItem());
            InterfaceC1657860t8P interfaceC1657860t8P = this.LIZ.mStoryFeedViewModel;
            String strLJFF = LJFF();
            this.LIZ.mStoryFeedViewModel.Vq(awemeLJJL);
            interfaceC1657860t8P.LE0(awemeLJJL, strLJFF, this.LIZ.mStoryFeedViewModel.sw(awemeLJJL), this.LIZ.param.getPreviousPage());
        }
    }

    public final boolean LJJJIL(Aweme aweme) {
        if (aweme == null || aweme.getStatus() == null) {
            return false;
        }
        if (LJFF().equals("recent_delete")) {
            if (!aweme.getStatus().isDelete() || aweme.getStatus().deleteStatus == 26) {
                return false;
            }
            return true;
        }
        return aweme.getStatus().isDelete();
    }

    @Override // X.C1979107iM
    public final void LJJIIJ(boolean z) {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        IFeedPanelPlayerService iFeedPanelPlayerService;
        if (z && (iFeedPanelPlayerService = this.LJIILIIL) != null && iFeedPanelPlayerService.LIZ(C21621719cq.LIZJ(LIZLLL()))) {
            return;
        }
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null && (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.LJLL();
        }
        EventBusWrapper.post(new PlayerControllerVideoStatusEvent(this.LIZ.getCurrentAweme(), this.LIZ.param.getEventType(), this.LIZ.param.getPageType(), 1, this.LIZ));
    }

    @Override // X.C1979107iM
    public final void LJJIIZI(String str) {
        Video video;
        String bitRatedRatioUri = str;
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        Aweme item = baseListFragmentPanel.mAdapter.getItem(baseListFragmentPanel.getCurIndex());
        if (item != null && item.getVideo() != null && (video = item.getVideo()) != null && video.getPlayAddr() != null) {
            boolean zHasValidDash = video.hasValidDash();
            if (this.LJJ == null) {
                this.LJJ = new C20013813Cj(null, null, this.LIZ.getPreloadStrategyConfig());
            }
            if (!zHasValidDash) {
                bitRatedRatioUri = video.getPlayAddr().getBitRatedRatioUri();
            }
            C20013813Cj c20013813Cj = this.LJJ;
            BaseListFragmentPanel baseListFragmentPanel2 = this.LIZ;
            c20013813Cj.LIZIZ(zHasValidDash, bitRatedRatioUri, 0L, 0L, baseListFragmentPanel2.mAdapter, baseListFragmentPanel2.getCurIndex(), this.LIZ.getPreloadDirection());
        }
    }

    public final void LJJJJJ(Aweme aweme) {
        String str;
        String from = this.LIZ.getFrom();
        if (from != null && !from.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isNeedRecordSearchVideoPlay,from:");
            sb.append(from);
            ALog.i("yh_test", StringBuilderCache.release(sb));
            if (from.equals("from_search_mix") || from.equals("from_search") || from.equals("from_search_common")) {
                ISearchService.Companion companion = ISearchService.LIZ;
                companion.getClass();
                ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(companion);
                String aid = aweme.getAid();
                int i = this.LIZ.mCurrentPosition;
                if (C21629519e6.LJJJIL(aweme)) {
                    str = UGCMonitor.TYPE_PHOTO;
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                iSearchServiceLIZ.LLFZ(i, "start_play", aid, str, this.LIZ.getFrom());
            }
        }
    }

    @Override // X.C1979107iM
    public final void LJIIJJI(C21629419e5 c21629419e5) {
        Aweme aweme = (Aweme) c21629419e5.LIZIZ;
        if (aweme == null) {
            return;
        }
        LJJJJIZL(aweme, "handleTextureAvailable", "called. ");
        if (!this.LIZ.checkCanPlay(aweme, 3)) {
            CrashlyticsWrapper.log("BaseListFragmentPanel", "texture available intercept");
            return;
        }
        C1975607hn.LIZ.getClass();
        if (C1975607hn.LIZIZ(aweme)) {
            return;
        }
        if ((!TextUtils.isEmpty(aweme.getStoryWrappedAwemeId()) && FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIILL(aweme)) || !this.LIZ.canPlayOnVideoReady(aweme)) {
            return;
        }
        if (GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible() && this.LIZ.isInMainPage()) {
            return;
        }
        if (this.LIZ != null && LJI() != null && this.LJJJJI.compareAndSet(false, true)) {
            boolean z = LJI() instanceof C1B2O;
            C1BTA.LIZIZ.LJIIJJI(LJI(), true);
        }
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIIZ((int) this.LIZ.param.getVideoCurrentPosition(), aweme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1979107iM
    public final void LJJIFFI(final C1655110t3y c1655110t3y) {
        final IFeedViewHolder currentViewHolder;
        boolean z;
        if (AggregatedPlayerRefactorExperiment.LIZJ(LIZLLL())) {
            return;
        }
        Aweme aweme = c1655110t3y.LIZ;
        final int i = c1655110t3y.LIZIZ;
        String str = c1655110t3y.LIZJ;
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        if (baseListFragmentPanel instanceof InterfaceC1668680tPr) {
            ((InterfaceC1668680tPr) baseListFragmentPanel).Qh0(aweme);
        }
        Aweme awemeLJJL = this.LJIJJ.LJJL(this.LJ.getCurrentItem());
        if (awemeLJJL == null) {
            return;
        }
        ShareDependService.LIZ.getClass();
        final Aweme awemeLJJLI = C1081320e8V.LIZ().LJJLI(awemeLJJL);
        if (!TextUtils.equals(awemeLJJLI.getAid(), str)) {
            return;
        }
        if (this.LIZ.isIvPlayVisible()) {
            this.LIZ.hideIvPlay();
        }
        IFeedViewHolder iFeedViewHolderLIZLLL = LIZLLL();
        if (!C21621719cq.LJJ(iFeedViewHolderLIZLLL) || C21629519e6.LJIILJJIL(aweme) || (currentViewHolder = iFeedViewHolderLIZLLL.getCurrentViewHolder()) == null) {
            return;
        }
        IFeedViewHolder iFeedViewHolder = this.LJJIII;
        if (iFeedViewHolder == currentViewHolder) {
            if (iFeedViewHolder.getFeedVM() != null && this.LJJIII.getFeedVM().b.getValue() != null && !this.LJJIII.getFeedVM().b.getValue().booleanValue()) {
                this.LJJIII.onViewHolderSelected(i);
            }
            InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
            if (interfaceC1969607gp != null && ((PlayerControllerV2) interfaceC1969607gp).LJJIFFI()) {
                return;
            }
        }
        if (currentViewHolder.getVideoItemParams() != null) {
            currentViewHolder.getVideoItemParams().selectPosition = this.LIZ.mStoryFeedViewModel.Vq(iFeedViewHolderLIZLLL.getWrappedOriginalAweme());
        }
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = familiarFeedService.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onStoryPageSelected  position: ");
        sb.append(i);
        sb.append(" awemeId: ");
        sb.append(aweme.getAid());
        interfaceC1658660t9hLJIJJLI.log("BaseListFragmentPanel", StringBuilderCache.release(sb));
        boolean z2 = false;
        familiarFeedService.getFamiliarStoryService().LIZLLL(false);
        ((PlayerControllerV2) this.LJJIFFI).LJJIIJZLJL(iFeedViewHolderLIZLLL);
        IFeedViewHolder iFeedViewHolder2 = this.LJJIII;
        if (iFeedViewHolder2 != currentViewHolder) {
            if (iFeedViewHolder2 != null) {
                iFeedViewHolder2.onViewHolderUnSelected();
            }
            this.LJJIII = currentViewHolder;
            currentViewHolder.onViewHolderSelected(i);
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel((FragmentActivity) LIZJ(), LJFF());
        BaseListFragmentPanel baseListFragmentPanel2 = this.LIZ;
        if (!baseListFragmentPanel2.mPageResumed) {
            if (!feedPinchService.getPIPService().isInPIPMode(baseListFragmentPanel2.getActivity()) && !PadPIPServiceImpl.LIZIZ().LJIIL()) {
                z = false;
            } else {
                z = true;
            }
            if (pinchViewModel != null && pinchViewModel.HU0()) {
                z2 = true;
            }
            if (!z && !z2) {
                return;
            }
        }
        if (pinchViewModel != null && pinchViewModel.qr()) {
            return;
        }
        if (c1655110t3y.LJI <= 0) {
            ((PlayerControllerV2) this.LJJIFFI).LJJIZ();
        }
        if (familiarFeedService.getFamiliarStoryService().LJIL(i, aweme) && !C21629519e6.LJIILJJIL(aweme)) {
            this.LIZ.startLineProgressBarAnimation();
            familiarFeedService.getFamiliarStoryService().LJIJJLI().LIZIZ(3, aweme.isImage() ? 1 : 0);
            this.LIZ.mStoryFeedViewModel.hf1(i, awemeLJJLI).observeOn(AndroidSchedulers.mainThread()).take(1L).subscribe(new Consumer() { // from class: X.07qF
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    Aweme awemeSw;
                    Aweme originalAweme;
                    C1690370tyq c1690370tyq = this.a;
                    Aweme aweme2 = awemeLJJLI;
                    IFeedViewHolder iFeedViewHolder3 = currentViewHolder;
                    int i2 = i;
                    C1655110t3y c1655110t3y2 = c1655110t3y;
                    Pair pair = (Pair) obj;
                    BaseListFragmentPanel baseListFragmentPanel3 = c1690370tyq.LIZ;
                    if (baseListFragmentPanel3 != null && baseListFragmentPanel3.mStoryFeedViewModel != null) {
                        if (C21629519e6.LJIILJJIL((Aweme) pair.getFirst())) {
                            c1690370tyq.LIZ.stopLineProgressBarAnimation();
                            c1690370tyq.LIZ.mStoryFeedViewModel.y71(aweme2.getAid());
                            return;
                        }
                        if (c1690370tyq.LIZ.mStoryFeedViewModel.Vq(aweme2) != ((Integer) pair.getSecond()).intValue() || (awemeSw = c1690370tyq.LIZ.mStoryFeedViewModel.sw(aweme2)) == null) {
                            return;
                        }
                        if (MixSlideOptConfigSettings.LIZ()) {
                            IFeedViewHolder iFeedViewHolderLIZLLL2 = c1690370tyq.LIZLLL();
                            if (iFeedViewHolderLIZLLL2 != null && (originalAweme = iFeedViewHolderLIZLLL2.getOriginalAweme()) != null && TextUtils.equals(awemeSw.getAid(), originalAweme.getAid())) {
                                return;
                            }
                        } else if (TextUtils.equals(awemeSw.getAid(), iFeedViewHolder3.getOriginalAweme().getAid())) {
                            return;
                        }
                        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI2 = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" loadStory  awemeId: ");
                        sb2.append(awemeSw.getAid());
                        sb2.append(" position ");
                        sb2.append(i2);
                        interfaceC1658660t9hLJIJJLI2.log("BaseListFragmentPanel", StringBuilderCache.release(sb2));
                        if (MixSlideOptConfigSettings.LIZ() && c1690370tyq.LIZ.mStoryFeedViewModel.Vq(aweme2) == i2) {
                            c1690370tyq.LIZLLL().bind(awemeSw);
                        }
                        if (!c1690370tyq.LIZ.mStoryFeedViewModel.Pc0(i2, awemeSw)) {
                            return;
                        }
                        iFeedViewHolder3.bind(awemeSw);
                        c1690370tyq.LJJJJJL(awemeSw, iFeedViewHolder3, c1655110t3y2);
                    }
                }
            }, new AConsumerS270S0200000_4(this, aweme, 1));
            return;
        }
        LJJJJJL(aweme, currentViewHolder, c1655110t3y);
    }

    @Override // X.C1979107iM
    public final void LJJII(View view) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int iHashCode;
        C0ZR5 c0zr5;
        boolean z;
        boolean z2;
        InterfaceC1690520tz5 c1690620tzF;
        String strLJFF;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            C0M4G.LIZ(fragmentActivity).g.observe(AnonymousClass0857.LIZ(fragmentActivity, LJI()), new AObserverS263S0100000_33(this, 106));
        }
        this.LIZLLL = (LoadMoreFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.py_);
        this.LJ = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        SurfaceViewAnchorContainer surfaceViewAnchorContainer = (SurfaceViewAnchorContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4tv_res_0x7f0ac7ca);
        this.LJFF = surfaceViewAnchorContainer;
        String strLJFF2 = LJFF();
        VerticalViewPager verticalViewPager = this.LJ;
        surfaceViewAnchorContainer.c = strLJFF2;
        surfaceViewAnchorContainer.d = verticalViewPager;
        boolean zLIZ = EnableOneSurfaceViewPhase1PagesExp.LIZ(strLJFF2);
        if (zLIZ || ((Number) ReduceInvalidateOpt.LIZ.getValue()).intValue() != 1) {
            VerticalViewPager verticalViewPager2 = surfaceViewAnchorContainer.d;
            C1678720tg3 c1678720tg3 = surfaceViewAnchorContainer.e;
            if (c1678720tg3 != null) {
                verticalViewPager2.C4.add(c1678720tg3);
            } else {
                verticalViewPager2.getClass();
            }
            if (zLIZ && PlayerSettingCenter.getPreCreateOSV() && TextUtils.equals(strLJFF2, "homepage_hot") && surfaceViewAnchorContainer.a.isEmpty()) {
                C1678700tg1 c1678700tg1LIZ = surfaceViewAnchorContainer.LIZ();
                surfaceViewAnchorContainer.a.add(c1678700tg1LIZ);
                if (PlayerLog.LIZ) {
                    if (c1678700tg1LIZ != null && (c0zr5 = c1678700tg1LIZ.LIZLLL) != null) {
                        iHashCode = c0zr5.hashCode();
                    } else {
                        iHashCode = -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadOneAnchor ");
                    sb.append(iHashCode);
                    PlayerLog.LIZIZ("OSV Container", StringBuilderCache.release(sb));
                }
            }
        }
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        this.LJII = (BottomSpace) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        this.LJIIIIZZ = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        this.LJIIIZ = (DiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f6p);
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0x__res_0x7f0aaf48);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b73);
        this.LJIJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0x__res_0x7f0aaf49);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b74);
        this.LJIJI = viewGroup;
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        baseListFragmentPanel.mLoadMoreLayout = this.LIZLLL;
        baseListFragmentPanel.mViewPager = this.LJ;
        baseListFragmentPanel.mTopSpace = this.LJI;
        baseListFragmentPanel.mBottomSpace = this.LJII;
        baseListFragmentPanel.mRefreshLayout = this.LJIIIIZZ;
        baseListFragmentPanel.mDiggLayout = this.LJIIIZ;
        baseListFragmentPanel.topFakeAdaptation = this.LJIILLIIL;
        baseListFragmentPanel.bottomFakeAdaptation = this.LJIIZILJ;
        baseListFragmentPanel.topFakeAdaptationContainer = this.LJIJ;
        baseListFragmentPanel.bottomFakeAdaptationContainer = viewGroup;
        baseListFragmentPanel.overScrollLayout = (OverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i3t);
        this.LIZ.mInitBgImg = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lvo);
        this.LIZ.mView = view;
        if (this.LJ != null && LIZJ() != null) {
            this.LJ.setTag(LIZJ().getString(R.string.__res_0x7f1187b0));
            this.LJ.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.0Umo
                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void RR() {
                }

                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void onCurrentPageDataChanged() {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final /* synthetic */ void onPageSelected(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    boolean z3;
                    C789890Urw c789890Urw = C789890Urw.LIZIZ;
                    if (i != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c789890Urw.LIZ(new C786700Umn(z3));
                }
            });
        }
        BaseListFragmentPanel baseListFragmentPanel2 = this.LIZ;
        baseListFragmentPanel2.viewCreated = true;
        baseListFragmentPanel2.tryDismiss();
        GestureDetector gestureDetector = null;
        if (C20058113Tk.LJIIIZ()) {
            if (this.LIZ.isInMainPage()) {
                BaseListFragmentPanel baseListFragmentPanel3 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scene_feed_");
                sb2.append(LJFF());
                sb2.append(getClass().getSimpleName());
                sb2.append(hashCode());
                baseListFragmentPanel3.mPlaySceneID = C20058113Tk.LIZIZ(StringBuilderCache.release(sb2));
                BaseListFragmentPanel baseListFragmentPanel4 = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("scene_feed_");
                sb3.append(LJFF());
                baseListFragmentPanel4.mPlayBriefSceneID = StringBuilderCache.release(sb3);
            } else {
                BaseListFragmentPanel baseListFragmentPanel5 = this.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("scene_home_page_");
                sb4.append(LJFF());
                sb4.append(getClass().getSimpleName());
                sb4.append(hashCode());
                baseListFragmentPanel5.mPlaySceneID = C20058113Tk.LIZIZ(StringBuilderCache.release(sb4));
                BaseListFragmentPanel baseListFragmentPanel6 = this.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("scene_home_page_");
                sb5.append(LJFF());
                baseListFragmentPanel6.mPlayBriefSceneID = StringBuilderCache.release(sb5);
            }
            String strLIZLLL = C20058113Tk.LIZLLL();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                if (ABManager.getInstance().getIntValue(true, "player_preload_use_brief_id", 31744, 0) == 1) {
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
                    BaseListFragmentPanel baseListFragmentPanel7 = this.LIZ;
                    iVideoPreloadManagerLIZ.LJJJLIIL(baseListFragmentPanel7.mPlaySceneID, baseListFragmentPanel7.mPlayBriefSceneID, strLIZLLL);
                } else {
                    C13U1.LIZ().LJIJ(this.LIZ.mPlaySceneID, strLIZLLL);
                }
            } else if (ABManager.getInstance().getIntValue(true, "player_preload_use_brief_id", 31744, 0) == 1) {
                IVideoPreloadManager iVideoPreloadManagerLIZ2 = C13U1.LIZ();
                BaseListFragmentPanel baseListFragmentPanel8 = this.LIZ;
                iVideoPreloadManagerLIZ2.LJJJLIIL(baseListFragmentPanel8.mPlaySceneID, baseListFragmentPanel8.mPlayBriefSceneID, null);
            } else {
                C13U1.LIZ().LJIJ(this.LIZ.mPlaySceneID, null);
            }
            this.LIZ.makeCurrentPlayScene();
        }
        this.LJIIIIZZ.setViewPager(this.LJ);
        Fragment fragmentLJI = LJI();
        if (fragmentLJI != null) {
            BaseListFragmentPanel baseListFragmentPanel9 = this.LIZ;
            IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
            if (LJFF() == null) {
                strLJFF = "";
            } else {
                strLJFF = LJFF();
            }
            baseListFragmentPanel9.mStoryFeedViewModel = familiarStoryService.LJIIL(fragmentLJI, fragmentLJI, strLJFF);
            if (((Boolean) DoubleClickTouchEventSendExp.LIZ.getValue()).booleanValue()) {
                this.LJJIJIL = (C1232910i50) ViewModelProviders.of(LJI()).get(C1232910i50.class);
            }
        }
        BaseListFragmentPanel baseListFragmentPanel10 = this.LIZ;
        WeakHandler weakHandler = new WeakHandler(this.LIZ);
        QmiHandler.setName2(weakHandler, "BasePanelProxyOrigin_onViewCreated_mHandler");
        baseListFragmentPanel10.mHandler = weakHandler;
        if (LIZIZ() == null) {
            return;
        }
        Activity activityLIZIZ = LIZIZ();
        BaseListFragmentPanel baseListFragmentPanel11 = this.LIZ;
        WeakHandler weakHandler2 = baseListFragmentPanel11.mHandler;
        boolean zHasExclusivePoiWidget = baseListFragmentPanel11.param.hasExclusivePoiWidget();
        final InterfaceC1671390tUE interfaceC1671390tUE = new InterfaceC1671390tUE() { // from class: X.0tyu
            @Override // X.InterfaceC1671390tUE
            public final void LIZ() {
            }

            @Override // X.InterfaceC1671390tUE
            public final void LIZIZ() {
                if (this.LIZ.LIZ.param.isDisableSwipeToLeft()) {
                    return;
                }
                C20742815zT.LIZ(this.LIZ.LIZJ(), this.LIZ.LIZ.getCurrentAweme(), 3, this.LIZ.LIZ.param);
            }

            @Override // X.InterfaceC1671390tUE
            public final void LIZJ(MotionEvent motionEvent, MotionEvent motionEvent2) {
                C1232910i50 c1232910i50;
                if (!this.LIZ.LIZ.param.isDisableDoubleClick() && (c1232910i50 = this.LIZ.LJJIJIL) != null) {
                    c1232910i50.a.setValue(new C471080ISp(motionEvent.getRawX(), motionEvent.getEventTime(), motionEvent.getRawY(), motionEvent2.getEventTime()));
                }
            }

            @Override // X.InterfaceC1671390tUE
            public final void LIZLLL(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
                if (this.LIZ.LIZ.param.isDisableDoubleClick()) {
                    return;
                }
                this.LIZ.LIZ.handleDoubleClick(motionEvent, motionEvent2, motionEvent3);
            }
        };
        if (zHasExclusivePoiWidget) {
            gestureDetector = new GestureDetector(activityLIZIZ, new GestureDetector.OnGestureListener() { // from class: X.0tUF
                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onDown(MotionEvent motionEvent) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent motionEvent) {
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onShowPress(MotionEvent motionEvent) {
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent motionEvent) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    InterfaceC1671390tUE interfaceC1671390tUE2;
                    if (motionEvent.getX() - motionEvent2.getX() > 20.0f && Math.abs(motionEvent2.getX() - motionEvent.getX()) > Math.abs(motionEvent2.getY() - motionEvent.getY()) && Math.abs(f) > 200.0f && (interfaceC1671390tUE2 = interfaceC1671390tUE) != null) {
                        interfaceC1671390tUE2.LIZIZ();
                        return false;
                    }
                    return false;
                }
            });
        }
        ViewOnTouchListenerC1671380tUD viewOnTouchListenerC1671380tUD = new ViewOnTouchListenerC1671380tUD(activityLIZIZ, gestureDetector, interfaceC1671390tUE, weakHandler2);
        BaseListFragmentPanel baseListFragmentPanel12 = this.LIZ;
        Activity activityLIZIZ2 = LIZIZ();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(LIZIZ());
        BaseListFragmentPanel baseListFragmentPanel13 = this.LIZ;
        Fragment fragmentLJI2 = LJI();
        BaseFeedPageParams baseFeedPageParams = new BaseFeedPageParams();
        baseFeedPageParams.LJIIJ(this.LIZ.getFeedFromPage());
        baseFeedPageParams.LJIIL(LJFF());
        baseFeedPageParams.LJIIZILJ(this.LIZ.param);
        String from = this.LIZ.getFrom();
        if (TextUtils.equals("from_profile_self", from) || (TextUtils.equals("personal_diary", from) && C10W6.LJJ(this.LIZ.param.getUid()))) {
            z = true;
        } else {
            z = false;
        }
        baseFeedPageParams.LJIILJJIL(z);
        baseFeedPageParams.LJIILIIL(this.LIZ.param.isFromPostList());
        baseFeedPageParams.LJIILLIIL(this.LIZ.getPageType());
        baseFeedPageParams.LJIJ(this.LIZ.param.isShowVote());
        baseFeedPageParams.LJIILL(this.LIZ.param.getOptionId());
        baseFeedPageParams.LJIIJJI(this.LIZ.param.getCid());
        AbstractFeedAdapter abstractFeedAdapterCreateFeedPagerAdapter = baseListFragmentPanel12.createFeedPagerAdapter(activityLIZIZ2, layoutInflaterFrom, baseListFragmentPanel13, baseListFragmentPanel13, fragmentLJI2, viewOnTouchListenerC1671380tUD, baseFeedPageParams, this.LIZ);
        this.LJIJJ = abstractFeedAdapterCreateFeedPagerAdapter;
        BaseListFragmentPanel baseListFragmentPanel14 = this.LIZ;
        baseListFragmentPanel14.mAdapter = abstractFeedAdapterCreateFeedPagerAdapter;
        abstractFeedAdapterCreateFeedPagerAdapter.v = baseListFragmentPanel14.getPanelId();
        this.LJIJJ.y = this.LIZ.isAllowDeleteRecallAweme();
        if (this.LIZ.isViewHolderCacheEnable()) {
            AbstractFeedAdapter abstractFeedAdapter = this.LJIJJ;
            DataSetObserver dataSetObserver = new DataSetObserver() { // from class: X.0tz2
                @Override // android.database.DataSetObserver
                public final void onChanged() {
                    this.LIZ.LIZ.invalidCacheViewHolder();
                }
            };
            abstractFeedAdapter.getClass();
            abstractFeedAdapter.w.registerObserver(dataSetObserver);
        }
        if (C1232350i46.LIZ.LJIIIIZZ() && !TextUtils.isEmpty(this.LIZ.mPlaySceneID)) {
            if (PlayerSettingCenter.getSyncMediaConfig().LJI()) {
                c1690620tzF = new C13TO(this.LIZ.mPlaySceneID);
            } else {
                c1690620tzF = new C1690620tzF(this.LIZ.mPlaySceneID, LJFF());
            }
            this.LJJJI = c1690620tzF;
            c1690620tzF.LIZJ(this.LJIJJ);
        }
        AbstractFeedAdapter abstractFeedAdapter2 = this.LJIJJ;
        InterfaceC1673950tYM interfaceC1673950tYM = new InterfaceC1673950tYM() { // from class: X.0tz6
        };
        abstractFeedAdapter2.getClass();
        abstractFeedAdapter2.F = interfaceC1673950tYM;
        this.LJ.setAdapter(this.LJIJJ);
        AbstractFeedAdapter abstractFeedAdapter3 = this.LJIJJ;
        abstractFeedAdapter3.K = this.LJ;
        abstractFeedAdapter3.A = this.LJFF.getSurfaceViewCreator();
        this.LIZ.initViewPagerHandleGenericAction();
        EventBusWrapper.register(this.LIZ);
        final Activity activityLIZIZ3 = LIZIZ();
        VerticalViewPager vvp = this.LJ;
        AbstractFeedAdapter adapter = this.LJIJJ;
        Intrinsics.checkNotNullParameter(vvp, "vvp");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (adapter.C) {
            vvp.LJFF(new C1690420tyv(vvp, adapter));
        }
        if (TTLiveService.getLiveService() != null) {
            this.LJJIJLIJ = ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("vs_preview_stream_prerender_setting", Boolean.FALSE)).booleanValue();
        }
        if (((Boolean) LiveDetailPageShowLiveRepeatOpt.LIZ.getValue()).booleanValue()) {
            this.LJJIL = LJJJI();
        }
        BaseListFragmentPanel baseListFragmentPanel15 = this.LIZ;
        if (baseListFragmentPanel15 != null && baseListFragmentPanel15.isInDetailPage() && C927410a8G.LIZ(this.LIZ.param.getEventType())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJJJ = z2;
        if (C3103012c.LIZ) {
            this.LJJIZ = C928590aAA.LIZIZ(this.LIZ.getEventType());
        }
        this.LJ.LJIIIZ(new C1979607iR() { // from class: X.0tyr
            @Override // X.C1979607iR, X.InterfaceC2287261EXx
            public final void RR() throws JSONException {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("onScrollToItemStart, position: ");
                sb6.append(this.b.LIZ.getCurIndex());
                ALog.i("BasePanelProxyOrigin", StringBuilderCache.release(sb6));
                if (FeedTryPlayTimingOpt.LIZ()) {
                    LIZIZ();
                    int curIndex = this.b.LIZ.getCurIndex();
                    LIZ(curIndex, this.b.LJIJJ.getItem(curIndex));
                }
            }

            public final void LIZIZ() {
                C1690370tyq c1690370tyq = this.b;
                if (c1690370tyq.LJJIIZI) {
                    IFeedViewHolder iFeedViewHolderLIZLLL = c1690370tyq.LIZLLL();
                    this.b.LIZ.setEnterMethodValue("slide");
                    C03AZ.LIZJ(this.b.LJI(), "slide");
                    String str = C1679860tht.LJ;
                    if (iFeedViewHolderLIZLLL != null) {
                        if (iFeedViewHolderLIZLLL.getAweme() != null && str != null && str.equals(iFeedViewHolderLIZLLL.getAweme().getAid()) && "homepage_hot".equals(this.b.LJFF())) {
                            C1679860tht.LJ = null;
                        }
                        iFeedViewHolderLIZLLL.setEnterMethodValue("slide");
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x0166  */
            @Override // X.C1979607iR, X.InterfaceC2287261EXx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCurrentPageDataChanged() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 437
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1690380tyr.onCurrentPageDataChanged():void");
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x028f  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x0358  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x04bb  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r20, com.ss.android.ugc.aweme.feed.model.Aweme r21) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1345
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1690380tyr.LIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
            }
        });
        this.LJ.LJIIJ(new C1EY0() { // from class: X.0tys
            public boolean b;
            public int d;
            public int a = -1;
            public int c = -1;

            @Override // X.C1EY0
            public final boolean isEnabledFromBiz(int i) {
                return this.e.LIZ.isEnabledFromBiz(i);
            }

            @Override // X.C1EY0
            public final void LJLILLLLZI(int i) {
                ALog.d("vp2", "onPageStartToSettle");
                this.a = i;
                this.e.LIZ.mFeedComponentsRoot.LJLILLLLZI(i);
                C1690370tyq c1690370tyq = this.e;
                Aweme item = c1690370tyq.LJIJJ.getItem(i);
                IFeedViewHolder iFeedViewHolderLIZLLL = c1690370tyq.LIZLLL();
                if (iFeedViewHolderLIZLLL != null) {
                    iFeedViewHolderLIZLLL.onViewHolderStartToSettle(i);
                }
                if (!c1690370tyq.LIZ.ignorePageSelectedForPlayer()) {
                    if (item != null) {
                        C927620a8b.LIZ().LIZJ();
                    }
                    ((PlayerControllerV2) c1690370tyq.LJJIFFI).LJJIZ();
                    c1690370tyq.LJJIZ(item, false, iFeedViewHolderLIZLLL);
                    ((PlayerControllerV2) c1690370tyq.LJJIFFI).LJJIJIIJI();
                    c1690370tyq.LJJIJ();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:94:0x01db  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageScrollStateChanged(int r18) {
                /*
                    Method dump skipped, instructions count: 563
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1690390tys.onPageScrollStateChanged(int):void");
            }

            /* JADX WARN: Can't wrap try/catch for region: R(23:(2:167|113)|(23:115|118|(1:120)(2:148|(1:150))|121|(1:147)(1:125)|126|(1:131)|132|(1:136)|137|(1:139)|140|(1:142)|143|(1:145)|146|165|152|(1:155)|158|(1:160)|161|(2:163|164)(1:170))|151|121|(2:123|147)(0)|126|(1:131)(0)|132|(1:136)|137|(0)|140|(0)|143|(0)|146|165|152|(1:155)|158|(0)|161|(0)(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:156:0x03bd, code lost:
            
                r6 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x03be, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.f.pa.BasePanelProxyOrigin$6", "opagsel1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
             */
            /* JADX WARN: Removed duplicated region for block: B:131:0x02e2  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x0344  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0361  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x0375  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x0387  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x03d7  */
            /* JADX WARN: Removed duplicated region for block: B:163:0x03f3  */
            /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r21) {
                /*
                    Method dump skipped, instructions count: 1021
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1690390tys.onPageSelected(int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:298:0x05ea  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0163  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageScrolled(int r12, float r13, int r14) {
                /*
                    Method dump skipped, instructions count: 1547
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1690390tys.onPageScrolled(int, float, int):void");
            }
        });
        this.LJ.setOnUserSwipeUpListener(this.LIZ.mOnUserSwipeUpListener);
        this.LIZ.mItemDeletePresenter = new ItemDeletePresenter();
        this.LIZ.mItemDeletePresenter.bindModel(new C1068580dnx());
        BaseListFragmentPanel baseListFragmentPanel16 = this.LIZ;
        baseListFragmentPanel16.mItemDeletePresenter.LJJ(baseListFragmentPanel16);
        this.LIZ.mReportVotePresenter = new C2244551CmQ();
        this.LIZ.mReportVotePresenter.bindModel(new C411030FxK());
        this.LIZ.mFollowPresenter = C19471010zp.LIZIZ.LIZJ();
        BaseListFragmentPanel baseListFragmentPanel17 = this.LIZ;
        baseListFragmentPanel17.mFollowPresenter.LJIIIZ(baseListFragmentPanel17);
        this.LIZ.mDialogController.LJFF();
        this.LIZLLL.setOnScrolledListener(new InterfaceC1690630tzG() { // from class: X.0tyt
            @Override // X.InterfaceC1690630tzG
            public final void onScrolled(int i) {
                VerticalViewPager verticalViewPager3;
                int i2;
                FeedItemFragmentVM feedVM;
                View playButtonSafely = this.LIZ.LIZ.getPlayButtonSafely(true);
                if (playButtonSafely != null) {
                    playButtonSafely.setTranslationY(i);
                }
                View pauseButtonSafely = this.LIZ.LIZ.getPauseButtonSafely(true);
                if (pauseButtonSafely != null) {
                    pauseButtonSafely.setTranslationY(i);
                }
                DiggLayout diggLayout = this.LIZ.LJIIIZ;
                if (diggLayout != null) {
                    diggLayout.setTranslationY(i);
                }
                SurfaceViewAnchorContainer surfaceViewAnchorContainer2 = this.LIZ.LJFF;
                if (surfaceViewAnchorContainer2 != null) {
                    surfaceViewAnchorContainer2.setTranslationY(i);
                }
                SnapShotGestureController snapShotGestureControllerLIZ = SnapShotManager.LIZ();
                LoadMoreFrameLayout loadMoreFrameLayout = this.LIZ.LIZLLL;
                if (loadMoreFrameLayout == null) {
                    snapShotGestureControllerLIZ.getClass();
                } else if (Intrinsics.areEqual(snapShotGestureControllerLIZ.LIZLLL, loadMoreFrameLayout) && (verticalViewPager3 = snapShotGestureControllerLIZ.LJ) != null) {
                    float y = verticalViewPager3.getY();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onLoadMoreScroll: ");
                    sb6.append(i);
                    sb6.append(' ');
                    sb6.append(y);
                    C1267060iy5.LIZ(StringBuilderCache.release(sb6));
                    C1057303y4 c1057303y4 = snapShotGestureControllerLIZ.LIZIZ;
                    if (c1057303y4 != null) {
                        c1057303y4.setY(y);
                    }
                }
                IFeedViewHolder iFeedViewHolderLIZLLL = this.LIZ.LIZLLL();
                if (i == 0.0f && iFeedViewHolderLIZLLL != null && (feedVM = iFeedViewHolderLIZLLL.getFeedVM()) != null) {
                    Pair<Boolean, Integer> value = feedVM.Q4.getValue();
                    if (value != null && value.getFirst().booleanValue()) {
                        return;
                    } else {
                        feedVM.O5.setValue(1);
                    }
                }
                if (JxVideoHolderDiffStructExp.LIZ(Boolean.FALSE, this.LIZ.LJFF(), this.LIZ.LIZ.getTabName(), null)) {
                    if (i == 0) {
                        i2 = 0;
                    } else {
                        i2 = 2;
                    }
                    EventBusWrapper.post(new C1681550tkc(i2, this.LIZ.LIZ.getCurrentAweme(), this.LIZ.LIZ, this.LIZ.LJFF()));
                }
            }
        });
        BaseListFragmentPanel baseListFragmentPanel18 = this.LIZ;
        baseListFragmentPanel18.mPageChangeDown = true;
        baseListFragmentPanel18.setPlayStatusHelper(new PlayStatusHelper());
        this.LIZ.initAdvancedGuide(view);
        this.LIZ.mISwipeRefresh = this.LJIIIIZZ;
        View view2 = this.LJI;
        BottomSpace bottomSpace = this.LJII;
        String strLJFF3 = LJFF();
        int i = C14HE.LJIIL;
        if (view2 != null && bottomSpace != null && strLJFF3 != null) {
            if (((Number) HpFeedTopViewBgOpt.LIZ.getValue()).intValue() != 0) {
                view2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            if (((Number) ColdStartFeedAdaptionAB.LIZ.getValue()).intValue() != 0 && strLJFF3.equals("homepage_hot")) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = bottomSpace.getLayoutParams();
                C14HE c14he = C920003bv.LIZ;
                int i2 = c14he.LIZ.getInt("top_view_height", 0);
                int i3 = c14he.LIZ.getInt("bottom_view_height", 0);
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                }
                if (layoutParams2.height != i3) {
                    layoutParams2.height = i3;
                }
            }
        }
        this.LJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0tyz
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                if (i4 == i8 && i5 == i9 && i7 == i11 && i6 == i10) {
                    return;
                }
                this.a.LIZ.adaptation("onLayoutChange");
            }
        });
        if (Build.VERSION.SDK_INT >= 28) {
            TimonTransmit.android_view_View_postDelayed(this.LJ, new Runnable() { // from class: X.14HB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WindowInsets rootWindowInsets;
                    VerticalViewPager verticalViewPager3 = this.a.LJ;
                    if (verticalViewPager3 != null && (rootWindowInsets = verticalViewPager3.getRootWindowInsets()) != null) {
                        boolean z3 = true;
                        Object objInvokeMethod = ReflectUtils.invokeMethod(WindowInsets.class, "getDisplayCutout", rootWindowInsets);
                        int i4 = C14HE.LJIIL;
                        C14HE c14he2 = C920003bv.LIZ;
                        if (objInvokeMethod == null) {
                            z3 = false;
                        }
                        c14he2.LJIIIZ = z3;
                    }
                }
            }, 200L);
        }
        this.LIZ.mDialogShowingManager = DialogShowingManager.getInstance(LIZIZ());
        this.LIZ.mDialogShowingManager.addOnSwipeUpGuideShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.0tTQ
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(true);
            }
        });
        ISwipeUpGuideService iSwipeUpGuideServiceLJ = SwipeUpGuideServiceImpl.LJ();
        BaseListFragmentPanel baseListFragmentPanel19 = this.LIZ;
        this.LIZJ = iSwipeUpGuideServiceLJ.LIZ(baseListFragmentPanel19, baseListFragmentPanel19.mDialogShowingManager);
        InterfaceC1690430tyw swipeUpGuideManager = this.LIZJ;
        Intrinsics.checkNotNullParameter(swipeUpGuideManager, "swipeUpGuideManager");
        if (C1135460fXp.LIZ == null) {
            C1700730uFY.LIZ.getClass();
            if (!C1700730uFY.LIZ().getBoolean("swipeUpGuideAfterDeviceRegister", false)) {
                C1135460fXp.LIZ = new WeakReference<>(swipeUpGuideManager);
            }
        }
        BaseListFragmentPanel baseListFragmentPanel20 = this.LIZ;
        InterfaceC1690430tyw interfaceC1690430tyw = this.LIZJ;
        baseListFragmentPanel20.mSwipeUpGuideManager = interfaceC1690430tyw;
        if (interfaceC1690430tyw != null) {
            interfaceC1690430tyw.LJ();
            this.LIZJ.LJI();
        }
        InterfaceC1690430tyw interfaceC1690430tyw2 = this.LIZJ;
        if (interfaceC1690430tyw2 != null) {
            interfaceC1690430tyw2.LJFF();
            this.LIZJ.LIZ();
            this.LIZJ.LIZLLL();
        }
        if (this.LIZ.getViewPager() != null) {
            BaseListFragmentPanel baseListFragmentPanel21 = this.LIZ;
            if (baseListFragmentPanel21.param != null) {
                baseListFragmentPanel21.getViewPager().setEventType(this.LIZ.param.getEventType());
            }
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        InterfaceC1971307h6 interfaceC1971307h6 = this.LIZ.mFeedRecallCallBack;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJII(interfaceC1971307h6);
        this.LJJIJIIJIL = (C1656960t6x) ViewModelProviders.of(LJI()).get(C1656960t6x.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1690370tyq(BaseListFragmentPanel baseListFragmentPanel, InterfaceC1690510tz4 interfaceC1690510tz4) {
        super(baseListFragmentPanel);
        this.LJJIIZ = -1;
        this.LJJJIL = true;
        this.LJJJJ = true;
        this.LJJJJI = new AtomicBoolean(false);
        InterfaceC1969607gp interfaceC1969607gp = baseListFragmentPanel.mPlayerController;
        this.LJJIFFI = interfaceC1969607gp;
        this.LJJIJL = interfaceC1690510tz4;
        this.LIZIZ.LIZ((C1971507h8) interfaceC1969607gp);
        CrashlyticsWrapper.log("wbp-test-simkit-refactor", "AbsBasePanelProxy constructor: BasePanelProxyOrigin");
    }

    public final void LJJJJI(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        this.LJIIL = aweme;
        String strLJJIZ = LJJIZ(aweme, false, iFeedViewHolder);
        if (aweme != null) {
            FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().LIZIZ(!TextUtils.equals(strLJJIZ, "20") ? 1 : 0, aweme.isImage() ? 1 : 0);
        }
        if (!C21629519e6.LJIILJJIL(aweme) && aweme != null && aweme.isCanPlay()) {
            ((PlayerControllerV2) this.LJJIFFI).LJJIJIIJI();
            LJJIJ();
        }
    }

    @Override // X.C1979107iM
    public final void LJIJ(String str, boolean z) {
        if (z && this.LIZ.isPreloadEnabled() && !this.LIZ.getBaseVariables().LJIIJ) {
            if (this.LJJ == null) {
                this.LJJ = new C20013813Cj(this.LJJIFFI, this.LIZ.getBaseVariables(), this.LIZ.getPreloadStrategyConfig());
            }
            C20013813Cj c20013813Cj = this.LJJ;
            BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
            c20013813Cj.LIZIZ(z, str, 0L, 0L, baseListFragmentPanel.mAdapter, baseListFragmentPanel.getCurIndex(), this.LIZ.getPreloadDirection());
        }
    }

    @Override // X.C1979107iM
    public final void LJJIJIIJI(Aweme aweme, boolean z) {
        if (aweme == null) {
            LJJJJIZL(null, "resumePlay", "aweme is null");
            return;
        }
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp != null) {
            if (((Boolean) ((PlayerControllerV2) interfaceC1969607gp).LJIIIIZZ(new C20072213Yv(aweme.getAid()))).booleanValue() && PlayerSettingCenter.isEnableResumeCheckOpt().booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryResumePlay but isPlaying return: ");
                sb.append(aweme.getAid());
                LJJJJIZL(aweme, "resumePlay", StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aweme: ");
        sb2.append(aweme.getAid());
        LJJJJIZL(aweme, "resumePlay", StringBuilderCache.release(sb2));
        C1975607hn.LIZ.getClass();
        if (C1975607hn.LIZIZ(aweme) || LIZJ() == null || !this.LIZ.checkCanPlay(aweme, 1)) {
            return;
        }
        IFeedViewHolder iFeedViewHolderLIZLLL = LIZLLL();
        if (this.LIZ.isUseSurfaceView() && iFeedViewHolderLIZLLL != null) {
            iFeedViewHolderLIZLLL.onHolderResume(1);
        }
        MeteorVideoPlayStrategyHelper.LIZ.getClass();
        MeteorVideoPlayStrategyHelper.LIZJ(aweme);
        InterfaceC1969607gp interfaceC1969607gp2 = this.LJJIFFI;
        if (interfaceC1969607gp2 != null) {
            if (z) {
                PlayConditionComponent.k = true;
            }
            ((PlayerControllerV2) interfaceC1969607gp2).LJJIJIIJIL(-1, aweme);
            PlayConditionComponent.k = false;
        }
    }

    public final void LJJJJLI(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        IFeedPlayerView feedPlayerView;
        View videoView;
        String strLJJIZ = LJJIZ(aweme, false, iFeedViewHolder);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay result: ");
        sb.append(strLJJIZ);
        LJJJJIZL(aweme, "tryPlayWhenSelectedInternal", StringBuilderCache.release(sb));
        if (iFeedViewHolder != null && (feedPlayerView = iFeedViewHolder.getFeedPlayerView()) != null && (videoView = feedPlayerView.getVideoView()) != null) {
            String strRelease = "";
            if (videoView instanceof SurfaceView) {
                SurfaceView surfaceView = (SurfaceView) videoView;
                if (surfaceView.getHolder() != null && surfaceView.getHolder().getSurface() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(surfaceView.getHolder().getSurface());
                    sb2.append("");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "surfaceView with null surface";
                }
            } else if (videoView instanceof KeepSurfaceTextureView) {
                KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) videoView;
                if (keepSurfaceTextureView.getSurface() != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(keepSurfaceTextureView.getSurface());
                    sb3.append("");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    strRelease = "textureView with null surface";
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("video view is ");
            sb4.append(strRelease);
            sb4.append(", isShown: ");
            sb4.append(videoView.isShown());
            CrashlyticsWrapper.log(4, "FeedPlayerLogger", StringBuilderCache.release(sb4));
        }
    }

    public final void LJJJJIZL(Aweme aweme, String str, String str2) {
        String aid;
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "";
        }
        DPlayerLogger.LJIIIZ("BasePanelProxyOrigin", str, str2, aid, LJFF(), null);
    }

    @Override // X.C1979107iM
    public final void LJIJI(String str, long j, long j2) {
        if (!this.LIZ.isPreloadEnabled()) {
            return;
        }
        if (this.LJJ == null) {
            this.LJJ = new C20013813Cj(this.LJJIFFI, this.LIZ.getBaseVariables(), this.LIZ.getPreloadStrategyConfig());
        }
        C20013813Cj c20013813Cj = this.LJJ;
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        c20013813Cj.LIZIZ(false, str, j, j2, baseListFragmentPanel.mAdapter, baseListFragmentPanel.getCurIndex(), this.LIZ.getPreloadDirection());
    }

    public final void LJJJJJL(Aweme aweme, IFeedViewHolder iFeedViewHolder, C1655110t3y c1655110t3y) {
        MeteorVideoPlayStrategyHelper.LIZ.getClass();
        MeteorVideoPlayStrategyHelper.LIZJ(aweme);
        if (LJIIIZ()) {
            this.LIZ.onStoryPageSelectVisible(aweme);
            C2002107m4.cl1((FragmentActivity) LIZIZ(), aweme);
            IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel((FragmentActivity) LIZIZ(), LJFF());
            if (pinchViewModel != null && pinchViewModel.Eg1()) {
                this.LIZ.getScrollSwitchStateManagerP((FragmentActivity) LIZIZ()).Ol1("BasePanelProxyOrigin#tryPlayStory", false);
            }
        }
        if (iFeedViewHolder.getViewHolderType() == 10) {
            return;
        }
        EventBusWrapper.post(new C1681480tkV(this.LIZ.param.getPageType(), aweme, this.LIZ, this.LIZ.param.getEventType()));
        long j = c1655110t3y.LJI;
        if (j > 0) {
            ARunnableS77S0300000_4 aRunnableS77S0300000_4 = this.LJIIJJI;
            if (aRunnableS77S0300000_4 != null) {
                QmiHandler.removeCallbacks2(this.LJIIJ, aRunnableS77S0300000_4);
            }
            if (this.LJIIL == aweme) {
                ((PlayerControllerV2) this.LJJIFFI).LJJIZ();
                LJJJJI(iFeedViewHolder, aweme);
                return;
            } else {
                ARunnableS77S0300000_4 aRunnableS77S0300000_42 = new ARunnableS77S0300000_4(this, aweme, iFeedViewHolder, 1);
                this.LJIIJJI = aRunnableS77S0300000_42;
                this.LJIIJ.postDelayed(aRunnableS77S0300000_42, j);
                return;
            }
        }
        LJJJJI(iFeedViewHolder, aweme);
    }

    public final void LJJJJL(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
        int iIntValue;
        IFeedPlayerView feedPlayerView;
        if (z) {
            C02FQ[] c02fqArr = FeedFirstPlayOpt.LIZ;
            if (FeedFirstPlayOpt.LIZ(LJFF()) == 1 && ((iFeedViewHolder == null || (feedPlayerView = iFeedViewHolder.getFeedPlayerView()) == null || !feedPlayerView.isTextureAvailable()) && aweme != null && aweme.getVideo() != null)) {
                LJJJJIZL(aweme, "tryPlayWhenPageSelected", "texture not available, intercept first try play");
                return;
            }
        }
        if (((Boolean) FeedPlayWhenIdleExperiment.LIZ.getValue()).booleanValue() && (((iIntValue = ((Number) FeedPlayWhenIdleWithPreloadLimitExp.LIZ.getValue()).intValue()) <= 0 || aweme == null || aweme.getVideo() == null || C13S7.LIZLLL(aweme.getVideo().getPlayAddr()) > iIntValue * 1024) && this.LJ != null && iFeedViewHolder != null && iFeedViewHolder.getFeedPlayerView() != null && iFeedViewHolder.getFeedPlayerView().isTextureAvailable())) {
            int currentAnimDuration = this.LJ.getCurrentAnimDuration() - ((Number) FeedPlayWhenIdleTimeOffsetExperiment.LIZ.getValue()).intValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ARunnableS83S0300000_27 aRunnableS83S0300000_27 = new ARunnableS83S0300000_27(this, aweme, iFeedViewHolder, jCurrentTimeMillis, 3);
            long jMin = Math.min(Math.max(currentAnimDuration, 0), 1000);
            c978530bSi.getClass();
            C978530bSi.LIZIZ(aRunnableS83S0300000_27, jMin);
            return;
        }
        LJJJJLI(iFeedViewHolder, aweme);
    }

    @Override // X.C1979107iM
    public final String LJJIZ(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isRenderReady: ");
        sb.append(z);
        LJJJJIZL(aweme, "tryPlay", StringBuilderCache.release(sb));
        MeteorVideoPlayStrategyHelper.LIZ.getClass();
        MeteorVideoPlayStrategyHelper.LIZJ(aweme);
        boolean z2 = false;
        if (aweme != null && aweme.isMeteor() && aweme.getVideoControl() != null) {
            aweme.getVideoControl().draftProgressBar = 0;
            aweme.getVideoControl().showProgressBar = 0;
        }
        HashMap map = new HashMap();
        BaseListFragmentPanel baseListFragmentPanel = this.LIZ;
        if (baseListFragmentPanel != null) {
            map.put("enter_from", baseListFragmentPanel.getEnterFrom(true));
            map.put("previous_page", this.LIZ.getPreviousPage());
            map.put("check_reason", "try_play");
        }
        C1695620u7J.LIZIZ.LJIJI(aweme, map);
        if (!this.LIZ.checkCanPlay(aweme, 2)) {
            CrashlyticsWrapper.log("BaseListFragmentPanel", "play intercept by checkCanPlay");
            return "19";
        }
        IFeedPanelPlayerService iFeedPanelPlayerService = this.LJIILIIL;
        if (iFeedPanelPlayerService != null) {
            iFeedPanelPlayerService.LIZLLL(C21621719cq.LIZJ(LIZLLL()), this.LJIILJJIL);
        }
        if (C21621719cq.LJJ(iFeedViewHolder)) {
            if (AggregatedPlayerRefactorExperiment.LIZJ(iFeedViewHolder)) {
                return this.LIZ.feedStoryContext().LIZIZ(aweme, z, iFeedViewHolder);
            }
            IFeedViewHolder currentViewHolder = iFeedViewHolder.getCurrentViewHolder();
            if (currentViewHolder == null) {
                return "12";
            }
            if (C21629519e6.LJIILJJIL(aweme)) {
                this.LIZ.mStoryFeedViewModel.y71(aweme.getStoryWrappedAwemeId());
            }
            if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIL(this.LIZ.mStoryFeedViewModel.Vq(iFeedViewHolder.getWrappedOriginalAweme()), currentViewHolder.getOriginalAweme()) && !C21629519e6.LJJLIIIJLJLI(aweme)) {
                currentViewHolder.bind(aweme);
            }
            this.LJJIII = currentViewHolder;
            LJJJJJ(aweme);
            return ((PlayerControllerV2) this.LJJIFFI).LJJJ(aweme, z, currentViewHolder);
        }
        if (!this.LIZ.isInMainPage() && MemoriesAweme.Companion.isSubStory(aweme) && (currentViewHolderP = this.LIZ.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null) {
            QLiveData<Boolean> qLiveData = feedVM.i6;
            if (qLiveData.getValue() != null && qLiveData.getValue().booleanValue()) {
                z2 = true;
            }
        }
        if (z2) {
            return "";
        }
        if (LIZLLL() != null && !LIZLLL().enableVideoPlay()) {
            return "";
        }
        LJJJJJ(aweme);
        InterfaceC1969607gp interfaceC1969607gp = this.LJJIFFI;
        if (interfaceC1969607gp == null) {
            return "";
        }
        return ((PlayerControllerV2) interfaceC1969607gp).LJJJ(aweme, z, iFeedViewHolder);
    }

    @Override // X.C1979107iM
    public final void LJIIJ(Aweme aweme, boolean z, boolean z2) throws JSONException {
        boolean z3;
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC1969607gp interfaceC1969607gp;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPlayImage: ");
        sb.append(z);
        sb.append(", fromUser: ");
        sb.append(z2);
        LJJJJIZL(aweme, "handlePlay", StringBuilderCache.release(sb));
        C1975607hn.LIZ.getClass();
        if (C1975607hn.LIZIZ(aweme)) {
            String strLIZ = C1347510l3q.LIZ(aweme);
            if (strLIZ != null) {
                DmtToast.makeNegativeToast(LIZJ(), strLIZ).show();
                return;
            } else {
                DmtToast.makeNegativeToast(LIZJ(), R.string.__res_0x7f11b8d6).show();
                return;
            }
        }
        BaseListFragmentPanel baseListFragmentPanel2 = this.LIZ;
        if (baseListFragmentPanel2.mPageResumed && baseListFragmentPanel2.isViewValid()) {
            IFeedViewHolder leafFeedViewHolder = this.LIZ.getLeafFeedViewHolder();
            if (C2026907q4.LIZIZ(aweme)) {
                DmtToast.makeNeutralToast(LIZJ(), C2026907q4.LIZ(R.string.__res_0x7f11b77c, aweme)).show();
                return;
            }
            boolean z4 = true;
            if (leafFeedViewHolder != null && leafFeedViewHolder.getFeedPlayerView() != null && leafFeedViewHolder.getAweme() == aweme && !LJJJIL(aweme)) {
                if (LIZIZ() instanceof FragmentActivity) {
                    BaseListFragmentPanel baseListFragmentPanel3 = this.LIZ;
                    baseListFragmentPanel3.getFeedContext();
                    FeedPlayerContext feedPlayerContext = baseListFragmentPanel3.feedPlayerContext();
                    Iterator it = ((ArrayList) feedPlayerContext.LJJ()).iterator();
                    while (it.hasNext()) {
                        ((FeedPlayListener) it.next()).yF(z2);
                    }
                    Iterator<FeedPlayListener> it2 = feedPlayerContext.LJJII(FeedPlayContextObserver.U0).iterator();
                    while (it2.hasNext()) {
                        it2.next().yF(z2);
                    }
                }
                C812270Vmw.LIZIZ.getClass();
                if (aweme == null) {
                    return;
                }
                if (aweme.getVideo() == null && !aweme.isLive()) {
                    return;
                }
                int i = this.LIZ.mPlayStateHelper.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current play status: ");
                sb2.append(i);
                LJJJJIZL(aweme, "handlePlayInner", StringBuilderCache.release(sb2));
                if (!((Boolean) HandlePlayCorrentPlayState.LIZ.getValue()).booleanValue()) {
                    if (((Boolean) FixFirstVideoCannotPause.LIZ.getValue()).booleanValue() && i == 1 && (interfaceC1969607gp = this.LJJIFFI) != null && ((PlayerControllerV2) interfaceC1969607gp).LJJIFFI()) {
                        i = 2;
                    }
                } else {
                    BaseListFragmentPanel baseListFragmentPanel4 = this.LIZ;
                    baseListFragmentPanel4.getFeedContext();
                    boolean zLJIJJ = baseListFragmentPanel4.feedPlayerContext().LJIJJ();
                    BaseListFragmentPanel baseListFragmentPanel5 = this.LIZ;
                    baseListFragmentPanel5.getFeedContext();
                    boolean zLJIJ = baseListFragmentPanel5.feedPlayerContext().LJIJ();
                    if (i == 2) {
                        if (zLJIJ) {
                            LJJJJIZL(aweme, "handlePlayInner", "correct play status to pause. ");
                            i = 3;
                        }
                    } else if (i == 3 && zLJIJJ) {
                        LJJJJIZL(aweme, "handlePlayInner", "correct play status to playing. ");
                        i = 2;
                    }
                }
                if (i == 2) {
                    if (!aweme.isLive()) {
                        BaseListFragmentPanel baseListFragmentPanel6 = this.LIZ;
                        baseListFragmentPanel6.getFeedContext();
                        baseListFragmentPanel6.feedMobContext().LJIIZILJ(leafFeedViewHolder, aweme);
                        C1221690hmu.LIZ.getClass();
                        ((PlayerControllerV2) this.LJJIFFI).LJJIIZI();
                        C19893212lj.LJ(3, LJFF());
                        if (z) {
                            BaseListFragmentPanel baseListFragmentPanel7 = this.LIZ;
                            if (baseListFragmentPanel7 != null) {
                                baseListFragmentPanel7.showIvWhenPause();
                            } else {
                                CrashlyticsWrapper.catchException(new IllegalStateException("listFragmentPanel is null!"));
                            }
                        }
                        C927620a8b.LIZ().LIZJ();
                        EventBusWrapper.post(new PlayerControllerVideoStatusEvent(leafFeedViewHolder.getAweme(), LJFF(), this.LIZ.getPageType(), 1, this.LIZ, Boolean.valueOf(z2), 64));
                        return;
                    }
                    CrashlyticsWrapper.log(6, "BaseListFragmentPanel", "aweme is live aweme,maybe is bug?");
                    return;
                }
                if (i == 3) {
                    MobClickHelper.onEvent(LIZJ(), "click", "video_play", aweme.getAid(), 0L);
                    if (aweme.isLive()) {
                        IFeedPlayerView feedPlayerView = leafFeedViewHolder.getFeedPlayerView();
                        if (feedPlayerView != null && feedPlayerView.getContentType() == 2) {
                            feedPlayerView.resumeFeedPlay(aweme);
                        }
                        ((PlayerControllerV2) this.LJJIFFI).LJJIIZI();
                    } else {
                        if (aweme.getVideo().getProperPlayAddr() == null) {
                            return;
                        }
                        PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) this.LJJIFFI;
                        playerControllerV2.getClass();
                        playerControllerV2.LJJIJIIJIL(-1, aweme);
                    }
                    BaseListFragmentPanel baseListFragmentPanel8 = this.LIZ;
                    if (baseListFragmentPanel8 != null) {
                        if (z && z2) {
                            baseListFragmentPanel8.showIvWhenPlay();
                            return;
                        } else {
                            baseListFragmentPanel8.hideIvPlay();
                            return;
                        }
                    }
                    CrashlyticsWrapper.catchException(new IllegalStateException("listFragmentPanel is null!"));
                    return;
                }
                if (i == 0 && (baseListFragmentPanel = this.LIZ) != null && baseListFragmentPanel.isIvPlayVisible()) {
                    ((PlayerControllerV2) this.LJJIFFI).LJJJ(this.LIZ.getCurrentAweme(), true, null);
                    this.LIZ.hideIvPlay();
                    return;
                } else {
                    CrashlyticsWrapper.log(6, "BaseListFragmentPanel", "status:" + i + ",don't know how to do in this situation");
                    return;
                }
            }
            if (LIZJ() != null && LJJJIL(aweme)) {
                if (C14BS.LIZIZ.LJII().LLLIL(this.LIZ.getFragment())) {
                    DmtToast.makeNeutralToast(LIZJ(), R.string.__res_0x7f11b77c).show();
                    return;
                } else {
                    DmtToast.makeNeutralToast(LIZJ(), R.string.__res_0x7f11b6e3).show();
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("try to handlePlay, but can't meet the conditions, holder:");
            if (leafFeedViewHolder == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb3.append(z3);
            sb3.append(", player:");
            if (leafFeedViewHolder != null && leafFeedViewHolder.getFeedPlayerView() != null) {
                z4 = false;
            }
            sb3.append(z4);
            CrashlyticsWrapper.logException(new IllegalStateException(StringBuilderCache.release(sb3)));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("try to handlePlay,but can't meet the conditions,pageResume:");
        sb4.append(this.LIZ.mPageResumed);
        sb4.append(",isViewValid:");
        sb4.append(this.LIZ.isViewValid());
        CrashlyticsWrapper.log(4, "BaseListFragmentPanel", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("the stacktrace:");
        sb5.append(Log.getStackTraceString(new Throwable()));
        CrashlyticsWrapper.log(4, "BaseListFragmentPanel", StringBuilderCache.release(sb5));
    }
}
