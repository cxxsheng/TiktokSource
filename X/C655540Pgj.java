package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment;
import com.bytedance.android.live.uikit.viewpager.FragmentPagerAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655540Pgj extends FragmentPagerAdapter {
    public final ArrayList<BaseSecondLevelTabFragment> d;
    public final ArrayList<String> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    @Override // com.bytedance.android.live.uikit.viewpager.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        BaseSecondLevelTabFragment baseSecondLevelTabFragment = this.d.get(i);
        Intrinsics.checkNotNullExpressionValue(baseSecondLevelTabFragment, "get(...)");
        return baseSecondLevelTabFragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        String str = this.e.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C655540Pgj(FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
    }

    public final void LJJ(BaseSecondLevelTabFragment fr) {
        Intrinsics.checkNotNullParameter(fr, "fr");
        this.d.add(fr);
        this.e.add(fr.getSecondTabData().LIZIZ);
    }

    @Override // com.bytedance.android.live.uikit.viewpager.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        return objInstantiateItem;
    }
}
