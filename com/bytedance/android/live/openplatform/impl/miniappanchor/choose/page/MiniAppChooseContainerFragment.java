package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page;

import X.C04YA;
import X.C1313200kAV;
import X.C1333790khi;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1468870oDa;
import X.C1468990oDm;
import X.C1469180oE5;
import X.C1469280oEF;
import X.C1473370oKq;
import X.C1621630sBy;
import X.C21234017wV;
import X.C2359291HGy;
import X.C268930AZc;
import X.C639570Ow4;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1428300nA9;
import X.InterfaceC1469000oDn;
import X.InterfaceC1469010oDo;
import X.InterfaceC1469380oEP;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.MiniAppChooseContainerFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.utils.MiniAppChooseTalentSettingUtil;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.view.MiniAppChooseTitleBar;
import com.bytedance.android.livesdk.config.LIVE_MINIAPP_TALENT_MOUNT_POPUP_SHOW_NUMBER;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class MiniAppChooseContainerFragment extends C04YA implements InterfaceC1428300nA9 {
    public static final /* synthetic */ int r = 0;
    public InterfaceC1469380oEP e;
    public InterfaceC1469000oDn f;
    public MiniAppChooseScope g;
    public TabLayout j;
    public ViewPager k;
    public C1313200kAV l;
    public final /* synthetic */ C639570Ow4 c = new C639570Ow4();
    public Map<Integer, View> d = new LinkedHashMap();
    public final List<InterfaceC1469010oDo> h = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6023m = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 576));
    public final Lazy n = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 579));
    public final Lazy o = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 577));
    public final Lazy p = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 578));
    public int q = -1;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/miniappanchor/choose/page/MiniAppChooseContainerFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniAppChooseContainerFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public final MiniAppChooseScope uV() {
        MiniAppChooseScope miniAppChooseScope = this.g;
        if (miniAppChooseScope != null) {
            return miniAppChooseScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scope");
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C268930AZc.LIZJ("choose_container", "container fragment destroyed, leave scope");
        C21234017wV.LIZJ(uV());
        this.c.LIZIZ();
    }

    @Override // X.InterfaceC1428300nA9
    public final void openSearchFragment() {
        C1313200kAV c1313200kAV = this.l;
        if (c1313200kAV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            c1313200kAV = null;
        }
        Object value = this.n.getValue();
        if (value != null) {
            ((ArrayList) c1313200kAV.a).remove(0);
            ((ArrayList) c1313200kAV.a).add(0, value);
            c1313200kAV.notifyDataSetChanged();
            return;
        }
        c1313200kAV.getClass();
    }

    @Override // X.InterfaceC1428300nA9
    public final void qb() {
        C1313200kAV c1313200kAV = this.l;
        if (c1313200kAV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            c1313200kAV = null;
        }
        Object value = this.o.getValue();
        if (value != null) {
            ((ArrayList) c1313200kAV.a).remove(0);
            ((ArrayList) c1313200kAV.a).add(0, value);
            c1313200kAV.notifyDataSetChanged();
            return;
        }
        c1313200kAV.getClass();
    }

    public MiniAppChooseContainerFragment() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.e = interfaceC1469380oEP;
    }

    public final void vV() {
        MiniAppEntrancePermissionResponse value;
        String str;
        String str2;
        String str3;
        String str4;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        C268930AZc.LIZJ("choose_container", "reportLandingPageShow");
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        if (value != null && value.showIntroPanel) {
            if (value.permit) {
                str = "satisfied";
            } else {
                str = "not_satisfied";
            }
        } else {
            str = "normal_info";
        }
        if (MiniAppChooseTalentSettingUtil.LIZIZ()) {
            str2 = "bind_taskset";
        } else {
            str2 = "bind_only";
        }
        C1333790khi c1333790khiLIZJ = C1468990oDm.LIZJ(uV());
        if (c1333790khiLIZJ == null || (str3 = c1333790khiLIZJ.LIZ) == null) {
            str3 = "";
        }
        C1469180oE5 c1469180oE5LIZ = C1468990oDm.LIZ(uV());
        if (c1469180oE5LIZ != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
            pairArr[1] = TuplesKt.to("show_module", "bind");
            pairArr[2] = TuplesKt.to("show_content", str);
            if (C1468990oDm.LIZLLL(c1469180oE5LIZ.a)) {
                str4 = "in_live";
            } else {
                str4 = "before_live";
            }
            pairArr[3] = TuplesKt.to("live_status", str4);
            pairArr[4] = TuplesKt.to("tab_module", str2);
            pairArr[5] = TuplesKt.to("click_source", str3);
            iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_bind_landing_page_show", false, MapsKt__MapsKt.mutableMapOf(pairArr), Room.class);
        }
    }

    @Override // X.InterfaceC1428300nA9
    public final void Ds(InterfaceC1469010oDo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.h).remove(listener);
    }

    @Override // X.InterfaceC1428300nA9
    public final void oG(InterfaceC1469010oDo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.h).add(listener);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C268930AZc.LIZJ("choose_container", "container fragment attached, create scope");
        InterfaceC1469380oEP anchorService = this.e;
        if (anchorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
            anchorService = null;
        }
        InterfaceC1469000oDn interfaceC1469000oDn = this.f;
        Intrinsics.checkNotNullParameter(anchorService, "anchorService");
        ScopeManager.LIZ.getClass();
        MiniAppChooseScope.__ScopeImpl __scopeimpl = new MiniAppChooseScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setMiniAppAnchorService(anchorService);
        __scopeimpl.setContext(context);
        __scopeimpl.setRoot(interfaceC1469000oDn);
        __scopeimpl.setContainer(this);
        __scopeimpl.__buildScope();
        this.g = __scopeimpl;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C268930AZc.LIZJ("choose_container", "container fragment created, enter scope");
        C21234017wV.LIZ(uV());
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1468870oDa.class).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS914S0100000_30(this, 861), 7));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c.LIZ(disposableSubscribe);
        if (bundle != null) {
            C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE).LJIILJJIL();
        }
        C1469180oE5 c1469180oE5LIZ = C1468990oDm.LIZ(uV());
        if (c1469180oE5LIZ != null) {
            C1469180oE5.LIZIZ(c1469180oE5LIZ, "container_loaded", null, null, 14);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        MiniAppEntrancePermissionResponse value;
        boolean z;
        boolean z2;
        C1333790khi c1333790khiLIZJ;
        C1462200o2p c1462200o2pLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        MiniAppEntrancePermissionResponse value2;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl12;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        TabLayout tabLayout = null;
        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyAl12 = c1462200o2pLIZ2.al1()) != null) {
            value = interfaceC1162704ZyAl12.getValue();
        } else {
            value = null;
        }
        ((MiniAppChooseTitleBar) _$_findCachedViewById(R.id.title_bar)).setCloseBtnOnClickListener(new ALambdaS861S0100000_30(this, 580));
        ((MiniAppChooseTitleBar) _$_findCachedViewById(R.id.title_bar)).setHelpBtnOnClickListener(new ALambdaS555S0200000_30(value, this, 77));
        MiniAppChooseTitleBar miniAppChooseTitleBar = (MiniAppChooseTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (value != null && value.permitStatus == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            ((ImageView) miniAppChooseTitleBar.LIZ(R.id.xwl)).setVisibility(8);
        } else {
            ((ImageView) miniAppChooseTitleBar.LIZ(R.id.xwl)).setVisibility(0);
            if (miniAppChooseTitleBar.getCurrentMemoryStatus().a == 2) {
                SharedPrefHelper sharedPrefHelper = miniAppChooseTitleBar.b;
                String str = MiniAppChooseTitleBar.c;
                if (sharedPrefHelper.LJFF(str, 0) == 0) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a663);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    miniAppChooseTitleBar.LIZIZ(strLJJIII);
                    miniAppChooseTitleBar.b.LJIIJ(1, str);
                }
            } else {
                SharedPrefHelper sharedPrefHelper2 = miniAppChooseTitleBar.b;
                String str2 = MiniAppChooseTitleBar.d;
                if (sharedPrefHelper2.LJFF(str2, 0) == 0) {
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a664);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    miniAppChooseTitleBar.LIZIZ(strLJJIII2);
                    miniAppChooseTitleBar.b.LJIIJ(1, str2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(miniAppChooseTitleBar.LIZ(R.id.xwl), new ACListenerS43S0100000_6(miniAppChooseTitleBar, 641));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(_$_findCachedViewById(R.id.title_bar), R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(_$_findCachedViewById(R.id.djh), R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.l = new C1313200kAV(childFragmentManager);
        C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ3 != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ3.al1()) != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null && value2.showIntroPanel) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            C1313200kAV c1313200kAV = this.l;
            if (c1313200kAV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                c1313200kAV = null;
            }
            C04YA c04ya = (C04YA) this.f6023m.getValue();
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a662);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            c1313200kAV.LJJ(c04ya, strLJJIII3);
        } else {
            C1313200kAV c1313200kAV2 = this.l;
            if (c1313200kAV2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                c1313200kAV2 = null;
            }
            C04YA c04ya2 = (C04YA) this.o.getValue();
            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a662);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            c1313200kAV2.LJJ(c04ya2, strLJJIII4);
        }
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout2 = null;
        }
        TabLayout.Tab tabNewTab = tabLayout2.newTab();
        tabNewTab.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a662));
        tabLayout2.addTab(tabNewTab);
        if (MiniAppChooseTalentSettingUtil.LIZIZ() && (c1333790khiLIZJ = C1468990oDm.LIZJ(uV())) != null && c1333790khiLIZJ.LIZJ && (!C1468990oDm.LIZLLL(uV()) || (C1468990oDm.LIZLLL(uV()) && ((c1462200o2pLIZ = C1461930o2O.LIZ()) == null || (interfaceC1162204ZtBl1 = c1462200o2pLIZ.bl1()) == null || !interfaceC1162204ZtBl1.getValue().booleanValue())))) {
            C1313200kAV c1313200kAV3 = this.l;
            if (c1313200kAV3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                c1313200kAV3 = null;
            }
            C04YA c04ya3 = (C04YA) this.p.getValue();
            String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a661);
            Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
            c1313200kAV3.LJJ(c04ya3, strLJJIII5);
            TabLayout tabLayout3 = this.j;
            if (tabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout3 = null;
            }
            TabLayout.Tab tabNewTab2 = tabLayout3.newTab();
            tabNewTab2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a661));
            tabLayout3.addTab(tabNewTab2);
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.title_bar), new Runnable() { // from class: X.0Bqg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppChooseTitleBar miniAppChooseTitleBar2 = (MiniAppChooseTitleBar) this.a._$_findCachedViewById(R.id.title_bar);
                    String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11a671);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                    miniAppChooseTitleBar2.getClass();
                    if (MiniAppChooseTalentSettingUtil.LIZIZ()) {
                        SharedPrefHelper sharedPrefHelper3 = miniAppChooseTitleBar2.b;
                        String str3 = MiniAppChooseTitleBar.e;
                        int iLJFF = sharedPrefHelper3.LJFF(str3, 0);
                        Integer value3 = LIVE_MINIAPP_TALENT_MOUNT_POPUP_SHOW_NUMBER.INSTANCE.getValue();
                        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                        if (iLJFF <= value3.intValue()) {
                            miniAppChooseTitleBar2.b.LJIIJ(Integer.valueOf(iLJFF + 1), str3);
                            Activity activityLIZ = C1295704vQ.LIZ(miniAppChooseTitleBar2.getContext());
                            if (activityLIZ != null) {
                                LiveBubbleView.Builder builder = new LiveBubbleView.Builder(activityLIZ);
                                builder.LJIIJ = strLJJIII6;
                                builder.LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(50);
                                new LiveBubbleView(builder).LJIIJJI(miniAppChooseTitleBar2.LIZ(R.id.wn6), 80, true);
                            }
                        }
                    }
                }
            });
        }
        ViewPager viewPager = this.k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        C1313200kAV c1313200kAV4 = this.l;
        if (c1313200kAV4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            c1313200kAV4 = null;
        }
        viewPager.setAdapter(c1313200kAV4);
        TabLayout tabLayout4 = this.j;
        if (tabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout4 = null;
        }
        ViewPager viewPager2 = this.k;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        tabLayout4.setupWithViewPager(viewPager2);
        int iLIZ = MiniAppChooseTalentSettingUtil.LIZ();
        ViewPager viewPager3 = this.k;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.setCurrentItem(iLIZ);
        this.q = iLIZ;
        if (iLIZ == 0) {
            vV();
        }
        TabLayout tabLayout5 = this.j;
        if (tabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        } else {
            tabLayout = tabLayout5;
        }
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0oDl
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab tab) {
                if (tab != null) {
                    Integer numValueOf = Integer.valueOf(tab.getPosition());
                    if (numValueOf.intValue() != this.a.q) {
                        MiniAppChooseContainerFragment miniAppChooseContainerFragment = this.a;
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue == 0) {
                            miniAppChooseContainerFragment.vV();
                        }
                        miniAppChooseContainerFragment.q = iIntValue;
                    }
                    Iterator it = ((ArrayList) this.a.h).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1469010oDo) it.next()).O(tab.getPosition());
                    }
                }
            }
        });
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.djh), new Runnable() { // from class: X.0oE7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1469220oE9.LIZ(PerformanceScene.CHOOSE_PAGE).LIZIZ((InterfaceC1469240oEB) C1468990oDm.LIZIZ(this.a.uV(), C1470070oFW.class));
            }
        });
        C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE).LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f64, viewGroup, false);
    }
}
