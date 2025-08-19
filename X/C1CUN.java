package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.tabs.DuxTabLayout;

/* renamed from: X.1CUN, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CUN implements ViewPager.OnAdapterChangeListener {
    public boolean a;
    public final /* synthetic */ DuxTabLayout b;

    public C1CUN(DuxTabLayout duxTabLayout) {
        this.b = duxTabLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        DuxTabLayout duxTabLayout = this.b;
        if (duxTabLayout.A == viewPager) {
            duxTabLayout.LJIILL(pagerAdapter2, this.a);
        }
    }
}
