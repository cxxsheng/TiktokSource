package X;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QX3, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QX3 {
    @JvmStatic
    public static final boolean LIZ(Context context) {
        if (context != null) {
            try {
                Object systemService = context.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                boolean zIsEnabled = accessibilityManager.isEnabled();
                boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
                if (zIsEnabled && zIsTouchExplorationEnabled) {
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.AccessibilityUtilNew", "isaccena2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
