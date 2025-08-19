package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.0IE8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IE8 {
    public static byte[] LIZ(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(8192);
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                if (bArr != null) {
                    try {
                        gZIPOutputStream.write(bArr);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.app1.com11.Gzip", "com3", "java/lang/Throwable", ProfileManager.VERSION);
                            C21668519kO.LJIJJ().LJI(14, "compress with gzip failed", th, new Object[0]);
                            return null;
                        } finally {
                            C441270HBy.LIZ(gZIPOutputStream);
                            C441270HBy.LIZ(byteArrayOutputStream);
                        }
                    }
                }
                C441270HBy.LIZ(gZIPOutputStream);
                C441270HBy.LIZ(byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }
}
