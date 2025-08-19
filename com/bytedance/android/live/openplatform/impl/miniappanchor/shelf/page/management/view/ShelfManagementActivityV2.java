package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view;

import X.AbstractC1472480oJP;
import X.C071K;
import X.C0XNL;
import X.C1439540nSH;
import X.C1472240oJ1;
import X.C1472410oJI;
import X.C1472420oJJ;
import X.C1472430oJK;
import X.C1473370oKq;
import X.C1621630sBy;
import X.C1EVM;
import X.C289910BHu;
import X.C304930Bqa;
import X.InterfaceC1469380oEP;
import X.InterfaceC1472140oIr;
import X.InterfaceC1472150oIs;
import X.InterfaceC1472510oJS;
import X.InterfaceC290340BJl;
import X.InterfaceC304980Bqf;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS142S0100000_2;
import Y.AObjectS146S0100000_6;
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
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardMoreDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.PrivateMsgSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModelV2;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public abstract class ShelfManagementActivityV2<T extends ShelfManagementViewModelV2> extends AppCompatActivity implements InterfaceC1472510oJS {
    public Map<Integer, View> a = new LinkedHashMap();
    public final long b = System.currentTimeMillis();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ShelfManagementActivityV2) this, 608));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ShelfManagementActivityV2) this, 605));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ShelfManagementActivityV2) this, 606));
    public InterfaceC1469380oEP f;

    public abstract T Z3();

    public final ShelfManagementCardListAdapterV2 W3() {
        return (ShelfManagementCardListAdapterV2) this.d.getValue();
    }

    public final InterfaceC1469380oEP X3() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.f;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    public final T Y3() {
        return (T) this.c.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivityV2", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String str;
        super.onDestroy();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageStayDuration(str, jCurrentTimeMillis);
        }
    }

    public void initView() {
        String str;
        String str2;
        ImageModel imageModel;
        List<String> urls;
        String str3;
        String str4;
        Y3().f.observe(this, new AObjectS146S0100000_6(this, 57));
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconDrawable(R.drawable.__res_0x7f086faa);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconVisibility(true);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnLeftIconClickListener(new ACListenerS40S0100000_2(this, 472));
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightIconDrawable(R.drawable.__res_0x7f086fc3);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightIconVisibility(true);
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnRightIconClickListener(new ACListenerS67S0100000_30(this, 36));
        Y3().getClass();
        Integer numLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_SHELF_MANAGEMENT_ENTER_TIMES.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int i = 2;
        if (numLIZ.intValue() == 2) {
            OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a8bb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            openPlatformTitleBar.LIZIZ(this, 1, new C304930Bqa(strLJJIII, 0L, 0, 6));
            OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo = Y3().e;
                if (shelfMicroAppInfo == null || (str4 = shelfMicroAppInfo.a) == null) {
                    str4 = "";
                }
                anchorMiniAppAppLogContextService.reportPageShelfBubblePush(str4, "auto_bind_guide");
            }
        }
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.title_bar), new Runnable(this) { // from class: X.0oIx
            public CallbackRunnable _d_p;
            public final /* synthetic */ ShelfManagementActivityV2<T> a;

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
                        ShelfManagementActivityV2<T> shelfManagementActivityV2 = this.a;
                        OpenPlatformTitleBar openPlatformTitleBar2 = (OpenPlatformTitleBar) shelfManagementActivityV2._$_findCachedViewById(R.id.title_bar);
                        String string = shelfManagementActivityV2.getString(R.string.__res_0x7f11a879);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        openPlatformTitleBar2.LIZIZ(shelfManagementActivityV2, 1, new C304930Bqa(string, PageSessionHandleDelay.DEFAULT, 0, 4));
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        OpenPlatformContext openPlatformContextLIZ2 = shelfManagementActivityV2.X3().LIZ();
                        if (openPlatformContextLIZ2 != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            ShelfMicroAppInfo shelfMicroAppInfo2 = shelfManagementActivityV2.Y3().e;
                            if (shelfMicroAppInfo2 == null || (str5 = shelfMicroAppInfo2.a) == null) {
                                str5 = "";
                            }
                            anchorMiniAppAppLogContextService2.reportPageShelfBubblePush(str5, "real_time_data_show");
                        }
                    }
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.cts)).setAdapter((RecyclerView.Adapter) this.e.getValue());
        ((RecyclerView) _$_findCachedViewById(R.id.cts)).setLayoutManager(new GridLayoutManager(this, 2));
        Y3().i.observe(this, new AObjectS146S0100000_6(this, 58));
        OpenPlatformContext openPlatformContextLIZ2 = X3().LIZ();
        if (openPlatformContextLIZ2 != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo2 = Y3().e;
            if (shelfMicroAppInfo2 == null || (str3 = shelfMicroAppInfo2.a) == null) {
                str3 = "";
            }
            anchorMiniAppAppLogContextService2.reportMpShow(str3, "shelf_setting_page");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r50), new ACListenerS67S0100000_30(this, 37));
        HSImageView hSImageView = (HSImageView) _$_findCachedViewById(R.id.a1d);
        ShelfMicroAppInfo shelfMicroAppInfo3 = Y3().e;
        if (shelfMicroAppInfo3 != null && (imageModel = shelfMicroAppInfo3.c) != null && (urls = imageModel.getUrls()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        } else {
            str = null;
        }
        ImageLoader.LJIIJ(hSImageView, str);
        TextView textView = (TextView) _$_findCachedViewById(R.id.a1k);
        ShelfMicroAppInfo shelfMicroAppInfo4 = Y3().e;
        if (shelfMicroAppInfo4 != null) {
            str2 = shelfMicroAppInfo4.b;
        } else {
            str2 = null;
        }
        textView.setText(str2);
        ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2W3 = W3();
        InterfaceC1472150oIs interfaceC1472150oIs = new InterfaceC1472150oIs(this) { // from class: X.0oIw
            public final /* synthetic */ ShelfManagementActivityV2<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1472150oIs
            public final void LIZ(ShelfCardInfo shelfCardInfo, int i2) {
                String str5;
                int iIntValue;
                Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
                OpenPlatformContext openPlatformContextLIZ3 = this.LIZ.X3().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = this.LIZ.Y3().e;
                    if (shelfMicroAppInfo5 == null || (str5 = shelfMicroAppInfo5.a) == null) {
                        str5 = "";
                    }
                    Integer value = this.LIZ.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    anchorMiniAppAppLogContextService3.reportShelfSettingPageOperate(str5, "click_set_card", iIntValue, -1);
                }
                this.LIZ.Y3().bl1(shelfCardInfo, i2);
            }
        };
        shelfManagementCardListAdapterV2W3.getClass();
        shelfManagementCardListAdapterV2W3.c = interfaceC1472150oIs;
        ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2W32 = W3();
        InterfaceC290340BJl interfaceC290340BJl = new InterfaceC290340BJl(this) { // from class: X.0oJC
            public final /* synthetic */ ShelfManagementActivityV2<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC290340BJl
            public final void LIZ(int i2) {
                this.LIZ.Y3().al1(i2, false);
            }

            @Override // X.InterfaceC290340BJl
            public final void onSelected(int i2) {
                this.LIZ.Y3().al1(i2, true);
            }
        };
        shelfManagementCardListAdapterV2W32.getClass();
        shelfManagementCardListAdapterV2W32.d = interfaceC290340BJl;
        ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2W33 = W3();
        InterfaceC1472140oIr interfaceC1472140oIr = new InterfaceC1472140oIr(this) { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2.initView.9
            public final /* synthetic */ ShelfManagementActivityV2<T> LIZ;

            @Override // X.InterfaceC1472140oIr
            public final void LIZ() {
            }

            @Override // X.InterfaceC1472140oIr
            public final void LJ() {
                ShelfManagementViewModelV2 shelfManagementViewModelV2Y3 = this.LIZ.Y3();
                List<C1472240oJ1> list = this.LIZ.W3().h;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1472240oJ1) it.next()).LIZ);
                }
                ShelfManagementViewModelV2.il1(shelfManagementViewModelV2Y3, arrayList, new ALambdaS837S0100000_6((ShelfManagementActivityV2) this.LIZ, 164));
            }

            @Override // X.InterfaceC1472140oIr
            public final void LIZJ() {
                String str5;
                int iIntValue;
                OpenPlatformContext openPlatformContextLIZ3 = this.LIZ.X3().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = this.LIZ.Y3().e;
                    if (shelfMicroAppInfo5 == null || (str5 = shelfMicroAppInfo5.a) == null) {
                        str5 = "";
                    }
                    Integer value = this.LIZ.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    anchorMiniAppAppLogContextService3.reportShelfSettingPageOperate(str5, "long_press_card", iIntValue, -1);
                }
            }

            {
                this.LIZ = this;
            }
        };
        shelfManagementCardListAdapterV2W33.getClass();
        shelfManagementCardListAdapterV2W33.e = interfaceC1472140oIr;
        ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2W34 = W3();
        ShelfManagementCardListAdapterV2.OnItemClickListener onItemClickListener = new ShelfManagementCardListAdapterV2.OnItemClickListener(this) { // from class: X.0oIt
            public final /* synthetic */ ShelfManagementActivityV2<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2.OnItemClickListener
            public final void LIZ(ShelfCardInfo shelfCardInfo, ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition clickPosition, int i2) {
                String strLJII;
                OpenPlatformContext openPlatformContextLIZ3;
                String str5;
                Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
                Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
                int iIntValue = 0;
                if (clickPosition == ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition.REVIEW_REJECTED) {
                    LiveDialog.Builder builder = new LiveDialog.Builder(this.LIZ, 0);
                    builder.LIZ.LIZ = 4;
                    builder.LIZ.LIZJ = this.LIZ.getString(R.string.__res_0x7f11a906);
                    builder.LIZ.LIZLLL = shelfCardInfo.LJJIII();
                    builder.LIZJ(0, this.LIZ.getString(R.string.__res_0x7f11a905), new DialogInterface.OnClickListener() { // from class: X.0oJ0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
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
                String str6 = "";
                if (clickPosition == ShelfManagementCardListAdapterV2.OnItemClickListener.ClickPosition.MORE) {
                    C1461610o1s c1461610o1s = ShelfManagementCardMoreDialog.Companion;
                    AppCompatActivity activity = this.LIZ;
                    c1461610o1s.getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    ShelfManagementCardMoreDialog shelfManagementCardMoreDialog = new ShelfManagementCardMoreDialog();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("card_info", shelfCardInfo);
                    bundle.putInt("card_position", i2);
                    shelfManagementCardMoreDialog.setArguments(bundle);
                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    shelfManagementCardMoreDialog.show(supportFragmentManager, "ShelfManagementMoreDialog");
                    OpenPlatformContext openPlatformContextLIZ4 = this.LIZ.X3().LIZ();
                    if (openPlatformContextLIZ4 == null) {
                        return;
                    }
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ4.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = this.LIZ.Y3().e;
                    if (shelfMicroAppInfo5 != null && (str5 = shelfMicroAppInfo5.a) != null) {
                        str6 = str5;
                    }
                    Integer value = this.LIZ.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    }
                    anchorMiniAppAppLogContextService3.reportShelfSettingPageOperate(str6, "click_more", iIntValue, this.LIZ.Y3().el1());
                    return;
                }
                ShelfManagementViewModelV2 shelfManagementViewModelV2Y3 = this.LIZ.Y3();
                shelfManagementViewModelV2Y3.getClass();
                ShelfInfo shelfInfo = shelfManagementViewModelV2Y3.d;
                if (shelfInfo != null && (openPlatformContextLIZ3 = shelfManagementViewModelV2Y3.cl1().LIZ()) != null) {
                    ((AnchorShelfContextService) openPlatformContextLIZ3.LIZIZ(AnchorShelfContextService.class)).copyShelfInfoTemp(shelfInfo);
                }
                C1469690oEu c1469690oEu = new C1469690oEu(shelfCardInfo.getSchema());
                String strLJJIJIIJI = shelfCardInfo.LJJIJIIJI();
                if (strLJJIJIIJI != null && (!StringsKt__StringsKt.isBlank(strLJJIJIIJI))) {
                    c1469690oEu.LJI(strLJJIJIIJI);
                }
                SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
                if (schemaInfoLIZJ != null && (strLJII = schemaInfoLIZJ.LJII()) != null) {
                    str6 = strLJII;
                }
                shelfManagementViewModelV2Y3.cl1().openMiniApp(str6, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "live", "preview", "solid_entrance", "live_take_page", "shelf_setting_page", null, null, null, false, false, null, 16320));
            }
        };
        shelfManagementCardListAdapterV2W34.getClass();
        shelfManagementCardListAdapterV2W34.f = onItemClickListener;
        ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2W35 = W3();
        InterfaceC304980Bqf interfaceC304980Bqf = new InterfaceC304980Bqf(this) { // from class: X.0oJ6
            public final /* synthetic */ ShelfManagementActivityV2<T> LIZ;

            @Override // X.InterfaceC304980Bqf
            public final void LIZ() {
                String str5;
                OpenPlatformContext openPlatformContextLIZ3 = this.LIZ.X3().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = this.LIZ.Y3().e;
                    if (shelfMicroAppInfo5 == null || (str5 = shelfMicroAppInfo5.a) == null) {
                        str5 = "";
                    }
                    anchorMiniAppAppLogContextService3.reportPageShelfBubblePush(str5, "sell_point_guide");
                }
            }

            {
                this.LIZ = this;
            }
        };
        shelfManagementCardListAdapterV2W35.getClass();
        shelfManagementCardListAdapterV2W35.g = interfaceC304980Bqf;
        ((RecyclerView) _$_findCachedViewById(R.id.x7b)).setAdapter(W3());
        ((RecyclerView) _$_findCachedViewById(R.id.x7b)).setLayoutManager(new LinearLayoutManager(this, 1, false));
        new ItemTouchHelper(new C1EVM(W3())).attachToRecyclerView((RecyclerView) _$_findCachedViewById(R.id.x7b));
        Y3().g.observe(this, new AObjectS146S0100000_6(this, 56));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xn1), new ACListenerS43S0100000_6(this, 211));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.bqw), new View.OnClickListener(this) { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2.initView.14
            public final /* synthetic */ ShelfManagementActivityV2<T> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass14.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass14 anonymousClass14, View view) {
                String str5;
                anonymousClass14.getClass();
                LiveDialog.Builder builder = new LiveDialog.Builder(anonymousClass14.a, 7);
                ShelfManagementActivityV2<T> shelfManagementActivityV2 = anonymousClass14.a;
                String simpleName = null;
                if (shelfManagementActivityV2.Y3().fl1()) {
                    builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a862);
                    builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a861);
                } else {
                    List<C1472240oJ1> value = shelfManagementActivityV2.Y3().g.getValue();
                    if (value != null) {
                        Iterator<T> it = value.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            C1472240oJ1 c1472240oJ1 = (C1472240oJ1) next;
                            if (c1472240oJ1.LIZIZ && c1472240oJ1.LIZ.getStatus() == 1) {
                                if (next != null) {
                                    builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a865);
                                    builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a864);
                                }
                            }
                        }
                        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a863);
                    } else {
                        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a863);
                    }
                }
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a896);
                final ShelfManagementActivityV2<T> shelfManagementActivityV22 = anonymousClass14.a;
                builder.LIZJ(0, strLJJIII2, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2.initView.14.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        String str6;
                        int iIntValue;
                        OpenPlatformContext openPlatformContextLIZ3 = shelfManagementActivityV22.X3().LIZ();
                        if (openPlatformContextLIZ3 != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            ShelfMicroAppInfo shelfMicroAppInfo5 = shelfManagementActivityV22.Y3().e;
                            if (shelfMicroAppInfo5 == null || (str6 = shelfMicroAppInfo5.a) == null) {
                                str6 = "";
                            }
                            Integer value2 = shelfManagementActivityV22.Y3().f.getValue();
                            if (value2 != null) {
                                iIntValue = value2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            anchorMiniAppAppLogContextService3.reportShelfSettingPageOperate(str6, "click_delete_page", iIntValue, shelfManagementActivityV22.Y3().el1());
                        }
                        shelfManagementActivityV22.Y3().Zk1(new ALambdaS861S0100000_30((ShelfManagementActivityV2) shelfManagementActivityV22, 607));
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a868), new ACListenerS554S0100000_30(anonymousClass14.a, 58));
                builder.LJ(16.0f);
                builder.LIZLLL(0, true);
                builder.LJII();
                OpenPlatformContext openPlatformContextLIZ3 = anonymousClass14.a.X3().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService3 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo5 = anonymousClass14.a.Y3().e;
                    if (shelfMicroAppInfo5 == null || (str5 = shelfMicroAppInfo5.a) == null) {
                        str5 = "";
                    }
                    anchorMiniAppAppLogContextService3.reportExitBindPushShow(str5, "all_delete");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass14.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivityV2$initView$14", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivityV2$initView$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Y3().h.observe(this, new AObjectS142S0100000_2(this, 8));
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.b5v), new Runnable(this) { // from class: X.0oJA
            public CallbackRunnable _d_p;
            public final /* synthetic */ ShelfManagementActivityV2<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y3().hl1();
            }
        });
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE).LJIIL(null, "view_created");
        OpenPlatformContext openPlatformContextLIZ3 = X3().LIZ();
        if (openPlatformContextLIZ3 == null || !openPlatformContextLIZ3.LJ()) {
            i = 1;
        }
        C1439540nSH.LIZLLL(1, i, 3, "", "");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Y3().initData();
    }

    @Override // X.InterfaceC1472510oJS
    public void w3(AbstractC1472480oJP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BusinessToolType businessToolTypeLIZIZ = data.LIZIZ();
        int[] iArr = C1472410oJI.LIZ;
        businessToolTypeLIZIZ.ordinal();
    }

    @Override // X.InterfaceC1472510oJS
    public void U(AbstractC1472480oJP data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1472410oJI.LIZ[data.LIZIZ().ordinal()] == 1 && (data instanceof C1472420oJJ)) {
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
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d379b);
        Y3().getClass();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_SHELF_MANAGEMENT_ENTER_TIMES;
        C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
        getIntent();
        Y3().initData();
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
            int i = 0;
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            String stringExtra = getIntent().getStringExtra("click_source");
            if (stringExtra != null) {
                str2 = stringExtra;
            }
            List<C1472240oJ1> value2 = Y3().g.getValue();
            if (value2 != null && (!(value2 instanceof Collection) || !value2.isEmpty())) {
                Iterator<T> it = value2.iterator();
                while (it.hasNext()) {
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(((C1472240oJ1) it.next()).LIZ.LIZIZ()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageShow(str, iIntValue, str2, i);
        }
    }
}
