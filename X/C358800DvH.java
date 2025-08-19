package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358800DvH extends SlcRoundFrameLayout {
    public final SlcTemplateContext c;
    public final C360930Dyi d;
    public final C357620DtN e;
    public Map<Integer, View> f;
    public final Set<Pair<String, String>> g;
    public final Lazy h;
    public final Lazy i;
    public final C358810DvI j;

    public final SlcTemplateContext getSlcTemplateContext() {
        return this.c;
    }

    public final CartLoadMoreComponent getCartLoadMoreComponent() {
        return (CartLoadMoreComponent) this.h.getValue();
    }

    public final CartViewModel getCartViewModel() {
        return (CartViewModel) this.i.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final View LIZIZ(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.f).get(Integer.valueOf(R.id.wn6));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wn6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.f.put(Integer.valueOf(R.id.wn6), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        C359780Dwr c359780Dwr;
        C360120DxP c360120DxP;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ECSettingKeys.getEC_CART_REFRESH_CHECK_LOADING_ENABLE() && ev.getPointerCount() > 1) {
            return true;
        }
        C360930Dyi c360930Dyi = this.d;
        if (c360930Dyi != null && (c359780Dwr = c360930Dyi.LIZIZ) != null && (c360120DxP = c359780Dwr.LJI) != null && c360120DxP.LIZ) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.CartHeaderTab", "com_bytedance_android_shopping_new_cart_slice_widgets_CartHeaderTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str, String tabColor, List tabList) {
        int i;
        TabLayout.TabView tabView;
        View customView;
        View customView2;
        C358820DvJ c358820DvJ;
        Function1<String, Unit> function1;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(tabColor, "tabColor");
        ArrayList arrayList = (ArrayList) tabList;
        if (arrayList.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Iterator it = tabList.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            C358830DvK c358830DvK = (C358830DvK) it.next();
            CartViewModel cartViewModel = getCartViewModel();
            if (cartViewModel != null) {
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("tab_name", c358830DvK.LIZLLL());
                pairArr[1] = TuplesKt.to("btm", "c9319.d988420");
                pairArr[2] = TuplesKt.to("bcm_description", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab", c358830DvK.LIZLLL())));
                C358840DvL c358840DvLLIZ = c358830DvK.LIZ();
                if (c358840DvLLIZ != null) {
                    numValueOf = Integer.valueOf(c358840DvLLIZ.LIZJ());
                }
                pairArr[3] = TuplesKt.to("remind_type", numValueOf);
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cart_list_tab_show_");
                sb.append(c358830DvK.LIZLLL());
                cartViewModel.Zk1("cart_list_tab_show", StringBuilderCache.release(sb), mapMapOf);
            }
        }
        C357620DtN c357620DtN = this.e;
        if (c357620DtN != null && (function1 = c357620DtN.LIZJ) != null) {
            function1.invoke(str);
        }
        int i2 = R.id.wn6;
        if (((TabLayout) LIZIZ(R.id.wn6)).getTabCount() == arrayList.size() && ((TabLayout) LIZIZ(R.id.wn6)).getTabCount() != 0) {
            int i3 = 0;
            for (Object obj : tabList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C358830DvK c358830DvK2 = (C358830DvK) obj;
                TabLayout.Tab tabAt = ((TabLayout) LIZIZ(R.id.wn6)).getTabAt(i3);
                if (tabAt != null) {
                    customView2 = tabAt.getCustomView();
                } else {
                    customView2 = null;
                }
                if ((customView2 instanceof C358820DvJ) && (c358820DvJ = (C358820DvJ) customView2) != null) {
                    c358820DvJ.LIZIZ(c358830DvK2, tabColor);
                }
                i3 = i4;
            }
        } else {
            ((TabLayout) LIZIZ(R.id.wn6)).removeOnTabSelectedListener(this.j);
            if (arrayList.size() > 2) {
                ((TabLayout) LIZIZ(R.id.wn6)).setSelectedTabIndicator(R.drawable.__res_0x7f081f43);
            } else {
                ((TabLayout) LIZIZ(R.id.wn6)).setSelectedTabIndicator(R.drawable.__res_0x7f082154);
            }
            ((TabLayout) LIZIZ(R.id.wn6)).setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tabColor));
            ((TabLayout) LIZIZ(R.id.wn6)).removeAllTabs();
            Iterator it2 = tabList.iterator();
            while (it2.hasNext()) {
                C358830DvK c358830DvK3 = (C358830DvK) it2.next();
                TabLayout tabLayout = (TabLayout) LIZIZ(i2);
                TabLayout.Tab tabNewTab = ((TabLayout) LIZIZ(i2)).newTab();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C358820DvJ c358820DvJ2 = new C358820DvJ(context, this.c, new ALambdaS838S0100000_7(this, 728), this.e, this.d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c358820DvJ2, new FrameLayout.LayoutParams(-1, -1));
                c358820DvJ2.LIZIZ(c358830DvK3, tabColor);
                if (Intrinsics.areEqual(c358830DvK3.LIZLLL(), str)) {
                    c358820DvJ2.LIZJ(true, null);
                } else {
                    c358820DvJ2.LIZJ(false, null);
                }
                tabNewTab.setCustomView(c358820DvJ2);
                tabLayout.addTab(tabNewTab, Intrinsics.areEqual(c358830DvK3.LIZLLL(), str));
                i2 = R.id.wn6;
            }
            ((TabLayout) LIZIZ(i2)).addOnTabSelectedListener(this.j);
        }
        if (((TabLayout) LIZIZ(i2)).getTabCount() == 4) {
            List<Integer> listLJIIL = ECSettingKeys.getEC_CART_CONFIG().LJIIL();
            if (listLJIIL == null) {
                i = 0;
                listLJIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{86, 97, 97, 64});
            } else {
                i = 0;
            }
            Iterator<T> it3 = listLJIIL.iterator();
            while (true) {
                int i5 = i;
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                i++;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) next).intValue();
                TabLayout.Tab tabAt2 = ((TabLayout) LIZIZ(R.id.wn6)).getTabAt(i5);
                if (tabAt2 != null) {
                    tabView = tabAt2.view;
                } else {
                    tabView = null;
                }
                if ((tabView instanceof LinearLayout) && tabView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabView, new LinearLayout.LayoutParams(-2, -1));
                }
                if (tabAt2 != null && (customView = tabAt2.getCustomView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customView, new LinearLayout.LayoutParams(SlcDimensExtensionsKt.slcDp(Integer.valueOf(iIntValue), this.c.getTemplateDisplayMetrics()), -1));
                }
            }
        }
        ((HorizontalScrollView) LIZIZ(R.id.wn6)).requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0DvI] */
    public C358800DvH(Context context, SlcTemplateContext slcTemplateContext, C360930Dyi c360930Dyi, C357620DtN c357620DtN) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        this.c = slcTemplateContext;
        this.d = c360930Dyi;
        this.e = c357620DtN;
        this.f = new LinkedHashMap();
        this.g = new LinkedHashSet();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 726));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 727));
        this.j = new TabLayout.BaseOnTabSelectedListener<TabLayout.Tab>() { // from class: X.0DvI
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab tab) {
                View customView;
                C358820DvJ c358820DvJ;
                if (tab != null) {
                    customView = tab.getCustomView();
                } else {
                    customView = null;
                }
                if ((customView instanceof C358820DvJ) && (c358820DvJ = (C358820DvJ) customView) != null) {
                    c358820DvJ.LIZJ(false, null);
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab tab) {
                View customView;
                C358820DvJ c358820DvJ;
                String strLIZLLL;
                String strLIZLLL2;
                C358840DvL c358840DvLLIZ;
                Integer numValueOf = null;
                if (tab != null) {
                    customView = tab.getCustomView();
                } else {
                    customView = null;
                }
                if ((customView instanceof C358820DvJ) && (c358820DvJ = (C358820DvJ) customView) != null) {
                    C358800DvH c358800DvH = this.a;
                    CartViewModel cartViewModel = c358800DvH.getCartViewModel();
                    if (cartViewModel != null) {
                        Pair[] pairArr = new Pair[4];
                        C358830DvK currentTabItem = c358820DvJ.getCurrentTabItem();
                        if (currentTabItem != null) {
                            strLIZLLL = currentTabItem.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        pairArr[0] = TuplesKt.to("tab_name", strLIZLLL);
                        pairArr[1] = TuplesKt.to("btm", "c9319.d988420");
                        C358830DvK currentTabItem2 = c358820DvJ.getCurrentTabItem();
                        if (currentTabItem2 != null) {
                            strLIZLLL2 = currentTabItem2.LIZLLL();
                        } else {
                            strLIZLLL2 = null;
                        }
                        pairArr[2] = TuplesKt.to("bcm_description", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab", strLIZLLL2)));
                        C358830DvK currentTabItem3 = c358820DvJ.getCurrentTabItem();
                        if (currentTabItem3 != null && (c358840DvLLIZ = currentTabItem3.LIZ()) != null) {
                            numValueOf = Integer.valueOf(c358840DvLLIZ.LIZJ());
                        }
                        pairArr[3] = TuplesKt.to("remind_type", numValueOf);
                        cartViewModel.Zk1("cart_list_tab_click", null, MapsKt__MapsKt.mapOf(pairArr));
                    }
                    CartLoadMoreComponent cartLoadMoreComponent = c358800DvH.getCartLoadMoreComponent();
                    if (cartLoadMoreComponent != null) {
                        cartLoadMoreComponent.LIZJ = true;
                    }
                    c358820DvJ.LIZJ(true, SlcViewExtensionsKt.getSlcViewManager(c358800DvH));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d061d, this, true);
    }
}
