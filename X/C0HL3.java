package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0HL3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.StreamUtils", "clostr1", "java/io/IOException", ProfileManager.VERSION);
                Logger logger = Logger.LIZJ;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                logger.e("StreamUtils", message, e);
            }
        }
    }
}
