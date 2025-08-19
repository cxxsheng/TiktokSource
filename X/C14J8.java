package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.experiment.AudioVolumeBalanceExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14J8, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14J8 implements VideoEngineCallback {
    public final Context a;
    public C14JA b;
    public TTVideoEngine c;
    public boolean d;
    public Boolean e;
    public final C14J9 f;
    public final AudioFocusRequest g;
    public final AudioManager h;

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
    public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onError(Error error) {
        VideoEngineCallback.CC.$default$onError(this, error);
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
    public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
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
    public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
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
    public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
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
    public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoStatusException(int i) {
        VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
        VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
    }

    public final boolean LJI() {
        if (this.c.getPlaybackState() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.c.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    public final float LJFF() {
        if (this.c.getDuration() > 0) {
            return this.c.getCurrentPlaybackTime() / this.c.getDuration();
        }
        return 0.0f;
    }

    public final void LJIIL() {
        if (this.c.getPlaybackState() == 0) {
            return;
        }
        this.c.stop();
        this.e = Boolean.TRUE;
        LIZIZ();
    }

    public final void LIZIZ() {
        AudioFocusRequest audioFocusRequest;
        if (!this.d) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26 && (audioFocusRequest = this.g) != null) {
            AudioManager audioManager = this.h;
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager, audioFocusRequest);
            }
        } else {
            AudioManager audioManager2 = this.h;
            if (audioManager2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager2, this.f);
            }
        }
        this.d = false;
    }

    public final TTVideoEngine LIZLLL() {
        TTVideoEngine tTVideoEngine = new TTVideoEngine(this.a, 0);
        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
        tTVideoEngine.setIntOption(480, 1);
        tTVideoEngine.setIntOption(402, 1);
        tTVideoEngine.setIntOption(416, 0);
        tTVideoEngine.setIntOption(314, 1);
        tTVideoEngine.setIntOption(28, 1);
        tTVideoEngine.setIntOption(56, 1);
        tTVideoEngine.setIntOption(55, 1);
        tTVideoEngine.setIntOption(18, 1);
        tTVideoEngine.setIntOption(415, 1);
        tTVideoEngine.setIntOption(0, 10);
        tTVideoEngine.setIntOption(509, 1);
        if (((Boolean) AudioVolumeBalanceExperiment.LIZ.getValue()).booleanValue()) {
            tTVideoEngine.setIntOption(329, 1);
            tTVideoEngine.setIntOption(347, 1);
        }
        tTVideoEngine.setTag("AudioPlayer");
        tTVideoEngine.setCacheControlEnabled(true);
        return tTVideoEngine;
    }

    public final void LJIIIZ() {
        Integer numValueOf;
        AudioFocusRequest audioFocusRequest;
        if (Build.VERSION.SDK_INT >= 26 && (audioFocusRequest = this.g) != null) {
            AudioManager audioManager = this.h;
            if (audioManager != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, audioFocusRequest));
                if (numValueOf != null) {
                    C1053000dOp.LJI("AudioCommentAutoResume: request audio focus success");
                    this.d = true;
                    this.c.play();
                    this.e = Boolean.FALSE;
                    return;
                }
            }
        } else {
            AudioManager audioManager2 = this.h;
            if (audioManager2 != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, this.f, 3, 1));
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    C1053000dOp.LJI("AudioCommentAutoResume: request audio focus success");
                    this.d = true;
                    this.c.play();
                    this.e = Boolean.FALSE;
                    return;
                }
            }
        }
        C1053000dOp.LJI("AudioCommentAutoResume: request audio focus failed");
    }

    public final void LJIIIIZZ(boolean z) {
        if (!LJII()) {
            return;
        }
        this.c.pause();
        this.e = null;
        if (z) {
            LIZIZ();
        }
    }

    public final void LJIIJ(float f) {
        this.c.seekTo((int) (this.c.getDuration() * f), null);
        this.e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.14J9, android.media.AudioManager$OnAudioFocusChangeListener, java.lang.Object] */
    public C14J8(Context context) {
        AudioFocusRequest audioFocusRequestBuild;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = LIZLLL();
        ?? r3 = new AudioManager.OnAudioFocusChangeListener() { // from class: X.14J9
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (i != -3) {
                        if (i != -2) {
                            if (i != -1) {
                                if (i == 1) {
                                    C14JA c14ja = this.a.b;
                                    if (c14ja != null) {
                                        c14ja.LIZ();
                                    }
                                }
                            }
                            C14JA c14ja2 = this.a.b;
                            if (c14ja2 != null) {
                                c14ja2.LIZIZ(true);
                            }
                        } else {
                            C14JA c14ja3 = this.a.b;
                            if (c14ja3 != null) {
                                c14ja3.LIZIZ(false);
                            }
                        }
                    } else {
                        C14JA c14ja4 = this.a.b;
                        if (c14ja4 != null) {
                            c14ja4.LIZIZ(false);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.f = r3;
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder willPauseWhenDucked = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setWillPauseWhenDucked(true);
            CallbackContextCarrier.captureAndSet(r3);
            audioFocusRequestBuild = willPauseWhenDucked.setOnAudioFocusChangeListener(r3).build();
        } else {
            audioFocusRequestBuild = null;
        }
        this.g = audioFocusRequestBuild;
        this.h = (AudioManager) context.getSystemService("audio");
    }

    public final void LJIIJJI(VideoModel videoModel, float f) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        if (((Boolean) AudioVolumeBalanceExperiment.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioCommentAutoResume: 目标响度 -> ");
            sb.append(f);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AudioCommentAutoResume: 当前语音响度 -> ");
            sb2.append(videoModel.getVideoRefFloat(224));
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioCommentAutoResume: 当前语音峰值 -> ");
            sb3.append(videoModel.getVideoRefFloat(225));
            C1053000dOp.LJI(StringBuilderCache.release(sb3));
            this.c.setFloatOption(344, f);
            this.c.setFloatOption(345, videoModel.getVideoRefFloat(224));
            this.c.setFloatOption(346, videoModel.getVideoRefFloat(225));
        }
    }
}
