package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.PixelCopy;
import android.view.Window;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0IdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475100IdN {
    public static void LIZ(Window window, Rect rect, Bitmap bitmap, C024K c024k, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, c024k, transmitHandler);
            return;
        }
        Object[] objArr = {window, rect, bitmap, c024k, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, c024k, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-1613721);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, c024k, transmitHandler);
    }
}
