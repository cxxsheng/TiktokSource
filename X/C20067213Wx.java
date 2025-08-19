package X;

import android.os.SystemClock;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;

/* renamed from: X.13Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20067213Wx extends C20049813Qf {
    public final IPlayer.VideoInfo c;
    public C0IMS d;
    public long e;
    public long f;
    public long g;
    public long h;
    public int i;
    public boolean j;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJJIZ(Map<String, Object> map) {
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        this.i = 0;
        final C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        player.c.LJFF(new VideoInfoListener() { // from class: X.13X9
            @Override // com.ss.ttvideoengine.VideoInfoListener
            public final boolean onFetchedVideoInfo(VideoModel videoModel) {
                this.a.c.LJ = new C13R3(videoModel);
                return false;
            }
        });
        player.LIZ(new VideoEngineCallback() { // from class: X.13Xz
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
            public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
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
            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                boolean z;
                boolean z2;
                C13XJ c13xj = player;
                if (c13xj != null) {
                    this.b.c.codecName = c13xj.getIntOption(43);
                    this.b.c.LIZ = player.getIntOption(45);
                    this.b.c.LIZIZ = player.getIntOption(47);
                    this.b.c.LJI = player.getIntOption(371);
                    C20067213Wx c20067213Wx = this.b;
                    IPlayer.VideoInfo videoInfo = c20067213Wx.c;
                    C13XJ player2 = c20067213Wx.b.getPlayer();
                    int i = 0;
                    if (player2 != null) {
                        if (player2.getIntOption(199) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        VideoSurface textureSurface = player2.getTextureSurface();
                        if (textureSurface != null && textureSurface.getIntOption(23, 2) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z || z2) {
                            i = 1;
                        }
                    }
                    videoInfo.LJFF = i;
                    C20067213Wx c20067213Wx2 = this.b;
                    c20067213Wx2.c.engineState = c20067213Wx2.i;
                    this.b.c.LJII = player.getIntOption(667);
                    if (this.b.c.LIZ < 0 || this.b.c.codecName < 0) {
                        this.b.c.LIZ = player.getIntOption(46);
                        this.b.c.codecName = player.getIntOption(44);
                    }
                    if (player.getLogger() != null) {
                        this.b.c.LJIIIZ = ((C2378381Hwn) player.getLogger()).LJJIIZI();
                    }
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EngineVideoInfoHelper: onVideoSizeChanged(): ");
                    sb.append(tTVideoEngine);
                    sb.append(" -> ");
                    sb.append(i);
                    sb.append("X");
                    sb.append(i2);
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                this.b.c.width = i;
                this.b.c.height = i2;
            }
        });
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJIZ() {
        this.e = 0L;
        if (this.g != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.g;
            this.e = jElapsedRealtime - j;
            this.f = this.h - j;
            this.g = 0L;
            this.h = 0L;
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJL() {
        this.i = 1;
        if (this.b.getOptions().get(51, 0) > 0) {
            this.i = 2;
        }
        this.h = SystemClock.elapsedRealtime();
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJII() {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        this.g = SystemClock.elapsedRealtime();
        this.d = player.getMetrics(0);
        this.c.LIZJ = player.getLongOption(315);
    }

    public C20067213Wx(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
        this.c = new IPlayer.VideoInfo();
        this.i = -1;
        this.j = false;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        if (map.get("set_cookie_token") != null) {
            this.j = ((Boolean) map.get("set_cookie_token")).booleanValue();
        } else {
            this.j = false;
        }
    }
}
