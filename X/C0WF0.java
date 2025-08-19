package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: X.0WF0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WF0 {
    public static View LIZ(ViewPager viewPager) {
        int currentItem = viewPager.getCurrentItem();
        for (int i = 0; i < viewPager.getChildCount(); i++) {
            View childAt = viewPager.getChildAt(i);
            ViewPager.LayoutParams layoutParams = (ViewPager.LayoutParams) childAt.getLayoutParams();
            try {
                if (!layoutParams.LIZ && currentItem == layoutParams.position) {
                    return childAt;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
