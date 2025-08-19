package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;

/* renamed from: X.0HBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441270HBy {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.com11.Utils", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
