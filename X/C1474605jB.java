package X;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1474605jB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05jA
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (!TextUtils.isEmpty(str)) {
                        host.setContentDescription(str);
                    }
                    info.setClassName("com.bytedance.ies.dmt.ui.widget.DmtTextView");
                }
            });
        }
    }

    public static void LIZJ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05AC
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (!TextUtils.isEmpty(str)) {
                        host.setContentDescription(str);
                    }
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }

    public static void LIZ(View view, String str) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Object systemService = view.getContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled()) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setAccessibilityPaneTitle(str);
                view.setAccessibilityPaneTitle(null);
            } else {
                view.announceForAccessibility(str);
            }
        }
    }
}
