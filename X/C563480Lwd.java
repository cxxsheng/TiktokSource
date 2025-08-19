package X;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563480Lwd {
    public static final int LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getSourceLayoutResId();
        }
        return -1;
    }

    public static final void onPopulateAccessibilityEvent(ViewGroup viewGroup, int i, final String label) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        if (i == -1 || i != 32768) {
            return;
        }
        viewGroup.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Lwe
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                List<CharSequence> text = event.getText();
                if (text != null) {
                    text.add(label);
                }
            }
        });
    }
}
