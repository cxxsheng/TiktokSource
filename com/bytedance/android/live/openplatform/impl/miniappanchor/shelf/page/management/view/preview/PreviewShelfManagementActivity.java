package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview;

import X.AbstractC1472480oJP;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1439540nSH;
import X.C1461570o1o;
import X.C1469280oEF;
import X.C1470300oFt;
import X.C1472300oJ7;
import X.C1472380oJF;
import X.C1473370oKq;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C268930AZc;
import X.C289910BHu;
import X.C304930Bqa;
import X.C639570Ow4;
import X.InterfaceC1469380oEP;
import X.InterfaceC1472120oIp;
import Y.ACListenerS67S0100000_30;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapter;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.preview.PreviewShelfManagementViewModel;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class PreviewShelfManagementActivity extends ShelfManagementActivity<PreviewShelfManagementViewModel> {
    public static final /* synthetic */ int j = 0;
    public final /* synthetic */ C639570Ow4 f = new C639570Ow4();
    public Map<Integer, View> g = new LinkedHashMap();
    public ILiveDuxPopupNotice h;
    public boolean i;

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final ShelfManagementViewModel a4() {
        return (ShelfManagementViewModel) ViewModelProviders.of(this).get(PreviewShelfManagementViewModel.class);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        d4(new ALambdaS861S0100000_30(this, 612));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f.LIZIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public PreviewShelfManagementActivity() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.e = interfaceC1469380oEP;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.i) {
            this.i = false;
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.b5v), new Runnable() { // from class: X.0oJQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h4();
                }
            });
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivity", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivity", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final void initView() {
        int i;
        super.initView();
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconDrawable(R.drawable.__res_0x7f086faa);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnLeftIconClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity.initView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                String str;
                int iIntValue;
                OpenPlatformContext openPlatformContextLIZ = PreviewShelfManagementActivity.this.X3().LIZ();
                if (openPlatformContextLIZ != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo = PreviewShelfManagementActivity.this.Y3().e;
                    if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                        str = "";
                    }
                    Integer value = PreviewShelfManagementActivity.this.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str, "click_close", iIntValue, -1);
                }
                PreviewShelfManagementActivity previewShelfManagementActivity = PreviewShelfManagementActivity.this;
                previewShelfManagementActivity.d4(new ALambdaS861S0100000_30(previewShelfManagementActivity, 611));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivity$initView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivity$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        _$_findCachedViewById(R.id.tg3).setVisibility(8);
        _$_findCachedViewById(R.id.yyq).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yyq), new ACListenerS67S0100000_30(this, 38));
        ShelfManagementCardListAdapter shelfManagementCardListAdapterW3 = W3();
        InterfaceC1472120oIp interfaceC1472120oIp = new InterfaceC1472120oIp() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity.initView.3
            @Override // X.InterfaceC1472120oIp
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1472120oIp
            public final void LJ() {
                PreviewShelfManagementActivity.this.Y3().fl1(PreviewShelfManagementActivity.this.W3().h, AFLambdaS328S0000000_30.get$arr$(346));
            }

            @Override // X.InterfaceC1472120oIp
            public final void LIZ() {
                String str;
                int iIntValue;
                OpenPlatformContext openPlatformContextLIZ = PreviewShelfManagementActivity.this.X3().LIZ();
                if (openPlatformContextLIZ != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo = PreviewShelfManagementActivity.this.Y3().e;
                    if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                        str = "";
                    }
                    Integer value = PreviewShelfManagementActivity.this.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str, "long_press_card", iIntValue, -1);
                }
            }
        };
        shelfManagementCardListAdapterW3.getClass();
        shelfManagementCardListAdapterW3.d = interfaceC1472120oIp;
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1470300oFt.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableLJFF = KtExtensionKt.LJFF(observableLIZIZ, new ALambdaS914S0100000_30(this, 916));
        Intrinsics.checkNotNullParameter(disposableLJFF, "<this>");
        this.f.LIZ(disposableLJFF);
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.b5v), new Runnable() { // from class: X.0oJ8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OpenPlatformContext openPlatformContextLIZ = this.a.X3().LIZ();
                if (openPlatformContextLIZ != null) {
                    ((C1470070oFW) openPlatformContextLIZ.LIZIZ(C1470070oFW.class)).LJIIJ();
                }
                this.a.h4();
            }
        });
        Observable observableLIZIZ2 = RxBus.LIZJ().LIZIZ(C1461570o1o.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ2, "register(...)");
        Disposable disposableLJFF2 = KtExtensionKt.LJFF(observableLIZIZ2, new ALambdaS914S0100000_30(this, 917));
        Intrinsics.checkNotNullParameter(disposableLJFF2, "<this>");
        this.f.LIZ(disposableLJFF2);
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE).LJIIL(null, "view_created");
        OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
        if (openPlatformContextLIZ != null && openPlatformContextLIZ.LJ()) {
            i = 2;
        } else {
            i = 1;
        }
        C1439540nSH.LIZLLL(1, i, 3, "", "");
    }

    public final void h4() {
        String str;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        int iDip2Px;
        String str2;
        if (X3().getCoexistComponent() == 0 && !X3().getMemoryStatus().LIZJ()) {
            ILiveDuxPopupNotice iLiveDuxPopupNotice = this.h;
            if (iLiveDuxPopupNotice != null && iLiveDuxPopupNotice.isShowing()) {
                return;
            }
            String str3 = "";
            if (!C1472300oJ7.LIZIZ()) {
                if (C1472300oJ7.LIZ()) {
                    OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar);
                    String string = getString(R.string.__res_0x7f11a8eb);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    openPlatformTitleBar.LIZIZ(this, 1, new C304930Bqa(string, PageSessionHandleDelay.DEFAULT, 0, 4));
                    PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_LAST_SHOW_OPEN_EXPLAIN_CARD_BUBBLE_TIME;
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, lValueOf);
                    OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
                    if (openPlatformContextLIZ != null) {
                        AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                        ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
                        if (shelfMicroAppInfo != null && (str2 = shelfMicroAppInfo.a) != null) {
                            str3 = str2;
                        }
                        anchorMiniAppAppLogContextService.reportPageShelfBubblePush(str3, "default_popup_card_set_guide");
                        return;
                    }
                    return;
                }
                return;
            }
            PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_OPEN_PLATFORM_LAST_SHOW_OPEN_EXPLAIN_CARD_NOTICE_TIME;
            Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, lValueOf2);
            C268930AZc.LIZJ("PreviewShelfManagementActivity", "start show explain notice");
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            ILiveDuxPopupNotice iLiveDuxPopupNoticeShowDuxPopupNotice = null;
            if (c1486130ofQ != null && (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) != null) {
                DuxPopupNoticeConfig duxPopupNoticeConfig = new DuxPopupNoticeConfig();
                duxPopupNoticeConfig.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(53));
                duxPopupNoticeConfig.setLeftTitle(getString(R.string.__res_0x7f11a8ee));
                duxPopupNoticeConfig.setLeftSubTitle(getString(R.string.__res_0x7f11a8ed));
                duxPopupNoticeConfig.setUseButtonStyleAtEnd(true);
                duxPopupNoticeConfig.setRightTitle(getString(R.string.__res_0x7f11a8ec));
                duxPopupNoticeConfig.setRightTextAttrs(new ALambdaS914S0100000_30(this, 918));
                duxPopupNoticeConfig.setRightIconAttrs(new ALambdaS888S0100000_4(this, 34));
                duxPopupNoticeConfig.setEnableAutoDismiss(false);
                duxPopupNoticeConfig.setHideCallback(new DuxPopupNoticeConfig.HideCallback() { // from class: X.0oJ4
                    @Override // com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig.HideCallback
                    public final /* synthetic */ void beforeHide(ILiveDuxPopupNotice iLiveDuxPopupNotice2, int i) {
                        Intrinsics.checkNotNullParameter(iLiveDuxPopupNotice2, "obj");
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig.HideCallback
                    public final void onHide(ILiveDuxPopupNotice obj, int i) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on explain notice hide, reason: ");
                        sb.append(i);
                        C268930AZc.LIZJ("PreviewShelfManagementActivity", StringBuilderCache.release(sb));
                        PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_OPEN_EXPLAIN_CARD_NOTICE_COUNT;
                        C289910BHu.LJ(pluginProperty3, Integer.valueOf(pluginProperty3.LIZ().intValue() + 1));
                    }
                });
                duxPopupNoticeConfig.setAnchorView(_$_findCachedViewById(R.id.b5v));
                Integer numValueOf = Integer.valueOf(_$_findCachedViewById(R.id.b5v).getHeight());
                if (numValueOf.intValue() != 0) {
                    iDip2Px = numValueOf.intValue();
                } else {
                    iDip2Px = (int) UIUtils.dip2Px(this, 111.0f);
                }
                duxPopupNoticeConfig.setYOffset(iDip2Px + ((int) UIUtils.dip2Px(this, 12.0f)));
                iLiveDuxPopupNoticeShowDuxPopupNotice = iHostLiveOpenPlatformLJIJJ.showDuxPopupNotice(this, duxPopupNoticeConfig);
            }
            this.h = iLiveDuxPopupNoticeShowDuxPopupNotice;
            if (iLiveDuxPopupNoticeShowDuxPopupNotice != null) {
                iLiveDuxPopupNoticeShowDuxPopupNotice.show();
            }
            OpenPlatformContext openPlatformContextLIZ2 = X3().LIZ();
            if (openPlatformContextLIZ2 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo2 = Y3().e;
                if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
                    str3 = str;
                }
                anchorMiniAppAppLogContextService2.reportOpenExplainCardNotice(str3);
            }
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.i = true;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final void Z3(Intent intent) {
        ShelfInfo shelfInfo;
        PreviewShelfManagementViewModel previewShelfManagementViewModelY3 = Y3();
        if (intent != null) {
            shelfInfo = (ShelfInfo) intent.getParcelableExtra("key_shelf_info_data");
        } else {
            shelfInfo = null;
        }
        previewShelfManagementViewModelY3.cl1(shelfInfo);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = this.g.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity, X.InterfaceC1472510oJS
    public final void w3(AbstractC1472480oJP data) {
        OpenPlatformContext openPlatformContextLIZ;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        super.w3(data);
        if (C1472380oJF.LIZ[data.LIZIZ().ordinal()] == 1 && (openPlatformContextLIZ = X3().LIZ()) != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportCouponEntranceShow(str, "shelf_setting_page");
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity, X.InterfaceC1472510oJS
    public final void U(AbstractC1472480oJP data) {
        String str;
        String str2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        super.U(data);
        if (C1472380oJF.LIZ[data.LIZIZ().ordinal()] == 1) {
            PreviewShelfManagementViewModel previewShelfManagementViewModelY3 = Y3();
            previewShelfManagementViewModelY3.getClass();
            OpenPlatformContext openPlatformContextLIZ = previewShelfManagementViewModelY3.al1().LIZ();
            String str3 = "";
            if (openPlatformContextLIZ != null) {
                AnchorCouponContextService anchorCouponContextService = (AnchorCouponContextService) openPlatformContextLIZ.LIZIZ(AnchorCouponContextService.class);
                String[] strArr = new String[1];
                ShelfInfo shelfInfo = previewShelfManagementViewModelY3.d;
                if (shelfInfo == null || (shelfMicroAppInfo = shelfInfo.a) == null || (str2 = shelfMicroAppInfo.a) == null) {
                    str2 = "";
                }
                strArr[0] = str2;
                anchorCouponContextService.LJIIIIZZ(this, 2, CollectionsKt__CollectionsKt.arrayListOf(strArr));
            }
            OpenPlatformContext openPlatformContextLIZ2 = previewShelfManagementViewModelY3.al1().LIZ();
            if (openPlatformContextLIZ2 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo2 = previewShelfManagementViewModelY3.e;
                if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
                    str3 = str;
                }
                anchorMiniAppAppLogContextService.reportCouponEntranceClick(str3, "shelf_setting_page");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4(final kotlin.jvm.functions.Function0<kotlin.Unit> r9) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity.d4(kotlin.jvm.functions.Function0):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PreviewShelfManagementActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
