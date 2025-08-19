package X;

import android.view.accessibility.AccessibilityManager;

/* renamed from: X.1Egb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC2291901Egb implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final InterfaceC2291911Egc LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public AccessibilityManagerTouchExplorationStateChangeListenerC2291901Egb(InterfaceC2291911Egc interfaceC2291911Egc) {
        this.LIZ = interfaceC2291911Egc;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.LIZ.onTouchExplorationStateChanged(z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityManagerTouchExplorationStateChangeListenerC2291901Egb)) {
            return false;
        }
        return this.LIZ.equals(((AccessibilityManagerTouchExplorationStateChangeListenerC2291901Egb) obj).LIZ);
    }
}
