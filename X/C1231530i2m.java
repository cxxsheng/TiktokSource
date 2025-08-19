package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231530i2m extends LazyFragmentPagerAdapter {
    public final C1068860doP a;
    public final C1071660dsv b;
    public InterfaceC1231300i2P c;
    public final List<String> d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.d.get(i);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C1071270dsI();
        }
        C1231380i2X c1231380i2X = C1231380i2X.LIZ;
        C1068860doP c1068860doP = this.a;
        C1071660dsv c1071660dsv = this.b;
        c1231380i2X.getClass();
        InterfaceC1231300i2P interfaceC1231300i2PLIZ = C1231380i2X.LIZ(c1068860doP, c1071660dsv);
        this.c = interfaceC1231300i2PLIZ;
        return ((C2ComposerImpl) interfaceC1231300i2PLIZ).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(LazyFragmentPagerAdapter.makeFragmentName(container.getId(), getItemId(i)));
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransaction = this.mCurTransaction;
            fragmentTransaction.attach(fragmentFindFragmentByTag);
            Intrinsics.checkNotNull(fragmentTransaction);
        } else {
            if (i == 0) {
                fragmentFindFragmentByTag = new C1071270dsI();
            } else {
                C1231380i2X c1231380i2X = C1231380i2X.LIZ;
                C1068860doP c1068860doP = this.a;
                C1071660dsv c1071660dsv = this.b;
                c1231380i2X.getClass();
                InterfaceC1231300i2P interfaceC1231300i2PLIZ = C1231380i2X.LIZ(c1068860doP, c1071660dsv);
                this.c = interfaceC1231300i2PLIZ;
                fragmentFindFragmentByTag = ((C2ComposerImpl) interfaceC1231300i2PLIZ).LJIIIZ();
            }
            this.mLazyItems.put(i, fragmentFindFragmentByTag);
        }
        if ((this.mCurrentItem != 0 || callVisibleHintWhenCurrentNull()) && !Intrinsics.areEqual(fragmentFindFragmentByTag, this.mCurrentItem)) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            fragmentFindFragmentByTag.setUserVisibleHint(false);
        }
        return fragmentFindFragmentByTag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231530i2m(FragmentManager fm, C1068860doP pageData, C1071660dsv rootPageVM) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(rootPageVM, "rootPageVM");
        this.a = pageData;
        this.b = rootPageVM;
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"评论", ((C964050b5M) PhotoDetailPageRelatedRecommendExperiment.LIZIZ.getValue()).LIZLLL()});
    }
}
