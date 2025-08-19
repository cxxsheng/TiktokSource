package X;

import android.content.Context;
import android.view.Surface;
import com.he.lynx.player.IHeliumPlayer;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795560wiV implements IHeliumPlayer, VideoEngineListener, SeekCompletionListener {
    public final TTVideoEngine a;
    public IHeliumPlayer.IHeliumPlayerListener b;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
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
    public final void onStreamChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine engine, int i, int i2) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final int getCurrentPosition() {
        return this.a.getCurrentPlaybackTime();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final int getDuration() {
        return this.a.getDuration();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final int getVideoHeight() {
        return this.a.getVideoHeight();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final int getVideoWidth() {
        return this.a.getVideoWidth();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void pause() {
        this.a.pause();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void play() {
        this.a.play();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void prepare() {
        this.a.prepare();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void release() {
        this.a.release();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void stop() {
        this.a.stop();
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final boolean isPlaying() {
        if (this.a.isStarted() && this.a.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void seekTo(int i) {
        this.a.seekTo(i, this);
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void setLooping(boolean z) {
        this.a.setLooping(z);
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void setSurface(Surface surface) {
        this.a.setSurface(surface);
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public final void onCompletion(boolean z) {
        IHeliumPlayer.IHeliumPlayerListener iHeliumPlayerListener;
        if (z && (iHeliumPlayerListener = this.b) != null) {
            Intrinsics.checkNotNull(iHeliumPlayerListener);
            iHeliumPlayerListener.onSeekComplete(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        IHeliumPlayer.IHeliumPlayerListener iHeliumPlayerListener = this.b;
        if (iHeliumPlayerListener != null) {
            Intrinsics.checkNotNull(iHeliumPlayerListener);
            iHeliumPlayerListener.onError(this, error);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        IHeliumPlayer.IHeliumPlayerListener iHeliumPlayerListener = this.b;
        if (iHeliumPlayerListener != null) {
            Intrinsics.checkNotNull(iHeliumPlayerListener);
            iHeliumPlayerListener.onPrepared(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        IHeliumPlayer.IHeliumPlayerListener iHeliumPlayerListener = this.b;
        if (iHeliumPlayerListener != null) {
            Intrinsics.checkNotNull(iHeliumPlayerListener);
            iHeliumPlayerListener.onRenderStart(this);
        }
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void setDataSource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a.setDirectURL(url);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        IHeliumPlayer.IHeliumPlayerListener iHeliumPlayerListener = this.b;
        if (iHeliumPlayerListener != null) {
            Intrinsics.checkNotNull(iHeliumPlayerListener);
            iHeliumPlayerListener.onCompletion(this);
        }
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void setListener(IHeliumPlayer.IHeliumPlayerListener iHeliumPlayerListener) {
        if (iHeliumPlayerListener == null) {
            this.a.setListener(null);
        } else {
            this.a.setListener(this);
        }
        this.b = iHeliumPlayerListener;
    }

    public C1795560wiV(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        TTVideoEngine tTVideoEngine = new TTVideoEngine(appContext, 0);
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setTag("lynx_helium");
        tTVideoEngine.setSubTag("lynx_helium_for_douyin");
        tTVideoEngine.setIntOption(415, 1);
        tTVideoEngine.setIntOption(7, 1);
        this.a = tTVideoEngine;
        this.b = null;
    }

    @Override // com.he.lynx.player.IHeliumPlayer
    public final void setVolume(float f, float f2) {
        float maxVolume = this.a.getMaxVolume();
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
        this.a.setVolume(f * maxVolume, f2 * maxVolume);
    }
}
