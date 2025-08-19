package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0H5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439670H5u {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.hot3.com.ut.IOUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
