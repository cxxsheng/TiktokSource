package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview;

import X.AbstractC1472480oJP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1461570o1o;
import X.C1469280oEF;
import X.C1470300oFt;
import X.C1472250oJ2;
import X.C1472300oJ7;
import X.C1472390oJG;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C268930AZc;
import X.C289910BHu;
import X.C304930Bqa;
import X.C639570Ow4;
import X.InterfaceC1469380oEP;
import Y.ACListenerS257S0200000_30;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModelV2;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class PreviewShelfManagementActivityV2 extends ShelfManagementActivityV2<C1472250oJ2> {
    public static final /* synthetic */ int k = 0;
    public final /* synthetic */ C639570Ow4 g = new C639570Ow4();
    public Map<Integer, View> h = new LinkedHashMap();
    public ILiveDuxPopupNotice i;
    public boolean j;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        a4();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2
    public final ShelfManagementViewModelV2 Z3() {
        return (ShelfManagementViewModelV2) ViewModelProviders.of(this).get(C1472250oJ2.class);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.g.LIZIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public PreviewShelfManagementActivityV2() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.f = interfaceC1469380oEP;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.j) {
            this.j = false;
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.b5v), new Runnable() { // from class: X.0oJR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c4();
                }
            });
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivityV2", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivityV2", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void a4() {
        ShelfInfo shelfInfo;
        List<ShelfCardInfo> list;
        String str;
        C1472250oJ2 c1472250oJ2Y3 = Y3();
        c1472250oJ2Y3.getClass();
        if (LivePluginProperties.LIVE_OPEN_PLATFORM_CHECK_DEFAULT_TITLE.LIZ().booleanValue() && (shelfInfo = c1472250oJ2Y3.d) != null && (list = shelfInfo.b) != null) {
            ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.b) == null) {
                str = "";
            }
            for (ShelfCardInfo shelfCardInfo : list) {
                String strLJI = shelfCardInfo.LJI();
                String strLJII = shelfCardInfo.LJII(str);
                for (ShelfCardInfo shelfCardInfo2 : list) {
                    if (shelfCardInfo != shelfCardInfo2 && Intrinsics.areEqual(strLJI, shelfCardInfo2.LJI()) && Intrinsics.areEqual(strLJII, shelfCardInfo2.LJII(str))) {
                        View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d3ad1, (ViewGroup) null);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dm)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a873));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uvg)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a872));
                        LiveDialog.Builder builder = new LiveDialog.Builder(this, 7);
                        builder.LIZ.LJFF = viewInflate;
                        builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11a87d), new ACListenerS257S0200000_30(viewInflate, this, 17));
                        builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a868), new DialogInterface.OnClickListener() { // from class: X.0oJU
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        });
                        builder.LJ(16.0f);
                        builder.LIZLLL(0, true);
                        builder.LJII();
                        return;
                    }
                }
            }
        }
        Y3().jl1(this);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2
    public final void initView() {
        super.initView();
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconDrawable(R.drawable.__res_0x7f086faa);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnLeftIconClickListener(new ACListenerS67S0100000_30(this, 40));
        _$_findCachedViewById(R.id.yyq).setVisibility(0);
        _$_findCachedViewById(R.id.g3_).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yyq), new ACListenerS67S0100000_30(this, 41));
        Y3().j.observe(this, new AObjectS167S0100000_30(this, 60));
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1470300oFt.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableLJFF = KtExtensionKt.LJFF(observableLIZIZ, new ALambdaS914S0100000_30(this, 919));
        Intrinsics.checkNotNullParameter(disposableLJFF, "<this>");
        this.g.LIZ(disposableLJFF);
        Observable observableLIZIZ2 = RxBus.LIZJ().LIZIZ(C1461570o1o.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ2, "register(...)");
        Disposable disposableLJFF2 = KtExtensionKt.LJFF(observableLIZIZ2, new ALambdaS914S0100000_30(this, 920));
        Intrinsics.checkNotNullParameter(disposableLJFF2, "<this>");
        this.g.LIZ(disposableLJFF2);
    }

    public final void c4() {
        String str;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        int iDip2Px;
        String str2;
        if (X3().getCoexistComponent() == 0 && !X3().getMemoryStatus().LIZJ()) {
            ILiveDuxPopupNotice iLiveDuxPopupNotice = this.i;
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
                duxPopupNoticeConfig.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(54));
                duxPopupNoticeConfig.setLeftTitle(getString(R.string.__res_0x7f11a8ee));
                duxPopupNoticeConfig.setLeftSubTitle(getString(R.string.__res_0x7f11a8ed));
                duxPopupNoticeConfig.setUseButtonStyleAtEnd(true);
                duxPopupNoticeConfig.setRightTitle(getString(R.string.__res_0x7f11a8ec));
                duxPopupNoticeConfig.setRightTextAttrs(new ALambdaS914S0100000_30(this, 921));
                duxPopupNoticeConfig.setRightIconAttrs(new ALambdaS888S0100000_4(this, 35));
                duxPopupNoticeConfig.setEnableAutoDismiss(false);
                duxPopupNoticeConfig.setHideCallback(new DuxPopupNoticeConfig.HideCallback() { // from class: X.0oJ5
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
            this.i = iLiveDuxPopupNoticeShowDuxPopupNotice;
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

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.j = true;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2
    public final View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewFindViewById = this.h.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.h.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2, X.InterfaceC1472510oJS
    public final void w3(AbstractC1472480oJP data) {
        OpenPlatformContext openPlatformContextLIZ;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        super.w3(data);
        if (C1472390oJG.LIZ[data.LIZIZ().ordinal()] == 1 && (openPlatformContextLIZ = X3().LIZ()) != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportCouponEntranceShow(str, "shelf_setting_page");
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2, X.InterfaceC1472510oJS
    public final void U(AbstractC1472480oJP data) {
        String str;
        String str2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        super.U(data);
        if (C1472390oJG.LIZ[data.LIZIZ().ordinal()] == 1) {
            C1472250oJ2 c1472250oJ2Y3 = Y3();
            c1472250oJ2Y3.getClass();
            OpenPlatformContext openPlatformContextLIZ = c1472250oJ2Y3.cl1().LIZ();
            String str3 = "";
            if (openPlatformContextLIZ != null) {
                AnchorCouponContextService anchorCouponContextService = (AnchorCouponContextService) openPlatformContextLIZ.LIZIZ(AnchorCouponContextService.class);
                String[] strArr = new String[1];
                ShelfInfo shelfInfo = c1472250oJ2Y3.d;
                if (shelfInfo == null || (shelfMicroAppInfo = shelfInfo.a) == null || (str2 = shelfMicroAppInfo.a) == null) {
                    str2 = "";
                }
                strArr[0] = str2;
                anchorCouponContextService.LJIIIIZZ(this, 2, CollectionsKt__CollectionsKt.arrayListOf(strArr));
            }
            OpenPlatformContext openPlatformContextLIZ2 = c1472250oJ2Y3.cl1().LIZ();
            if (openPlatformContextLIZ2 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo2 = c1472250oJ2Y3.e;
                if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
                    str3 = str;
                }
                anchorMiniAppAppLogContextService.reportCouponEntranceClick(str3, "shelf_setting_page");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PreviewShelfManagementActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
