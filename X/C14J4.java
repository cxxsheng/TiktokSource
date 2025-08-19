package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14J4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14J4 implements VideoEngineCallback, InterfaceC2350661GtB, VideoEngineInfoListener {
    public final InterfaceC961070b0Y a;

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ String getEncryptedLocalTime() {
        return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onAVBadInterlaced(Map map) {
        VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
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
    public final /* synthetic */ void onInfoIdChanged(int i) {
        VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // X.InterfaceC2350661GtB
    public final void onSeek() {
        this.a.sendEvent("seek", new HashMap());
    }

    public C14J4(InterfaceC961070b0Y mediaUI) {
        Intrinsics.checkNotNullParameter(mediaUI, "mediaUI");
        this.a = mediaUI;
    }

    @Override // X.InterfaceC2350661GtB
    public final void LIZIZ(boolean z) {
        this.a.sendEvent("fullscreenchange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("fullscreen", Boolean.valueOf(z))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
        LLog.i("MediaVideoEngineCallback", "onCompletion");
        this.a.sendEvent("completion", new HashMap());
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
        LLog.i("MediaVideoEngineCallback", "onPrepare");
        this.a.sendEvent("prepare", new HashMap());
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
        LLog.i("MediaVideoEngineCallback", "onPrepared");
        this.a.sendEvent("canplay", new HashMap());
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
        LLog.i("MediaVideoEngineCallback", "onRenderStart");
        this.a.sendEvent("renderstart", new HashMap());
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferEnd(int i) {
        VideoEngineCallback.CC.$default$onBufferEnd(this, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferEnd ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("bufferend", MapsKt__MapsKt.hashMapOf(TuplesKt.to("code", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
        LLog.i("MediaVideoEngineCallback", "onReadyForDisplay");
        this.a.sendEvent("readyfordisplay", new HashMap());
        this.a.sendEvent("firstframe", new HashMap());
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(int i) {
        VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStatusException ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("videostatusexception", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        int i;
        String str;
        HashMap map;
        VideoEngineCallback.CC.$default$onError(this, error);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError ");
        if (error != null) {
            i = error.code;
        } else {
            i = -1;
        }
        sb.append(i);
        sb.append(' ');
        if (error == null || (str = error.description) == null) {
            str = "";
        }
        sb.append(str);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        if (error != null) {
            map = MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorCode", Integer.valueOf(error.code)), TuplesKt.to("errorMsg", error.description));
        } else {
            map = new HashMap();
        }
        this.a.sendEvent("error", map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        if (videoEngineInfos != null) {
            String key = videoEngineInfos.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "videoEngineInfos.key");
            if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "mdlhitcachesize", false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoEngineInfos ");
                String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
                String str = "";
                if (usingMDLPlayTaskKey == null) {
                    usingMDLPlayTaskKey = "";
                }
                sb.append(usingMDLPlayTaskKey);
                sb.append(' ');
                sb.append(videoEngineInfos.getUsingMDLHitCacheSize());
                LLog.i("MediaVideoEngineInfoListener", StringBuilderCache.release(sb));
                InterfaceC961070b0Y interfaceC961070b0Y = this.a;
                Pair[] pairArr = new Pair[2];
                String usingMDLPlayTaskKey2 = videoEngineInfos.getUsingMDLPlayTaskKey();
                if (usingMDLPlayTaskKey2 == null) {
                    usingMDLPlayTaskKey2 = "";
                }
                pairArr[0] = TuplesKt.to("key", usingMDLPlayTaskKey2);
                pairArr[1] = TuplesKt.to("size", Long.valueOf(videoEngineInfos.getUsingMDLHitCacheSize()));
                interfaceC961070b0Y.sendEvent("cacheinfo", MapsKt__MapsKt.hashMapOf(pairArr));
                InterfaceC961070b0Y interfaceC961070b0Y2 = this.a;
                Pair[] pairArr2 = new Pair[2];
                String usingMDLPlayTaskKey3 = videoEngineInfos.getUsingMDLPlayTaskKey();
                if (usingMDLPlayTaskKey3 != null) {
                    str = usingMDLPlayTaskKey3;
                }
                pairArr2[0] = TuplesKt.to("key", str);
                pairArr2[1] = TuplesKt.to("cacheSize", Long.valueOf(videoEngineInfos.getUsingMDLHitCacheSize()));
                interfaceC961070b0Y2.sendEvent("videoinfos", MapsKt__MapsKt.hashMapOf(pairArr2));
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferingUpdate ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        InterfaceC961070b0Y interfaceC961070b0Y = this.a;
        interfaceC961070b0Y.sendEvent("buffering", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playableDuration", Integer.valueOf(i * interfaceC961070b0Y.getMediaDuration()))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameDraw(int i, Map<Object, Object> map) {
        VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFrameDraw ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("framedraw", MapsKt__MapsKt.hashMapOf(TuplesKt.to("frameCount", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStateChanged ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("loadstatechanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("loadState", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaybackStateChanged ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("playbackstatechanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playbackState", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamChanged ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("streamchanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStreamBitrateChanged ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("videostreambitratechanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bitrate", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onABRPredictBitrate(int i, int i2) {
        VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onABRPredictBitrate ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("abrpredictbitrate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bitrate", Integer.valueOf(i2)), TuplesKt.to("mediaType", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCurrentPlaybackTimeUpdate ");
        sb.append(i);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("currentplaybacktimeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("currentPlaybackTime", Integer.valueOf(i))));
        this.a.sendEvent("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("current", Integer.valueOf(i)), TuplesKt.to("total", Integer.valueOf(this.a.getMediaDuration()))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onSARChanged(int i, int i2) {
        VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSARChanged ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("sarchanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("den", Integer.valueOf(i2)), TuplesKt.to("num", Integer.valueOf(i))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoURLRouteFailed(Error error, String str) {
        String str2;
        int i;
        String str3;
        HashMap map;
        VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoURLRouteFailed ");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        sb.append(str2);
        sb.append(' ');
        if (error != null) {
            i = error.code;
        } else {
            i = -1;
        }
        sb.append(i);
        sb.append(' ');
        if (error == null || (str3 = error.description) == null) {
            str3 = "";
        }
        sb.append(str3);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        if (error != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("errorCode", Integer.valueOf(error.code));
            pairArr[1] = TuplesKt.to("errorMsg", error.description);
            if (str == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("url", str);
            map = MapsKt__MapsKt.hashMapOf(pairArr);
        } else {
            map = new HashMap();
        }
        this.a.sendEvent("videourlroutefailed", map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferStart(int i, int i2, int i3) {
        VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferStart ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        sb.append(' ');
        sb.append(i3);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("bufferstart", MapsKt__MapsKt.hashMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i)), TuplesKt.to("afterFirstFrame", Integer.valueOf(i2)), TuplesKt.to("action", Integer.valueOf(i3))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("videosizechanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("width", Integer.valueOf(i)), TuplesKt.to("height", Integer.valueOf(i2))));
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map) {
        VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFrameAboutToBeRendered ");
        sb.append(i);
        sb.append(' ');
        sb.append(j);
        sb.append(' ');
        sb.append(j2);
        LLog.i("MediaVideoEngineCallback", StringBuilderCache.release(sb));
        this.a.sendEvent("frameabouttoberendered", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("pts", Long.valueOf(j)), TuplesKt.to("wallClockTime", Long.valueOf(j2))));
    }
}
