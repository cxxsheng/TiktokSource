package X;

import android.view.accessibility.AccessibilityManager;

/* renamed from: X.1Ega, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291891Ega {
    public static boolean LIZ(AccessibilityManager accessibilityManager, InterfaceC2291911Egc interfaceC2291911Egc) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC2291901Egb(interfaceC2291911Egc));
    }

    public static boolean LIZIZ(AccessibilityManager accessibilityManager, InterfaceC2291911Egc interfaceC2291911Egc) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC2291901Egb(interfaceC2291911Egc));
    }
}
