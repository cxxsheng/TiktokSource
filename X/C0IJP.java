package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0IJP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJP {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.ut.BDMediaFileUtils", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static String LIZJ(String str) {
        int length = str.length();
        char[] charArray = str.toCharArray();
        int i = 0;
        char c = 0;
        int i2 = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '/' || c != '/') {
                charArray[i2] = c2;
                i2++;
            }
            i++;
            c = c2;
        }
        if (c == '/' && length > 1) {
            i2--;
        }
        if (i2 != length) {
            return new String(charArray, 0, i2);
        }
        return str;
    }

    public static void LIZIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            byte[] bArr = new byte[4096];
            if (outputStream == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to copy input:");
                sb.append(inputStream);
                sb.append("output:");
                sb.append(outputStream);
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } finally {
            LIZ(inputStream);
            LIZ(outputStream);
        }
    }
}
