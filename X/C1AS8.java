package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.uikit.rtl.RtlViewPager;

/* renamed from: X.1AS8, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AS8 implements ViewPager.OnPageChangeListener {
    public final ViewPager.OnPageChangeListener a;
    public final /* synthetic */ RtlViewPager b;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.a.onPageScrollStateChanged(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        PagerAdapter adapter = super/*androidx.viewpager.widget.ViewPager*/.getAdapter();
        if (this.b.isRtl() && adapter != null) {
            i = (adapter.getCount() - i) - 1;
        }
        this.a.onPageSelected(i);
    }

    public C1AS8(RtlViewPager rtlViewPager, ViewPager.OnPageChangeListener onPageChangeListener) {
        this.b = rtlViewPager;
        this.a = onPageChangeListener;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        int width = this.b.getWidth();
        PagerAdapter adapter = super/*androidx.viewpager.widget.ViewPager*/.getAdapter();
        if (this.b.isRtl() && adapter != null) {
            int count = adapter.getCount();
            float f2 = width;
            int pageWidth = ((int) ((1.0f - adapter.getPageWidth(i)) * f2)) + i2;
            while (i < count && pageWidth > 0) {
                i++;
                pageWidth -= (int) (adapter.getPageWidth(i) * f2);
            }
            i = (count - i) - 1;
            i2 = -pageWidth;
            f = i2 / (f2 * adapter.getPageWidth(i));
        }
        this.a.onPageScrolled(i, f, i2);
    }
}
