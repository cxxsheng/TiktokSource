package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.Inflater;

/* renamed from: X.0HcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449040HcR {
    public static String LIZ(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.reset();
        inflater.setInput(bArr, 0, bArr.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            try {
                byte[] bArr2 = new byte[1024];
                while (!inflater.finished()) {
                    byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2));
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.ut.ZlibUtil", "uncompressToString", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    throw th;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.ut.ZlibUtil", "uncompressToString", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pus.ut.ZlibUtil", "uncompressToString", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        inflater.end();
        return new String(bArr);
    }
}
