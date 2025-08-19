package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ad.sdk.api.video.AdVideoDisplayMode;
import com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener;
import com.bytedance.android.ad.sdk.api.video.IAdVideoView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18v2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21479718v2 extends FrameLayout implements IAdVideoView {
    public List<IAdVideoStatusListener> a;
    public final TTVideoEngine b;
    public final InterfaceC21480718vC c;
    public final C21479918v4 d;
    public final C21480118v6 e;
    public C21475018uH f;
    public String g;
    public boolean h;
    public float i;
    public AdVideoDisplayMode j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4485m;
    public final C21481018vF n;

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public View getView() {
        return this;
    }

    public final List<IAdVideoStatusListener> getListeners() {
        return this.a;
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public String getCurrentResolution() {
        return this.b.getCurrentResolution().toString();
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public final void pause() {
        if (!this.l) {
            this.g = "pause";
        } else {
            this.b.pause();
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public final void stop() {
        if (!this.l) {
            this.g = "stop";
        } else {
            this.b.stop();
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public C21479518v0 getCurrentVideoSRInfo() {
        return new C21479518v0(this.b.isplaybackUsedSR(), this.b.getIntOption(660));
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public final void play() {
        if (!this.l) {
            this.g = "play";
            return;
        }
        if (this.k == 0) {
            this.k = System.currentTimeMillis();
        }
        this.b.play();
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public C643390P5i getCurrentVideoFormatInfo() {
        C469020IKr videoFormatInfo = this.b.getVideoFormatInfo();
        if (videoFormatInfo == null) {
            return null;
        }
        return new C643390P5i(videoFormatInfo.LIZ, videoFormatInfo.LIZIZ, videoFormatInfo.LIZJ, videoFormatInfo.LIZLLL, videoFormatInfo.LJ, videoFormatInfo.LJFF, videoFormatInfo.LJI, videoFormatInfo.LJII, videoFormatInfo.LJIIIIZZ, videoFormatInfo.LJIIIZ, videoFormatInfo.LJIIJ, videoFormatInfo.LJIIJJI);
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public final void release() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((IAdVideoStatusListener) it.next()).onRelease();
        }
        this.a.clear();
        this.a = new ArrayList();
        C21480118v6 c21480118v6 = this.e;
        TransmitHandler transmitHandler = c21480118v6.LJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            c21480118v6.LJ = null;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c21480118v6.LIZLLL;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
            c21480118v6.LIZLLL = null;
        }
        this.c.release();
        this.b.releaseAsync();
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public final void mute(boolean z) {
        this.h = z;
        this.b.setIsMute(z);
    }

    public final void setListeners(List<IAdVideoStatusListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public void setSpeed(float f) {
        this.i = f;
        TTVideoEngine tTVideoEngine = this.b;
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(f);
        tTVideoEngine.setPlaybackParams(playbackParams);
    }

    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    public void setDisplayMode(AdVideoDisplayMode displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        this.j = displayMode;
        C21479918v4 c21479918v4 = this.d;
        c21479918v4.getClass();
        if (c21479918v4.LJFF != displayMode) {
            c21479918v4.LJFF = displayMode;
            View view = c21479918v4.LIZIZ;
            if (view != null) {
                TimonTransmit.android_view_View_postOnAnimation(view, c21479918v4.LJI);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.im.vi.AdVideoView", "com_bytedance_android_ad_sdk_impl_video_AdVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01dd  */
    @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setEntity(X.C21475018uH r11) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21479718v2.setEntity(X.18uH):void");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.18vF] */
    public C21479718v2(final Context context, List<IAdVideoStatusListener> listeners, C19898512ma initConfig) {
        final TTVideoEngine tTVideoEngine;
        InterfaceC21480718vC c1ccu;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        new LinkedHashMap();
        super(context);
        this.a = listeners;
        if (initConfig.LIZIZ) {
            tTVideoEngine = new TTVideoEngine(context, 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enable_looper", Boolean.TRUE)));
        } else {
            tTVideoEngine = new TTVideoEngine(context, 0);
        }
        this.b = tTVideoEngine;
        if (initConfig.LIZ) {
            c1ccu = new InterfaceC21480718vC(context, tTVideoEngine) { // from class: X.19Jo
                public final SurfaceView LIZ;

                @Override // X.InterfaceC21480718vC
                public final void release() {
                }

                @Override // X.InterfaceC21480718vC
                public final View getView() {
                    return this.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(tTVideoEngine, "engine");
                    SurfaceView surfaceView = new SurfaceView(context);
                    tTVideoEngine.setSurfaceHolder(surfaceView.getHolder());
                    this.LIZ = surfaceView;
                }
            };
        } else {
            c1ccu = new C1CCU(context, tTVideoEngine);
        }
        this.c = c1ccu;
        this.d = new C21479918v4(this, c1ccu.getView());
        this.e = new C21480118v6(tTVideoEngine, initConfig.LIZJ, this.a);
        this.g = "idle";
        this.i = 1.0f;
        this.j = AdVideoDisplayMode.DEFAULT;
        this.n = new VideoEngineCallback() { // from class: X.18vF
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
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine2, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine2, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine2, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine2, i);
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
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine2, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine2, i, j, j2, map);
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
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine2, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine2, i);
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
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine2, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine2, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine2, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine2, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine2, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine2, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine2) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine2);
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
                Iterator<T> it = this.a.getListeners().iterator();
                while (it.hasNext()) {
                    ((IAdVideoStatusListener) it.next()).onBufferEnd(i);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine2) {
                Iterator<T> it = this.a.getListeners().iterator();
                while (it.hasNext()) {
                    ((IAdVideoStatusListener) it.next()).onComplete();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine2) {
                Iterator<T> it = this.a.getListeners().iterator();
                while (it.hasNext()) {
                    ((IAdVideoStatusListener) it.next()).onLoadFinish();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                Integer numValueOf;
                for (IAdVideoStatusListener iAdVideoStatusListener : this.a.getListeners()) {
                    String str = null;
                    if (error != null) {
                        numValueOf = Integer.valueOf(error.code);
                        str = error.description;
                    } else {
                        numValueOf = null;
                    }
                    iAdVideoStatusListener.onError(numValueOf, str);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepare(TTVideoEngine tTVideoEngine2) {
                Integer numValueOf;
                Iterator<T> it = this.a.getListeners().iterator();
                while (it.hasNext()) {
                    ((IAdVideoStatusListener) it.next()).onLoadStart();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPrepare: ");
                Integer numValueOf2 = null;
                if (tTVideoEngine2 != null) {
                    numValueOf = Integer.valueOf(tTVideoEngine2.getVideoWidth());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", ");
                if (tTVideoEngine2 != null) {
                    numValueOf2 = Integer.valueOf(tTVideoEngine2.getVideoHeight());
                }
                sb.append(numValueOf2);
                StringBuilderCache.release(sb);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine2) {
                C21479718v2 c21479718v2 = this.a;
                if (!c21479718v2.f4485m) {
                    c21479718v2.f4485m = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C21479718v2 c21479718v22 = this.a;
                    long j = jCurrentTimeMillis - c21479718v22.k;
                    Iterator<T> it = c21479718v22.getListeners().iterator();
                    while (it.hasNext()) {
                        ((IAdVideoStatusListener) it.next()).onFirstFrame(j);
                    }
                    final C21480118v6 c21480118v6 = this.a.e;
                    if (c21480118v6.LIZLLL == null) {
                        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PlaybackProgressUpdater");
                        ThreadMethodProxy.start(pthreadHandlerThreadV2);
                        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                        QmiHandler.setName2(transmitHandler, "AdVideoProgressUpdater_start_handler");
                        c21480118v6.LJ = transmitHandler;
                        c21480118v6.LIZLLL = pthreadHandlerThreadV2;
                    }
                    TransmitHandler transmitHandler2 = c21480118v6.LJ;
                    if (transmitHandler2 != null) {
                        transmitHandler2.postDelayed(new Runnable() { // from class: X.18v7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int currentPlaybackTime;
                                TTVideoEngine tTVideoEngine3 = c21480118v6.LIZ;
                                int duration = 0;
                                if (tTVideoEngine3 != null) {
                                    currentPlaybackTime = tTVideoEngine3.getCurrentPlaybackTime();
                                } else {
                                    currentPlaybackTime = 0;
                                }
                                TTVideoEngine tTVideoEngine4 = c21480118v6.LIZ;
                                if (tTVideoEngine4 != null) {
                                    duration = tTVideoEngine4.getDuration();
                                }
                                C21480118v6 c21480118v62 = c21480118v6;
                                if (currentPlaybackTime != c21480118v62.LJFF) {
                                    Iterator<T> it2 = c21480118v62.LIZJ.iterator();
                                    while (it2.hasNext()) {
                                        ((IAdVideoStatusListener) it2.next()).onProgress(currentPlaybackTime, duration);
                                    }
                                    c21480118v6.LJFF = currentPlaybackTime;
                                }
                                C21480118v6 c21480118v63 = c21480118v6;
                                TransmitHandler transmitHandler3 = c21480118v63.LJ;
                                if (transmitHandler3 != null) {
                                    transmitHandler3.postDelayed(this, c21480118v63.LIZIZ);
                                }
                            }
                        }, c21480118v6.LIZIZ);
                    }
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onSARChanged(int i, int i2) {
                if (i > 0 && i2 > 0) {
                    C21479918v4 c21479918v4 = this.a.d;
                    c21479918v4.LJ = i / i2;
                    View view = c21479918v4.LIZIZ;
                    if (view != null) {
                        TimonTransmit.android_view_View_postOnAnimation(view, c21479918v4.LJI);
                    }
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine2, int i) {
                if (i != 1) {
                    if (i == 2) {
                        Iterator<T> it = this.a.getListeners().iterator();
                        while (it.hasNext()) {
                            ((IAdVideoStatusListener) it.next()).onPause();
                        }
                        return;
                    }
                    return;
                }
                Iterator<T> it2 = this.a.getListeners().iterator();
                while (it2.hasNext()) {
                    ((IAdVideoStatusListener) it2.next()).onPlay();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferStart(int i, int i2, int i3) {
                Iterator<T> it = this.a.getListeners().iterator();
                while (it.hasNext()) {
                    ((IAdVideoStatusListener) it.next()).onBufferStart(i, i2, i3);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine2, int i, int i2) {
                Integer numValueOf;
                C21479918v4 c21479918v4 = this.a.d;
                c21479918v4.getClass();
                if (i > 0 && i2 > 0) {
                    c21479918v4.LIZJ = i;
                    c21479918v4.LIZLLL = i2;
                    View view = c21479918v4.LIZIZ;
                    if (view != null) {
                        TimonTransmit.android_view_View_postOnAnimation(view, c21479918v4.LJI);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoSizeChanged: ");
                Integer numValueOf2 = null;
                if (tTVideoEngine2 != null) {
                    numValueOf = Integer.valueOf(tTVideoEngine2.getVideoWidth());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", ");
                if (tTVideoEngine2 != null) {
                    numValueOf2 = Integer.valueOf(tTVideoEngine2.getVideoHeight());
                }
                sb.append(numValueOf2);
                StringBuilderCache.release(sb);
            }
        };
        View view = c1ccu.getView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(view, layoutParams);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C21479918v4 c21479918v4 = this.d;
        View view = c21479918v4.LIZIZ;
        if (view != null) {
            TimonTransmit.android_view_View_postOnAnimation(view, c21479918v4.LJI);
        }
    }
}
