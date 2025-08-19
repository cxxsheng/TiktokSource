package X;

import android.view.accessibility.AccessibilityRecord;

/* renamed from: X.1CWK, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CWK {
    public static int LIZ(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    public static int LIZIZ(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    public static void LIZJ(AccessibilityRecord accessibilityRecord, int i) {
        accessibilityRecord.setMaxScrollX(i);
    }

    public static void LIZLLL(AccessibilityRecord accessibilityRecord, int i) {
        accessibilityRecord.setMaxScrollY(i);
    }
}
