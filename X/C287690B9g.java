package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287690B9g extends FragmentPagerAdapter {
    public final List<Fragment> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C287690B9g(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = new ArrayList();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return (Fragment) ((ArrayList) this.a).get(i);
    }
}
