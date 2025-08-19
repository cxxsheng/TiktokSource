package X;

import android.content.Context;
import android.os.Message;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350571Gt2 implements VideoEngineInfoListener, VideoEngineCallback {
    public volatile TTVideoEngine a;
    public final Context c;
    public final C2350551Gt0 d;
    public VideoEngineCallback e;
    public VideoEngineInfoListener f;
    public DataSource g;
    public InterfaceC2350621Gt7 h;
    public final PlaybackParams i;
    public InterfaceC2350631Gt8 j;

    /* renamed from: t, reason: collision with root package name */
    public final WeakHandler f4928t;
    public final Object b = new Object();
    public int k = -1;
    public volatile boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4927m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public final C2350611Gt6 r = new SeekCompletionListener() { // from class: X.1Gt6
        @Override // com.ss.ttvideoengine.SeekCompletionListener
        public final void onCompletion(boolean z) {
            if (!z) {
                C2350571Gt2 c2350571Gt2 = this.a;
                if (c2350571Gt2.k != -1) {
                    c2350571Gt2.a.setStartTime(this.a.k);
                    this.a.k = -1;
                }
                this.a.LJFF(true);
                return;
            }
            this.a.LJFF(z);
        }
    };
    public WeakHandler.IHandler s = new WeakHandler.IHandler() { // from class: X.1Gt1
        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
        public final void handleMsg(Message message) {
            int i;
            C2350571Gt2 c2350571Gt2;
            VideoEngineCallback videoEngineCallback;
            C2350581Gt3 c2350581Gt3;
            if (message.what == 201) {
                C2350571Gt2 c2350571Gt22 = this.a;
                C2350551Gt0 c2350551Gt0 = c2350571Gt22.d;
                if (c2350551Gt0 == null || (c2350581Gt3 = c2350551Gt0.LJIILIIL) == null || (i = c2350581Gt3.LJII) <= 0) {
                    i = 167;
                }
                if (c2350571Gt22.a != null) {
                    Object obj = message.obj;
                    if (obj != null) {
                        ((Boolean) obj).booleanValue();
                    }
                    int currentPlaybackTime = this.a.a.getCurrentPlaybackTime();
                    if (this.a.a.getDuration() > 0 && (videoEngineCallback = (c2350571Gt2 = this.a).e) != null) {
                        videoEngineCallback.onCurrentPlaybackTimeUpdate(c2350571Gt2.a, currentPlaybackTime);
                    }
                }
                C2350571Gt2 c2350571Gt23 = this.a;
                if ((c2350571Gt23.f4927m && c2350571Gt23.a != null && c2350571Gt23.a.getPlaybackState() == 0) || !this.a.LIZLLL()) {
                    return;
                }
                this.a.f4928t.sendMessageDelayed(this.a.f4928t.obtainMessage(201), i);
            }
        }
    };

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

    public final boolean LIZLLL() {
        if (this.f4927m && this.a != null && this.a.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r5 = this;
            android.content.Context r0 = r5.c
            r4 = 1
            com.ss.ttvideoengine.TTVideoEngine.setReportLogByEngine(r4, r0)
            com.ss.ttvideoengine.TTVideoEngine r0 = r5.a
            if (r0 != 0) goto L66
            com.ss.ttvideoengine.log.VideoEventManager r0 = com.ss.ttvideoengine.log.VideoEventManager.instance
            r1 = 2
            r0.setLoggerVersion(r1)
            X.1Gt7 r0 = r5.h
            r3 = 0
            if (r0 == 0) goto L67
            int r0 = r0.playerType()
            if (r0 < 0) goto L67
            X.1Gt7 r0 = r5.h
            int r2 = r0.playerType()
            if (r2 != r1) goto L68
            r0 = 1
        L24:
            r5.q = r0
            com.ss.ttvideoengine.TTVideoEngine r1 = new com.ss.ttvideoengine.TTVideoEngine
            android.content.Context r0 = r5.c
            r1.<init>(r0, r2)
            r5.a = r1
            com.ss.ttvideoengine.TTVideoEngine r0 = r5.a
            r0.setVideoEngineCallback(r5)
            com.ss.ttvideoengine.TTVideoEngine r0 = r5.a
            r0.setVideoEngineInfoListener(r5)
            com.ss.ttvideoengine.DataSource r0 = r5.g
            if (r0 == 0) goto L44
            com.ss.ttvideoengine.TTVideoEngine r1 = r5.a
            com.ss.ttvideoengine.DataSource r0 = r5.g
            r1.setDataSource(r0)
        L44:
            com.ss.ttvideoengine.TTVideoEngine r1 = r5.a
            r0 = 12
            r1.setIntOption(r0, r3)
            com.ss.ttvideoengine.TTVideoEngine r1 = r5.a
            r0 = 492(0x1ec, float:6.9E-43)
            r1.setIntOption(r0, r4)
            com.ss.ttvideoengine.TTVideoEngine r2 = r5.a
            r1 = 471(0x1d7, float:6.6E-43)
            r0 = 3
            r2.setIntOption(r1, r0)
            com.ss.ttvideoengine.TTVideoEngine r1 = r5.a
            r0 = 7
            r1.setIntOption(r0, r3)
            com.ss.ttvideoengine.TTVideoEngine r1 = r5.a
            r0 = 5
            r1.setIntOption(r0, r0)
        L66:
            return
        L67:
            r2 = 0
        L68:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2350571Gt2.LIZIZ():void");
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferEnd(int i) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onBufferEnd(i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onError(error);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onPrepare(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onReadyForDisplay(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onRenderStart(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        VideoEngineInfoListener videoEngineInfoListener = this.f;
        if (videoEngineInfoListener != null) {
            videoEngineInfoListener.onVideoEngineInfos(videoEngineInfos);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(int i) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoStatusException(i);
        }
    }

    public final void LJII(Surface surface) {
        if (surface == null) {
            this.o = false;
        } else {
            if (this.a == null || this.o) {
                return;
            }
            this.o = true;
            this.a.setSurface(surface);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        WeakHandler weakHandler;
        if (!tTVideoEngine.getLooping(false) && (weakHandler = this.f4928t) != null) {
            QmiHandler.removeMessages2(weakHandler, 201);
        }
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onCompletion(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        LLog.d("VideoController", "onPrepared");
        this.f4927m = true;
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onPrepared(tTVideoEngine);
        }
    }

    public final void LJFF(boolean z) {
        String str;
        WeakHandler weakHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek_complete:");
        if (z) {
            str = "done";
        } else {
            str = "fail";
        }
        sb.append(str);
        LLog.d("VideoController", StringBuilderCache.release(sb));
        this.j.onSeek();
        if (LIZLLL() && (weakHandler = this.f4928t) != null) {
            weakHandler.sendEmptyMessage(201);
        }
    }

    public final void LJI(boolean z) {
        InterfaceC2350631Gt8 interfaceC2350631Gt8;
        if (!this.l && !this.n) {
            this.n = true;
            synchronized (this.b) {
                if (this.a == null) {
                    LIZIZ();
                }
            }
            if (this.a != null) {
                InterfaceC2350621Gt7 interfaceC2350621Gt7 = this.h;
                if (interfaceC2350621Gt7 != null) {
                    interfaceC2350621Gt7.LIZ(this.a, this.d);
                }
                this.a.setIntOption(BalanceExecutionNormalLow.ID, 1);
                this.a.setIntOption(509, 1);
                this.a.setIntOption(402, 1);
                C2350551Gt0 c2350551Gt0 = this.d;
                String str = c2350551Gt0.LIZIZ;
                if (c2350551Gt0.LJFF != null) {
                    TTVideoEngine tTVideoEngine = this.a;
                    C2350551Gt0 c2350551Gt02 = this.d;
                    tTVideoEngine.setDirectUrlUseDataLoader(c2350551Gt02.LJFF, c2350551Gt02.LJ);
                } else if (c2350551Gt0.LJI != null) {
                    this.a.setLocalURL(this.d.LJI);
                } else if (str != null) {
                    if (!c2350551Gt0.LJII) {
                        VideoModel videoModel = new VideoModel();
                        try {
                            VideoRef videoRef = new VideoRef();
                            videoRef.extractFields(new JSONObject(c2350551Gt0.LIZIZ));
                            videoModel.setVideoRef(videoRef);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.med.dat.VideoItem", "gvimod", "org/json/JSONException", ProfileManager.VERSION);
                            videoModel = null;
                        }
                        c2350551Gt0.LJIIIIZZ = videoModel;
                        c2350551Gt0.LJII = true;
                    }
                    VideoModel videoModel2 = c2350551Gt0.LJIIIIZZ;
                    if (videoModel2 != null) {
                        this.a.setVideoModel((IVideoModel) videoModel2);
                        if (videoModel2.hasFormat(IVideoModel.Format.DASH)) {
                            this.a.setIntOption(17, 1);
                            this.a.setIntOption(33, 1);
                            this.a.setIntOption(473, 3);
                        }
                    }
                } else if (c2350551Gt0.LIZ != null) {
                    this.a.setIntOption(21, 1);
                    this.a.setVideoID(this.d.LIZ);
                    if (this.d.LIZJ != null) {
                        this.a.setPlayAPIVersion(2, this.d.LIZJ);
                        if (this.d.LIZLLL != null) {
                            TTVideoEngine tTVideoEngine2 = this.a;
                            C2350551Gt0 c2350551Gt03 = this.d;
                            final String str2 = c2350551Gt03.LIZJ;
                            final String str3 = c2350551Gt03.LIZLLL;
                            tTVideoEngine2.setDataSource(new DataSource(str2, str3) { // from class: X.02Zi
                                public final String LIZ;
                                public final String LIZIZ;

                                {
                                    Intrinsics.checkNotNullParameter(str2, "token");
                                    Intrinsics.checkNotNullParameter(str3, "domain");
                                    this.LIZ = str2;
                                    this.LIZIZ = str3;
                                }

                                @Override // com.ss.ttvideoengine.DataSource
                                public final String apiForFetcher(Map<String, String> params, int i) {
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    StringBuilder sb = new StringBuilder();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("https://");
                                    sb2.append(this.LIZIZ);
                                    sb2.append("/?");
                                    sb2.append(this.LIZ);
                                    sb.append(StringBuilderCache.release(sb2));
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
                                    return string;
                                }
                            });
                        }
                    }
                }
            }
            if (this.a == null) {
                LLog.i("VideoController", "VideoEngine not initialized");
                this.n = false;
                return;
            }
            if (!this.l && (interfaceC2350631Gt8 = this.j) != null) {
                interfaceC2350631Gt8.LIZ();
            }
            LLog.i("VideoController", "Do trigger prepare in video controller");
            if (!z) {
                this.a.prepare();
            }
            this.n = false;
            this.l = true;
            return;
        }
        LLog.i("VideoController", "Failed to trigger prepare in videoController for prepareCalled or preparing");
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onABRPredictBitrate(int i, int i2) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onABRPredictBitrate(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onBufferingUpdate(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onCurrentPlaybackTimeUpdate(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameDraw(int i, Map map) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onFrameDraw(i, map);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onSARChanged(int i, int i2) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onSARChanged(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onStreamChanged(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoURLRouteFailed(Error error, String str) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoURLRouteFailed(error, str);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStreamBitrateChanged ->");
        sb.append(resolution.toString(VideoRef.TYPE_VIDEO));
        LLog.d("VideoController", StringBuilderCache.release(sb));
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoStreamBitrateChanged(resolution, i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Gt6] */
    public C2350571Gt2(Context context, C2350551Gt0 c2350551Gt0) {
        WeakHandler weakHandler = new WeakHandler(this.s);
        QmiHandler.setName2(weakHandler, "VideoController_<init>_handler");
        this.f4928t = weakHandler;
        this.c = context;
        this.d = c2350551Gt0;
        this.i = new PlaybackParams();
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStateChanged:");
        sb.append(i);
        LLog.d("VideoController", StringBuilderCache.release(sb));
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LLog.d("VideoController", "load_state_changed -> error");
                }
            } else {
                LLog.d("VideoController", "load_state_changed -> stalled");
                LLog.d("VideoController", "onBufferStart");
            }
        } else {
            LLog.d("VideoController", "load_state_changed -> playable");
            LLog.d("VideoController", "onBufferEnd");
        }
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onLoadStateChanged(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        LLog.d("VideoController", "play_back_state_changed -> error");
                        WeakHandler weakHandler = this.f4928t;
                        if (weakHandler != null) {
                            QmiHandler.removeMessages2(weakHandler, 201);
                        }
                    }
                } else {
                    LLog.d("VideoController", "play_back_state_changed -> paused");
                }
            } else {
                LLog.d("VideoController", "play_back_state_changed -> playing");
                WeakHandler weakHandler2 = this.f4928t;
                if (weakHandler2 != null) {
                    weakHandler2.sendEmptyMessage(201);
                }
                InterfaceC2350631Gt8 interfaceC2350631Gt8 = this.j;
                if (interfaceC2350631Gt8 != null) {
                    interfaceC2350631Gt8.onVideoPlay();
                }
            }
        } else {
            LLog.d("VideoController", "play_back_state_changed -> stopped");
        }
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onPlaybackStateChanged(tTVideoEngine, i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferStart(int i, int i2, int i3) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onBufferStart(i, i2, i3);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        this.j.onVideoSizeChanged(i, i2);
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onVideoSizeChanged(tTVideoEngine, i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map) {
        VideoEngineCallback videoEngineCallback = this.e;
        if (videoEngineCallback != null) {
            videoEngineCallback.onFrameAboutToBeRendered(tTVideoEngine, i, j, j2, map);
        }
    }
}
