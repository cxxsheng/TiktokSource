package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LBC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LBC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZJ(android.content.Context r8, android.graphics.BitmapFactory.Options r9, java.lang.String r10) throws java.io.IOException {
        /*
            r2 = 1
            if (r10 == 0) goto L12
            int r0 = r10.length()
            if (r0 == 0) goto L12
            r0 = 0
        La:
            java.lang.String r5 = "c.s.a.u.aw.clo.ru.uti.bit5"
            java.lang.String r4 = "1"
            r3 = 0
            if (r0 != 0) goto L2f
            goto L14
        L12:
            r0 = 1
            goto La
        L14:
            android.net.Uri r0 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L27
            java.lang.String r1 = "content"
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getScheme()     // Catch: java.lang.Exception -> L27
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L27
            goto L31
        L25:
            r0 = r3
            goto L20
        L27:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "ismeduripat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        L2f:
            r2 = 0
            goto L33
        L31:
            if (r0 == 0) goto L2f
        L33:
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "decbit"
            if (r2 == 0) goto L71
            android.net.Uri r2 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r1 = "r"
            if (r8 == 0) goto L4c
            if (r2 == 0) goto L4c
            android.content.ContentResolver r0 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L5f
            android.os.ParcelFileDescriptor r1 = r0.openFileDescriptor(r2, r1)     // Catch: java.lang.Throwable -> L5f
            goto L4d
        L4c:
            r1 = r3
        L4d:
            if (r1 == 0) goto L50
            goto L52
        L50:
            r0 = r3
            goto L56
        L52:
            java.io.FileDescriptor r0 = r1.getFileDescriptor()     // Catch: java.lang.Throwable -> L5d
        L56:
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(r0, r3, r9)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L69
            goto L66
        L5d:
            r0 = move-exception
            goto L61
        L5f:
            r0 = move-exception
            r1 = r3
        L61:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r4)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L69
        L66:
            r1.close()
        L69:
            return r3
        L6a:
            r0 = move-exception
            if (r1 == 0) goto L70
            r1.close()
        L70:
            throw r0
        L71:
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r10, r9)     // Catch: java.lang.Throwable -> L76
            return r3
        L76:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LBC.LIZJ(android.content.Context, android.graphics.BitmapFactory$Options, java.lang.String):android.graphics.Bitmap");
    }

    public static Bitmap LIZ(Bitmap foregroundBitmap, Bitmap backgroundBitmap, float f, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(foregroundBitmap, "foregroundBitmap");
        Intrinsics.checkNotNullParameter(backgroundBitmap, "backgroundBitmap");
        int width = backgroundBitmap.getWidth();
        int height = backgroundBitmap.getHeight();
        int width2 = foregroundBitmap.getWidth();
        int height2 = foregroundBitmap.getHeight();
        int i = (int) (width * f);
        int i2 = (i * 4) / 3;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Rect rect = new Rect(0, 0, width, height);
        Paint paint = new Paint();
        canvas.drawBitmap(backgroundBitmap, rect, rect, paint);
        int width3 = (int) (backgroundBitmap.getWidth() * 0.04266667f);
        float f2 = i;
        int i3 = (int) (0.02f * f2);
        if (z) {
            int i4 = i3 * 2;
            Rect rect2 = new Rect(width3, width3, i + i4 + width3, i4 + i2 + width3);
            int i5 = width3 + i3;
            pair = TuplesKt.to(rect2, new Rect(i5, i5, i + i5, i2 + i5));
        } else {
            int i6 = (width - i) - width3;
            int i7 = i3 * 2;
            int i8 = width - width3;
            Rect rect3 = new Rect(i6 - i7, width3, i8, i7 + i2 + width3);
            int i9 = width3 + i3;
            pair = TuplesKt.to(rect3, new Rect(i6 - i3, i9, i8 - i3, i2 + i9));
        }
        Rect rect4 = (Rect) pair.getFirst();
        Rect rect5 = (Rect) pair.getSecond();
        float f3 = 0.15f * f2;
        RectF rectF = new RectF(rect4);
        float f4 = i3 + f3;
        Paint paint2 = new Paint();
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        Matrix matrix = new Matrix();
        float f5 = f2 / width2;
        matrix.setScale(f5, f5);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(foregroundBitmap, 0, 0, width2, height2, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        try {
            int width4 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getWidth();
            int height3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width4, height3, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
            Paint paint3 = new Paint();
            Rect rect6 = new Rect(0, 0, width4, height3);
            paint3.setAntiAlias(true);
            canvas2.drawARGB(0, 0, 0, 0);
            paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas2.drawRoundRect(new RectF(rect6), f3, f3, paint3);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, new Rect(0, 0, width4, height3), rect6, paint3);
            canvas2.setBitmap(null);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.uti.bit5", "rou3cor3bit", "java/lang/Exception", ProfileManager.VERSION);
        }
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight()), rect5, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZIZ(int r15, android.content.Context r16, int r17, java.lang.String r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LBC.LIZIZ(int, android.content.Context, int, java.lang.String):android.graphics.Bitmap");
    }

    public static String LIZLLL(Bitmap bitmap, int i, boolean z, String str, int i2) {
        Bitmap.Config config;
        Bitmap bitmapCopy;
        Bitmap.CompressFormat compressFormat;
        if ((i2 & 2) != 0) {
            i = 100;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        String strRemoveSuffix = null;
        if ((i2 & 8) != 0) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = null;
        }
        if ((i2 & 16) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        if (bitmap != null && !bitmap.isRecycled() && (bitmapCopy = bitmap.copy(config, false)) != null) {
            String strLIZ = C1795780wir.LIZ().LIZ().LIZ(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.nanoTime());
            sb.append(".jpg.tmp");
            String absolutePath = new File(strLIZ, StringBuilderCache.release(sb)).getAbsolutePath();
            File file = new File(absolutePath);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } else {
                FileUtils.LJII(strLIZ, false);
            }
            File file2 = new File(absolutePath);
            if (z) {
                compressFormat = Bitmap.CompressFormat.JPEG;
            } else {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            boolean zLJII = C540660L2f.LJII(i, compressFormat, bitmapCopy, file2);
            if (!bitmapCopy.isRecycled()) {
                bitmapCopy.recycle();
            }
            if (zLJII) {
                Intrinsics.checkNotNull(absolutePath);
                strRemoveSuffix = StringsKt__StringsKt.removeSuffix(absolutePath, (CharSequence) ".tmp");
                File file3 = new File(strRemoveSuffix);
                if (file3.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                }
                file.renameTo(file3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("save bitmap success path=");
                sb2.append(strRemoveSuffix);
                C1771850w6G.LJII(StringBuilderCache.release(sb2));
            } else {
                C1771850w6G.LJII("save bitmap failed");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return null;
            }
        }
        return strRemoveSuffix;
    }
}
