package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13ZT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZT implements InterfaceC1653220t0v, LifecycleObserver, ByteXGenericLifecycleObserver {
    public static final C13YA l = new IEventListener() { // from class: X.13YA
        @Override // com.ss.android.ugc.playerkit.api.IEventListener
        public void onEvent(JSONArray jSONArray) {
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        AppLog.recordMiscLog(AppContextManager.INSTANCE.getApplicationContext(), "video_playq", JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.VideoViewComponent$1", "oe", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.playerkit.api.IEventListener
        public final void onEvent2(JSONArray jSONArray, String str) {
            if (jSONArray != null && !TextUtils.isEmpty(str) && Config.getInstance().isEnablePlayerLogV2()) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "com.ss.android.ugc.playerkit.videoview.VideoViewComponent", "com.ss.android.ugc.playerkit.videoview.VideoViewComponent$1", "onEvent2", "(Lorg/json/JSONArray;Ljava/lang/String;)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.VideoViewComponent$1", "oeve8", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    };
    public ISimplifyPlayer a;
    public VideoSurfaceHolderImpl b;
    public Video d;
    public Session e;
    public volatile boolean f;
    public boolean g;
    public final Set<OnUIPlayListener> c = Collections.newSetFromMap(new WeakHashMap());
    public int h = 0;
    public final C20094413d5 i = new C20094413d5();
    public final C1323400kQx j = new OnUIPlayListener(this) { // from class: X.0kQx
        public final WeakReference<C13ZT> a;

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
        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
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
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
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

        {
            this.a = new WeakReference<>(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onBuffering(boolean z) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onBuffering(z);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPausePlay(String str) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onPausePlay(str);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompleted(str);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompletedFirstTime(String str) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompletedFirstTime(str);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayProgressChange(float f) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onPlayProgressChange(f);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPreparePlay(String str) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onPreparePlay(str);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null) {
                c13zt.f = false;
                c13zt.g = false;
                C1323370kQu.LIZ.LIZIZ(c13zt);
                if (!c13zt.c.isEmpty()) {
                    Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                    while (it.hasNext()) {
                        it.next().onRenderFirstFrame(playerFirstFrameEvent);
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderReady(PlayerEvent playerEvent) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onRenderReady(playerEvent);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onResumePlay(String str) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null && !c13zt.c.isEmpty()) {
                Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                while (it.hasNext()) {
                    it.next().onResumePlay(str);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRetryOnError(MediaError mediaError) {
            C13ZT c13zt = this.a.get();
            if (c13zt != null) {
                c13zt.f = false;
                if (!c13zt.c.isEmpty()) {
                    Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                    while (it.hasNext()) {
                        it.next().onRetryOnError(mediaError);
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayFailed(MediaError mediaError) throws NumberFormatException {
            Video video;
            C13ZT c13zt = this.a.get();
            if (c13zt != null) {
                c13zt.f = false;
                if (!c13zt.c.isEmpty()) {
                    Iterator<OnUIPlayListener> it = c13zt.c.iterator();
                    while (it.hasNext()) {
                        it.next().onPlayFailed(mediaError);
                    }
                }
                if (1 == mediaError.codecType && (video = c13zt.d) != null) {
                    c13zt.LIZLLL(video, video.getPlayAddrH264(), true, c13zt.h, c13zt.d.isNeedSetCookie());
                }
            }
        }
    };
    public String k = "video_view_component";

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPagePause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPagePause() {
        pause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onPageResume() {
        resume();
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.stopSamplePlayProgress();
        }
    }

    public final boolean LIZIZ() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.isPlaying();
        }
        return false;
    }

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.LJFF();
        }
        return null;
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause() called ");
            sb.append(this.a);
            PlayerLog.LIZIZ("VideoViewComponent", StringBuilderCache.release(sb));
        }
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.pause();
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.b;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LIZJ();
            ISimplifyPlayer iSimplifyPlayer2 = this.a;
            if (iSimplifyPlayer2 != null && iSimplifyPlayer2.getPlayerType() == PlayerConfig.Type.IjkHardware) {
                this.b.getClass();
            }
        }
    }

    @Override // X.InterfaceC1653220t0v
    public final void release() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release() called ");
            sb.append(this.a);
            PlayerLog.LIZIZ("VideoViewComponent", StringBuilderCache.release(sb));
        }
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.release();
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.b;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LIZLLL();
        }
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resume() called ");
            sb.append(this.a);
            PlayerLog.LIZIZ("VideoViewComponent", StringBuilderCache.release(sb));
        }
        Session session = this.e;
        if (session != null && session.urlModel != null) {
            InterfaceC1664770tJY simRadar = C01VX.LIZ().getSimRadar();
            Object[] objArr = {this.e.urlModel.getSourceId()};
            simRadar.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ISimRadar(");
            sb2.append("VideoViewComponent");
            sb2.append(")");
            SimRadar.keyScan(StringBuilderCache.release(sb2), "resume", objArr);
            this.a.resume(this.e.urlModel.getSourceId());
            return;
        }
        ((C13YI) C01VX.LIZ().getSimRadar()).LIZIZ("resume", "Resume-vvc1");
    }

    public final void LJ(InterfaceC20176913qO interfaceC20176913qO) {
        this.b.LJII(interfaceC20176913qO);
    }

    public final void LJII(KeepSurfaceTextureView keepSurfaceTextureView) {
        this.b = VideoSurfaceHolderImpl.LJJIIJ(keepSurfaceTextureView);
        keepSurfaceTextureView.getContext();
        this.b.LJ(new C1323440kR1(this));
    }

    public final boolean LIZ(VideoUrlModel videoUrlModel) {
        Session session;
        if (videoUrlModel == null || (session = this.e) == null || session.urlModel == null || !StringUtils.equal(videoUrlModel.getUri(), this.e.urlModel.getUri()) || !StringUtils.equal(videoUrlModel.getRatio(), this.e.urlModel.getRatio()) || TextUtils.isEmpty(videoUrlModel.getSourceId()) || !this.a.LJJIIJ(videoUrlModel.getSourceId(), videoUrlModel.getBitRatedRatioUri())) {
            return false;
        }
        return true;
    }

    public final void LJI(String str, Video video) throws NumberFormatException {
        if (!TextUtils.isEmpty(str)) {
            this.k = str;
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryResume() called ");
            sb.append(this.a);
            PlayerLog.LIZIZ("VideoViewComponent", StringBuilderCache.release(sb));
        }
        VideoUrlModel playAddrH265 = video.getPlayAddrH265();
        VideoUrlModel playAddrH264 = video.getPlayAddrH264();
        if (playAddrH265 == null && playAddrH264 == null) {
            ((C13YI) C01VX.LIZ().getSimRadar()).LIZIZ("tryResume", "Resume-vvc2");
        } else if (!LIZ(playAddrH265) && !LIZ(playAddrH264)) {
            LIZJ(video, this.h);
        } else {
            resume();
        }
    }

    public final void LIZJ(Video video, int i) throws NumberFormatException {
        String str = this.k;
        if (!TextUtils.isEmpty(str)) {
            this.k = str;
        }
        if (video != null) {
            this.d = video;
            if (!this.b.isTextureAvailable()) {
                this.g = true;
                return;
            }
            if (this.f) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("render() called ");
                    sb.append(this.a);
                    PlayerLog.LIZIZ("VideoViewComponent", StringBuilderCache.release(sb));
                }
                if (this.a == null) {
                    return;
                }
                C1323370kQu.LIZ.LIZIZ(this);
                this.f = false;
                this.a.LJJ();
                return;
            }
            PlayerConfig.Type playerType = Config.getInstance().getPlayerType();
            if (C1323360kQt.LIZ && PlayerKitUtils.LIZIZ(C20055213Sh.LJIIJJI(video.getPlayAddrH265())) && PlayerKitUtils.LIZ(playerType)) {
                LIZLLL(video, video.getPlayAddrH265(), false, i, video.isNeedSetCookie());
            } else {
                LIZLLL(video, video.getPlayAddrH264(), false, i, video.isNeedSetCookie());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.feed.model.Video r24, final com.ss.android.ugc.aweme.feed.model.VideoUrlModel r25, final boolean r26, int r27, boolean r28) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZT.LIZLLL(com.ss.android.ugc.aweme.feed.model.Video, com.ss.android.ugc.aweme.feed.model.VideoUrlModel, boolean, int, boolean):void");
    }
}
