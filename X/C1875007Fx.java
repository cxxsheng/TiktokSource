package X;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1875007Fx extends View.AccessibilityDelegate {
    public static final C1875007Fx LIZ = new C1875007Fx();

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setClassName(Button.class.getName());
    }
}
