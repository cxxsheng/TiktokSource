package X;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10OE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10OE extends LazyFragmentPagerAdapter {
    public final List<C10O4> a;
    public String b;
    public final List<Fragment> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        SparseArray<T> sparseArray = new SparseArray<>();
        int size = this.mLazyItems.size();
        for (int i = 0; i < size; i++) {
            try {
                Fragment fragment = (Fragment) this.mLazyItems.get(this.mLazyItems.keyAt(i));
                if (fragment != null) {
                    sparseArray.put(getItemPosition(fragment), fragment);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.pro205", "nodsecha1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        this.mLazyItems = sparseArray;
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.a.get(i).LIZLLL();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.Fragment, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        ?? orNull = CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (orNull == 0) {
            return new Fragment();
        }
        return orNull;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10OE(FragmentManager fm, List<C10O4> dataList) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.a = dataList;
        this.c = new ArrayList();
    }
}
