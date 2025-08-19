package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.0hwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1227900hwv extends ViewPager.SimpleOnPageChangeListener {
    public final ViewPager a;
    public final VisualBottomSheetBehavior b;

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0hwu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.a.b;
                Reference reference = visualBottomSheetBehavior.f10132t;
                if (reference == null) {
                    return;
                }
                visualBottomSheetBehavior.u = new WeakReference<>(visualBottomSheetBehavior.findScrollingChild((View) reference.get()));
            }
        });
    }

    public C1227900hwv(ViewPager viewPager, VisualBottomSheetBehavior visualBottomSheetBehavior) {
        this.a = viewPager;
        this.b = visualBottomSheetBehavior;
    }
}
