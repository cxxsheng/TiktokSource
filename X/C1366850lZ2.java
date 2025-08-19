package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* renamed from: X.0lZ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366850lZ2 extends FragmentStatePagerAdapter {
    public final ViewPager a;
    public boolean b;
    public boolean c;
    public final InterfaceC1366820lYz d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        if (i == 1) {
            C1359160lMd c1359160lMd = new C1359160lMd();
            c1359160lMd.c = this.b;
            return c1359160lMd;
        }
        InterfaceC1366820lYz interfaceC1366820lYz = this.d;
        C1366840lZ1 c1366840lZ1 = new C1366840lZ1();
        c1366840lZ1.p = interfaceC1366820lYz;
        c1366840lZ1.j = this.b;
        c1366840lZ1.k = this.c;
        return c1366840lZ1;
    }

    public C1366850lZ2(FragmentManager fragmentManager, ViewPager viewPager, InterfaceC1366820lYz interfaceC1366820lYz) {
        super(fragmentManager);
        this.a = viewPager;
        this.d = interfaceC1366820lYz;
    }
}
