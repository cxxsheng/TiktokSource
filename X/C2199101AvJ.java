package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.abtest.bean.MiniLunaFallbackUrlAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbEnableMusicVolumeBalanceExp;
import com.ss.android.ugc.aweme.player.ab.abs.VolumeBalanceData;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ttvideoengine.TTMediaPlayer;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* renamed from: X.1AvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199101AvJ implements VideoEngineCallback {
    public final InterfaceC2199111AvK a;
    public final Lazy b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile long g;
    public long h;
    public long i;
    public final TransmitHandler j;

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ String getEncryptedLocalTime() {
        return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
        VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onAVBadInterlaced(Map map) {
        VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onBufferEnd(int i) {
        VideoEngineCallback.CC.$default$onBufferEnd(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
        VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
        VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFrameDraw(int i, Map map) {
        VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onInfoIdChanged(int i) {
        VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onSARChanged(int i, int i2) {
        VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
        VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
    }

    public final TTVideoEngine LIZIZ() {
        return (TTVideoEngine) this.b.getValue();
    }

    public final void LJI() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("  -> resetParams()");
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.f = false;
        this.d = false;
        this.e = false;
        this.g = 0L;
    }

    public final void LIZLLL() {
        long currentPlaybackTime;
        if (this.c) {
            currentPlaybackTime = LIZIZ().getCurrentPlaybackTime();
        } else {
            currentPlaybackTime = 0;
        }
        boolean z = !this.f;
        if (currentPlaybackTime != this.h) {
            if (z) {
                this.a.LJIJJLI(this, currentPlaybackTime);
            }
            if (Math.abs(currentPlaybackTime - this.i) >= 500) {
                if (z) {
                    this.a.LJIILLIIL(this, currentPlaybackTime);
                }
                this.i = currentPlaybackTime;
            }
            this.h = currentPlaybackTime;
        }
        this.j.postAtTime(new Runnable() { // from class: X.1AvM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL();
            }
        }, this, SystemClock.uptimeMillis() + 50);
    }

    public final void LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("  -> play()     pending: -> ");
        sb.append(this.e);
        sb.append("  isPrepared: ");
        sb.append(this.d);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.e = true;
        if (this.d) {
            if (this.g > 0) {
                if (this.g > 0) {
                    LJII(this.g, new InterfaceC2199161AvP() { // from class: X.1AvL
                        @Override // X.InterfaceC2199161AvP
                        public final void LIZ(long j, boolean z) {
                            if (z) {
                                this.LIZ.g = 0L;
                            }
                            this.LIZ.LIZIZ().play();
                        }
                    });
                    return;
                }
                return;
            }
            LIZIZ().play();
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) throws JSONException {
        C2198431AuE.LIZ("TTAudioEngineWrapper", "onCompletion()");
        this.a.LJIILL(this);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(TTVideoEngine tTVideoEngine) throws JSONException {
        C2198431AuE.LIZ("TTAudioEngineWrapper", "onPrepare()");
        this.a.LJ(this);
    }

    public final void LJIIIIZZ(long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("  -> setStartPlayTime(): -> ");
        sb.append(j);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.g = j;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(TTVideoEngine tTVideoEngine) throws JSONException {
        C2198431AuE.LIZ("TTAudioEngineWrapper", "onPrepared()");
        this.a.LJIIZILJ(this);
        this.d = true;
        if (this.e) {
            LJFF();
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) throws JSONException {
        C2198431AuE.LIZ("TTAudioEngineWrapper", "onRenderStart()");
        this.a.LJIIIIZZ(this);
        if (this.g > 0) {
            LJII(this.g, null);
            this.g = 0L;
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(int i) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStatusException() -> ");
        sb.append(i);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        boolean z;
        C2195581Apd c2195581Apd;
        if (error == null) {
            c2195581Apd = C2195581Apd.LJI;
        } else {
            if (error.getType() != 1001 && error.getType() != 1003 && error.getType() != 1000) {
                z = false;
            } else {
                z = true;
            }
            c2195581Apd = new C2195581Apd(error.code, error.internalCode, error, z, "网络不稳定，请稍后重试");
        }
        C2198431AuE.LIZIZ("TTAudioEngineWrapper", "onError() -> " + error);
        this.a.onError(c2195581Apd);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferingUpdate() -> ");
        sb.append(i);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.a.LJIJJ(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamChanged() -> ");
        sb.append(i);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.a.LJIJI(this);
    }

    public C2199101AvJ(Context context, TTMediaPlayer listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(context, this, 89));
        this.h = Long.MIN_VALUE;
        this.i = Long.MIN_VALUE;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TTVideoEngineWrapper_<init>_mainThreadHandler");
        this.j = transmitHandler;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) throws JSONException {
        LoadingState loadingState;
        if (i != 1) {
            if (i != 2) {
                loadingState = LoadingState.LOAD_STATE_ERROR;
            } else {
                loadingState = LoadingState.LOAD_STATE_STALLED;
            }
        } else {
            loadingState = LoadingState.LOAD_STATE_PLAYABLE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStateChanged() -> ");
        sb.append(loadingState.name());
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.a.LJIJ(this, loadingState);
    }

    public final void LJII(final long j, final InterfaceC2199161AvP interfaceC2199161AvP) throws JSONException {
        long duration;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("  -> seekToTime: -> ");
        sb.append(j);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        if (!this.f && j >= 0) {
            this.f = true;
            if (this.c) {
                duration = LIZIZ().getDuration();
            } else {
                duration = 0;
            }
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0L, duration) - 10;
            if (j > jCoerceAtLeast) {
                j = jCoerceAtLeast;
            }
            LIZIZ().seekTo((int) j, new SeekCompletionListener() { // from class: X.1AvI
                @Override // com.ss.ttvideoengine.SeekCompletionListener
                public final void onCompletion(boolean z) throws JSONException {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a);
                    sb2.append("  -> seekToTime finish: -> ");
                    sb2.append(z);
                    C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb2));
                    InterfaceC2199161AvP interfaceC2199161AvP2 = interfaceC2199161AvP;
                    if (interfaceC2199161AvP2 != null) {
                        interfaceC2199161AvP2.LIZ(j, z);
                    }
                    this.a.f = false;
                }
            });
            return;
        }
        if (interfaceC2199161AvP != null) {
            interfaceC2199161AvP.LIZ(j, false);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) throws JSONException {
        PlaybackState playbackState;
        if (i == 1 || i == 2) {
            this.e = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaybackStateChanged() -> ");
        sb.append(i);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        if (i == 1) {
            this.j.postAtTime(new Runnable() { // from class: X.1AvN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL();
                }
            }, this, SystemClock.uptimeMillis() + 50);
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.j, this);
        }
        InterfaceC2199111AvK interfaceC2199111AvK = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
                    } else {
                        playbackState = PlaybackState.PLAYBACK_STATE_ERROR;
                    }
                } else {
                    playbackState = PlaybackState.PLAYBACK_STATE_PAUSED;
                }
            } else {
                playbackState = PlaybackState.PLAYBACK_STATE_PLAYING;
            }
        } else {
            playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
        }
        interfaceC2199111AvK.LJIIJ(this, playbackState);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged() -> ");
        sb.append(i);
        sb.append("  -- ");
        sb.append(i2);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        this.a.LJIL(this, i, i2);
    }

    public final void LJIIJ(Float f, Float f2, Float f3) throws JSONException {
        int intValue = ABManager.getInstance().getIntValue(true, "player_enable_volume_balance", 31744, 1);
        if (f != null && f2 != null) {
            LIZIZ().setIntOption(329, 1);
            LIZIZ().setIntOption(343, 1);
            if (f3 != null) {
                LIZIZ().setFloatOption(344, f3.floatValue());
            } else {
                LIZIZ().setFloatOption(344, SimPlayerConfigCenter.instance().LIZ().getVolLoudUnity());
            }
            LIZIZ().setFloatOption(345, f.floatValue());
            LIZIZ().setFloatOption(346, f2.floatValue());
            LIZIZ().setIntOption(347, 1);
            C2198431AuE.LIZJ("TTAudioEngineWrapper", this + "  -> setVolumeBalance: -> loudness:" + f + ", peak:" + f2);
            return;
        }
        if (intValue == 1 && ((Boolean) PlayerAbEnableMusicVolumeBalanceExp.LIZ.getValue()).booleanValue()) {
            try {
                VolumeBalanceData volumeBalanceData = (VolumeBalanceData) ABManager.getInstance().getValue(true, "player_volume_balance_data", 31744, VolumeBalanceData.class);
                if (volumeBalanceData == null) {
                    return;
                }
                LIZIZ().setIntOption(329, 1);
                LIZIZ().setFloatOption(325, volumeBalanceData.getPregain());
                LIZIZ().setFloatOption(326, volumeBalanceData.getThreshold());
                LIZIZ().setFloatOption(327, volumeBalanceData.getRatio());
                LIZIZ().setFloatOption(328, volumeBalanceData.getPredelay());
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pl.tt.ttv15", "sevobal2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        LIZIZ().setIntOption(329, 0);
        C2198431AuE.LIZJ("TTAudioEngineWrapper", this + "  -> setVolumeBalance: -> Turn Off");
    }

    public final void LJIIIZ(IVideoModel iVideoModel, final String fallbackUrl, final String id, final String mediaId) {
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        LJI();
        LIZIZ().setVideoModel(iVideoModel);
        if (((Boolean) MiniLunaFallbackUrlAB.LIZ.getValue()).booleanValue()) {
            LIZIZ().setPlayAPIVersion(2, null);
            LIZIZ().setDataSource(new DataSource() { // from class: X.02Zj
                @Override // com.ss.ttvideoengine.DataSource
                public final String apiForFetcher(Map<String, String> map, int i) {
                    String str;
                    if (i != 2) {
                        return null;
                    }
                    String str2 = fallbackUrl;
                    if (str2.length() > 0 && map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            str2 = str2 + '&' + entry.getKey() + '=' + entry.getValue();
                        }
                    }
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("id", id);
                    pairArr[1] = TuplesKt.to("media_id", mediaId);
                    if (str2.length() > 0) {
                        str = str2;
                    } else {
                        str = "empty api string";
                    }
                    pairArr[2] = TuplesKt.to("url", str);
                    pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, "vm_fallback");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_api_fetcher", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.player.player.ttvideoengine.TTVideoEngineWrapper", "com.ss.android.ugc.aweme.player.player.ttvideoengine.TTVideoEngineWrapper$setFallbackApiFetcher$dataSource$1", "apiForFetcher", "(Ljava/util/Map;I)Ljava/lang/String;", "0");
                    return str2;
                }
            });
        }
        if (iVideoModel != null) {
            LIZIZ().prepare();
        }
    }
}
