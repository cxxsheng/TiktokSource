package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.canvas.webp.AnimationSequenceDrawable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.animated.webp.WebPImage;
import com.lynx.canvas.KryptonVideoPlayer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gtl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351021Gtl implements KryptonVideoPlayer, VideoEngineCallback, SeekCompletionListener {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4929t = 0;
    public final Map<String, String> a;
    public final String b;
    public final String c;
    public final String d;
    public final Context e;
    public final InterfaceC21418618lB f;
    public final TTVideoEngine g;
    public KryptonVideoPlayer.Listener h;
    public final C0IN8 i;
    public final String j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Surface f4930m;
    public WebPImage n;
    public volatile boolean o;
    public volatile boolean p;
    public String q;
    public AnimationSequenceDrawable r;
    public final C2351051Gto s;

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ String getEncryptedLocalTime() {
        return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getRotation() {
        return 0;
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
    public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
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

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getDuration() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            return this.g.getDuration();
        }
        if (Intrinsics.areEqual(str, this.c)) {
            return this.l;
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final boolean getLooping() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            return this.g.isLooping();
        }
        if (Intrinsics.areEqual(str, this.c)) {
            return this.k;
        }
        return false;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void prepare() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.prepare();
        } else {
            Intrinsics.areEqual(str, this.c);
        }
    }

    public final void LIZIZ() {
        WebPImage webPImage;
        if (!this.p && this.o && this.f4930m != null && this.n != null && (webPImage = this.n) != null) {
            this.p = true;
            AnimationSequenceDrawable animationSequenceDrawable = new AnimationSequenceDrawable(new C1890310zBK(webPImage), this.f4930m);
            this.r = animationSequenceDrawable;
            animationSequenceDrawable.s = new InterfaceC2351121Gtv() { // from class: X.1Gtq
                @Override // X.InterfaceC2351121Gtv
                public final void onError() {
                    this.LIZ.p = false;
                }

                @Override // X.InterfaceC2351121Gtv
                public final void onStart() {
                    C2351021Gtl c2351021Gtl = this.LIZ;
                    KryptonVideoPlayer.Listener listener = c2351021Gtl.h;
                    if (listener != null) {
                        listener.onRenderStart(c2351021Gtl);
                    }
                }

                @Override // X.InterfaceC2351121Gtv
                public final void onFinished() {
                    this.LIZ.o = false;
                    this.LIZ.p = false;
                    C2351021Gtl c2351021Gtl = this.LIZ;
                    KryptonVideoPlayer.Listener listener = c2351021Gtl.h;
                    if (listener != null) {
                        listener.onCompletion(c2351021Gtl);
                    }
                }
            };
            if (this.k) {
                animationSequenceDrawable.f8110m = 2;
            } else {
                animationSequenceDrawable.f8110m = 1;
            }
            animationSequenceDrawable.start();
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final double getCurrentTime() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            return this.g.getCurrentPlaybackTime() * 0.001d;
        }
        if (Intrinsics.areEqual(str, this.c)) {
            return 1.0d;
        }
        return 0.0d;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getVideoHeight() {
        WebPImage webPImage;
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            return this.g.getVideoHeight();
        }
        if (Intrinsics.areEqual(str, this.c) && (webPImage = this.n) != null) {
            return webPImage.getHeight();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getVideoWidth() {
        WebPImage webPImage;
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            return this.g.getVideoWidth();
        }
        if (Intrinsics.areEqual(str, this.c) && (webPImage = this.n) != null) {
            return webPImage.getWidth();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final boolean isPlaying() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            if (this.g.isShouldPlay()) {
                return true;
            }
            if (!this.g.isStarted() || this.g.getPlaybackState() != 1) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(str, this.c)) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void pause() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.pause();
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onPaused(this);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, this.c)) {
            return;
        }
        this.o = false;
        this.p = false;
        AnimationSequenceDrawable animationSequenceDrawable = this.r;
        if (animationSequenceDrawable == null) {
            return;
        }
        animationSequenceDrawable.stop();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void release() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.release();
            return;
        }
        if (!Intrinsics.areEqual(str, this.c)) {
            return;
        }
        this.n = null;
        this.l = 0;
        this.p = false;
        AnimationSequenceDrawable animationSequenceDrawable = this.r;
        if (animationSequenceDrawable != null) {
            animationSequenceDrawable.stop();
        }
        AnimationSequenceDrawable animationSequenceDrawable2 = this.r;
        if (animationSequenceDrawable2 == null) {
            return;
        }
        animationSequenceDrawable2.LIZ();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void play() {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.play();
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onStartPlay(this);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, this.c)) {
            return;
        }
        if (Lighten.LIZ().LJIIIIZZ(Uri.parse(this.q))) {
            LIZLLL("play_hit_cache", null);
        } else {
            LIZLLL("play_no_cache", null);
        }
        if (this.o) {
            return;
        }
        this.o = true;
        LIZIZ();
        KryptonVideoPlayer.Listener listener2 = this.h;
        if (listener2 == null) {
            return;
        }
        listener2.onStartPlay(this);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onCompletion(this);
                return;
            }
            return;
        }
        Intrinsics.areEqual(str, this.c);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onPrepared(this);
                return;
            }
            return;
        }
        Intrinsics.areEqual(str, this.c);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onRenderStart(this);
                return;
            }
            return;
        }
        Intrinsics.areEqual(str, this.c);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setCurrentTime(double d) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.seekTo((int) (d * 1000), this);
        } else {
            Intrinsics.areEqual(str, this.c);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setListener(KryptonVideoPlayer.Listener listener) {
        this.h = listener;
        if (listener == null) {
            this.g.setVideoEngineCallback(null);
        } else {
            this.g.setVideoEngineCallback(this);
            this.g.setVideoEngineInfoListener(this.i);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setLooping(boolean z) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.setLooping(z);
        } else {
            if (!Intrinsics.areEqual(str, this.c)) {
                return;
            }
            this.k = z;
        }
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public final void onCompletion(boolean z) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onCompletion(this);
                return;
            }
            return;
        }
        Intrinsics.areEqual(str, this.c);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        String str;
        String str2 = this.j;
        if (Intrinsics.areEqual(str2, this.b)) {
            KryptonVideoPlayer.Listener listener = this.h;
            if (listener != null) {
                listener.onError(this, error);
            }
            if (error != null) {
                str = error.description;
            } else {
                str = null;
            }
            LIZLLL("play_error", str);
            return;
        }
        Intrinsics.areEqual(str2, this.c);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setSurface(Surface surface) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.setSurface(surface);
            return;
        }
        if (!Intrinsics.areEqual(str, this.c) || Intrinsics.areEqual(this.f4930m, surface)) {
            return;
        }
        this.f4930m = surface;
        if (!this.o) {
            return;
        }
        LIZIZ();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setVolume(double d) {
        float f;
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            float maxVolume = this.g.getMaxVolume();
            if (d > 1.0d) {
                f = 1.0f;
            } else if (d < 0.0d) {
                f = 0.0f;
            } else {
                f = (float) d;
            }
            float f2 = f * maxVolume;
            this.g.setVolume(f2, f2);
            return;
        }
        Intrinsics.areEqual(str, this.c);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setDataSource(String str) throws NumberFormatException {
        boolean z;
        String str2;
        boolean z2;
        String str3;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        JSONObject jSONObject = null;
        if (z) {
            LIZLLL("url_error", null);
            return;
        }
        this.q = str;
        Uri uri = Uri.parse(str);
        String str4 = this.j;
        if (Intrinsics.areEqual(str4, this.b)) {
            String queryParameter = uri.getQueryParameter("playable_key");
            String queryParameter2 = uri.getQueryParameter("playable_vid");
            String queryParameter3 = uri.getQueryParameter("playable_play_auth_token");
            String queryParameter4 = uri.getQueryParameter("playable_resolution");
            String queryParameter5 = uri.getQueryParameter("use_video_model");
            if (queryParameter4 == null || queryParameter4.length() == 0) {
                queryParameter4 = "4";
            }
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (Intrinsics.areEqual(queryParameter5, ProfileManager.VERSION)) {
                    Map<String, String> map = this.a;
                    if (map != null && map.containsKey(queryParameter2)) {
                        str3 = map.get(queryParameter2);
                    } else {
                        str3 = null;
                    }
                    String str5 = str3;
                    if (str5 != null && str5.length() != 0) {
                        String str6 = str3;
                        try {
                            VideoModel videoModel = new VideoModel();
                            if (str6 != null) {
                                jSONObject = new JSONObject(str6);
                            }
                            videoModel.initWithJson(jSONObject);
                            this.g.setIntOption(BalanceExecutionNormalLow.ID, 1);
                            this.g.setVideoModel(videoModel);
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.can1.pl.LynxCanvasTTPlayer", "lovimod", "org/json/JSONException", ProfileManager.VERSION);
                            e.toString();
                            return;
                        }
                    }
                    LJFF(str, queryParameter, queryParameter2, queryParameter3, queryParameter4);
                    return;
                }
                LJFF(str, queryParameter, queryParameter2, queryParameter3, queryParameter4);
                return;
            }
            this.g.setIntOption(BalanceExecutionNormalLow.ID, 1);
            this.g.setDirectUrlUseDataLoader(str, queryParameter);
            return;
        }
        if (Intrinsics.areEqual(str4, this.c) && (str2 = this.q) != null && str2.length() != 0) {
            this.n = null;
            this.l = 0;
            this.p = false;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str2);
            lightenImageRequestBuilderLoad.with(this.e);
            lightenImageRequestBuilderLoad.download(this.s);
        }
    }

    public final void LIZLLL(String str, String str2) {
        HashMap map = new HashMap();
        String str3 = this.j;
        if (Intrinsics.areEqual(str3, this.b)) {
            map.put("type", UGCMonitor.TYPE_VIDEO);
        } else if (Intrinsics.areEqual(str3, this.c)) {
            map.put("type", LiveAudienceAvatarConfig.V2);
        }
        if (str2 != null) {
            map.put("msg", str2);
        }
        map.put("resource_url", this.q);
        map.put("event_name", str);
        InterfaceC21418618lB interfaceC21418618lB = this.f;
        if (interfaceC21418618lB != null) {
            interfaceC21418618lB.sendEvent(this.d, map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1Gto] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0IN8] */
    public C2351021Gtl(Context playerContext, Map<String, String> map, Map<String, String> map2, InterfaceC21418618lB interfaceC21418618lB) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        this.a = map2;
        this.b = "0";
        this.c = ProfileManager.VERSION;
        this.d = "ad_lynx_canvas_custom_player_event";
        this.e = playerContext;
        this.f = interfaceC21418618lB;
        int i = 0;
        i = 0;
        TTVideoEngine tTVideoEngine = new TTVideoEngine(playerContext, 0);
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setTag("lynx_playable");
        tTVideoEngine.setSubTag("lynx_playable_for_aweme");
        tTVideoEngine.setIntOption(415, 1);
        if (map != null && (str2 = (String) MapsKt__MapsKt.getValue(map, "disable_tt_engine_hardware_decode")) != null) {
            i = Boolean.parseBoolean(str2);
        }
        tTVideoEngine.setIntOption(7, i ^ 1);
        this.g = tTVideoEngine;
        this.i = new VideoEngineInfoListener() { // from class: X.0IN8
            @Override // com.ss.ttvideoengine.VideoEngineInfoListener
            public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                if (videoEngineInfos != null && Intrinsics.areEqual("mdlhitcachesize", videoEngineInfos.getKey())) {
                    videoEngineInfos.getUsingMDLPlayTaskKey();
                    videoEngineInfos.getUsingMDLHitCacheSize();
                }
            }
        };
        if (map != null) {
            str = (String) MapsKt__MapsKt.getValue(map, "type");
        } else {
            str = null;
        }
        this.j = str;
        this.k = StringsKt__StringsJVMKt.equals("true", map != null ? (String) MapsKt__MapsKt.getValue(map, "loop") : null, true);
        this.q = "";
        this.s = new ImageDownloadListener() { // from class: X.1Gto
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
                int duration;
                if (file != null) {
                    C2351021Gtl c2351021Gtl = this.LIZ;
                    WebPImage webPImageCreate = WebPImage.create(FilesKt__FileReadWriteKt.readBytes(file));
                    c2351021Gtl.n = webPImageCreate;
                    if (webPImageCreate != null) {
                        duration = webPImageCreate.getDuration();
                    } else {
                        duration = 0;
                    }
                    c2351021Gtl.l = duration;
                    KryptonVideoPlayer.Listener listener = c2351021Gtl.h;
                    if (listener != null) {
                        listener.onPrepared(c2351021Gtl);
                    }
                    c2351021Gtl.LIZIZ();
                }
            }
        };
    }

    public final void LJFF(String str, String str2, String str3, String str4, String str5) throws NumberFormatException {
        boolean z;
        Resolution resolution;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && str4 != null && str4.length() != 0) {
            if (str4.length() != 0) {
                int i = Integer.parseInt(str5);
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4 || i != 5) {
                                resolution = Resolution.SuperHigh;
                            } else {
                                resolution = Resolution.ExtremelyHigh;
                            }
                        } else {
                            resolution = Resolution.H_High;
                        }
                    } else {
                        resolution = Resolution.High;
                    }
                } else {
                    resolution = Resolution.Standard;
                }
                this.g.configResolution(resolution);
                final String strUtf8 = null;
                this.g.setPlayAPIVersion(2, null);
                this.g.setIntOption(BalanceExecutionNormalLow.ID, 1);
                this.g.setVideoID(str3);
                ByteString byteStringDecodeBase64 = ByteString.Companion.decodeBase64(str4);
                if (byteStringDecodeBase64 != null) {
                    strUtf8 = byteStringDecodeBase64.utf8();
                }
                this.g.setDataSource(new DataSource() { // from class: X.0INR
                    @Override // com.ss.ttvideoengine.DataSource
                    public final String apiForFetcher(Map map, int i2) {
                        String str6 = strUtf8;
                        if (i2 == 2) {
                            return String.format("https://open.bytedanceapi.com/?%s", str6);
                        }
                        return "";
                    }
                });
                return;
            }
            return;
        }
        this.g.setIntOption(BalanceExecutionNormalLow.ID, 1);
        this.g.setDirectUrlUseDataLoader(str, str2);
    }
}
