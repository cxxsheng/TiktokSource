package com.bytedance.android.live.ktv.common.karaokestation.view;

import X.AbstractC654880Pff;
import X.AbstractC655170Pg8;
import X.C1621630sBy;
import X.C654850Pfc;
import X.C654870Pfe;
import X.C655190PgA;
import X.C655200PgB;
import X.C655890PhI;
import X.InterfaceC271390Ada;
import X.InterfaceC654820PfZ;
import X.ViewOnClickListenerC1274604s1;
import Y.AObjectS153S0100000_15;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommonOrderSongDialog extends Fragment {
    public static final /* synthetic */ int u = 0;
    public final C654850Pfc c;
    public final List<InterfaceC654820PfZ> d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public View j;
    public FrameLayout k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f5809m;
    public ViewPager n;
    public TabLayout o;
    public FrameLayout p;
    public FrameLayout q;
    public ImageView r;
    public HSImageView s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f5810t;

    public CommonOrderSongDialog() {
        this(new C654850Pfc(0));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) this.h.getValue();
        if (interfaceC271390Ada != null) {
            interfaceC271390Ada.clearData();
        }
    }

    public final int getDialogHeight() {
        Integer num = this.c.LIZIZ.LJIIIIZZ;
        if (num != null && num.intValue() != 0) {
            return this.c.LIZIZ.LJIIIIZZ.intValue();
        }
        return C1621630sBy.LIZJ(481.0f);
    }

    public CommonOrderSongDialog(C654850Pfc commonOrderSongConfig) {
        Intrinsics.checkNotNullParameter(commonOrderSongConfig, "commonOrderSongConfig");
        this.c = commonOrderSongConfig;
        this.d = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 59));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 60));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(53));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 58));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Integer first;
        Pair<Integer, UpdateTabType> pairGX;
        Function1<FrameLayout, Unit> function1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C655200PgB c655200PgB = this.c.LIZIZ;
        if (c655200PgB.LJIIIZ && (function1 = c655200PgB.LJIIJ) != null) {
            function1.invoke(this.k);
        }
        ViewPager viewPager = this.n;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener((AbstractC655170Pg8) this.f.getValue());
        }
        TabLayout tabLayout = this.o;
        if (tabLayout != null) {
            tabLayout.addOnTabSelectedListener((AbstractC654880Pff) this.g.getValue());
        }
        ViewPager viewPager2 = this.n;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(((ArrayList) this.d).size());
        }
        ViewPager viewPager3 = this.n;
        if (viewPager3 != null) {
            viewPager3.setAdapter((PagerAdapter) this.e.getValue());
        }
        this.c.LIZIZ.LIZJ.invoke();
        this.c.LIZIZ.LIZLLL.invoke();
        TabLayout tabLayout2 = this.o;
        if (tabLayout2 != null) {
            tabLayout2.setupWithViewPager(this.n);
        }
        TabLayout tabLayout3 = this.o;
        if (tabLayout3 != null) {
            tabLayout3.removeAllTabs();
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            this.c.LIZ.LIZIZ.invoke(((InterfaceC654820PfZ) it.next()).getFirstLevelTabFragmentName(), this.o, getContext());
        }
        Function3<View, TabLayout, List<InterfaceC654820PfZ>, Unit> function3 = this.c.LIZIZ.LIZIZ;
        if (function3 != null) {
            function3.invoke(this.j, this.o, this.d);
        }
        this.c.LIZIZ.LJI.invoke(this.s, this.f5810t, getActivity(), this.d, this.o);
        this.c.LIZIZ.LIZ.invoke();
        Function3<TabLayout, FrameLayout, FrameLayout, Unit> function32 = this.c.LIZIZ.LJIIJJI;
        if (function32 != null) {
            function32.invoke(this.o, this.q, this.k);
        }
        InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) this.h.getValue();
        TabLayout.Tab tabAt = null;
        if (interfaceC271390Ada != null && (pairGX = interfaceC271390Ada.GX()) != null) {
            first = pairGX.getFirst();
        } else {
            first = null;
        }
        Iterator it2 = ((ArrayList) this.d).iterator();
        int i = 0;
        while (true) {
            if (it2.hasNext()) {
                int value = ((InterfaceC654820PfZ) it2.next()).getFirstLevelTab().getValue();
                if (first != null && value == first.intValue()) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        ViewPager viewPager4 = this.n;
        if (viewPager4 != null) {
            viewPager4.setCurrentItem(i, false);
        }
        if (i == 0) {
            C654870Pfe c654870Pfe = (C654870Pfe) this.g.getValue();
            TabLayout tabLayout4 = this.o;
            if (tabLayout4 != null) {
                tabAt = tabLayout4.getTabAt(i);
            }
            c654870Pfe.onTabSelected(tabAt);
            ((C655190PgA) this.f.getValue()).onPageSelected(0);
        }
        InterfaceC271390Ada interfaceC271390Ada2 = (InterfaceC271390Ada) this.h.getValue();
        if (interfaceC271390Ada2 != null) {
            interfaceC271390Ada2.gv(this, new AObjectS153S0100000_15(this, 11));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int iIntValue;
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        TabLayout tabLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HSImageView hSImageView;
        ViewPager viewPager;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Integer num = this.c.LIZIZ.LJII;
        if (num != null && num.intValue() != 0) {
            iIntValue = this.c.LIZIZ.LJII.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d3d6f;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iIntValue, viewGroup, false);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nzj);
        } else {
            frameLayout = null;
        }
        this.k = frameLayout;
        View view = this.j;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ods);
        } else {
            linearLayout = null;
        }
        this.l = linearLayout;
        View view2 = this.j;
        if (view2 != null) {
            tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ir1);
        } else {
            tabLayout = null;
        }
        this.o = tabLayout;
        View view3 = this.j;
        if (view3 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0vi_res_0x7f0aaed9);
        } else {
            frameLayout2 = null;
        }
        this.p = frameLayout2;
        View view4 = this.j;
        if (view4 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.sly);
        } else {
            frameLayout3 = null;
        }
        this.q = frameLayout3;
        View view5 = this.j;
        if (view5 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.asb);
        } else {
            imageView = null;
        }
        this.r = imageView;
        if (this.c.LIZIZ.LJIIL.invoke().booleanValue()) {
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            ImageView imageView3 = this.r;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        ImageView imageView4 = this.r;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ViewOnClickListenerC1274604s1(new ALambdaS899S0100000_15(this, 82), 500L));
        }
        View view6 = this.j;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.f_x_res_0x7f0a2c7f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f5809m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.c.LIZIZ.LJIILIIL.invoke().booleanValue()) {
            View view7 = this.f5809m;
            if (view7 != null) {
                view7.setVisibility(0);
            }
        } else {
            View view8 = this.f5809m;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        }
        View view9 = this.j;
        if (view9 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.ctc);
        } else {
            hSImageView = null;
        }
        this.s = hSImageView;
        View view10 = this.j;
        if (view10 != null) {
            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.ir2);
        } else {
            viewPager = null;
        }
        this.n = viewPager;
        View view11 = this.f5809m;
        if (view11 != null) {
            view11.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2F2F2"));
            view11.setAlpha(1.0f);
        }
        View view12 = this.j;
        if (view12 != null) {
            ViewGroup.LayoutParams layoutParams = view12.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, getDialogHeight());
            }
            layoutParams.height = getDialogHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view12, layoutParams);
        }
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 != null) {
            KtvOrderSongThemeManager.LIZJ(7, linearLayout2);
        }
        TabLayout tabLayout2 = this.o;
        if (tabLayout2 != null) {
            tabLayout2.setTabMode(1);
            tabLayout2.setTabGravity(0);
            tabLayout2.setTabIndicatorFullWidth(false);
            tabLayout2.setSelectedTabIndicatorColor(KtvOrderSongThemeManager.LIZ(2));
            KtvOrderSongThemeManager.LIZJ(7, tabLayout2);
            tabLayout2.setTabTextColors(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#96989C"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
            tabLayout2.setTabRippleColor(null);
            if (!this.c.LIZIZ.LJIILJJIL.invoke().booleanValue()) {
                tabLayout2.setSelectedTabIndicatorHeight(0);
            }
        }
        this.c.LIZ.LIZJ.invoke();
        ((ArrayList) this.d).clear();
        this.c.LIZ.LIZLLL.invoke(this.d);
        C655890PhI c655890PhI = (C655890PhI) this.e.getValue();
        if (c655890PhI != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.d);
            c655890PhI.LJJ(arrayList);
        }
        return this.j;
    }
}
