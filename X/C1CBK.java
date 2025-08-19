package X;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.minigame.merge.miniapp.video.view.CoreVideoView;
import com.minigame.merge.miniapp.video.view.widget.VideoTextureView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CBK, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CBK extends AbstractC2230091CAa implements VideoEngineListener, InterfaceC1234320i7H, C1CBC, BDPAudioFocusRequest.OnAudioFocusChangedListener, VideoInfoListener {
    public VideoModel A;
    public boolean B;
    public String C;
    public final C484670Iso D;
    public final BDPAudioFocusRequest E;
    public final C1CBM F;
    public final MediaService G;
    public boolean c;
    public boolean d;
    public TTVideoEngine h;
    public CoreVideoView i;
    public Surface j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4623m;
    public Events$OnVideoLogicEvent.Action p;
    public ArrayList<Runnable> w;
    public boolean x;
    public final HandlerC1234310i7G y;
    public VideoModelWrap z;
    public final PlaybackParams e = new PlaybackParams();
    public boolean f = false;
    public boolean g = false;
    public int n = -1;
    public int o = -1;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4624t = false;
    public int u = 0;
    public int v = 0;

    public void LJIIJJI(int i, int i2) {
    }

    public void LJIIL(String str, String str2) {
    }

    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    public void LJIIIZ() {
        C1CBD.LIZ("onBufferEnd");
    }

    public void LJIIJ() {
        C1CBD.LIZ("onBufferStart");
    }

    public final void LIZLLL() {
        ArrayList<Runnable> arrayList = this.w;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.w.clear();
        }
    }

    public final boolean LJII() {
        TTVideoEngine tTVideoEngine = this.h;
        if (tTVideoEngine == null || !tTVideoEngine.isStarted() || this.h.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ() {
        TTVideoEngine tTVideoEngine = this.h;
        if (tTVideoEngine == null || !tTVideoEngine.isStarted() || this.h.getPlaybackState() == 0 || this.h.getPlaybackState() == 3) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        TTVideoEngine tTVideoEngine = this.h;
        if (tTVideoEngine != null) {
            try {
                this.f = false;
                tTVideoEngine.play();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.ba.ttb", "dopl", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "TTBaseVideoController", e.getStackTrace());
            }
        }
    }

    public void LJIILL() {
        C1CBD.LIZ("releaseMedia");
        TTVideoEngine tTVideoEngine = this.h;
        if (tTVideoEngine != null) {
            tTVideoEngine.releaseAsync();
            this.h = null;
        }
        this.G.abandonAudioFocus(this.E);
        LIZLLL();
        HandlerC1234310i7G handlerC1234310i7G = this.y;
        if (handlerC1234310i7G != null) {
            QmiHandler.removeMessages2(handlerC1234310i7G, 101);
        }
        this.k = false;
        this.n = -1;
        this.o = -1;
        this.z = null;
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel videoModel) {
        this.A = videoModel;
        return false;
    }

    public void LJIJI(Events$OnVideoLogicEvent.Action action) {
        LJIJJ(true, new Events$OnVideoLogicEvent(action));
    }

    public void onPrepared(TTVideoEngine tTVideoEngine) {
        C1CBD.LIZ("onPrepared");
        this.k = false;
    }

    public void LJI(Events$OnVideoLogicEvent.Action action) {
        if (this.i != null) {
            this.b.onEvent(new Events$OnVideoLogicEvent(action));
            CoreVideoView coreVideoView = this.i;
            if (coreVideoView.e) {
                coreVideoView.e = false;
                InterfaceC2230391CBe interfaceC2230391CBe = coreVideoView.c;
                if (interfaceC2230391CBe != null) {
                    interfaceC2230391CBe.onFullScreen(false, 1);
                }
            }
        }
    }

    public final void LJIJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setKeepScreenOn");
        sb.append(z);
        C1CBD.LIZ(StringBuilderCache.release(sb));
        CoreVideoView coreVideoView = this.i;
        if (coreVideoView != null) {
            coreVideoView.LIZ(z);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BDPAudioFocusRequest.OnAudioFocusChangedListener
    public final void onAudioFocusChanged(BDPAudioFocusRequest.FocusType focusType) {
        if ((focusType == BDPAudioFocusRequest.FocusType.LOSS_TRANSIENT || focusType == BDPAudioFocusRequest.FocusType.LOSS) && LJII()) {
            C1CBD.LIZ("onAudioFocusChange");
            if (this.h != null) {
                LJIILIIL(Events$OnVideoLogicEvent.Action.PAUSE_BY_LOSS_AUDIO_FOCUS);
            }
        }
    }

    public void onError(Error error) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError");
        if (error != null) {
            i = error.code;
        } else {
            i = 0;
        }
        sb.append(i);
        C1CBD.LIZ(StringBuilderCache.release(sb));
        LJIJ(false);
    }

    public final void LJIILIIL(Events$OnVideoLogicEvent.Action action) {
        this.b.onEvent(new Events$OnVideoLogicEvent(action));
        C1CBD.LIZ("pauseVideo");
        LIZLLL();
        TTVideoEngine tTVideoEngine = this.h;
        if (tTVideoEngine != null && tTVideoEngine.isStarted()) {
            this.h.pause();
        }
        this.f = true;
    }

    public void onCompletion(TTVideoEngine tTVideoEngine) {
        C1CBD.LIZ("onCompletion");
        if (this.f4624t) {
            if (this.d) {
                this.d = false;
                return;
            }
            this.l = 0;
            VideoModelWrap videoModelWrap = this.z;
            if (videoModelWrap == null) {
                return;
            }
            videoModelWrap.needSkipPosterOnceForLoop = true;
            LJIILJJIL(videoModelWrap, true);
            return;
        }
        this.k = true;
    }

    public void onPrepare(TTVideoEngine tTVideoEngine) {
        C1CBD.LIZ("onPrepare");
        this.B = false;
        this.k = false;
        if (this.c) {
            VideoModelWrap videoModelWrap = this.z;
            if (videoModelWrap != null && !TextUtils.isEmpty(videoModelWrap.poster)) {
                LJIILIIL(Events$OnVideoLogicEvent.Action.PAUSE_BY_POSTER_RENDERED);
                return;
            }
            TTVideoEngine tTVideoEngine2 = this.h;
            if (tTVideoEngine2 == null) {
                return;
            }
            tTVideoEngine2.setIsMute(true);
        }
    }

    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        C1CBD.LIZ("onRenderStart");
        this.B = true;
        int i = this.o;
        if (i != -1) {
            LJIILLIIL(i, null, this.p);
            this.o = -1;
        }
        this.k = false;
        if (this.c) {
            LJIILIIL(Events$OnVideoLogicEvent.Action.PAUSE_BY_RENDER_START_CALLBACK);
        }
        CoreVideoView coreVideoView = this.i;
        if (coreVideoView != null) {
            coreVideoView.setBlackForegroundOverlayVisibility(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CBM] */
    public C1CBK(C484670Iso c484670Iso) {
        HandlerC1234310i7G handlerC1234310i7G = new HandlerC1234310i7G(this);
        QmiHandler.setName2(handlerC1234310i7G, "TTBaseVideoController_<init>_mHandler");
        this.y = handlerC1234310i7G;
        this.B = false;
        this.E = new BDPAudioFocusRequest(BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT, BDPAudioFocusRequest.Usage.USAGE_MEDIA, BDPAudioFocusRequest.ShareMode.SHARE, this);
        this.F = new SeekCompletionListener() { // from class: X.1CBM
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
                C1CBK c1cbk = this.a;
                c1cbk.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeekCompletion");
                sb.append(z);
                C1CBD.LIZ(StringBuilderCache.release(sb));
                if (c1cbk.LJIIIIZZ()) {
                    c1cbk.y.sendMessageDelayed(c1cbk.y.obtainMessage(101), 250L);
                }
            }
        };
        this.D = c484670Iso;
        this.G = (MediaService) c484670Iso.getService(MediaService.class);
    }

    @Override // X.InterfaceC1234320i7H
    public final void handleMsg(Message message) {
        if (message.what == 101) {
            TTVideoEngine tTVideoEngine = this.h;
            if (tTVideoEngine != null) {
                int currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
                int duration = this.h.getDuration();
                this.l = currentPlaybackTime;
                this.f4623m = duration;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Duration: ");
                sb.append(duration);
                sb.append(" current: ");
                sb.append(currentPlaybackTime);
                C1CBD.LIZ(StringBuilderCache.release(sb));
                if (duration > 0) {
                    LJIIJJI(currentPlaybackTime, duration);
                }
            }
            if (LJII()) {
                this.y.sendMessageDelayed(this.y.obtainMessage(101), 250L);
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStatusException");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        HostAppInfoUtil.getHostApplication();
        C1CBD.LIZ(strRelease);
        if (i != 3 && i != 4 && i != 20 && i != 30) {
            if (i != 40) {
                if (i != 1000) {
                    if (i != 1002) {
                        return;
                    }
                }
            }
            ((BasicUiService) this.D.getService(BasicUiService.class)).showToast(ResUtils.getString(R.string.__res_0x7f115b3e));
            LJIILL();
            return;
        }
        ((BasicUiService) this.D.getService(BasicUiService.class)).showToast(ResUtils.getString(R.string.__res_0x7f115b3f));
        LJIILL();
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        tTVideoEngine.getLoadState();
        if (i != 1) {
            if (i == 2) {
                LJIIJ();
                return;
            }
            return;
        }
        LJIIIZ();
    }

    public void LJFF(int i, Events$OnVideoLogicEvent.Action action) {
        if (this.i != null) {
            this.b.onEvent(new Events$OnVideoLogicEvent(action));
            CoreVideoView coreVideoView = this.i;
            if (i == 0) {
                if (!coreVideoView.e) {
                    coreVideoView.e = true;
                    InterfaceC2230391CBe interfaceC2230391CBe = coreVideoView.c;
                    if (interfaceC2230391CBe != null) {
                        interfaceC2230391CBe.onFullScreen(true, 1);
                        return;
                    }
                    return;
                }
                return;
            }
            if (coreVideoView.e) {
                return;
            }
            coreVideoView.e = true;
            InterfaceC2230391CBe interfaceC2230391CBe2 = coreVideoView.c;
            if (interfaceC2230391CBe2 == null) {
                return;
            }
            interfaceC2230391CBe2.onFullScreen(true, 0);
        }
    }

    public final void LJIIZILJ(final boolean z, Events$OnVideoLogicEvent.Action action) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsMute ");
        sb.append(z);
        C1CBD.LIZ(StringBuilderCache.release(sb));
        this.s = z;
        if (this.h != null) {
            this.b.onEvent(new Events$OnVideoLogicEvent(action));
            this.b.onEvent(new C1CBU(z) { // from class: X.1CBR
                public final boolean LIZIZ;

                {
                    super("onVideoMute");
                    this.LIZIZ = z;
                }

                @Override // X.C1CBU
                public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    jsonObject.put("isMuted", this.LIZIZ);
                    return jsonObject;
                }
            });
            if (!this.c) {
                this.h.setIsMute(this.s);
            }
        }
    }

    public final void LJIJJ(boolean z, Events$OnVideoLogicEvent events$OnVideoLogicEvent) {
        int i;
        this.b.onEvent(events$OnVideoLogicEvent);
        if (z) {
            this.c = false;
        }
        LJIIZILJ(this.s, Events$OnVideoLogicEvent.Action.SET_MUTE_BY_RECOVER_AFTER_PREPARE_COVER);
        C1CBD.LIZ("startVideo");
        TTVideoEngine tTVideoEngine = this.h;
        if (tTVideoEngine != null && (i = this.n) > 0) {
            tTVideoEngine.setStartTime(i);
        }
        this.k = false;
        if (!this.q) {
            CoreVideoView coreVideoView = this.i;
            if (coreVideoView != null) {
                coreVideoView.setSurfaceViewVisible(8);
                this.i.setSurfaceViewVisible(0);
            }
            Runnable runnable = new Runnable() { // from class: X.1CBQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            };
            if (this.q) {
                runnable.run();
            } else {
                if (this.w == null) {
                    this.w = new ArrayList<>();
                }
                this.w.add(runnable);
            }
        } else {
            TTVideoEngine tTVideoEngine2 = this.h;
            if (tTVideoEngine2 != null) {
                Surface surface = this.j;
                if (surface != null) {
                    tTVideoEngine2.setSurface(surface);
                }
                LJ();
            }
        }
        this.n = -1;
        this.d = false;
    }

    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaybackStateChanged playbackState:");
        sb.append(i);
        C1CBD.LIZ(StringBuilderCache.release(sb));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                } else {
                    this.k = false;
                }
            } else {
                if (HostAppInfoUtil.getHostApplication() != null) {
                    this.G.acquireAudioFocus(this.E);
                }
                HandlerC1234310i7G handlerC1234310i7G = this.y;
                if (handlerC1234310i7G != null && !QmiHandler.hasMessages2(handlerC1234310i7G, 101)) {
                    this.y.sendEmptyMessage(101);
                }
                LJIJ(true);
                this.k = false;
                return;
            }
        }
        this.G.abandonAudioFocus(this.E);
        HandlerC1234310i7G handlerC1234310i7G2 = this.y;
        if (handlerC1234310i7G2 != null) {
            QmiHandler.removeMessages2(handlerC1234310i7G2, 101);
        }
        LIZLLL();
        LJIJ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(final com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CBK.LJIILJJIL(com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap, boolean):void");
    }

    public final void LJIILLIIL(int i, Boolean bool, Events$OnVideoLogicEvent.Action action) {
        boolean zBooleanValue;
        TTVideoEngine tTVideoEngine;
        this.b.onEvent(new Events$OnVideoLogicEvent(action));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo ");
        sb.append(i);
        C1CBD.LIZ(StringBuilderCache.release(sb));
        TTVideoEngine tTVideoEngine2 = this.h;
        if (tTVideoEngine2 == null) {
            return;
        }
        int duration = tTVideoEngine2.getDuration();
        if (duration > 0) {
            if (i >= duration) {
                this.d = !LJII();
            }
            if (bool == null) {
                zBooleanValue = false;
                if (!LJII() && ((tTVideoEngine = this.h) == null || tTVideoEngine.getPlaybackState() != 0 || !this.k)) {
                    zBooleanValue = true;
                }
            } else {
                zBooleanValue = bool.booleanValue();
            }
            if (!LJIIIIZZ()) {
                Events$OnVideoLogicEvent events$OnVideoLogicEvent = new Events$OnVideoLogicEvent(Events$OnVideoLogicEvent.Action.START_BY_SEEK_COMPLETE);
                Bundle bundle = new Bundle();
                bundle.putBoolean("needPauseAfterSeek", zBooleanValue);
                events$OnVideoLogicEvent.LIZLLL = bundle;
                LJIJJ(true, events$OnVideoLogicEvent);
                if (zBooleanValue) {
                    LJIILIIL(Events$OnVideoLogicEvent.Action.PAUSE_BY_SEEK_COMPLETE);
                }
            }
        }
        HandlerC1234310i7G handlerC1234310i7G = this.y;
        if (handlerC1234310i7G != null) {
            QmiHandler.removeMessages2(handlerC1234310i7G, 101);
        }
        if (this.B) {
            final long j = i;
            this.b.onEvent(new C1CBU(j) { // from class: X.1BtW
                public final long LIZIZ;

                {
                    super("onVideoSeek");
                    this.LIZIZ = j;
                }

                @Override // X.C1CBU
                public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    jsonObject.put("position", this.LIZIZ);
                    return jsonObject;
                }
            });
            this.h.seekTo(i, this.F);
        } else {
            this.p = action;
            this.o = i;
        }
    }

    public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        VideoRef videoRef;
        List<VideoInfo> list;
        VideoInfo videoInfo;
        int i3;
        int i4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged called :");
        sb.append(i);
        sb.append(" ");
        sb.append(i2);
        C1CBD.LIZ(StringBuilderCache.release(sb));
        if (i > 0 && i2 > 0) {
            VideoModel videoModel = this.A;
            if (videoModel != null && videoModel.getVideoRef() != null && (list = (videoRef = this.A.getVideoRef()).mVideoList) != null && list.size() > 0 && (i3 = (videoInfo = videoRef.mVideoList.get(0)).mVWidth) > 0 && (i4 = videoInfo.mVHeight) > 0) {
                double d = i;
                double d2 = i2;
                double d3 = (i3 * 1.0d) / i4;
                if ((d * 1.0d) / d2 > d3) {
                    i2 = (int) (d / d3);
                } else {
                    i = (int) (d2 * d3);
                }
            }
            this.u = i;
            this.v = i2;
            VideoTextureView videoTextureView = this.i.a;
            videoTextureView.getClass();
            AppBrandLogger.d("TextureVideoView", "setVideoSize actualViewWidth:", Integer.valueOf(i), "actualViewHeight:", Integer.valueOf(i2));
            if (videoTextureView.e == i && videoTextureView.f == i2) {
                return;
            }
            videoTextureView.e = i;
            videoTextureView.f = i2;
            videoTextureView.requestLayout();
        }
    }
}
