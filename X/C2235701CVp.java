package X;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.1CVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235701CVp {
    public static Bundle LIZJ(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtras();
    }

    public static Object LIZIZ(int i, float f, float f2, float f3) {
        return AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3);
    }

    public static AccessibilityNodeInfoCompat.CollectionItemInfoCompat LIZ(int i, int i2, int i3, int i4, boolean z) {
        return new AccessibilityNodeInfoCompat.CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
    }
}
