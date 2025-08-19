package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.IAppMonitorAbility;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WV5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WV5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Window window, Rect rect, Bitmap bitmap, C0WV6 c0wv6, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, c0wv6, transmitHandler);
            return;
        }
        Object[] objArr = {window, rect, bitmap, c0wv6, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, c0wv6, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-170931942);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, c0wv6, transmitHandler);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [X.0WV6] */
    @JvmStatic
    public static final void LIZ(final C0WV7 callback) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNullParameter(callback, "callback");
        CrashlyticsWrapper.log("ScreenShotUtils", "capture decor view");
        IAppMonitorAbility iAppMonitorAbilityLIZJ = AppMonitorAbility.LIZJ();
        Intrinsics.checkNotNull(iAppMonitorAbilityLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppMonitorAbility");
        Activity currentActivity = iAppMonitorAbilityLIZJ.getCurrentActivity();
        if (currentActivity != null) {
            if (currentActivity.getWindow() == null) {
                CrashlyticsWrapper.log("ScreenShotUtils", "window is null");
            }
            Window window = currentActivity.getWindow();
            if (window != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                if (Build.VERSION.SDK_INT >= 26) {
                    CrashlyticsWrapper.log("ScreenShotUtils", "capture view with pixel copy");
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight(), Bitmap.Config.ARGB_8888, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iArr);
                    try {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        int i = iArr[0];
                        Rect rect = new Rect(i, iArr[1], viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + i, iArr[1] + viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
                        ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0WV6
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i2) {
                                C0WV7 c0wv7 = callback;
                                Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                                long j = jCurrentTimeMillis;
                                if (i2 != 0) {
                                    CrashlyticsWrapper.log("ScreenShotUtils", "capture view with pixel copy failed");
                                    c0wv7.onFailure();
                                } else {
                                    CrashlyticsWrapper.log("ScreenShotUtils", "capture view with pixel copy success");
                                    c0wv7.onSuccess(bitmap);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("capture view cost ");
                                sb.append(System.currentTimeMillis() - j);
                                sb.append(" ms");
                                CrashlyticsWrapper.log("ScreenShotUtils", StringBuilderCache.release(sb));
                            }
                        };
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ScreenShotUtils_captureViewUsingPixelCopy");
                        LIZIZ(window, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, r2, transmitHandler);
                        return;
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.scr.ScreenShotUtils", "capvusipixcop", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        callback.onFailure();
                        CrashlyticsWrapper.logException(e);
                        return;
                    }
                }
                CrashlyticsWrapper.log("ScreenShotUtils", "capture view with drawing cache");
                boolean zIsDrawingCacheEnabled = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isDrawingCacheEnabled();
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
                Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache();
                if (drawingCache != null && !drawingCache.isRecycled()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.destroyDrawingCache();
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    CrashlyticsWrapper.log("ScreenShotUtils", "capture view with drawing cache success");
                    callback.onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                } else {
                    CrashlyticsWrapper.log("ScreenShotUtils", "capture view with drawing cache failed");
                    callback.onFailure();
                }
            }
        }
    }
}
