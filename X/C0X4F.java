package X;

import android.view.View;
import android.widget.Button;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.0X4F, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X4F implements C0T9N {
    public final /* synthetic */ String LIZ;

    public C0X4F(String str) {
        this.LIZ = str;
    }

    @Override // X.C0T9N
    public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        accessibilityNodeInfoCompat.setClassName(Button.class.getName());
        accessibilityNodeInfoCompat.setContentDescription(this.LIZ);
    }
}
