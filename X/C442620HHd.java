package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* renamed from: X.0HHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442620HHd {
    public static String LIZ(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                StringBuilder sb = new StringBuilder();
                for (byte b : bArr) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() < 2) {
                        sb.append(0);
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEHashUtils", "bytesToHexString", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return null;
    }

    public static String LIZIZ(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byteArrayOutputStream.flush();
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (byteArray.length > 0) {
                        messageDigest.update(byteArray, 0, byteArray.length);
                    }
                    byteArrayOutputStream.close();
                    return LIZ(messageDigest.digest());
                } finally {
                    th = th;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEHashUtils", "calculateMd5ForBitmap", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return null;
    }

    public static String LIZJ(String str) {
        if (str.length() != 0) {
            try {
                File file = new File(str);
                if (!file.exists() || !file.isFile()) {
                    return null;
                }
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    for (int i = fileInputStream.read(bArr, 0, 1024); i > 0; i = fileInputStream.read(bArr, 0, 1024)) {
                        messageDigest.update(bArr, 0, i);
                    }
                    fileInputStream.close();
                    return LIZ(messageDigest.digest());
                } finally {
                    th = th;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEHashUtils", "calculateMd5ForFile", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return null;
    }
}
