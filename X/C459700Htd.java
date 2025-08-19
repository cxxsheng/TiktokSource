package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0Htd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459700Htd {
    public static boolean LIZJ(String str) {
        int i;
        if (!TextUtils.isEmpty(str)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            } catch (OutOfMemoryError e) {
                C0IFT.LIZLLL("openSDK_LOG.AsynScaleCompressImage", "isBitMapNeedToCompress exception:", e);
            }
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            if (!options.mCancel && i2 != -1 && i3 != -1) {
                if (i2 > i3) {
                    i = i2;
                } else {
                    i = i3;
                }
                if (i2 >= i3) {
                    i2 = i3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("longSide=");
                sb.append(i);
                sb.append("shortSide=");
                sb.append(i2);
                C0IFT.LIZIZ("openSDK_LOG.AsynScaleCompressImage", StringBuilderCache.release(sb));
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                if (i > 840 || i2 > 840) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LIZ(java.lang.String r12) {
        /*
            java.lang.String r5 = "openSDK_LOG.AsynScaleCompressImage"
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            r9 = 0
            if (r0 == 0) goto Lb
            return r9
        Lb:
            android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
            r4.<init>()
            r8 = 1
            r4.inJustDecodeBounds = r8
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r12, r4)     // Catch: java.lang.OutOfMemoryError -> L17
            goto L1e
        L17:
            r1 = move-exception
            java.lang.String r0 = "scaleBitmap exception1:"
            X.C0IFT.LIZLLL(r5, r0, r1)
        L1e:
            int r6 = r4.outWidth
            int r2 = r4.outHeight
            boolean r0 = r4.mCancel
            if (r0 != 0) goto Lab
            r0 = -1
            if (r6 == r0) goto Lab
            if (r2 == r0) goto Lab
            if (r6 <= r2) goto L5b
            r1 = r6
        L2e:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            r4.inPreferredConfig = r0
            r3 = 840(0x348, float:1.177E-42)
            if (r1 <= r3) goto L52
            double r6 = (double) r6
            double r0 = (double) r2
            double r6 = r6 * r0
            r0 = 705600(0xac440, float:9.88756E-40)
            double r0 = (double) r0
            double r6 = r6 / r0
            double r0 = java.lang.Math.sqrt(r6)
            double r1 = java.lang.Math.ceil(r0)
            int r0 = (int) r1
            r1 = 8
            if (r0 <= r1) goto L56
            int r0 = r0 + 7
            int r0 = r0 / r1
            int r8 = r0 * 8
        L50:
            r4.inSampleSize = r8
        L52:
            r0 = 0
            r4.inJustDecodeBounds = r0
            goto L5d
        L56:
            if (r8 >= r0) goto L50
            int r8 = r8 << 1
            goto L56
        L5b:
            r1 = r2
            goto L2e
        L5d:
            android.graphics.Bitmap r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r12, r4)     // Catch: java.lang.OutOfMemoryError -> L62 java.lang.Exception -> L6a
            goto L72
        L62:
            r1 = move-exception
            java.lang.String r0 = "scaleBitmap OutOfMemoryError:"
            X.C0IFT.LIZLLL(r5, r0, r1)
            goto L71
        L6a:
            r1 = move-exception
            java.lang.String r0 = "scaleBitmap exception2:"
            X.C0IFT.LIZLLL(r5, r0, r1)
        L71:
            r6 = r9
        L72:
            if (r6 != 0) goto L7b
            java.lang.String r0 = "scaleBitmap return null"
            X.C0IFT.LIZJ(r5, r0)
            return r9
        L7b:
            int r1 = r4.outWidth
            int r0 = r4.outHeight
            if (r1 > r0) goto L82
            r1 = r0
        L82:
            if (r1 <= r3) goto Laa
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
            int r2 = r6.getWidth()
            int r0 = r6.getHeight()
            if (r2 > r0) goto L94
            r2 = r0
        L94:
            float r1 = (float) r3
            float r0 = (float) r2
            float r1 = r1 / r0
            r11.postScale(r1, r1)
            r7 = 0
            int r9 = r6.getWidth()
            int r10 = r6.getHeight()
            r12 = 1
            r8 = r7
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r6, r7, r8, r9, r10, r11, r12)
            return r0
        Laa:
            return r6
        Lab:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459700Htd.LIZ(java.lang.String):android.graphics.Bitmap");
    }

    public static final String LIZIZ(Bitmap bitmap, String str, String str2) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        String string = stringBuffer.toString();
        File file2 = new File(string);
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmap.recycle();
            return string;
        } catch (FileNotFoundException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (IOException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
