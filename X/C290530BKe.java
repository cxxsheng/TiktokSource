package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import java.util.List;

/* renamed from: X.0BKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290530BKe<T extends AmeBaseFragment> extends FragmentPagerAdapter {
    public final List<T> a;
    public final FragmentTransaction b;
    public final FragmentManager c;

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return this.a.get(i);
    }

    public C290530BKe(FragmentManager fragmentManager, List<T> list) {
        super(fragmentManager);
        this.a = list;
        this.c = fragmentManager;
        this.b = fragmentManager.beginTransaction();
    }
}
