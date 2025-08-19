package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121110fAg {
    public String LIZ;
    public String LIZIZ;
    public FrameLayout LIZJ;
    public boolean LIZLLL;
    public ISimPlayer LJ;
    public VideoSurfaceHolderImpl LJFF;
    public Function1<? super Boolean, Unit> LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public final TransmitHandler LJIIIZ;

    public C1121110fAg() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideVideoPlayer");
        sb.append('_');
        sb.append(System.currentTimeMillis());
        this.LIZ = StringBuilderCache.release(sb);
        this.LJII = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GuideVideoPlayer_<init>_handler");
        this.LJIIIZ = transmitHandler;
    }

    public final void LIZIZ(boolean z) throws JSONException {
        boolean z2;
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIZ, null);
        Function1<? super Boolean, Unit> function1 = this.LJI;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        if (this.LJIIIIZZ) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", z ? 1 : 0);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ReportUtils", "reportGuideVideoLoadGecko", "org/json/JSONException", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("push_guide_video_load_gecko", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportGuideVideoLoadGecko", "(Z)V", "0");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJII;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status", z ? 1 : 0);
            jSONObject2.put("time", jCurrentTimeMillis);
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            jSONObject2.put("over_time", z2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pus.per3.ReportUtils", "reportGuideVideoLoadNet", "org/json/JSONException", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_guide_video_load_net", jSONObject2, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportGuideVideoLoadNet", "(ZJ)V", "0");
    }

    public final void LIZ(Lifecycle lifecycle, C961620b1R playerConfig) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(playerConfig, "playerConfig");
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0fAh
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResumeEvent();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPauseEvent();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroyEvent();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroyEvent() {
                ISimPlayer iSimPlayer = this.a.LJ;
                if (iSimPlayer != null) {
                    iSimPlayer.release();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPauseEvent() {
                ISimPlayer iSimPlayer = this.a.LJ;
                if (iSimPlayer != null) {
                    iSimPlayer.pause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResumeEvent() {
                ISimPlayer iSimPlayer = this.a.LJ;
                if (iSimPlayer != null) {
                    iSimPlayer.resume();
                }
            }
        });
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        float fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), playerConfig.LIZJ);
        int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), playerConfig.LIZ);
        int iDip2Px2 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), playerConfig.LIZIZ);
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null) {
            frameLayout.setClipToOutline(true);
        }
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 != null) {
            frameLayout2.setOutlineProvider(new C10835045m(fDip2Px, iDip2Px, iDip2Px2));
        }
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.LJ = iSimPlayerCreatePlayer;
        if (iSimPlayerCreatePlayer != null) {
            iSimPlayerCreatePlayer.setLoop(true);
        }
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0Xyx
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayFailed(MediaError mediaError) throws JSONException {
                    Integer numValueOf;
                    this.a.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayFailed is called， error code is ");
                    if (mediaError != null) {
                        numValueOf = Integer.valueOf(mediaError.errorCode);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    CrashlyticsWrapper.log(4, "GuideVideoPlayer", StringBuilderCache.release(sb));
                    this.a.LIZIZ(false);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) throws JSONException {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                    this.a.getClass();
                    CrashlyticsWrapper.log(4, "GuideVideoPlayer", "onRenderFirstFrame is called");
                    this.a.LIZIZ(true);
                }
            });
        }
        FrameLayout frameLayout3 = this.LIZJ;
        if (frameLayout3 != null) {
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout3, false);
            this.LJFF = videoSurfaceHolderImplLJIIJ;
            videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0fAf
                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    C1121110fAg c1121110fAg = this.a;
                    c1121110fAg.LIZLLL = false;
                    c1121110fAg.getClass();
                    ALog.d("GuideVideoPlayer", "onSurfaceDestroyed is called.");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    onSurfaceDestroyed();
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
                @Override // X.InterfaceC20176913qO
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSurfaceAvailable(int r11, int r12) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 266
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1121100fAf.onSurfaceAvailable(int, int):void");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) throws IOException {
                    onSurfaceAvailable(i, i2);
                }
            });
        }
    }
}
