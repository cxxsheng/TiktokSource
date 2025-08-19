package X;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: X.1CVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235731CVs {
    public static CharSequence LIZIZ(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void LIZJ(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }

    public static Object LIZ(int i, float f, float f2, float f3) {
        return new AccessibilityNodeInfo.RangeInfo(i, f, f2, f3);
    }
}
