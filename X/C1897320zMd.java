package X;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.0zMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897320zMd extends AccessibilityDelegateCompat {
    public final /* synthetic */ InterfaceC1897310zMc a;

    public C1897320zMd(InterfaceC1897310zMc interfaceC1897310zMc) {
        this.a = interfaceC1897310zMc;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        InterfaceC1897310zMc interfaceC1897310zMc = this.a;
        if (interfaceC1897310zMc != null) {
            interfaceC1897310zMc.LIZ(accessibilityNodeInfoCompat);
        }
    }
}
