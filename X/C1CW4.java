package X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1CW4, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CW4 extends AccessibilityDelegateCompat {
    public final RecyclerView a;
    public final C1CW3 b;

    public AccessibilityDelegateCompat LIZ() {
        return this.b;
    }

    public C1CW4(RecyclerView recyclerView) {
        this.a = recyclerView;
        AccessibilityDelegateCompat accessibilityDelegateCompatLIZ = LIZ();
        if (accessibilityDelegateCompatLIZ != null && (accessibilityDelegateCompatLIZ instanceof C1CW3)) {
            this.b = (C1CW3) accessibilityDelegateCompatLIZ;
        } else {
            this.b = new C1CW3(this);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !this.a.hasPendingAdapterUpdates()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        if (!this.a.hasPendingAdapterUpdates() && this.a.getLayoutManager() != null) {
            this.a.getLayoutManager().onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (!this.a.hasPendingAdapterUpdates() && this.a.getLayoutManager() != null) {
            return this.a.getLayoutManager().performAccessibilityAction(i, bundle);
        }
        return false;
    }
}
