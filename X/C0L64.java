package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: X.0L64, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L64 {
    public static final byte[] LIZ = {71, 73, 70, 56, 55, 97};
    public static final byte[] LIZIZ = {71, 73, 70, 56, 57, 97};
    public static final byte[] LIZJ = {-1, -40, -1};
    public static final byte[] LIZLLL = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] LJ = {66, 77};
    public static final byte[] LJFF = {82, 73, 70, 70, 87, 69, 66, 80};
    public static final byte[] LJI = {0, 0, 0, 0, 102, 116, 121, 112};
    public static final byte[] LJII = {102, 116, 121, 112, 51, 103};

    public static void LIZIZ(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.ut.up.med22", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static String LIZLLL(String str) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(str)));
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[12];
            bufferedInputStream.read(bArr);
            String strLIZJ = LIZJ(bArr);
            LIZIZ(bufferedInputStream);
            return strLIZJ;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            try {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.ut.up.med22", "gue1mimoffi", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                LIZIZ(bufferedInputStream2);
                return "";
            } catch (Throwable th3) {
                LIZIZ(bufferedInputStream2);
                throw th3;
            }
        }
    }

    public static String LIZJ(byte[] bArr) {
        if (!LIZ(bArr, LIZIZ) && !LIZ(bArr, LIZ)) {
            if (LIZ(bArr, LIZJ)) {
                return "image/jpg";
            }
            if (LIZ(bArr, LIZLLL)) {
                return "image/png";
            }
            if (LIZ(bArr, LJ)) {
                return "image/bmp";
            }
            byte[] bArr2 = LJFF;
            int i = 4;
            if (bArr.length == 12) {
                int i2 = 0;
                while (true) {
                    if (bArr[i2] != bArr2[i2]) {
                        break;
                    }
                    i2++;
                    if (i2 >= 4) {
                        int i3 = 0;
                        while (bArr[(bArr.length - i3) - 1] == bArr2[(8 - i3) - 1]) {
                            i3++;
                            if (i3 >= 4) {
                                return "image/webp";
                            }
                        }
                    }
                }
            }
            byte[] bArr3 = LJI;
            if (bArr.length == 12) {
                while (bArr[i] == bArr3[i]) {
                    i++;
                    if (i >= 8) {
                        return "video/avc";
                    }
                }
            }
            if (LIZ(bArr, LJII)) {
                return "video/3gpp";
            }
            return "";
        }
        return "image/gif";
    }

    public static boolean LIZ(byte[] bArr, byte[] bArr2) {
        if (bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
