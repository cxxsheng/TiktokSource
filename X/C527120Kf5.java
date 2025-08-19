package X;

import android.graphics.BitmapFactory;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;

/* renamed from: X.0Kf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527120Kf5 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
        if (iArrLJIIJJI != null) {
            Math.max(OpenOptimizeTakePhotoMaxW.OPTION_W, iArrLJIIJJI[0]);
            Math.max(OpenOptimizeTakePhotoMaxH.OPTION_H, iArrLJIIJJI[1]);
        }
    }

    public static int[] LIZIZ(String str) {
        if (!FileUtils.LIZJ(str)) {
            return new int[]{0, 0};
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        FileAdapterUtils.LIZLLL(str, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r8 != null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.photo.PhotoContext LIZ(java.lang.String r12, X.InterfaceC527130Kf6 r13, int r14, int r15) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "com3"
            java.lang.String r3 = "c.s.a.u.aw.pho.pho15"
            r11 = 0
            android.app.Application r0 = X.C2268221DjV.LIZIZ()     // Catch: java.lang.Throwable -> L97
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L97
            android.graphics.Bitmap r8 = com.ss.android.vesdk.utils.BitmapLoader.loadBitmapCompat(r0, r12, r14, r15)     // Catch: java.lang.Throwable -> L97
            if (r8 == 0) goto L8f
            int r7 = r8.getWidth()     // Catch: java.lang.Throwable -> L97
            int r0 = r8.getHeight()     // Catch: java.lang.Throwable -> L97
            int r1 = r8.getWidth()     // Catch: java.lang.Throwable -> L97
            r10 = 1
            r1 = r1 & 1
            r9 = 0
            if (r1 != r10) goto L47
            int r7 = r8.getWidth()     // Catch: java.lang.Throwable -> L97
            int r7 = r7 - r10
            r2 = 1
        L2f:
            int r1 = r8.getHeight()     // Catch: java.lang.Throwable -> L97
            r1 = r1 & 1
            if (r1 != r10) goto L44
            int r0 = r8.getHeight()     // Catch: java.lang.Throwable -> L97
            int r0 = r0 - r10
        L3c:
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r8, r9, r9, r7, r0)     // Catch: java.lang.Throwable -> L97
            r8.recycle()     // Catch: java.lang.Throwable -> L97
            goto L49
        L44:
            if (r2 != 0) goto L3c
            goto L4c
        L47:
            r2 = 0
            goto L2f
        L49:
            r8 = r0
            if (r8 == 0) goto L8f
        L4c:
            java.lang.String r7 = r13.LIZ()     // Catch: java.lang.Throwable -> L97
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L97
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L97
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L7f
            r0 = 100
            boolean r0 = r8.compress(r1, r0, r2)     // Catch: java.lang.Throwable -> L7f
            r2.close()     // Catch: java.lang.Throwable -> L97
            if (r0 != 0) goto L6a
            X.0KkS r1 = X.C530450KkS.LIZIZ     // Catch: java.lang.Throwable -> L97
            java.lang.String r0 = "compress bitmap fail"
            X.C1G59.LJI(r1, r0)     // Catch: java.lang.Throwable -> L97
            return r11
        L6a:
            int r2 = r8.getWidth()     // Catch: java.lang.Throwable -> L97
            int r1 = r8.getHeight()     // Catch: java.lang.Throwable -> L97
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L97
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L97
            com.ss.android.ugc.aweme.photo.PhotoContext r11 = com.ss.android.ugc.aweme.photo.PhotoContext.fromUpload(r7, r2, r1, r0)     // Catch: java.lang.Throwable -> L97
            return r11
        L7f:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L97
            r2.close()     // Catch: java.lang.Throwable -> L87
            goto L8e
        L87:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L97
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L97
        L8e:
            throw r1     // Catch: java.lang.Throwable -> L97
        L8f:
            X.0KkS r1 = X.C530450KkS.LIZIZ     // Catch: java.lang.Throwable -> L97
            java.lang.String r0 = "bitmap = null"
            X.C1G59.LJI(r1, r0)     // Catch: java.lang.Throwable -> L97
            return r11
        L97:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            X.0KkS r1 = X.C530450KkS.LIZIZ
            java.lang.String r0 = r0.getMessage()
            X.C1G59.LJI(r1, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C527120Kf5.LIZ(java.lang.String, X.0Kf6, int, int):com.ss.android.ugc.aweme.photo.PhotoContext");
    }
}
