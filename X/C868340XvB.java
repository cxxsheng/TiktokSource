package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS137S0000000_46;
import Y.AObjectS501S0100000_21;
import Y.AObserverS251S0100000_21;
import Y.ARunnableS357S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelState;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.flowfeed.adapter.FlowFeedPlayerHolder;
import com.ss.android.ugc.aweme.flowfeed.event.FollowVideoPlayStateEvent;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.flowfeed.utils.l;
import com.ss.android.ugc.aweme.flowfeed.utils.m;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.vh.ab.SearchVideoCardObserveEarPhoneFix;
import com.ss.android.ugc.aweme.flowfeed.vh.quick.FeedBottomVideoGroupModuleForSearch;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerify;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.performance.async.AsyncLoadSetting;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0XvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C868340XvB extends ViewOnAttachStateChangeListenerC868360XvD implements OnUIPlayListener, InterfaceC1665460tKf, C0Y8W {
    public static final /* synthetic */ int n5 = 0;
    public ViewGroup A4;
    public ViewGroup B4;
    public TextView C4;
    public ImageView D4;
    public ImageView E4;
    public TextView F4;
    public TextView G4;
    public ImageView H4;
    public ImageView I4;
    public TextView J4;
    public ViewGroup K4;
    public RemoteImageView L4;
    public DmtTextView M4;
    public DmtTextView N4;
    public ImageView O4;
    public ViewGroup P4;
    public ViewGroup Q4;
    public ViewGroup R4;
    public TextView S4;
    public final RotateAnimation T4;
    public C0YWY U4;
    public final PlayStatusHelper V4;
    public IPlayerManager W4;
    public C0Y11 X4;
    public boolean Y4;
    public MixVideoAvatarImageWithVerify Z4;
    public final boolean a5;
    public FeedInteractStickerManager b5;
    public QUIManager c5;
    public boolean d5;
    public BottomSheetPanelState e5;
    public boolean f5;
    public VideoItemParams g5;
    public boolean h5;
    public String i5;
    public m j5;
    public final C868590Xva k5;
    public int l5;
    public boolean m5;
    public ViewGroup n4;
    public KeepSurfaceTextureView o4;
    public ImageView p4;
    public TextView q4;
    public MarqueeView r4;
    public ViewGroup s4;
    public VideoPlayerProgressbar t4;
    public ImageView u4;
    public ViewGroup v4;
    public ImageView w4;
    public ImageView x4;
    public ViewGroup y4;
    public ViewGroup z4;

    public void C4(String str) {
    }

    public void J4(Aweme aweme, String str) {
    }

    public void K4(Aweme aweme) {
    }

    public void L4(int i) {
    }

    public boolean Y4() {
        return this instanceof AccurateQuestionAnswerViewHolder;
    }

    @Override // X.InterfaceC1665460tKf
    public Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    public void j4() {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void l2() {
    }

    public String n4() {
        return "from_follow_page";
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    public /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    public int p4() {
        return 1;
    }

    public String r4() {
        return null;
    }

    public String s4() {
        return null;
    }

    public void x4() {
    }

    public void y4(String str) {
    }

    public final boolean isAttached() {
        return this.g2;
    }

    public void k4() {
        i4();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public boolean r3() {
        return this.a5;
    }

    @Override // X.C0Y8W
    public final void LJLJJI() {
        ScrollStateObserver scrollStateObserver = this.G3;
        if (scrollStateObserver != null) {
            scrollStateObserver.LJIIIZ();
        }
    }

    public FeedBottomVideoGroupModuleForSearch h4() {
        return new FeedBottomVideoGroupModuleForSearch();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void k3() {
        if (this.p2) {
            T3();
        }
    }

    public AbstractC1023460cdB o4() {
        return this.f.LJJIJIIJIL();
    }

    public void I4() {
        C0Y11 c0y11 = this.X4;
        if (c0y11 != null) {
            c0y11.IU(this.b);
        }
    }

    public void b5() {
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJII();
        }
    }

    public final boolean isPlaying() {
        IPlayerManager iPlayerManager = this.W4;
        if (iPlayerManager != null && iPlayerManager.isPlaying()) {
            return true;
        }
        return false;
    }

    public Pair<Integer, Integer> l4() {
        return new Pair<>(32, 32);
    }

    public void stopAnimation() {
        C0YU2 c0yu2 = this.e;
        if (c0yu2 != null) {
            c0yu2.LIZJ();
        }
        MarqueeView marqueeView = this.r4;
        if (marqueeView != null) {
            marqueeView.LIZJ();
        }
    }

    public final boolean u4() {
        Aweme aweme = this.b;
        if (aweme != null && aweme.getVideo() != null) {
            return true;
        }
        return false;
    }

    private void R4() {
        this.U4.LJIILJJIL(q4());
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            this.U4.LJIIIZ(this.l5);
        } else {
            this.U4.LJIIJ();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void B3() {
        p pVarF3;
        super.B3();
        M4();
        if (this.b != null && (pVarF3 = f3()) != null) {
            pVarF3.LIZIZ = 0;
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void L3() {
        this.n4.setOutlineProvider(new C10838045p(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0705dd)));
        this.n4.setClipToOutline(true);
    }

    @Override // X.InterfaceC1665460tKf
    public final AbstractC1665450tKe LLJJJIL() {
        AbstractC1665450tKe abstractC1665450tKeNewInstanceInteractStickerWidget = C0Z1W.LIZ().newInstanceInteractStickerWidget();
        this.H2.load(R.id.l3o, abstractC1665450tKeNewInstanceInteractStickerWidget);
        return abstractC1665450tKeNewInstanceInteractStickerWidget;
    }

    public void S4() {
        Z4(false);
        this.x4.setVisibility(8);
        this.w4.setVisibility(0);
    }

    public void U4() {
        FollowStatisticsServiceImpl.LJJI().LJIJJLI(this.b, this.v2, this.C2, W2());
    }

    public Unit X4() {
        C0Y1L.LIZIZ().LIZLLL(q4());
        C0Y1L.LIZIZ().LIZJ = -1L;
        C0Y1L.LIZIZ().LJII = true;
        return Unit.INSTANCE;
    }

    public void c5() {
        p pVarF3 = f3();
        if (pVarF3 != null && this.W4 != null) {
            pVarF3.LJIIIZ(W2(), this.v2, this.C2);
        }
        this.x2 = true;
    }

    public void d4() {
        ViewGroup.LayoutParams layoutParams = this.v4.getLayoutParams();
        layoutParams.width = (int) (this.n4.getLayoutParams().width * 0.6f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.v4, layoutParams);
    }

    public boolean m4() {
        if (getContext() instanceof FragmentActivity) {
            return C860410XiO.Yk1((FragmentActivity) getContext(), W2()).a;
        }
        return false;
    }

    public void startAnimation() {
        C0YU2 c0yu2 = this.e;
        if (c0yu2 != null) {
            c0yu2.LJI();
        }
        MarqueeView marqueeView = this.r4;
        if (marqueeView != null && this.g2) {
            marqueeView.LIZIZ();
        }
    }

    public void wI() {
        this.U4.LIZJ();
        this.U4.LJIILJJIL(null);
        this.W4 = null;
        this.l5 = 0;
        this.V2 = false;
    }

    private void a5() throws Throwable {
        ViewGroup viewGroup = this.n4;
        if (viewGroup == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ofj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            return;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.itemView.getContext()), R.layout.__res_0x7f0d11a1, this.n4, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.0Xvc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = C868340XvB.n5;
            }
        });
        TimonTransmit.android_view_View_post(this.n4, new Runnable() { // from class: X.0O62
            @Override // java.lang.Runnable
            public final void run() {
                C868340XvB c868340XvB = this.a;
                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                c868340XvB.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = c868340XvB.n4.getWidth();
                layoutParams.height = c868340XvB.n4.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                c868340XvB.n4.addView(view);
                View view2 = c868340XvB.itemView;
                if (view2 != null && (view2 instanceof ViewGroup)) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(view2);
                    while (!linkedList.isEmpty()) {
                        ViewGroup viewGroup2 = (ViewGroup) linkedList.removeFirst();
                        if (viewGroup2 != null) {
                            for (int i = 0; i < viewGroup2.getChildCount(); i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setClickable(false);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setEnabled(false);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                                        linkedList.addLast(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
        setIsRecyclable(false);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void C3() {
        super.C3();
        if (C1699130uCy.LJJII(this.b, TextUtils.equals(W2(), "general_search"))) {
            MixEventExportExtensionKt.LJ(this.p1, this.b.getAid(), this.b.getAuthorUid(), this.b, "search_mix_bar", null, null, null, null, null, null, null, null, 8160);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void I3() {
        if (NoDoubleClickUtils.isDoubleClick(this.n4) || !h.LIZ()) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        k4();
        C4("click_video");
        y4("click_photo");
    }

    public void P4() {
        String strLJIIL;
        if (this.b != null) {
            Object[] objArr = new Object[2];
            ScrollStateObserver scrollStateObserver = this.G3;
            if (scrollStateObserver != null) {
                strLJIIL = scrollStateObserver.LJIIL();
            } else {
                strLJIIL = "";
            }
            objArr[0] = strLJIIL;
            objArr[1] = this.b.getAid();
            String.format("playVideoDelayed: name=%s, aid=%s", objArr);
        }
        QmiHandler.removeMessages2(this.L1, 16);
        Message message = new Message();
        message.what = 16;
        message.obj = this.b;
        this.L1.sendMessageDelayed(message, 50);
    }

    public void Q4() {
        String strLJIIL;
        if (this.b != null) {
            Object[] objArr = new Object[2];
            ScrollStateObserver scrollStateObserver = this.G3;
            if (scrollStateObserver != null) {
                strLJIIL = scrollStateObserver.LJIIL();
            } else {
                strLJIIL = "";
            }
            objArr[0] = strLJIIL;
            objArr[1] = this.b.getAid();
            String.format("playVideoImmediately: name=%s, aid=%s", objArr);
        }
        QmiHandler.removeMessages2(this.L1, 16);
        Message message = new Message();
        message.what = 16;
        message.obj = this.b;
        this.L1.sendMessage(message);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void T3() {
        Aweme aweme = this.b;
        if (aweme != null && aweme.getSearchRecalled()) {
            g3();
            return;
        }
        super.T3();
        if (u4()) {
            UrlModel resetCover = this.b.getVideo().getResetCover();
            if (resetCover == null) {
                resetCover = this.b.getVideo().getOriginCover();
            }
            w2(resetCover);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void h2() {
        super.h2();
        if (SearchVideoCardPerformanceOptimize.LIZ()) {
            return;
        }
        ViewGroup viewGroup = this.s4;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS58S0100000_21(this, 100));
        }
        TextView textView = this.q4;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 101));
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void onPause() {
        if (this.m5) {
            this.m5 = false;
            return;
        }
        if (!m4()) {
            super.onPause();
        }
        if (q3()) {
            stopAnimation();
            return;
        }
        pauseVideo();
        if (!FlowFeedPlayOptPreloadExperiment.LIZ()) {
            C13J7.LIZ().cancelAll();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void onResume() {
        this.C1 = false;
        KeepSurfaceTextureView keepSurfaceTextureView = this.o4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(8);
            this.o4.setVisibility(0);
            if (this.W4 == null || f3().LJI == null) {
                T3();
            }
        }
        V4(false);
    }

    public IPlayerManager q4() {
        IPlayerManager iPlayerManager;
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            this.W4 = FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext());
        } else if (this.W4 == null) {
            p pVarF3 = f3();
            if (pVarF3 != null && (iPlayerManager = pVarF3.LJI) != null) {
                this.W4 = iPlayerManager;
            } else {
                int i = C0YVD.LIZJ;
                this.W4 = C0LOC.LIZ.LIZ();
            }
        }
        return this.W4;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void r2() {
        if (u4()) {
            a4(this.b.getVideo().getWidth(), this.b.getVideo().getHeight(), this.n4);
            e4(this.n4.getLayoutParams().width, this.n4.getLayoutParams().height, 0, 0, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G4() {
        String simpleName;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && ((currentActivity instanceof InterfaceC1181330gjo) || !SearchVideoCardObserveEarPhoneFix.getEnable())) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            C21626919dg.Yk1(fragmentActivity).g.observe(fragmentActivity, new AObserverS251S0100000_21(this, 21));
            return;
        }
        Throwable th = new Throwable("Current Activity is Not SearchResultActivity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current Activity is");
        if (currentActivity != null) {
            simpleName = currentActivity.getClass().getSimpleName();
        } else {
            simpleName = "null";
        }
        sb.append(simpleName);
        EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
    }

    private void M4() {
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            if (FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext()) != null) {
                if (FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext()).LJJII() != null && this.b != null && !TextUtils.equals(FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext()).LJJII().getSourceId(), this.b.getAid())) {
                    return;
                }
                pauseVideo();
                return;
            }
            return;
        }
        pauseVideo();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void G2() {
        UserVerify userVerify;
        super.G2();
        if (Y4()) {
            User author = this.b.getAuthor();
            if (author != null) {
                userVerify = new UserVerify(author.getAvatarThumb(), author.getCustomVerify(), author.getEnterpriseVerifyReason(), Integer.valueOf(author.getVerificationType()), author.getWeiboVerify(), author.getAccountCertInfoStruct());
            } else {
                userVerify = null;
            }
            d5();
            MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify = this.Z4;
            if (mixVideoAvatarImageWithVerify != null) {
                mixVideoAvatarImageWithVerify.setVisibility(0);
                this.Z4.setUserData(userVerify, true);
                return;
            }
            return;
        }
        MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify2 = this.Z4;
        if (mixVideoAvatarImageWithVerify2 == null) {
            return;
        }
        mixVideoAvatarImageWithVerify2.setVisibility(8);
    }

    public final void LLJJL() {
        if (this.o4 == null) {
            return;
        }
        float[] fArr = new float[9];
        Matrix matrix = new Matrix();
        this.o4.getTransform(matrix);
        matrix.getValues(fArr);
        e4((int) (this.n4.getLayoutParams().width * fArr[0]), (int) (this.n4.getLayoutParams().height * fArr[4]), (int) fArr[2], (int) fArr[5], this.b);
    }

    public void T4() {
        Intent intent;
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJFF(W2(), this.v2, this.C2, this.x1);
            if ((this.itemView.getContext() instanceof Activity) && (intent = ((Activity) this.itemView.getContext()).getIntent()) != null && intent.getBooleanExtra("from_notification", false)) {
                String stringExtra = intent.getStringExtra("rule_id");
                if (!TextUtils.isEmpty(stringExtra)) {
                    VideoPlayEvent videoPlayEvent = new VideoPlayEvent(0);
                    videoPlayEvent.LJLJJLL = stringExtra;
                    videoPlayEvent.post();
                }
            }
        }
        this.x2 = false;
    }

    public void d5() {
        if (this.Z4 == null) {
            this.Z4 = new MixVideoAvatarImageWithVerify(getContext());
            View view = this.i;
            if (view != null && (view instanceof ViewGroup)) {
                ((ViewGroup) view).setClipChildren(false);
            }
            this.j.setClipChildren(false);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            Pair<Integer, Integer> pairL4 = l4();
            layoutParams.leftMargin = (int) ((UIUtils.dip2Px(getContext(), ((Integer) pairL4.first).intValue()) - this.Z4.getVerifyIconSize()) / 2.0f);
            layoutParams.topMargin = (int) ((UIUtils.dip2Px(getContext(), ((Integer) pairL4.second).intValue()) - this.Z4.getVerifyIconSize()) / 2.0f);
            this.j.addView(this.Z4, layoutParams);
        }
    }

    public void i4() {
        if (this.b == null) {
            return;
        }
        FollowStatisticsServiceImpl.LJJI().LJIJJ(this.b, W2());
        C0Y1L.LIZIZ().LIZLLL(q4());
        p pVarF3 = f3();
        C0Y1L.LIZIZ().LIZJ = pVarF3.LIZLLL;
        C0Y1L.LIZIZ().LJII = true;
        pVarF3.LJI = null;
        wI();
        C562600LvD.LIZ = o4();
        this.m5 = true;
        V4(true);
        j4();
    }

    public void pauseVideo() {
        String strLJIIL;
        if (this.b == null) {
            return;
        }
        Object[] objArr = new Object[2];
        ScrollStateObserver scrollStateObserver = this.G3;
        if (scrollStateObserver != null) {
            strLJIIL = scrollStateObserver.LJIIL();
        } else {
            strLJIIL = "";
        }
        objArr[0] = strLJIIL;
        objArr[1] = this.b.getAid();
        String.format("pauseVideo:  name=%s, aid=%s", objArr);
        QmiHandler.removeMessages2(this.L1, 16);
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LJZI(getContext())) {
            if (this.p2 || this.b2.isActive()) {
                this.U4.LJIIIIZZ();
            }
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void L2() {
        super.L2();
        g4();
        VideoPlayerProgressbar videoPlayerProgressbar = this.t4;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.setVisibility(8);
        }
        TextView textView = this.S4;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (C1975207hj.LIZ(this.b) && !TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(this.b).getTopTitle())) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zbk);
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d11a3);
                o2(4.0f, 13.0f, viewStub.inflate());
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3gz_res_0x7f0abf6f);
            this.S4 = textView2;
            if (textView2 != null) {
                textView2.setText(AwemeRawAdExtensions.LIZIZ(this.b).getTopTitle());
                this.S4.setVisibility(0);
            }
        }
        f4();
        if (C0W41.LIZ(this.b) && C1IUN.LIZJ.d(W2())) {
            if (this.C4 != null) {
                this.z4.setVisibility(8);
            }
            ViewGroup viewGroup = this.A4;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.K4;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.B4;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        }
        VideoItemParams videoItemParams = new VideoItemParams();
        this.g5 = videoItemParams;
        videoItemParams.LJLIIIL(this.p1);
        this.g5.LJJLIIIJJI(this.b);
        VideoItemParams videoItemParams2 = this.g5;
        videoItemParams2.isInFlowFeed = true;
        this.c5.bind(FeedBottomVideoGroupModuleForSearch.class, videoItemParams2);
    }

    public void f4() {
        boolean z;
        ViewGroup viewGroup;
        TextView textView;
        ViewGroup viewGroup2;
        if (this.b.getMixInfo() != null && this.b.getMixInfo().mixType == 5) {
            z = true;
            viewGroup = this.A4;
        } else {
            z = false;
            viewGroup = this.z4;
        }
        if (z) {
            textView = this.G4;
        } else {
            textView = this.C4;
        }
        if (l.LIZIZ(getContext(), this.b, viewGroup, textView, W2(), TextUtils.equals(W2(), "general_search"), new AObjectS501S0100000_21(this, 4))) {
            if (z) {
                ViewGroup viewGroup3 = this.z4;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                if (F4(this.b, W2())) {
                    ViewGroup viewGroup4 = this.A4;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(8);
                    }
                } else {
                    ViewGroup viewGroup5 = this.B4;
                    if (viewGroup5 != null) {
                        viewGroup5.setVisibility(8);
                    }
                }
                B4(this.b, Boolean.FALSE, W2());
            } else {
                ViewGroup viewGroup6 = this.A4;
                if (viewGroup6 != null) {
                    viewGroup6.setVisibility(8);
                }
            }
            ViewGroup viewGroup7 = this.K4;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(8);
            }
            ViewGroup viewGroup8 = this.B4;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup9 = this.A4;
        if (viewGroup9 != null) {
            viewGroup9.setVisibility(8);
        }
        if (!F4(this.b, W2())) {
            ReadingBarHelper.LIZLLL(getContext(), this.b, this.K4, this.L4, this.M4, W2(), this.f5, Boolean.valueOf(TextUtils.equals(W2(), "general_search")), null);
            if (this.K4.getVisibility() != 0 || (viewGroup2 = this.B4) == null) {
                return;
            }
            viewGroup2.setVisibility(8);
            return;
        }
        ViewGroup viewGroup10 = this.K4;
        if (viewGroup10 == null) {
            return;
        }
        viewGroup10.setVisibility(8);
    }

    public final void t4() {
        Aweme aweme;
        C0YWY c0ywy = this.U4;
        if (c0ywy.LJI == null) {
            c0ywy.LJIILJJIL(q4());
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        if (!this.C1 && (aweme = this.b) != null && aweme.getVideo() != null) {
            int i = this.V4.LIZ;
            if (i != 2 && i != 1) {
                if (i == 3 || i == 0) {
                    if (this.b.getVideo().getProperPlayAddr() == null) {
                        return;
                    }
                    this.Y4 = false;
                    FollowStatisticsServiceImpl.LJJI().LJIIJJI(this.b);
                    this.b.getVideo().setRationAndSourceId(this.b.getAid());
                    this.U4.LJIILJJIL(q4());
                    this.U4.LJIIJ();
                    I4();
                    if (f3() != null) {
                        f3().LIZIZ = 4;
                    }
                    L4(0);
                    C4("click_play_button");
                    y4("click_play_button");
                }
            } else {
                FollowStatisticsServiceImpl.LJJI().LJIILLIIL(this.b, W2());
                pauseVideo();
                this.Y4 = true;
                if (f3() != null) {
                    f3().LIZIZ = 3;
                }
                L4(1);
                C4("click_pause_button");
            }
            TimonTransmit.android_view_View_postDelayed(this.w4, new ARunnableS357S0100000_21(this, 12), 100L);
        }
    }

    public void g4() {
        String nickname;
        TextView textView = this.q4;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.p4;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08421c);
        }
        if (this.r4 == null) {
            return;
        }
        Music music = this.b.getMusic();
        if (music != null) {
            if (!this.b.isAd() && music.getMatchedPGCSoundInfo() != null && !TextUtils.isEmpty(music.getMatchedPGCSoundInfo().getShowInfo()) && music.getMusicStatus() != 0 && music.getPlayUrl().getUrlList().size() > 0 && this.b.getAuthor() != null && !this.b.getAuthor().isGovMediaVip()) {
                MarqueeView marqueeView = this.r4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getContext().getResources().getString(R.string.__res_0x7f1160cf, music.getMusicName(), music.getAuthorName()));
                sb.append("（");
                sb.append(getContext().getResources().getString(R.string.__res_0x7f1184dd));
                sb.append("：");
                sb.append(music.getMatchedPGCSoundInfo().getShowInfo());
                sb.append("）");
                marqueeView.setText(StringBuilderCache.release(sb));
                return;
            }
            this.r4.setText(this.itemView.getResources().getString(R.string.__res_0x7f1160cf, music.getMusicName(), music.getAuthorName()));
            return;
        }
        MarqueeView marqueeView2 = this.r4;
        Resources resources = this.itemView.getResources();
        Object[] objArr = new Object[2];
        objArr[0] = this.itemView.getResources().getString(R.string.__res_0x7f116028);
        if (this.b.getAuthor() == null) {
            nickname = "";
        } else {
            nickname = this.b.getAuthor().getNickname();
        }
        objArr[1] = nickname;
        marqueeView2.setText(resources.getString(R.string.__res_0x7f1160ce, objArr));
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void F3(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        Q4();
    }

    public void H4(View view) {
        ((InterfaceC868600Xvb) this.f).LJIIJ(this.b, view, this.itemView);
    }

    public void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        VideoPlayerProgressbar videoPlayerProgressbar = this.t4;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.LIZ((int) c871930Y2i.LIZ, c871930Y2i);
        }
    }

    @Subscribe
    public void onFollowFeedDetailEvent(C868690Xvk c868690Xvk) {
        if (getContext() == null) {
        } else {
            throw null;
        }
    }

    @Subscribe
    public void onPauseFollowVideoEvent(C0Y1B c0y1b) {
        if (this.V4.LIZ != 3) {
            pauseVideo();
        }
    }

    public void onPlayPrepare(String str) {
        IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
        if (iVideoPreloadManagerLIZ != null) {
            iVideoPreloadManagerLIZ.LJJJJLI(null);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void D3(int i) {
        super.D3(i);
        if ((i != 0 && i != 1) || this.Y4) {
            return;
        }
        if (this.h5) {
            P4();
        } else {
            Q4();
        }
    }

    public void E4(Aweme aweme) {
        if (C1683800toF.LIZ(aweme)) {
            this.U4.LJII();
        } else {
            this.U4.LJIILL();
        }
    }

    public void V4(boolean z) {
        if (getContext() instanceof FragmentActivity) {
            C860410XiO.Yk1((FragmentActivity) getContext(), W2()).a = z;
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 0) {
            I3();
        }
        if (message.what == 16) {
            O4((Aweme) message.obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
        if (!v4(str)) {
            return;
        }
        LLJJIJIIJIL(new C871930Y2i(7));
        N4(str, false, true);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPreparePlay(String str) {
        if (!v4(str)) {
            return;
        }
        LJJLJLI(2);
        this.V4.LIZ = 1;
        LLJJIJIIJIL(new C871930Y2i(2));
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        super.onViewAttachedToWindow(view);
        Aweme aweme = this.b;
        if (aweme != null && !aweme.getSearchRecalled()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            C868590Xva c868590Xva = this.k5;
            feedRecallHelper.getClass();
            FeedRecallHelper.LJII(c868590Xva);
        }
    }

    public final boolean v4(String str) {
        Aweme aweme = this.b;
        if (aweme != null && TextUtils.equals(str, aweme.getAid())) {
            return true;
        }
        return false;
    }

    private void Z4(boolean z) {
        if (z) {
            if (this.u4.getVisibility() != 0) {
                this.u4.startAnimation(this.T4);
                this.u4.setVisibility(0);
                return;
            }
            return;
        }
        if (this.u4.getVisibility() != 0) {
            return;
        }
        this.u4.clearAnimation();
        this.u4.setVisibility(8);
    }

    public void onPausePlay(String str) {
        if (!v4(str)) {
            return;
        }
        if (this.V4.LIZ != 3) {
            MarqueeView marqueeView = this.r4;
            if (marqueeView != null) {
                marqueeView.LIZ();
            }
            LJJLJLI(1);
            this.V4.LIZ = 3;
            LLJJIJIIJIL(new C871930Y2i(4));
        }
        if (!q3()) {
            c5();
        }
        N4(str, false, false);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!v4(str)) {
            return;
        }
        LLJJIJIIJIL(new C871930Y2i(6));
        R3(0L);
        U4();
        C16EO.LJJIFFI(this.b);
        EventBusWrapper.post(new C868640Xvf());
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayFailed(MediaError mediaError) {
        if (!v4(mediaError.sourceId)) {
            return;
        }
        T3();
        MarqueeView marqueeView = this.r4;
        if (marqueeView != null) {
            marqueeView.LIZ();
        }
        LLJJIJIIJIL(new C871930Y2i(1));
        LJJLJLI(1);
        N4(null, false, false);
    }

    public void LJJLJLI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.w4.setVisibility(8);
                        Z4(false);
                        this.x4.setVisibility(8);
                        return;
                    }
                    return;
                }
                this.w4.setVisibility(8);
                this.x4.setVisibility(8);
                Z4(true);
                return;
            }
            Z4(false);
            this.x4.setVisibility(8);
            this.w4.setVisibility(0);
            return;
        }
        this.w4.setVisibility(8);
        Z4(false);
        this.x4.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String id = playerFirstFrameEvent.getId();
        if (!v4(id)) {
            return;
        }
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJ = false;
        }
        C0Z1W.LIZ().setVideoId(id);
        g3();
        LLJJIJIIJIL(new C871930Y2i(5));
        T4();
        b5();
        if (TextUtils.equals(W2(), "homepage_follow") && (getContext() instanceof FragmentActivity)) {
            C1299460joL.Zk1((FragmentActivity) getContext()).al1();
        }
        C0YC6.LIZ();
        N4(playerFirstFrameEvent.getId(), true, false);
    }

    public void onRenderReady(PlayerEvent playerEvent) {
        int awemeType;
        if (this.C1 || !v4(playerEvent.LIZ)) {
            return;
        }
        C20058113Tk.LIZJ();
        LJJLJLI(0);
        startAnimation();
        this.V4.LIZ = 2;
        Aweme aweme = this.b;
        int i = this.u1;
        String str = playerEvent.LIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        C2266291DgO.LIZIZ(str, i, awemeType, this.b);
        EventBusWrapper.post(new C0Y16(this.b));
        LLJJIJIIJIL(new C871930Y2i(0, playerEvent.LIZJ));
    }

    public void onResumePlay(String str) {
        if (!v4(str)) {
            return;
        }
        if (this.e5 != BottomSheetPanelState.STATE_EXPAND && this.d5) {
            g3();
            LJJLJLI(0);
            startAnimation();
            this.V4.LIZ = 2;
            LLJJIJIIJIL(new C871930Y2i(11, this.U4.LJI(), this.U4.LIZLLL()));
            T4();
            b5();
            N4(str, true, false);
            return;
        }
        IPlayerManager iPlayerManager = this.W4;
        if (iPlayerManager != null) {
            iPlayerManager.LJIIIZ();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Aweme aweme;
        super.onViewDetachedFromWindow(view);
        Aweme aweme2 = this.b;
        if (aweme2 != null && aweme2.getSearchRecalled()) {
            this.b.setAwemeType(-1);
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        C868590Xva c868590Xva = this.k5;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIZ(c868590Xva);
        QmiHandler.removeMessages2(this.L1, 16);
        M4();
        stopAnimation();
        VideoPlayerProgressbar videoPlayerProgressbar = this.t4;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.setVisibility(8);
        }
        this.Y4 = false;
        if (this.W4 != null && (aweme = this.b) != null) {
            C13S7.LJ(aweme);
        }
        x4();
        if (this.p2) {
            if (!SearchVideoCardPerformanceOptimize.LIZ()) {
                T3();
            }
            if (this.W4 != null) {
                if (!FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
                    int i = C0YVD.LIZJ;
                    C0LOC.LIZ.LIZIZ(this.W4);
                }
                wI();
            }
        }
        K3();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void i3(View view) {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d118e);
        o2(4.0f, 0.0f, viewStub.inflate());
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_5_res_0x7f0aa4f3);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d118b);
        o2(6.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_e_res_0x7f0aa500);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d117d);
        o2(10.0f, 0.0f, viewStub3.inflate());
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zaj);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d1186);
        viewStub4.inflate();
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_d_res_0x7f0aa4ff);
        viewStub5.setLayoutResource(R.layout.__res_0x7f0d117e);
        this.Z = viewStub5.inflate();
        ViewStub viewStub6 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_z_res_0x7f0aa4ec);
        viewStub6.setLayoutResource(R.layout.__res_0x7f0d1180);
        viewStub6.inflate();
        ViewStub viewStub7 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_g_res_0x7f0aa502);
        viewStub7.setLayoutResource(R.layout.__res_0x7f0d1189);
        o2(12.0f, 0.0f, viewStub7.inflate());
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        if (com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LIZIZ(r0) != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void O4(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C868340XvB.O4(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void n3(FollowFeedLayout followFeedLayout) {
        super.n3(followFeedLayout);
        this.n4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.lk0);
        this.o4 = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._0ff_res_0x7f0aac3f);
        this.p4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rsx);
        this.q4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rtp);
        this.r4 = (MarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rux);
        this.s4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.od9);
        this.t4 = (VideoPlayerProgressbar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._4hu_res_0x7f0ac5e5);
        this.u4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.kf__res_0x7f0a4712);
        this.v4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.od7);
        this.w4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.iv_play);
        this.x4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.naa);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.y___res_0x7f0aa4f9);
        this.y4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.l3o);
        this.z4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rd3);
        this.A4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvg);
        this.B4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.y_o_res_0x7f0aa50a);
        this.C4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rdj);
        this.G4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvd);
        this.D4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rd0);
        this.H4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvf);
        this.E4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.p0o);
        this.I4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvi);
        this.F4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rea);
        this.J4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvj);
        this.K4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vg3);
        this.L4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vg4);
        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vg1);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vg6);
        this.O4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvf);
        this.P4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.req);
        this.Q4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vvm);
        this.R4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.vgz);
        ImageView imageView = this.w4;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS58S0100000_21(this, 90));
            if (followFeedLayout.getContext() != null) {
                this.w4.setContentDescription(followFeedLayout.getContext().getString(R.string.__res_0x7f1130e6));
            }
        }
        ImageView imageView2 = this.x4;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS58S0100000_21(this, 92));
            if (followFeedLayout.getContext() != null) {
                this.x4.setContentDescription(followFeedLayout.getContext().getString(R.string.__res_0x7f1130e5));
            }
        }
    }

    public final boolean F4(Aweme aweme, String str) {
        if (str.equals("playlet") || aweme.seriesInfo == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onBuffering(String str, boolean z) {
        int i;
        if (!v4(str)) {
            return;
        }
        LLJJIJIIJIL(new C871930Y2i(z));
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        LJJLJLI(i);
    }

    public static void w4(C868340XvB c868340XvB, Set set) throws Throwable {
        int i;
        if (c868340XvB.b != null && !CollectionUtils.isEmpty(set) && set.contains(c868340XvB.b.getAid())) {
            PlayStatusHelper playStatusHelper = c868340XvB.V4;
            if (playStatusHelper != null && ((i = playStatusHelper.LIZ) == 1 || i == 2 || i == 4)) {
                c868340XvB.pauseVideo();
                c868340XvB.a5();
            }
            c868340XvB.b.setSearchRecalled(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayProgressChange(String str, long j, long j2) {
        if (!v4(str)) {
            return;
        }
        int iLIZLLL = (int) this.U4.LIZLLL();
        if (iLIZLLL <= 0) {
            iLIZLLL = this.l5;
        }
        this.l5 = iLIZLLL;
        C1693360u3f.LJIIJ(W2(), this.b, null, j);
    }

    public final void B4(Aweme aweme, Boolean bool, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", bool.booleanValue() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("search_result_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam(new HashMap<>(C0YR2.LIZLLL(aweme, "search_related_video_bar_show", this.p1)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_related_video_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.vh.FollowVideoViewHolder", "com.ss.android.ugc.aweme.flowfeed.vh.FollowVideoViewHolder", "mobSearchRelatedVideoBarShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Boolean;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0042 -> B:22:0x0050). Please report as a decompilation issue!!! */
    public final void N4(String str, boolean z, boolean z2) {
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(7))).booleanValue()) {
            if (str == null) {
                Aweme aweme = this.b;
                if (aweme != null && aweme.getNewSourceId() != null) {
                    str = this.b.getNewSourceId();
                } else {
                    str = "";
                }
            }
            try {
                IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
                if (iVideoPendantLIZIZ != null) {
                    if (z2) {
                        iVideoPendantLIZIZ.onPlayCompleted(str);
                    } else if (z) {
                        iVideoPendantLIZIZ.onStartPlayVideo(str);
                    } else {
                        iVideoPendantLIZIZ.onStopPlayVideo(str);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.vh.fol16", "penstacha1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        EventBusWrapper.post(new FollowVideoPlayStateEvent(Boolean.valueOf(z), Boolean.valueOf(z2), str, this.b));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    @Override // X.ViewOnAttachStateChangeListenerC868360XvD, com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLILL(int r6, com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r7, java.util.Map<java.lang.Object, java.util.Set<java.lang.String>> r8) {
        /*
            r5 = this;
            super.LLILL(r6, r7, r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            java.lang.Object r4 = r8.get(r0)
            java.util.Set r4 = (java.util.Set) r4
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r7.getAweme()
            if (r4 == 0) goto L80
            if (r2 == 0) goto L80
            java.lang.String r0 = "interaction_stickers"
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r1 = r5.b5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b
            r1.LJIIJJI(r0)
            com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r0 = r5.b5
            r0.LIZJ()
            com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r1 = r5.b5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b
            r1.LJIIJJI(r0)
            com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r0 = r5.b5
            r0.LIZ()
        L35:
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r2.getStatus()
            java.lang.Object r3 = r8.get(r0)
            java.util.Set r3 = (java.util.Set) r3
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r2.getSearchExtraStruct()
            java.lang.Object r1 = r8.get(r0)
            java.util.Set r1 = (java.util.Set) r1
            r2 = 1
            if (r1 == 0) goto L83
            java.lang.String r0 = "searchShopStruct"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L5c
            java.lang.String r0 = "viewControlStruct"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L83
        L5c:
            r1 = 1
        L5d:
            if (r3 == 0) goto L81
            java.lang.String r0 = "anchor_info"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L81
        L67:
            if (r1 != 0) goto L6b
            if (r2 == 0) goto L75
        L6b:
            r5.g4()
            r5.J2()
            if (r1 != 0) goto L7d
            if (r2 != 0) goto L7d
        L75:
            java.lang.String r0 = "mix_info"
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L80
        L7d:
            r5.f4()
        L80:
            return
        L81:
            r2 = 0
            goto L67
        L83:
            r1 = 0
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C868340XvB.LLILL(int, com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed, java.util.Map):void");
    }

    public void e5(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView) {
        C878690YSi.LIZIZ(f, i, i2, keepSurfaceTextureView);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        super.t2(aweme, list, list2, interfaceC868510XvS);
        this.U4.LJIILIIL(aweme);
        this.U4.LJII = W2();
        this.V4.LIZ = 0;
        if (aweme != null && aweme.getSearchRecalled()) {
            a5();
        }
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LIZIZ = 0;
        }
        d4();
        this.b5.LJIIJJI(this.b);
        this.b5.LIZJ();
        this.b5.LJIIJJI(this.b);
        this.b5.LIZ();
        S4();
        this.l5 = 0;
        this.V2 = false;
    }

    public final void e4(int i, int i2, int i3, int i4, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        C1665280tKN c1665280tKN = new C1665280tKN();
        c1665280tKN.LIZIZ = this.b.getAuthorUid();
        c1665280tKN.LIZ = W2();
        c1665280tKN.LIZJ = this.b.getAid();
        c1665280tKN.LIZLLL = C1972707hK.LIZ.LIZIZ(this.b.getRequestId());
        this.b5.LJIIJJI(aweme);
        FeedInteractStickerManager feedInteractStickerManager = this.b5;
        feedInteractStickerManager.LIZLLL = new C1665380tKX(i, i2, i3, i4);
        feedInteractStickerManager.LJ = c1665280tKN;
        feedInteractStickerManager.LJIIIIZZ = false;
        feedInteractStickerManager.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Xva] */
    public C868340XvB(FollowFeedLayout followFeedLayout, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q, boolean z) {
        super(followFeedLayout, interfaceC872300Y3t, a0Var, interfaceC872790Y5q);
        this.V4 = new PlayStatusHelper();
        this.d5 = true;
        this.e5 = null;
        this.h5 = true;
        this.i5 = "";
        this.j5 = null;
        this.k5 = new InterfaceC1971307h6() { // from class: X.0Xva
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set set) throws Throwable {
                C868340XvB.w4(this.a, set);
            }
        };
        this.l5 = 0;
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(this.o4);
        C0YWY c0ywy = new C0YWY(this.o4, FlowFeedPlayOptUseSingletonExperiment.LIZ() ? null : this);
        this.U4 = c0ywy;
        VideoPlayerProgressbar videoPlayerProgressbar = this.t4;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.setPlayVideoHelper(c0ywy);
        }
        videoSurfaceHolderImplLJJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0XvC
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                C868340XvB c868340XvB = this.a;
                if (c868340XvB.p2) {
                    c868340XvB.T3();
                }
                EventBusWrapper.unregister(this.a);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                if (this.a.u4()) {
                    C868340XvB c868340XvB = this.a;
                    c868340XvB.e5(c868340XvB.b.getVideo().getHeight() / this.a.b.getVideo().getWidth(), i, i2, c868340XvB.o4);
                    this.a.LLJJL();
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                C868340XvB c868340XvB = this.a;
                c868340XvB.C1 = false;
                if (c868340XvB.g2 && c868340XvB.b2.isActive()) {
                    C868340XvB c868340XvB2 = this.a;
                    c868340XvB2.H1.LJIJI(c868340XvB2.G3);
                    this.a.H1.LJII();
                }
                if (this.a.u4()) {
                    C868340XvB c868340XvB3 = this.a;
                    c868340XvB3.e5(c868340XvB3.b.getVideo().getHeight() / this.a.b.getVideo().getWidth(), i, i2, c868340XvB3.o4);
                    this.a.LLJJL();
                }
                EventBusWrapper.register(this.a);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        });
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.T4 = rotateAnimation;
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(1000L);
        this.a5 = z;
        if (z) {
            this.f2481J.setDisplayType(true);
        }
        AsyncLoadSetting asyncLoadSetting = C882040YcB.LIZ;
        if (asyncLoadSetting.getEnableAsyncCreate()) {
            TimonTransmit.android_view_View_post(followFeedLayout, new ARunnableS357S0100000_21(this, 13));
        } else {
            G4();
        }
        this.b5 = new FeedInteractStickerManager(this);
        Context context = followFeedLayout.getContext();
        if (context instanceof AppCompatActivity) {
            RunnableC868530XvU runnableC868530XvU = new RunnableC868530XvU(this, C1078610e48.LIZ((AppCompatActivity) context), context);
            if (asyncLoadSetting.getEnableAsyncCreate()) {
                TimonTransmit.android_view_View_post(followFeedLayout, runnableC868530XvU);
            } else {
                runnableC868530XvU.run();
            }
        }
        if (this.B4 != null && this.c5 == null) {
            QUIManager qUIManager = new QUIManager();
            this.c5 = qUIManager;
            qUIManager.init(h4(), getContext());
            this.B4.addView(this.c5.rootView());
        }
    }
}
