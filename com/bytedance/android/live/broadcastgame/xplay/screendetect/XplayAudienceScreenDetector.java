package com.bytedance.android.live.broadcastgame.xplay.screendetect;

import X.AbstractC1478190oSc;
import X.C1478200oSd;
import X.C1478600oTH;
import X.C1478620oTJ;
import X.HandlerC1478590oTG;
import X.HandlerThreadC1478650oTM;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.xplay.screendetect.XplayAudienceScreenDetector;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayAudienceScreenDetector extends AbstractC1478190oSc {
    public static final /* synthetic */ int LJFF = 0;
    public HandlerThreadC1478650oTM LIZLLL;
    public HandlerC1478590oTG LJ;

    public final C1478600oTH LJI() {
        return this.LIZIZ.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0oTM, java.lang.Thread] */
    @Override // X.AbstractC1478190oSc
    public final void LJ() {
        if (!LJI().LIZJ()) {
            return;
        }
        LIZIZ("start black screen detect");
        ?? r0 = new TransmitHandlerThread() { // from class: X.0oTM
            public CallbackRunnable _d_p;

            @Override // android.os.HandlerThread
            public final void onLooperPrepared() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    final XplayAudienceScreenDetector xplayAudienceScreenDetector = this.b;
                    Looper looper = getLooper();
                    Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
                    xplayAudienceScreenDetector.getClass();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0oTG
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message msg) {
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (msg.what == 2) {
                                xplayAudienceScreenDetector.LIZIZ("receive msg, start detect");
                                try {
                                    xplayAudienceScreenDetector.LJII(this);
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.scr15.XplayAudienceScreenDetector$createHandler$1", "com_bytedance_android_live_broadcastgame_xplay_screendetect_XplayAudienceScreenDetector$createHandler$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                XplayAudienceScreenDetector xplayAudienceScreenDetector2 = xplayAudienceScreenDetector;
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    xplayAudienceScreenDetector2.getClass();
                                    xplayAudienceScreenDetector2.LIZJ("ttlive_xplay_audience_screen_detect", AbstractC1478190oSc.LIZ(xplayAudienceScreenDetector2, new ALambdaS899S0100000_15(thM1869exceptionOrNullimpl, 74)), new JSONObject(), new JSONObject());
                                }
                                sendEmptyMessageDelayed(2, xplayAudienceScreenDetector.LJI().LIZ());
                            }
                        }

                        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                        public final boolean sendMessageAtTime(Message msg, long j) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (msg.getCallback() != null) {
                                msg.getCallback().run();
                                return true;
                            }
                            return super.sendMessageAtTime(msg, j);
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "XplayAudienceScreenDetector_createHandler");
                    xplayAudienceScreenDetector.LJ = (HandlerC1478590oTG) transmitHandler;
                    HandlerC1478590oTG handlerC1478590oTG = this.b.LJ;
                    if (handlerC1478590oTG != null) {
                        handlerC1478590oTG.sendEmptyMessage(2);
                    }
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            {
                super("xplay_black_screen_detect");
            }
        };
        this.LIZLLL = r0;
        ThreadMethodProxy.start(r0);
        C1478620oTJ c1478620oTJ = C1478620oTJ.LIZ;
        XplayAudienceScreenDetector$onStart$2 xplayAudienceScreenDetector$onStart$2 = new XplayAudienceScreenDetector$onStart$2(this);
        c1478620oTJ.getClass();
        C1478620oTJ.LJFF = xplayAudienceScreenDetector$onStart$2;
    }

    @Override // X.AbstractC1478190oSc
    public final void LJFF() {
        LIZIZ("stop black screen detect");
        HandlerC1478590oTG handlerC1478590oTG = this.LJ;
        if (handlerC1478590oTG != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1478590oTG, null);
        }
        this.LJ = null;
        HandlerThreadC1478650oTM handlerThreadC1478650oTM = this.LIZLLL;
        if (handlerThreadC1478650oTM != null) {
            handlerThreadC1478650oTM.quit();
        }
        this.LIZLLL = null;
        C1478620oTJ.LIZ.getClass();
        Bitmap bitmap = C1478620oTJ.LIZLLL;
        if (bitmap != null) {
            bitmap.recycle();
        }
        C1478620oTJ.LIZLLL = null;
        C1478620oTJ.LJ = null;
        C1478620oTJ.LJFF = null;
    }

    public XplayAudienceScreenDetector(C1478200oSd c1478200oSd) {
        super(c1478200oSd);
    }

    public final void LJII(Handler handler) {
        Object renderView;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            renderView = currentClient.getRenderView();
        } else {
            renderView = null;
        }
        if (!(renderView instanceof SurfaceView)) {
            LIZIZ("not surface view");
            return;
        }
        LIZIZ("start detect");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1478620oTJ c1478620oTJ = C1478620oTJ.LIZ;
        SurfaceView surfaceView = (SurfaceView) renderView;
        float fLIZIZ = LJI().LIZIZ();
        boolean zLJFF = LJI().LJFF();
        final ALambdaS56S0100100_30 aLambdaS56S0100100_30 = new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 23);
        Bitmap.Config bitmapConfig = C1478620oTJ.LIZJ;
        c1478620oTJ.getClass();
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        Intrinsics.checkNotNullParameter(handler, "handler");
        boolean z = C1478620oTJ.LIZIZ;
        if (z) {
            int width = (int) (surfaceView.getWidth() * fLIZIZ);
            int height = (int) (surfaceView.getHeight() * fLIZIZ);
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = C1478620oTJ.LIZLLL;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null || !zLJFF || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() != width || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() != height || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig() != bitmapConfig || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                Bitmap bitmap = C1478620oTJ.LIZLLL;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, bitmapConfig);
                C1478620oTJ.LIZLLL = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "run(...)");
            }
            if (C1478620oTJ.LIZLLL(surfaceView)) {
                Surface surface = surfaceView.getHolder().getSurface();
                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0oTI
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        if (i == 0) {
                            C1478620oTJ.LIZ.getClass();
                            Function1<? super String, Unit> function1 = C1478620oTJ.LJFF;
                            if (function1 != null) {
                                function1.invoke("PixelCopy success");
                            }
                            aLambdaS56S0100100_30.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            return;
                        }
                        C1478620oTJ.LIZ.getClass();
                        Function1<? super String, Unit> function12 = C1478620oTJ.LJFF;
                        if (function12 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PixelCopy failed, errcode: ");
                            sb.append(i);
                            function12.invoke(StringBuilderCache.release(sb));
                        }
                        aLambdaS56S0100100_30.invoke(null);
                    }
                };
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    Object[] objArr = {surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, handler};
                    if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(-1929732853);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                PixelCopy.request(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, handler);
                return;
            }
            aLambdaS56S0100100_30.invoke(null);
            return;
        }
        Function1<? super String, Unit> function1 = C1478620oTJ.LJFF;
        if (function1 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("capture failed, sdkEnable: ");
            sb.append(z);
            sb.append(", surfaceValid: ");
            sb.append(C1478620oTJ.LIZLLL(surfaceView));
            function1.invoke(StringBuilderCache.release(sb));
        }
        aLambdaS56S0100100_30.invoke(null);
    }
}
