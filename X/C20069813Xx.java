package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20069813Xx extends C20049813Qf {
    public boolean c;
    public int d;
    public final C20069913Xy e;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJII() {
        this.e.LIZ("Stop");
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJJJZ() {
        this.e.LIZ("Pause");
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        if (!PlayerSettingCenter.isEnablePlayerProgressByCallback().booleanValue()) {
            LJFF(this.b.getOptions().get(61));
        }
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.LIZ(new VideoEngineCallback() { // from class: X.13Xw
                public int a;
                public boolean b;
                public boolean c;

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
                public final void onPrepare(TTVideoEngine tTVideoEngine) {
                    this.a = 0;
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                    int duration;
                    if (tTVideoEngine != null) {
                        duration = tTVideoEngine.getDuration();
                    } else {
                        duration = 1073741823;
                    }
                    this.a = duration;
                    this.b = true;
                    C20069813Xx c20069813Xx = this.d;
                    C20069913Xy c20069913Xy = c20069813Xx.e;
                    String sourceId = c20069813Xx.b.getSourceId();
                    if (sourceId == null) {
                        sourceId = "";
                    }
                    int i = this.a;
                    c20069913Xy.getClass();
                    c20069913Xy.LIZ = i;
                    c20069913Xy.LIZIZ = sourceId;
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    this.c = z;
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                    C20069813Xx c20069813Xx = this.d;
                    if (c20069813Xx.c && this.b && this.c && i > c20069813Xx.d) {
                        C20069913Xy c20069913Xy = c20069813Xx.e;
                        c20069913Xy.LIZJ.add(Integer.valueOf(i));
                        if (c20069913Xy.LIZJ.size() > 30) {
                            c20069913Xy.LIZ("SizeToPrint");
                        }
                        this.d.b.LJJJ().LIZLLL(i, this.a);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20069813Xx(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
        this.e = new C20069913Xy(this);
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final boolean LIZLLL(PlayerCommand<?> playerCommand) {
        if (!(playerCommand instanceof C1282280jMd) && !Intrinsics.areEqual(playerCommand, C20070913Yi.d)) {
            return false;
        }
        return true;
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final <T> T execCommand(PlayerCommand<T> command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof C1282280jMd) {
            LJFF(((C1282280jMd) command).d);
            this.c = true;
            return null;
        }
        if (!(command instanceof C20070913Yi)) {
            return null;
        }
        LJFF(0);
        this.c = false;
        return null;
    }

    public final void LJFF(int i) {
        if (i < 0) {
            return;
        }
        this.d = i;
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.setIntOption(602, i);
        }
        InterfaceC20049613Qd interfaceC20049613Qd = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInterval: ");
        sb.append(i);
        SimRadar.keyScan(interfaceC20049613Qd, "EnginePlaybackTime", StringBuilderCache.release(sb));
    }
}
