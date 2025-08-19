package com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive;

import X.AbstractC954790aqQ;
import X.C0WSB;
import X.C1CUZ;
import X.C953670aoc;
import X.C954840aqV;
import X.C954880aqZ;
import X.C955080aqt;
import X.C955980asL;
import X.InterfaceC2235311CUc;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import X.InterfaceC954870aqY;
import X.InterfaceC956000asN;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.MyLiveTab;
import com.bytedance.android.live.base.model.user.MyLiveTabs;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileOpenArea;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.ProfileTabsComponent;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.utils.TabDataHelper;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTabsComponent extends AbstractC954790aqQ {
    public static final int LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
    public static final int LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
    public final InterfaceC954850aqW LIZIZ;
    public List<InterfaceC956000asN> LIZJ;
    public View LIZLLL;
    public View LJ;
    public TabLayout LJFF;
    public View LJI;
    public ViewPager2 LJII;
    public C1CUZ LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public int LJIIJ;
    public final C955980asL LJIIJJI;

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.TabsComponent.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        RecyclerView.Adapter<?> adapter;
        C1CUZ c1cuz = this.LJIIIIZZ;
        if (c1cuz != null) {
            if (c1cuz.LIZJ && (adapter = c1cuz.LJFF) != null) {
                adapter.unregisterAdapterDataObserver(c1cuz.LJIIIZ);
                c1cuz.LJIIIZ = null;
            }
            c1cuz.LIZ.removeOnTabSelectedListener(c1cuz.LJIIIIZZ);
            c1cuz.LIZIZ.unregisterOnPageChangeCallback(c1cuz.LJII);
            c1cuz.LJIIIIZZ = null;
            c1cuz.LJII = null;
            c1cuz.LJFF = null;
            c1cuz.LJI = false;
        }
        this.LJIIJ = -1;
        InterfaceC954870aqY interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(this.LIZIZ);
        if (interfaceC954870aqYLJIILIIL != null) {
            interfaceC954870aqYLJIILIIL.LIZLLL(this.LJIIJJI);
        }
        List<InterfaceC956000asN> list = this.LIZJ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        this.LJIIIZ.clear();
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0asL] */
    public ProfileTabsComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJIIIZ = new CompositeDisposable();
        this.LJIIJ = -1;
        this.LJIIJJI = new C0WSB() { // from class: X.0asL
            @Override // X.C0WSB
            public final void LIZ(int i, int i2, int i3) {
                if (i2 >= i3) {
                    View view = this.LIZ.LJI;
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIL(view);
                        return;
                    }
                    return;
                }
                View view2 = this.LIZ.LJI;
                if (view2 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
        };
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d405f, true);
        this.LIZLLL = LJIIJ(R.id.rxe);
        this.LJ = LJIIJ(R.id.rxd);
        this.LJFF = (TabLayout) LJIIJ(R.id.wn6);
        this.LJI = LJIIJ(R.id.zuz);
        ViewPager2 viewPager2 = (ViewPager2) LJIIJ(R.id.znt);
        this.LJII = viewPager2;
        if (viewPager2 != null) {
            int iLIZ = ProfileContextKt.LIZ(this.LIZIZ) - UtilityKotlinExtentionsKt.LJIIJ(40);
            int i = C954880aqZ.LJIIIZ;
            LayoutParamExtensionsKt.LJIIJ(viewPager2, iLIZ - UtilityKotlinExtentionsKt.LJIIJ(52));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0asO] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        final MyLiveTabs myLiveTabs;
        ViewPager2 viewPager2;
        final ?? EmptyList;
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin.BgUI bgUI;
        ProfileCustomSkin.GradientColor gradientColor;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileOpenArea profileOpenArea = user.openArea;
        String str = null;
        if (profileOpenArea != null) {
            myLiveTabs = profileOpenArea.myLiveTabs;
        } else {
            myLiveTabs = null;
        }
        if (myLiveTabs == null) {
            View view = this.LIZLLL;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.LJ;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.LJ;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        final TabLayout tabLayout = this.LJFF;
        if (tabLayout == null || (viewPager2 = this.LJII) == null) {
            return;
        }
        List<MyLiveTab> tabs = myLiveTabs.getTabs();
        if (tabs != null) {
            EmptyList = new ArrayList();
            Iterator it = tabs.iterator();
            while (it.hasNext()) {
                String title = ((MyLiveTab) it.next()).getTitle();
                if (title != null) {
                    EmptyList.add(title);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        TabAdapter tabAdapter = new TabAdapter(this.LIZIZ.Bc(), this.LIZIZ, this);
        tabAdapter.e = new ALambdaS495S0200000_22(this, tabLayout, 31);
        List<MyLiveTab> tabs2 = myLiveTabs.getTabs();
        if (tabs2 == null) {
            tabs2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(tabs2, "tabs");
        Iterator it2 = ((ArrayList) tabAdapter.d).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        ((ArrayList) tabAdapter.d).clear();
        Iterator it3 = tabs2.iterator();
        while (it3.hasNext()) {
            ((ArrayList) tabAdapter.d).add(new TabDataHelper((MyLiveTab) it3.next()));
        }
        tabAdapter.notifyDataSetChanged();
        viewPager2.setAdapter(tabAdapter);
        C1CUZ c1cuz = new C1CUZ(tabLayout, viewPager2, new InterfaceC2235311CUc() { // from class: X.0asO
            public final HashSet<Integer> LIZ = new HashSet<>();

            @Override // X.InterfaceC2235311CUc
            public final int LIZ() {
                List<MyLiveTab> tabs3 = myLiveTabs.getTabs();
                if (tabs3 != null) {
                    MyLiveTabs myLiveTabs2 = myLiveTabs;
                    int i = 0;
                    for (Object obj : tabs3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (Intrinsics.areEqual(((MyLiveTab) obj).getBizName(), myLiveTabs2.getDefaultTab())) {
                            return i;
                        }
                        i = i2;
                    }
                    return -1;
                }
                return -1;
            }

            @Override // X.InterfaceC2235311CUc
            public final void LIZIZ(int i) {
                MyLiveTab myLiveTab;
                String bizName;
                String bizName2;
                MyLiveTab myLiveTab2;
                String bizName3;
                MyLiveTab myLiveTab3;
                View customView;
                List<InterfaceC956000asN> list = this.LIZJ;
                if (list != null) {
                    Iterator it4 = ((ArrayList) list).iterator();
                    while (it4.hasNext()) {
                        ((InterfaceC956000asN) it4.next()).LIZ(i, !this.LIZ.contains(Integer.valueOf(i)));
                    }
                }
                this.LIZ.add(Integer.valueOf(i));
                int tabCount = tabLayout.getTabCount();
                TabLayout tabLayout2 = tabLayout;
                for (int i2 = 0; i2 < tabCount; i2++) {
                    TabLayout.Tab tabAt = tabLayout2.getTabAt(i2);
                    TextView textView = null;
                    if (tabAt != null) {
                        customView = tabAt.getCustomView();
                    } else {
                        customView = null;
                    }
                    if (customView instanceof TextView) {
                        textView = (TextView) customView;
                    }
                    if (tabAt != null && tabAt.getPosition() == i) {
                        if (textView != null) {
                            textView.setTextColor(ProfileTabsComponent.LJIILIIL);
                            textView.setTypeface(Typeface.defaultFromStyle(1));
                        }
                    } else if (textView != null) {
                        textView.setTextColor(ProfileTabsComponent.LJIIL);
                        textView.setTypeface(Typeface.defaultFromStyle(0));
                    }
                }
                String str2 = "";
                if (this.LJIIJ >= 0) {
                    List<MyLiveTab> tabs3 = myLiveTabs.getTabs();
                    if (tabs3 == null || (myLiveTab3 = (MyLiveTab) CollectionsKt___CollectionsKt.getOrNull(tabs3, this.LJIIJ)) == null || (bizName2 = myLiveTab3.getBizName()) == null) {
                        bizName2 = "";
                    }
                    List<MyLiveTab> tabs4 = myLiveTabs.getTabs();
                    if (tabs4 != null && (myLiveTab2 = (MyLiveTab) CollectionsKt___CollectionsKt.getOrNull(tabs4, i)) != null && (bizName3 = myLiveTab2.getBizName()) != null) {
                        str2 = bizName3;
                    }
                    ProfileTabsComponent.LJIIJJI(bizName2, str2);
                } else {
                    List<MyLiveTab> tabs5 = myLiveTabs.getTabs();
                    if (tabs5 != null && (myLiveTab = (MyLiveTab) CollectionsKt___CollectionsKt.getOrNull(tabs5, i)) != null && (bizName = myLiveTab.getBizName()) != null) {
                        str2 = bizName;
                    }
                    ProfileTabsComponent.LJIIJJI("my_live", str2);
                }
                this.LJIIJ = i;
            }

            @Override // X.InterfaceC2235311CUc
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                TextView textView = new TextView(tabLayout.getContext());
                String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(EmptyList, i);
                if (str2 == null) {
                    str2 = "";
                }
                textView.setText(str2);
                textView.setGravity(17);
                textView.setTextColor(ProfileTabsComponent.LJIIL);
                textView.setTextSize(1, 15.0f);
                tab.setCustomView(textView);
            }
        });
        c1cuz.LIZ();
        this.LJIIIIZZ = c1cuz;
        ProfileSkin profileSkin = user.mProfileSkin;
        if (profileSkin != null && (profileCustomSkin = profileSkin.skin) != null && (bgUI = profileCustomSkin.bgSkin) != null && (gradientColor = bgUI.bgColor) != null) {
            str = gradientColor.from;
        }
        View view5 = this.LJI;
        if (view5 != null) {
            C953670aoc.LJFF(view5, str);
        }
        InterfaceC954870aqY interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(this.LIZIZ);
        if (interfaceC954870aqYLJIILIIL != null) {
            interfaceC954870aqYLJIILIIL.LJFF(this.LJIIJJI);
        }
    }

    public static void LJIIJJI(String str, String str2) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        linkedHashMap.put("user_id", currentUserIdStr);
        linkedHashMap.put("previous_page", str);
        linkedHashMap.put("enter_page", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_my_live_my_page_enter", linkedHashMap, new Object[0]);
    }
}
