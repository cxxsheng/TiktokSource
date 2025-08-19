package X;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.12TA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TA {
    public static final Object LIZ = new Object();

    public static void LIZ(Surface surface, Bitmap bitmap, C12TD c12td, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, c12td, transmitHandler);
            return;
        }
        Object[] objArr = {surface, bitmap, c12td, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, c12td, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(1202342995);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, c12td, transmitHandler);
    }

    public static SurfaceView LIZIZ(View view) {
        if (view instanceof SurfaceView) {
            return (SurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    SurfaceView surfaceViewLIZIZ = LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    if (surfaceViewLIZIZ != null) {
                        return surfaceViewLIZIZ;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static Bitmap LIZJ(final WorldActivity worldActivity, final Boolean bool) {
        Bitmap bitmap;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("SnapshotManager", "generateCacheSnapshot activity:" + worldActivity);
        Object obj = LIZ;
        synchronized (obj) {
            final Bitmap[] bitmapArr = {null};
            HamletPool.LIZJ(new Runnable() { // from class: X.12TB
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
                /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r2v3, types: [X.12TD] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r12 = this;
                        android.app.Activity r8 = r1
                        java.lang.Boolean r9 = r2
                        android.graphics.Bitmap[] r5 = r3
                        android.view.Window r0 = r8.getWindow()
                        android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
                        android.view.ViewGroup r6 = (android.view.ViewGroup) r6
                        r3 = 0
                        android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r6, r3)
                        if (r0 == 0) goto L18
                        r6 = r0
                    L18:
                        int r2 = r6.getMeasuredWidth()
                        int r1 = r6.getMeasuredHeight()
                        r7 = 0
                        if (r2 <= 0) goto L37
                        if (r1 <= 0) goto L37
                        android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L34
                        android.graphics.Bitmap r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)     // Catch: java.lang.Throwable -> L34
                        android.graphics.Canvas r0 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L39
                        r0.<init>(r4)     // Catch: java.lang.Throwable -> L39
                        r6.draw(r0)     // Catch: java.lang.Throwable -> L39
                        goto L5a
                    L34:
                        r10 = move-exception
                        r4 = r7
                        goto L3a
                    L37:
                        r4 = r7
                        goto L5a
                    L39:
                        r10 = move-exception
                    L3a:
                        java.lang.String r11 = "c.s.a.u.aw.ham.im.scr.SnapshotManager"
                        java.lang.String r2 = "lambda$generateSurfaceSnapshot$1"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r11, r2, r1, r0)
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
                        java.lang.String r2 = "SnapshotManager"
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        java.lang.String r0 = "generateCacheSnapshot error:"
                        r1.<init>(r0)
                        r1.append(r10)
                        java.lang.String r0 = r1.toString()
                        com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZIZ(r2, r0)
                    L5a:
                        boolean r0 = r9.booleanValue()
                        if (r0 == 0) goto Lda
                        android.view.SurfaceView r3 = X.C12TA.LIZIZ(r6)
                        X.12TC r6 = new X.12TC
                        r6.<init>(r4, r8, r5)
                        java.lang.String r5 = "SnapshotManager"
                        if (r3 != 0) goto L76
                        java.lang.String r0 = "generateSurfaceSnapshot view is null"
                        com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r5, r0)
                        r6.LIZ(r7)
                        return
                    L76:
                        android.view.SurfaceHolder r0 = r3.getHolder()     // Catch: java.lang.Throwable -> Lc5
                        android.view.Surface r4 = r0.getSurface()     // Catch: java.lang.Throwable -> Lc5
                        if (r4 == 0) goto Lbc
                        boolean r0 = r4.isValid()     // Catch: java.lang.Throwable -> Lc5
                        if (r0 == 0) goto Lbc
                        int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lc5
                        r0 = 24
                        if (r1 >= r0) goto L95
                        java.lang.String r0 = "generateSurfaceSnapshot sdk is less than N"
                        com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r5, r0)     // Catch: java.lang.Throwable -> Lc5
                        r6.LIZ(r7)     // Catch: java.lang.Throwable -> Lc5
                        return
                    L95:
                        int r2 = r3.getWidth()     // Catch: java.lang.Throwable -> Lc5
                        int r1 = r3.getHeight()     // Catch: java.lang.Throwable -> Lc5
                        android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> Lc5
                        android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)     // Catch: java.lang.Throwable -> Lc5
                        X.12TD r2 = new X.12TD     // Catch: java.lang.Throwable -> Lc5
                        r2.<init>()     // Catch: java.lang.Throwable -> Lc5
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler     // Catch: java.lang.Throwable -> Lc5
                        android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> Lc5
                        r1.<init>(r0)     // Catch: java.lang.Throwable -> Lc5
                        java.lang.String r0 = "SnapshotManager_generateSurfaceSnapshot"
                        com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)     // Catch: java.lang.Throwable -> Lc5
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1     // Catch: java.lang.Throwable -> Lc5
                        X.C12TA.LIZ(r4, r3, r2, r1)     // Catch: java.lang.Throwable -> Lc5
                        return
                    Lbc:
                        java.lang.String r0 = "generateSurfaceSnapshot surface is null"
                        com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r5, r0)     // Catch: java.lang.Throwable -> Lc5
                        r6.LIZ(r7)     // Catch: java.lang.Throwable -> Lc5
                        return
                    Lc5:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.ham.im.scr.SnapshotManager"
                        java.lang.String r0 = "generateSurfaceSnapshot"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.String r0 = "generateSurfaceSnapshot error:${e}"
                        com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZIZ(r5, r0)
                        r6.LIZ(r7)
                        return
                    Lda:
                        java.lang.Object r1 = X.C12TA.LIZ
                        monitor-enter(r1)
                        r5[r3] = r4     // Catch: java.lang.Throwable -> Le4
                        r1.notifyAll()     // Catch: java.lang.Throwable -> Le4
                        monitor-exit(r1)     // Catch: java.lang.Throwable -> Le4
                        return
                    Le4:
                        r0 = move-exception
                        monitor-exit(r1)     // Catch: java.lang.Throwable -> Le4
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C12TB.run():void");
                }
            });
            try {
                obj.wait();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.scr.SnapshotManager", "generateSurfaceSnapshot", "java/lang/InterruptedException", ProfileManager.VERSION);
                Lazy lazy2 = LogUtil.LIZ;
                LogUtil.LIZJ("SnapshotManager", "generateCacheSnapshot", e);
            }
            bitmap = bitmapArr[0];
        }
        return bitmap;
    }

    public static File LIZLLL(WorldActivity worldActivity, String str, byte[] bArr) {
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        File file = new File(HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA), str);
        try {
            C0HPZ.LJ(file.getAbsolutePath(), bArr);
            return file;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.scr.SnapshotManager", "saveSnapshotFile", "java/io/IOException", ProfileManager.VERSION);
            LogUtil.LIZJ("SnapshotManager", "saveSnapshotFile fail", e);
            return null;
        }
    }
}
