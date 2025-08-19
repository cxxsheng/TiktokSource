package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.adapter;

import X.AbstractC1428230nA2;
import X.C041G;
import X.C048G;
import X.C04YG;
import X.C1424180n3V;
import X.C1462500o3J;
import X.C1462700o3d;
import X.C1462710o3e;
import X.C1462800o3n;
import X.C1463200o4R;
import X.C1463380o4j;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1462830o3q;
import X.InterfaceC1463240o4V;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenFeatureTabPageAdapter extends PagerAdapter implements LivePagerSlidingTabStrip.CustomTabProvider {
    public final InterfaceC1462830o3q a;
    public final LivePagerSlidingTabStrip b;
    public final ViewPager c;
    public final List<AbstractC1428230nA2> d;
    public final ArrayList<C1463380o4j> e = new ArrayList<>();
    public final ArrayList<C1463200o4R> f = new ArrayList<>();
    public final Map<Integer, WeakReference<RecyclerView>> g = new LinkedHashMap();
    public Function3<? super RecyclerView, ? super LinearLayoutManager, ? super Integer, Unit> h;
    public View.OnClickListener i;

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
                    c1462800o3n.setData(LJJIFFI(Long.valueOf(c1463380o4j2.LIZ), c1463380o4j2.LIZIZ));
                    return -1;
                }
                return -2;
            }
            return -2;
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Intrinsics.areEqual(p0, p1);
    }

    public final void LJJ(List<C1463380o4j> items, List<C1463200o4R> tabNameList) {
        List<C1462500o3J> list;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        this.e.clear();
        Object obj = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || value.visibilityRange != 11) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1463380o4j) next).LIZ == 6) {
                    obj = next;
                    break;
                }
            }
            C1463380o4j c1463380o4j = (C1463380o4j) obj;
            if (c1463380o4j != null && (list = c1463380o4j.LIZIZ) != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS388S0000000_30.get$arr$(136));
            }
        }
        this.e.addAll(items);
        this.f.clear();
        this.f.addAll(tabNameList);
        notifyDataSetChanged();
    }

    public final List<C1462500o3J> LJJIFFI(Long l, List<C1462500o3J> list) {
        if (l != null && l.longValue() == 6) {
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
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.048G] */
    @Override // com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip.CustomTabProvider
    public final View getPageCustomTab(Context context, int i) {
        C041G c041g;
        boolean z;
        boolean z2;
        int i2;
        InterfaceC1162204Zt<Room> room;
        CharSequence pageTitle = getPageTitle(i);
        if (pageTitle == null) {
            pageTitle = "";
        }
        if (Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f11a8a8), pageTitle)) {
            TextView textView = new TextView(context);
            textView.setText(pageTitle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
            textView.setTextSize(13.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            ImageView imageView = new ImageView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 290));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(22.0f), C1621630sBy.LIZJ(22.0f)));
            imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086797));
            Intrinsics.checkNotNull(context);
            c041g = new C048G(context, imageView, textView);
        } else {
            Intrinsics.checkNotNull(context);
            c041g = new C041G(context, pageTitle);
        }
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        boolean z3 = true;
        if (value != null) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C1424180n3V.LIZ.getValue().LIZJ()) {
            ViewPager viewPager = this.c;
            if (viewPager == null || i != viewPager.getCurrentItem()) {
                z3 = false;
            }
            z2 = z3;
        }
        if (z) {
            if (z2) {
                i2 = R.color.__res_0x7f062146;
            } else {
                i2 = R.color.__res_0x7f062149;
            }
        } else if (z2) {
            i2 = R.color.__res_0x7f062147;
        } else {
            i2 = R.color.__res_0x7f06214a;
        }
        c041g.setColor(C1621630sBy.LJ(i2));
        if (!z && (c041g instanceof C041G)) {
            C041G c041g2 = c041g;
            if (z2) {
                c041g2.setTextSize(15.0f);
            } else {
                c041g2.setTextSize(13.0f);
                return c041g;
            }
        }
        return c041g;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        RecyclerView recyclerView;
        ViewPager viewPager;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3fd7, container, false);
        Function3<? super RecyclerView, ? super LinearLayoutManager, ? super Integer, Unit> function3 = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new LinearLayoutManager(container.getContext()));
            List<C1462500o3J> listLJJIFFI = this.e.get(i).LIZIZ;
            ArrayList arrayList = new ArrayList();
            if (C1424180n3V.LIZ.getValue().LIZIZ()) {
                listLJJIFFI = LJJIFFI(Long.valueOf(this.e.get(i).LIZ), listLJJIFFI);
                arrayList.add(new C1462710o3e(this.a));
            }
            arrayList.add(new C1462700o3d(this.a));
            recyclerView.setAdapter(new C1462800o3n(Long.valueOf(this.e.get(i).LIZ), listLJJIFFI, arrayList));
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

    public final void LJJI(List<C1463200o4R> data, ViewPager viewPager, Map<String, ? extends Object> map) {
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

    public OpenFeatureTabPageAdapter(InterfaceC1463240o4V interfaceC1463240o4V, LivePagerSlidingTabStrip livePagerSlidingTabStrip, ViewPager viewPager, List list) {
        this.a = interfaceC1463240o4V;
        this.b = livePagerSlidingTabStrip;
        this.c = viewPager;
        this.d = list;
    }
}
