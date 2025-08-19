package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.lazy.LazyAdapterOptExperiment;
import java.util.ArrayList;

/* renamed from: X.0Xfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858780Xfl extends C858760Xfj {
    public final ArrayList<Fragment> j;
    public FragmentTransaction k;
    public Fragment l;

    @Override // X.C858760Xfj
    public final void LJJIIZ(String str) {
        C858740Xfh c858740XfhLJJIIZI = LJJIIZI(str);
        if (c858740XfhLJJIIZI != null) {
            LJJIJL(c858740XfhLJJIIZI);
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.k;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitNowAllowingStateLoss();
            this.k = null;
        }
    }

    @Override // X.C858760Xfj
    public final void LJJIIJ(int i) {
        C858740Xfh c858740Xfh;
        if (i >= 0 && i < ((ArrayList) this.e).size() && (c858740Xfh = (C858740Xfh) ((ArrayList) this.e).get(i)) != null) {
            LJJIJL(c858740Xfh);
        }
    }

    @Override // X.C858760Xfj
    public final <T> void LJJIJIIJI(Class<T> cls) {
        for (int i = 0; i < this.j.size(); i++) {
            Fragment fragment = this.j.get(i);
            if (fragment != null && TextUtils.equals(cls.getName(), fragment.getClass().getName())) {
                this.j.set(i, null);
                String strMakeFragmentName = C858760Xfj.makeFragmentName(this.g, getItemId(i));
                if (this.f.findFragmentByTag(strMakeFragmentName) == null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = this.f.beginTransaction();
                    if (C02Q0.LIZ(this.f)) {
                        fragmentTransactionBeginTransaction.add(this.g, fragment, strMakeFragmentName);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    } else {
                        fragmentTransactionBeginTransaction.add(this.g, fragment, strMakeFragmentName);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                }
            }
        }
    }

    public final void LJJIJL(C858740Xfh c858740Xfh) {
        Fragment fragment;
        int size = this.j.size();
        int i = c858740Xfh.LJFF;
        if (size > i && (fragment = this.j.get(i)) != null) {
            this.j.set(c858740Xfh.LJFF, null);
            String strMakeFragmentName = C858760Xfj.makeFragmentName(this.g, getItemId(c858740Xfh.LJFF));
            if (this.f.findFragmentByTag(strMakeFragmentName) == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.f.beginTransaction();
                if (C02Q0.LIZ(this.f)) {
                    fragmentTransactionBeginTransaction.add(this.g, fragment, strMakeFragmentName);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } else {
                    fragmentTransactionBeginTransaction.add(this.g, fragment, strMakeFragmentName);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            }
        }
    }

    public C858780Xfl(FragmentManager fragmentManager, int i) {
        super(fragmentManager, i);
        this.j = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C858760Xfj, X.C0BKZ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment fragment;
        this.g = viewGroup.getId();
        FragmentTransaction fragmentTransaction = this.k;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentTransaction;
        if (fragmentTransaction == null) {
            fragmentTransactionBeginTransaction = this.f.beginTransaction();
        }
        String strMakeFragmentName = C858760Xfj.makeFragmentName(this.g, getItemId(i));
        Fragment fragmentFindFragmentByTag = this.f.findFragmentByTag(strMakeFragmentName);
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.attach(fragmentFindFragmentByTag);
            fragment = fragmentFindFragmentByTag;
        } else {
            Fragment item = getItem(i);
            if (this.l != item && (item instanceof InterfaceC858790Xfm) && ((InterfaceC858790Xfm) item).SU()) {
                while (this.j.size() <= i) {
                    this.j.add(null);
                }
                this.j.set(i, item);
                fragment = item;
            } else {
                fragmentTransactionBeginTransaction.add(this.g, item, strMakeFragmentName);
                fragment = item;
            }
        }
        if ((this.l != null || !LazyAdapterOptExperiment.LIZ()) && this.l != fragment) {
            fragment.setMenuVisibility(false);
            fragment.setUserVisibleHint(false);
        }
        if (this.k == null && !fragmentTransactionBeginTransaction.isEmpty()) {
            this.k = fragmentTransactionBeginTransaction;
        }
        CommonPageFragment commonPageFragment = (CommonPageFragment) fragment;
        LJJIII(commonPageFragment);
        this.b.put(Integer.valueOf(i), commonPageFragment);
        LJJIFFI(this.b);
        return fragment;
    }

    @Override // X.C858760Xfj, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment;
        if (this.j.size() > i && (fragment = this.j.get(i)) != null) {
            if (fragment == obj) {
                this.j.set(i, null);
                return;
            }
            throw new IllegalStateException("destroy: lazy fragment not match");
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.j.size() > i && this.j.get(i) != null) {
            Fragment fragment = this.j.get(i);
            if (fragment == obj) {
                this.j.set(i, null);
                String strMakeFragmentName = C858760Xfj.makeFragmentName(viewGroup.getId(), getItemId(i));
                if (this.f.findFragmentByTag(strMakeFragmentName) == null) {
                    if (this.k == null) {
                        this.k = this.f.beginTransaction();
                    }
                    this.k.add(viewGroup.getId(), fragment, strMakeFragmentName);
                }
            } else {
                throw new IllegalStateException("primary: lazy fragment not match");
            }
        }
        Fragment fragment2 = this.l;
        if (fragment2 != obj) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.l.setUserVisibleHint(false);
            }
            Fragment fragment3 = (Fragment) obj;
            this.l = fragment3;
            fragment3.setMenuVisibility(true);
            this.l.setUserVisibleHint(true);
        }
    }
}
