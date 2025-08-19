package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;

/* renamed from: X.1CUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235451CUq implements ViewPager.OnAdapterChangeListener {
    public boolean a;
    public final /* synthetic */ DmtTabLayout b;

    public C2235451CUq(DmtTabLayout dmtTabLayout) {
        this.b = dmtTabLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        DmtTabLayout dmtTabLayout = this.b;
        if (dmtTabLayout.C == viewPager) {
            dmtTabLayout.LJIJ(pagerAdapter2, this.a);
        }
    }
}
