package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795680wih extends C20049813Qf {
    public C1758480vkh c;
    public float d;

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIIIZZ() {
        HashMap map = new HashMap();
        map.put("play_speed", String.valueOf(this.d));
        return map;
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIJ() {
        HashMap map = new HashMap();
        map.put("start_speed", String.valueOf(this.d));
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.d.LJFF(new InterfaceC791210Uu4() { // from class: X.0vnD
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    Float f = (Float) obj;
                    C1758480vkh c1758480vkh = this.a.c;
                    Intrinsics.checkNotNull(f);
                    float fFloatValue = f.floatValue();
                    if (c1758480vkh.LIZIZ != fFloatValue) {
                        c1758480vkh.LIZ();
                        c1758480vkh.LIZIZ = fFloatValue;
                        c1758480vkh.LIZIZ();
                    }
                    this.a.d = f.floatValue();
                }
            });
        }
        C13XJ player2 = this.b.getPlayer();
        if (player2 != null) {
            player2.LIZ(new VideoEngineCallback() { // from class: X.0wig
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
                public final void onBufferEnd(int i) {
                    C1758480vkh c1758480vkh = this.a.c;
                    c1758480vkh.LIZLLL = false;
                    c1758480vkh.LIZIZ();
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                    C1758480vkh c1758480vkh = this.a.c;
                    c1758480vkh.LIZJ = true;
                    c1758480vkh.LIZIZ();
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                    if (i == 1) {
                        C1758480vkh c1758480vkh = this.a.c;
                        c1758480vkh.LJ = true;
                        c1758480vkh.LIZIZ();
                    } else {
                        C1758480vkh c1758480vkh2 = this.a.c;
                        c1758480vkh2.LJ = false;
                        c1758480vkh2.LIZ();
                    }
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onBufferStart(int i, int i2, int i3) {
                    C1758480vkh c1758480vkh = this.a.c;
                    c1758480vkh.LIZLLL = true;
                    c1758480vkh.LIZ();
                }
            });
        }
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIL() {
        HashMap map = new HashMap();
        HashMap<Float, Long> map2 = this.c.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Float, Long> entry : map2.entrySet()) {
            if (entry.getKey().floatValue() != 1.0f) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        long jLongValue = 0;
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iFloatValue = (int) (((Number) entry2.getKey()).floatValue() * 100);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("speed_mode_");
            sb.append(iFloatValue);
            map.put(StringBuilderCache.release(sb), String.valueOf(((Number) entry2.getValue()).longValue()));
            jLongValue += ((Number) entry2.getValue()).longValue();
        }
        map.put("speed_mode_duration", String.valueOf(jLongValue));
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.c = new C1758480vkh();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1795680wih(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
        this.c = new C1758480vkh();
        this.d = 1.0f;
    }
}
