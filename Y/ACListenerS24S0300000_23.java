package Y;

import X.C0XNL;
import X.C1000480c27;
import X.C1001440c3f;
import X.C1002310c54;
import X.C1004090c7w;
import X.C1008860cFd;
import X.C1010360cI3;
import X.C1010370cI4;
import X.C1018870cVm;
import X.C1020000cXb;
import X.C1972707hK;
import X.C1B2O;
import X.C1B7M;
import X.C2015807oH;
import X.C2324221Frd;
import X.C547560LSt;
import X.C551301ye;
import X.C5798027t;
import X.C975750bOE;
import X.C979490bUG;
import X.C979750bUg;
import X.C981170bWy;
import X.C983660baz;
import X.C989900bl3;
import X.C990910bmg;
import X.C997300bwz;
import X.InterfaceC1018290cUq;
import X.InterfaceC981300bXB;
import X.InterfaceC983780bbB;
import X.InterfaceC990920bmh;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.selection.DuxMultiSelectionPanelView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.NearbyC2LPPanel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api.NearbyC2DislikeVM;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyMultiTabCacheExp;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XOpenSelectionSheetMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ACListenerS24S0300000_23 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS24S0300000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0300000_23.class.getName());
            LIZ$0(aCListenerS24S0300000_23, view);
        }
    }

    public static final void onClick$1(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS24S0300000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0300000_23.class.getName());
            LIZ$1(aCListenerS24S0300000_23, view);
        }
    }

    public static final void onClick$2(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS24S0300000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0300000_23.class.getName());
            LIZ$2(aCListenerS24S0300000_23, view);
        }
    }

    public static final void onClick$3(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS24S0300000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0300000_23.class.getName());
            LIZ$3(aCListenerS24S0300000_23, view);
        }
    }

    public static final void onClick$4(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS24S0300000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0300000_23.class.getName());
            LIZ$4(aCListenerS24S0300000_23, view);
        }
    }

    public static final void onClick$5(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS24S0300000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0300000_23.class.getName());
            LIZ$5(aCListenerS24S0300000_23, view);
        }
    }

    public static void LIZ$0(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        View view2;
        String simpleName = null;
        if (!((C983660baz) aCListenerS24S0300000_23.l0).LJI || !NearbyMultiTabCacheExp.LIZ()) {
            C990910bmg c990910bmg = ((CustomTabLayout) aCListenerS24S0300000_23.l1).f7920t;
            if (c990910bmg != null) {
                view2 = c990910bmg.LIZ;
            } else {
                view2 = null;
            }
            if (Intrinsics.areEqual(view2, view)) {
                InterfaceC990920bmh interfaceC990920bmh = ((CustomTabLayout) aCListenerS24S0300000_23.l1).h;
                if (interfaceC990920bmh != null) {
                    interfaceC990920bmh.LIZ((C990910bmg) aCListenerS24S0300000_23.l2);
                }
            } else {
                CustomTabLayout customTabLayout = (CustomTabLayout) aCListenerS24S0300000_23.l1;
                customTabLayout.LJII(customTabLayout.f7920t, (C990910bmg) aCListenerS24S0300000_23.l2, true);
            }
            CustomTabLayout customTabLayout2 = (CustomTabLayout) aCListenerS24S0300000_23.l1;
            GrouponRedDotStruct grouponRedDotStruct = ((C983660baz) aCListenerS24S0300000_23.l0).LJ;
            Intrinsics.checkNotNull(view);
            customTabLayout2.getClass();
            CustomTabLayout.LJFF(grouponRedDotStruct, view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0300000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ui.CustomTabLayout$setItemList$3$1$1", "com_bytedance_locallife_aweme_groupon_basic_ui_CustomTabLayout$setItemList$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        Object next;
        String simpleName = null;
        if (!((C983660baz) aCListenerS24S0300000_23.l0).LJI || !NearbyMultiTabCacheExp.LIZ()) {
            CustomTabLayout customTabLayout = (CustomTabLayout) aCListenerS24S0300000_23.l1;
            GrouponRedDotStruct grouponRedDotStruct = ((C990910bmg) aCListenerS24S0300000_23.l2).LIZIZ.LJ;
            Intrinsics.checkNotNull(view);
            customTabLayout.getClass();
            CustomTabLayout.LJI(grouponRedDotStruct, view);
            List<C990910bmg> list = ((CustomTabLayout) aCListenerS24S0300000_23.l1).p;
            C990910bmg c990910bmg = (C990910bmg) aCListenerS24S0300000_23.l2;
            Iterator it = ((ArrayList) list).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C990910bmg) next).LIZIZ.LIZJ == c990910bmg.LIZIZ.LIZJ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C990910bmg c990910bmg2 = (C990910bmg) next;
            if (c990910bmg2 != null) {
                CustomTabLayout customTabLayout2 = (CustomTabLayout) aCListenerS24S0300000_23.l1;
                customTabLayout2.LJII(customTabLayout2.f7920t, c990910bmg2, true);
                CustomTabLayout.LJFF(c990910bmg2.LIZIZ.LJ, c990910bmg2.LIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0300000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ui.CustomTabLayout$dealFixedItemListData$1$1", "com_bytedance_locallife_aweme_groupon_basic_ui_CustomTabLayout$dealFixedItemListData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS24S0300000_23 aCListenerS24S0300000_23, final View view) {
        Map<String, Object> mapLIZ;
        aCListenerS24S0300000_23.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0cVu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        View view2 = (View) aCListenerS24S0300000_23.l0;
        String strLIZIZ = ((C1018870cVm) aCListenerS24S0300000_23.l1).LIZIZ();
        if (strLIZIZ != null) {
            ShoppingGuideViewModel shoppingGuideViewModel = ((HomeController) aCListenerS24S0300000_23.l2).LIZLLL;
            String strLIZ = ((C1018870cVm) aCListenerS24S0300000_23.l1).LIZ();
            if (strLIZ != null) {
                mapLIZ = C1020000cXb.LIZ(strLIZ);
            } else {
                mapLIZ = null;
            }
            C1B7M.LIZJ(shoppingGuideViewModel, new C2324221Frd(strLIZIZ, null, mapLIZ, view2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS24S0300000_23.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.hom.HomeController$initToolbar$2$invokeSuspend$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_home_HomeController$initToolbar$2$invokeSuspend$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        List<Integer> selectedItems = ((DuxMultiSelectionPanelView) aCListenerS24S0300000_23.l0).getSelectedItems();
        DuxBasicPanel duxBasicPanel = ((XOpenSelectionSheetMethod) aCListenerS24S0300000_23.l1).e;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        CompletionBlock completionBlock = (CompletionBlock) aCListenerS24S0300000_23.l2;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1018290cUq.class);
        InterfaceC1018290cUq interfaceC1018290cUq = (InterfaceC1018290cUq) xBaseModelCreateXModel;
        interfaceC1018290cUq.setSheetType(2);
        interfaceC1018290cUq.setMultiSelectIndex(selectedItems);
        String simpleName = null;
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0300000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.XOpenSelectionSheetMethod$getMultiSelectPanel$btnView$1$2", "com_ss_android_ugc_aweme_discover_ui_search_jsbridge_xbridge_idl_bridges_XOpenSelectionSheetMethod$getMultiSelectPanel$btnView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        String simpleName;
        Aweme aweme;
        String str;
        Aweme aweme2;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS24S0300000_23.l0)) {
            C1010360cI3 c1010360cI3 = (C1010360cI3) aCListenerS24S0300000_23.l1;
            C1010370cI4 c1010370cI4 = c1010360cI3.b;
            if (c1010370cI4 != null && (aweme = c1010360cI3.c.n) != null) {
                C551301ye c551301ye = new C551301ye(aweme, c1010370cI4.LIZ);
                aweme.isLive();
                NearbyC2LPPanel nearbyC2LPPanel = c1010360cI3.c;
                NearbyC2DislikeVM nearbyC2DislikeVM = nearbyC2LPPanel.w;
                if (nearbyC2DislikeVM != null) {
                    nearbyC2DislikeVM.LIZ(nearbyC2LPPanel.getContext(), c551301ye, AFLambdaS381S0000000_23.get$arr$(BuildConfig.VERSION_CODE));
                }
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Context context = c1010360cI3.c.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                toastUtils.showToast(context, "操作成功，将减少此类内容", 0);
                C979490bUG.LIZ(new C2015807oH(aweme), NearbyPageType.TAB_NEARBY);
                NearbyC2LPPanel nearbyC2LPPanel2 = c1010360cI3.c;
                boolean zIsLive = aweme.isLive();
                Map<String, String> map = c1010370cI4.LIZ.LIZIZ;
                nearbyC2LPPanel2.getClass();
                if (zIsLive) {
                    str = "livesdk_dislike";
                } else {
                    str = "dislike";
                }
                Map<String, String> mapLIZ = nearbyC2LPPanel2.LIZ();
                NearbyC2CardData data = nearbyC2LPPanel2.a.getData();
                if (data != null && (aweme2 = data.getAweme()) != null) {
                    mapLIZ.put("author_id", aweme2.getAuthorUid());
                    mapLIZ.put("group_id", aweme2.getAid());
                    mapLIZ.put("log_pb", C1972707hK.LIZ.LIZIZ(aweme2.getRequestId()));
                    mapLIZ.put("enter_from", "homepage_fresh");
                    mapLIZ.put("enter_method", "outer_long_press");
                    mapLIZ.putAll(map);
                }
                C1002310c54.LIZJ(str, mapLIZ);
                NearbyC2LPPanel nearbyC2LPPanel3 = c1010360cI3.c;
                Map<String, String> map2 = c1010370cI4.LIZ.LIZIZ;
                nearbyC2LPPanel3.getClass();
                Map<String, String> mapLIZ2 = nearbyC2LPPanel3.LIZ();
                mapLIZ2.putAll(map2);
                C1002310c54.LIZJ("fresh_feedback_click", mapLIZ2);
            }
            ((NearbyC2LPPanel) aCListenerS24S0300000_23.l2).LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0300000_23.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.dis1.NearbyC2LPPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_dislike_NearbyC2LPPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS24S0300000_23 aCListenerS24S0300000_23, View view) {
        C1B2O fragment;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        boolean z;
        Uri uriLIZ;
        String strValueOf;
        Uri uri;
        String cityCode;
        Integer numValueOf;
        String strLIZ;
        String str;
        String code;
        String str2;
        String cityCode2;
        String authorUid;
        String productId;
        String productType;
        String productBizline;
        String groupIdForMob;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiStruct poiStruct3;
        PoiExtJsonStruct poiExtJsonStruct3;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiStruct poiStruct4;
        PoiStruct poiStruct5;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct6;
        String simpleName;
        GrouponTransStruct grouponTransStruct;
        PoiStruct poiStruct7;
        C1B2O fragment2;
        Uri uriLIZ2;
        C1B2O fragment3;
        InterfaceC981300bXB interfaceC981300bXB;
        aCListenerS24S0300000_23.getClass();
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(((C1000480c27) aCListenerS24S0300000_23.l0).LIZ);
        if (interfaceC983780bbBLIZ != null) {
            fragment = interfaceC983780bbBLIZ.getFragment();
        } else {
            fragment = null;
        }
        if (fragment instanceof NearbyC2BaseFragment) {
            nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment;
        } else {
            nearbyC2BaseFragment = null;
        }
        if (nearbyC2BaseFragment != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
            interfaceC981300bXB.ND0(true);
        }
        if (((NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1).getBackHotFeed()) {
            Uri uri2 = Uri.parse("aweme://land_tab?tabid=homepage_hot");
            if (uri2 != null) {
                uriLIZ2 = C5798027t.LIZ(uri2, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "groupon_tab"), TuplesKt.to("enter_method", "back"), TuplesKt.to("route_cid", "NearbyBackFloatManager_onClick")));
            } else {
                uriLIZ2 = null;
            }
            String strValueOf2 = String.valueOf(uriLIZ2);
            InterfaceC983780bbB interfaceC983780bbBLIZ2 = C981170bWy.LIZ(((C1000480c27) aCListenerS24S0300000_23.l0).LIZ);
            if (interfaceC983780bbBLIZ2 != null && (fragment3 = interfaceC983780bbBLIZ2.getFragment()) != null) {
                Uri uri3 = Uri.parse(strValueOf2);
                Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                C5798027t.LIZ(uri3, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source_btm_token", C1008860cFd.LJ(fragment3, "c534529.d0", new LinkedHashMap(), null, false, 28)))).toString();
            }
            SmartRouter.buildRoute((Application) aCListenerS24S0300000_23.l2, strValueOf2).open();
        }
        String backUrl = ((NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1).getBackUrl();
        if (backUrl != null && StringsKt__StringsJVMKt.startsWith$default(backUrl, "aweme://poi/goodsdetail", false, 2, null)) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z) {
            C1000480c27 c1000480c27 = (C1000480c27) aCListenerS24S0300000_23.l0;
            strValueOf = ((NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1).getBackUrl();
            c1000480c27.getClass();
            if (strValueOf == null) {
                strValueOf = "";
            } else {
                try {
                    c1000480c27.LJIILL = C1000480c27.LIZIZ(strValueOf);
                    if (StringUtilsKt.isNonNullOrEmpty(strValueOf) && StringUtilsKt.isNonNullOrEmpty(c1000480c27.LJIILL)) {
                        Uri.Builder builderBuildUpon = Uri.parse(strValueOf).buildUpon();
                        builderBuildUpon.appendQueryParameter("trace_session_id", c1000480c27.LJIILL);
                        String string = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNull(string);
                        strValueOf = string;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.nea64", "asestsc", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else {
            String backUrl2 = ((NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1).getBackUrl();
            if (backUrl2 != null && (uri = Uri.parse(backUrl2)) != null) {
                uriLIZ = C5798027t.LIZ(uri, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "groupon_tab"), TuplesKt.to("enter_method", "back"), TuplesKt.to("route_cid", "NearbyBackFloatManager_onClick")));
            } else {
                uriLIZ = null;
            }
            strValueOf = String.valueOf(uriLIZ);
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ3 = C981170bWy.LIZ(((C1000480c27) aCListenerS24S0300000_23.l0).LIZ);
        if (interfaceC983780bbBLIZ3 != null && (fragment2 = interfaceC983780bbBLIZ3.getFragment()) != null) {
            Uri uri4 = Uri.parse(strValueOf);
            Intrinsics.checkNotNullExpressionValue(uri4, "parse(...)");
            C5798027t.LIZ(uri4, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source_btm_token", C1008860cFd.LJ(fragment2, "c534529.d0", new LinkedHashMap(), null, false, 28))));
        }
        C1000480c27 c1000480c272 = (C1000480c27) aCListenerS24S0300000_23.l0;
        Aweme aweme = C1004090c7w.LIZIZ;
        NearbyFloatBackContextStruct nearbyFloatBackContextStruct = (NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1;
        c1000480c272.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (aweme != null && (poiStruct7 = aweme.getPoiStruct()) != null) {
            cityCode = poiStruct7.getCityCode();
        } else {
            cityCode = null;
        }
        boolean zLIZ = iPoiServiceLLJJJJLIIL.LIZ(cityCode);
        HashMap map = new HashMap();
        map.put("enter_from", C979750bUg.LJIIJ(c1000480c272.LIZ));
        boolean z2 = NearbyEnterStatusHelper.LIZLLL;
        if (aweme != null && (grouponTransStruct = aweme.getGrouponTransStruct()) != null) {
            numValueOf = Integer.valueOf(grouponTransStruct.LIZIZ());
        } else {
            numValueOf = null;
        }
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(C979750bUg.LIZJ(numValueOf));
        if (nearbyEnterStatusHelperLIZ != null) {
            strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
        } else {
            strLIZ = null;
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("previous_enter_from", strLIZ);
        if (c1000480c272.LIZIZ.isDual()) {
            map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(c1000480c272.LIZ));
        } else {
            map.put("life_homepage_fresh_type", "full");
            if (aweme == null || (poiStruct6 = aweme.getPoiStruct()) == null || (str = poiStruct6.poiId) == null) {
                str = "";
            }
            map.put("poi_id", str);
            if (aweme == null || (poiStruct5 = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct5.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
                code = "";
            }
            map.put("poi_backend_type", code);
            if (zLIZ) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("poi_device_samecity", str2);
            if (aweme == null || (poiStruct4 = aweme.getPoiStruct()) == null || (cityCode2 = poiStruct4.getCityCode()) == null) {
                cityCode2 = "";
            }
            map.put("poi_city", cityCode2);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            map.put("author_id", authorUid);
            if (aweme == null || (poiStruct3 = aweme.getPoiStruct()) == null || (poiExtJsonStruct3 = poiStruct3.poiJsonStruct) == null || (poiAnchorInfoExtra = poiExtJsonStruct3.getPoiAnchorInfoExtra()) == null || (productId = poiAnchorInfoExtra.getProductId()) == null) {
                productId = "";
            }
            map.put("product_id", productId);
            if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (poiExtJsonStruct2 = poiStruct2.poiJsonStruct) == null || (productType = poiExtJsonStruct2.getProductType()) == null) {
                productType = "";
            }
            map.put("product_type", productType);
            if (aweme == null || (poiStruct = aweme.getPoiStruct()) == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (productBizline = poiExtJsonStruct.getProductBizline()) == null) {
                productBizline = "";
            }
            map.put("product_bizline", productBizline);
            if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
                groupIdForMob = "";
            }
            map.put("group_id", groupIdForMob);
            if (aweme != null) {
                Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ != null) {
                    map.put("room_id", String.valueOf(roomLIZ.getRoomId()));
                } else {
                    String aid = aweme.getAid();
                    if (aid != null) {
                        str3 = aid;
                    }
                    map.put("item_id", str3);
                }
            } else {
                map.put("item_id", str3);
            }
        }
        String buttonType = nearbyFloatBackContextStruct.getButtonType();
        if (buttonType != null) {
            map.put("button_type", buttonType);
        }
        map.put("half_screen_showing", C547560LSt.LIZ(Boolean.valueOf(c1000480c272.LJIJJ)));
        C1002310c54.LIZJ("fresh_back_to_page_click", map);
        C1000480c27 c1000480c273 = (C1000480c27) aCListenerS24S0300000_23.l0;
        NearbyFloatBackContextStruct nearbyFloatBackContextStruct2 = (NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1;
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(c1000480c273.LIZ);
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            nearbyOpenSubPageHandlerLJIIJ.LIZ();
        }
        String closeSubType = nearbyFloatBackContextStruct2.getCloseSubType();
        if (Intrinsics.areEqual(closeSubType, ProfileManager.VERSION)) {
            PoiServiceImpl.LLJJJJLIIL().LJLJL();
        } else if (Intrinsics.areEqual(closeSubType, "2")) {
            EventBusWrapper.post(new C1001440c3f("nearby_back_float"));
        }
        Function0<Unit> function0 = ((C1000480c27) aCListenerS24S0300000_23.l0).LJIJJLI;
        if (function0 != null) {
            function0.invoke();
        }
        String backUrl3 = ((NearbyFloatBackContextStruct) aCListenerS24S0300000_23.l1).getBackUrl();
        if (backUrl3 != null) {
            simpleName = null;
            if (StringsKt__StringsJVMKt.startsWith$default(backUrl3, "aweme://poi/goodsdetail", false, 2, null)) {
                ((C1000480c27) aCListenerS24S0300000_23.l0).LJIILJJIL = true;
            }
        } else {
            simpleName = null;
        }
        SmartRouter.buildRoute((Application) aCListenerS24S0300000_23.l2, strValueOf).open();
        ((C1000480c27) aCListenerS24S0300000_23.l0).LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0300000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.ui.NearbyBackFloatManager$initDialog$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbyBackFloatManager$initDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS24S0300000_23(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
