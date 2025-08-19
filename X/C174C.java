package X;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPersonalPkLaunchFragmentNew;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorTeamPkLaunchFragmentNew;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C174C extends FragmentPagerAdapter {
    public final SparseArray<Fragment> a;
    public final /* synthetic */ MultiAnchorPkLaunchDialogNew b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (i != 0) {
            if (i != 1) {
                return new Fragment();
            }
            MultiAnchorTeamPkLaunchFragmentNew multiAnchorTeamPkLaunchFragmentNew = new MultiAnchorTeamPkLaunchFragmentNew(this.b.metricUtil);
            multiAnchorTeamPkLaunchFragmentNew.e = this.b;
            return multiAnchorTeamPkLaunchFragmentNew;
        }
        MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew = this.b;
        MultiAnchorPersonalPkLaunchFragmentNew multiAnchorPersonalPkLaunchFragmentNew = new MultiAnchorPersonalPkLaunchFragmentNew(multiAnchorPkLaunchDialogNew.dataCenter, multiAnchorPkLaunchDialogNew.metricUtil);
        multiAnchorPersonalPkLaunchFragmentNew.e = this.b;
        return multiAnchorPersonalPkLaunchFragmentNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C174C(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.b = multiAnchorPkLaunchDialogNew;
        this.a = new SparseArray<>(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        this.a.put(i, objInstantiateItem);
        return objInstantiateItem;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, i, object);
        this.a.remove(i);
    }
}
