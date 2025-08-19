package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;

/* renamed from: X.05Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1350505Ae {
    public static void LIZ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05Ad
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                    if (!TextUtils.isEmpty(str)) {
                        view2.setContentDescription(str);
                    }
                    accessibilityNodeInfoCompat.setClassName(DmtTextView.class.getName());
                }
            });
        }
    }

    public static void LIZIZ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05Af
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                    if (!TextUtils.isEmpty(str)) {
                        view2.setContentDescription(str);
                    }
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                }
            });
        }
    }
}
