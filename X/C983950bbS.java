package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabFoldOptSetting;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983950bbS extends LazyFragmentPagerAdapter {
    public final InterfaceC973680bKt a;
    public final InterfaceC975880bOR b;
    public final C983440bad c;
    public int d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        this.d = this.b.re0();
        super.notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        Long lValueOf = Long.valueOf(this.b.Lw0(i));
        if (lValueOf == null) {
            lValueOf = 0L;
        }
        return lValueOf.longValue();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        return this.c.LIZ(this.a, this.b.getViewModel().LIZLLL(this.b.Lw0(i)));
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Fragment fragment;
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        if (((Boolean) NearbyC2MultiTabFoldOptSetting.LIZ.getValue()).booleanValue() && (objInstantiateItem instanceof Fragment) && (fragment = (Fragment) objInstantiateItem) != null && (view = fragment.getView()) != null) {
            view.setVisibility(0);
        }
        return objInstantiateItem;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Fragment fragment;
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (((Boolean) NearbyC2MultiTabFoldOptSetting.LIZ.getValue()).booleanValue() && (object instanceof Fragment) && (fragment = (Fragment) object) != null && (view = fragment.getView()) != null) {
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        ?? r6;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (isLazyItem(i)) {
            startUpdate(container);
            addLazyItem(container, i);
            finishUpdate(container);
        }
        if (object instanceof Fragment) {
            r6 = (Fragment) object;
        } else {
            r6 = 0;
        }
        if (r6 != this.mCurrentItem) {
            startUpdate(container);
            Fragment fragment = (Fragment) this.mCurrentItem;
            if (fragment != null) {
                fragment.setMenuVisibility(false);
            }
            T t2 = this.mCurrentItem;
            if (t2 != 0 && ((Fragment) t2).isAdded()) {
                if (this.mCurTransaction == null) {
                    this.mCurTransaction = this.mFragmentManager.beginTransaction();
                }
                FragmentTransaction fragmentTransaction = this.mCurTransaction;
                if (fragmentTransaction != null) {
                    fragmentTransaction.setMaxLifecycle((Fragment) this.mCurrentItem, Lifecycle.State.STARTED);
                }
            }
            if (r6 != 0 && r6.isAdded()) {
                r6.setMenuVisibility(true);
                if (this.mCurTransaction == null) {
                    this.mCurTransaction = this.mFragmentManager.beginTransaction();
                }
                FragmentTransaction fragmentTransaction2 = this.mCurTransaction;
                if (fragmentTransaction2 != 0) {
                    fragmentTransaction2.setMaxLifecycle(r6, Lifecycle.State.RESUMED);
                }
            }
            finishUpdate(container);
            this.mCurrentItem = r6;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983950bbS(FragmentManager fragmentManager, InterfaceC973680bKt grouponContext, InterfaceC975880bOR multiTabAbility, C983440bad grouponFeedFactory) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(grouponContext, "grouponContext");
        Intrinsics.checkNotNullParameter(multiTabAbility, "multiTabAbility");
        Intrinsics.checkNotNullParameter(grouponFeedFactory, "grouponFeedFactory");
        this.a = grouponContext;
        this.b = multiTabAbility;
        this.c = grouponFeedFactory;
    }
}
