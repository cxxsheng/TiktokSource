package X;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategorySettingCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0N8J, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N8J extends PagerAdapter {
    public final Fragment a;
    public final C592960N7j b;
    public final MCTFMiddleware c;
    public SparseArray<Fragment> d;
    public final C0N83 e;
    public Fragment f;
    public FragmentTransaction g;
    public RecycleLazyViewPager h;
    public int i;
    public final boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C0N8I f1823m;
    public final String n;
    public final SparseArray<Fragment> o;
    public List<MallCategoryTab> p;
    public ViewGroup q;
    public final C0N8H r;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.p.size();
    }

    public final FragmentTransaction LJJII() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransaction = this.g;
        if (fragmentTransaction != null) {
            return fragmentTransaction;
        }
        FragmentManager fragmentManagerLJJIIJ = LJJIIJ();
        if (fragmentManagerLJJIIJ != null) {
            fragmentTransactionBeginTransaction = fragmentManagerLJJIIJ.beginTransaction();
        } else {
            fragmentTransactionBeginTransaction = null;
        }
        this.g = fragmentTransactionBeginTransaction;
        return fragmentTransactionBeginTransaction;
    }

    public final FragmentManager LJJIIJ() {
        if (this.a.isAdded() && !this.a.isDetached()) {
            return this.a.getChildFragmentManager();
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.q = container;
    }

    public final MallCategoryTab LJJIJ(int i) {
        return (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(this.p, i);
    }

    public final Fragment LJJIII(Integer num) {
        if (num != null && num.intValue() >= 0) {
            return this.d.get(num.intValue());
        }
        return null;
    }

    public final int LJJIIZI(int i) {
        String tabId;
        Integer intOrNull;
        MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(this.p, i);
        if (mallCategoryTab != null && (tabId = mallCategoryTab.getTabId()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(tabId)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(this.p, i);
        if (mallCategoryTab != null) {
            return mallCategoryTab.getTitle();
        }
        return null;
    }

    public final void LJJ(int i) {
        String tabId;
        MallCategoryTab mallCategoryTabLJJIJ = LJJIJ(i);
        if (mallCategoryTabLJJIJ != null && (tabId = mallCategoryTabLJJIJ.getTabId()) != null && tabId.length() != 0) {
            C0N83 c0n83 = this.e;
            c0n83.getClass();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            C0N8G c0n8g = (C0N8G) ((LinkedHashMap) c0n83.LIZIZ).get(tabId);
            if (c0n8g != null) {
                c0n83.LIZIZ.remove(tabId);
                c0n8g.E6();
            }
        }
    }

    public final boolean LJJIJIIJI(int i) {
        String tabId;
        MallCategoryTab mallCategoryTabLJJIJ = LJJIJ(i);
        if (mallCategoryTabLJJIJ != null) {
            tabId = mallCategoryTabLJJIJ.getTabId();
        } else {
            tabId = null;
        }
        if (tabId == null || tabId.length() == 0) {
            return false;
        }
        C0N83 c0n83 = this.e;
        c0n83.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (((LinkedHashMap) c0n83.LIZIZ).get(tabId) != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            FragmentTransaction fragmentTransaction = this.g;
            if (fragmentTransaction != null) {
                fragmentTransaction.commitAllowingStateLoss();
                this.g = null;
                FragmentManager fragmentManagerLJJIIJ = LJJIIJ();
                if (fragmentManagerLJJIIJ != null) {
                    fragmentManagerLJJIIJ.executePendingTransactions();
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec16", "fin1u", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LJJIIZ(java.lang.String r7) {
        /*
            r6 = this;
            r5 = 0
            r2 = 0
            if (r7 == 0) goto Lc
            int r0 = r7.length()     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto Lc
            r0 = 0
            goto Ld
        Lc:
            r0 = 1
        Ld:
            if (r0 == 0) goto L10
            return r5
        L10:
            java.util.List<com.bytedance.android.shopping.api.mall.model.MallCategoryTab> r0 = r6.p     // Catch: java.lang.Exception -> L35
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L35
        L16:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L35
            com.bytedance.android.shopping.api.mall.model.MallCategoryTab r0 = (com.bytedance.android.shopping.api.mall.model.MallCategoryTab) r0     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = r0.getTabId()     // Catch: java.lang.Exception -> L35
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)     // Catch: java.lang.Exception -> L35
            if (r0 != 0) goto L30
            int r2 = r2 + 1
            goto L16
        L2f:
            r2 = -1
        L30:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L35
            return r0
        L35:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec16"
            java.lang.String r0 = "gfrpos"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N8J.LJJIIZ(java.lang.String):java.lang.Integer");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        if ((object instanceof Fragment) && (fragment = (Fragment) object) != null && fragment.getView() == view) {
            return true;
        }
        return false;
    }

    public final String LJJIFFI(int i, ViewGroup viewGroup) {
        int iLJJIIZI = LJJIIZI(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryPageAdapter_");
        sb.append(viewGroup.getId());
        sb.append('_');
        sb.append(iLJJIIZI);
        return StringBuilderCache.release(sb);
    }

    public final Fragment addLazyItem(ViewGroup viewGroup, int i) {
        Fragment fragment;
        if (viewGroup == null || (fragment = this.o.get(i)) == null) {
            return null;
        }
        try {
            this.o.remove(i);
            Result.m1866constructorimpl(Boolean.valueOf(LJJI(viewGroup, fragment, LJJIFFI(i, viewGroup), i)));
            return fragment;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec16", "addLazyItem", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
            return fragment;
        }
    }

    public final void LJJIJIL(List<String> list, List<String> list2) {
        FragmentManager fragmentManagerLJJIIJ = LJJIIJ();
        if (fragmentManagerLJJIIJ == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManagerLJJIIJ.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        for (String tabId : list) {
            if (!((ArrayList) list2).contains(tabId)) {
                Iterator it = ((ArrayList) list).iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(tabId, it.next())) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                this.o.remove(i);
                C0N83 c0n83 = this.e;
                c0n83.getClass();
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                c0n83.LIZIZ.remove(tabId);
                c0n83.LIZ.remove(tabId);
                Fragment fragment = this.d.get(i);
                if (fragment != null) {
                    this.d.remove(i);
                    if (fragmentManagerLJJIIJ.findFragmentByTag(fragment.getTag()) != null) {
                        C0N7Q.LIZ("removeDeleteTab remove from manager fragment=" + fragment);
                        fragmentTransactionBeginTransaction.remove(fragment);
                    }
                }
            }
        }
        try {
            if (!fragmentTransactionBeginTransaction.isEmpty()) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec16", "remdeltab", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0102  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object instantiateItem(android.view.ViewGroup r8, int r9) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N8J.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0N8H] */
    public C0N8J(Fragment parentFragment, C592960N7j viewModel, MCTFMiddleware middleware) {
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        this.a = parentFragment;
        this.b = viewModel;
        this.c = middleware;
        this.d = new SparseArray<>();
        this.e = new C0N83();
        this.i = -1;
        this.j = CategorySettingCenter.LIZ();
        this.n = CategoryTabId.HOME.getId();
        this.o = new SparseArray<>();
        this.p = C0N81.LIZ;
        this.r = new ViewPager.OnPageChangeListener() { // from class: X.0N8H
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C0N8J c0n8j = this.a;
                c0n8j.l = i;
                if (i != 0) {
                    if (i == 1) {
                        c0n8j.k = true;
                    }
                } else {
                    c0n8j.k = false;
                }
                C0N8I c0n8i = c0n8j.f1823m;
                if (c0n8i != null) {
                    c0n8i.LIZ(false);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C0N94 c0n94;
                C0N8K c0n8k;
                C0N8K c0n8k2;
                C0N8J c0n8j = this.a;
                if (c0n8j.i == i) {
                    return;
                }
                MallCategoryTab mallCategoryTabLJJIJ = c0n8j.LJJIJ(i);
                String tabId = null;
                if (mallCategoryTabLJJIJ != null) {
                    tabId = mallCategoryTabLJJIJ.getTabId();
                }
                if (tabId != null && tabId.length() != 0) {
                    C0N83 c0n83 = this.a.e;
                    c0n83.getClass();
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    c0n83.LIZ.get(tabId);
                }
                C0N8I c0n8i = this.a.f1823m;
                if (c0n8i != null) {
                    c0n8i.LIZ(false);
                }
                C0N8J c0n8j2 = this.a;
                RecycleLazyViewPager recycleLazyViewPager = c0n8j2.h;
                if (recycleLazyViewPager != null && !recycleLazyViewPager.b4) {
                    if (c0n8j2.k) {
                        c0n94 = new C0N8N() { // from class: X.0N8O
                        };
                    } else {
                        c0n94 = new C0N8N() { // from class: X.0N8P
                        };
                    }
                    ActivityResultCaller activityResultCaller = (Fragment) c0n8j2.d.get(c0n8j2.i);
                    if (activityResultCaller != null && (activityResultCaller instanceof C0N8K) && (c0n8k2 = (C0N8K) activityResultCaller) != null) {
                        c0n8k2.Rs(false, c0n94);
                    }
                    ActivityResultCaller activityResultCaller2 = (Fragment) this.a.d.get(i);
                    if (activityResultCaller2 != null && (activityResultCaller2 instanceof C0N8K) && (c0n8k = (C0N8K) activityResultCaller2) != null) {
                        c0n8k.Rs(true, c0n94);
                    }
                }
                this.a.i = i;
            }
        };
    }

    public static SparseArray LJJIJL(SparseArray sparseArray, List list, List list2) {
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(list, iKeyAt);
            if (str != null) {
                int iIndexOf = ((ArrayList) list2).indexOf(str);
                Object objValueAt = sparseArray.valueAt(i);
                if (iIndexOf >= 0 && objValueAt != null) {
                    sparseArray2.put(iIndexOf, objValueAt);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateTabPotion oldPosition=");
                sb.append(iKeyAt);
                sb.append(", newPosition=");
                sb.append(iIndexOf);
                sb.append(", oldTabId=");
                sb.append(str);
                sb.append(" fragment=");
                sb.append(objValueAt);
                C0N7Q.LIZ(StringBuilderCache.release(sb));
            }
        }
        return sparseArray2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        Fragment fragment = this.o.get(i);
        Integer numValueOf = null;
        if (fragment != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyItem: position=");
            sb.append(i);
            sb.append(", cur position=");
            RecycleLazyViewPager recycleLazyViewPager = this.h;
            if (recycleLazyViewPager != null) {
                numValueOf = Integer.valueOf(recycleLazyViewPager.getCurrentItem());
            }
            sb.append(numValueOf);
            sb.append(", fragment=");
            sb.append(fragment);
            C0N7Q.LIZ(StringBuilderCache.release(sb));
            this.o.remove(i);
            this.d.remove(i);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("destroyItem: position=");
        sb2.append(i);
        sb2.append(", cur position=");
        RecycleLazyViewPager recycleLazyViewPager2 = this.h;
        if (recycleLazyViewPager2 != null) {
            numValueOf = Integer.valueOf(recycleLazyViewPager2.getCurrentItem());
        }
        sb2.append(numValueOf);
        sb2.append(", do nothing");
        C0N7Q.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        Fragment fragment;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (this.o.get(i) != null) {
            this.q = container;
            addLazyItem(container, i);
            finishUpdate(container);
        } else if (LJJIJIIJI(i)) {
            LJJ(i);
        }
        if (object instanceof Fragment) {
            fragment = (Fragment) object;
        } else {
            fragment = null;
        }
        if (fragment != this.f) {
            this.q = container;
            if (this.j) {
                Fragment fragment3 = this.f;
                if (fragment3 != null) {
                    fragment3.setMenuVisibility(false);
                }
                Fragment fragment4 = this.f;
                if (fragment4 != null) {
                    fragment4.setUserVisibleHint(false);
                }
                if (fragment != null) {
                    fragment.setMenuVisibility(true);
                    fragment.setUserVisibleHint(true);
                }
            } else {
                Fragment fragment5 = this.f;
                if (fragment5 != null) {
                    fragment5.setMenuVisibility(false);
                }
                Fragment fragment6 = this.f;
                if (fragment6 != null && fragment6.isAdded() && (fragment2 = this.f) != null) {
                    FragmentTransaction fragmentTransactionLJJII = LJJII();
                    if (fragmentTransactionLJJII != null) {
                        fragmentTransactionLJJII.setMaxLifecycle(fragment2, Lifecycle.State.STARTED);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setPrimaryItem: position=");
                    sb.append(i);
                    sb.append(", currentItem=");
                    sb.append(fragment2);
                    sb.append(" max lifecycle=STARTED");
                    C0N7Q.LIZ(StringBuilderCache.release(sb));
                }
                if (fragment != null && fragment.isAdded()) {
                    fragment.setMenuVisibility(true);
                    FragmentTransaction fragmentTransactionLJJII2 = LJJII();
                    if (fragmentTransactionLJJII2 != null) {
                        fragmentTransactionLJJII2.setMaxLifecycle(fragment, Lifecycle.State.RESUMED);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setPrimaryItem: position=");
                    sb2.append(i);
                    sb2.append(", fragment=");
                    sb2.append(fragment);
                    sb2.append(" max lifecycle=RESUMED");
                    C0N7Q.LIZ(StringBuilderCache.release(sb2));
                }
            }
            finishUpdate(container);
            this.f = fragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIIJIL(List<MallCategoryTab> newData, boolean z, boolean z2) {
        boolean z3;
        int iIntValue;
        C0N8K c0n8k;
        RecycleLazyViewPager recycleLazyViewPager;
        Intrinsics.checkNotNullParameter(newData, "newData");
        try {
            Iterator<MallCategoryTab> it = newData.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getTabId(), this.n)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() < 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                iIntValue = 0;
            } else {
                iIntValue = numValueOf.intValue();
            }
            if (newData.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = this.p.iterator();
            while (it2.hasNext()) {
                String tabId = ((MallCategoryTab) it2.next()).getTabId();
                if (tabId != null) {
                    arrayList.add(tabId);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = newData.iterator();
            while (it3.hasNext()) {
                String tabId2 = ((MallCategoryTab) it3.next()).getTabId();
                if (tabId2 != null) {
                    arrayList2.add(tabId2);
                }
            }
            if (!Intrinsics.areEqual(arrayList, arrayList2)) {
                LJJIJIL(arrayList, arrayList2);
                SparseArray<Fragment> sparseArrayLJJIJL = LJJIJL(this.d, arrayList, arrayList2);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(newData);
                this.d = sparseArrayLJJIJL;
                this.p = arrayList3;
                RecycleLazyViewPager recycleLazyViewPager2 = this.h;
                if (recycleLazyViewPager2 != null) {
                    recycleLazyViewPager2.setCurrentItemWithoutScroll(iIntValue);
                }
                if (z && (recycleLazyViewPager = this.h) != null) {
                    recycleLazyViewPager.setForceDispatchOnSelected(true);
                }
                notifyDataSetChanged();
                RecycleLazyViewPager recycleLazyViewPager3 = this.h;
                if (recycleLazyViewPager3 != null) {
                    recycleLazyViewPager3.setForceDispatchOnSelected(false);
                }
            } else {
                this.p = newData;
            }
            if (z2) {
                int size = this.d.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Fragment fragmentValueAt = this.d.valueAt(i2);
                    MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(newData, i2);
                    if (fragmentValueAt != 0 && fragmentValueAt.isAdded() && mallCategoryTab != null && (fragmentValueAt instanceof C0N8K) && (c0n8k = (C0N8K) fragmentValueAt) != null) {
                        c0n8k.YC(mallCategoryTab);
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec16", "rel2", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJI(ViewGroup container, Fragment fragment, String str, int i) {
        Fragment fragmentFindFragmentByTag;
        Fragment fragment2;
        Integer numValueOf;
        String tabId;
        C0N8K c0n8k;
        FragmentManager fragmentManagerLJJIIJ = LJJIIJ();
        if (fragmentManagerLJJIIJ != null) {
            fragmentFindFragmentByTag = fragmentManagerLJJIIJ.findFragmentByTag(str);
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (fragmentFindFragmentByTag != null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(container, "container");
        this.q = container;
        MallCategoryTab mallCategoryTabLJJIJ = LJJIJ(i);
        if (mallCategoryTabLJJIJ != null && (tabId = mallCategoryTabLJJIJ.getTabId()) != null && tabId.length() != 0) {
            boolean zAreEqual = Intrinsics.areEqual(tabId, CategoryTabId.HOME.getId());
            if ((fragment instanceof C0N8K) && (c0n8k = (C0N8K) fragment) != null) {
                c0n8k.lR(this.c);
                C592960N7j c592960N7j = this.b;
                c0n8k.zn(new C0N6Q(zAreEqual, c592960N7j.b, i, c592960N7j.a, this.c.LJIJ, c592960N7j.f));
                c0n8k.YC(mallCategoryTabLJJIJ);
            }
        }
        FragmentTransaction fragmentTransactionLJJII = LJJII();
        if (fragmentTransactionLJJII != null) {
            fragmentTransactionLJJII.add(container.getId(), fragment, str);
        }
        if (!this.j && (fragment2 = this.f) != null && fragment != fragment2 && fragment.isAdded()) {
            fragment.setMenuVisibility(false);
            FragmentTransaction fragmentTransactionLJJII2 = LJJII();
            if (fragmentTransactionLJJII2 != null) {
                fragmentTransactionLJJII2.setMaxLifecycle(fragment, Lifecycle.State.STARTED);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("commitFragmentTransaction: position=");
            sb.append(i);
            sb.append(", cur position=");
            RecycleLazyViewPager recycleLazyViewPager = this.h;
            if (recycleLazyViewPager != null) {
                numValueOf = Integer.valueOf(recycleLazyViewPager.getCurrentItem());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", fragment=");
            sb.append(fragment);
            sb.append(" max lifecycle=STARTED");
            C0N7Q.LIZ(StringBuilderCache.release(sb));
        }
        finishUpdate(container);
        return true;
    }
}
