package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wA3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774200wA3 {
    public Surface LIZ;
    public Bitmap LIZIZ;

    public final synchronized void LIZJ() {
        this.LIZ = null;
    }

    public final synchronized void LIZ(Bitmap buffer, Rect rect) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(rect, "rect");
        LIZIZ(buffer, rect);
        Bitmap bitmap = this.LIZIZ;
        if (bitmap != null) {
            C1774220wA5.LIZJ(bitmap);
        }
        this.LIZIZ = buffer;
    }

    public final void LIZIZ(Bitmap bitmap, Rect rect) throws Throwable {
        Canvas canvasLockCanvas;
        if (bitmap.isRecycled()) {
            BdpLogger.e("SurfaceWriter", "pushFrame with Recycled bitmap");
            return;
        }
        Surface surface = this.LIZ;
        if (surface != null) {
            Canvas canvas = null;
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                    canvasLockCanvas = canvas;
                }
            } catch (Exception e) {
                e = e;
            }
            if (!surface.isValid()) {
                return;
            }
            if (surface.isValid()) {
                canvasLockCanvas = surface.lockCanvas(null);
                try {
                    canvasLockCanvas.drawBitmap(bitmap, rect, new Rect(0, 0, canvasLockCanvas.getWidth(), canvasLockCanvas.getHeight()), (Paint) null);
                    if (surface.isValid()) {
                        try {
                            surface.unlockCanvasAndPost(canvasLockCanvas);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("SurfaceWriter", "drawBitmapSync finally", e2);
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    canvas = canvasLockCanvas;
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("SurfaceWriter", "drawBitmapSync", e);
                    if (canvas != null && surface.isValid()) {
                        try {
                            surface.unlockCanvasAndPost(canvas);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.mi.me.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("SurfaceWriter", "drawBitmapSync finally", e4);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (canvasLockCanvas != null && surface.isValid()) {
                        try {
                            surface.unlockCanvasAndPost(canvasLockCanvas);
                            throw th;
                        } catch (Exception e5) {
                            CatcherTrace.reportThrowable(e5, "c.mi.me.m.liv7.co.fra7", "rea1pusfra", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("SurfaceWriter", "drawBitmapSync finally", e5);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
        }
    }
}
