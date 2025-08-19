package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashRemoveAudioLogicAb;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21377218eV implements InterfaceC21344318Yc, C0IOF, VideoEngineListener, VideoInfoListener, C0ZRI {
    public Context a;
    public InterfaceC21377718ea b;
    public TTVideoEngine c;
    public final C0IOE d;
    public AbstractC21377518eY e;
    public boolean f;
    public final ArrayList<Runnable> g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f4470m;
    public final AtomicBoolean n;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel videoModel) {
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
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

    @Override // X.C0ZRI
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LIZIZ() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null && tTVideoEngine.isplaybackUsedSR()) {
            return true;
        }
        return false;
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
    public final void stop() {
        int duration;
        if (this.c != null && !this.i) {
            AbstractC21377518eY abstractC21377518eY = this.e;
            int currentPosition = getCurrentPosition();
            TTVideoEngine tTVideoEngine = this.c;
            if (tTVideoEngine != null) {
                duration = tTVideoEngine.getDuration();
            } else {
                duration = 0;
            }
            abstractC21377518eY.LJI(currentPosition, duration);
            this.c.stop();
            this.i = true;
        }
    }

    @Override // X.InterfaceC21344318Yc
    public final void release() {
        InterfaceC21377718ea interfaceC21377718ea = this.b;
        if (interfaceC21377718ea != null) {
            interfaceC21377718ea.releaseSurface();
        }
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setListener(null);
            this.c.setVideoInfoListener(null);
            this.c.releaseAsync();
            this.c = null;
        }
        this.e = null;
        if (C18WZ.LIZLLL().LJJI) {
            String videoUrl = this.l;
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "BDASplashTTVideoEngine", "release video engine", 0L, 4, null);
            ((ConcurrentHashMap) C21376318eM.LIZ).remove(videoUrl);
            ((ConcurrentHashMap) C21376318eM.LIZIZ).remove(videoUrl);
        }
        this.l = "";
    }

    @Override // X.InterfaceC21344318Yc
    public final void LIZLLL(AbstractC21377518eY abstractC21377518eY) {
        this.e = abstractC21377518eY;
    }

    @Override // X.InterfaceC21344318Yc
    public final void LIZ(Surface surface) {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(199, 1);
            this.c.setExtraSurface(surface, 1);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZIZ(error.code, error.description, this.j);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "onPrepare called in play listener", 0L);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZIZ(i, "onVideoStatusException", this.j);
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
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "onRenderStart called", 0L);
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LJ(tTVideoEngine.getDuration());
        }
    }

    @Override // X.C0IOF
    public final void handleMsg(Message message) {
        if (message.what == 1000 && this.c != null) {
            if (isVideoPlaying()) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = this.k;
                long j2 = jUptimeMillis - j;
                long j3 = 100;
                if (j != 0 && j2 > 100) {
                    j3 = 100 - (j2 % 100);
                }
                this.d.sendMessageDelayed(this.d.obtainMessage(1000), j3);
                this.k = jUptimeMillis;
                return;
            }
            this.k = 0L;
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        if (this.e != null) {
            int duration = 0;
            if (tTVideoEngine.getLooping(false)) {
                AbstractC21377518eY abstractC21377518eY = this.e;
                TTVideoEngine tTVideoEngine2 = this.c;
                if (tTVideoEngine2 != null) {
                    duration = tTVideoEngine2.getDuration();
                }
                abstractC21377518eY.LJFF(duration, this.j);
                return;
            }
            AbstractC21377518eY abstractC21377518eY2 = this.e;
            TTVideoEngine tTVideoEngine3 = this.c;
            if (tTVideoEngine3 != null) {
                duration = tTVideoEngine3.getDuration();
            }
            abstractC21377518eY2.LIZ(duration, this.j);
            this.i = true;
        }
    }

    public C21377218eV(C0ZRH c0zrh) {
        C0IOE c0ioe = new C0IOE(this);
        QmiHandler.setName2(c0ioe, "BDASplashTTVideoSyncController_<init>_mWeakHandler");
        this.d = c0ioe;
        this.g = new ArrayList<>();
        this.i = false;
        this.j = false;
        this.l = "";
        this.f4470m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        if (c0zrh != null) {
            this.b = c0zrh;
            c0zrh.setVideoViewCallback(this);
            if (this.b.getViewContext() != null) {
                this.a = this.b.getViewContext().getApplicationContext();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("IBDASplashVideoView can not be null");
    }

    public final void LJFF(boolean z) {
        Boolean bool;
        try {
            if (C18WZ.LIZLLL().LJJI) {
                if (!this.n.get()) {
                    TTVideoEngine engine = this.c;
                    Intrinsics.checkNotNullParameter(engine, "engine");
                    String currentPlayPath = engine.getCurrentPlayPath();
                    if (currentPlayPath != null && (bool = (Boolean) ((ConcurrentHashMap) C21376318eM.LIZIZ).get(currentPlayPath)) != null && bool.booleanValue()) {
                        SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "play video before prepared", 0L);
                        this.f4470m.compareAndSet(false, true);
                        return;
                    }
                }
                SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "Start to play video after prerender", 0L);
                this.c.play();
                this.n.set(false);
                return;
            }
            SplashAdLogger.SHOW.aLogI("BDASplashTTVideoEngine", "Start to play video", 0L);
            this.c.setLooping(z);
            this.c.play();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.vi.bda3", "plvi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        splashAdLogger.aLogI("BDASplashTTVideoEngine", "onPrepared called in play listener", 0L);
        AbstractC21377518eY abstractC21377518eY = this.e;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZLLL();
        }
        if (C18WZ.LIZLLL().LJJI) {
            this.n.set(true);
            if (this.f4470m.compareAndSet(true, false)) {
                TTVideoEngine engine = this.c;
                Intrinsics.checkNotNullParameter(engine, "engine");
                String currentPlayPath = engine.getCurrentPlayPath();
                if (currentPlayPath != null) {
                    ((ConcurrentHashMap) C21376318eM.LIZIZ).put(currentPlayPath, Boolean.FALSE);
                }
                try {
                    splashAdLogger.aLogI("BDASplashTTVideoEngine", "Start to play video after prepared", 0L);
                    this.c.play();
                    this.n.set(false);
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.vi.bda3", "opre8", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i == 1) {
            AbstractC21377518eY abstractC21377518eY = this.e;
            if (abstractC21377518eY != null) {
                abstractC21377518eY.LIZJ(this.j);
            }
            QmiHandler.removeMessages2(this.d, 1000);
            this.d.sendEmptyMessage(1000);
        }
    }

    @Override // X.C0ZRI
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f = true;
        Surface surface = this.b.getSurface();
        if (surface == null) {
            surface = new Surface(surfaceTexture);
        }
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurface(surface);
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
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LJ(int i, String str, String str2, boolean z) {
        return LIZJ(str, i, z, false, str2, 0);
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LIZJ(String str, int i, boolean z, final boolean z2, String str2, int i2) {
        if (TextUtils.isEmpty(str) || this.b == null) {
            return false;
        }
        this.l = str;
        if (C18WZ.LIZLLL().LJJI) {
            TTVideoEngine tTVideoEngineLIZ = C21376318eM.LIZ(str, i, z, z2, str2, i2);
            this.c = tTVideoEngineLIZ;
            tTVideoEngineLIZ.setListener(this);
            this.c.setVideoInfoListener(this);
            if (!TextUtils.isEmpty(str2)) {
                this.j = true;
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try playing with engine ");
            sb.append(this.c);
            sb.append(" with prerender");
            splashAdLogger.aLogI("BDASplashTTVideoEngine", StringBuilderCache.release(sb), 0L);
        } else {
            TTVideoEngine tTVideoEngine = this.c;
            if (tTVideoEngine != null) {
                tTVideoEngine.release();
            }
            if (i == -1) {
                this.c = new TTVideoEngine(this.a, 0);
            } else {
                this.c = new TTVideoEngine(this.a, i);
            }
            this.c.setIsMute(true);
            this.c.setTag("splash_ad");
            this.c.setListener(this);
            this.c.setVideoInfoListener(this);
            this.c.setIntOption(4, 2);
            C18WZ.LIZLLL().getClass();
            if (C18WZ.LJJIL != null && ((Number) SplashRemoveAudioLogicAb.LIZ.getValue()).intValue() == 1 && "1128".equals(C18WZ.LIZ().LIZIZ())) {
                this.c.setIntOption(42138, 1);
            }
            C21339018Wb c21339018WbLIZLLL = C18WZ.LIZLLL();
            if (i2 == 0) {
                this.c.setLocalURL(str);
            } else if (i2 == 1) {
                this.c.setDirectURL(str);
            } else {
                int i3 = c21339018WbLIZLLL.LJIILL;
                this.c.setIntOption(322, 1);
                this.c.setIntOption(118, i3);
                this.c.setIntOption(202, i3 + 1000);
                this.c.setDirectURL(str);
            }
            if (z) {
                this.c.setAsyncInit(true, 1);
            } else {
                this.c.setAsyncInit(false, 0);
            }
            C18XJ.LIZ(C18WZ.LIZLLL().LJIIL, this.c);
            if (!TextUtils.isEmpty(str2)) {
                this.c.setDecryptionKey(str2);
                this.j = true;
            }
            this.c.setStartTime(0);
        }
        Surface surface = this.b.getSurface();
        if (surface != null && surface.isValid()) {
            this.c.setSurface(surface);
            LJFF(z2);
        } else {
            this.b.setSurfaceViewVisibility(0);
            Runnable runnable = new Runnable() { // from class: X.18eZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJFF(z2);
                }
            };
            if (this.f) {
                runnable.run();
            } else {
                this.g.add(runnable);
            }
        }
        this.i = false;
        return true;
    }
}
