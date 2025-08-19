package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;

/* renamed from: X.0Wm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837180Wm1 {
    public static void LIZ(View view) throws Resources.NotFoundException {
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        if (statusBarHeight > 0 && view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin > 0) {
                marginLayoutParams.topMargin = statusBarHeight;
            }
        }
    }
}
