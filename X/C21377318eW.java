package X;

import Y.ARunnableS21S0110000_44;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21377318eW implements InterfaceC21344318Yc, C0IOF, VideoEngineListener, VideoInfoListener, C0ZRI {
    public final InterfaceC21377718ea a;
    public final Context b;
    public TTVideoEngine c;
    public final C0IOE d;
    public AbstractC21377518eY e;
    public boolean f;
    public final ArrayList<Runnable> g;
    public boolean h;
    public boolean i;
    public long j;

    @Override // X.InterfaceC21344318Yc
    public final void LIZ(Surface surface) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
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
    public final void onStreamChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.C0ZRI
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine engine, int i, int i2) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LIZIZ() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine == null || !tTVideoEngine.isplaybackUsedSR()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21344318Yc
    public final int getCurrentPosition() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentPlaybackTime();
        }
        return 0;
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean isVideoPlaying() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21344318Yc
    public final void release() {
        this.a.releaseSurface();
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setListener(null);
            tTVideoEngine.setVideoInfoListener(null);
            tTVideoEngine.releaseAsync();
        }
        this.c = null;
        this.e = null;
    }

    @Override // X.InterfaceC21344318Yc
    public final void stop() {
        int duration;
        if (this.c != null && !this.i) {
            AbstractC21377518eY abstractC21377518eY = this.e;
            if (abstractC21377518eY != null) {
                int currentPosition = getCurrentPosition();
                TTVideoEngine tTVideoEngine = this.c;
                if (tTVideoEngine != null) {
                    duration = tTVideoEngine.getDuration();
                } else {
                    duration = 0;
                }
                abstractC21377518eY.LJI(currentPosition, duration);
            }
            TTVideoEngine tTVideoEngine2 = this.c;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.stop();
            }
            this.i = true;
        }
    }

    @Override // X.InterfaceC21344318Yc
    public final void LIZLLL(AbstractC21377518eY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZIZ(i, "onVideoStatusException", false);
        }
    }

    @Override // X.InterfaceC21344318Yc
    public final void setMute(boolean z) {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIsMute(true);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZIZ(error.code, error.description, false);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "onPrepare called in play listener", 0L);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "onPrepared called in play listener", 0L);
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZLLL();
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "onRenderStart called", 0L);
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LJ(engine.getDuration());
        }
    }

    public C21377318eW(C0ZRH mVideoView) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(mVideoView, "mVideoView");
        this.a = mVideoView;
        C0IOE c0ioe = new C0IOE(this);
        QmiHandler.setName2(c0ioe, "MiniSplashTTVideoController_<init>_mWeakHandler");
        this.d = c0ioe;
        this.g = new ArrayList<>();
        mVideoView.setVideoViewCallback(this);
        if (mVideoView.getViewContext() != null) {
            Context viewContext = mVideoView.getViewContext();
            if (viewContext != null) {
                applicationContext = viewContext.getApplicationContext();
            } else {
                applicationContext = null;
            }
            this.b = applicationContext;
        }
    }

    public final void LJFF(boolean z) {
        try {
            SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "Start to play video", 0L);
            TTVideoEngine tTVideoEngine = this.c;
            if (tTVideoEngine != null) {
                tTVideoEngine.setLooping(z);
            }
            TTVideoEngine tTVideoEngine2 = this.c;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.play();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.mat.vi.min146", "plvi", "java/lang/Exception", ProfileManager.VERSION);
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play error: ");
            sb.append(e.getMessage());
            splashAdLogger.aLogE("BDASplashTTVideoEngine", StringBuilderCache.release(sb), 0L);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine engine) {
        int duration;
        int duration2;
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (engine.getLooping(false)) {
            AbstractC21377518eY abstractC21377518eY = this.e;
            if (abstractC21377518eY != null) {
                TTVideoEngine tTVideoEngine = this.c;
                if (tTVideoEngine != null) {
                    duration2 = tTVideoEngine.getDuration();
                } else {
                    duration2 = 0;
                }
                abstractC21377518eY.LJFF(duration2, false);
                return;
            }
            return;
        }
        AbstractC21377518eY abstractC21377518eY2 = this.e;
        if (abstractC21377518eY2 != null) {
            TTVideoEngine tTVideoEngine2 = this.c;
            if (tTVideoEngine2 != null) {
                duration = tTVideoEngine2.getDuration();
            } else {
                duration = 0;
            }
            abstractC21377518eY2.LIZ(duration, false);
        }
        this.i = true;
    }

    @Override // X.C0IOF
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1000 && this.c != null) {
            if (isVideoPlaying()) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = this.j;
                long j2 = jUptimeMillis - j;
                long j3 = 100;
                if (j != 0 && j2 > 100) {
                    j3 = 100 - (j2 % 100);
                }
                Message messageObtainMessage = this.d.obtainMessage(1000);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mWeakHandler.obtainMessa…_UPDATE_PLAYING_PROGRESS)");
                this.d.sendMessageDelayed(messageObtainMessage, j3);
                this.j = jUptimeMillis;
                return;
            }
            this.j = 0L;
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (i == 1) {
            AbstractC21377518eY abstractC21377518eY = this.e;
            if (abstractC21377518eY != null) {
                abstractC21377518eY.LIZJ(false);
            }
            QmiHandler.removeMessages2(this.d, 1000);
            this.d.sendEmptyMessage(1000);
        }
    }

    @Override // X.C0ZRI
    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.f = true;
        Surface surface2 = this.a.getSurface();
        if (surface2 == null) {
            surface2 = new Surface(surface);
        }
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurface(surface2);
        }
        if (!this.h && !this.g.isEmpty()) {
            this.h = true;
            Iterator it = new ArrayList(this.g).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.g.clear();
            this.h = false;
        }
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LJ(int i, String videoUrl, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        return LIZJ(videoUrl, 0, z, false, str, i);
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LIZJ(String videoUrl, int i, boolean z, boolean z2, String str, int i2) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        if (TextUtils.isEmpty(videoUrl)) {
            return false;
        }
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
        }
        TTVideoEngine tTVideoEngine2 = new TTVideoEngine(this.b, 0);
        tTVideoEngine2.setIsMute(true);
        tTVideoEngine2.setTag("splash_ad");
        tTVideoEngine2.setListener(this);
        tTVideoEngine2.setVideoInfoListener(this);
        tTVideoEngine2.setIntOption(4, 2);
        this.c = tTVideoEngine2;
        tTVideoEngine2.setIntOption(42138, 1);
        tTVideoEngine2.setIntOption(322, 1);
        tTVideoEngine2.setIntOption(118, 3000);
        tTVideoEngine2.setIntOption(202, ReportExperiment.REPORT_RANDOM_MAX);
        tTVideoEngine2.setDirectURL(videoUrl);
        if (z) {
            tTVideoEngine2.setAsyncInit(true, 1);
        } else {
            tTVideoEngine2.setAsyncInit(false, 0);
        }
        tTVideoEngine2.setStartTime(0);
        Surface surface = this.a.getSurface();
        if (surface != null && surface.isValid()) {
            TTVideoEngine tTVideoEngine3 = this.c;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.setSurface(surface);
            }
            LJFF(z2);
        } else {
            this.a.setSurfaceViewVisibility(0);
            ARunnableS21S0110000_44 aRunnableS21S0110000_44 = new ARunnableS21S0110000_44(this, z2, 0);
            if (this.f) {
                aRunnableS21S0110000_44.run();
            } else {
                this.g.add(aRunnableS21S0110000_44);
            }
        }
        this.i = false;
        return true;
    }
}
