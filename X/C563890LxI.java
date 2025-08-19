package X;

import Y.ARunnableS344S0100000_6;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import t.TimonTransmit;

/* renamed from: X.0LxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563890LxI extends AccessibilityDelegateCompat {
    public boolean a;
    public final /* synthetic */ C0BCK b;

    public C563890LxI(C0BCK c0bck) {
        this.b = c0bck;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent != null) {
            int eventType = accessibilityEvent.getEventType();
            if (eventType != 1 && eventType != 4) {
                if (eventType == 65536) {
                    this.a = false;
                }
            } else {
                accessibilityEvent.setChecked(true);
                this.a = true;
                TimonTransmit.android_view_View_post(this.b.a, new ARunnableS344S0100000_6(this, 0));
            }
        }
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (accessibilityNodeInfoCompat != null && (this.a || this.b.a.isSelected())) {
            accessibilityNodeInfoCompat.setSelected(true);
            accessibilityNodeInfoCompat.addAction(131072);
        }
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        if (accessibilityNodeInfoCompat != null) {
            accessibilityNodeInfoCompat.setClassName("android.widget.Button");
        }
    }
}
