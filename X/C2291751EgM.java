package X;

import android.view.accessibility.AccessibilityEvent;

/* renamed from: X.1EgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291751EgM {
    public static int LIZ(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getAction();
    }

    public static int LIZIZ(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getMovementGranularity();
    }

    public static void LIZJ(AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setAction(i);
    }

    public static void LIZLLL(AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setMovementGranularity(i);
    }
}
