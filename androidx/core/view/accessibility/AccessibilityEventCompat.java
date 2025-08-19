package androidx.core.view.accessibility;

import X.C2291741EgL;
import X.C2291751EgM;
import X.C2291761EgN;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;

/* loaded from: classes46.dex */
public final class AccessibilityEventCompat {
    public static final int TYPE_TOUCH_EXPLORATION_GESTURE_END = 1024;
    public static final int TYPE_TOUCH_EXPLORATION_GESTURE_START = 512;
    public static final int TYPE_VIEW_HOVER_ENTER = 128;
    public static final int TYPE_VIEW_HOVER_EXIT = 256;
    public static final int TYPE_VIEW_SCROLLED = 4096;
    public static final int TYPE_VIEW_TEXT_SELECTION_CHANGED = 8192;
    public static final int TYPE_WINDOW_CONTENT_CHANGED = 2048;

    public static AccessibilityRecordCompat asRecord(AccessibilityEvent accessibilityEvent) {
        return new AccessibilityRecordCompat(accessibilityEvent);
    }

    public static int getAction(AccessibilityEvent accessibilityEvent) {
        return C2291751EgM.LIZ(accessibilityEvent);
    }

    public static int getContentChangeTypes(AccessibilityEvent accessibilityEvent) {
        return C2291741EgL.LIZ(accessibilityEvent);
    }

    public static int getMovementGranularity(AccessibilityEvent accessibilityEvent) {
        return C2291751EgM.LIZIZ(accessibilityEvent);
    }

    public static int getRecordCount(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getRecordCount();
    }

    public static boolean isAccessibilityDataSensitive(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 34) {
            return C2291761EgN.LIZ(accessibilityEvent);
        }
        return false;
    }

    public static void setAction(AccessibilityEvent accessibilityEvent, int i) {
        C2291751EgM.LIZJ(accessibilityEvent, i);
    }

    public static void setContentChangeTypes(AccessibilityEvent accessibilityEvent, int i) {
        C2291741EgL.LIZIZ(accessibilityEvent, i);
    }

    public static void setMovementGranularity(AccessibilityEvent accessibilityEvent, int i) {
        C2291751EgM.LIZLLL(accessibilityEvent, i);
    }

    public static void appendRecord(AccessibilityEvent accessibilityEvent, AccessibilityRecordCompat accessibilityRecordCompat) {
        accessibilityEvent.appendRecord((AccessibilityRecord) accessibilityRecordCompat.getImpl());
    }

    public static AccessibilityRecordCompat getRecord(AccessibilityEvent accessibilityEvent, int i) {
        return new AccessibilityRecordCompat(accessibilityEvent.getRecord(i));
    }

    public static void setAccessibilityDataSensitive(AccessibilityEvent accessibilityEvent, boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2291761EgN.LIZIZ(accessibilityEvent, z);
        }
    }
}
