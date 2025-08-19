package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;

/* renamed from: X.0wcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791980wcj {
    public static void LIZ(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttapkdiffpatch.applier.ut.StreamUtils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
