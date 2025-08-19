package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance;

import X.C1680720tjH;
import X.C1680890tjY;
import X.PixelCopyOnPixelCopyFinishedListenerC1680900tjZ;
import Y.AConsumerS120S0100000_33;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class DirectPlayCGUiManager {
    public final DirectPlayCGCardViewModel LIZ;
    public final C1680720tjH LIZIZ;
    public final IXPlayApiForLive LIZJ;
    public final PublishSubject<Bitmap> LIZLLL;
    public final CompositeDisposable LJ;
    public volatile Bitmap LJFF;

    public static void LIZ(SurfaceView surfaceView, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1680900tjZ pixelCopyOnPixelCopyFinishedListenerC1680900tjZ, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1680900tjZ, transmitHandler);
            return;
        }
        Object[] objArr = {surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1680900tjZ, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1680900tjZ, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-523923183);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1680900tjZ, transmitHandler);
    }

    public final void LIZIZ() throws JSONException {
        LJ(new ALambdaS906S0100000_22(this, 50), true);
    }

    public static Triple LIZLLL(float[] fArr) {
        float f = 100;
        return new Triple(Integer.valueOf((int) ((fArr[0] * 360) + 0.5f)), Integer.valueOf((int) ((fArr[1] * f) + 0.5f)), Integer.valueOf((int) ((fArr[2] * f) + 0.5f)));
    }

    public static SurfaceView LJI(View view) {
        if (view instanceof SurfaceView) {
            return (SurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof SurfaceView) {
                    return (SurfaceView) childAt;
                }
                Intrinsics.checkNotNull(childAt);
                SurfaceView surfaceViewLJI = LJI(childAt);
                if (surfaceViewLJI != null) {
                    return surfaceViewLJI;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJFF(android.graphics.Bitmap r8) {
        /*
            if (r8 != 0) goto L5
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            return r0
        L5:
            X.1DdC r3 = X.C2264311DdC.LIZIZ
            android.graphics.Rect r2 = new android.graphics.Rect
            int r1 = r8.getWidth()
            int r0 = r8.getHeight()
            r5 = 0
            r2.<init>(r5, r5, r1, r0)
            r4 = 4
            r0 = 1
            int r0 = r3.LJIILJJIL(r8, r2, r0)
            int r3 = android.graphics.Color.red(r0)
            int r2 = android.graphics.Color.green(r0)
            int r1 = android.graphics.Color.blue(r0)
            r0 = 3
            float[] r6 = new float[r0]
            com.bytedance.ies.ugc.aha.util.ColorUtils.RGBtoHSB(r3, r2, r1, r6)
            kotlin.Triple r1 = LIZLLL(r6)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r7 = r0.intValue()
            java.lang.Object r0 = r1.getThird()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            r1 = 45
            r8 = 15
            if (r8 > r3) goto L97
            if (r3 < r1) goto L5f
            r0 = 195(0xc3, float:2.73E-43)
            if (r0 > r3) goto L88
            r0 = 210(0xd2, float:2.94E-43)
            if (r3 >= r0) goto L8e
        L5f:
            r4 = -4
        L60:
            r0 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r2 = (double) r2
            double r2 = r2 * r0
            r0 = 50
            double r0 = (double) r0
            double r2 = r2 + r0
            double r0 = (double) r4
            double r2 = r2 + r0
            int r4 = (int) r2
            if (r7 <= r8) goto L7b
            r0 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r2 = (double) r7
            double r2 = r2 * r0
            r0 = 5
            double r0 = (double) r0
            double r2 = r2 + r0
            int r7 = (int) r2
        L7b:
            r3 = r6[r5]
            float r2 = (float) r7
            r1 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r1
            float r0 = (float) r4
            float r0 = r0 / r1
            int r0 = com.bytedance.ies.ugc.aha.util.ColorUtils.HSBtoRGB(r3, r2, r0)
            return r0
        L88:
            if (r1 > r3) goto L97
            if (r3 >= r0) goto L8e
            r4 = -8
            goto L60
        L8e:
            r0 = 225(0xe1, float:3.15E-43)
            if (r0 > r3) goto L97
            r0 = 255(0xff, float:3.57E-43)
            if (r3 >= r0) goto L97
            goto L60
        L97:
            r4 = 0
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGUiManager.LJFF(android.graphics.Bitmap):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(android.graphics.Bitmap r7, boolean r8) {
        /*
            if (r7 != 0) goto L5
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            return r0
        L5:
            X.1DdC r3 = X.C2264311DdC.LIZIZ
            android.graphics.Rect r2 = new android.graphics.Rect
            int r1 = r7.getWidth()
            int r0 = r7.getHeight()
            r5 = 0
            r2.<init>(r5, r5, r1, r0)
            r4 = 4
            r0 = 1
            int r0 = r3.LJIILJJIL(r7, r2, r0)
            if (r8 == 0) goto L89
            int r3 = android.graphics.Color.red(r0)
            int r2 = android.graphics.Color.green(r0)
            int r1 = android.graphics.Color.blue(r0)
            r0 = 3
            float[] r6 = new float[r0]
            com.bytedance.ies.ugc.aha.util.ColorUtils.RGBtoHSB(r3, r2, r1, r6)
            kotlin.Triple r1 = LIZLLL(r6)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r7 = r0.intValue()
            java.lang.Object r0 = r1.getThird()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            r1 = 45
            r8 = 15
            if (r8 > r3) goto L99
            if (r3 < r1) goto L61
            r0 = 195(0xc3, float:2.73E-43)
            if (r0 > r3) goto L8a
            r0 = 210(0xd2, float:2.94E-43)
            if (r3 >= r0) goto L90
        L61:
            r4 = -4
        L62:
            r0 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            double r2 = (double) r2
            double r2 = r2 * r0
            r0 = 50
            double r0 = (double) r0
            double r2 = r2 + r0
            double r0 = (double) r4
            double r2 = r2 + r0
            int r4 = (int) r2
            if (r7 <= r8) goto L7d
            r0 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r2 = (double) r7
            double r2 = r2 * r0
            r0 = 5
            double r0 = (double) r0
            double r2 = r2 + r0
            int r7 = (int) r2
        L7d:
            r3 = r6[r5]
            float r2 = (float) r7
            r1 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r1
            float r0 = (float) r4
            float r0 = r0 / r1
            int r0 = com.bytedance.ies.ugc.aha.util.ColorUtils.HSBtoRGB(r3, r2, r0)
        L89:
            return r0
        L8a:
            if (r1 > r3) goto L99
            if (r3 >= r0) goto L90
            r4 = -8
            goto L62
        L90:
            r0 = 225(0xe1, float:3.15E-43)
            if (r0 > r3) goto L99
            r0 = 255(0xff, float:3.57E-43)
            if (r3 >= r0) goto L99
            goto L62
        L99:
            r4 = 0
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGUiManager.LIZJ(android.graphics.Bitmap, boolean):int");
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [X.0tjZ] */
    public final void LJ(final Function1 onCaptureResult, boolean z) throws JSONException {
        String aid;
        Intrinsics.checkNotNullParameter(onCaptureResult, "onCaptureResult");
        IXPlayApiForLive iXPlayApiForLive = this.LIZJ;
        if (iXPlayApiForLive != null && iXPlayApiForLive.hasInit()) {
            View view = this.LIZJ.getView();
            if (view == null) {
                onCaptureResult.invoke(this.LJFF);
                return;
            }
            GameInfo gameInfo = this.LIZIZ.LIZJ.getGameInfo();
            Aweme aweme = this.LIZIZ.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            JSONObject jSONObjectLIZ = C1680890tjY.LIZ(gameInfo);
            try {
                Result.m1866constructorimpl(jSONObjectLIZ.put("aweme_id", aid));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "modir1plcarcapst", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LiveTracingMonitor.LIZLLL("ttlive_cg_capture_feed_tap_start", LiveTracingMonitor.EventModule.CLOUD_GAME, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObjectLIZ, new JSONObject(), new JSONObject());
            SurfaceView surfaceViewLJI = LJI(view);
            if (surfaceViewLJI != null && Build.VERSION.SDK_INT >= 24) {
                if (surfaceViewLJI.getHolder().getSurface().isValid()) {
                    try {
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(surfaceViewLJI.getWidth(), surfaceViewLJI.getHeight(), Bitmap.Config.RGB_565);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        ?? r4 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0tjZ
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i) {
                                String aid3;
                                String aid4 = null;
                                if (i == 0) {
                                    Bitmap bitmap = this.LIZ.LJFF;
                                    if (bitmap != null && !bitmap.isRecycled()) {
                                        bitmap.recycle();
                                    }
                                    this.LIZ.LJFF = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    onCaptureResult.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    GameInfo gameInfo2 = this.LIZ.LIZIZ.LIZJ.getGameInfo();
                                    Aweme aweme2 = this.LIZ.LIZIZ.LIZIZ;
                                    if (aweme2 != null) {
                                        aid3 = aweme2.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    C1680890tjY.LIZIZ(true, null, gameInfo2, aid3);
                                    return;
                                }
                                C1EWE.LIZIZ(6, "DirectPlayCGUiManager", "capture failed ->>>");
                                onCaptureResult.invoke(this.LIZ.LJFF);
                                GameInfo gameInfo3 = this.LIZ.LIZIZ.LIZJ.getGameInfo();
                                Aweme aweme3 = this.LIZ.LIZIZ.LIZIZ;
                                if (aweme3 != null) {
                                    aid4 = aweme3.getAid();
                                }
                                C1680890tjY.LIZIZ(false, "调用API失败", gameInfo3, aid4);
                            }
                        };
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "DirectPlayCGUiManager_getGameScreenShot");
                        LIZ(surfaceViewLJI, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r4, transmitHandler);
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.clo1.fee7.ins2.ins3.dir7", "ggascrsho6", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("遇到错误：");
                        sb.append(th2.getMessage());
                        String strRelease = StringBuilderCache.release(sb);
                        GameInfo gameInfo2 = this.LIZIZ.LIZJ.getGameInfo();
                        Aweme aweme2 = this.LIZIZ.LIZIZ;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        }
                        C1680890tjY.LIZIZ(false, strRelease, gameInfo2, aid2);
                        return;
                    }
                }
                if (z) {
                    ThreadUtils.LIZJ(800L, new Runnable() { // from class: X.0tja
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            this.a.LJ(onCaptureResult, false);
                        }
                    });
                    return;
                }
                onCaptureResult.invoke(this.LJFF);
                GameInfo gameInfo3 = this.LIZIZ.LIZJ.getGameInfo();
                Aweme aweme3 = this.LIZIZ.LIZIZ;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                }
                C1680890tjY.LIZIZ(false, "surface不合法", gameInfo3, aid2);
                return;
            }
            onCaptureResult.invoke(this.LJFF);
            GameInfo gameInfo4 = this.LIZIZ.LIZJ.getGameInfo();
            Aweme aweme4 = this.LIZIZ.LIZIZ;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            }
            C1680890tjY.LIZIZ(false, "获取SurfaceView失败", gameInfo4, aid2);
            return;
        }
        onCaptureResult.invoke(this.LJFF);
    }

    public DirectPlayCGUiManager(DirectPlayCGCardViewModel directPlayCGCardViewModel, C1680720tjH feedPlayContext, IXPlayApiForLive iXPlayApiForLive) {
        Intrinsics.checkNotNullParameter(feedPlayContext, "feedPlayContext");
        this.LIZ = directPlayCGCardViewModel;
        this.LIZIZ = feedPlayContext;
        this.LIZJ = iXPlayApiForLive;
        PublishSubject<Bitmap> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJ = compositeDisposable;
        DisposableKt.bind(publishSubjectCreate.subscribeOn(Schedulers.computation()).observeOn(Schedulers.computation()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 1), 1)), compositeDisposable);
    }
}
