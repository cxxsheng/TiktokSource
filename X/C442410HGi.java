package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0HGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442410HGi {
    public static final byte[] LIZ(InputStream inputStream) throws IOException {
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStream.close();
                            return byteArray;
                        }
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.too4", "reainpstr1tbytar", "java/io/IOException", ProfileManager.VERSION);
                    inputStream.close();
                    return null;
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.too4", "reainpstr1tbytar", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.plu.too4", "reainpstr1tbytar", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }
}
