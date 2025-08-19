package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;

/* renamed from: X.1CUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235371CUi implements ViewPager.OnAdapterChangeListener {
    public boolean a;
    public final /* synthetic */ TabLayout b;

    public C2235371CUi(TabLayout tabLayout) {
        this.b = tabLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        TabLayout tabLayout = this.b;
        if (tabLayout.mViewPager == viewPager) {
            tabLayout.setPagerAdapter(pagerAdapter2, this.a);
        }
    }
}
