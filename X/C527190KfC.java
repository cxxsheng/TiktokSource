package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527190KfC {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(BitmapFactory.Options options) {
        Intrinsics.checkNotNullParameter(options, "options");
        Pair pair = TuplesKt.to(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i = 1;
        if (iIntValue > 504 || iIntValue2 > 504) {
            int i2 = iIntValue / 2;
            int i3 = iIntValue2 / 2;
            while (i2 / i >= 504 && i3 / i >= 504) {
                i *= 2;
            }
        }
        return i;
    }

    public static String LJ(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        if (!C1900090zR6.LJIILL(imagePath)) {
            if (!TextUtils.isEmpty(imagePath) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(imagePath))) {
                String strLJIILL = C1745420vPd.LJIILL(imagePath);
                if (!TextUtils.isEmpty(strLJIILL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                    sb.append("/thumb/");
                    sb.append(strLJIILL);
                    sb.append(".webp");
                    return StringBuilderCache.release(sb);
                }
                return imagePath;
            }
            return imagePath;
        }
        if (new File(imagePath).exists()) {
            String strLJIILL2 = C1745420vPd.LJIILL(imagePath);
            if (!TextUtils.isEmpty(strLJIILL2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                sb2.append("/thumb/");
                sb2.append(strLJIILL2);
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(".webp");
                return StringBuilderCache.release(sb3);
            }
            return null;
        }
        return null;
    }

    public static void LIZLLL(String str, InterfaceC558330LoK interfaceC558330LoK) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doUploadImage,path=");
        sb.append(str);
        IMLog.i("EmojiUploadHelperV2", StringBuilderCache.release(sb));
        UploadManager.LIZJ().LJI(str, 0, 1, interfaceC558330LoK, "", true, false);
    }

    public static File LIZ(Bitmap bitmap, String str) throws Throwable {
        File file = new File(str);
        C1745420vPd.LJFF(file);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Throwable th = null;
            try {
                bitmap.compress(compressFormat, 70, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                return file;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.se.sub.em.emo2", "bit3imfi", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sub.em.emo2", "bit3imfi", "java/io/IOException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            IMLog.LIZLLL("EmojiUploadHelperV2", "bitmap2ImageFile exception", e);
            return file;
        }
    }

    public static int LIZIZ(String imagePath, String compressPath) throws Throwable {
        Bitmap bitmapLJFF;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(compressPath, "compressPath");
        if (!C1900090zR6.LJIILL(imagePath)) {
            if (!TextUtils.isEmpty(imagePath) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(imagePath))) {
                if (C1900090zR6.LJIILJJIL(imagePath)) {
                    if (!C1745420vPd.LJIIIIZZ(imagePath, compressPath)) {
                        return 1;
                    }
                    return 3;
                }
                try {
                    inputStreamOpenInputStream = C1740710vI2.LIZJ().getContentResolver().openInputStream(Uri.parse(imagePath));
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sub.em.emo2", "chupemburi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    inputStreamOpenInputStream = null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                int[] iArr = new int[2];
                if (!C1745420vPd.LJIL(options.outWidth, options.outHeight, iArr)) {
                    try {
                        inputStreamOpenInputStream = C1740710vI2.LIZJ().getContentResolver().openInputStream(Uri.parse(imagePath));
                    } catch (FileNotFoundException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.se.sub.em.emo2", "chupemburi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        C559630LqQ.LJI(e2, false, false, 14);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, null);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = LJFF(imagePath, options, iArr[0], iArr[1]);
                }
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null || TextUtils.isEmpty(compressPath)) {
                    return 2;
                }
                File fileLIZ = LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, compressPath);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.se.sub.em.emo2", "chupemburi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
                if (!fileLIZ.exists()) {
                    return 2;
                }
                return 3;
            }
            return 1;
        }
        if (!FileUtils.exists(imagePath)) {
            return 1;
        }
        if (FileUtils.isGif(new File(imagePath))) {
            if (C1745420vPd.LJIIIIZZ(imagePath, compressPath)) {
                return 3;
            }
            return 1;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath, options2);
        int[] iArr2 = new int[2];
        if (!C1745420vPd.LJIL(options2.outWidth, options2.outHeight, iArr2)) {
            bitmapLJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath);
        } else {
            bitmapLJFF = LJFF(imagePath, options2, iArr2[0], iArr2[1]);
        }
        if (bitmapLJFF == null || TextUtils.isEmpty(compressPath)) {
            return 2;
        }
        File fileLIZ2 = LIZ(bitmapLJFF, compressPath);
        bitmapLJFF.recycle();
        if (fileLIZ2.exists()) {
            return 3;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LJFF(java.lang.String r11, android.graphics.BitmapFactory.Options r12, int r13, int r14) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "gsca1bit"
            java.lang.String r5 = "c.s.a.u.aw.i.se.sub.em.emo2"
            java.lang.String r10 = "getScaleBitmap,inSampleSize = "
            java.lang.String r0 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r4 = 14
            r3 = 0
            r2 = 0
            r12.inJustDecodeBounds = r3     // Catch: java.lang.Exception -> L77
            int r0 = LIZJ(r12)     // Catch: java.lang.Exception -> L77
            r12.inSampleSize = r0     // Catch: java.lang.Exception -> L77
            boolean r0 = X.C1900090zR6.LJIILL(r11)     // Catch: java.lang.Exception -> L77
            java.lang.String r9 = "EmojiUploadHelperV2"
            if (r0 == 0) goto L26
            android.graphics.Bitmap r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r11, r12)     // Catch: java.lang.Exception -> L77
            goto L5b
        L26:
            android.content.Context r1 = X.C1740710vI2.LIZJ()     // Catch: java.io.FileNotFoundException -> L4c java.lang.Exception -> L77
            android.net.Uri r0 = android.net.Uri.parse(r11)     // Catch: java.io.FileNotFoundException -> L4c java.lang.Exception -> L77
            java.io.InputStream r11 = bytedance.io.BdFileSystem.getInputStream(r1, r0)     // Catch: java.io.FileNotFoundException -> L4c java.lang.Exception -> L77
            android.graphics.Bitmap r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r11, r2, r12)     // Catch: java.lang.Throwable -> L3a
            kotlin.io.CloseableKt.closeFinally(r11, r2)     // Catch: java.io.FileNotFoundException -> L4a java.lang.Exception -> L7a
            goto L5b
        L3a:
            r1 = move-exception
            r8 = r2
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> L44
            throw r1     // Catch: java.lang.Throwable -> L42
        L42:
            r0 = move-exception
            goto L46
        L44:
            r0 = move-exception
            r1 = r2
        L46:
            kotlin.io.CloseableKt.closeFinally(r11, r1)     // Catch: java.io.FileNotFoundException -> L4a java.lang.Exception -> L7a
            throw r0     // Catch: java.io.FileNotFoundException -> L4a java.lang.Exception -> L7a
        L4a:
            r1 = move-exception
            goto L4e
        L4c:
            r1 = move-exception
            r8 = r2
        L4e:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Exception -> L7a
            X.C559630LqQ.LJI(r1, r3, r3, r4)     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = "getScaleBitmap"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZLLL(r9, r0, r1)     // Catch: java.lang.Exception -> L7a
        L5b:
            if (r8 == 0) goto L65
            r0 = 1
            android.graphics.Bitmap r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r8, r13, r14, r0)     // Catch: java.lang.Exception -> L63
            goto L65
        L63:
            r1 = move-exception
            goto L7b
        L65:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7a
            r1.<init>(r10)     // Catch: java.lang.Exception -> L7a
            int r0 = r12.inSampleSize     // Catch: java.lang.Exception -> L7a
            r1.append(r0)     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L7a
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r9, r0)     // Catch: java.lang.Exception -> L7a
            return r8
        L77:
            r1 = move-exception
            r8 = r2
            goto L7b
        L7a:
            r1 = move-exception
        L7b:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            X.C559630LqQ.LJI(r1, r3, r3, r4)
            if (r8 == 0) goto L88
            r8.recycle()
        L88:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C527190KfC.LJFF(java.lang.String, android.graphics.BitmapFactory$Options, int, int):android.graphics.Bitmap");
    }
}
