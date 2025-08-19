package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.0XIR, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XIR extends ViewPager.SimpleOnPageChangeListener {
    public final ViewPager a;
    public final ViewPagerBottomSheetBehavior b;

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0XIS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.a.b;
                Reference reference = viewPagerBottomSheetBehavior.o;
                if (reference == null) {
                    return;
                }
                viewPagerBottomSheetBehavior.p = new WeakReference<>(viewPagerBottomSheetBehavior.findScrollingChild((View) reference.get()));
            }
        });
    }

    public C0XIR(ViewPager viewPager, ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior) {
        this.a = viewPager;
        this.b = viewPagerBottomSheetBehavior;
    }
}
