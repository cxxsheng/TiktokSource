package X;

import android.text.TextUtils;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1474405j9 {
    @JvmStatic
    public static final void LIZ(View view, final String str) {
        if (view != null && str != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05j8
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
}
