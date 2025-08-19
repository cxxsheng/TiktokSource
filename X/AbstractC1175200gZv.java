package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0gZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1175200gZv extends LazyPagerAdapter<Fragment> {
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

    public AbstractC1175200gZv(FragmentManager fragmentManager) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJ(Fragment fragment) {
        T t2 = this.mCurrentItem;
        if (fragment != t2) {
            if (t2 != 0) {
                ((Fragment) t2).setMenuVisibility(false);
                ((Fragment) this.mCurrentItem).setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.mCurrentItem = fragment;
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

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.b == null) {
            this.b = this.a.beginTransaction();
        }
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), getItemId(i));
        Fragment fragmentFindFragmentByTag = this.a.findFragmentByTag(strMakeFragmentName);
        if (fragmentFindFragmentByTag != null) {
            this.b.attach(fragmentFindFragmentByTag);
        } else {
            fragmentFindFragmentByTag = getItem(viewGroup, i);
            if (fragmentFindFragmentByTag instanceof LazyFragmentPagerAdapter.Laziable) {
                this.mLazyItems.put(i, fragmentFindFragmentByTag);
            } else {
                this.b.add(viewGroup.getId(), fragmentFindFragmentByTag, strMakeFragmentName);
            }
        }
        this.b.show(fragmentFindFragmentByTag);
        if (fragmentFindFragmentByTag != this.mCurrentItem) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            fragmentFindFragmentByTag.setUserVisibleHint(false);
        }
        return fragmentFindFragmentByTag;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.b == null) {
            this.b = this.a.beginTransaction();
        }
        if (this.a.findFragmentByTag(makeFragmentName(viewGroup.getId(), getItemId(i))) == null) {
            this.b.detach((Fragment) obj);
        } else {
            this.mLazyItems.remove(i);
        }
        this.b.hide((Fragment) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.c != i && this.d.booleanValue()) {
            this.d = Boolean.FALSE;
            return;
        }
        this.c = i;
        if (isLazyItem(i)) {
            addLazyItem(viewGroup, i);
            finishUpdate(viewGroup);
        }
        ?? r5 = (Fragment) obj;
        T t2 = this.mCurrentItem;
        if (r5 != t2) {
            if (t2 != 0) {
                ((Fragment) t2).setMenuVisibility(false);
                ((Fragment) this.mCurrentItem).setUserVisibleHint(false);
            }
            if (r5 != 0) {
                r5.setMenuVisibility(true);
                r5.setUserVisibleHint(true);
            }
            this.mCurrentItem = r5;
        }
    }
}
