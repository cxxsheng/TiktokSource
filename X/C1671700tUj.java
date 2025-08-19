package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671700tUj {
    public static void LIZ(NaviRenderView surfaceView, Bitmap mutableBitmap, final InterfaceC1671720tUl callBack) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(mutableBitmap, "mutableBitmap");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (surfaceView.getHolder().getSurface().isValid() && Build.VERSION.SDK_INT >= 24) {
            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0tUk
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    if (i != 0) {
                        if (i != 3) {
                            callBack.onFailure();
                            return;
                        } else {
                            callBack.onFailure();
                            return;
                        }
                    }
                    callBack.onSuccess();
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PixelScreenShotUtil_screenshot");
            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                Object[] objArr = {surfaceView, mutableBitmap, onPixelCopyFinishedListener, transmitHandler};
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                    extraInfo.setHashTokenValue(315119434);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            PixelCopy.request(surfaceView, mutableBitmap, onPixelCopyFinishedListener, transmitHandler);
            return;
        }
        callBack.onFailure();
    }
}
