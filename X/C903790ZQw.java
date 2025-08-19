package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;

/* renamed from: X.0ZQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903790ZQw {
    public static boolean LIZ;
    public static Bitmap LIZIZ;
    public static Bitmap LIZJ;

    public static void LIZ(Surface surface, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC903800ZQx pixelCopyOnPixelCopyFinishedListenerC903800ZQx, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC903800ZQx, handler);
            return;
        }
        Object[] objArr = {surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC903800ZQx, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC903800ZQx, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-224635076);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC903800ZQx, handler);
    }
}
