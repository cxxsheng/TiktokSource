package X;

import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y0G, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y0G {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view) {
        if (view == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0aRW
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                CharSequence contentDescription = host.getContentDescription();
                if (contentDescription != null) {
                    info.setContentDescription(contentDescription);
                }
                info.setClassName(Button.class.getName());
            }
        });
    }
}
