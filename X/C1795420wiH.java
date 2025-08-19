package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.base.AnimaXCommand;
import com.lynx.animax.player.VideoAsset;
import com.lynx.animax.util.AnimaX;
import com.lynx.animax.util.AnimaXLog;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;

/* renamed from: X.0wiH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795420wiH extends AbstractC1787040wUl implements VideoEngineListener {
    public TTVideoEngine k;
    public boolean l;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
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
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // X.AbstractC1787040wUl, com.lynx.animax.player.IVideoPlayer
    public final void destroy() {
        TTVideoEngine tTVideoEngine = this.k;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
            this.k = null;
        }
        super.destroy();
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", "onCompletion");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", "onPrepare");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", "onRenderStart");
    }

    @Override // com.lynx.animax.player.IVideoPlayer
    public final boolean updateSurface(int i) {
        this.b.updateTexImage();
        return true;
    }

    @Override // X.AbstractC1787040wUl, com.lynx.animax.player.IVideoPlayer
    public final void attachAsset(VideoAsset videoAsset) {
        super.attachAsset(videoAsset);
        VideoAsset videoAsset2 = this.a;
        if (videoAsset2 != null) {
            this.k.setLocalURL(videoAsset2.LIZ);
        }
    }

    @Override // X.AbstractC1787040wUl, com.lynx.animax.player.IVideoPlayer
    public final void setSurface(int i) {
        super.setSurface(i);
        this.k.setSurface(this.c);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError: ");
        sb.append(error);
        AnimaXLog.LIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepared, durationMs: ");
        sb.append(this.k.getDuration());
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStatusException: ");
        sb.append(i);
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.animax.player.IVideoPlayer
    public final void onCommand(int i) {
        switch (C1795470wiM.LIZ[AnimaXCommand.values()[i].ordinal()]) {
            case 1:
                this.k.seekTo(0, null);
                this.k.play();
                break;
            case 2:
                this.k.pause();
                break;
            case 3:
                this.k.play();
                break;
            case 4:
                this.k.stop();
                break;
            case 5:
                if (this.l) {
                    this.l = false;
                    this.k.play();
                    break;
                }
                break;
            case 6:
                if (this.k.isShouldPlay() || (this.k.isStarted() && this.k.getPlaybackState() == 1)) {
                    this.l = true;
                    this.k.pause();
                    break;
                }
                break;
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferingUpdate: ");
        sb.append(i);
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStateChanged: ");
        sb.append(i);
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaybackStateChanged: ");
        sb.append(i);
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamChanged: ");
        sb.append(i);
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }

    public C1795420wiH(long j, C1139530feO c1139530feO) {
        super(j, c1139530feO);
        TTVideoEngine tTVideoEngine = new TTVideoEngine(AnimaX.LIZJ().LIZJ, 0);
        this.k = tTVideoEngine;
        tTVideoEngine.setIntOption(7, 1);
        this.k.setListener(this);
        this.k.setLooping(true);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        AnimaXLog.LIZIZ("TTVideoPlayerImpl", StringBuilderCache.release(sb));
    }
}
