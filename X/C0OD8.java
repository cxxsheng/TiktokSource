package X;

import android.graphics.Bitmap;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.api.video.CopyBitmapFromSurfaceListener;
import com.bytedance.android.shopping.api.video.CropParam;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.crash.Ensure;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OD8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OD8 implements IECVideoViewHelper {
    public final ViewGroup LIZ;
    public final String LIZIZ;
    public ScaleType LIZJ;
    public CropParam LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final ScaleType getScaleType() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final Pair<Integer, Integer> LJFF() {
        return TuplesKt.to(Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIIIZZ));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final Surface getSurface() {
        C0ODB c0odb;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, 0);
        if (!(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0ODB) || (c0odb = (C0ODB) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == null) {
            return null;
        }
        return c0odb.getRelatedSurfaceHolder().getSurface();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final TextureView getTextureView() {
        C0ODB c0odb;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, 0);
        if (!(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0ODB) || (c0odb = (C0ODB) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == null) {
            return null;
        }
        View view = c0odb.getRelatedSurfaceHolder().getView();
        if (!(view instanceof TextureView)) {
            return null;
        }
        return (TextureView) view;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final CropParam LJ() {
        int i;
        int i2;
        CropParam cropParam = this.LIZLLL;
        if (cropParam == null || (i = this.LJI) <= 0 || (i2 = this.LJII) <= 0) {
            return null;
        }
        float f = i2 * cropParam.LIZ;
        float f2 = i * cropParam.LIZLLL;
        CropParam cropParam2 = new CropParam(-f, i - f2, i2 - f, -f2);
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCorpParams: ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append(cropParam2);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
        return cropParam2;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final void LJII(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final void LJI(boolean z) {
        if (!z) {
            return;
        }
        this.LIZ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0OD9
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                final ViewTreeObserver viewTreeObserver = this.a.LIZ.getViewTreeObserver();
                final C0OD8 c0od8 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1R
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        C0OD8 c0od82 = c0od8;
                        c0od82.LJIIIIZZ = c0od82.LIZ.getMeasuredHeight();
                        C0OD8 c0od83 = c0od8;
                        c0od83.LJIIIZ = c0od83.LIZ.getMeasuredWidth();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076940e1R.class.getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i + 1;
                            if (i % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return false;
                    }
                });
            }
        });
    }

    public C0OD8(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoViewHandler#");
        sb.append(hashCode());
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = ScaleType.CENTER_CROP;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final void LIZJ(final CopyBitmapFromSurfaceListener callback) {
        Object obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, 0);
        if ((objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0ODB) && (obj = (C0ODB) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            if (obj instanceof TextureView) {
                callback.onFinish(((TextureView) obj).getBitmap());
                return;
            }
            if (!(obj instanceof SurfaceView)) {
                return;
            }
            View view = (View) obj;
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.LIZ.getContext().getResources().getDisplayMetrics(), view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            SurfaceView surfaceView = (SurfaceView) obj;
            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ODA
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    if (i == 0) {
                        callback.onFinish(bitmapCreateBitmap);
                    } else {
                        bitmapCreateBitmap.recycle();
                        callback.onFinish(null);
                    }
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ECVideoViewHelper_getBitmap");
            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                Object[] objArr = {surfaceView, bitmapCreateBitmap, onPixelCopyFinishedListener, transmitHandler};
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                    extraInfo.setHashTokenValue(654134494);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            PixelCopy.request(surfaceView, bitmapCreateBitmap, onPixelCopyFinishedListener, transmitHandler);
            return;
        }
        callback.onFinish(null);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final void setVideoSize(int i, int i2) {
        this.LJ = i;
        this.LJFF = i2;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    public final void LIZ(ScaleType scaleType, CropParam cropParam) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.LIZJ = scaleType;
        this.LIZLLL = cropParam;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:10:0x0014, B:15:0x0026, B:21:0x0032, B:20:0x0030, B:23:0x0043, B:24:0x0048, B:25:0x0049), top: B:30:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030 A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:10:0x0014, B:15:0x0026, B:21:0x0032, B:20:0x0030, B:23:0x0043, B:24:0x0048, B:25:0x0049), top: B:30:0x000d }] */
    @Override // com.bytedance.android.shopping.api.video.IECVideoViewHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZLLL(int r8, int r9) {
        /*
            r7 = this;
            int r1 = r7.LJ
            r6 = 0
            if (r1 < 0) goto L62
            int r0 = r7.LJFF
            if (r0 < 0) goto L62
            float r5 = (float) r9
            float r4 = (float) r8
            float r3 = r5 / r4
            if (r9 <= 0) goto L49
            if (r8 <= 0) goto L49
            float r2 = (float) r1
            float r0 = (float) r0
            float r2 = r2 / r0
            com.bytedance.android.shopping.api.video.ScaleType r0 = r7.LIZJ     // Catch: java.lang.Exception -> L53
            int[] r1 = X.C0NIJ.LIZ     // Catch: java.lang.Exception -> L53
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L53
            r1 = r1[r0]     // Catch: java.lang.Exception -> L53
            r0 = 1
            if (r1 == r0) goto L22
            goto L29
        L22:
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto L30
        L26:
            float r4 = r4 * r2
            int r9 = (int) r4     // Catch: java.lang.Exception -> L53
            goto L32
        L29:
            r0 = 2
            if (r1 != r0) goto L43
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto L26
        L30:
            float r5 = r5 / r2
            int r8 = (int) r5     // Catch: java.lang.Exception -> L53
        L32:
            r7.LJI = r8     // Catch: java.lang.Exception -> L53
            r7.LJII = r9     // Catch: java.lang.Exception -> L53
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> L53
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Exception -> L53
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Exception -> L53
            return r0
        L43:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L53
            r0.<init>()     // Catch: java.lang.Exception -> L53
            throw r0     // Catch: java.lang.Exception -> L53
        L49:
            com.bytedance.android.ec.sdk.helper.ECALogService r2 = com.bytedance.android.ec.sdk.helper.ECALogService.INSTANCE     // Catch: java.lang.Exception -> L53
            java.lang.String r1 = r7.LIZIZ     // Catch: java.lang.Exception -> L53
            java.lang.String r0 = "Can't adjust surface size according Video height&width."
            r2.logWARN(r1, r0)     // Catch: java.lang.Exception -> L53
            return r6
        L53:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.hos1.sim16.ecv7"
            java.lang.String r0 = "gvidis1wh"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L62:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OD8.LIZLLL(int, int):kotlin.Pair");
    }
}
