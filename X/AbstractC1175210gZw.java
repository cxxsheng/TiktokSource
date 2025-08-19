package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter;
import com.ss.android.ugc.aweme.search.mob.RepairTabCreationMonitorEvent;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0gZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1175210gZw extends LazyPagerAdapter<Fragment> {
    public final FragmentManager a;
    public FragmentTransaction b;
    public int c;
    public Boolean d = Boolean.FALSE;

    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) {
    }

    public AbstractC1175210gZw(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.b;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitAllowingStateLoss();
            this.b = null;
            this.a.executePendingTransactions();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        if (((Fragment) obj).getView() == view) {
            return true;
        }
        return false;
    }

    public final String makeFragmentName(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(i);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment addLazyItem(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) this.mLazyItems.get(i);
        if (fragment == null) {
            return null;
        }
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), getItemId(i));
        if (this.a.findFragmentByTag(strMakeFragmentName) == null) {
            if (this.b == null) {
                this.b = this.a.beginTransaction();
            }
            this.b.add(viewGroup.getId(), fragment, strMakeFragmentName);
            this.b.show(fragment);
            this.mLazyItems.remove(i);
        }
        return fragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object instantiateItem(android.view.ViewGroup r5, int r6) {
        /*
            r4 = this;
            androidx.fragment.app.FragmentTransaction r0 = r4.b
            if (r0 != 0) goto Lc
            androidx.fragment.app.FragmentManager r0 = r4.a
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            r4.b = r0
        Lc:
            long r1 = r4.getItemId(r6)
            int r0 = r5.getId()
            java.lang.String r3 = r4.makeFragmentName(r0, r1)
            androidx.fragment.app.FragmentManager r0 = r4.a
            androidx.fragment.app.Fragment r2 = r0.findFragmentByTag(r3)
            boolean r0 = X.C210000kh.LIZ
            if (r0 != 0) goto L3a
            if (r2 == 0) goto L3c
            androidx.fragment.app.FragmentTransaction r0 = r4.b
            r0.attach(r2)
        L29:
            androidx.fragment.app.FragmentTransaction r0 = r4.b
            r0.show(r2)
            T r0 = r4.mCurrentItem
            if (r2 == r0) goto L39
            r0 = 0
            r2.setMenuVisibility(r0)
            r2.setUserVisibleHint(r0)
        L39:
            return r2
        L3a:
            if (r2 != 0) goto L29
        L3c:
            java.lang.Object r2 = r4.getItem(r5, r6)
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter.Laziable
            if (r0 == 0) goto L4c
            android.util.SparseArray<T> r0 = r4.mLazyItems
            r0.put(r6, r2)
            goto L29
        L4c:
            androidx.fragment.app.FragmentTransaction r1 = r4.b
            int r0 = r5.getId()
            r1.add(r0, r2, r3)
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1175210gZw.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.b == null) {
            this.b = this.a.beginTransaction();
        }
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), getItemId(i));
        if (!C210000kh.LIZ && this.a.findFragmentByTag(strMakeFragmentName) == null) {
            this.b.detach((Fragment) obj);
        } else {
            this.mLazyItems.remove(i);
        }
        this.b.hide((Fragment) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.c != i && this.d.booleanValue() && SearchTabIndexRollbackSwitchSettings.isRepairTabCreationSwitchOpen()) {
            RepairTabCreationMonitorEvent repairTabCreationMonitorEvent = new RepairTabCreationMonitorEvent();
            repairTabCreationMonitorEvent.LJJI("need_return", ProfileManager.VERSION);
            repairTabCreationMonitorEvent.post();
            this.d = Boolean.FALSE;
            return;
        }
        this.c = i;
        if (isLazyItem(i)) {
            addLazyItem(viewGroup, i);
            finishUpdate(viewGroup);
        }
        ?? r6 = (Fragment) obj;
        T t2 = this.mCurrentItem;
        if (r6 != t2) {
            if (t2 != 0) {
                ((Fragment) t2).setMenuVisibility(false);
                ((Fragment) this.mCurrentItem).setUserVisibleHint(false);
            }
            if (r6 != 0) {
                r6.setMenuVisibility(true);
                r6.setUserVisibleHint(true);
            }
            this.mCurrentItem = r6;
        }
    }
}
