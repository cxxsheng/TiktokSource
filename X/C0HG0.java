package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* renamed from: X.0HG0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HG0 {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String LIZJ(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            char[] cArr = LIZ;
            sb.append(cArr[(b & 240) >> 4]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }

    public static String LIZ(File file) {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileInputStream = fileInputStream2;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    String strLIZJ = LIZJ(messageDigest.digest());
                    try {
                        fileInputStream.close();
                        return strLIZJ;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.scx.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                        SCXMonitor.LIZIZ("md5File", e2);
                        return strLIZJ;
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.md54", "md5File", "java/lang/Exception", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("md5File", e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return "";
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.scx.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                    SCXMonitor.LIZIZ("md5File", e4);
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.scx.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                    SCXMonitor.LIZIZ("md5File", e5);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static String LIZIZ(String str) {
        FileInputStream fileInputStream;
        int i;
        StringBuffer stringBuffer = new StringBuffer();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.scx.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            byte[] bArr = new byte[1024];
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            for (byte b : messageDigest.digest()) {
                stringBuffer.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            fileInputStream.close();
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.md54", "md5File", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return stringBuffer.toString();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    throw th;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.scx.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
            throw th;
        }
        return stringBuffer.toString();
    }
}
