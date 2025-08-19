package com.aweme.im.platform.host.business.homepage;

import X.AbstractC21647719h2;
import X.AnonymousClass0878;
import X.AnonymousClass1585;
import X.C03VI;
import X.C0FVR;
import X.C0M1D;
import X.C0XGD;
import X.C0XOL;
import X.C0XUX;
import X.C0XUZ;
import X.C1021790caU;
import X.C1022270cbG;
import X.C1233930i6e;
import X.C13EV;
import X.C15AE;
import X.C1721260umf;
import X.C1721390ums;
import X.C1737770vDI;
import X.C1740710vI2;
import X.C1838770xqC;
import X.C1865850yXs;
import X.C1866210yYS;
import X.C1BN0;
import X.C1BQH;
import X.C1D5G;
import X.C2002107m4;
import X.C20037313Lk;
import X.C21633819en;
import X.C2247941Crt;
import X.C2250271Cve;
import X.C376701Rq;
import X.C384800Ew7;
import X.C389870FAg;
import X.C389920FAl;
import X.C390120FBf;
import X.C400190Ffq;
import X.C565630M0g;
import X.C700290RSe;
import X.C783650Uhs;
import X.C788130Up6;
import X.C808090VgC;
import X.C849970XFw;
import X.C853200XSh;
import X.C856190Xba;
import X.C961160b0h;
import X.C964800b6Z;
import X.InterfaceC1022260cbF;
import X.InterfaceC1234520i7b;
import X.InterfaceC1277160jEN;
import X.InterfaceC1339640kr9;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import X.InterfaceC1853410yDo;
import X.InterfaceC1865840yXr;
import X.InterfaceC1866490yYu;
import X.InterfaceC2209471BSs;
import X.InterfaceC389900FAj;
import X.InterfaceC559030LpS;
import X.InterfaceC562740LvR;
import X.InterfaceC849980XFx;
import Y.AObserverS266S0100000_36;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.aweme.im.platform.host.business.homepage.AwemeMainAbilityImpl;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.im.core.model.Message;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServerTimeExtra;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubcategorySubscribeInfo;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.api.commonsubscribe.model.SubscribeChannelType;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.app.deprecated.services.TrackPushGdLabelManger;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeManagePageExperiment;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachServiceImpl;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.im.abtest.IMFullyReleaseSlideBarEntranceSetting;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.notification.ImAwemeMsgPushInsertFeedHelper;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImInsertAwemeAfterPushExp;
import com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar.MessageSideBarLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar.MessageSideBarUi;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes44.dex */
public final class AwemeMainAbilityImpl implements InterfaceC1865840yXr {
    public static final AwemeMainAbilityImpl LIZ = new AwemeMainAbilityImpl();
    public static final String LIZIZ = SubscribeChannelType.NOTICE.getValue();
    public static final C1233930i6e<InterfaceC2209471BSs> LIZJ = new C1233930i6e<>();

    @Override // X.InterfaceC1865840yXr
    public final void L0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void Q0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void T0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void X0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void g1() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void h1() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void j0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void k0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void l0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void n0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void u0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final void x0() {
    }

    @Override // X.InterfaceC1865840yXr
    public final String N0() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean LIZJ() {
        return BaseMainPageExperimentHelper.LJ();
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean V0() {
        return C0FVR.LIZIZ.LJII(true);
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean Y() {
        return IMsgReachSideBarEntranceService.LIZ.Y();
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean Z0() {
        return HomeSideBarServiceProxy.INSTANCE.enableLeftSideBar();
    }

    @Override // X.InterfaceC1865840yXr
    public final void c0() {
        IMsgReachSideBarEntranceService.LIZ.c0();
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean C0() {
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        return MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB);
    }

    @Override // X.InterfaceC1865840yXr
    public final int LIZIZ() {
        return HomepageCommonService.LJII().LIZIZ();
    }

    @Override // X.InterfaceC1865840yXr
    public final void U0() {
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.df0("");
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final String[] V() {
        return HomepageCommonService.LJII().V();
    }

    @Override // X.InterfaceC1865840yXr
    public final String h0() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.currentShowTab();
        }
        return null;
    }

    @Override // X.InterfaceC1865840yXr
    public final String i0() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.currentShowTab();
        }
        return null;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean isDialogShowing() {
        return HomepageCommonService.LJII().LJIJJLI();
    }

    @Override // X.InterfaceC1865840yXr
    public final int p0() {
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f08246d;
        }
        return R.drawable.__res_0x7f08246e;
    }

