package X;

import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057710dWQ extends FragmentPagerAdapter {
    public final FragmentManager a;
    public final C1057720dWR b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.LIZLLL();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C1057720dWR c1057720dWR = this.b;
        c1057720dWR.getClass();
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) c1057720dWR.LIZ, item);
        if (iIndexOf < 0) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        ActivityResultCaller activityResultCallerLIZIZ = this.b.LIZIZ(i);
        if (activityResultCallerLIZIZ instanceof InterfaceC1057810dWa) {
            return ((InterfaceC1057810dWa) activityResultCallerLIZIZ).getTabDisplayTitle();
        }
        return "";
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        Fragment fragmentLIZIZ = this.b.LIZIZ(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageAdapter getItem index ");
        sb.append(i);
        sb.append(" fragment ");
        sb.append(fragmentLIZIZ);
        sb.append(" isAdded ");
        sb.append(fragmentLIZIZ.isAdded());
        sb.append(" isDetached ");
        sb.append(fragmentLIZIZ.isDetached());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        return fragmentLIZIZ;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        long jLJ = this.b.LJ(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageAdapter getItemId position ");
        sb.append(i);
        sb.append(" type ");
        sb.append(jLJ);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        return jLJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057710dWQ(FragmentManager mFragmentManager, C1057720dWR mSupplier) {
        super(mFragmentManager);
        Intrinsics.checkNotNullParameter(mFragmentManager, "mFragmentManager");
        Intrinsics.checkNotNullParameter(mSupplier, "mSupplier");
        this.a = mFragmentManager;
        this.b = mSupplier;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Fragment fragment;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        Boolean boolValueOf2 = null;
        if (objInstantiateItem instanceof Fragment) {
            fragment = (Fragment) objInstantiateItem;
        } else {
            fragment = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageAdapter instantiateItem position ");
        sb.append(i);
        sb.append(" fragment ");
        sb.append(fragment);
        sb.append(" isAdded ");
        if (fragment != null) {
            boolValueOf = Boolean.valueOf(fragment.isAdded());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" isDetached ");
        if (fragment != null) {
            boolValueOf2 = Boolean.valueOf(fragment.isDetached());
        }
        sb.append(boolValueOf2);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        return objInstantiateItem;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object fragment) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageAdapter destroyItem position ");
        sb.append(i);
        sb.append(" fragment ");
        Fragment fragment2 = (Fragment) fragment;
        sb.append(fragment2);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.remove(fragment2);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
