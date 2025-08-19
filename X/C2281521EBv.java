package X;

import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import t.TimonTransmit;

/* renamed from: X.1EBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2281521EBv extends ViewPager.SimpleOnPageChangeListener {
    public final ViewPager a;
    public final ViewPagerBottomSheetBehavior b;

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1EBu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.a.b;
                if (viewPagerBottomSheetBehavior.mViewRef == null) {
                    return;
                }
                viewPagerBottomSheetBehavior.invalidateScrollingChild();
            }
        });
    }

    public C2281521EBv(ViewPager viewPager, ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior) {
        this.a = viewPager;
        this.b = viewPagerBottomSheetBehavior;
    }
}
