package com.byted.mgl.merge.ext.engine.krypton.player;

import android.view.Surface;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.lynx.canvas.KryptonVideoPlayer;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonVideoPlayerImpl implements KryptonVideoPlayer, VideoEngineListener, SeekCompletionListener {
    public KryptonVideoPlayer.Listener playerListener;
    public final TTVideoEngine videoEngine;

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getRotation() {
        return 0;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPrepare(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onVideoStatusException(int i) {
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getDuration() {
        return this.videoEngine.getDuration();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public boolean getLooping() {
        return this.videoEngine.isLooping();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getVideoHeight() {
        return this.videoEngine.getVideoHeight();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getVideoWidth() {
        return this.videoEngine.getVideoWidth();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void prepare() {
        this.videoEngine.prepare();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void release() {
        this.videoEngine.release();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public double getCurrentTime() {
        return this.videoEngine.getCurrentPlaybackTime() * 0.001d;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void pause() {
        this.videoEngine.pause();
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onPaused(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void play() {
        this.videoEngine.play();
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onStartPlay(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public boolean isPlaying() {
        if (this.videoEngine.isShouldPlay()) {
            return true;
        }
        if (this.videoEngine.isStarted() && this.videoEngine.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onCompletion(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onError(Error error) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onError(this, error);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onPrepared(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onRenderStart(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setDataSource(String str) {
        this.videoEngine.setDirectURL(str);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setLooping(boolean z) {
        this.videoEngine.setLooping(z);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setSurface(Surface surface) {
        this.videoEngine.setSurface(surface);
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public void onCompletion(boolean z) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onSeekComplete(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setCurrentTime(double d) {
        this.videoEngine.seekTo((int) (d * 1000), this);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setListener(KryptonVideoPlayer.Listener listener) {
        this.playerListener = listener;
        if (listener == null) {
            this.videoEngine.setListener(null);
        } else {
            this.videoEngine.setListener(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setVolume(double d) {
        float f;
        float maxVolume = this.videoEngine.getMaxVolume();
        if (d > 1.0d) {
            f = 1.0f;
        } else if (d < 0.0d) {
            f = 0.0f;
        } else {
            f = (float) d;
        }
        float f2 = f * maxVolume;
        this.videoEngine.setVolume(f2, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LynxKryptonVideoPlayerImpl(BdpAppContext appContext, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        int i = 0;
        i = 0;
        TTVideoEngine tTVideoEngine = new TTVideoEngine(HostAppInfoUtil.getHostApplication(), 0);
        this.videoEngine = tTVideoEngine;
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setIntOption(509, 1);
        tTVideoEngine.setIntOption(402, 1);
        tTVideoEngine.setTag("miniapp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp_appid:");
        sb.append(appContext.getAppInfo().getAppId());
        tTVideoEngine.setSubTag(StringBuilderCache.release(sb));
        tTVideoEngine.setIntOption(415, 1);
        if (map != null && (str = (String) MapsKt__MapsKt.getValue(map, "disable_tt_engine_hardware_decode")) != null) {
            i = Boolean.parseBoolean(str);
        }
        tTVideoEngine.setIntOption(7, i ^ 1);
    }
}
