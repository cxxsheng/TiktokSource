package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903740ZQr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function1 sysCallback) {
        IRenderView renderView;
        Object renderView2;
        TextureView textureView;
        Object renderView3;
        SurfaceView surfaceView;
        SurfaceHolder holder;
        Intrinsics.checkNotNullParameter(sysCallback, "sysCallback");
        ILivePlayerClient iLivePlayerClientCurrentClient = AnonymousClass0701.LJIILL().currentClient();
        Bitmap bitmap = null;
        if (iLivePlayerClientCurrentClient != null) {
            renderView = iLivePlayerClientCurrentClient.getRenderView();
        } else {
            renderView = null;
        }
        if ((renderView instanceof SurfaceView) && Build.VERSION.SDK_INT >= 24) {
            ILivePlayerClient iLivePlayerClientCurrentClient2 = AnonymousClass0701.LJIILL().currentClient();
            if (iLivePlayerClientCurrentClient2 != null) {
                renderView3 = iLivePlayerClientCurrentClient2.getRenderView();
            } else {
                renderView3 = null;
            }
            if (renderView3 instanceof SurfaceView) {
                surfaceView = (SurfaceView) renderView3;
            } else {
                surfaceView = null;
            }
            if ((surfaceView instanceof SurfaceRenderView) && Build.VERSION.SDK_INT >= 24 && (holder = surfaceView.getHolder()) != null && holder.getSurface() != null && holder.getSurface().isValid()) {
                int width = surfaceView.getWidth();
                int height = surfaceView.getHeight();
                if (width > 0 && height > 0) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Surface surface = holder.getSurface();
                    PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.024v
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            if (i == 0) {
                                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler, "CatchUtils$copySurfaceIntoBitmap$1_onPixelCopyFinished");
                                final Bitmap bitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                final Function1<Bitmap, Unit> function1 = sysCallback;
                                transmitHandler.post(new Runnable() { // from class: X.02RK
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && !bitmap3.sameAs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap3.getWidth(), bitmap2.getHeight(), Bitmap.Config.RGB_565))) {
                                            function1.invoke(bitmap2);
                                        } else {
                                            ALogger.e("CatchUtils", "Bitmap is black or empty");
                                            function1.invoke(null);
                                        }
                                    }
                                });
                                return;
                            }
                            ALogger.e("CatchUtils", "Error capturing bitmap");
                            sysCallback.invoke(null);
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CatchUtils_copySurfaceIntoBitmap");
                    if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                        Object[] objArr = {surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler};
                        if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                            extraInfo.setHashTokenValue(-1388081946);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    PixelCopy.request(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
                    return;
                }
            }
            ILivePlayerClient iLivePlayerClientCurrentClient3 = AnonymousClass0701.LJIILL().currentClient();
            if (iLivePlayerClientCurrentClient3 != null) {
                bitmap = iLivePlayerClientCurrentClient3.getBitmap();
            }
            sysCallback.invoke(bitmap);
            return;
        }
        ILivePlayerClient iLivePlayerClientCurrentClient4 = AnonymousClass0701.LJIILL().currentClient();
        if (iLivePlayerClientCurrentClient4 != null) {
            renderView2 = iLivePlayerClientCurrentClient4.getRenderView();
        } else {
            renderView2 = null;
        }
        if ((renderView2 instanceof TextureView) && (textureView = (TextureView) renderView2) != null) {
            bitmap = textureView.getBitmap();
        }
        sysCallback.invoke(bitmap);
    }
}
