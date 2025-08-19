package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2DisableDoubleToSingleAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EnterAnimationExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomepageRightIconFixSettings;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.exp.C2RecResumePlayInversionExp;
import com.ss.android.ugc.aweme.exp.C2SwitchDirectlyAnimExp;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS170S1200000_46;
import kotlin.jvm.internal.ALambdaS72S1300000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BJV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BJV {
    public static final C1BJV LIZ = new C1BJV();
    public static final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("preview_mode", Integer.valueOf(R.drawable.__res_0x7f082467)), TuplesKt.to("direct_switch_c2", Integer.valueOf(R.drawable.__res_0x7f08246b)), TuplesKt.to("refresh", Integer.valueOf(R.drawable.__res_0x7f082469)));
    public static final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_homepage_long_press_version", 1);
    public static boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "selectItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r1 = r10.hashCode()
            r0 = -1362875462(0xffffffffaec42bba, float:-8.9208155E-11)
            if (r1 == r0) goto L78
            r0 = 561087556(0x21718444, float:8.182903E-19)
            if (r1 == r0) goto L6d
            r0 = 1085444827(0x40b292db, float:5.5804267)
            if (r1 != r0) goto L83
            java.lang.String r0 = "refresh"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L83
            java.lang.String r3 = "refresh_setting"
        L27:
            boolean r0 = X.C855670Xak.LIZ(r10)
            if (r0 == 0) goto L6b
            X.0Xaq r2 = X.C855730Xaq.LIZJ
            java.lang.String r1 = "NORMAL"
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "key_c2_hometab_show_with_icon"
            java.lang.String r2 = r2.LIZIZ(r0, r1)
        L42:
            java.lang.String r4 = "square_homeview_setting_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "to_status"
            r1.appendParam(r0, r3)
            java.lang.String r0 = "enter_method"
            r1.appendParam(r0, r9)
            if (r2 == 0) goto L59
            java.lang.String r0 = "hometab_icon_status"
            r1.appendParam(r0, r2)
        L59:
            java.util.Map r5 = r1.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.c2feed.helper.C2HomePageLongPressPanelHelper"
            java.lang.String r7 = "com.ss.android.ugc.aweme.c2feed.helper.C2HomePageLongPressPanelHelper"
            java.lang.String r8 = "mobSettingClick"
            java.lang.String r9 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L6b:
            r2 = 0
            goto L42
        L6d:
            java.lang.String r0 = "direct_switch_c2"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L83
            java.lang.String r3 = "switch_homepage_dual"
            goto L27
        L78:
            java.lang.String r0 = "preview_mode"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L83
            java.lang.String r3 = "homepage_view_setting"
            goto L27
        L83:
            java.lang.String r3 = ""
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BJV.LIZ(java.lang.String, java.lang.String):void");
    }

    public static void LIZIZ(Context context, boolean z, boolean z2) {
        IHomeBottomTabAbility bottomTabAbility;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ContextExtKt.getLifecycleOwner(context) != null) {
            if (z2) {
                EventBusWrapper.post(new C03VQ(z));
            } else {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
                Intrinsics.checkNotNull(lifecycleOwner);
                c788130Up6.getClass();
                InterfaceC855700Xan interfaceC855700Xan = (InterfaceC855700Xan) C788130Up6.LJFF(InterfaceC855700Xan.class, lifecycleOwner);
                if (interfaceC855700Xan != null) {
                    interfaceC855700Xan.Pi0(z);
                }
            }
            if (!z) {
                String strLIZIZ = C855730Xaq.LIZJ.LIZIZ("show_c2_longpress_entry", "");
                if (!Intrinsics.areEqual(strLIZIZ, "preview_mode") && !Intrinsics.areEqual(strLIZIZ, "direct_switch_c2")) {
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        bottomTabAbility2.xZ0(null);
                        return;
                    }
                    return;
                }
                if (C1517805q9.LIZ() || !C2HomepageRightIconFixSettings.LIZ() || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
                    return;
                }
                bottomTabAbility.QO0(null);
            }
        }
    }

    public static void LIZLLL(String str, InterfaceC2207861BMn interfaceC2207861BMn, Context context, boolean z, boolean z2) {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        String strCurrentShowTab2 = null;
        if (topTabAbility2 != null) {
            strCurrentShowTab = topTabAbility2.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot")) {
            if (z) {
                C2VariableStore.INSTANCE.getClass();
                C2VariableStore.LJIIIZ("homepage_hot").LJII = System.currentTimeMillis();
            }
            if (z2) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (interfaceC2207861BMn != null) {
                    linkedHashMap.put("preload_viewpager", interfaceC2207861BMn);
                }
                linkedHashMap.put("preload_page", "homepage_square");
                linkedHashMap.put("preload_context", context);
                C2206801BIl.LIZ(linkedHashMap);
            }
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("smoothScroll", false);
                bundle.putString("enterType", str);
                bundle.putString("parentTabId", "homepage_hot_container");
                bundle.putString("enter_from", "homepage_hot");
                bundle.putString("route_cid", "C2HomePageLongPressPanelHelper_switchToC2Feed");
                topTabAbility3.switchToTab("homepage_square", bundle);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
        if (topTabAbility4 != null) {
            strCurrentShowTab2 = topTabAbility4.currentShowTab(true);
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_square") || (topTabAbility = EzHomePage.getTopTabAbility()) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("smoothScroll", false);
        bundle2.putString("enterType", str);
        bundle2.putString("parentTabId", "homepage_hot_container");
        bundle2.putString("enter_from", "homepage_square");
        bundle2.putString("route_cid", "C2HomePageLongPressPanelHelper_switchToFeed");
        topTabAbility.switchToTab("homepage_hot", bundle2);
    }

    public final void LIZJ(String enterType, InterfaceC1665400tKZ interfaceC1665400tKZ, C2AcViewModel c2AcViewModel, C1BJW c1bjw, C2OtherEntranceViewModel c2OtherEntranceViewModel, XTabContainerCustomViewPager xTabContainerCustomViewPager, Context context, FragmentActivity activity) {
        Aweme currentItem;
        Aweme currentItem2;
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        Aweme currentItem3;
        Boolean boolValueOf;
        String strCurrentShowTab4;
        View tabView;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && Intrinsics.areEqual(bottomTabAbility.rC0(activity), Boolean.TRUE)) {
            return;
        }
        if (!((Boolean) C2SwitchDirectlyAnimExp.LIZ.getValue()).booleanValue()) {
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null && (tabView = bottomTabAbility2.getTabView("homepage_home")) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabView, R.id.nf__res_0x7f0a5a76)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(0.5f).scaleY(0.5f).setDuration(120L).withEndAction(new Runnable() { // from class: X.03pq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
                    }
                }).start();
            }
        } else {
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null) {
                bottomTabAbility3.gB(C836930Wlc.LIZ());
            }
        }
        Object currentItem4 = null;
        if (C2RecommendFeedNewEntryExp.LJI()) {
            if (interfaceC1665400tKZ != null) {
                currentItem3 = interfaceC1665400tKZ.getCurrentItem();
            } else {
                currentItem3 = null;
            }
            if (C1BCM.LIZIZ(currentItem3)) {
                if (c1bjw != null) {
                    boolValueOf = Boolean.valueOf(c1bjw.No());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    Ensure.ensureNotReachHere("switchToC2 in animator");
                    return;
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab4 = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab4 = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab4, "homepage_hot")) {
                    C2VariableStore.INSTANCE.getClass();
                    C2VariableStore.LJIIIZ("homepage_hot").LJII = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (xTabContainerCustomViewPager != null) {
                        linkedHashMap.put("preload_viewpager", xTabContainerCustomViewPager);
                    }
                    linkedHashMap.put("preload_page", "homepage_square");
                    linkedHashMap.put("preload_context", context);
                    C2206801BIl.LIZ(linkedHashMap);
                    C2TabChangeHelper.LIZLLL(false, c2AcViewModel, interfaceC1665400tKZ, new ALambdaS72S1300000_46(c2AcViewModel, enterType, xTabContainerCustomViewPager, context, 1));
                    return;
                }
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null) {
                    currentItem4 = topTabAbility2.currentShowTab(true);
                }
                if (!Intrinsics.areEqual(currentItem4, "homepage_square")) {
                    return;
                }
                if (C2DisableDoubleToSingleAnimExp.LIZ()) {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                } else if (c1bjw != null) {
                    c1bjw.BA(new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 2));
                    return;
                } else {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                }
            }
        }
        if (C2RecFloatPlayerExp.LIZIZ()) {
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                strCurrentShowTab3 = topTabAbility3.currentShowTab(true);
            } else {
                strCurrentShowTab3 = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab3, "homepage_hot")) {
                if (c2OtherEntranceViewModel != null) {
                    c2OtherEntranceViewModel.xl1(activity, enterType, "homepage_hot", new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 3), null);
                    return;
                } else {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                }
            }
            ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
            if (topTabAbility4 != null) {
                currentItem4 = topTabAbility4.currentShowTab(true);
            }
            if (Intrinsics.areEqual(currentItem4, "homepage_square")) {
                if (c2OtherEntranceViewModel != null) {
                    C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModel, activity, enterType, "homepage_square", null, false, false, new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 4), 56);
                    return;
                } else {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                }
            }
            return;
        }
        if (C2PinchEntranceConfigExp.LIZIZ() && C2RecommendFeedNewEntryExp.LJII()) {
            ITopTabAbility topTabAbility5 = EzHomePage.getTopTabAbility();
            if (topTabAbility5 != null) {
                strCurrentShowTab2 = topTabAbility5.currentShowTab(true);
            } else {
                strCurrentShowTab2 = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot")) {
                if (c2OtherEntranceViewModel != null) {
                    c2OtherEntranceViewModel.ul1(activity, enterType, "homepage_hot", new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 5), null);
                    return;
                } else {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                }
            }
            ITopTabAbility topTabAbility6 = EzHomePage.getTopTabAbility();
            if (topTabAbility6 != null) {
                currentItem4 = topTabAbility6.currentShowTab(true);
            }
            if (Intrinsics.areEqual(currentItem4, "homepage_square")) {
                if (C2DisableDoubleToSingleAnimExp.LIZ()) {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                } else if (c2OtherEntranceViewModel != null) {
                    C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModel, activity, enterType, "homepage_square", null, false, false, new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 6), 56);
                    return;
                } else {
                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                    return;
                }
            }
            return;
        }
        if (C2RecommendFeedNewEntryExp.LJII()) {
            if (interfaceC1665400tKZ != null) {
                currentItem = interfaceC1665400tKZ.getCurrentItem();
            } else {
                currentItem = null;
            }
            if (C1BCM.LIZIZ(currentItem)) {
                if (interfaceC1665400tKZ != null) {
                    currentItem2 = interfaceC1665400tKZ.getCurrentItem();
                } else {
                    currentItem2 = null;
                }
                if (C1BCM.LIZJ(currentItem2)) {
                    ITopTabAbility topTabAbility7 = EzHomePage.getTopTabAbility();
                    if (topTabAbility7 != null) {
                        strCurrentShowTab = topTabAbility7.currentShowTab(true);
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot")) {
                        if (C2EnterAnimationExp.LIZ()) {
                            if (!C2RecResumePlayInversionExp.LIZ()) {
                                if (c2OtherEntranceViewModel != null) {
                                    c2OtherEntranceViewModel.ql1(activity, enterType, "homepage_hot", new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 7), null);
                                    return;
                                } else {
                                    LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                                    return;
                                }
                            }
                            if (c2OtherEntranceViewModel != null) {
                                c2OtherEntranceViewModel.sl1(activity, enterType, "homepage_hot", new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 0), null, false);
                                return;
                            } else {
                                LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                                return;
                            }
                        }
                        return;
                    }
                    ITopTabAbility topTabAbility8 = EzHomePage.getTopTabAbility();
                    if (topTabAbility8 != null) {
                        currentItem4 = topTabAbility8.currentShowTab(true);
                    }
                    if (Intrinsics.areEqual(currentItem4, "homepage_square")) {
                        if (C2DisableDoubleToSingleAnimExp.LIZ()) {
                            LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                            return;
                        } else if (c2OtherEntranceViewModel != null) {
                            C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModel, activity, enterType, "homepage_square", null, false, false, new ALambdaS170S1200000_46(enterType, xTabContainerCustomViewPager, context, 1), 56);
                            return;
                        } else {
                            LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
                            return;
                        }
                    }
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchTabByExp, no need to switch ");
        if (interfaceC1665400tKZ != null) {
            currentItem4 = interfaceC1665400tKZ.getCurrentItem();
        }
        sb.append(currentItem4);
        StringBuilderCache.release(sb);
        LIZLLL(enterType, xTabContainerCustomViewPager, context, true, true);
    }
}
