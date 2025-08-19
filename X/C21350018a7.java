package X;

import android.view.accessibility.AccessibilityManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18a7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21350018a7 {
    @JvmStatic
    public static final boolean LIZ() {
        AccessibilityManager accessibilityManager;
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        AccessibilityManager accessibilityManager;
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }
}
