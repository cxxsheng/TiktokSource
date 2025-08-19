package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.sticker.widget.AVRtlViewPager;

/* renamed from: X.1ASK, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1ASK implements ViewPager.OnPageChangeListener {
    public final ViewPager.OnPageChangeListener a;
    public final /* synthetic */ AVRtlViewPager b;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        PagerAdapter adapter = super/*androidx.viewpager.widget.ViewPager*/.getAdapter();
        if (this.b.isRtl() && adapter != null) {
            i = (adapter.getCount() - i) - 1;
        }
        this.a.onPageSelected(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.a.onPageScrollStateChanged(i);
        AVRtlViewPager aVRtlViewPager = this.b;
        if (aVRtlViewPager.c && i == 0 && !aVRtlViewPager.isRtl() && this.b.getCurrentItem() == 0 && this.b.getScrollX() > 0) {
            this.b.setScrollX(0);
        }
    }

    public C1ASK(AVRtlViewPager aVRtlViewPager, ViewPager.OnPageChangeListener onPageChangeListener) {
        this.b = aVRtlViewPager;
        this.a = onPageChangeListener;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        PagerAdapter adapter = super/*androidx.viewpager.widget.ViewPager*/.getAdapter();
        if (this.b.isRtl() && adapter != null) {
            if (i == adapter.getCount() - 1 && f == 0.0f) {
                i--;
                i2 = this.b.getWidth();
                f = 1.0f;
            }
            this.a.onPageScrolled((r1 - (i + 1)) - 1, 1.0f - f, this.b.getWidth() - i2);
            return;
        }
        this.a.onPageScrolled(i, f, i2);
    }
}
