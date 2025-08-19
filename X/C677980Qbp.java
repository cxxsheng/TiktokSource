package X;

import android.os.SystemClock;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;

/* renamed from: X.0Qbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677980Qbp extends C20049813Qf {
    public boolean c;
    public boolean d;
    public long e;
    public long f;
    public long g;
    public long h;
    public IPrePrepareEventTimeListener i;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJ() {
        this.c = true;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIIIZ() {
        this.c = false;
        this.d = false;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        player.LIZ(new VideoEngineCallback() { // from class: X.0Qbo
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
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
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

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                if (this.a.d) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C677980Qbp c677980Qbp = this.a;
                    long j = jElapsedRealtime - c677980Qbp.e;
                    IPrePrepareEventTimeListener iPrePrepareEventTimeListener = c677980Qbp.i;
                    if (iPrePrepareEventTimeListener != null) {
                        iPrePrepareEventTimeListener.LIZIZ(j);
                        this.a.i.LIZLLL();
                    }
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                C677980Qbp c677980Qbp = this.a;
                if (c677980Qbp.d) {
                    c677980Qbp.d = false;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C677980Qbp c677980Qbp2 = this.a;
                    long j = jElapsedRealtime - c677980Qbp2.e;
                    IPrePrepareEventTimeListener iPrePrepareEventTimeListener = c677980Qbp2.i;
                    if (iPrePrepareEventTimeListener != null) {
                        iPrePrepareEventTimeListener.LIZ(j);
                        this.a.i.LJII();
                    }
                }
            }
        });
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJIL() {
        if (this.d && this.f == 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
            this.f = jElapsedRealtime;
            IPrePrepareEventTimeListener iPrePrepareEventTimeListener = this.i;
            if (iPrePrepareEventTimeListener != null) {
                iPrePrepareEventTimeListener.LJIIJJI(jElapsedRealtime);
            }
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJJIL() {
        if (this.d) {
            this.h = SystemClock.elapsedRealtime() - this.e;
            IPrePrepareEventTimeListener iPrePrepareEventTimeListener = this.i;
            if (iPrePrepareEventTimeListener != null) {
                iPrePrepareEventTimeListener.LJI(this.g);
                this.i.LJIIJ(this.h);
                this.i.LJ();
            }
        }
    }

    public C677980Qbp(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIIZILJ(Surface surface) {
        if (this.d) {
            this.g = SystemClock.elapsedRealtime() - this.e;
            IPrePrepareEventTimeListener iPrePrepareEventTimeListener = this.i;
            if (iPrePrepareEventTimeListener != null) {
                iPrePrepareEventTimeListener.LJFF();
            }
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        if (this.c) {
            this.d = true;
            this.e = SystemClock.elapsedRealtime();
        }
        this.c = false;
    }
}
