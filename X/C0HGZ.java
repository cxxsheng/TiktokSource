package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0HGZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGZ {
    public static final /* synthetic */ int LIZ = 0;

    public static ByteArrayOutputStream LIZ(InputStream inputStream) {
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr, 0, 8192);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        try {
                            inputStream.close();
                            return byteArrayOutputStream;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.IOUtils", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return byteArrayOutputStream;
                        }
                    }
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lo.dit.ut.IOUtils", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                try {
                    inputStream.close();
                    return null;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.lo.dit.ut.IOUtils", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    return null;
                }
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                throw th;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.lo.dit.ut.IOUtils", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                throw th;
            }
        }
    }
}
