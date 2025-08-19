package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0HUW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUW {
    public static void LIZ(Closeable closeable) {
        try {
            ((ByteArrayOutputStream) closeable).close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.ut.dec11", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
