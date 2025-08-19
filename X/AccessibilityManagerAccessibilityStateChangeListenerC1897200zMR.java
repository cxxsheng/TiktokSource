package X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;

/* renamed from: X.0zMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR implements AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static AccessibilityManager LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR LIZLLL = new AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR();

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        LIZIZ = z;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        LIZJ = z;
    }

    public final boolean LIZJ(Context context) {
        if (LIZ == null) {
            Object systemService = context.getSystemService("accessibility");
            if (!(systemService instanceof AccessibilityManager)) {
                systemService = null;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (accessibilityManager != null) {
                LIZIZ = accessibilityManager.isEnabled();
                LIZJ = accessibilityManager.isTouchExplorationEnabled();
                accessibilityManager.addAccessibilityStateChangeListener(this);
                accessibilityManager.addTouchExplorationStateChangeListener(this);
            }
            LIZ = accessibilityManager;
            if (accessibilityManager == null) {
                return false;
            }
        }
        if (LIZIZ && LIZJ) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1377687758:
                if (!str.equals("button")) {
                    return null;
                }
                return "android.widget.Button";
            case 3556653:
                if (!str.equals("text")) {
                    return null;
                }
                return "android.widget.TextView";
            case 100313435:
                if (!str.equals("image")) {
                    return null;
                }
                return "android.widget.ImageView";
            case 100358090:
                if (!str.equals("input")) {
                    return null;
                }
                return "android.widget.EditText";
            default:
                return null;
        }
    }

    public static void LIZ(View view, boolean z) {
        if (z) {
            view.setImportantForAccessibility(1);
        } else if (view instanceof ViewGroup) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            view.setFocusable(z ? 1 : 0);
        }
    }
}
