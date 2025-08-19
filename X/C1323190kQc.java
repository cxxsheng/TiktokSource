package X;

import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323190kQc extends BaseFeedPlayerView {
    public final ViewGroup a;
    public final InterfaceC20176913qO b;
    public VideoSurfaceHolderImpl c;

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final int getContentType() {
        return 1;
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void onFeedResumePlay() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void resumeFeedPlay(Aweme aweme) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final VideoSurfaceHolder LJ() {
        return this.c;
    }

    @Override // X.InterfaceC1653220t0v
    public final void release() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Surface getSurface() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            return videoSurfaceHolderImpl.getSurface();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final View getVideoView() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            return videoSurfaceHolderImpl.getView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final boolean isTextureAvailable() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            return videoSurfaceHolderImpl.isTextureAvailable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final boolean LJIIL() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null && videoSurfaceHolderImpl.LIZIZ() == 1) {
            return true;
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.c;
        if (videoSurfaceHolderImpl2 != null && videoSurfaceHolderImpl2.LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJI() {
        Object next;
        Iterator<View> it = new C824880WHj(this.a).iterator();
        while (true) {
            C824870WHi c824870WHi = (C824870WHi) it;
            if (c824870WHi.hasNext()) {
                next = c824870WHi.next();
                if ((next instanceof SurfaceView) || (next instanceof TextureView)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, view);
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(this.a, false);
        this.c = videoSurfaceHolderImplLJIIJ;
        videoSurfaceHolderImplLJIIJ.LJ(this.b);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LIZ(InterfaceC20176913qO interfaceC20176913qO) {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LJ(interfaceC20176913qO);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIFFI(InterfaceC20176913qO interfaceC20176913qO) {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LJII(interfaceC20176913qO);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void onSelected(boolean z) {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.onSelected(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void makeTexturePaused(boolean z) {
        if (z) {
            VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
            if (videoSurfaceHolderImpl != null) {
                videoSurfaceHolderImpl.LIZJ();
                return;
            }
            return;
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.c;
        if (videoSurfaceHolderImpl2 == null) {
            return;
        }
        videoSurfaceHolderImpl2.LIZLLL();
    }

    public C1323190kQc(ViewGroup rootView, InterfaceC20176913qO videoSurfaceLifeCycleListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(videoSurfaceLifeCycleListener, "videoSurfaceLifeCycleListener");
        this.a = rootView;
        this.b = videoSurfaceLifeCycleListener;
        rootView.getContext();
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(rootView, false);
        this.c = videoSurfaceHolderImplLJIIJ;
        videoSurfaceHolderImplLJIIJ.LJ(videoSurfaceLifeCycleListener);
    }
}
