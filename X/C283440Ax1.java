package X;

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
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ax1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283440Ax1 extends AbstractC280320Arz {
    public final ArrayList<Fragment> d;
    public final ArrayList<String> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C283440Ax1(final FragmentManager fm) {
        new PagerAdapter(fm) { // from class: X.0Arz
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

            {
                this.a = fm;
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

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup viewGroup, int i) {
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
                    C283440Ax1 c283440Ax1 = (C283440Ax1) this;
                    if (i >= 0 && i < c283440Ax1.d.size()) {
                        fragmentFindFragmentByTag = c283440Ax1.d.get(i);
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
            public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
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
            public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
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
        };
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (i >= 0 && i < this.e.size()) {
            return this.e.get(i);
        }
        return null;
    }

    public final void LJJ(List<? extends Fragment> fragments, List<String> titles) {
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        Intrinsics.checkNotNullParameter(titles, "titles");
        if (fragments.isEmpty()) {
            return;
        }
        if (fragments.size() <= titles.size()) {
            this.e.addAll(titles);
            this.d.addAll(fragments);
            notifyDataSetChanged();
            return;
        }
        throw new RuntimeException("titles.size is smaller than fragments.size");
    }
}
