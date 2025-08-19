package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitABV2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DragExitLocationOpt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0OD5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OD5 implements C1BHR {
    public final View LIZ;
    public final InterfaceC1684230tow LIZIZ;
    public Bitmap LIZJ;
    public Rect LIZLLL;

    @Override // X.C1BHR
    public final View LIZLLL() {
        return this.LIZ;
    }

    @Override // X.C1BHR
    public final boolean LIZ() {
        return this.LIZ.isAttachedToWindow();
    }

    @Override // X.C1BHR
    public final Activity getActivity() {
        return (Activity) this.LIZ.getContext();
    }

    @Override // X.C1BHR
    public final boolean LIZIZ() {
        if (DetailDragExitABV2.LIZ().LIZ() && Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    @Override // X.C1BHR
    public final Rect LJ() {
        Rect rect = this.LIZLLL;
        if (rect != null) {
            Intrinsics.checkNotNull(rect);
            return rect;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.LIZ.getWidth() + i, iArr[1] + this.LIZ.getHeight());
    }

    @Override // X.C1BHR
    public final void LJI() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null && interfaceC1684230tow.LIZJ() != null) {
            this.LIZJ = null;
        } else {
            this.LIZJ = LJII();
        }
        Lazy lazy = DragExitLocationOpt.LIZ;
        if (((Boolean) DragExitLocationOpt.LIZ.getValue()).booleanValue()) {
            this.LIZLLL = null;
            this.LIZLLL = LJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    @Override // X.C1BHR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap LIZJ() throws java.lang.InterruptedException {
        /*
            r22 = this;
            android.app.Activity r0 = r22.getActivity()
            r13 = 0
            if (r0 == 0) goto Lf8
            android.view.Window r7 = r0.getWindow()
            if (r7 == 0) goto Lf8
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r7)
            if (r1 == 0) goto Lf8
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r12 == 0) goto Lf8
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r7)
            java.lang.String r0 = "getDecorView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r2 = r1.getWidth()
            int r1 = r1.getHeight()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)
            java.lang.String r4 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            r11 = 1
            r8.element = r11
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            r3 = 0
            if (r1 < r0) goto Lc6
            java.util.concurrent.CountDownLatch r6 = new java.util.concurrent.CountDownLatch
            r6.<init>(r11)
            X.0OD6 r2 = new X.0OD6
            r2.<init>()
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "SurfaceSlidesAnimModelProvider_getActivityBitmap"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            java.lang.Class<android.view.PixelCopy> r0 = android.view.PixelCopy.class
            r10 = 102104(0x18ed8, float:1.43078E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r10, r0)
            if (r0 != 0) goto Lad
            r0 = 4
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r3] = r7
            r9[r11] = r5
            r0 = 2
            r9[r0] = r2
            r0 = 3
            r9[r0] = r1
            java.lang.Class<android.view.PixelCopy> r0 = android.view.PixelCopy.class
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r10, r0, r9)
            if (r0 != 0) goto Lad
            com.bytedance.helios.statichook.api.HeliosApiHook r14 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r14.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r0 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r10 = "(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V"
            r0.<init>(r3, r10)
            r10 = 1529673182(0x5b2cf5de, float:4.868403E16)
            r0.setHashTokenValue(r10)
            r0.psm = r3
            r15 = 102104(0x18ed8, float:1.43078E-40)
            java.lang.String r16 = "android/view/PixelCopy"
            java.lang.String r17 = "request"
            java.lang.Class<android.view.PixelCopy> r18 = android.view.PixelCopy.class
            java.lang.String r20 = "void"
            r19 = r9
            r21 = r0
            com.bytedance.helios.statichook.api.Result r0 = r14.preInvoke(r15, r16, r17, r18, r19, r20, r21)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lad
            goto Lb0
        Lad:
            android.view.PixelCopy.request(r7, r5, r2, r1)
        Lb0:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> Lb8
            r0 = 500(0x1f4, double:2.47E-321)
            r6.await(r0, r2)     // Catch: java.lang.Exception -> Lb8
            goto Lc6
        Lb8:
            r7 = move-exception
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ml.vi.cha1.ro.sur8"
            java.lang.String r0 = "gacbit"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r6, r2)
            r8.element = r3
        Lc6:
            boolean r0 = r8.element
            if (r0 != 0) goto Lcb
            return r13
        Lcb:
            int r1 = r12.getWidth()
            int r0 = r5.getWidth()
            int r2 = java.lang.Math.min(r1, r0)
            int r1 = r12.getHeight()
            int r0 = r5.getHeight()
            int r1 = java.lang.Math.min(r1, r0)
            int r0 = r5.getHeight()
            if (r1 != r0) goto Lf0
            int r0 = r5.getWidth()
            if (r2 != r0) goto Lf0
            return r5
        Lf0:
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r5, r3, r3, r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        Lf8:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OD5.LIZJ():android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BHR
    public final Bitmap LJFF() throws InterruptedException {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        Bitmap bitmap = this.LIZJ;
        if (bitmap != null) {
            return bitmap;
        }
        InterfaceC1684230tow interfaceC1684230tow = this.LIZIZ;
        if (interfaceC1684230tow != null) {
            interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ();
        } else {
            interfaceC1684120tolLIZJ = null;
        }
        if (interfaceC1684120tolLIZJ != null) {
            try {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                interfaceC1684120tolLIZJ.LIZLLL(new ALambdaS482S0200000_9(objectRef, (Ref.ObjectRef<Bitmap>) countDownLatch, (CountDownLatch) 43));
                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
                Bitmap bitmap2 = (Bitmap) objectRef.element;
                if (bitmap2 == null) {
                    return null;
                }
                int height = bitmap2.getHeight() - this.LIZ.getHeight();
                int width = bitmap2.getWidth() - this.LIZ.getWidth();
                if (height > 0 || width > 0) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, width / 2, height / 2, this.LIZ.getWidth(), this.LIZ.getHeight());
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                return bitmap2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ro.sur8", "gsurbit", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("InnerAnimStore", "getCardBitmap fail", e);
                return null;
            }
        }
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
            return null;
        }
        return LJII();
    }

    public final Bitmap LJII() {
        float dp;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.LIZ.getWidth(), this.LIZ.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        if (CardUIOpt2.LIZ()) {
            dp = UtilityKotlinExtentionsKt.getDp(4);
        } else {
            dp = UtilityKotlinExtentionsKt.getDp(8);
        }
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, this.LIZ.getWidth(), this.LIZ.getHeight());
        if (DetailDragExitABV2.LIZ().LJI()) {
            path.addRoundRect(rectF, new float[]{dp, dp, dp, dp, dp, dp, dp, dp}, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, new float[]{dp, dp, dp, dp, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        }
        canvas.clipPath(path);
        this.LIZ.draw(canvas);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCardBitmapInternal cost: ");
        sb.append(jCurrentTimeMillis2);
        sb.append("  ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        Log.e("InnerAnimStore", StringBuilderCache.release(sb));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public C0OD5(View view, InterfaceC1684230tow interfaceC1684230tow) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = interfaceC1684230tow;
    }
}
