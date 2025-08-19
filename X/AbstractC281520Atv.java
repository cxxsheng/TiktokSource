package X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Atv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC281520Atv extends PagerAdapter {
    public final FragmentManager a;
    public FragmentTransaction b;
    public Fragment c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) {
    }

    public AbstractC281520Atv(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.b;
        if (fragmentTransaction != null) {
            try {
                fragmentTransaction.commitAllowingStateLoss();
                this.b = null;
                this.a.executePendingTransactions();
            } catch (IllegalStateException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        if (((Fragment) obj).getView() == view) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.b == null) {
            this.b = this.a.beginTransaction();
        }
        int id = viewGroup.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(id);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(String.valueOf(i));
        String strRelease = StringBuilderCache.release(sb);
        Fragment fragmentFindFragmentByTag = this.a.findFragmentByTag(strRelease);
        if (fragmentFindFragmentByTag != null) {
            this.b.attach(fragmentFindFragmentByTag);
        } else {
            C281540Atx c281540Atx = (C281540Atx) this;
            if (i < c281540Atx.d.size()) {
                String str = c281540Atx.d.get(i);
                fragmentFindFragmentByTag = new C2352821Gwf();
                Bundle bundle = new Bundle();
                bundle.putString("query_type", str);
                fragmentFindFragmentByTag.setArguments(bundle);
                c281540Atx.i.put(i, fragmentFindFragmentByTag);
            } else {
                fragmentFindFragmentByTag = null;
            }
            this.b.add(viewGroup.getId(), fragmentFindFragmentByTag, strRelease);
        }
        if (fragmentFindFragmentByTag != this.c) {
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
        if (obj instanceof Fragment) {
            try {
                Fragment fragment = (Fragment) obj;
                FragmentTransaction fragmentTransaction = this.b;
                if (fragmentTransaction != null) {
                    fragmentTransaction.detach(fragment);
                    this.b.remove(fragment);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.c;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.c.setUserVisibleHint(false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.c = fragment;
        }
    }
}
