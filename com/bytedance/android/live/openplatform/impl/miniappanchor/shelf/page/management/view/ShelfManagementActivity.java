package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view;

import X.AbstractC1472480oJP;
import X.C071K;
import X.C08TS;
import X.C0XNL;
import X.C1472400oJH;
import X.C1472420oJJ;
import X.C1472430oJK;
import X.C1621630sBy;
import X.C1EVM;
import X.C289910BHu;
import X.C304930Bqa;
import X.InterfaceC1469380oEP;
import X.InterfaceC1472510oJS;
import X.InterfaceC549450La0;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS142S0100000_2;
import Y.AObjectS151S0100000_13;
import Y.AObjectS167S0100000_30;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapter;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.PrivateMsgSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public abstract class ShelfManagementActivity<T extends ShelfManagementViewModel> extends AppCompatActivity implements InterfaceC1472510oJS {
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ShelfManagementActivity) this, 604));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ShelfManagementActivity) this, 601));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ShelfManagementActivity) this, 602));
    public InterfaceC1469380oEP e;

    public abstract void Z3(Intent intent);

    public abstract T a4();

    public final ShelfManagementCardListAdapter W3() {
        return (ShelfManagementCardListAdapter) this.c.getValue();
    }

    public final InterfaceC1469380oEP X3() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.e;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    public final T Y3() {
        return (T) this.b.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivity", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void initView() {
        String str;
        ImageModel imageModel;
        List<String> urls;
        String str2;
        String str3;
        Y3().f.observe(this, new AObjectS151S0100000_13(this, 2));
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconDrawable(R.drawable.__res_0x7f086faa);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconVisibility(true);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnLeftIconClickListener(new ACListenerS40S0100000_2(this, 471));
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightIconDrawable(R.drawable.__res_0x7f086fc3);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightIconVisibility(true);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnRightIconClickListener(new ACListenerS67S0100000_30(this, 34));
        Y3().getClass();
        Integer numLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_SHELF_MANAGEMENT_ENTER_TIMES.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        String str4 = "";
        if (numLIZ.intValue() == 2) {
            OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a8bb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            openPlatformTitleBar.LIZIZ(this, 1, new C304930Bqa(strLJJIII, 0L, 0, 6));
            OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
                if (shelfMicroAppInfo == null || (str3 = shelfMicroAppInfo.a) == null) {
                    str3 = "";
                }
                anchorMiniAppAppLogContextService.reportPageShelfBubblePush(str3, "auto_bind_guide");
            }
        }
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.title_bar), new Runnable(this) { // from class: X.0oIy
            public CallbackRunnable _d_p;
            public final /* synthetic */ ShelfManagementActivity<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str5;
                if (C1470590oGM.LIZ.getValue().LJIJJ() == 1) {
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_LIVE_DATA_BUBBLE;
                    Boolean boolLIZ = pluginProperty.LIZ();
                    Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                    if (boolLIZ.booleanValue()) {
                        ShelfManagementActivity<T> shelfManagementActivity = this.a;
                        OpenPlatformTitleBar openPlatformTitleBar2 = (OpenPlatformTitleBar) shelfManagementActivity._$_findCachedViewById(R.id.title_bar);
                        String string = shelfManagementActivity.getString(R.string.__res_0x7f11a879);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        openPlatformTitleBar2.LIZIZ(shelfManagementActivity, 1, new C304930Bqa(string, PageSessionHandleDelay.DEFAULT, 0, 4));
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        OpenPlatformContext openPlatformContextLIZ2 = shelfManagementActivity.X3().LIZ();
                        if (openPlatformContextLIZ2 != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            ShelfMicroAppInfo shelfMicroAppInfo2 = shelfManagementActivity.Y3().e;
                            if (shelfMicroAppInfo2 == null || (str5 = shelfMicroAppInfo2.a) == null) {
                                str5 = "";
                            }
                            anchorMiniAppAppLogContextService2.reportPageShelfBubblePush(str5, "real_time_data_show");
                        }
                    }
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.cts)).setAdapter((RecyclerView.Adapter) this.d.getValue());
        ((RecyclerView) _$_findCachedViewById(R.id.cts)).setLayoutManager(new GridLayoutManager(this, 2));
        Y3().k.observe(this, new AObjectS151S0100000_13(this, 3));
        OpenPlatformContext openPlatformContextLIZ2 = X3().LIZ();
        if (openPlatformContextLIZ2 != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo2 = Y3().e;
            if (shelfMicroAppInfo2 != null && (str2 = shelfMicroAppInfo2.a) != null) {
                str4 = str2;
            }
            anchorMiniAppAppLogContextService2.reportMpShow(str4, "shelf_setting_page");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r50), new ACListenerS67S0100000_30(this, 35));
        HSImageView hSImageView = (HSImageView) _$_findCachedViewById(R.id.a1d);
        ShelfMicroAppInfo shelfMicroAppInfo3 = Y3().e;
        String str5 = null;
        if (shelfMicroAppInfo3 != null && (imageModel = shelfMicroAppInfo3.c) != null && (urls = imageModel.getUrls()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        } else {
            str = null;
        }
        ImageLoader.LJIIJ(hSImageView, str);
        TextView textView = (TextView) _$_findCachedViewById(R.id.a1k);
        ShelfMicroAppInfo shelfMicroAppInfo4 = Y3().e;
        if (shelfMicroAppInfo4 != null) {
            str5 = shelfMicroAppInfo4.b;
        }
        textView.setText(str5);
        ShelfManagementCardListAdapter shelfManagementCardListAdapterW3 = W3();
        C08TS c08ts = new C08TS(this) { // from class: X.0oIv
            public final /* synthetic */ ShelfManagementActivity<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C08TS
            public final void LIZ(ShelfCardInfo shelfCardInfo) {
                String str6;
                int iIntValue;
                Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
                OpenPlatformContext openPlatformContextLIZ3 = this.LIZ.X3().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = this.LIZ.Y3().e;
                    if (shelfMicroAppInfo5 == null || (str6 = shelfMicroAppInfo5.a) == null) {
                        str6 = "";
                    }
                    Integer value = this.LIZ.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    anchorMiniAppAppLogContextService3.reportShelfSettingPageOperate(str6, "click_set_card", iIntValue, -1);
                }
                ShelfManagementViewModel shelfManagementViewModelY3 = this.LIZ.Y3();
                shelfManagementViewModelY3.getClass();
                C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD_SETTING_DIALOG);
                c1470080oFXLIZIZ.LJIILL();
                C1473370oKq.LIZ(c1470080oFXLIZIZ, "explain_card_setting");
                OpenPlatformContext openPlatformContextLIZ4 = shelfManagementViewModelY3.al1().LIZ();
                if (openPlatformContextLIZ4 != null) {
                    ((ExplainCardSettingContextService) openPlatformContextLIZ4.LIZIZ(ExplainCardSettingContextService.class)).LJIIIIZZ(new ExplainCardSettingsInfo(shelfManagementViewModelY3.e, shelfCardInfo, null, true, true, ShelfInfo.MountType.UnsetMount.getValue(), null, null, -1));
                }
            }
        };
        shelfManagementCardListAdapterW3.getClass();
        shelfManagementCardListAdapterW3.b = c08ts;
        ShelfManagementCardListAdapter shelfManagementCardListAdapterW32 = W3();
        InterfaceC549450La0 interfaceC549450La0 = new InterfaceC549450La0(this) { // from class: X.0oJB
            public final /* synthetic */ ShelfManagementActivity<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC549450La0
            public final void LIZ(int i) {
                this.LIZ.Y3().Zk1(i, false);
            }

            @Override // X.InterfaceC549450La0
            public final void onSelected(int i) {
                this.LIZ.Y3().Zk1(i, true);
            }
        };
        shelfManagementCardListAdapterW32.getClass();
        shelfManagementCardListAdapterW32.c = interfaceC549450La0;
        ShelfManagementCardListAdapter shelfManagementCardListAdapterW33 = W3();
        ShelfManagementCardListAdapter.OnItemClickListener onItemClickListener = new ShelfManagementCardListAdapter.OnItemClickListener(this) { // from class: X.0oIu
            public final /* synthetic */ ShelfManagementActivity<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapter.OnItemClickListener
            public final void LIZ(ShelfCardInfo shelfCardInfo, ShelfManagementCardListAdapter.OnItemClickListener.ClickPosition clickPosition) {
                String strLJII;
                OpenPlatformContext openPlatformContextLIZ3;
                Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
                Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
                if (clickPosition == ShelfManagementCardListAdapter.OnItemClickListener.ClickPosition.REVIEW_REJECTED) {
                    LiveDialog.Builder builder = new LiveDialog.Builder(this.LIZ, 0);
                    builder.LIZ.LIZ = 4;
                    builder.LIZ.LIZJ = this.LIZ.getString(R.string.__res_0x7f11a906);
                    builder.LIZ.LIZLLL = shelfCardInfo.LJJIIJ();
                    builder.LIZJ(0, this.LIZ.getString(R.string.__res_0x7f11a905), new DialogInterface.OnClickListener() { // from class: X.0oIz
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.LIZLLL(0, true);
                    C297850BfA c297850BfA = builder.LIZ;
                    c297850BfA.LJIIJ = true;
                    c297850BfA.LJIIJJI = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.LIZ());
                    return;
                }
                ShelfManagementViewModel shelfManagementViewModelY3 = this.LIZ.Y3();
                shelfManagementViewModelY3.getClass();
                ShelfInfo shelfInfo = shelfManagementViewModelY3.d;
                if (shelfInfo != null && (openPlatformContextLIZ3 = shelfManagementViewModelY3.al1().LIZ()) != null) {
                    ((AnchorShelfContextService) openPlatformContextLIZ3.LIZIZ(AnchorShelfContextService.class)).copyShelfInfoTemp(shelfInfo);
                }
                C1469690oEu c1469690oEu = new C1469690oEu(shelfCardInfo.getSchema());
                String strLJJIJIIJI = shelfCardInfo.LJJIJIIJI();
                if (strLJJIJIIJI != null && (!StringsKt__StringsKt.isBlank(strLJJIJIIJI))) {
                    c1469690oEu.LJI(strLJJIJIIJI);
                }
                SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
                if (schemaInfoLIZJ == null || (strLJII = schemaInfoLIZJ.LJII()) == null) {
                    strLJII = "";
                }
                shelfManagementViewModelY3.al1().openMiniApp(strLJII, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "live", "preview", "solid_entrance", "live_take_page", "shelf_setting_page", null, null, null, false, false, null, 16320));
            }
        };
        shelfManagementCardListAdapterW33.getClass();
        shelfManagementCardListAdapterW33.e = onItemClickListener;
        ((RecyclerView) _$_findCachedViewById(R.id.x7b)).setAdapter(W3());
        ((RecyclerView) _$_findCachedViewById(R.id.x7b)).setLayoutManager(new LinearLayoutManager(this, 1, false));
        new ItemTouchHelper(new C1EVM(W3())).attachToRecyclerView((RecyclerView) _$_findCachedViewById(R.id.x7b));
        Y3().g.observe(this, new AObjectS151S0100000_13(this, 0));
        Y3().i.observe(this, new AObjectS151S0100000_13(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hfb), new ACListenerS67S0100000_30(this, 33));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xn1), new ACListenerS50S0100000_13(this, 1));
        Y3().j.observe(this, new AObjectS167S0100000_30(this, 59));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.g3_), new ACListenerS50S0100000_13(this, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.bqw), new View.OnClickListener(this) { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity.initView.16
            public final /* synthetic */ ShelfManagementActivity<T> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass16.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass16 anonymousClass16, View view) {
                List<ShelfCardInfo> value;
                ShelfCardInfo shelfCardInfo;
                String simpleName;
                String str6;
                anonymousClass16.getClass();
                LiveDialog.Builder builder = new LiveDialog.Builder(anonymousClass16.a, 7);
                ShelfManagementActivity<T> shelfManagementActivity = anonymousClass16.a;
                if (shelfManagementActivity.Y3().dl1()) {
                    builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a862);
                    if (((Boolean) shelfManagementActivity.Y3().c.getValue()).booleanValue()) {
                        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a861);
                    } else {
                        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a860);
                    }
                } else {
                    ShelfManagementViewModel shelfManagementViewModelY3 = shelfManagementActivity.Y3();
                    Boolean[] value2 = shelfManagementViewModelY3.j.getValue();
                    if (value2 != null) {
                        int length = value2.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = i2 + 1;
                            if (value2[i].booleanValue() && (value = shelfManagementViewModelY3.g.getValue()) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.getOrNull(value, i2)) != null && shelfCardInfo.getStatus() == 1) {
                                builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a865);
                                builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a864);
                                break;
                            } else {
                                i++;
                                i2 = i3;
                            }
                        }
                        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a863);
                    } else {
                        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a863);
                    }
                }
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a896);
                final ShelfManagementActivity<T> shelfManagementActivity2 = anonymousClass16.a;
                builder.LIZJ(0, strLJJIII2, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity.initView.16.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        List mutableList;
                        ShelfManagementViewModel shelfManagementViewModelY32 = shelfManagementActivity2.Y3();
                        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30((ShelfManagementActivity) shelfManagementActivity2, 603);
                        if (shelfManagementViewModelY32.dl1()) {
                            OpenPlatformContext openPlatformContextLIZ3 = shelfManagementViewModelY32.al1().LIZ();
                            if (openPlatformContextLIZ3 != null) {
                                ((AnchorShelfContextService) openPlatformContextLIZ3.LIZIZ(AnchorShelfContextService.class)).offShelf("all_delete", aLambdaS861S0100000_30);
                            }
                        } else {
                            ShelfInfo shelfInfo = shelfManagementViewModelY32.d;
                            if (shelfInfo != null) {
                                List<ShelfCardInfo> list = shelfInfo.b;
                                if (list != null) {
                                    ArrayList arrayList = new ArrayList();
                                    int i5 = 0;
                                    for (Object obj : list) {
                                        int i6 = i5 + 1;
                                        if (i5 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        Boolean[] value3 = shelfManagementViewModelY32.j.getValue();
                                        if (value3 != null && !value3[i5].booleanValue()) {
                                            arrayList.add(obj);
                                        }
                                        i5 = i6;
                                    }
                                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                                } else {
                                    mutableList = null;
                                }
                                shelfManagementViewModelY32.el1(ShelfInfo.LIZ(shelfInfo, null, mutableList, false, null, null, null, 1048573), aLambdaS861S0100000_30);
                            }
                        }
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a868), new ACListenerS554S0100000_30(anonymousClass16.a, 57));
                builder.LJ(16.0f);
                builder.LIZLLL(0, true);
                builder.LJII();
                OpenPlatformContext openPlatformContextLIZ3 = anonymousClass16.a.X3().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = anonymousClass16.a.Y3().e;
                    if (shelfMicroAppInfo5 == null || (str6 = shelfMicroAppInfo5.a) == null) {
                        str6 = "";
                    }
                    anchorMiniAppAppLogContextService3.reportExitBindPushShow(str6, "all_delete");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass16.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivity$initView$16", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivity$initView$16_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Y3().h.observe(this, new AObjectS142S0100000_2(this, 7));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Z3(intent);
    }

    @Override // X.InterfaceC1472510oJS
    public void w3(AbstractC1472480oJP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BusinessToolType businessToolTypeLIZIZ = data.LIZIZ();
        int[] iArr = C1472400oJH.LIZ;
        businessToolTypeLIZIZ.ordinal();
    }

    @Override // X.InterfaceC1472510oJS
    public void U(AbstractC1472480oJP data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1472400oJH.LIZ[data.LIZIZ().ordinal()] == 1 && (data instanceof C1472420oJJ)) {
            C1472430oJK c1472430oJK = PrivateMsgSettingDialog.Companion;
            ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            C1472420oJJ c1472420oJJ = (C1472420oJJ) data;
            String str2 = c1472420oJJ.LIZJ;
            boolean z = c1472420oJJ.LIZLLL;
            c1472430oJK.getClass();
            C1472430oJK.LIZ(this, str, z, str2);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        int iIntValue;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d379a);
        Y3().getClass();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_SHELF_MANAGEMENT_ENTER_TIMES;
        C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
        Z3(getIntent());
        if (getWindow() != null) {
            Window window = getWindow();
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
            getWindow().setStatusBarColor(C1621630sBy.LJ(R.color.__res_0x7f061dc6));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow())) | 8192);
        initView();
        Y3().getClass();
        Integer numLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        if (numLIZ.intValue() == 1) {
            ShelfManagementIntroduceDialog.Companion.getClass();
            ShelfManagementIntroduceDialog shelfManagementIntroduceDialog = new ShelfManagementIntroduceDialog();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            shelfManagementIntroduceDialog.show(supportFragmentManager, "ShelfManagementIntroduceDialog");
        }
        OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
            String str2 = "";
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            Integer value = Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            String stringExtra = getIntent().getStringExtra("click_source");
            if (stringExtra != null) {
                str2 = stringExtra;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageShow(str, iIntValue, str2, 0);
        }
    }
}
