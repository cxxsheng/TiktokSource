package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import dmt.viewpager.DmtRtlViewPager;

/* renamed from: X.19el, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21633619el implements ViewPager.OnPageChangeListener {
    public final ViewPager.OnPageChangeListener a;
    public final /* synthetic */ DmtRtlViewPager b;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.a.onPageScrollStateChanged(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        PagerAdapter adapter = super/*dmt.viewpager.DmtViewPager*/.getAdapter();
        if (this.b.LJJJJIZL() && adapter != null) {
            i = (adapter.getCount() - i) - 1;
        }
        this.a.onPageSelected(i);
    }

    public C21633619el(DmtRtlViewPager dmtRtlViewPager, ViewPager.OnPageChangeListener onPageChangeListener) {
        this.b = dmtRtlViewPager;
        this.a = onPageChangeListener;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        PagerAdapter adapter = super/*dmt.viewpager.DmtViewPager*/.getAdapter();
        if (this.b.LJJJJIZL() && adapter != null) {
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
