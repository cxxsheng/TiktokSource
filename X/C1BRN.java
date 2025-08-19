package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.constant.Quadruple;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.ui.LazyMainPagerAdapter;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BRN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRN extends LazyMainPagerAdapter {
    public final FragmentManager n;
    public final C1BRP o;
    public boolean p;

    @Override // com.ss.android.ugc.aweme.homepage.ui.LazyMainPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return -2;
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.LazyMainPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        this.mLazyItems.remove(i);
        LJJIIJ(i);
        this.j.remove(i);
        C1BRP c1brp = this.o;
        if (c1brp != null) {
            c1brp.LIZ(this.j);
        }
        if ((item instanceof Fragment) && this.p) {
            C1BTG c1btg = C1BTG.LIZIZ;
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hot switch, destroyItem ");
            sb.append(item);
            sb.append('.');
            c1btg.LIZLLL(str, StringBuilderCache.release(sb));
            this.mCurTransaction.remove((Fragment) item);
        }
    }

    public final int LJJIIZ(FlippableViewPager viewPager, int i, MultiTabChangeEvent.Reason reason) {
        int iLJIJI;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1BTG c1btg = C1BTG.LIZIZ;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curFeedListType: ");
        sb.append(i);
        sb.append(", shouldReloadTab: ");
        sb.append(false);
        c1btg.LIZLLL(str, StringBuilderCache.release(sb));
        Quadruple<String[], int[], String[], String[]> contentForMainFragment = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getContentForMainFragment();
        int[] iArr = this.e;
        int[] second = contentForMainFragment.getSecond();
        FragmentTransaction fragmentTransactionBeginTransaction = this.n.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        for (int i2 : iArr) {
            if (!ArraysKt___ArraysKt.contains(second, i2)) {
                int iIndexOf = ArraysKt___ArraysKt.indexOf(this.e, i2);
                this.mLazyItems.remove(iIndexOf);
                LJJIIJ(iIndexOf);
                this.j.remove(iIndexOf);
                Fragment fragmentCd = Cd(i2);
                if (fragmentCd != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentCd);
                }
            }
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        String[] first = contentForMainFragment.getFirst();
        Intrinsics.checkNotNullParameter(first, "<set-?>");
        this.d = first;
        int[] second2 = contentForMainFragment.getSecond();
        Intrinsics.checkNotNullParameter(second2, "<set-?>");
        this.e = second2;
        ArrayList arrayList = new ArrayList(second2.length);
        int length = second2.length;
        for (int i3 = 0; i3 < length; i3++) {
            arrayList.add("");
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        this.i = mutableList;
        String[] third = contentForMainFragment.getThird();
        Intrinsics.checkNotNullParameter(third, "<set-?>");
        this.f = third;
        String[] forth = contentForMainFragment.getForth();
        Intrinsics.checkNotNullParameter(forth, "<set-?>");
        this.g = forth;
        int iIndexOf2 = ArraysKt___ArraysKt.indexOf(this.e, i);
        if (iIndexOf2 < 0) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
                iLJIJI = C1BTA.LIZIZ.LJIJI("homepage_hot_container");
            } else {
                iLJIJI = 0;
            }
            iIndexOf2 = ArraysKt___ArraysKt.indexOf(this.e, iLJIJI);
        }
        LJJ(Integer.valueOf(i));
        this.p = false;
        String str2 = (String) ArraysKt___ArraysKt.getOrNull(this.g, iIndexOf2);
        if (str2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MultiTabPageAdapter_reload_reason_");
            sb2.append(reason);
            C1BNC.LIZIZ(str2, new TabRouteConfig("MultiTabPageAdapter", "hot_switch", StringBuilderCache.release(sb2), 0));
        }
        viewPager.setCurrentItemWithoutScroll(iIndexOf2);
        viewPager.setForceDispatchOnSelected(true);
        notifyDataSetChanged();
        viewPager.setForceDispatchOnSelected(false);
        this.p = false;
        return iIndexOf2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BRN(AbsFragment mainFragment, Context context, FragmentManager fm, C1BRQ c1brq) {
        super(mainFragment, context, fm, c1brq);
        Intrinsics.checkNotNullParameter(mainFragment, "mainFragment");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.n = fm;
        this.o = c1brq;
    }
}
