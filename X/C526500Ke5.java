package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ke5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526500Ke5 {
    public static final Bitmap.CompressFormat LIZ = Bitmap.CompressFormat.JPEG;
    public static final Bitmap.CompressFormat LIZIZ = Bitmap.CompressFormat.PNG;
    public static final Bitmap.CompressFormat LIZJ = Bitmap.CompressFormat.WEBP;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r3.equals("image/jpeg") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r3.equals("image/jpg") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        r2 = "jpg";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair LIZIZ(java.lang.String r3) {
        /*
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = X.C1900090zR6.LJIILL(r3)
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L8a
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L8a
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r0 = 1
            r2.inJustDecodeBounds = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r3, r2)
            java.lang.String r3 = r2.outMimeType
            if (r3 == 0) goto L34
            int r0 = r3.hashCode()
            switch(r0) {
                case -1487464690: goto L6f;
                case -1487394660: goto L5b;
                case -879272239: goto L50;
                case -879267568: goto L45;
                case -879264467: goto L64;
                case -879258763: goto L3a;
                default: goto L34;
            }
        L34:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r3)
            return r0
        L3a:
            java.lang.String r0 = "image/png"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L34
            java.lang.String r2 = "png"
            goto L79
        L45:
            java.lang.String r0 = "image/gif"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L34
            java.lang.String r2 = "gif"
            goto L79
        L50:
            java.lang.String r0 = "image/bmp"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L34
            java.lang.String r2 = "bmp"
            goto L79
        L5b:
            java.lang.String r0 = "image/jpeg"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6c
            goto L34
        L64:
            java.lang.String r0 = "image/jpg"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L34
        L6c:
            java.lang.String r2 = "jpg"
            goto L79
        L6f:
            java.lang.String r0 = "image/heif"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L34
            java.lang.String r2 = "heif"
        L79:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 46
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L34
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C526500Ke5.LIZIZ(java.lang.String):kotlin.Pair");
    }

    public static boolean LIZ(String str, List list) throws IOException {
        if (!C1900090zR6.LJIILL(str)) {
            if (!TextUtils.isEmpty(str) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStream = BdFileSystem.getInputStream(C1740710vI2.LIZJ(), Uri.parse(str));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, null, options);
                if (inputStream != null) {
                    inputStream.close();
                }
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), options.outMimeType)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return false;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options2);
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next(), options2.outMimeType)) {
                return true;
            }
        }
        return false;
    }
}
