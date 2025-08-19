package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564290Lxw extends AccessibilityDelegateCompat {
    public final String a;
    public final String b;

    public C564290Lxw(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.onInitializeAccessibilityEvent(host, event);
        event.setClassName(this.b);
        CharSequence contentDescription = this.a;
        if (contentDescription == null) {
            contentDescription = host.getContentDescription();
        }
        event.setContentDescription(contentDescription);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setClassName(this.b);
        CharSequence contentDescription = this.a;
        if (contentDescription == null) {
            contentDescription = host.getContentDescription();
        }
        info.setContentDescription(contentDescription);
    }
}
