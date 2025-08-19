package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ODC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, Function1 function1) {
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
            try {
                LIZ(view, function1);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.opl.uti.OPlayerUtils", "sho6surbitsy", "java/lang/Throwable", ProfileManager.VERSION);
                if (function1 != null) {
                    function1.invoke(null);
                    return;
                }
                return;
            }
        }
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    public static void LIZ(View view, final Function1 function1) {
        SurfaceHolder holder;
        Surface surface;
        if (view instanceof KeepSurfaceTextureView) {
            if (function1 != null) {
                function1.invoke(((TextureView) view).getBitmap());
                return;
            }
            return;
        }
        if (!(view instanceof SurfaceView)) {
            return;
        }
        SurfaceView surfaceView = (SurfaceView) view;
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (surfaceView.getWidth() / 2.0d), (int) (surfaceView.getHeight() / 2.0d), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        if (Build.VERSION.SDK_INT >= 24 && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.069E
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    if (i == 0) {
                        Function1<Bitmap, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            return;
                        }
                        return;
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    Function1<Bitmap, Unit> function13 = function1;
                    if (function13 == null) {
                        return;
                    }
                    function13.invoke(null);
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "OPlayerUtils_shotSurfaceBitmap");
            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                Object[] objArr = {surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler};
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                    extraInfo.setHashTokenValue(396129261);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            PixelCopy.request(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
            return;
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(null);
    }
}
