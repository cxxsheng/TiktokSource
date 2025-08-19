package X;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoDecoderBufferListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.LoadControl;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.13dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20099613dv extends C20049813Qf {
    public C20099713dw c;
    public IVideoDecoderBufferListener d;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIJI() {
        C20099713dw c20099713dw = this.c;
        if (c20099713dw != null) {
            c20099713dw.LJJIIZI = false;
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void onSeekStart() {
        C20099713dw c20099713dw = this.c;
        if (c20099713dw != null) {
            c20099713dw.LJJIIZ = true;
            c20099713dw.LJJIIZI = true;
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        SparseIntArray options = this.b.getOptions();
        player.setIntOption(118, options.get(3, 1000));
        player.setIntOption(202, options.get(4, 5000));
        player.setIntOption(11, 0);
        player.setIntOption(551, options.get(57));
        final PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
        player.LIZ(new VideoEngineCallback() { // from class: X.13Xj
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
            public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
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
            public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadStateChanged() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("], loadState = [");
                    sb.append(i);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                PlayerConfig playerConfig = playerConfigLJJJJL;
                if (playerConfig != null && !playerConfig.LJIILIIL) {
                    if (i == 2) {
                        this.b.b.LJJJ().onBuffering(true);
                    } else {
                        if (i != 1) {
                            return;
                        }
                        this.b.b.LJJJ().onBuffering(false);
                    }
                }
            }
        });
        player.setVideoBufferListener(new C469430IMg(this, playerConfigLJJJJL));
    }

    public C20099613dv(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        C20099713dw c20099713dw = this.c;
        if (c20099713dw != null) {
            c20099713dw.LIZIZ();
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        boolean zBooleanValue;
        int iIntValue;
        boolean z;
        DashPlayInfo dashPlayInfo;
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            if (PlayerSettingCenter.isDisableJavaLoadControll().booleanValue()) {
                player.setLoadControl(new LoadControl() { // from class: X.0IND
                    @Override // com.ss.ttm.player.LoadControl
                    public final int onCodecStackSelected(int i) {
                        return 0;
                    }

                    @Override // com.ss.ttm.player.LoadControl
                    public final int onFilterStackSelected(int i) {
                        return 0;
                    }

                    @Override // com.ss.ttm.player.LoadControl
                    public final int onTrackSelected(int i) {
                        return 0;
                    }

                    @Override // com.ss.ttm.player.LoadControl
                    public final boolean shouldStartPlayback(long j, float f, boolean z2) {
                        return true;
                    }
                });
                return;
            }
            PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
            if (playerConfigLJJJJL == null) {
                return;
            }
            if (map.get("is_cache") != null) {
                zBooleanValue = ((Boolean) map.get("is_cache")).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (map.get("bitrate") != null) {
                ((Integer) map.get("bitrate")).intValue();
            }
            if (map.get("duration") != null) {
                iIntValue = ((Integer) map.get("duration")).intValue();
            } else {
                iIntValue = 0;
            }
            Object obj = map.get("header_dashinfo");
            if ((obj instanceof DashPlayInfo) && (dashPlayInfo = (DashPlayInfo) obj) != null && (dashPlayInfo.LIZIZ != null || !TextUtils.isEmpty(dashPlayInfo.LJ))) {
                z = dashPlayInfo.LJIILJJIL;
            } else {
                z = false;
            }
            if (!playerConfigLJJJJL.isEnableBufferConfig() && !playerConfigLJJJJL.isEnableBufferControl()) {
                player.setLoadControl(null);
                return;
            }
            C20099713dw c20099713dw = new C20099713dw();
            c20099713dw.LIZIZ();
            PlayerConfig.BufferConfig bufferConfig = playerConfigLJJJJL.getBufferConfig();
            if (bufferConfig != null) {
                if (bufferConfig.mExpType == 1) {
                    c20099713dw.LJIILIIL = 1;
                } else {
                    c20099713dw.LJIILIIL = 0;
                }
                c20099713dw.LJ = bufferConfig.mNetBlockIncFactor;
                c20099713dw.LJFF = bufferConfig.mNetBlockDurationInitial;
                c20099713dw.LIZLLL = bufferConfig.mNetBlockDurationMax;
                c20099713dw.LIZIZ = bufferConfig.mInteractionBlockDurationPreloaded;
                c20099713dw.LIZJ = bufferConfig.mInteractionBlockDurationNonPreloaded;
                c20099713dw.LJI = bufferConfig.LIZ;
                c20099713dw.LJJIII = bufferConfig.LIZJ;
                c20099713dw.LJIJI = bufferConfig.LIZIZ;
            }
            if (zBooleanValue) {
                c20099713dw.LJIIIZ = true;
            }
            c20099713dw.LJJIIJ = iIntValue;
            c20099713dw.LJJIIJZLJL = new WeakReference<>(this.b);
            if (playerConfigLJJJJL.isEnableBufferControl() && iIntValue <= playerConfigLJJJJL.LJJJJLI && !z) {
                c20099713dw.LJIILJJIL = true;
                c20099713dw.LJIILL = playerConfigLJJJJL.LJJJJL;
            }
            c20099713dw.LJIILLIIL = playerConfigLJJJJL.LJJIZ;
            c20099713dw.LJIIZILJ = playerConfigLJJJJL.LJJJI;
            c20099713dw.LJIJ = playerConfigLJJJJL.LJJJ;
            player.setLoadControl(c20099713dw);
            this.c = c20099713dw;
        }
    }
}
