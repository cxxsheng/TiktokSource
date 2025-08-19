package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.lego.lazy.LazyViewPager;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.0h6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1195220h6D extends ViewPager.SimpleOnPageChangeListener {
    public final ViewPager a;
    public final SearchBottomSheetBehavior b;

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0h6E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.a.b;
                Reference reference = searchBottomSheetBehavior.q;
                if (reference == null) {
                    return;
                }
                searchBottomSheetBehavior.r = new WeakReference<>(searchBottomSheetBehavior.findScrollingChild((View) reference.get()));
            }
        });
    }

    public C1195220h6D(LazyViewPager lazyViewPager, VisualSearchBehavior visualSearchBehavior) {
        this.a = lazyViewPager;
        this.b = visualSearchBehavior;
    }
}
