package X;

import Y.ARunnableS349S0100000_13;
import androidx.viewpager.widget.ViewPager;
import t.TimonTransmit;

/* renamed from: X.0LN2, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0LN2 extends ViewPager.SimpleOnPageChangeListener {
    public final /* synthetic */ C0LMC a;

    public C0LN2(C0LMC c0lmc) {
        this.a = c0lmc;
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (i != this.a.mCurIndex) {
            C833610WgG.LIZ().edit().putBoolean("show_commerce_hybrid_swipe_guide", false).apply();
            TimonTransmit.android_view_View_post(this.a.mViewPager, new ARunnableS349S0100000_13(this, 3));
        }
    }
}
