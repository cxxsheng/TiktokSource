package X;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0LyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564520LyJ {
    public static void LIZ(View view) {
        if (view == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0LyK
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setHintText(view2.getContext().getString(R.string.__res_0x7f11016c));
            }
        });
    }

    public static void LIZIZ(final int i, SimpleDraweeView simpleDraweeView) {
        if (simpleDraweeView == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(simpleDraweeView, new AccessibilityDelegateCompat() { // from class: X.0LyI
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                String string;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (i != 0) {
                    string = view.getContext().getString(i);
                } else {
                    string = "";
                }
                accessibilityNodeInfoCompat.setHintText(string);
                accessibilityNodeInfoCompat.setClassName(string);
            }
        });
    }
}
