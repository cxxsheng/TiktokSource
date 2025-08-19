package X;

import androidx.viewpager.widget.ViewPager;

/* renamed from: X.0Wrv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840840Wrv implements ViewPager.OnPageChangeListener {
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C1273370j8G.LIZ.getClass();
                    C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
                    if (c1273390j8ILIZIZ != null) {
                        c1273390j8ILIZIZ.LIZJ(2);
                        return;
                    }
                    return;
                }
                return;
            }
            C1273370j8G.LIZ.getClass();
            C1273390j8I c1273390j8ILIZIZ2 = C1273370j8G.LIZIZ();
            if (c1273390j8ILIZIZ2 == null) {
                return;
            }
            c1273390j8ILIZIZ2.LIZJ(1);
            return;
        }
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ3 = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ3 == null) {
            return;
        }
        c1273390j8ILIZIZ3.LIZJ(0);
    }
}
