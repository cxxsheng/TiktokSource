package com.bytedance.android.gamecp_business_impl.service.anchor;

import X.C1007470cDO;
import X.C1025120cfr;
import X.C12IV;
import X.C1328480kZ9;
import X.C1637570sbg;
import X.C1972707hK;
import X.C20199413u1;
import X.C21563019Kf;
import X.C882420Ycn;
import X.C945080aal;
import X.C946520ad5;
import X.C946690adM;
import X.CountDownTimerC21562819Kd;
import X.InterfaceC19633611kx;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import Y.ACallableS132S0200000_39;
import Y.ACallableS409S0100000_22;
import Y.AConsumerS131S0100000_44;
import Y.AOSubscribeS87S1100000_22;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS104S1200000_22;
import kotlin.jvm.internal.ALambdaS162S0400000_44;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GamePromoteFeedAnchorImpl implements IFeedAnchorFrameworkService, OnUIPlayListener {
    public static volatile GamePromoteFeedAnchorImpl o;
    public long a;
    public Disposable b;
    public C21563019Kf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public AObjectS95S0200000_44 h;
    public AObjectS95S0200000_44 i;
    public C20199413u1 j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(167));
    public final C946690adM l = new C946690adM(this);

    /* renamed from: m, reason: collision with root package name */
    public final GamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1 f5528m = new GamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1();
    public volatile String n;

    public static GamePromoteFeedAnchorImpl LJJIFFI() {
        if (o == null) {
            synchronized (GamePromoteFeedAnchorImpl.class) {
                if (o == null) {
                    o = new GamePromoteFeedAnchorImpl();
                }
            }
        }
        return o;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13017;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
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
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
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
    public final /* synthetic */ void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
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
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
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
    public final /* synthetic */ void onPlaying(String str) {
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
    public final /* synthetic */ void onPreparePlay(String str) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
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

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return this.l;
    }

    public static void LJJ() {
        IGameCPService gameCPService;
        try {
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ && (gameCPService = GameCPManager.getGameCPService()) != null) {
                gameCPService.k(null, null, new InterfaceC19633611kx() { // from class: X.19Kn
                    @Override // X.InterfaceC19633611kx
                    public final JSONObject LIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC19633611kx
                    public final boolean LIZIZ() {
                        return true;
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam4", "closeGameDetailPreloadAI", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJIIZ(String str) {
        GameCPLogger.LIZ("GamePromoteFeedAnchorImpl", str);
    }

    public final void LJJIIZI(String str) {
        GameCPLogger.LIZIZ("GamePromoteFeedAnchorImpl", str);
    }

    public final InterfaceC21562519Ka LJJIII(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr == null) {
            LJJIIZ("videoItemParams.feedItemFragment is null");
            return null;
        }
        return (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class);
    }

    public static void LJJIJ(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        AnchorAction anchorAction;
        String str;
        String str2 = commonAnchorBasicInfoStruct.extra;
        if (str2 != null) {
            try {
                if (new JSONObject(str2).optBoolean("should_ad_track", false) && (anchorAction = commonAnchorBasicInfoStruct.action) != null && (str = anchorAction.schema) != null) {
                    Uri uriBuild = Uri.parse(str).buildUpon().appendQueryParameter("log_extra", commonAnchorBasicInfoStruct.tracerInfo).appendQueryParameter(MiPushMessage.KEY_EXTRA, str2).build();
                    AnchorAction anchorAction2 = commonAnchorBasicInfoStruct.action;
                    if (anchorAction2 != null) {
                        anchorAction2.schema = uriBuild.toString();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "shoadtra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends QViewModel> T LJIJJLI(Class<T> cls, Fragment fragment) {
        try {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            return (T) new ViewModelProvider(fragment, ((QViewModelOwner) fragment).getFactory()).get(cls);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "asvmoffr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJI(VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C21563019Kf c21563019Kf = new C21563019Kf(new ALambdaS313S0300000_39(videoItemParams, this, qUIModuleBusinessScene, 24));
        this.c = c21563019Kf;
        c21563019Kf.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CustomCountDownTimer_start_handler");
        c21563019Kf.LJ = transmitHandler;
        CountDownTimerC21562819Kd countDownTimerC21562819Kd = new CountDownTimerC21562819Kd(c21563019Kf.LIZJ, c21563019Kf);
        CallbackContextCarrier.captureAndSet(countDownTimerC21562819Kd);
        c21563019Kf.LIZIZ = countDownTimerC21562819Kd.start();
    }

    public final void LJJIIJZLJL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        try {
            LJJIIJ(videoItemParams, commonAnchorBasicInfoStruct);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "hspesc", "java/lang/Exception", ProfileManager.VERSION);
            LJJIIZI("拼接云游戏参数错误：" + e);
        }
        try {
            LJJIJ(commonAnchorBasicInfoStruct);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.gam3.se.an.gam4", "hspesc", "java/lang/Exception", ProfileManager.VERSION);
            LJJIIZI("星图游戏锚点拼接参数错误：" + e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJJII(java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r5 = ""
            r6 = 0
            r1 = 1
            r4 = 0
            if (r7 == 0) goto Lf
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto Lf
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            if (r0 != 0) goto L51
            if (r8 == 0) goto L51
            int r0 = r8.length()     // Catch: java.lang.Throwable -> L57
            if (r0 > 0) goto L1b
            r1 = 0
        L1b:
            if (r1 != 0) goto L1e
            r8 = r6
        L1e:
            if (r8 == 0) goto L51
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L57
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L57
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "simple_game_info_msg"
            java.lang.String r0 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> L57
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L57
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L57
            if (r0 <= 0) goto L51
            int r2 = r3.length()     // Catch: java.lang.Throwable -> L57
        L3a:
            if (r4 >= r2) goto L51
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r3, r4)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "game_id"
            java.lang.String r0 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> L57
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L4d
            goto L50
        L4d:
            int r4 = r4 + 1
            goto L3a
        L50:
            return r1
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L57
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L57
            return r6
        L57:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.gam3.se.an.gam4"
            java.lang.String r2 = "fingai"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl.LJJII(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public static void LJJIJIL(Aweme aweme, boolean z) {
        IGameCPService gameCPService;
        String aid;
        IGameCPService gameCPService2;
        if (z) {
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ && (gameCPService2 = GameCPManager.getGameCPService()) != null) {
                gameCPService2.preloadCloudGamePlugin();
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ && (gameCPService = GameCPManager.getGameCPService()) != null) {
                String id = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                    AnchorInfo anchorInfo = aweme.getAnchorInfo();
                    if (anchorInfo != null) {
                        id = anchorInfo.getId();
                    }
                } else {
                    aid = null;
                }
                gameCPService.setVideoGamePromoteAnchorState(z, aid, id);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void LJJIIJ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) throws JSONException {
        String str;
        Uri uri;
        AnchorAction anchorAction = commonAnchorBasicInfoStruct.action;
        if (anchorAction != null && (str = anchorAction.schema) != null && (uri = Uri.parse(str)) != null && uri.getQueryParameterNames().contains("cloud_game_info")) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                if (Intrinsics.areEqual(str2, "cloud_game_info")) {
                    try {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter != null) {
                            JSONObject jSONObject = new JSONObject(queryParameter);
                            JSONObject jSONObject2 = new JSONObject(jSONObject.optString(MiPushMessage.KEY_EXTRA));
                            Intrinsics.checkNotNull(jSONObject2.optString("video_enter_from"));
                            if (!(!StringsKt__StringsKt.isBlank(r0))) {
                                jSONObject2.put("video_enter_from", videoItemParams.getEventType());
                                jSONObject.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                builderBuildUpon.appendQueryParameter("cloud_game_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "hclo2gasc", "java/lang/Exception", ProfileManager.VERSION);
                        LJJIIZI("handleCloudGameSchema error");
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            AnchorAction anchorAction2 = commonAnchorBasicInfoStruct.action;
            if (anchorAction2 != null) {
                anchorAction2.schema = builderBuildUpon.build().toString();
            }
        }
    }

    public final void LJJIZ(final Context context, VideoItemParams videoItemParams) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        final String str;
        final String str2;
        String strOptString;
        String aid;
        String authorUid;
        String requestId;
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        String str3;
        CommonAnchorStruct commonAnchorStruct3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        CommonAnchorStruct commonAnchorStruct4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct.extra != null) {
            Aweme aweme2 = videoItemParams.getAweme();
            String str4 = "";
            if (aweme2 == null || (commonAnchorStruct4 = aweme2.commonAnchor) == null || (commonAnchorBasicInfoStruct4 = commonAnchorStruct4.basicInfo) == null || (str = commonAnchorBasicInfoStruct4.id) == null) {
                str = "";
            }
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 == null || (commonAnchorStruct3 = aweme3.commonAnchor) == null || (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) == null || (str2 = commonAnchorBasicInfoStruct3.extra) == null) {
                str2 = "{}";
            }
            Aweme aweme4 = videoItemParams.getAweme();
            String str5 = ProfileManager.VERSION;
            if (aweme4 == null || (commonAnchorStruct2 = aweme4.commonAnchor) == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) == null || (str3 = commonAnchorBasicInfoStruct2.tracerInfo) == null) {
                strOptString = "";
            } else {
                try {
                    strOptString = new JSONObject(str3).optString("promote_game_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "trarel3gamins2sta", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trackRelatedGamesInstallStatus tracerInfo exception：");
                    sb.append(e);
                    LJJIIZI(StringBuilderCache.release(sb));
                }
            }
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("game_name", strOptString);
            pairArr[1] = TuplesKt.to("promote_game_id", str);
            pairArr[2] = TuplesKt.to("promote_scene", UGCMonitor.TYPE_VIDEO);
            String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            pairArr[3] = TuplesKt.to("enter_from", eventType);
            Aweme aweme5 = videoItemParams.getAweme();
            if (aweme5 == null || !aweme5.isAd()) {
                str5 = "0";
            }
            pairArr[4] = TuplesKt.to("is_ads", str5);
            Aweme aweme6 = videoItemParams.getAweme();
            if (aweme6 == null || (aid = aweme6.getAid()) == null) {
                aid = "";
            }
            pairArr[5] = TuplesKt.to("content_id", aid);
            Aweme aweme7 = videoItemParams.getAweme();
            if (aweme7 == null || (authorUid = aweme7.getAuthorUid()) == null) {
                authorUid = "";
            }
            pairArr[6] = TuplesKt.to("creator_id", authorUid);
            Aweme aweme8 = videoItemParams.getAweme();
            if (aweme8 != null && (requestId = aweme8.getRequestId()) != null) {
                str4 = requestId;
            }
            pairArr[7] = TuplesKt.to("request_id", str4);
            final Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl$trackRelatedGamesInstallStatus$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
                
                    if (r3 == null) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
                
                    r2 = r3.length();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
                
                    if (r4 >= r2) goto L28;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
                
                    r1 = r3.optString(r4, "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "optString(...)");
                    r8.add(r1);
                    r4 = r4 + 1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
                
                    r3 = new org.json.JSONObject(r3.optString("game_attr", "{}")).optJSONArray("related_pkg_names");
                 */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        r10 = this;
                        java.lang.String r5 = ""
                        java.util.ArrayList r8 = new java.util.ArrayList
                        r8.<init>()
                        org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L69
                        java.lang.String r0 = r2     // Catch: java.lang.Exception -> L69
                        r2.<init>(r0)     // Catch: java.lang.Exception -> L69
                        org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Exception -> L69
                        java.lang.String r1 = "simple_game_info_msg"
                        java.lang.String r0 = "[]"
                        java.lang.String r0 = r2.optString(r1, r0)     // Catch: java.lang.Exception -> L69
                        r7.<init>(r0)     // Catch: java.lang.Exception -> L69
                        int r0 = r7.length()     // Catch: java.lang.Exception -> L69
                        if (r0 <= 0) goto L8a
                        int r6 = r7.length()     // Catch: java.lang.Exception -> L69
                        r4 = 0
                        r2 = 0
                    L27:
                        if (r2 >= r6) goto L8a
                        org.json.JSONObject r3 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r7, r2)     // Catch: java.lang.Exception -> L69
                        java.lang.String r0 = "game_id"
                        java.lang.String r1 = r3.optString(r0, r5)     // Catch: java.lang.Exception -> L69
                        java.lang.String r0 = r3     // Catch: java.lang.Exception -> L69
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L69
                        if (r0 == 0) goto L55
                        org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L69
                        java.lang.String r1 = "game_attr"
                        java.lang.String r0 = "{}"
                        java.lang.String r0 = r3.optString(r1, r0)     // Catch: java.lang.Exception -> L69
                        r2.<init>(r0)     // Catch: java.lang.Exception -> L69
                        java.lang.String r0 = "related_pkg_names"
                        org.json.JSONArray r3 = r2.optJSONArray(r0)     // Catch: java.lang.Exception -> L69
                        if (r3 == 0) goto L8a
                        int r2 = r3.length()     // Catch: java.lang.Exception -> L69
                        goto L58
                    L55:
                        int r2 = r2 + 1
                        goto L27
                    L58:
                        if (r4 >= r2) goto L8a
                        java.lang.String r1 = r3.optString(r4, r5)     // Catch: java.lang.Exception -> L69
                        java.lang.String r0 = "optString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L69
                        r8.add(r1)     // Catch: java.lang.Exception -> L69
                        int r4 = r4 + 1
                        goto L58
                    L69:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$trackRelatedGamesInstallStatus$2"
                        java.lang.String r0 = "inv1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl r2 = r4
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "parse relatedPkgNames exception："
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.LJJIIZI(r0)
                    L8a:
                        boolean r0 = r8.isEmpty()
                        if (r0 != 0) goto La1
                        com.bytedance.android.gamecp.base.core.service.IGameCPService r4 = com.bytedance.android.gamecp_business_api.GameCPManager.getGameCPService()
                        if (r4 == 0) goto La1
                        android.content.Context r5 = r5
                        com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource r6 = com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource.VIDEO_ANCHOR
                        java.lang.String r7 = r3
                        java.util.Map<java.lang.String, java.lang.String> r9 = r6
                        r4.LLZZZIL(r5, r6, r7, r8, r9)
                    La1:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl$trackRelatedGamesInstallStatus$2.invoke():java.lang.Object");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    public final void LJJIJIIJI(final VideoItemParams videoItemParams, final QUIModuleBusinessScene qUIModuleBusinessScene, final String str) {
        Task.call(new Callable() { // from class: X.0adL
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String authorUid;
                String str2;
                String requestId;
                String aid;
                String str3;
                AwemeRawAd awemeRawAdLIZIZ;
                boolean z;
                String str4;
                CommonAnchorStruct commonAnchorStruct;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                AnchorAction anchorAction;
                CommonAnchorStruct commonAnchorStruct2;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
                AnchorTextInfo anchorTextInfo;
                String str5;
                CommonAnchorStruct commonAnchorStruct3;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
                AnchorTextInfo anchorTextInfo2;
                CommonAnchorStruct commonAnchorStruct4;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
                Unit unit;
                CommonAnchorStruct commonAnchorStruct5;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct5;
                String str6;
                String string;
                GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = this.a;
                VideoItemParams videoItemParams2 = videoItemParams;
                QUIModuleBusinessScene qUIModuleBusinessScene2 = qUIModuleBusinessScene;
                String str7 = str;
                gamePromoteFeedAnchorImpl.getClass();
                String str8 = "";
                HashMap map = new HashMap();
                String str9 = null;
                try {
                    Aweme aweme = videoItemParams2.getAweme();
                    if (aweme != null && (commonAnchorStruct5 = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct5 = commonAnchorStruct5.basicInfo) != null && (str6 = commonAnchorBasicInfoStruct5.tracerInfo) != null) {
                        JSONObject jSONObject = new JSONObject(str6);
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object objOpt = jSONObject.opt(next);
                            if (objOpt == null || (string = objOpt.toString()) == null) {
                                string = "";
                            }
                            map.put(next, string);
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam4", "senme", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    C1007470cDO c1007470cDO = new C1007470cDO();
                    c1007470cDO.LJFF("enter_method", "click_label");
                    c1007470cDO.LJFF("enter_from", videoItemParams2.getEventType());
                    Aweme aweme2 = videoItemParams2.getAweme();
                    if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                        authorUid = "";
                    }
                    c1007470cDO.LJFF("author_id", authorUid);
                    Aweme aweme3 = videoItemParams2.getAweme();
                    if (aweme3 == null || (commonAnchorStruct4 = aweme3.commonAnchor) == null || (commonAnchorBasicInfoStruct4 = commonAnchorStruct4.basicInfo) == null || (str2 = commonAnchorBasicInfoStruct4.id) == null) {
                        str2 = "";
                    }
                    c1007470cDO.LJFF("anchor_id", str2);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    LogPbBean logPbBean = new LogPbBean();
                    Aweme aweme4 = videoItemParams2.getAweme();
                    if (aweme4 == null || (requestId = aweme4.getRequestId()) == null) {
                        requestId = "";
                    }
                    logPbBean.setImprId(requestId);
                    c1007470cDO.LJFF("log_pb", c882420Ycn.LIZ(logPbBean));
                    Aweme aweme5 = videoItemParams2.getAweme();
                    if (aweme5 == null || (aid = aweme5.getAid()) == null) {
                        aid = "";
                    }
                    c1007470cDO.LJFF("group_id", aid);
                    Aweme aweme6 = videoItemParams2.getAweme();
                    if (aweme6 == null || (commonAnchorStruct3 = aweme6.commonAnchor) == null || (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc) == null || (str3 = anchorTextInfo2.content) == null) {
                        str3 = "";
                    }
                    c1007470cDO.LJFF("anchor_title", str3);
                    Aweme aweme7 = videoItemParams2.getAweme();
                    if (aweme7 != null && (commonAnchorStruct2 = aweme7.commonAnchor) != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct2.title) != null && (str5 = anchorTextInfo.content) != null) {
                        str8 = str5;
                    }
                    c1007470cDO.LJFF("anchor_title_tag", str8);
                    JSONObject jSONObject2 = new JSONObject();
                    Aweme aweme8 = videoItemParams2.getAweme();
                    if (aweme8 != null && (commonAnchorStruct = aweme8.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
                        str9 = anchorAction.schema;
                    }
                    jSONObject2.put("value", str9);
                    c1007470cDO.LJFF("related_component", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    c1007470cDO.LJ(map);
                    if (qUIModuleBusinessScene2 == QUIModuleBusinessScene.COMMENT) {
                        c1007470cDO.LIZLLL("show_from", "comment_panel");
                    }
                    if (qUIModuleBusinessScene2 == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                        c1007470cDO.LIZLLL("show_from", "title_toast");
                    }
                    Aweme aweme9 = videoItemParams2.getAweme();
                    if (aweme9 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme9)) != null) {
                        if (!awemeRawAdLIZIZ.isHardAd()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zIsDoubleStock = awemeRawAdLIZIZ.isDoubleStock();
                        c1007470cDO.LJFF("cid", awemeRawAdLIZIZ.getCreativeIdStr());
                        c1007470cDO.LJFF("log_extra", awemeRawAdLIZIZ.getLogExtra());
                        String str10 = "0";
                        if (!z) {
                            str4 = "0";
                        } else {
                            str4 = ProfileManager.VERSION;
                        }
                        c1007470cDO.LJFF("is_soft_ad", str4);
                        if (zIsDoubleStock) {
                            str10 = ProfileManager.VERSION;
                        }
                        c1007470cDO.LJFF("is_double_stock", str10);
                        c1007470cDO.LIZLLL("is_from_ad", ProfileManager.VERSION);
                    }
                    gamePromoteFeedAnchorImpl.LIZJ(c1007470cDO, videoItemParams2, qUIModuleBusinessScene2);
                    IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                    if (iAppLogDepend != null) {
                        iAppLogDepend.onEventV3Map(str7, c1007470cDO.LIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "senme", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendMobEvent exception");
                    sb.append(e);
                    gamePromoteFeedAnchorImpl.LJJIIZI(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    public final void LJJIJLIJ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("sub_title");
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
        if (anchorTextInfo == null) {
            anchorTextInfo = new AnchorTextInfo();
        }
        anchorTextInfo.content = strOptString;
        InterfaceC21562519Ka interfaceC21562519KaLJJIII = LJJIII(videoItemParams);
        if (interfaceC21562519KaLJJIII != null) {
            interfaceC21562519KaLJJIII.LJLIIL(anchorTextInfo, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendShowEventParams gameName = ");
        AnchorTextInfo anchorTextInfo = anchorInfo.desc;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("，gameId = ");
        sb.append(anchorInfo.id);
        LJJIIZ(StringBuilderCache.release(sb));
        C1007470cDO c1007470cDO = new C1007470cDO();
        Intrinsics.checkNotNull(c1007470cDO);
        LIZJ(c1007470cDO, videoItemParams, mUiModuleBusinessScene);
        Map<String, String> map = c1007470cDO.LIZ;
        if (!(map instanceof HashMap)) {
            return null;
        }
        return (HashMap) map;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(X.C1007470cDO r15, java.lang.String r16, java.lang.String r17) {
        /*
            r14 = this;
            java.lang.String r4 = "1"
            java.lang.String r5 = ""
            r13 = 0
            r1 = r16
            if (r1 == 0) goto La5
            int r0 = r1.length()
            if (r0 == 0) goto La5
            r8 = r17
            if (r8 == 0) goto La5
            int r0 = r8.length()
            if (r0 == 0) goto La5
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L7b
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L7b
            java.lang.String r1 = "simple_game_info_msg"
            java.lang.String r0 = "[]"
            java.lang.String r0 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L7b
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L7b
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L7b
            if (r0 > 0) goto L32
            return
        L32:
            int r3 = r7.length()     // Catch: java.lang.Throwable -> L7b
            r6 = r5
            r2 = 0
            r12 = 0
            r11 = 0
        L3a:
            if (r2 >= r3) goto L75
            org.json.JSONObject r9 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r7, r2)     // Catch: java.lang.Throwable -> L7f
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7f
            java.lang.String r1 = "game_attr"
            java.lang.String r0 = "{}"
            java.lang.String r0 = r9.optString(r1, r0)     // Catch: java.lang.Throwable -> L7f
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = "game_platform"
            java.lang.String r1 = r10.optString(r0, r5)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = "2"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = "game_id"
            java.lang.String r0 = r9.optString(r0, r5)     // Catch: java.lang.Throwable -> L7f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L6d
            if (r1 == 0) goto L6a
            java.lang.String r6 = "mini"
            goto L6f
        L6a:
            java.lang.String r6 = "big"
            goto L73
        L6d:
            if (r1 == 0) goto L73
        L6f:
            r12 = 1
        L70:
            int r2 = r2 + 1
            goto L3a
        L73:
            r11 = 1
            goto L70
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7f
            goto L92
        L7b:
            r3 = move-exception
            r12 = 0
            r11 = 0
            goto L81
        L7f:
            r3 = move-exception
            r5 = r6
        L81:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.a.gam3.se.an.gam4"
            java.lang.String r0 = "segaip"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
            r6 = r5
        L92:
            if (r12 == 0) goto L97
            if (r11 == 0) goto L97
            r13 = 1
        L97:
            java.lang.String r0 = "current_game_type"
            r15.LIZLLL(r0, r6)
            if (r13 != 0) goto La0
            java.lang.String r4 = "0"
        La0:
            java.lang.String r0 = "is_connected"
            r15.LIZLLL(r0, r4)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl.LJJIJIIJIL(X.0cDO, java.lang.String, java.lang.String):void");
    }

    public final void LIZJ(C1007470cDO c1007470cDO, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene) {
        int i;
        String str;
        String str2;
        String requestId;
        String str3;
        int i2;
        boolean z;
        String str4;
        long jLongValue;
        String str5;
        int stock_type;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Long adId;
        AwemeRawAd awemeRawAdLIZIZ5;
        Long adId2;
        String string;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        CommonAnchorStruct commonAnchorStruct3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorAction anchorAction;
        String str6;
        String str7;
        try {
            c1007470cDO.LIZLLL("anchor_type", "game_promote");
            c1007470cDO.LIZLLL("game_promote_entrance_from", "video_anchor");
            int originalSystemOrigin = 0;
            if (this.d) {
                i = 1;
            } else {
                i = 0;
            }
            c1007470cDO.LIZ(i, "if_full_text");
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && aweme.getAwemeType() == 68) {
                str = "graphics";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            c1007470cDO.LIZLLL("media_type", str);
            QUIModuleBusinessScene qUIModuleBusinessScene2 = QUIModuleBusinessScene.COMMENT;
            if (qUIModuleBusinessScene == qUIModuleBusinessScene2) {
                str2 = "click_comment";
            } else {
                str2 = "click_label";
            }
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && aweme2.getAwemeType() == 68 && qUIModuleBusinessScene == qUIModuleBusinessScene2) {
                str2 = "click_graphic";
            }
            c1007470cDO.LIZLLL("enter_method", str2);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            LogPbBean logPbBean = new LogPbBean();
            Aweme aweme3 = videoItemParams.getAweme();
            String str8 = "";
            if (aweme3 == null || (requestId = aweme3.getRequestId()) == null) {
                requestId = "";
            }
            logPbBean.setImprId(requestId);
            c1007470cDO.LIZLLL("log_pb", c882420Ycn.LIZ(logPbBean));
            Aweme aweme4 = videoItemParams.getAweme();
            if (aweme4 != null && (commonAnchorStruct3 = aweme4.commonAnchor) != null && (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct3.action) != null && (str6 = anchorAction.schema) != null) {
                Uri uri = Uri.parse(str6);
                String queryParameter = uri.getQueryParameter("game_stage");
                if (queryParameter != null) {
                    if (Intrinsics.areEqual(queryParameter, "10")) {
                        str7 = "book_page";
                    } else {
                        Intrinsics.areEqual(queryParameter, "30");
                        str7 = "download_page";
                    }
                    c1007470cDO.LIZLLL("page_type", str7);
                }
                String queryParameter2 = uri.getQueryParameter("biz_mode");
                if (queryParameter2 != null && Intrinsics.areEqual(queryParameter2, "3")) {
                    c1007470cDO.LIZLLL("promotion_task_salary_type", "poi");
                }
            }
            Aweme aweme5 = videoItemParams.getAweme();
            String str9 = null;
            if (aweme5 != null && (commonAnchorStruct2 = aweme5.commonAnchor) != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) != null) {
                str3 = commonAnchorBasicInfoStruct2.extra;
            } else {
                str3 = null;
            }
            Aweme aweme6 = videoItemParams.getAweme();
            if (aweme6 != null && (commonAnchorStruct = aweme6.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                str9 = commonAnchorBasicInfoStruct.id;
            }
            LJJIJIIJIL(c1007470cDO, str3, str9);
            Aweme aweme7 = videoItemParams.getAweme();
            if (aweme7 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null && (adId2 = awemeRawAdLIZIZ5.getAdId()) != null && (string = adId2.toString()) != null) {
                str8 = string;
            }
            c1007470cDO.LIZLLL("ad_plan_id", str8);
            Aweme aweme8 = videoItemParams.getAweme();
            if (aweme8 != null && AwemeRawAdExtensions.LIZIZ(aweme8) != null) {
                AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme8);
                Intrinsics.checkNotNull(awemeRawAdLIZIZ6);
                int douPlusType = awemeRawAdLIZIZ6.getDouPlusType();
                i2 = 2;
                if (douPlusType == 2) {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            c1007470cDO.LIZLLL("is_from_ad", String.valueOf(i2));
            Aweme aweme9 = videoItemParams.getAweme();
            if (aweme9 == null || !aweme9.isAd()) {
                z = false;
            } else {
                z = true;
            }
            String str10 = "0";
            if (!z) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            c1007470cDO.LIZLLL("is_ad", str4);
            Aweme aweme10 = videoItemParams.getAweme();
            if (aweme10 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme10)) != null && (adId = awemeRawAdLIZIZ4.getAdId()) != null) {
                jLongValue = adId.longValue();
            } else {
                jLongValue = 0;
            }
            c1007470cDO.LIZLLL("ad_id", String.valueOf(jLongValue));
            Aweme aweme11 = videoItemParams.getAweme();
            if (aweme11 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme11)) == null || awemeRawAdLIZIZ3.getAdSourceType() != 1) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            c1007470cDO.LIZLLL("ad_source_type", str5);
            Aweme aweme12 = videoItemParams.getAweme();
            if (aweme12 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme12)) != null) {
                stock_type = awemeRawAdLIZIZ2.getStock_type();
            } else {
                stock_type = 0;
            }
            c1007470cDO.LIZLLL("stock_type", String.valueOf(stock_type));
            Aweme aweme13 = videoItemParams.getAweme();
            if (aweme13 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme13)) != null) {
                originalSystemOrigin = awemeRawAdLIZIZ.getOriginalSystemOrigin();
            }
            c1007470cDO.LIZLLL("original_system_origin", String.valueOf(originalSystemOrigin));
            if (CommonAdDataBaseUtils.LJJJJL(videoItemParams.getAweme())) {
                str10 = ProfileManager.VERSION;
            }
            c1007470cDO.LIZLLL("if_dou", str10);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "apgarbas3p", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendGameReportBasicParams exception=");
            sb.append(e);
            LJJIIZI(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendSchemaParams gameName = ");
        AnchorTextInfo anchorTextInfo = anchorInfo.desc;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("，gameId = ");
        sb.append(anchorInfo.id);
        LJJIIZ(StringBuilderCache.release(sb));
        C946520ad5.LIZIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        return null;
    }

    public final void LJJIL(final String str, final int i, final CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, final VideoItemParams videoItemParams) {
        if (i > 0) {
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ) {
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                if (gameCPService != null) {
                    gameCPService.k(str, commonAnchorBasicInfoStruct.extra, new InterfaceC19633611kx() { // from class: X.12JW
                        @Override // X.InterfaceC19633611kx
                        public final boolean LIZIZ() {
                            return false;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x011e A[Catch: all -> 0x0139, TryCatch #6 {all -> 0x0139, blocks: (B:53:0x0116, B:55:0x011e, B:56:0x0120), top: B:112:0x0116 }] */
                        /* JADX WARN: Removed duplicated region for block: B:57:0x012a  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
                        /* JADX WARN: Removed duplicated region for block: B:60:0x0130  */
                        /* JADX WARN: Removed duplicated region for block: B:69:0x014b  */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0157  */
                        /* JADX WARN: Removed duplicated region for block: B:75:0x0164  */
                        /* JADX WARN: Removed duplicated region for block: B:79:0x0180 A[Catch: all -> 0x01ad, TryCatch #8 {all -> 0x01ad, blocks: (B:77:0x017a, B:79:0x0180, B:82:0x0191, B:86:0x01a3, B:87:0x01a9), top: B:116:0x017a, outer: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:85:0x01a1  */
                        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                        @Override // X.InterfaceC19633611kx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final org.json.JSONObject LIZ() {
                            /*
                                Method dump skipped, instructions count: 469
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C12JW.LIZ():org.json.JSONObject");
                        }
                    });
                    return;
                }
                return;
            }
            MapModeKtxKt.runOnUiThread(this, 1000L, new Function0<Unit>() { // from class: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl$startPrLoadGameDetailInfo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJJIL(str, i - 1, commonAnchorBasicInfoStruct, videoItemParams);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendClickEventParams gameName = ");
        AnchorTextInfo anchorTextInfo = anchorInfo.desc;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("，gameId = ");
        sb.append(anchorInfo.id);
        LJJIIZ(StringBuilderCache.release(sb));
        C1007470cDO c1007470cDO = new C1007470cDO();
        Intrinsics.checkNotNull(c1007470cDO);
        LIZJ(c1007470cDO, videoItemParams, mUiModuleBusinessScene);
        Map<String, String> map = c1007470cDO.LIZ;
        if (!(map instanceof HashMap)) {
            return null;
        }
        return (HashMap) map;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIIZZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        String str = null;
        try {
            this.n = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAnchorUnBind gameName = ");
            AnchorTextInfo anchorTextInfo = anchorInfo.desc;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            }
            sb.append(str);
            sb.append("，gameId = ");
            sb.append(anchorInfo.id);
            LJJIIZ(StringBuilderCache.release(sb));
            Disposable disposable2 = this.b;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                disposable.dispose();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "oancunbi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAnchorUnBind exception = ");
            sb2.append(e);
            LJJIIZI(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorClick gameName = ");
        AnchorTextInfo anchorTextInfo = anchorInfo.desc;
        String aid = null;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("，gameId = ");
        sb.append(anchorInfo.id);
        LJJIIZ(StringBuilderCache.release(sb));
        boolean z = false;
        if (System.currentTimeMillis() - this.a < 2000) {
            LJJIIZ("onAnchorClick less than interval time");
            return true;
        }
        Task.call(new ACallableS132S0200000_39(this, videoItemParams, 1), MobClickHelper.getExecutorService());
        try {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            AnchorAction anchorAction = anchorInfo.action;
            if (anchorAction != null) {
                str2 = anchorAction.schema;
            } else {
                str2 = null;
            }
            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLJJIJI(str2)) {
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                if (gameCPService != null) {
                    IGameCpVideoOuterService gameCpVideoService = gameCPService.getGameCpVideoService();
                    GamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1 gamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1 = this.f5528m;
                    gamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1.LIZ = videoItemParams;
                    if (gameCpVideoService != null) {
                        gameCpVideoService.setGameDetailPageHeightChangeListener(gamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1);
                        Aweme aweme = videoItemParams.getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        gameCpVideoService.setVideoItemParams(aid, videoItemParams);
                    }
                }
                Context context = anchorView.getContext();
                Aweme aweme2 = videoItemParams.getAweme();
                String eventType = videoItemParams.getEventType();
                String str5 = anchorInfo.extra;
                String str6 = anchorInfo.id;
                QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.COMMENT;
                if (mUiModuleBusinessScene == qUIModuleBusinessScene) {
                    str3 = "click_comment";
                } else {
                    str3 = "click_label";
                }
                if (mUiModuleBusinessScene == qUIModuleBusinessScene) {
                    str4 = "click_comment_content";
                } else {
                    str4 = "";
                }
                iLiveOuterServiceLLLLLLIL.LJLJJI(context, aweme2, eventType, str2, str5, str6, str3, str4);
                this.a = System.currentTimeMillis();
                z = true;
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "hanccl", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleAnchorClick exception=");
            sb2.append(e);
            LJJIIZI(StringBuilderCache.release(sb2));
        }
        this.a = System.currentTimeMillis();
        return z;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIJJI(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageUnselect gameName = ");
            AnchorTextInfo anchorTextInfo = anchorInfo.desc;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("，gameId = ");
            sb.append(anchorInfo.id);
            LJJIIZ(StringBuilderCache.release(sb));
            LJJ();
            LJJIJIL(videoItemParams.getAweme(), false);
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                MapModeKtxKt.runOnUiThread(c1025120cfr, 0L, new ALambdaS162S0400000_44(this, anchorInfo, c1025120cfr, videoItemParams, 1));
            }
            C21563019Kf c21563019Kf = this.c;
            if (c21563019Kf != null) {
                c21563019Kf.LIZ();
            }
            this.c = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "opaguns4", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPageUnselect exception=");
            sb2.append(e);
            LJJIIZI(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String aid;
        String str;
        long j;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        try {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            this.n = aid;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAnchorBind gameName = ");
            AnchorTextInfo anchorTextInfo = anchorInfo.desc;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("，gameId = ");
            sb.append(anchorInfo.id);
            LJJIIZ(StringBuilderCache.release(sb));
            this.f = false;
            this.g = false;
            this.d = false;
            this.e = false;
            this.h = null;
            this.i = null;
            LJJIIJZLJL(videoItemParams, anchorInfo);
            LJIL(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
            String str2 = anchorInfo.extra;
            if (str2 == null) {
                str2 = "{}";
            }
            if (new JSONObject(str2).optBoolean("sub_title_change_control_by_play_progress", false)) {
                InterfaceC21562519Ka interfaceC21562519KaLJJIII = LJJIII(videoItemParams);
                if (interfaceC21562519KaLJJIII != null) {
                    AnchorAnimation anchorAnimationE = interfaceC21562519KaLJJIII.E();
                    if (anchorAnimationE != null) {
                        anchorAnimationE.type = AnchorAnimationType.ManualControl.getValue();
                        AnchorAnimation anchorAnimation = anchorInfo.animation;
                        if (anchorAnimation != null) {
                            j = anchorAnimation.delay;
                        } else {
                            j = 0;
                        }
                        anchorAnimationE.delay = j;
                    }
                    if (interfaceC21562519KaLJJIII != null) {
                        interfaceC21562519KaLJJIII.k(anchorAnimationE);
                    }
                }
            } else {
                LJJIIZ("feed anchor struct controls the animation...");
            }
            Task.call(new ACallableS409S0100000_22(videoItemParams.getAweme(), 2), MobClickHelper.getExecutorService());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "oancbi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAnchorBind exception=");
            sb2.append(e);
            LJJIIZI(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        AnchorAnimation anchorAnimation;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageSelect gameName = ");
            AnchorTextInfo anchorTextInfo = anchorInfo.desc;
            String str2 = null;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("，gameId = ");
            sb.append(anchorInfo.id);
            LJJIIZ(StringBuilderCache.release(sb));
            C12IV c12iv = (C12IV) this.k.getValue();
            Aweme aweme = videoItemParams.getAweme();
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c12iv.LIZLLL(aweme, eventType, "promote_icon");
            LJJI(videoItemParams, mUiModuleBusinessScene);
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                MapModeKtxKt.runOnUiThread(c1025120cfr, 0L, new ALambdaS162S0400000_44(this, anchorInfo, c1025120cfr, videoItemParams, 0));
            }
            C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
            if (c1025120cfr2 != null) {
                MapModeKtxKt.runOnUiThread(c1025120cfr2, 0L, new ALambdaS296S0300000_22(this, videoItemParams, mUiModuleBusinessScene, 38));
            }
            if (mUiModuleBusinessScene != QUIModuleBusinessScene.COMMENT && (anchorAnimation = anchorInfo.animation) != null && anchorAnimation.delay > 0) {
                this.l.LIZ(new ALambdaS318S0300000_44(this, videoItemParams, mUiModuleBusinessScene, 1));
            } else {
                this.d = true;
                LJJIJIIJI(videoItemParams, mUiModuleBusinessScene, "game_promote_anchor_entrance_full_show");
            }
            LJJIZ(anchorView.getContext(), videoItemParams);
            LJJIJIL(videoItemParams.getAweme(), true);
            AnchorAction anchorAction = anchorInfo.action;
            if (anchorAction != null) {
                str2 = anchorAction.schema;
            }
            LJJIL(str2, 5, anchorInfo, videoItemParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "opagsel", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPageSelect exception=");
            sb2.append(e);
            LJJIIZI(StringBuilderCache.release(sb2));
        }
    }

    public final void LJJIJL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, JSONObject jSONObject, QUIModuleBusinessScene qUIModuleBusinessScene) throws JSONException {
        AnchorAnimation anchorAnimation;
        try {
            String strOptString = jSONObject.optString("category_title");
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.suffix;
            if (anchorTextInfo == null) {
                anchorTextInfo = new AnchorTextInfo();
            }
            anchorTextInfo.content = strOptString;
            InterfaceC21562519Ka interfaceC21562519KaLJJIII = LJJIII(videoItemParams);
            if (interfaceC21562519KaLJJIII != null) {
                interfaceC21562519KaLJJIII.LLLLZLLLI(anchorTextInfo);
            }
            if (qUIModuleBusinessScene != QUIModuleBusinessScene.COMMENT && (anchorAnimation = commonAnchorBasicInfoStruct.animation) != null && anchorAnimation.delay > 0) {
                this.l.LIZ(new ALambdaS162S0400000_44(this, videoItemParams, commonAnchorBasicInfoStruct, jSONObject, 2));
            } else {
                this.d = true;
                LJJIJLIJ(videoItemParams, commonAnchorBasicInfoStruct, jSONObject);
            }
            String strOptString2 = jSONObject.optString("jump_schema");
            if (strOptString2 != null && strOptString2.length() != 0) {
                AnchorAction anchorAction = commonAnchorBasicInfoStruct.action;
                if (anchorAction != null) {
                    anchorAction.schema = strOptString2;
                }
                LJJIIJZLJL(videoItemParams, commonAnchorBasicInfoStruct);
            }
            String str = commonAnchorBasicInfoStruct.tracerInfo;
            if (str != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject2.putOpt("anchor_promotegame_stage", jSONObject.optString("anchor_promotegame_stage"));
                    jSONObject2.putOpt("first_sub_content", jSONObject.optString("category_title"));
                    jSONObject2.putOpt("more_text_content", jSONObject.optString("sub_title"));
                    jSONObject2.putOpt("more_text_type", jSONObject.optString("more_text_type"));
                    commonAnchorBasicInfoStruct.tracerInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam4", "sanccon2", "java/lang/Exception", ProfileManager.VERSION);
                    LJJIIZI("showAnchorContent 向anchorInfo.tracerInfo中插入下载安装信息错误");
                }
            }
            this.g = true;
            if (this.f) {
                LJJIJIIJI(videoItemParams, qUIModuleBusinessScene, "anchor_entrance_real_show");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.gam3.se.an.gam4", "sanccon2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showAnchorContent exception:");
            sb.append(e2);
            LJJIIZI(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Object, java.lang.String] */
    public final void LJIL(View view, final VideoItemParams videoItemParams, final QUIModuleBusinessScene qUIModuleBusinessScene, final CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        final String strOptString;
        Disposable disposableSubscribe;
        IGameCPService gameCPService;
        String str = commonAnchorBasicInfoStruct.extra;
        if (str == null) {
            str = "{}";
        }
        JSONObject jSONObject = new JSONObject(str);
        final SparseArray sparseArray = new SparseArray();
        String strOptString2 = jSONObject.optString("real_time_title_list", "[]");
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() > 0) {
            JSONArray jSONArray = new JSONArray(strOptString2);
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    sparseArray.put(jSONObjectOptJSONObject.optInt("real_time_status"), jSONObjectOptJSONObject);
                }
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        final String str2 = commonAnchorBasicInfoStruct.id;
        if (str2 == null) {
            str2 = "";
        }
        JSONArray jSONArray2 = new JSONArray(jSONObject.optString("simple_game_info_msg", "[]"));
        if (jSONArray2.length() <= 0) {
            strOptString = "";
        } else {
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                if (Intrinsics.areEqual(jSONObject2.optString("game_id", ""), str2)) {
                    strOptString = jSONObject2.optString("game_attr", "{}");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    JSONObject jSONObject3 = new JSONObject(strOptString);
                    ?? OptString = jSONObject3.optString("android_package_name", "");
                    Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                    objectRef.element = OptString;
                    ?? OptString2 = jSONObject3.optString("android_package_version", "");
                    Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
                    objectRef2.element = OptString2;
                    break;
                }
            }
            strOptString = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gameAllChannelPkg: ");
        sb.append(strOptString);
        LJJIIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setCurGameIdPkg: ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append((String) objectRef.element);
        LJJIIZ(StringBuilderCache.release(sb2));
        String str3 = (String) objectRef.element;
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ && (gameCPService = GameCPManager.getGameCPService()) != null) {
                gameCPService.LLZZ(str2, str3);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        final Context context = view.getContext();
        String str4 = this.n;
        final String str5 = (String) objectRef.element;
        Function5<String, Boolean, Boolean, Boolean, List<? extends PlatformSupportPkg>, Unit> function5 = new Function5<String, Boolean, Boolean, Boolean, List<? extends PlatformSupportPkg>, Unit>() { // from class: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl$checkGameStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x016f A[EDGE_INSN: B:101:0x016f->B:73:0x016f BREAK  A[LOOP:1: B:81:0x01a4->B:102:?]] */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0187  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x01b7  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01dd  */
            @Override // kotlin.jvm.functions.Function5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r14, java.lang.Boolean r15, java.lang.Boolean r16, java.lang.Boolean r17, java.util.List<? extends com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg> r18) {
                /*
                    Method dump skipped, instructions count: 494
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl$checkGameStatus$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        if (context == null) {
            LJJIIZI("checkGameDownloadAndInstallStatus context is null");
            Boolean bool = Boolean.FALSE;
            function5.invoke(str4, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
            disposableSubscribe = null;
        } else {
            Observable observableCreate = Observable.create(new AOSubscribeS87S1100000_22(context, str2, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0a9N
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Triple<Boolean, Boolean, List<PlatformSupportPkg>>> emitter) {
                    List<PlatformSupportPkg> listJ;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    boolean zIsInstalledApp = ToolUtils.isInstalledApp(context, str5);
                    IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                    List<PlatformSupportPkg> listF = null;
                    if (gameCPService2 != null) {
                        listJ = gameCPService2.J(strOptString);
                    } else {
                        listJ = null;
                    }
                    IGameCPService gameCPService3 = GameCPManager.getGameCPService();
                    if (gameCPService3 != null) {
                        listF = gameCPService3.F(context, listJ);
                    }
                    boolean z = true;
                    if (!zIsInstalledApp) {
                        if (listF == null || listF.isEmpty()) {
                            z = false;
                        }
                    } else {
                        IGameCPService gameCPService4 = GameCPManager.getGameCPService();
                        if (gameCPService4 != null) {
                            gameCPService4.s(str2, str5, "game_anchor");
                        }
                    }
                    emitter.onNext(new Triple<>(Boolean.valueOf(zIsInstalledApp), Boolean.valueOf(z), listF));
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
            final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(49);
            Observable observableCombineLatest = Observable.combineLatest(observableCreate, observableCreate2, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.19Kl
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                    this.LIZ = aFLambdaS435S0000000_22;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            });
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            disposableSubscribe = observableCombineLatest.compose(new C945080aal()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS104S1200000_22(this, (GamePromoteFeedAnchorImpl) function5, (Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit>) str4, (String) 2), 5), new AConsumerS131S0100000_44((Function1) new ALambdaS104S1200000_22(this, (GamePromoteFeedAnchorImpl) function5, (Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit>) str4, (String) 3), 5));
        }
        this.b = disposableSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
