package X;

import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564320Lxz extends AccessibilityDelegateCompat {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    public C564320Lxz(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setContentDescription(this.a);
        if (this.b) {
            info.setClassName(Button.class.getName());
        }
    }
}
