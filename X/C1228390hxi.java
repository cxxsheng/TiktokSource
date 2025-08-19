package X;

import Y.ARunnableS362S0100000_26;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.views.RtlViewPager;
import java.util.Objects;
import t.TimonTransmit;

/* renamed from: X.0hxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228390hxi {
    public static void LIZ(final RtlViewPager rtlViewPager) {
        final View view = rtlViewPager;
        while (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof ViewPagerBottomSheetBehavior)) {
                rtlViewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener(rtlViewPager, view) { // from class: X.0hxh
                    public final ViewPager a;
                    public final ViewPagerBottomSheetBehavior<View> b;

                    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        ViewPager viewPager = this.a;
                        ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior = this.b;
                        Objects.requireNonNull(viewPagerBottomSheetBehavior);
                        TimonTransmit.android_view_View_post(viewPager, new ARunnableS362S0100000_26(viewPagerBottomSheetBehavior, 9));
                    }

                    {
                        this.a = rtlViewPager;
                        this.b = ViewPagerBottomSheetBehavior.LJFF(view);
                    }
                });
                return;
            }
            Object parent = view.getParent();
            if (parent == null || !(parent instanceof View)) {
                return;
            } else {
                view = (View) parent;
            }
        }
    }
}
