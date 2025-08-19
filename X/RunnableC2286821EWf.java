package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.1EWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2286821EWf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HandyViewPager a;

    @Override // java.lang.Runnable
    public final void run() {
        HandyViewPager handyViewPager = this.a;
        if (handyViewPager.f != handyViewPager.g1) {
            for (int i = 0; i < ((ArrayList) this.a.x1).size(); i++) {
                ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) ((ArrayList) this.a.x1).get(i);
                HandyViewPager handyViewPager2 = this.a;
                if (handyViewPager2.y1 && onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(handyViewPager2.f);
                }
            }
            HandyViewPager handyViewPager3 = this.a;
            handyViewPager3.g1 = handyViewPager3.f;
        }
        this.a.setScrollState(0);
        this.a.LJJ();
    }

    public RunnableC2286821EWf(HandyViewPager handyViewPager) {
        this.a = handyViewPager;
    }
}
