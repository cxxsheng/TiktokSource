package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780950wKw {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZ(int i, Bitmap bitmap) throws IOException {
        byte[] byteArray;
        byte[] byteArray2 = null;
        Throwable th = null;
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        int i2 = 100;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(100, 10, -10);
        if (progressionLastElement <= 100) {
            while (true) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    if (byteArray.length <= i || i2 == progressionLastElement) {
                        break;
                    }
                    i2 -= 10;
                } finally {
                }
            }
            byteArray2 = byteArray;
        }
        if (byteArray2 != null && byteArray2.length > i) {
            double dSqrt = Math.sqrt(i / (byteArray2.length + 0.0d));
            Matrix matrix = new Matrix();
            float f = (float) dSqrt;
            matrix.setScale(f, f);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream2);
            byteArray2 = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream2.close();
            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.isRecycled()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
            }
        }
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        return byteArray2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZIZ(int r12, X.C1780960wKx r13, android.graphics.Bitmap r14) {
        /*
            com.ss.android.ugc.aweme.poi.ocr.model.Direction r0 = com.ss.android.ugc.aweme.poi.ocr.model.Direction.LANDSCAPE
            int r0 = r0.getValue()
            r11 = 0
            if (r12 != r0) goto L42
            if (r13 == 0) goto L49
            X.0UaS r1 = r13.LJ()
        Lf:
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L3f
            java.lang.Float r0 = r1.LIZ()
            if (r0 == 0) goto L3f
            float r3 = r0.floatValue()
        L1d:
            if (r1 == 0) goto L3c
            java.lang.Float r0 = r1.LIZLLL()
            if (r0 == 0) goto L3c
            float r2 = r0.floatValue()
        L29:
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto L3a
            r0 = 1
        L2f:
            r6 = r14
            if (r0 == 0) goto L4b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L37
            r1 = 0
        L37:
            if (r1 == 0) goto L4b
            return r6
        L3a:
            r0 = 0
            goto L2f
        L3c:
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L29
        L3f:
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L1d
        L42:
            if (r13 == 0) goto L49
            X.0UaS r1 = r13.LJFF()
            goto Lf
        L49:
            r1 = r11
            goto Lf
        L4b:
            if (r6 != 0) goto L4e
            return r11
        L4e:
            int r0 = r6.getWidth()     // Catch: java.lang.Throwable -> L83
            float r5 = (float) r0     // Catch: java.lang.Throwable -> L83
            float r5 = r5 * r3
            int r0 = r6.getHeight()     // Catch: java.lang.Throwable -> L83
            float r4 = (float) r0     // Catch: java.lang.Throwable -> L83
            float r4 = r4 * r2
            int r0 = r6.getWidth()     // Catch: java.lang.Throwable -> L83
            int r1 = r0 / 2
            int r0 = r6.getHeight()     // Catch: java.lang.Throwable -> L83
            int r3 = r0 / 2
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L83
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r5 / r2
            float r1 = r1 - r0
            int r7 = (int) r1     // Catch: java.lang.Throwable -> L83
            float r1 = (float) r3     // Catch: java.lang.Throwable -> L83
            float r0 = r4 / r2
            float r1 = r1 - r0
            int r8 = (int) r1     // Catch: java.lang.Throwable -> L83
            int r9 = (int) r5     // Catch: java.lang.Throwable -> L83
            int r10 = (int) r4     // Catch: java.lang.Throwable -> L83
            r12 = 1
            android.graphics.Bitmap r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L83
            boolean r0 = r6.isRecycled()     // Catch: java.lang.Throwable -> L83
            if (r0 != 0) goto L8f
            r6.recycle()     // Catch: java.lang.Throwable -> L83
            return r11
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.oc.ut.ocr2"
            java.lang.String r2 = "crobit"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L8f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1780950wKw.LIZIZ(int, X.0wKx, android.graphics.Bitmap):android.graphics.Bitmap");
    }
}
