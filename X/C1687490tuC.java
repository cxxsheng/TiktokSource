package X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lynx.LongVideoPlayerCore;
import com.ss.android.ugc.aweme.lynx.LynxLongVideoPlayer;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.0tuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687490tuC extends FrameLayout implements InterfaceC1689750txq, InterfaceC437700GzF {
    public static final /* synthetic */ int h = 0;
    public C1687510tuE a;
    public C437690GzE b;
    public final QUIManager c;
    public final Lazy d;
    public long e;
    public ISimPlayer f;
    public final C1687580tuL g;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJJZZIII(boolean z) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLJ(float f) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLLLLL(float f, int i) {
    }

    @Override // X.InterfaceC1689750txq
    public final void O0(BarrageMaskData barrageMaskData) {
    }

    @Override // X.InterfaceC1689750txq
    public final void X0() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // X.InterfaceC1689750txq
    public final void j1() {
    }

    @Override // X.InterfaceC1689750txq
    public final void jr(int i, long j) {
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

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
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

    @Override // X.InterfaceC1689750txq
    public final void onPreRenderReady(String str) {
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

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
    }

    @Override // X.InterfaceC1689750txq
    public final void onPreparing() {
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

    @Override // X.InterfaceC1689750txq
    public final void onReplay() {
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

    public final void setAutoPlay(boolean z) {
    }

    public final C1687510tuE getDataProvider() {
        return this.a;
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        LIZ();
    }

    private final LongVideoPlayerCore getCore() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LongVideoPlayerCore) value;
    }

    private final Aweme getMAweme() {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            return c1687510tuE.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        LJ("error", new HashMap());
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            return c1687510tuE.LJII;
        }
        return null;
    }

    public final C09DR getMPlayer() {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            return c1687510tuE.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        LJ("pause", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        LJ("ended", new HashMap());
    }

    public final void LIZ() {
        Activity activity;
        Window window;
        C2272281Dq3 c2272281Dq3 = C2272281Dq3.LIZIZ;
        C1687510tuE c1687510tuE = this.a;
        Aweme aweme = null;
        if (c1687510tuE != null) {
            aweme = c1687510tuE.LIZIZ;
        }
        if (c2272281Dq3.LJIIIZ(aweme)) {
            Context context = getCore().getContext();
            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8192);
            }
        }
    }

    public final void LJI() {
        C1687530tuG c1687530tuG;
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null && (c1687530tuG = c1687510tuE.LJI) != null) {
            QmiHandler.removeMessages2((Handler) c1687530tuG.b.getValue(), 16);
            LongVideoPlayerCore longVideoPlayerCore = c1687530tuG.a;
            if (longVideoPlayerCore != null) {
                longVideoPlayerCore.LIZ();
            }
        }
        InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = LIZIZ(Boolean.TRUE);
        if (interfaceC1685090tqKLIZIZ != null) {
            interfaceC1685090tqKLIZIZ.onHide();
        }
    }

    public final void LJII() {
        C1687530tuG c1687530tuG;
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null && (c1687530tuG = c1687510tuE.LJI) != null) {
            QmiHandler.removeMessages2((Handler) c1687530tuG.b.getValue(), 16);
            ((Handler) c1687530tuG.b.getValue()).sendEmptyMessageDelayed(16, 50L);
        }
        Boolean bool = Boolean.TRUE;
        InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = LIZIZ(bool);
        if (interfaceC1685090tqKLIZIZ != null) {
            interfaceC1685090tqKLIZIZ.LJJIFFI(this.g);
        }
        InterfaceC1685090tqK interfaceC1685090tqKLIZIZ2 = LIZIZ(bool);
        if (interfaceC1685090tqKLIZIZ2 != null) {
            interfaceC1685090tqKLIZIZ2.onShow();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0GzD] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        if (this.b == null) {
            this.b = new C437690GzE(getContext());
        }
        final C437690GzE c437690GzE = this.b;
        if (c437690GzE != null) {
            c437690GzE.LIZIZ = new BroadcastReceiver(c437690GzE) { // from class: X.0GzD
                public final WeakReference<C437690GzE> LIZ;
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    this.LIZ = new WeakReference<>(c437690GzE);
                }

                public final void LIZ(Intent intent) {
                    C437690GzE c437690GzE2;
                    InterfaceC437700GzF interfaceC437700GzF;
                    int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                    AudioManager audioManager;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = -1;
                        if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (c437690GzE2 = this.LIZ.get()) != null && (interfaceC437700GzF = c437690GzE2.LIZ) != null) {
                            try {
                                audioManager = c437690GzE2.LIZLLL;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ly.vol1", "gcumuvo", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (audioManager != null) {
                                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
                            } else {
                                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = -1;
                            }
                            try {
                                AudioManager audioManager2 = c437690GzE2.LIZLLL;
                                if (audioManager2 != null) {
                                    iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager2, 3);
                                } else {
                                    iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = 15;
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ly.vol1", "getMaxMusicVolume", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            float f = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume / iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
                            if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume >= 0) {
                                interfaceC437700GzF.onVolumeChanged(f);
                            }
                        }
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c437690GzE.LIZJ, c437690GzE.LIZIZ, intentFilter);
            c437690GzE.LJ = true;
        }
        C437690GzE c437690GzE2 = this.b;
        if (c437690GzE2 != null) {
            c437690GzE2.LIZ = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Aweme aweme;
        Activity activity;
        Window window;
        super.onDetachedFromWindow();
        C2272281Dq3 c2272281Dq3 = C2272281Dq3.LIZIZ;
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            aweme = c1687510tuE.LIZIZ;
        } else {
            aweme = null;
        }
        if (!c2272281Dq3.LJIIIZ(aweme)) {
            Context context = getCore().getContext();
            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
            }
        }
        LJI();
        EventBusWrapper.unregister(this);
        C437690GzE c437690GzE = this.b;
        if (c437690GzE != null && c437690GzE.LJ) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c437690GzE.LIZJ, c437690GzE.LIZIZ);
                c437690GzE.LIZ = null;
                c437690GzE.LJ = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ly.vol1", "unr1rec4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        Aweme aweme;
        IResolution[] iResolutionArrLIZ;
        String string;
        Aweme aweme2;
        IResolution currentResolution;
        String str;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        C1689490txQ playInfo;
        C1689490txQ playInfo2;
        IResolution currentResolution2;
        C1689470txO videoInfo;
        LIZ();
        onNetStateChangeEvent(new C459680Htb());
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null && (aweme = c1687510tuE.LIZIZ) != null && aweme.isCopyRightLongVideo()) {
            IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
            IRelatedVideoService iRelatedVideoService = companion.get();
            C09DR mPlayer = getMPlayer();
            String str2 = null;
            if (mPlayer != null && (videoInfo = mPlayer.getVideoInfo()) != null) {
                iResolutionArrLIZ = videoInfo.LIZ();
            } else {
                iResolutionArrLIZ = null;
            }
            IResolution lastSelectResolution = iRelatedVideoService.getLastSelectResolution(iResolutionArrLIZ);
            if (lastSelectResolution != null) {
                C09DR mPlayer2 = getMPlayer();
                if (mPlayer2 != null && (playInfo2 = mPlayer2.getPlayInfo()) != null && (currentResolution2 = playInfo2.getCurrentResolution()) != null) {
                    string = currentResolution2.toString();
                } else {
                    string = null;
                }
                if (!TextUtils.equals(string, lastSelectResolution.toString())) {
                    IRelatedVideoService iRelatedVideoService2 = companion.get();
                    C1687510tuE c1687510tuE2 = this.a;
                    if (c1687510tuE2 != null) {
                        aweme2 = c1687510tuE2.LIZIZ;
                    } else {
                        aweme2 = null;
                    }
                    C09DR mPlayer3 = getMPlayer();
                    if (mPlayer3 != null && (playInfo = mPlayer3.getPlayInfo()) != null) {
                        currentResolution = playInfo.getCurrentResolution();
                    } else {
                        currentResolution = null;
                    }
                    C1687510tuE c1687510tuE3 = this.a;
                    if (c1687510tuE3 != null && (map2 = c1687510tuE3.LJIIIIZZ) != null) {
                        str = map2.get("enter_from");
                    } else {
                        str = null;
                    }
                    C1687510tuE c1687510tuE4 = this.a;
                    if (c1687510tuE4 != null && (map = c1687510tuE4.LJIIIIZZ) != null) {
                        str2 = map.get("previous_page");
                    }
                    iRelatedVideoService2.logChangeResolutionByRecord(aweme2, currentResolution, lastSelectResolution, str, str2);
                    C09DR mPlayer4 = getMPlayer();
                    if (mPlayer4 != null) {
                        mPlayer4.LJIL(lastSelectResolution);
                    }
                }
            }
        }
    }

    public final void setDataProvider(C1687510tuE c1687510tuE) {
        this.a = c1687510tuE;
    }

    public final void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        setMEventChangeListener(function2);
    }

    private final void setMAweme(Aweme aweme) {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            c1687510tuE.LIZIZ = aweme;
        }
    }

    private final void setMPlayer(C09DR c09dr) {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            c1687510tuE.LIZ = c09dr;
        }
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            c1687510tuE.LJII = function2;
        }
    }

    public final void setRepeat(boolean z) {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            c1687510tuE.LJFF = z;
        }
    }

    public final void setStartPosition(int i) {
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            c1687510tuE.LIZJ = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        if (z) {
            LJ("loading", new HashMap());
        }
    }

    public final boolean LIZJ(Aweme aweme) {
        if (aweme != null && C1693080u3D.LJIIJ(aweme)) {
            return true;
        }
        if (C1693080u3D.LIZLLL(aweme) && !C1693090u3E.LJIIJ(getMAweme())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C1683070tn4.LIZ[newState.ordinal()] == 3) {
            LJ("play", new HashMap());
        }
    }

    @Override // X.InterfaceC437700GzF
    public final void onVolumeChanged(float f) {
        LJ("volumestatusupdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("currentVolume", Float.valueOf(f))));
    }

    public final void setMuted(boolean z) {
        if (z) {
            C09DR mPlayer = getMPlayer();
            if (mPlayer != null) {
                mPlayer.mute();
                return;
            }
            return;
        }
        C09DR mPlayer2 = getMPlayer();
        if (mPlayer2 == null) {
            return;
        }
        mPlayer2.unMute();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNetStateChangeEvent(C459680Htb event) {
        DPlayerState playerState;
        Intrinsics.checkNotNullParameter(event, "event");
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            playerState = mPlayer.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                DuxToast.showText(getContext(), R.string.__res_0x7f117533);
            } else {
                if (NetworkStateManager.getInstance().LIZJ()) {
                    return;
                }
                DuxToast.showText(getContext(), R.string.__res_0x7f11754f);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ly.LongVideoForLynx", "com_ss_android_ugc_aweme_lynx_LongVideoForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onVideoPayStatusEvent(C09EK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 1) {
            if (i == 3) {
                LJ("paidstatusupdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isPaid", 1)));
                return;
            }
            return;
        }
        LJ("paidstatusupdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isPaid", 0)));
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE == null || (map = c1687510tuE.LJIIIIZZ) == null) {
            map = new HashMap<>();
        }
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            map.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        C1687510tuE c1687510tuE2 = this.a;
        if (c1687510tuE2 != null) {
            c1687510tuE2.LJIIIIZZ = map;
        }
    }

    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        Lazy<Set<String>> lazy = LynxLongVideoPlayer.a;
        if (!Intrinsics.areEqual(objectFit, "fill") && !Intrinsics.areEqual(objectFit, "")) {
            C1687510tuE c1687510tuE = this.a;
            if (c1687510tuE != null) {
                RenderType renderType = RenderType.FIT_INSIDE;
                Intrinsics.checkNotNullParameter(renderType, "<set-?>");
                c1687510tuE.LIZLLL = renderType;
                return;
            }
            return;
        }
        C1687510tuE c1687510tuE2 = this.a;
        if (c1687510tuE2 == null) {
            return;
        }
        RenderType renderType2 = RenderType.FIT_CROP;
        Intrinsics.checkNotNullParameter(renderType2, "<set-?>");
        c1687510tuE2.LIZLLL = renderType2;
    }

    public final void bind(Aweme aweme) {
        String aid;
        C1687510tuE c1687510tuE;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid2 = aweme.getAid();
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        setMAweme(aweme);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(getMAweme());
        }
        if (getMAweme() != null && (c1687510tuE = this.a) != null && (aweme2 = c1687510tuE.LIZIZ) != null) {
            this.c.bind(DVideoContainerModule.class, new C1687540tuH(aweme2, c1687510tuE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tuL] */
    public C1687490tuC(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C09DR player = null;
        QUIManager qUIManager = new QUIManager();
        this.c = qUIManager;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 535));
        this.e = -1L;
        this.g = new C1CZH() { // from class: X.0tuL
            @Override // X.C1CZH
            public final void pause() {
                this.a.LJI();
            }

            @Override // X.C1CZH
            public final void play() {
                this.a.LJII();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ca4, this, true);
        this.a = getCore().getDataProvider();
        C1687530tuG c1687530tuG = new C1687530tuG(getCore());
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null) {
            c1687510tuE.LJI = c1687530tuG;
        }
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.f = iSimPlayerCreatePlayer;
        if (iSimPlayerCreatePlayer != null) {
            DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.LONG_VIDEO_LYNX);
            builderDSL.LJFF(new ALambdaS917S0100000_33(this, 372));
            DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
            DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            qUIManager.init(dVideoContainerModule, context2);
            getCore().addView(qUIManager.rootView());
            InterfaceC1684230tow interfaceC1684230towLJ = C1684210tou.LJ(qUIManager);
            if (interfaceC1684230towLJ != null && (player = interfaceC1684230towLJ.getPlayer()) != null) {
                final C1687510tuE dataProvider = getCore().getDataProvider();
                player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI(dataProvider) { // from class: X.0tuF
                    public final C1687510tuE LIZ;

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LJ() {
                        return false;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> onReportVideoPlayEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> onReportVideoPlayFinishEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> onReportVideoPlayTimeEvent() {
                        return null;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final Map<String, Object> commonParams() {
                        if (this.LIZ.LIZIZ == null) {
                            return MapsKt__MapsKt.emptyMap();
                        }
                        HashMap map = new HashMap();
                        HashMap<String, String> map2 = this.LIZ.LJIIIIZZ;
                        if (map2 != null) {
                            map.putAll(map2);
                        }
                        return map;
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
                        this.LIZ = dataProvider;
                    }
                });
                player.LJLZ(this);
            }
            setMPlayer(player);
        }
    }

    public final InterfaceC1685090tqK LIZIZ(Boolean bool) {
        String str;
        String str2;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        String str3;
        String str4;
        IPaymentService iPaymentServiceLJIILJJIL;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String aid;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL = null;
        if (!LIZJ(getMAweme())) {
            return null;
        }
        C1687510tuE c1687510tuE = this.a;
        if (c1687510tuE != null && (map4 = c1687510tuE.LJIIIIZZ) != null) {
            str = map4.get("enter_from");
        } else {
            str = null;
        }
        C1687510tuE c1687510tuE2 = this.a;
        if (c1687510tuE2 != null && (map3 = c1687510tuE2.LJIIIIZZ) != null) {
            str2 = map3.get("previous_page");
        } else {
            str2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append('_');
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL2 != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL2.LJI(aid, strRelease);
            if (interfaceC1685090tqKLJI == null) {
            }
            return interfaceC1685090tqKLJI;
        }
        interfaceC1685090tqKLJI = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null && LIZJ(getMAweme())) {
                C1687510tuE c1687510tuE3 = this.a;
                if (c1687510tuE3 != null && (map2 = c1687510tuE3.LJIIIIZZ) != null) {
                    str3 = map2.get("enter_from");
                } else {
                    str3 = null;
                }
                C1687510tuE c1687510tuE4 = this.a;
                if (c1687510tuE4 != null && (map = c1687510tuE4.LJIIIIZZ) != null) {
                    str4 = map.get("previous_page");
                } else {
                    str4 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(hashCode());
                sb2.append('_');
                sb2.append(str3);
                sb2.append('_');
                sb2.append(str4);
                String strRelease2 = StringBuilderCache.release(sb2);
                C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(mAweme2);
                if (c1695330u6qLIZLLL != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
                    C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, strRelease2);
                    c1693280u3X.LIZJ = getContext();
                    c1693280u3X.LIZLLL = this.g;
                    c1693280u3X.LJ = C778570UZg.LIZIZ.LIZ(mAweme2, str3, str4, null, null, false);
                    interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL.LJIILIIL(c1693280u3X.LIZ());
                    if (interfaceC1685090tqKLJIILIIL != null) {
                        interfaceC1685090tqKLJIILIIL.LIZLLL(new C1CZ5() { // from class: X.0tuD
                            @Override // X.C1CZ5
                            public final void LJI(Long l) {
                            }

                            @Override // X.C1CZ5
                            public final void LJIJI() {
                            }

                            @Override // X.C1CZ5
                            public final void LJLJJI(C1670160tSF params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJIILJJIL(C1695330u6q paymentData) {
                                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                            }

                            @Override // X.C1CZ5
                            public final void LJJ(C1694230u54 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJI(C1694220u53 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJJLZIJ(C964790b6Y params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJFF(C1694220u53 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                this.a.LJ("hasFullRight", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hasRight", 1)));
                            }

                            @Override // X.C1CZ5
                            public final void LJIILIIL(C1684710tpi params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                this.a.LJ("blockShow", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("blockType", Integer.valueOf(params.LIZ))));
                            }

                            @Override // X.C1CZ5
                            public final void LJII(C960790b06 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                this.a.LJ("remainTime", MapsKt__MapsKt.mapOf(TuplesKt.to("remainDuration", Long.valueOf(params.LIZ)), TuplesKt.to("remaimType", 1L)));
                            }

                            @Override // X.C1CZ5
                            public final void LJIIJ(C960800b07 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                this.a.LJ("remainTime", MapsKt__MapsKt.mapOf(TuplesKt.to("remainDuration", Long.valueOf(params.LIZ)), TuplesKt.to("remaimType", 0L)));
                            }
                        });
                    }
                }
            }
            return interfaceC1685090tqKLJIILIIL;
        }
        return interfaceC1685090tqKLJI;
    }

    public final void LJ(String str, Map<String, ? extends Object> map) {
        Function2<String, Map<String, ? extends Object>, Unit> mEventChangeListener = getMEventChangeListener();
        if (mEventChangeListener != null) {
            mEventChangeListener.invoke(str, map);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.e < 1000) {
            return;
        }
        this.e = jCurrentTimeMillis;
        LJ("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Integer.valueOf((int) j))));
        InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = LIZIZ(Boolean.TRUE);
        if (interfaceC1685090tqKLIZIZ != null) {
            interfaceC1685090tqKLIZIZ.LJIIIZ(j / j2, j);
        }
    }
}
