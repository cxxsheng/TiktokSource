package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoDecoderBufferListener;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0IMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469420IMf implements VideoEngineCallback {
    public VideoEngineCallback a;
    public VideoEngineListener b;
    public C0IML c;
    public InterfaceC469440IMh d;
    public final CopyOnWriteArrayList<VideoEngineCallback> e = new CopyOnWriteArrayList<>();

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final String getEncryptedLocalTime() {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            return videoEngineCallback.getEncryptedLocalTime();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onAVBadInterlaced(Map map) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onAVBadInterlaced(map);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onAVBadInterlaced(map);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onFirstFrameAfterSurfaceChanged(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onFirstFrameAfterSurfaceChanged(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onInfoIdChanged(int i) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onInfoIdChanged(i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onInfoIdChanged(i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onReadyForDisplay(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onReadyForDisplay(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onCompletion(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onCompletion(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onCompletion(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onError(error);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onError(error);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onError(error);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onFirstAVSyncFrame(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onFirstAVSyncFrame(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onFirstAVSyncFrame(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onPrepare(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onPrepare(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPrepare(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onPrepared(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onPrepared(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPrepared(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onRefreshSurface(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onRefreshSurface(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onRefreshSurface(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onRenderStart(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onRenderStart(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onRenderStart(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onVideoSecondFrame(tTVideoEngine);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoSecondFrame(tTVideoEngine);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVideoSecondFrame(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(int i) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onVideoStatusException(i);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoStatusException(i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVideoStatusException(i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferEnd(int i) {
        C0IML c0iml = this.c;
        if (c0iml != null) {
            C469430IMg c469430IMg = (C469430IMg) c0iml;
            C20099613dv c20099613dv = c469430IMg.LIZIZ;
            IVideoDecoderBufferListener iVideoDecoderBufferListener = c20099613dv.d;
            if (iVideoDecoderBufferListener != null && i == 1) {
                iVideoDecoderBufferListener.LIZIZ();
            } else {
                PlayerConfig playerConfig = c469430IMg.LIZ;
                if (playerConfig != null && playerConfig.LJIILIIL && c20099613dv.b.LJJJ() != null && i == 0) {
                    c469430IMg.LIZIZ.b.LJJJ().onBuffering(false);
                }
            }
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onBufferEnd(i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onBufferEnd(i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onABRPredictBitrate(int i, int i2) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onABRPredictBitrate(i, i2);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onABRPredictBitrate(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onCurrentPlaybackTimeUpdate(tTVideoEngine, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onCurrentPlaybackTimeUpdate(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameDraw(int i, Map map) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onFrameDraw(i, map);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onFrameDraw(i, map);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onSARChanged(int i, int i2) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onSARChanged(i, i2);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onSARChanged(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoEngineAutoReleased(tTVideoEngine, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVideoEngineAutoReleased(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoURLRouteFailed(Error error, String str) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoURLRouteFailed(error, str);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVideoURLRouteFailed(error, str);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onBufferingUpdate(tTVideoEngine, i);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onBufferingUpdate(tTVideoEngine, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onBufferingUpdate(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onLoadStateChanged(tTVideoEngine, i);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onLoadStateChanged(tTVideoEngine, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onLoadStateChanged(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onPlaybackStateChanged(tTVideoEngine, i);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onPlaybackStateChanged(tTVideoEngine, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlaybackStateChanged(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onStreamChanged(tTVideoEngine, i);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onStreamChanged(tTVideoEngine, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onStreamChanged(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        InterfaceC469440IMh interfaceC469440IMh = this.d;
        if (interfaceC469440IMh != null) {
            interfaceC469440IMh.onVideoStreamBitrateChanged(resolution, i);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoStreamBitrateChanged(resolution, i);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVideoStreamBitrateChanged(resolution, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onSetSurface(tTVideoEngine, videoSurface, surface);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            return videoEngineCallback.onSetSurface(tTVideoEngine, videoSurface, surface);
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        VideoEngineListener videoEngineListener = this.b;
        if (videoEngineListener != null) {
            videoEngineListener.onVideoSizeChanged(tTVideoEngine, i, i2);
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoSizeChanged(tTVideoEngine, i, i2);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(tTVideoEngine, i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferStart(int i, int i2, int i3) {
        C0IML c0iml = this.c;
        if (c0iml != null) {
            C469430IMg c469430IMg = (C469430IMg) c0iml;
            C20099613dv c20099613dv = c469430IMg.LIZIZ;
            IVideoDecoderBufferListener iVideoDecoderBufferListener = c20099613dv.d;
            if (iVideoDecoderBufferListener != null && i == 1) {
                iVideoDecoderBufferListener.LIZ();
            } else {
                PlayerConfig playerConfig = c469430IMg.LIZ;
                if (playerConfig != null && playerConfig.LJIILIIL && c20099613dv.b.LJJJ() != null && i == 0) {
                    c469430IMg.LIZIZ.b.LJJJ().onBuffering(true);
                }
            }
        }
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onBufferStart(i, i2, i3);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onBufferStart(i, i2, i3);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map) {
        VideoEngineCallback videoEngineCallback = this.a;
        if (videoEngineCallback != null) {
            videoEngineCallback.onFrameAboutToBeRendered(tTVideoEngine, i, j, j2, map);
        }
        Iterator<VideoEngineCallback> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onFrameAboutToBeRendered(tTVideoEngine, i, j, j2, map);
        }
    }
}
