package X;

import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;

/* renamed from: X.1Dfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266031Dfy implements ViewPager.OnPageChangeListener {
    public int a;
    public int b;
    public float c;
    public final /* synthetic */ C2266081Dg3 d;

    public final void reset() {
        int currentItem;
        VerticalViewPager viewPager;
        PagerAdapter adapter;
        VerticalViewPager viewPager2;
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(this.d.LIZ.LIZ);
        int count = 0;
        if (baseListFragmentPanelLIZJ != null && (viewPager2 = baseListFragmentPanelLIZJ.getViewPager()) != null) {
            currentItem = viewPager2.getCurrentItem();
        } else {
            currentItem = 0;
        }
        this.a = currentItem;
        BaseListFragmentPanel baseListFragmentPanelLIZJ2 = C21600419Yp.LIZJ(this.d.LIZ.LIZ);
        if (baseListFragmentPanelLIZJ2 != null && (viewPager = baseListFragmentPanelLIZJ2.getViewPager()) != null && (adapter = viewPager.getAdapter()) != null) {
            count = adapter.getCount();
        }
        this.b = count;
        this.c = 0.0f;
    }

    public C2266031Dfy(C2266081Dg3 c2266081Dg3) {
        this.d = c2266081Dg3;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        if (i == 0) {
            InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d.LIZ.LIZIZ.d;
            if ((interfaceC2266061Dg1 == null || interfaceC2266061Dg1.d0()) && (interfaceC2266021Dfx = this.d.LIZ.LIZJ) != null) {
                interfaceC2266021Dfx.LLLLLILLIL(0, true, false);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        VerticalViewPager viewPager;
        PagerAdapter adapter;
        InterfaceC2266061Dg1 interfaceC2266061Dg1;
        int count;
        VerticalViewPager viewPager2;
        PagerAdapter adapter2;
        FragmentActivity fragmentActivity = this.d.LIZ.LIZ;
        int count2 = 0;
        if (fragmentActivity instanceof AnonymousClass1463) {
            BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(fragmentActivity);
            if (baseListFragmentPanelLIZJ != null && (viewPager2 = baseListFragmentPanelLIZJ.getViewPager()) != null && (adapter2 = viewPager2.getAdapter()) != null) {
                count = adapter2.getCount();
            } else {
                count = 0;
            }
            if (count != this.b) {
                this.b = count;
                this.a = i;
            }
        }
        if (i != this.a && this.b > 1 && ((interfaceC2266061Dg1 = this.d.LIZ.LIZIZ.d) == null || interfaceC2266061Dg1.d0())) {
            C2266081Dg3 c2266081Dg3 = this.d;
            InterfaceC2266021Dfx interfaceC2266021Dfx = c2266081Dg3.LIZ.LIZJ;
            if (interfaceC2266021Dfx != null) {
                if (interfaceC2266021Dfx.getOpenState() == 3 || interfaceC2266021Dfx.getOpenState() == 1) {
                    C109X.LIZ("MultiScreenViewPagerHelper", "try close drawer because onPageSelected");
                    c2266081Dg3.LJII(true);
                    return;
                }
                return;
            }
            return;
        }
        BaseListFragmentPanel baseListFragmentPanelLIZJ2 = C21600419Yp.LIZJ(this.d.LIZ.LIZ);
        if (baseListFragmentPanelLIZJ2 != null && (viewPager = baseListFragmentPanelLIZJ2.getViewPager()) != null && (adapter = viewPager.getAdapter()) != null) {
            count2 = adapter.getCount();
        }
        this.b = count2;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        float f2;
        float f3;
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d.LIZ.LIZIZ.d;
        int iIntValue = 1;
        if (interfaceC2266061Dg1 != null && !interfaceC2266061Dg1.d0()) {
            return;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.d.LIZ.LIZJ;
        if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.getOpenState() == 0) {
            return;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.d.LIZ.LIZJ;
        if (interfaceC2266021Dfx2 != null && interfaceC2266021Dfx2.getViewDragState() == 2) {
            return;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.d.LIZ.LIZJ;
        if (interfaceC2266021Dfx3 != null && !interfaceC2266021Dfx3.LLLLLL()) {
            return;
        }
        double d = f;
        if (this.a == i) {
            f2 = (float) ((d - 0.5d) * 2);
        } else {
            f2 = (float) ((0.5d - d) * 2);
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx4 = this.d.LIZ.LIZJ;
        if (interfaceC2266021Dfx4 != null && interfaceC2266021Dfx4.getOpenState() != 0 && f != 0.0f) {
            interfaceC2266021Dfx4.LLLLLILLIL(1, false, false);
            boolean zLLLLLL = interfaceC2266021Dfx4.LLLLLL();
            if (zLLLLLL) {
                f3 = f2 - this.c;
                Integer value = interfaceC2266021Dfx4.getDrawerWidthLiveData().getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                }
            } else {
                f3 = f2 - this.c;
                Integer value2 = interfaceC2266021Dfx4.getDrawerHeightLiveData().getValue();
                if (value2 != null) {
                    iIntValue = value2.intValue();
                }
            }
            interfaceC2266021Dfx4.LLLLJI((int) (f3 * iIntValue), zLLLLLL);
        }
        this.c = f2;
    }
}
