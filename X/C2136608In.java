package X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.08In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2136608In {
    public static int LIZ(View view) {
        if (view == null) {
            return 0;
        }
        if (view.getHeight() == 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                return 0;
            }
            return layoutParams.height;
        }
        return view.getHeight();
    }
}
