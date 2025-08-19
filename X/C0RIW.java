package X;

import Y.ARunnableS352S0100000_16;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import t.TimonTransmit;

/* renamed from: X.0RIW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RIW extends AccessibilityDelegateCompat {
    public boolean a;
    public final /* synthetic */ C687160Qqd b;

    public C0RIW(C687160Qqd c687160Qqd) {
        this.b = c687160Qqd;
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
                TimonTransmit.android_view_View_post(this.b.a, new ARunnableS352S0100000_16(this, 21));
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
