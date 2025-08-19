package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;

/* renamed from: X.0HDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441590HDe {
    public static Boolean LIZ;

    public static void LIZ(Throwable th, String str) {
        Boolean bool = LIZ;
        if (bool != null && !bool.booleanValue()) {
            return;
        }
        try {
            EnsureManager.ensureNotReachHere(th, str);
            LIZ = Boolean.TRUE;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.h.EnsureExceptionHelper", "ensnot1rea5her", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ = Boolean.FALSE;
        }
    }
}
