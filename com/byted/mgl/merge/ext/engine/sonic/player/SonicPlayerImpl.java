package com.byted.mgl.merge.ext.engine.sonic.player;

import android.view.Surface;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicPlayerImpl implements SonicPlayerService.SonicPlayer, VideoEngineListener, SeekCompletionListener {
    public SonicPlayerService.SonicPlayer.SonicPlayerListener playListener;
    public final TTVideoEngine videoEngine;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public void onCompletion(boolean z) {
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

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public int getCurrentPosition() {
        return this.videoEngine.getCurrentPlaybackTime();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public int getDuration() {
        return this.videoEngine.getDuration();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public int getVideoHeight() {
        return this.videoEngine.getVideoHeight();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public int getVideoWidth() {
        return this.videoEngine.getVideoWidth();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void pause() {
        this.videoEngine.pause();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void play() {
        this.videoEngine.play();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void prepare() {
        this.videoEngine.prepare();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void release() {
        this.videoEngine.release();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void stop() {
        this.videoEngine.stop();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public boolean isPlaying() {
        if (this.videoEngine.isStarted() && this.videoEngine.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.playListener;
        if (sonicPlayerListener != null) {
            sonicPlayerListener.onCompletion(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.playListener;
        if (sonicPlayerListener != null) {
            sonicPlayerListener.onPrepared(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.playListener;
        if (sonicPlayerListener != null) {
            sonicPlayerListener.onRenderStart(this);
        }
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void seekTo(int i) {
        this.videoEngine.seekTo(i, this);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void setLooping(boolean z) {
        this.videoEngine.setLooping(z);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void setDataSource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.videoEngine.setDirectURL(url);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void setSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.videoEngine.setSurface(surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onError(Error error) {
        String str;
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.playListener;
        if (sonicPlayerListener != null) {
            if (error != null) {
                str = error.description;
            } else {
                str = null;
            }
            sonicPlayerListener.onError(this, new Error(str));
        }
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void setListener(SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener) {
        if (sonicPlayerListener == null) {
            this.videoEngine.setListener(null);
        } else {
            this.videoEngine.setListener(this);
        }
        this.playListener = sonicPlayerListener;
    }

    public SonicPlayerImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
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
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public void setVolume(float f, float f2) {
        float maxVolume = this.videoEngine.getMaxVolume();
        if (f > 1.0f) {
            f = 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        } else if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.videoEngine.setVolume(f * maxVolume, f2 * maxVolume);
    }
}
