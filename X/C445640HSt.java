package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0HSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445640HSt {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.bas32", "clostr1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            try {
                byte[] bArr = new byte[524288];
                if (!(inputStream instanceof BufferedInputStream)) {
                    inputStream = new BufferedInputStream(inputStream, 524288);
                }
                if (!(outputStream instanceof BufferedOutputStream)) {
                    outputStream = new BufferedOutputStream(outputStream, 524288);
                }
                int i = inputStream.read(bArr);
                if (i != -1) {
                    outputStream.write(bArr, 0, i);
                    outputStream.flush();
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.bas32", "copwitoutclo8", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        } finally {
            LIZ(inputStream);
        }
    }
}
