package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.Surface;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.List;

/* renamed from: X.19F4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19F4 extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public C2354571GzU a;
    public C19F9 b;
    public Path c;

    public Path getClipPath() {
        return this.c;
    }

    public int getDuration() {
        C2354571GzU c2354571GzU = this.a;
        if (c2354571GzU == null) {
            return -1;
        }
        return c2354571GzU.getDuration();
    }

    public C19F4(Context context) {
        super(context);
    }

    public void setPlayCallback(C19F9 c19f9) {
        this.b = c19f9;
    }

    public void setClipPath(Path path) {
        this.c = path;
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Path path = this.c;
        if (path != null && canvas != null) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ani1.uni19.alp.vid102", "com_bytedance_android_live_liveinteract_animation_universalwidget_alphaplayer_VideoGiftView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v18, types: [char[]] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [char[]] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19F4.LIZIZ(java.lang.String):void");
    }

    public final void LIZ(final Context context, LifecycleOwner lifecycleOwner, boolean z, InterfaceC21407118jK interfaceC21407118jK, InterfaceC21406918jI interfaceC21406918jI) {
        if (this.a != null) {
            return;
        }
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LIZIZ = lifecycleOwner;
        c2339031GaQ.LJIIJ = true;
        c2339031GaQ.LIZJ = z ? 1 : 0;
        c2339031GaQ.LJIIJJI = true;
        try {
            this.a = new C2354571GzU(c2339031GaQ, new C658060Pkn<C21245817yP>(context) { // from class: X.17yP
                public TTVideoEngine g;
                public final C212623182o h;

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZIZ() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final String LJI() {
                    return "TTEnginePlayerImpl";
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void reset() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final int getCurrentPosition() {
                    return this.g.getCurrentPlaybackTime();
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void pause() {
                    this.g.pause();
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void prepareAsync() {
                    this.d.LIZ(this);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void release() {
                    this.g.release();
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void start() {
                    this.g.play();
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void stop() {
                    this.g.stop();
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final VideoInfo getVideoInfo() {
                    return new VideoInfo(this.g.getVideoWidth(), this.g.getVideoHeight(), this.g.getDuration());
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZLLL() throws Exception {
                    TTVideoEngine tTVideoEngine = new TTVideoEngine(this.b, 0);
                    this.g = tTVideoEngine;
                    if (!tTVideoEngine.isSystemPlayer()) {
                        this.g.setIntOption(4, 4);
                        this.g.setIntOption(3, 1);
                        this.g.setListener(this.h);
                        this.g.setIntOption(7, 1);
                        return;
                    }
                    throw new Exception("create ttVideoEngine failure");
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setDataSource(String str) {
                    this.g.setLocalURL(str);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setLooping(boolean z2) {
                    this.g.setLooping(z2);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setSurface(Surface surface) {
                    this.g.setSurface(surface);
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.182o] */
                {
                    super(context);
                    this.h = new VideoEngineListener() { // from class: X.182o
                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepare(TTVideoEngine tTVideoEngine) {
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

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoStatusException(int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onCompletion(TTVideoEngine tTVideoEngine) {
                            C21245817yP c21245817yP = this.a;
                            InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21245817yP.c;
                            if (interfaceC657960Pkd != 0) {
                                interfaceC657960Pkd.LIZ(c21245817yP.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepared(TTVideoEngine tTVideoEngine) {
                            C21245817yP c21245817yP = this.a;
                            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21245817yP.d;
                            if (interfaceC657990Pkg != 0) {
                                interfaceC657990Pkg.LIZ(c21245817yP.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onRenderStart(TTVideoEngine tTVideoEngine) {
                            C21245817yP c21245817yP = this.a;
                            InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21245817yP.f;
                            if (interfaceC657980Pkf != 0) {
                                interfaceC657980Pkf.LIZ(c21245817yP.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onError(Error error) {
                            C21245817yP c21245817yP = this.a;
                            InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21245817yP.e;
                            if (interfaceC657970Pke != 0) {
                                interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c21245817yP.a);
                            }
                        }
                    };
                    this.b = context;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ani1.uni19.alp.vid102", "inplacon25", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.a = new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        C2354571GzU c2354571GzU = this.a;
        c2354571GzU.h = interfaceC21407118jK;
        c2354571GzU.LIZIZ(interfaceC21406918jI);
        this.a.LJFF(new InterfaceC2335641GNz() { // from class: X.19F7
            @Override // X.InterfaceC2335641GNz
            public final void onProgress(long j) {
            }
        }, 300L);
        this.a.LJIJ(new InterfaceC21409018jd() { // from class: X.0WB9
            @Override // X.InterfaceC21409018jd
            public final void LIZ(List list) {
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Element clicked ");
                sb.append(list);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb), 0));
            }
        });
    }
}
