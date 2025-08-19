package X;

import android.os.Build;
import android.view.View;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0d13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038260d13 {
    @JvmStatic
    public static final void LIZ(View view, CharSequence charSequence) {
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setAccessibilityPaneTitle(charSequence);
            } else {
                view.announceForAccessibility(charSequence);
            }
        }
    }
}
