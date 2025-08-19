package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20047813Pl extends C20049813Qf {
    public final LinkedHashMap<String, String> c;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final boolean isEnable() {
        return !PlayerSettingCenter.isEnableOddOptpt2().booleanValue();
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.LIZ(new VideoEngineCallback() { // from class: X.13Xk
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
                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                    C20047813Pl c20047813Pl = this.a;
                    LinkedHashMap<String, String> linkedHashMap = c20047813Pl.c;
                    C20068613Xl c20068613Xl = C20068613Xl.e;
                    linkedHashMap.put(c20068613Xl.d, String.valueOf(c20047813Pl.b.execCommand(c20068613Xl)));
                    C20047813Pl c20047813Pl2 = this.a;
                    LinkedHashMap<String, String> linkedHashMap2 = c20047813Pl2.c;
                    C20068813Xn c20068813Xn = C20068813Xn.e;
                    linkedHashMap2.put(c20068813Xn.d, String.valueOf(c20047813Pl2.b.execCommand(c20068813Xn)));
                    C20047813Pl c20047813Pl3 = this.a;
                    LinkedHashMap<String, String> linkedHashMap3 = c20047813Pl3.c;
                    C20068913Xo c20068913Xo = C20068913Xo.e;
                    linkedHashMap3.put(c20068913Xo.d, String.valueOf(c20047813Pl3.b.execCommand(c20068913Xo)));
                    C20047813Pl c20047813Pl4 = this.a;
                    c20047813Pl4.c.put(C20068713Xm.e.d, String.valueOf(c20047813Pl4.b.execCommand(C20069413Xt.e)));
                    this.a.c.put("HDR_10bit", "UN_SUPPORT");
                    this.a.c.put("Display_p3", "UN_SUPPORT");
                    this.a.c.put("vq_enhance", "UN_SUPPORT");
                }
            });
        }
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJJJJLL() {
        float fFloatValue;
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            this.c.put("is_super_resolution", String.valueOf(C13YW.LIZIZ(Boolean.valueOf(player.isplaybackUsedSR()))));
            if (player.isplaybackUsedSR()) {
                InterfaceC20049613Qd interfaceC20049613Qd = this.b;
                C20047713Pk c20047713Pk = C20047713Pk.e;
                Float f = (Float) interfaceC20049613Qd.execCommand(c20047713Pk);
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                LinkedHashMap<String, String> linkedHashMap = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(player.getVideoWidth() * fFloatValue);
                sb.append('X');
                sb.append(player.getVideoHeight() * fFloatValue);
                linkedHashMap.put("super_resolution_size", StringBuilderCache.release(sb));
                this.c.put(c20047713Pk.d, String.valueOf(fFloatValue));
            } else {
                this.c.put("super_resolution_size", "");
                this.c.put(C20047713Pk.e.d, "");
            }
        }
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20047813Pl(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
        this.c = new LinkedHashMap<>();
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.c.clear();
    }
}
