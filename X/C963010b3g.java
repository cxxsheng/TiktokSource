package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0b3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963010b3g {
    public static volatile int LIZ = -1;

    public static void LIZ() {
        if (LIZ == -1) {
            synchronized (C963010b3g.class) {
                if (LIZ == -1) {
                    try {
                        LIZ = 1;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm6.java_alloc.VMDebugUtils", "isVMDebugEnabled", "java/lang/Throwable", ProfileManager.VERSION);
                        LIZ = 0;
                    }
                }
            }
        }
    }
}
