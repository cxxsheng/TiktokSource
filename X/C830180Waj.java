package X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.0Waj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830180Waj {
    public static final void LIZ(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(i);
        }
    }
}
