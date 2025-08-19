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
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gtm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351031Gtm implements KryptonVideoPlayer {
    public static final /* synthetic */ int v = 0;
    public final Map<String, String> a;
    public final String b;
    public final String c;
    public final String d;
    public final Context e;
    public final InterfaceC21538919Ay f;
    public final TTVideoEngine g;
    public KryptonVideoPlayer.Listener h;
    public final C19EC i;
    public final String j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Surface f4931m;
    public WebPImage n;
    public volatile boolean o;
    public volatile boolean p;
    public String q;
    public AnimationSequenceDrawable r;
    public final C2351061Gtp s;

    /* renamed from: t, reason: collision with root package name */
    public final C1795730wim f4932t;
    public final C1795740win u;

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getRotation() {
        return 0;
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

    public final void LIZ() {
        WebPImage webPImage;
        if (!this.p && this.o && this.f4931m != null && this.n != null && (webPImage = this.n) != null) {
            this.p = true;
            AnimationSequenceDrawable animationSequenceDrawable = new AnimationSequenceDrawable(new C1890310zBK(webPImage), this.f4931m);
            this.r = animationSequenceDrawable;
            animationSequenceDrawable.s = new InterfaceC2351121Gtv() { // from class: X.1Gtr
                @Override // X.InterfaceC2351121Gtv
                public final void onError() {
                    this.LIZ.p = false;
                }

                @Override // X.InterfaceC2351121Gtv
                public final void onStart() {
                    C2351031Gtm c2351031Gtm = this.LIZ;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm.h;
                    if (listener != null) {
                        listener.onRenderStart(c2351031Gtm);
                    }
                }

                @Override // X.InterfaceC2351121Gtv
                public final void onFinished() {
                    this.LIZ.o = false;
                    this.LIZ.p = false;
                    C2351031Gtm c2351031Gtm = this.LIZ;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm.h;
                    if (listener != null) {
                        listener.onCompletion(c2351031Gtm);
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
            LIZIZ("play_hit_cache", null);
        } else {
            LIZIZ("play_no_cache", null);
        }
        if (this.o) {
            return;
        }
        this.o = true;
        LIZ();
        KryptonVideoPlayer.Listener listener2 = this.h;
        if (listener2 == null) {
            return;
        }
        listener2.onStartPlay(this);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setCurrentTime(double d) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.seekTo((int) (d * 1000), this.u);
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
            this.g.setVideoEngineCallback(this.f4932t);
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

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setSurface(Surface surface) {
        String str = this.j;
        if (Intrinsics.areEqual(str, this.b)) {
            this.g.setSurface(surface);
            return;
        }
        if (!Intrinsics.areEqual(str, this.c) || Intrinsics.areEqual(this.f4931m, surface)) {
            return;
        }
        this.f4931m = surface;
        if (!this.o) {
            return;
        }
        LIZ();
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
            LIZIZ("url_error", null);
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.pl.lyn96", "lovimod", "org/json/JSONException", ProfileManager.VERSION);
                            e.toString();
                            return;
                        }
                    }
                    LIZJ(str, queryParameter, queryParameter2, queryParameter3, queryParameter4);
                    return;
                }
                LIZJ(str, queryParameter, queryParameter2, queryParameter3, queryParameter4);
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

    public final void LIZIZ(String str, String str2) {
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
        InterfaceC21538919Ay interfaceC21538919Ay = this.f;
        if (interfaceC21538919Ay != null) {
            interfaceC21538919Ay.sendEvent(this.d, map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Gtp] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0wim] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0win] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.19EC] */
    public C2351031Gtm(Context playerContext, Map<String, String> map, Map<String, String> map2, InterfaceC21538919Ay interfaceC21538919Ay) {
        String str;
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        this.a = map2;
        this.b = "0";
        this.c = ProfileManager.VERSION;
        this.d = "ad_lynx_canvas_custom_player_event";
        this.e = playerContext;
        this.f = interfaceC21538919Ay;
        int i = 0;
        TTVideoEngine tTVideoEngine = new TTVideoEngine(playerContext, 0);
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setTag("lynx_playable");
        tTVideoEngine.setSubTag("lynx_playable_for_aweme");
        tTVideoEngine.setIntOption(415, 1);
        if (map != null) {
            String str2 = map.get("disable_tt_engine_hardware_decode");
            i = Boolean.parseBoolean(str2 == null ? "false" : str2);
        }
        tTVideoEngine.setIntOption(7, i ^ 1);
        this.g = tTVideoEngine;
        this.i = new VideoEngineInfoListener() { // from class: X.19EC
            @Override // com.ss.ttvideoengine.VideoEngineInfoListener
            public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                if (videoEngineInfos != null && Intrinsics.areEqual("mdlhitcachesize", videoEngineInfos.getKey())) {
                    videoEngineInfos.getUsingMDLPlayTaskKey();
                    videoEngineInfos.getUsingMDLHitCacheSize();
                    this.a.LIZIZ("play_hit_cache", null);
                }
            }
        };
        String str3 = null;
        if (map != null) {
            String str4 = map.get("type");
            str = str4 != null ? str4 : "0";
        } else {
            str = null;
        }
        this.j = str;
        if (map != null) {
            String str5 = map.get("loop");
            str3 = str5 != null ? str5 : "false";
        }
        this.k = StringsKt__StringsJVMKt.equals("true", str3, true);
        this.q = "";
        this.s = new ImageDownloadListener() { // from class: X.1Gtp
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
                    C2351031Gtm c2351031Gtm = this.LIZ;
                    WebPImage webPImageCreate = WebPImage.create(FilesKt__FileReadWriteKt.readBytes(file));
                    c2351031Gtm.n = webPImageCreate;
                    if (webPImageCreate != null) {
                        duration = webPImageCreate.getDuration();
                    } else {
                        duration = 0;
                    }
                    c2351031Gtm.l = duration;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm.h;
                    if (listener != null) {
                        listener.onPrepared(c2351031Gtm);
                    }
                    c2351031Gtm.LIZ();
                }
            }
        };
        this.f4932t = new VideoEngineCallback() { // from class: X.0wim
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i2, int i3) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map3) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i2) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i2, int i3, int i4) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i2, i3, i4);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine2, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine2, int i2) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine2, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine2) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine2) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine2, int i2, long j, long j2, Map map3) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine2, i2, j, j2, map3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i2, Map map3) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i2, map3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i2) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onLoadStateChanged(TTVideoEngine tTVideoEngine2, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine2, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepare(TTVideoEngine tTVideoEngine2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine2) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine2) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i2, int i3) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine2, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine2, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onStreamChanged(TTVideoEngine tTVideoEngine2, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine2, int i2) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine2, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine2) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine2, int i2, int i3) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoStatusException(int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i2) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str6) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str6);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine2) {
                C2351031Gtm c2351031Gtm = this.a;
                String str6 = c2351031Gtm.j;
                if (Intrinsics.areEqual(str6, c2351031Gtm.b)) {
                    C2351031Gtm c2351031Gtm2 = this.a;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm2.h;
                    if (listener != null) {
                        listener.onCompletion(c2351031Gtm2);
                        return;
                    }
                    return;
                }
                Intrinsics.areEqual(str6, this.a.c);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine2) {
                C2351031Gtm c2351031Gtm = this.a;
                String str6 = c2351031Gtm.j;
                if (Intrinsics.areEqual(str6, c2351031Gtm.b)) {
                    C2351031Gtm c2351031Gtm2 = this.a;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm2.h;
                    if (listener != null) {
                        listener.onPrepared(c2351031Gtm2);
                        return;
                    }
                    return;
                }
                Intrinsics.areEqual(str6, this.a.c);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine2) {
                C2351031Gtm c2351031Gtm = this.a;
                String str6 = c2351031Gtm.j;
                if (Intrinsics.areEqual(str6, c2351031Gtm.b)) {
                    C2351031Gtm c2351031Gtm2 = this.a;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm2.h;
                    if (listener != null) {
                        listener.onRenderStart(c2351031Gtm2);
                        return;
                    }
                    return;
                }
                Intrinsics.areEqual(str6, this.a.c);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                String str6;
                C2351031Gtm c2351031Gtm = this.a;
                String str7 = c2351031Gtm.j;
                if (Intrinsics.areEqual(str7, c2351031Gtm.b)) {
                    C2351031Gtm c2351031Gtm2 = this.a;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm2.h;
                    if (listener != null) {
                        listener.onError(c2351031Gtm2, error);
                    }
                    C2351031Gtm c2351031Gtm3 = this.a;
                    if (error != null) {
                        str6 = error.description;
                    } else {
                        str6 = null;
                    }
                    c2351031Gtm3.LIZIZ("play_error", str6);
                    return;
                }
                Intrinsics.areEqual(str7, this.a.c);
            }
        };
        this.u = new SeekCompletionListener() { // from class: X.0win
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
                C2351031Gtm c2351031Gtm = this.a;
                String str6 = c2351031Gtm.j;
                if (Intrinsics.areEqual(str6, c2351031Gtm.b)) {
                    C2351031Gtm c2351031Gtm2 = this.a;
                    KryptonVideoPlayer.Listener listener = c2351031Gtm2.h;
                    if (listener != null) {
                        listener.onSeekComplete(c2351031Gtm2);
                        return;
                    }
                    return;
                }
                Intrinsics.areEqual(str6, this.a.c);
            }
        };
    }

    public final void LIZJ(String str, String str2, String str3, String str4, String str5) throws NumberFormatException {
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
                this.g.setDataSource(new DataSource() { // from class: X.0INQ
                    @Override // com.ss.ttvideoengine.DataSource
                    public final String apiForFetcher(Map<String, String> map, int i2) {
                        if (i2 == 2) {
                            return String.format("https://open.bytedanceapi.com/?%s", strUtf8);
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
