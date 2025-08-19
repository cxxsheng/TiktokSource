package X;

import android.os.Build;
import android.os.FileUtils;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.19wL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21742619wL {
    public static final /* synthetic */ int LIZ = 0;

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("%([A-Fa-f0-9]{2})");
    }

    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static long LIZIZ(InputStream inputStream, OutputStream outputStream) {
        long jCopy;
        SystemClock.elapsedRealtime();
        try {
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    jCopy = FileUtils.copy(inputStream, outputStream);
                } else {
                    byte[] bArr = new byte[8192];
                    jCopy = 0;
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        outputStream.write(bArr, 0, i);
                        jCopy += i;
                    }
                }
                return jCopy;
            } catch (IOException e) {
                e.toString();
                boolean z = C21742519wK.LIZ;
                SystemClock.elapsedRealtime();
                return 0L;
            }
        } finally {
            SystemClock.elapsedRealtime();
            boolean z2 = C21742519wK.LIZ;
        }
    }
}
