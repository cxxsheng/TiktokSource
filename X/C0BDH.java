package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BDH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BDH extends FragmentPagerAdapter {
    public final List<Fragment> a;
    public final List<String> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return this.a.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.b.get(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BDH(FragmentManager fm, List<Fragment> fragments, List<String> fragmentTitles) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        Intrinsics.checkNotNullParameter(fragmentTitles, "fragmentTitles");
        this.a = fragments;
        this.b = fragmentTitles;
    }
}
