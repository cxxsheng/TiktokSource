package X;

import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment;

/* renamed from: X.0Pg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655160Pg7 extends AbstractC655170Pg8 {
    public final /* synthetic */ BaseFirstLevelTabFragment a;

    public C655160Pg7(BaseFirstLevelTabFragment baseFirstLevelTabFragment) {
        this.a = baseFirstLevelTabFragment;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        BaseFirstLevelTabFragment.onSecondLevelTabPageSelected$default(this.a, i, null, 2, null);
    }
}
