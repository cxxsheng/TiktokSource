package X;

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

/* renamed from: X.0wiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795580wiX implements KryptonVideoPlayer, VideoEngineListener, SeekCompletionListener {
    public final TTVideoEngine a;
    public KryptonVideoPlayer.Listener b;

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getRotation() {
        return 0;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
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
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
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
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getDuration() {
        return this.a.getDuration();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final boolean getLooping() {
        return this.a.isLooping();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getVideoHeight() {
        return this.a.getVideoHeight();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getVideoWidth() {
        return this.a.getVideoWidth();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void prepare() {
        this.a.prepare();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void release() {
        this.a.release();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final double getCurrentTime() {
        return this.a.getCurrentPlaybackTime() * 0.001d;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void pause() {
        this.a.pause();
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onPaused(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void play() {
        this.a.play();
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onStartPlay(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final boolean isPlaying() {
        if (this.a.isShouldPlay()) {
            return true;
        }
        if (this.a.isStarted() && this.a.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onCompletion(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onError(this, error);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onPrepared(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onRenderStart(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setDataSource(String str) {
        this.a.setDirectURL(str);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setLooping(boolean z) {
        this.a.setLooping(z);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setSurface(Surface surface) {
        this.a.setSurface(surface);
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public final void onCompletion(boolean z) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onSeekComplete(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setCurrentTime(double d) {
        this.a.seekTo((int) (d * 1000), this);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setListener(KryptonVideoPlayer.Listener listener) {
        this.b = listener;
        if (listener == null) {
            this.a.setListener(null);
        } else {
            this.a.setListener(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setVolume(double d) {
        float f;
        float maxVolume = this.a.getMaxVolume();
        if (d > 1.0d) {
            f = 1.0f;
        } else if (d < 0.0d) {
            f = 0.0f;
        } else {
            f = (float) d;
        }
        float f2 = f * maxVolume;
        this.a.setVolume(f2, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1795580wiX(BdpAppContext appContext, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        int i = 0;
        i = 0;
        TTVideoEngine tTVideoEngine = new TTVideoEngine(HostAppInfoUtil.getHostApplication(), 0);
        this.a = tTVideoEngine;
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
