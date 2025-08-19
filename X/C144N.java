package X;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.shopping.api.playback.IECPlaybackVideoView;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import com.bytedance.android.shopping.api.playback.IECVideoListener;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144N, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C144N implements IECPlaybackVideoView, InterfaceC20268814Cl {
    public ECVideoView a;
    public ECVideoPlayer b;
    public IECVideoListener c;

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final Surface getSurface() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final TextureView getTextureView() {
        return null;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onIdle() {
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void saveSharePlayer() {
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final boolean useSharePlayer() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final View getView() {
        return this.a;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onBuffering() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onBuffering();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPaused() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onPaused();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlayCompleted() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onPlayCompleted();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlaying() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onPlaying();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPreparing() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onPreparing();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRelease() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onRelease();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRenderStart() {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onRenderStart();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void pauseVideo() {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJ();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void playVideo() {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJJI();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void resumeVideo() {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJJI();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final int getWatchedDuration() {
        TTVideoEngine tTVideoEngine;
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer == null || (tTVideoEngine = eCVideoPlayer.b) == null) {
            return 0;
        }
        return tTVideoEngine.getWatchedDuration();
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final boolean isIdle() {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer == null || eCVideoPlayer.h.LIZLLL != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final boolean isPlaying() {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer == null || !eCVideoPlayer.LJFF()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void setECVideoListener(IECVideoListener iECVideoListener) {
        this.c = iECVideoListener;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void seek(float f) {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIILJJIL((int) f);
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onError(Error error) {
        Integer numValueOf;
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            String str = null;
            if (error != null) {
                numValueOf = Integer.valueOf(error.code);
                str = error.description;
            } else {
                numValueOf = null;
            }
            iECVideoListener.onError(numValueOf, str);
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void setSpeed(float f) {
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            PlaybackParams playbackParams = new PlaybackParams();
            playbackParams.setSpeed(f);
            TTVideoEngine tTVideoEngine = eCVideoPlayer.b;
            if (tTVideoEngine != null) {
                tTVideoEngine.setPlaybackParams(playbackParams);
            }
            TTVideoEngine tTVideoEngine2 = eCVideoPlayer.b;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.getWatchedDuration();
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final View initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECVideoView eCVideoView = this.a;
        if (eCVideoView != null) {
            return eCVideoView;
        }
        ECVideoView eCVideoView2 = new ECVideoView(context, null, 6);
        this.a = eCVideoView2;
        ECVideoPlayer eCVideoPlayer = new ECVideoPlayer(context);
        eCVideoPlayer.LIZ(this);
        this.b = eCVideoPlayer;
        ECVideoView eCVideoView3 = this.a;
        if (eCVideoView3 != null) {
            eCVideoView3.setPlayer(eCVideoPlayer);
        }
        return eCVideoView2;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void release(boolean z) {
        TTVideoEngine tTVideoEngine;
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIJ();
        }
        ECVideoPlayer eCVideoPlayer2 = this.b;
        if (eCVideoPlayer2 != null && (tTVideoEngine = eCVideoPlayer2.b) != null) {
            tTVideoEngine.releaseAsync();
        }
        ECVideoPlayer eCVideoPlayer3 = this.b;
        if (eCVideoPlayer3 != null) {
            eCVideoPlayer3.LJIILIIL(this);
        }
        this.b = null;
        this.a = null;
        this.c = null;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onProgressUpdate(int i, int i2) {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onProgressUpdate(i, i2);
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onVideoSizeChanged(int i, int i2) {
        IECVideoListener iECVideoListener = this.c;
        if (iECVideoListener != null) {
            iECVideoListener.onVideoSizeChanged(i, i2);
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void setVideoInfo(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, int i, List<ExplainReplaySubTitle> list, IECSubTitleListener iECSubTitleListener) {
        String playUrl;
        ECVideoPlayer eCVideoPlayer;
        TTVideoEngine tTVideoEngine;
        if (i > 0 && (eCVideoPlayer = this.b) != null && (tTVideoEngine = eCVideoPlayer.b) != null) {
            tTVideoEngine.setStartTime(i);
        }
        ECVideoPlayer eCVideoPlayer2 = this.b;
        if (eCVideoPlayer2 != null) {
            if (explainPlaybackVideoInfo == null || (playUrl = explainPlaybackVideoInfo.getPlayUrl()) == null) {
                playUrl = "";
            }
            eCVideoPlayer2.LJIIZILJ(playUrl);
        }
    }
}
