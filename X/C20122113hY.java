package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.13hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20122113hY {
    public static C20122413hb LIZ;
    public static Integer LIZIZ;

    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.simreporter.ut.cpu3", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
