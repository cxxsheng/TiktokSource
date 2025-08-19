package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903690ZQm {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Bitmap LIZ(IRenderView renderView, ILivePlayerClient iLivePlayerClient) {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if ((renderView instanceof SurfaceRenderView) && Build.VERSION.SDK_INT >= 24 && (holder = (surfaceView = (SurfaceView) renderView).getHolder()) != null && holder.getSurface() != null && holder.getSurface().isValid()) {
            int width = surfaceView.getWidth();
            int height = surfaceView.getHeight();
            if (width > 0 && height > 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Surface surface = holder.getSurface();
                PixelCopyOnPixelCopyFinishedListenerC903700ZQn pixelCopyOnPixelCopyFinishedListenerC903700ZQn = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ZQn
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                    }
                };
                final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.02VT
                    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                    public final boolean sendMessageAtTime(Message msg, long j) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Runnable callback = msg.getCallback();
                        if (callback != null) {
                            callback.run();
                            return true;
                        }
                        return true;
                    }
                };
                QmiHandler.setName2(transmitHandler, "SurfaceShotUtils_getSurfaceViewCurRenderBitmapSync");
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    Object[] objArr = {surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, pixelCopyOnPixelCopyFinishedListenerC903700ZQn, transmitHandler};
                    if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(-916921622);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        }
                    }
                }
                PixelCopy.request(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, pixelCopyOnPixelCopyFinishedListenerC903700ZQn, transmitHandler);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
        }
        if (iLivePlayerClient != null) {
            return iLivePlayerClient.getBitmap();
        }
        return null;
    }
}
