package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463160o4N extends PagerAdapter implements LivePagerSlidingTabStrip.CustomTabProvider {
    public final InterfaceC1462830o3q a;
    public final LivePagerSlidingTabStrip b;
    public final ViewPager c;
    public final List<AbstractC1428230nA2> d;
    public final ArrayList<C1463380o4j> e = new ArrayList<>();
    public final ArrayList<C1463200o4R> f = new ArrayList<>();
    public final Map<Integer, WeakReference<RecyclerView>> g = new LinkedHashMap();
    public Function3<? super RecyclerView, ? super LinearLayoutManager, ? super Integer, Unit> h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.f.get(i).LIZIZ;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        RecyclerView.Adapter adapter;
        C1462800o3n c1462800o3n;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (C1424180n3V.LIZ.getValue().LIZIZ()) {
            C1463380o4j c1463380o4j = null;
            if ((obj instanceof RecyclerView) && (recyclerView = (RecyclerView) obj) != null) {
                adapter = recyclerView.getAdapter();
            } else {
                adapter = null;
            }
            if ((adapter instanceof C1462800o3n) && (c1462800o3n = (C1462800o3n) adapter) != null) {
                Iterator<C1463380o4j> it = this.e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C1463380o4j next = it.next();
                    long j = next.LIZ;
                    Long l = c1462800o3n.b;
                    if (l != null && j == l.longValue()) {
                        c1463380o4j = next;
                        break;
                    }
                }
                C1463380o4j c1463380o4j2 = c1463380o4j;
                if (c1463380o4j2 != null) {
                    c1462800o3n.setData(LJJII(Long.valueOf(c1463380o4j2.LIZ), c1463380o4j2.LIZIZ));
                    return -1;
                }
                return -2;
            }
            return -2;
        }
        return -2;
    }

    public final void LJJ(int i) {
        C261090A4y c261090A4y;
        C1462800o3n c1462800o3n;
        RecyclerView recyclerView;
        if (i >= 0 && i < this.f.size() && (c261090A4y = this.f.get(i).LIZJ) != null) {
            Reference reference = (Reference) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
            RecyclerView.Adapter adapter = null;
            if (reference != null && (recyclerView = (RecyclerView) reference.get()) != null) {
                adapter = recyclerView.getAdapter();
            }
            if ((adapter instanceof C1462800o3n) && (c1462800o3n = (C1462800o3n) adapter) != null) {
                C1463380o4j c1463380o4j = this.e.get(i);
                List<C1462500o3J> listLJJII = LJJII(Long.valueOf(c1463380o4j.LIZ), c1463380o4j.LIZIZ);
                if (!TextUtils.isEmpty(c261090A4y.c)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJJII) {
                        List<String> list = ((C1462500o3J) obj).u.f5710m;
                        if (list != null && CollectionsKt___CollectionsKt.contains(list, c261090A4y.c)) {
                            arrayList.add(obj);
                        }
                    }
                    listLJJII = arrayList;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJII, 10));
                for (C1462500o3J c1462500o3J : listLJJII) {
                    c1462500o3J.D = Intrinsics.areEqual(c261090A4y.c, "热门");
                    arrayList2.add(c1462500o3J);
                }
                c1462800o3n.setData(arrayList2);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Intrinsics.areEqual(p0, p1);
    }

    public final void LJJI(List<C1463380o4j> items, List<C1463200o4R> tabNameList) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        this.e.clear();
        this.e.addAll(items);
        this.f.clear();
        this.f.addAll(tabNameList);
        notifyDataSetChanged();
    }

    public final List<C1462500o3J> LJJII(Long l, List<C1462500o3J> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1462500o3J) obj).y) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!((C1462500o3J) obj2).y) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
    }

    @Override // com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip.CustomTabProvider
    public final View getPageCustomTab(Context context, int i) {
        boolean z;
        int i2;
        ViewPager viewPager;
        CharSequence pageTitle = getPageTitle(i);
        if (pageTitle == null) {
            pageTitle = "";
        }
        Intrinsics.checkNotNull(context);
        C041G c041g = new C041G(context, pageTitle);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!C1424180n3V.LIZ.getValue().LIZJ() ? z : !((viewPager = this.c) == null || i != viewPager.getCurrentItem())) {
            i2 = R.color.__res_0x7f062148;
        } else {
            i2 = R.color.__res_0x7f06214b;
        }
        c041g.setColor(C1621630sBy.LJ(i2));
        c041g.setTextSize(15.0f);
        return c041g;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        RecyclerView recyclerView;
        ViewPager viewPager;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3fd8, container, false);
        Function3<? super RecyclerView, ? super LinearLayoutManager, ? super Integer, Unit> function3 = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new LinearLayoutManager(container.getContext()));
            List<C1462500o3J> list = this.e.get(i).LIZIZ;
            ArrayList arrayList = new ArrayList();
            InterfaceC1462830o3q interfaceC1462830o3q = this.a;
            OpenFeatureIconCallbackFrom openFeatureIconCallbackFrom = OpenFeatureIconCallbackFrom.TAB_LIST;
            arrayList.add(new C1462670o3a(interfaceC1462830o3q, openFeatureIconCallbackFrom));
            arrayList.add(new C1462680o3b(this.a, openFeatureIconCallbackFrom, null));
            C261090A4y c261090A4y = this.f.get(i).LIZJ;
            if (c261090A4y != null && !TextUtils.isEmpty(c261090A4y.c)) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    List<String> list2 = ((C1462500o3J) obj).u.f5710m;
                    if (list2 != null && CollectionsKt___CollectionsKt.contains(list2, c261090A4y.c)) {
                        arrayList2.add(obj);
                    }
                }
                list = arrayList2;
            }
            recyclerView.setAdapter(new C1462800o3n(Long.valueOf(this.e.get(i).LIZ), list, arrayList));
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.openplatform.feature_panel.adapter.OpenFeatureTabListAdapter");
            adapter.notifyDataSetChanged();
            LivePagerSlidingTabStrip livePagerSlidingTabStrip = this.b;
            if (livePagerSlidingTabStrip != null && (viewPager = this.c) != null) {
                livePagerSlidingTabStrip.setViewPager(viewPager);
            }
            Function3<? super RecyclerView, ? super LinearLayoutManager, ? super Integer, Unit> function32 = this.h;
            if (function32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInitCallback");
            } else {
                function3 = function32;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            function3.invoke(recyclerView, layoutManager, Integer.valueOf(i));
            container.addView(recyclerView);
            this.g.put(Integer.valueOf(i), new WeakReference<>(recyclerView));
            return recyclerView;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    public final void LJJIFFI(List<C1463200o4R> data, ViewPager viewPager, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<AbstractC1428230nA2> list = this.d;
        if (list != null && !list.isEmpty()) {
            for (AbstractC1428230nA2 abstractC1428230nA2 : this.d) {
                Iterator<T> it = data.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    if (abstractC1428230nA2.LIZ(((C1463200o4R) it.next()).LIZ, map) && abstractC1428230nA2.LIZIZ(data, viewPager, i)) {
                        return;
                    } else {
                        i = i2;
                    }
                }
            }
        }
    }

    public C1463160o4N(InterfaceC1463240o4V interfaceC1463240o4V, LivePagerSlidingTabStrip livePagerSlidingTabStrip, ViewPager viewPager, List list) {
        this.a = interfaceC1463240o4V;
        this.b = livePagerSlidingTabStrip;
        this.c = viewPager;
        this.d = list;
    }
}
