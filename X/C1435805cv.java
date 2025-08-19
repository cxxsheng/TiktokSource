package X;

import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1435805cv {
    public static void LIZIZ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05Ab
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

    public static void LIZJ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05Ac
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

    public static void LIZ(View view, String str) {
        AccessibilityManager accessibilityManager;
        if (view != null && !TextUtils.isEmpty(str) && (accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility")) != null && accessibilityManager.isEnabled()) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setAccessibilityPaneTitle(str);
                view.setAccessibilityPaneTitle(null);
            } else {
                view.announceForAccessibility(str);
            }
        }
    }

    public static void LIZLLL(View view, String str, boolean z) {
        String str2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        if (z) {
            str2 = "已开启";
        } else {
            str2 = "已关闭";
        }
        spannableStringBuilder.append(' ').append((CharSequence) str2).append(' ').append((CharSequence) view.getContext().getResources().getString(R.string.__res_0x7f113ab5));
        LIZIZ(view, spannableStringBuilder.toString());
    }
}
