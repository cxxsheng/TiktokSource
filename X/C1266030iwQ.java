package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;

/* renamed from: X.0iwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266030iwQ {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.uti.IoUtil", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