    @Override // X.InterfaceC1865840yXr
    public final LiveData<Boolean> videoRecordFragmentState() {
        IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
        if (iHomepageServiceLJII != null) {
            return iHomepageServiceLJII.videoRecordFragmentState();
        }
        return null;
    }

    @Override // X.InterfaceC1865840yXr
    public final C1737770vDI w0() {
        C20037313Lk c20037313LkLIZ = C20037313Lk.LIZ();
        return new C1737770vDI(c20037313LkLIZ.LIZ, c20037313LkLIZ.LIZJ, c20037313LkLIZ.LIZLLL);
    }

    @Override // X.InterfaceC1865840yXr
    public final int S() {
        View contentView;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (contentView = bottomTabAbility.getContentView()) != null) {
            return contentView.getMeasuredHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1865840yXr
    public final Integer b1() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return Integer.valueOf(bottomTabAbility.getTabPosition("homepage_notification"));
        }
        return null;
    }

    @Override // X.InterfaceC1865840yXr
    public final void c1() {
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            C03VI c03vi = (C03VI) C788130Up6.LJFF(C03VI.class, (LifecycleOwner) mainActivity);
            if (c03vi != null) {
                c03vi.kg();
            }
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final C961160b0h d0() {
        C0XGD c0xgdD0 = IMsgReachSideBarEntranceService.LIZ.d0();
        if (c0xgdD0 == null) {
            return null;
        }
        return new C961160b0h(c0xgdD0.LIZ, c0xgdD0.LIZIZ);
    }

    @Override // X.InterfaceC1865840yXr
    public final void request() {
        if (MsgReachFrameConfigAB.LIZ()) {
            MsgReachServiceImpl.LIZ().LJIIJ(C1021790caU.LIZJ, null);
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final int D0() {
        Integer numIl0;
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            C13EV c13ev = (C13EV) C788130Up6.LJFF(C13EV.class, (LifecycleOwner) mainActivity);
            if (c13ev != null && (numIl0 = c13ev.il0("NOTIFICATION")) != null) {
                return numIl0.intValue();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean f1() {
        if (C390120FBf.LIZ()) {
            if (!((Boolean) C384800Ew7.LIZ.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }
        if (!((Boolean) CommonSubscribeManagePageExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1865840yXr
    public final int s0() {
        Integer numIl0;
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            C13EV c13ev = (C13EV) C788130Up6.LJFF(C13EV.class, (LifecycleOwner) mainActivity);
            if (c13ev != null && (numIl0 = c13ev.il0("USER")) != null) {
                return numIl0.intValue();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean F0() {
        boolean zBooleanValue;
        boolean z;
        Pair<Boolean, String> pairIsSupportSideBarEntranceWithReason = HomeSideBarServiceProxy.INSTANCE.isSupportSideBarEntranceWithReason("homepage_notification");
        boolean zBooleanValue2 = pairIsSupportSideBarEntranceWithReason.getFirst().booleanValue();
        String second = pairIsSupportSideBarEntranceWithReason.getSecond();
        C1866210yYS c1866210yYS = IMNewTitleBarRefactorExp.LIZ;
        if (!IMFullyReleaseSlideBarEntranceSetting.LIZ()) {
            zBooleanValue = IMNewTitleBarRefactorExp.LIZIZ();
        } else {
            Boolean boolLIZ = ((C1866210yYS) IMNewTitleBarRefactorExp.LIZIZ.getValue()).LIZ();
            if (boolLIZ != null) {
                zBooleanValue = boolLIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            if (C1838770xqC.LIZ()) {
                second = "high_fans";
            } else {
                if (EnterpriseModeManager.LIZJ() && !EnterpriseModeManager.LJFF()) {
                    second = "im_enterprise_mode";
                }
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        if (!zBooleanValue2) {
            C0XOL.LIZIZ.LJI(1, second);
            return false;
        }
        if (!z) {
            C0XOL.LIZIZ.LJI(1, second);
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean R0() {
        String currentPagerName;
        String strCurrentShowTab;
        FragmentActivity fragmentActivity;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ instanceof InterfaceC562740LvR) {
            return false;
        }
        String strCurrentShowTab2 = null;
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            AbstractC21647719h2.w.getClass();
            currentPagerName = C565630M0g.LIZ(fragmentActivity).getCurrentPagerName();
        } else {
            currentPagerName = null;
        }
        if (!Intrinsics.areEqual(currentPagerName, "page_feed")) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab2 = topTabAbility.currentShowTab(true);
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean isMainActivity(Activity activity) {
        return activity instanceof IMainActivity;
    }

    @Override // X.InterfaceC1865840yXr
    public final void log(String str) {
        C700290RSe.LIZ(str, "mobNoticeDataFromSocket");
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean E0(FragmentActivity fragmentActivity) {
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).isCurrentFeedPage(fragmentActivity);
    }

    @Override // X.InterfaceC1865840yXr
    public final Aweme T(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C2002107m4.al1(activity);
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean U(Activity activity) {
        return MainActivityTabServiceImpl.LJI().U(activity);
    }

    @Override // X.InterfaceC1865840yXr
    public final String W(Context context) {
        return TrackPushGdLabelManger.LIZJ().W(context);
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean Y0(Integer num) {
        if (num != null && num.intValue() == 101) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean b0(Activity activity) {
        return MainActivityTabServiceImpl.LJI().b0(activity);
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean e1(Integer num) {
        if (num != null && num.intValue() == 103) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean findBusinessIdsFromCacheData(List<String> businessIds) {
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        return HomeSideBarServiceProxy.INSTANCE.findBusinessIdsFromCacheData(businessIds);
    }

    @Override // X.InterfaceC1865840yXr
    public final Intent getMainActivityIntent(Context context) {
        return HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context);
    }

    @Override // X.InterfaceC1865840yXr
    public final void q0(final AnonymousClass1585 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMsgReachSideBarEntranceService.LIZ.LJI(new InterfaceC1022260cbF(listener) { // from class: X.1Csw
            public final InterfaceC2248611Csy LIZ;

            @Override // X.InterfaceC1022260cbF
            public final void onComponentHide() {
                this.LIZ.onComponentHide();
            }

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("WrapperKt$unwrap$IMsgReachComponentChangeListenerInternal:%s", this.LIZ);
            }

            @Override // X.InterfaceC1022260cbF
            public final void LIZ(Long l) {
                this.LIZ.LIZ(l);
            }

            {
                Intrinsics.checkNotNullParameter(listener, "real");
                this.LIZ = listener;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2248591Csw)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C2248591Csw) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
    }

    @Override // X.InterfaceC1865840yXr
    public final void G0(C1721390ums helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.LIZ(new MessageSideBarUi(helper.LIZIZ), R.id.lnf, MessageSideBarUi.class, MessageSideBarLogic.class, C856190Xba.class);
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean I0(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return Intrinsics.areEqual(C0M1D.LIZ(activity).sc(), "NOTIFICATION");
    }

    @Override // X.InterfaceC1865840yXr
    public final String J0(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String strSc = TabChangeServiceImpl.LIZJ().LIZ(activity).sc();
        if (strSc == null) {
            return "";
        }
        return strSc;
    }

    @Override // X.InterfaceC1865840yXr
    public final void W0(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        iPushParamsManagerLJI.LIZ(activity);
        Intrinsics.checkNotNull(iPushParamsManagerLJI);
        C21633819en.LIZIZ(activity, iPushParamsManagerLJI);
    }

    @Override // X.InterfaceC1865840yXr
    public final void Z(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, Integer> map = ImAwemeMsgPushInsertFeedHelper.LIZ;
        if (ABImInsertAwemeAfterPushExp.LIZIZ) {
            ImAwemeMsgPushInsertFeedHelper.LIZ.remove(tag);
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final C1865850yXs a1(Fragment mainPageFragment) {
        Intrinsics.checkNotNullParameter(mainPageFragment, "mainPageFragment");
        if ((mainPageFragment instanceof InterfaceC1853410yDo) && (mainPageFragment instanceof InterfaceC1339640kr9)) {
            return new C1865850yXs(mainPageFragment);
        }
        return null;
    }

    @Override // X.InterfaceC1865840yXr
    public final void f0(final C2247941Crt listener2) {
        Intrinsics.checkNotNullParameter(listener2, "listener2");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.14EL
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    listener2.LIZ(tabId, new C14EK(otherTabChangeInfo.LIZ, otherTabChangeInfo.LIZIZ, otherTabChangeInfo.LIZJ, otherTabChangeInfo.LIZLLL, otherTabChangeInfo.LJ));
                }
            }, "root");
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final void g0(final Function0<Unit> onAppEnterForeground) {
        Intrinsics.checkNotNullParameter(onAppEnterForeground, "onAppEnterForeground");
        HomepageComplexServiceImpl.LIZ().LJIILJJIL(new InterfaceC1277160jEN() { // from class: X.0jET
            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                HomepageComplexServiceImpl.LIZ().LJIIL(this);
                onAppEnterForeground.invoke();
            }
        });
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean m0(Long l) {
        Map<String, Integer> map = ImAwemeMsgPushInsertFeedHelper.LIZ;
        if (!ABImInsertAwemeAfterPushExp.LIZIZ || l == null) {
            return false;
        }
        l.longValue();
        Message message = ImAwemeMsgPushInsertFeedHelper.LIZIZ.get(l);
        if (message == null) {
            return false;
        }
        return message.isRecalled();
    }

    @Override // X.InterfaceC1865840yXr
    public final void H0(InterfaceC389900FAj observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (C390120FBf.LIZ()) {
            ICommonSubscribeService iCommonSubscribeService = (ICommonSubscribeService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribeService.class));
            if (iCommonSubscribeService != null) {
                iCommonSubscribeService.LJJIZ(new C389870FAg(observer));
                return;
            }
            return;
        }
        C0FVR.LIZIZ.LIZ(new C389920FAl(observer));
    }

    @Override // X.InterfaceC1865840yXr
    public final void S0(C15AE observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (C390120FBf.LIZ()) {
            ICommonSubscribeService iCommonSubscribeService = (ICommonSubscribeService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribeService.class));
            if (iCommonSubscribeService != null) {
                iCommonSubscribeService.LJJ(new C389870FAg(observer));
                return;
            }
            return;
        }
        C0FVR.LIZIZ.LJ(new C389920FAl(observer));
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean X(Context context) {
        FragmentActivity fragmentActivity;
        C1BQH c1bqhLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        String strSc = null;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (c1bqhLIZ = TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity)) != null) {
            strSc = c1bqhLIZ.sc();
        }
        if (!Intrinsics.areEqual(strSc, "NOTIFICATION") && !(ViewUtils.getActivity(context) instanceof MessagePageActivity)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1865840yXr
    public final C1721260umf o0(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(ripsContext, 2);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS879S0100000_48, 0);
        return new C1721260umf(new RipsNode(aLambdaS879S0100000_48, MessageSideBarUi.class, MessageSideBarLogic.class, C856190Xba.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) null);
    }

    @Override // X.InterfaceC1865840yXr
    public final void y0(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC21647719h2.w.getClass();
        final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(context);
        final String currentPagerName = abstractC21647719h2LIZ.getCurrentPagerName();
        abstractC21647719h2LIZ.ul1(context, new Observer() { // from class: X.0yRV
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (!Intrinsics.areEqual(currentPagerName, abstractC21647719h2LIZ.getCurrentPagerName())) {
                    IMChatShareHelper.LIZ.getClass();
                    IMChatShareHelper.LJIIJJI();
                }
            }
        });
        abstractC21647719h2LIZ.ql1(context, new AObserverS266S0100000_36(abstractC21647719h2LIZ, 0));
        abstractC21647719h2LIZ.Cl1(context, new Observer() { // from class: X.0UoI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IMChatShareHelper.LIZ.getClass();
                IMChatShareHelper.LJIIJJI();
            }
        });
    }

    @Override // X.InterfaceC1865840yXr
    public final void A0(C400190Ffq c400190Ffq) {
        List mutableList;
        C853200XSh c853200XSh = IMsgReachSideBarEntranceService.LIZ;
        String str = c400190Ffq.LIZ;
        Long l = c400190Ffq.LIZIZ;
        List<AnonymousClass0878> list = c400190Ffq.LIZJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AnonymousClass0878 anonymousClass0878 : list) {
                Intrinsics.checkNotNullParameter(anonymousClass0878, "<this>");
                C1022270cbG c1022270cbG = new C1022270cbG();
                c1022270cbG.LJIIIIZZ(anonymousClass0878.LIZ);
                c1022270cbG.LJIIIZ(anonymousClass0878.LIZIZ);
                c1022270cbG.LJII(anonymousClass0878.LIZJ);
                c1022270cbG.LJFF(anonymousClass0878.LIZLLL);
                c1022270cbG.LJI(anonymousClass0878.LJ);
                arrayList.add(c1022270cbG);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        c853200XSh.LJ(new C964800b6Z(str, l, mutableList));
    }

    @Override // X.InterfaceC1865840yXr
    public final void e0(DuxBadgeView tabCountDot, String str) {
        Intrinsics.checkNotNullParameter(tabCountDot, "tabCountDot");
        C2250271Cve.LIZIZ.e0(tabCountDot, str);
    }

    @Override // X.InterfaceC1865840yXr
    public final void z0(InterfaceC559030LpS builder, Context context) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LJJ("gd_label", W(context));
    }

    @Override // X.InterfaceC1865840yXr
    public final void M0(Context context, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String strW = TrackPushGdLabelManger.LIZJ().W(context);
        if (strW != null) {
            ((HashMap) map).put("gd_label", strW);
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final void O0(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        Intrinsics.checkNotNullExpressionValue(iPushParamsManagerLJI, "getService(...)");
        iPushParamsManagerLJI.LIZLLL(context, intent);
    }

    @Override // X.InterfaceC1865840yXr
    public final void B0(FragmentActivity activity, InterfaceC1866490yYu listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1BQH c1bqhLIZ = TabChangeServiceImpl.LIZJ().LIZ(activity);
        C1233930i6e<InterfaceC2209471BSs> c1233930i6e = LIZJ;
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(listener, 1);
        c1233930i6e.getClass();
        Object objInvoke = aLambdaS879S0100000_48.invoke();
        c1233930i6e.LIZ.put(listener, objInvoke);
        c1bqhLIZ.x7((InterfaceC2209471BSs) objInvoke);
    }

    @Override // X.InterfaceC1865840yXr
    public final void K0(FragmentActivity activity, InterfaceC1866490yYu listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1233930i6e<InterfaceC2209471BSs> c1233930i6e = LIZJ;
        c1233930i6e.getClass();
        Object objRemove = c1233930i6e.LIZ.remove(listener);
        if (objRemove == null) {
            objRemove = null;
        }
        InterfaceC2209471BSs interfaceC2209471BSs = (InterfaceC2209471BSs) objRemove;
        if (interfaceC2209471BSs != null) {
            TabChangeServiceImpl.LIZJ().LIZ(activity).Wh(interfaceC2209471BSs);
        }
    }

    @Override // X.InterfaceC1865840yXr
    public final boolean a0(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, Integer> map = ImAwemeMsgPushInsertFeedHelper.LIZ;
        if (ABImInsertAwemeAfterPushExp.LIZIZ) {
            Map<String, Integer> map2 = ImAwemeMsgPushInsertFeedHelper.LIZ;
            Integer num = (Integer) ((LinkedHashMap) map2).get(tag);
            if (num == null || i - num.intValue() >= 12) {
                map2.put(tag, Integer.valueOf(i));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1865840yXr
    public final Intent P0(Activity activity, Uri uri, PushType pushType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).UrlHandleManager_handleUrl(activity, uri, false, true, pushType);
    }

    @Override // X.InterfaceC1865840yXr
    public final Observable v0(final int i, final String str, final int i2, final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0FBe
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0FBh] */
            /* JADX WARN: Type inference failed for: r2v1, types: [X.0F9y] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<BaseResponse> emit) {
                C390130FBg c390130FBg;
                SubscribeSetRequest subscribeSetRequest;
                Intrinsics.checkNotNullParameter(emit, "emit");
                if (C390120FBf.LIZ()) {
                    AwemeMainAbilityImpl awemeMainAbilityImpl = AwemeMainAbilityImpl.LIZ;
                    int i3 = i;
                    int i4 = i2;
                    String str2 = str;
                    String str3 = name;
                    ?? r2 = new InterfaceC389700F9p<com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse>() { // from class: X.0F9y
                        @Override // X.InterfaceC389700F9p
                        public final void onFailure(Throwable th) {
                            ObservableEmitter<BaseResponse> observableEmitter = emit;
                            if (th == null) {
                                th = new Throwable("NoticeConfigModel setUnsubscribe CommonSubscribeApi.subscribeSet fail");
                            }
                            observableEmitter.onError(th);
                        }

                        @Override // X.InterfaceC389700F9p
                        public final void onSuccess(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse baseResponse) {
                            BaseResponse baseResponse2;
                            int i5;
                            BaseResponse.ServerTimeExtra serverTimeExtra;
                            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse baseResponse3 = baseResponse;
                            ObservableEmitter<BaseResponse> observableEmitter = emit;
                            if (baseResponse3 != null) {
                                AwemeMainAbilityImpl awemeMainAbilityImpl2 = AwemeMainAbilityImpl.LIZ;
                                baseResponse2 = new BaseResponse();
                                baseResponse2.status_code = baseResponse3.LIZ;
                                baseResponse2.status_msg = baseResponse3.LIZIZ;
                                ServerTimeExtra serverTimeExtra2 = baseResponse3.LIZJ;
                                if (serverTimeExtra2 != null) {
                                    serverTimeExtra = new BaseResponse.ServerTimeExtra();
                                    serverTimeExtra.now = serverTimeExtra2.LIZ;
                                    serverTimeExtra.logid = serverTimeExtra2.LIZIZ;
                                } else {
                                    serverTimeExtra = null;
                                }
                                baseResponse2.extra = serverTimeExtra;
                                i5 = baseResponse2.status_code;
                            } else {
                                baseResponse2 = new BaseResponse();
                                i5 = -1;
                            }
                            baseResponse2.error_code = i5;
                            observableEmitter.onNext(baseResponse2);
                            emit.onComplete();
                        }
                    };
                    if (str2 == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("notice_");
                        sb.append(i4);
                        subscribeSetRequest = new SubscribeSetRequest(Integer.valueOf(i3), (Integer) null, StringBuilderCache.release(sb), (List) null, 12);
                    } else {
                        SubcategorySubscribeInfo subcategorySubscribeInfo = new SubcategorySubscribeInfo(str2, str3, "notice", i3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("notice_");
                        sb2.append(i4);
                        subscribeSetRequest = new SubscribeSetRequest((Integer) null, (Integer) null, StringBuilderCache.release(sb2), CollectionsKt__CollectionsKt.mutableListOf(subcategorySubscribeInfo), 6);
                    }
                    ICommonSubscribeService iCommonSubscribeService = (ICommonSubscribeService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribeService.class));
                    if (iCommonSubscribeService == 0 || iCommonSubscribeService.LJJLIIIJLLLLLLLZ(subscribeSetRequest, r2) == null) {
                        r2.onFailure(new Throwable("NoticeConfigModel setUnsubscribe CommonSubscribeApi.subscribeSet fail. because kmp service null"));
                        return;
                    }
                    return;
                }
                int i5 = i;
                String str4 = str;
                if (str4 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("notice_");
                    sb3.append(i2);
                    c390130FBg = new C390130FBg(Integer.valueOf(i5), null, StringBuilderCache.release(sb3), null, 12);
                } else {
                    C390150FBi c390150FBi = new C390150FBi(str4, name, "notice", i5);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("notice_");
                    sb4.append(i2);
                    c390130FBg = new C390130FBg(null, null, StringBuilderCache.release(sb4), CollectionsKt__CollectionsKt.mutableListOf(c390150FBi), 6);
                }
                C0FVR.LIZIZ.LIZJ(c390130FBg, new InterfaceC390170FBk<BaseResponse>() { // from class: X.0FBh
                    @Override // X.InterfaceC390170FBk
                    public final void onFailure(Throwable th) {
                        ObservableEmitter<BaseResponse> observableEmitter = emit;
                        if (th == null) {
                            th = new Throwable("NoticeConfigModel setUnsubscribe CommonSubscribeApi.subscribeSet fail");
                        }
                        observableEmitter.onError(th);
                    }

                    @Override // X.InterfaceC390170FBk
                    public final void onSuccess(BaseResponse baseResponse) {
                        int i6;
                        BaseResponse baseResponse2 = baseResponse;
                        ObservableEmitter<BaseResponse> observableEmitter = emit;
                        if (baseResponse2 != null) {
                            i6 = baseResponse2.status_code;
                        } else {
                            baseResponse2 = new BaseResponse();
                            i6 = -1;
                        }
                        baseResponse2.error_code = i6;
                        observableEmitter.onNext(baseResponse2);
                        emit.onComplete();
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC1865840yXr
    public final void d1(TextView textView, View iconView, TextView textView2, boolean z) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        InterfaceC849980XFx largeModeManager = HomeSideBarServiceProxy.INSTANCE.getLargeModeManager();
        if (largeModeManager != null) {
            C849970XFw c849970XFwLJ = largeModeManager.LJ();
            if (z) {
                fLIZ = c849970XFwLJ.LIZLLL();
            } else {
                fLIZ = c849970XFwLJ.LIZ();
            }
            largeModeManager.LIZ(textView, fLIZ);
            largeModeManager.LIZ(textView2, c849970XFwLJ.LJ());
            largeModeManager.LJI(c849970XFwLJ.LIZIZ(), iconView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1865840yXr
    public final void r0(C783650Uhs captionInfo, String str, final Long l, final Function0<Unit> successAction) {
        Intrinsics.checkNotNullParameter(captionInfo, "captionInfo");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        String strLIZ = captionInfo.LIZ();
        String str2 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZLLL = captionInfo.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        C0XUZ c0xuz = new C0XUZ(strLIZ, strLIZLLL, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, true, captionInfo.LIZJ(), false, "im_notice", str, 132);
        C0XUX c0xux = new C0XUX() { // from class: X.0XJk
            @Override // X.C0XUX
            public final void onClickClose() {
            }

            @Override // X.C0XUX
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sidebar notice show caption success ");
                sb.append(l);
                IMLog.i(StringBuilderCache.release(sb));
                successAction.invoke();
            }

            @Override // X.C0XUX
            public final void LIZJ(String str3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sidebar notice click caption ");
                sb.append(l);
                sb.append(" clickToken:");
                sb.append(str3);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // X.C0XUX
            public final void LIZLLL(CaptionShowFailedReason reason, String str3) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sidebar notice show caption failed ");
                sb.append(l);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // X.C0XUX
            public final void LIZIZ(CaptionDismissReason reason, String str3) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sidebar notice caption dismiss ");
                sb.append(l);
                sb.append(" clickToken:");
                sb.append(str3);
                sb.append(" reason:");
                sb.append(reason.getCode());
                IMLog.i(StringBuilderCache.release(sb));
            }
        };
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        String strLIZIZ = captionInfo.LIZIZ();
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        homeSideBarServiceProxy.tryShowEntranceCaption(str2, c0xuz, c0xux);
    }

    @Override // X.InterfaceC1865840yXr
    public final void t0(Message message, String aid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        ImAwemeMsgPushInsertFeedHelper.LIZIZ(message, aid, str, str2, str3);
    }
}
