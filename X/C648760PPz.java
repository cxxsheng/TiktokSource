package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0PPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648760PPz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        if (str != null && str.length() != 0) {
            try {
                new File(str).setLastModified(System.currentTimeMillis());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.ena4", "trumumod3ti", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
