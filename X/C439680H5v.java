package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;

/* renamed from: X.0H5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439680H5v {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.pe.cpu5.IoUtil", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
