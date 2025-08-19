package X;

import android.text.TextUtils;
import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Gu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351261Gu9 extends C1678230tfG<VideoEngineCallback> implements VideoEngineCallback {
    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final String getEncryptedLocalTime() {
        Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
        while (it.hasNext()) {
            VideoEngineCallback videoEngineCallback = (VideoEngineCallback) it.next();
            if (videoEngineCallback != null) {
                String encryptedLocalTime = videoEngineCallback.getEncryptedLocalTime();
                if (!TextUtils.isEmpty(encryptedLocalTime)) {
                    return encryptedLocalTime;
                }
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onAVBadInterlaced(final Map map) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuL
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onAVBadInterlaced(map);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferEnd(final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuO
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onBufferEnd(i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuC
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onCompletion(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(final Error error) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuE
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onError(error);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFirstAVSyncFrame(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuQ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onFirstAVSyncFrame(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFirstFrameAfterSurfaceChanged(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuM
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onFirstFrameAfterSurfaceChanged(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onInfoIdChanged(final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuS
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onInfoIdChanged(i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu5
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onPrepare(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu7
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onPrepared(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onReadyForDisplay(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuG
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onReadyForDisplay(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRefreshSurface(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuR
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onRefreshSurface(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuF
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onRenderStart(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSecondFrame(final TTVideoEngine tTVideoEngine) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuH
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onVideoSecondFrame(tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuI
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onVideoStatusException(i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onABRPredictBitrate(final int i, final int i2) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuJ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onABRPredictBitrate(i, i2);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(final TTVideoEngine tTVideoEngine, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuD
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onBufferingUpdate(tTVideoEngine, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCurrentPlaybackTimeUpdate(final TTVideoEngine tTVideoEngine, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuB
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onCurrentPlaybackTimeUpdate(tTVideoEngine, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameDraw(final int i, final Map map) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuA
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onFrameDraw(i, map);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(final TTVideoEngine tTVideoEngine, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu6
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onLoadStateChanged(tTVideoEngine, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(final TTVideoEngine tTVideoEngine, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu4
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onPlaybackStateChanged(tTVideoEngine, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onSARChanged(final int i, final int i2) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuP
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onSARChanged(i, i2);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onStreamChanged(final TTVideoEngine tTVideoEngine, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu3
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onStreamChanged(tTVideoEngine, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoEngineAutoReleased(final TTVideoEngine tTVideoEngine, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuN
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onVideoEngineAutoReleased(tTVideoEngine, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStreamBitrateChanged(final Resolution resolution, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu8
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onVideoStreamBitrateChanged(resolution, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoURLRouteFailed(final Error error, final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu1
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onVideoURLRouteFailed(error, str);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferStart(final int i, final int i2, final int i3) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1GuK
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onBufferStart(i, i2, i3);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(final TTVideoEngine tTVideoEngine, final int i, final int i2) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu2
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onVideoSizeChanged(tTVideoEngine, i, i2);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
        boolean z = false;
        while (it.hasNext()) {
            VideoEngineCallback videoEngineCallback = (VideoEngineCallback) it.next();
            if (videoEngineCallback != null && videoEngineCallback.onSetSurface(tTVideoEngine, videoSurface, surface) > 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameAboutToBeRendered(final TTVideoEngine tTVideoEngine, final int i, final long j, final long j2, final Map<Integer, String> map) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.1Gu0
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineCallback) obj).onFrameAboutToBeRendered(tTVideoEngine, i, j, j2, map);
            }
        });
    }
}
