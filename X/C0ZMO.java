package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.0ZMO, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZMO {
    public static void LIZ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int statusBarHeight = UIUtils.getStatusBarHeight(view.getContext());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin += statusBarHeight;
        }
    }
}
