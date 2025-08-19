package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0weD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792900weD {
    public static C1792910weE LIZ;
    public static Context LIZIZ;
    public static String LIZJ = "";
    public static InterfaceC1792930weG LIZLLL;

    public static void LIZ(Bitmap bitmap) throws Surface.OutOfResourcesException, IllegalArgumentException {
        C1792910weE c1792910weE;
        ALogger.i("QuickInsideRecordManager", "pushVideoFrame");
        if (bitmap != null && (c1792910weE = LIZ) != null && c1792910weE.LJ != null && !C1792960weJ.LIZLLL.get() && !C1792960weJ.LJ.get() && c1792910weE.LIZ != null) {
            ALogger.d("MediaEncodeManager", "setBitmapSource");
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            try {
                Canvas canvasLockCanvas = c1792910weE.LIZ.lockCanvas(null);
                if (canvasLockCanvas != null) {
                    Rect rect = new Rect(0, 0, width, height);
                    canvasLockCanvas.drawBitmap(bitmap, rect, rect, c1792910weE.LJI);
                    c1792910weE.LIZ.unlockCanvasAndPost(canvasLockCanvas);
                }
                bitmap.recycle();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.rec1.med7", "sebitso", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setBitmapSource error:");
                sb.append(e.getMessage());
                ALogger.e("MediaEncodeManager", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009b A[Catch: Exception -> 0x00fc, TryCatch #1 {Exception -> 0x00fc, blocks: (B:11:0x0096, B:13:0x009b, B:14:0x009d, B:16:0x00a1), top: B:48:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1 A[Catch: Exception -> 0x00fc, TryCatch #1 {Exception -> 0x00fc, blocks: (B:11:0x0096, B:13:0x009b, B:14:0x009d, B:16:0x00a1), top: B:48:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5 A[Catch: Exception -> 0x00fa, TryCatch #3 {Exception -> 0x00fa, blocks: (B:21:0x00ab, B:23:0x00d5, B:24:0x00e3), top: B:52:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r11v8, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0weF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r14, int r15, int r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1792900weD.LIZIZ(int, int, int, int, int):void");
    }
}
