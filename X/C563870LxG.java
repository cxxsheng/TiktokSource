package X;

import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563870LxG extends AccessibilityDelegateCompat {
    public final /* synthetic */ String a;

    public C563870LxG(String str) {
        this.a = str;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setClassName(Button.class.getName());
        if (!StringsKt__StringsKt.isBlank(this.a)) {
            info.setContentDescription(this.a);
        }
    }
}
