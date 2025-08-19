package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0H5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439700H5x {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.diff.co.ut.IOUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
        }
    }
}
