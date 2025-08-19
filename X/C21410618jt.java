package X;

import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21410618jt {
    public final ViewGroup LIZ;
    public final InterfaceC21383018fR LIZIZ;
    public C2354571GzU LIZJ;
    public final Context LIZLLL;

    public final DataSource LIZIZ(C21342618Xl c21342618Xl) {
        C2354511GzO c2354511GzO;
        if (this.LIZLLL == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21342618Xl.LIZ());
        String str = File.separator;
        sb.append(str);
        sb.append("config.json");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            return null;
        }
        try {
            C21410918jw c21410918jw = (C21410918jw) GsonProtectorUtils.fromJson(new Gson(), FilesKt__FileReadWriteKt.readText$default(file, null, 1, null), C21410918jw.class);
            if (c21410918jw == null || (c2354511GzO = c21410918jw.LIZ) == null) {
                return null;
            }
            DataSource dataSource = new DataSource();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c21342618Xl.LIZ());
            sb2.append(str);
            sb2.append("output.mp4");
            DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb2));
            dataInfo.setScaleType(c2354511GzO.LIZIZ);
            dataInfo.setVersion(c2354511GzO.LIZJ);
            dataInfo.setTotalFrame(c2354511GzO.LIZLLL);
            dataInfo.setVideoWidth(c2354511GzO.LJI);
            dataInfo.setVideoHeight(c2354511GzO.LJII);
            dataInfo.setActualWidth(c2354511GzO.LJ);
            dataInfo.setActualHeight(c2354511GzO.LJFF);
            dataInfo.setAlphaArea(c2354511GzO.LJIIIIZZ);
            dataInfo.setRgbArea(c2354511GzO.LJIIIZ);
            dataInfo.setMasks(c2354511GzO.LJIIJ);
            dataInfo.setLayers(c2354511GzO.LIZ());
            dataSource.setPortraitDataInfo(dataInfo);
            return dataSource;
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.vi.alpha.SplashAdAlphaVideoController", "getDataSource", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C1759730vmi.LIZ(new File(c21342618Xl.LIZ()));
            throw e;
        }
    }

    public C21410618jt(ViewGroup mParent, InterfaceC21383018fR mListener) {
        Intrinsics.checkNotNullParameter(mParent, "mParent");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mParent;
        this.LIZIZ = mListener;
        this.LIZLLL = mParent.getContext();
    }

    public final boolean LIZ(C21342618Xl alphaVideoInfo, List<? extends MaskSrc> list, boolean z) {
        Object objCreateFailure;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(alphaVideoInfo, "alphaVideoInfo");
        final Context context = this.LIZLLL;
        if (context == null) {
            return false;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LJIIJ = true;
        c2339031GaQ.LIZJ = 1;
        try {
            objCreateFailure = new C2354571GzU(c2339031GaQ, new C658060Pkn<C21246617yX>(context) { // from class: X.17yX
                public TTVideoEngine g;
                public final C212624182p h;

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZIZ() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final String LJI() {
                    return "SplashTTVideoEnginePlayerImpl";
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
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.pause();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void prepareAsync() {
                    this.d.LIZ(this);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void release() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.release();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void start() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.play();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void stop() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.stop();
                    }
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
                        this.g.setIntOption(4, 1);
                        int i = C18WZ.LIZLLL().LJJIIJ;
                        if (i > 0) {
                            this.g.setIntOption(562, 1);
                            this.g.setIntOption(563, i);
                        }
                        this.g.setListener(this.h);
                        this.g.setTag("splash_alpha_player");
                        return;
                    }
                    throw new Exception("create ttVideoEngine failure");
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setDataSource(String str) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLocalURL(str);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setLooping(boolean z2) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLooping(z2);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setSurface(Surface surface) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setSurface(surface);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.182p] */
                {
                    super(context);
                    this.h = new VideoEngineListener() { // from class: X.182p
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
                            C21246617yX c21246617yX = this.a;
                            InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21246617yX.c;
                            if (interfaceC657960Pkd != 0) {
                                interfaceC657960Pkd.LIZ(c21246617yX.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepared(TTVideoEngine tTVideoEngine) {
                            C21246617yX c21246617yX = this.a;
                            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21246617yX.d;
                            if (interfaceC657990Pkg != 0) {
                                interfaceC657990Pkg.LIZ(c21246617yX.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onRenderStart(TTVideoEngine tTVideoEngine) {
                            C21246617yX c21246617yX = this.a;
                            InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21246617yX.f;
                            if (interfaceC657980Pkf != 0) {
                                interfaceC657980Pkf.LIZ(c21246617yX.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onError(Error error) {
                            C21246617yX c21246617yX = this.a;
                            InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21246617yX.e;
                            if (interfaceC657970Pke != 0) {
                                interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c21246617yX.a);
                            }
                        }
                    };
                    this.b = context;
                }
            });
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.vi.alpha.SplashAdAlphaVideoController", "attachView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("创建自研播放器失败：");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            SplashAdLogger.aLogE$default(splashAdLogger, "SplashAdAlphaVideoController", StringBuilderCache.release(sb), 0L, 4, null);
            new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        C2354571GzU c2354571GzU = null;
        Object obj3 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C2354571GzU c2354571GzU2 = (C2354571GzU) objCreateFailure;
        if (c2354571GzU2 != null) {
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c2354571GzU2.LJIIIZ((MaskSrc) it.next());
                }
            }
            c2354571GzU2.LIZ(this.LIZ);
            c2354571GzU2.LJIIZILJ(new InterfaceC21398518hw() { // from class: X.18fQ
                @Override // X.InterfaceC21398518hw
                public final void LIZJ() {
                    C21410618jt this$0 = this.LIZ;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.LIZIZ.LIZIZ();
                    C565940M1l.LIZIZ(new ARunnableS380S0100000_44(this$0, 0));
                }
            });
            c2354571GzU2.h = new InterfaceC21407118jK() { // from class: X.18fS
                @Override // X.InterfaceC21407118jK
                public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZ() {
                    this.LIZ.LIZIZ.onStop();
                }
            };
            c2354571GzU2.LIZIZ(new InterfaceC21406918jI() { // from class: X.18fP
                @Override // X.InterfaceC21406918jI
                public final /* synthetic */ void LIZJ(Map map) {
                }

                @Override // X.InterfaceC21406918jI
                public final void LIZIZ(Exception e, String str) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("playType");
                    sb2.append(str);
                    sb2.append(",duration");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    SplashAdLogger.aLogE$default(splashAdLogger2, "IMonitor", StringBuilderCache.release(sb2), 0L, 4, null);
                }

                @Override // X.InterfaceC21406918jI
                public final void LIZ(int i, int i2, String str, String str2, boolean z2) {
                    if (!z2) {
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("playType");
                        sb2.append(str);
                        sb2.append(",what");
                        sb2.append(i);
                        sb2.append(",extra");
                        sb2.append(i2);
                        sb2.append(",errorInfo");
                        sb2.append(str2);
                        SplashAdLogger.aLogE$default(splashAdLogger2, "IMonitor", StringBuilderCache.release(sb2), 0L, 4, null);
                        this.LIZ.LIZIZ.onFail();
                    }
                }
            });
            try {
                DataSource dataSourceLIZIZ = LIZIZ(alphaVideoInfo);
                if (dataSourceLIZIZ != null) {
                    dataSourceLIZIZ.setLoop(z);
                    obj2 = dataSourceLIZIZ;
                } else {
                    obj2 = null;
                }
                Result.m1866constructorimpl(obj2);
                obj = obj2;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.ad.spl.co.vi.alpha.SplashAdAlphaVideoController", "attachView", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                obj = objCreateFailure2;
            }
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(obj);
            if (thM1869exceptionOrNullimpl2 != null) {
                SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("获取alpha video信息失败");
                sb2.append(thM1869exceptionOrNullimpl2.getMessage());
                SplashAdLogger.aLogE$default(splashAdLogger2, "getDataSource", StringBuilderCache.release(sb2), 0L, 4, null);
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj3 = obj;
            }
            DataSource dataSource = (DataSource) obj3;
            if (dataSource == null) {
                this.LIZIZ.onFail();
                return false;
            }
            c2354571GzU2.LJII(dataSource, false);
            c2354571GzU = c2354571GzU2;
        }
        this.LIZJ = c2354571GzU;
        return true;
    }
}
