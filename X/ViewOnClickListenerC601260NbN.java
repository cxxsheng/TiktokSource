package X;

import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.entity.ServiceEntryInfo;
import com.bytedance.android.shopping.store.home.entity.ShopCommitIMResponse;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0NbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC601260NbN extends PopupWindow implements View.OnClickListener {
    public static final String f;
    public final Activity a;
    public final View b;
    public ECStoreViewModel c;
    public int d;
    public final IECShareHostService e;

    static {
        String str;
        if (ECAppInfoService.INSTANCE.isDyLite()) {
            str = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall_awemelite%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dpersonal_homepage%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&web_bg_color=ffffff&show_back=0&inject_config_channel=ecom_mall_awemelite&inject_scene=default&enable_latch=1";
        } else {
            str = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-ecom-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fecom%2Flynx%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dpersonal_homepage%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1";
        }
        f = str;
    }

    public static View LIZLLL(View view) {
        if (view.getParent() instanceof View) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return LIZLLL((View) parent);
        }
        return view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC601260NbN.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(View anchor) {
        boolean z;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, anchor, this.d, 0, 8388613);
        View contentView = getContentView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.g_i_res_0x7f0a32b7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        ECStoreViewModel eCStoreViewModel = null;
        if (z) {
            ECStoreViewModel eCStoreViewModel2 = this.c;
            if (eCStoreViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCStoreViewModel2 = null;
            }
            eCStoreViewModel2.doEventAction("show_consultation", TuplesKt.to("click_area", "menu"));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.g_l_res_0x7f0a32ba);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
            ECStoreViewModel eCStoreViewModel3 = this.c;
            if (eCStoreViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCStoreViewModel3 = null;
            }
            eCStoreViewModel3.doEventAction("show_order_entrance", TuplesKt.to("click_area", "menu"));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.g_h_res_0x7f0a32b6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
            ECStoreViewModel eCStoreViewModel4 = this.c;
            if (eCStoreViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCStoreViewModel4 = null;
            }
            eCStoreViewModel4.doEventAction("show_cart_entrance", TuplesKt.to("click_area", "menu"));
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.g_n_res_0x7f0a32bc).getVisibility() == 0) {
            ECStoreViewModel eCStoreViewModel5 = this.c;
            if (eCStoreViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                eCStoreViewModel = eCStoreViewModel5;
            }
            eCStoreViewModel.doEventAction("show_share_entrance", TuplesKt.to("click_area", "menu"));
        }
    }

    public final void LIZJ(ECStoreViewModel viewModel) throws Resources.NotFoundException {
        boolean z;
        C600060NYr c600060NYr;
        StoreCartEntryConfig storeCartEntryConfig;
        String jumpUrl;
        C600060NYr c600060NYr2;
        ServiceEntryInfo serviceEntryInfo;
        String schema;
        C600060NYr c600060NYr3;
        ServiceEntryInfo serviceEntryInfo2;
        ECUrlModel icon;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.c = viewModel;
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable());
        Boolean boolValueOf = null;
        Context contextPluginContext = PluginResourcesKt.pluginContext(this.a, true);
        this.d = contextPluginContext.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07055b);
        final int dimensionPixelSize = contextPluginContext.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07055d);
        setWidth((this.d * 2) + dimensionPixelSize);
        setHeight(-2);
        View viewInflate = PluginResourcesKt.inflate(contextPluginContext, R.layout.__res_0x7f0d0eb9, null, false);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_g_res_0x7f0a32b5);
        linearLayout.setShowDividers(2);
        linearLayout.setDividerDrawable(new ColorDrawable() { // from class: X.08jD
            @Override // android.graphics.drawable.Drawable
            public final int getIntrinsicWidth() {
                return dimensionPixelSize;
            }

            @Override // android.graphics.drawable.Drawable
            public final int getIntrinsicHeight() {
                return C357840Dtj.LIZIZ(Float.valueOf(0.5f));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(521541667);
            }
        });
        GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_j_res_0x7f0a32b8);
        ECStoreViewModel eCStoreViewModel = this.c;
        if (eCStoreViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCStoreViewModel = null;
        }
        C0NXQ value = eCStoreViewModel.f7288m.getValue();
        if (value != null && (c600060NYr3 = value.LJ) != null && (serviceEntryInfo2 = c600060NYr3.LJII) != null && (icon = serviceEntryInfo2.getIcon()) != null) {
            Intrinsics.checkNotNull(genericDraweeView);
            ImageHelper.LIZIZ(genericDraweeView, icon, null, null, null, null, null);
        } else {
            genericDraweeView.setBackgroundResource(R.drawable.__res_0x7f081a7a);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_i_res_0x7f0a32b7);
        ECStoreViewModel eCStoreViewModel2 = this.c;
        if (eCStoreViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCStoreViewModel2 = null;
        }
        C0NXQ value2 = eCStoreViewModel2.f7288m.getValue();
        if (value2 != null && (c600060NYr2 = value2.LJ) != null && (serviceEntryInfo = c600060NYr2.LJII) != null && (schema = serviceEntryInfo.getSchema()) != null && C337620D5h.LIZJ(schema)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_l_res_0x7f0a32ba);
        if (ECAppInfoService.INSTANCE.isHuoshan()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_k_res_0x7f0a32b9);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_h_res_0x7f0a32b6);
        ECStoreViewModel eCStoreViewModel3 = this.c;
        if (eCStoreViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCStoreViewModel3 = null;
        }
        C0NXQ value3 = eCStoreViewModel3.f7288m.getValue();
        if (value3 != null && (c600060NYr = value3.LJ) != null && (storeCartEntryConfig = c600060NYr.LIZLLL) != null && (jumpUrl = storeCartEntryConfig.getJumpUrl()) != null && !StringsKt__StringsKt.isBlank(jumpUrl)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_n_res_0x7f0a32bc);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, this);
        IECShareHostService iECHostShareService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostShareService();
        if (iECHostShareService != null) {
            boolValueOf = Boolean.valueOf(iECHostShareService.isShareEnable());
        }
        if (!C337620D5h.LJIIIIZZ(boolValueOf)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_n_res_0x7f0a32bc).setVisibility(8);
        }
        setContentView(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC601260NbN(Activity activity, View rootView) {
        IECShareHostService iECHostShareService;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = activity;
        this.b = rootView;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iECHostShareService = iEShoppingHostService.getIECHostShareService();
        } else {
            iECHostShareService = null;
        }
        this.e = iECHostShareService;
    }

    public static void LIZ(ViewOnClickListenerC601260NbN viewOnClickListenerC601260NbN, View v) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Observable observableIo2main;
        Disposable disposableSubscribe;
        JSONObject json;
        C600060NYr c600060NYr;
        StoreCartEntryConfig storeCartEntryConfig;
        String jumpUrl;
        C600060NYr c600060NYr2;
        String str;
        String str2;
        C600060NYr c600060NYr3;
        String string;
        C600060NYr c600060NYr4;
        ServiceEntryInfo serviceEntryInfo;
        String schema;
        viewOnClickListenerC601260NbN.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId())) {
            ECStoreViewModel eCStoreViewModel = viewOnClickListenerC601260NbN.c;
            if (eCStoreViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCStoreViewModel = null;
            }
            if (!eCStoreViewModel.f.isPreview()) {
                int id = v.getId();
                if (id == R.id.g_i_res_0x7f0a32b7) {
                    ECStoreViewModel eCStoreViewModel2 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel2 = null;
                    }
                    eCStoreViewModel2.H2 = true;
                    ECStoreViewModel eCStoreViewModel3 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel3 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[9];
                    pairArr[0] = TuplesKt.to("click_area", "menu");
                    ECStoreViewModel eCStoreViewModel4 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel4 = null;
                    }
                    pairArr[1] = TuplesKt.to("author_id", eCStoreViewModel4.f.getStoreAccountParam().getUserId());
                    ECStoreViewModel eCStoreViewModel5 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel5 = null;
                    }
                    pairArr[2] = TuplesKt.to("sec_author_id", eCStoreViewModel5.f.getStoreAccountParam().getSecUserId());
                    ECStoreViewModel eCStoreViewModel6 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel6 = null;
                    }
                    pairArr[3] = TuplesKt.to("shop_id", eCStoreViewModel6.f.getShopId());
                    ECStoreViewModel eCStoreViewModel7 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel7 = null;
                    }
                    pairArr[4] = TuplesKt.to("sec_shop_id", eCStoreViewModel7.f.getSecShopId());
                    ECStoreViewModel eCStoreViewModel8 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel8 = null;
                    }
                    pairArr[5] = TuplesKt.to("entrance_location", eCStoreViewModel8.f.getEntranceLocation());
                    ECStoreViewModel eCStoreViewModel9 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel9 = null;
                    }
                    Integer followStatus = eCStoreViewModel9.f.getFollowStatus();
                    if (followStatus != null) {
                        string = followStatus.toString();
                    } else {
                        string = null;
                    }
                    pairArr[6] = TuplesKt.to("follow_status", string);
                    pairArr[7] = TuplesKt.to("page_name", "store_page");
                    pairArr[8] = TuplesKt.to("store_type", "shop");
                    eCStoreViewModel3.doEventAction("click_consultation", pairArr);
                    ECStoreViewModel eCStoreViewModel10 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel10 = null;
                    }
                    C0NXQ value = eCStoreViewModel10.f7288m.getValue();
                    if (value != null && (c600060NYr4 = value.LJ) != null && (serviceEntryInfo = c600060NYr4.LJII) != null && (schema = serviceEntryInfo.getSchema()) != null && StringUtilsKt.isNonNullOrEmpty(schema)) {
                        ECRouterService.INSTANCE.openSchema(viewOnClickListenerC601260NbN.a, schema);
                    }
                } else if (id == R.id.g_l_res_0x7f0a32ba) {
                    ECStoreViewModel eCStoreViewModel11 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel11 = null;
                    }
                    eCStoreViewModel11.H2 = true;
                    ECStoreViewModel eCStoreViewModel12 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel12 = null;
                    }
                    C0NXQ value2 = eCStoreViewModel12.f7288m.getValue();
                    if (value2 != null && (c600060NYr3 = value2.LJ) != null) {
                        str2 = c600060NYr3.LJI;
                    } else {
                        str2 = null;
                    }
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2);
                    if (strTakeIfNotEmpty == null) {
                        strTakeIfNotEmpty = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getOrderSchema();
                    }
                    String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(strTakeIfNotEmpty);
                    if (strTakeIfNotEmpty2 == null) {
                        strTakeIfNotEmpty2 = f;
                    }
                    PageFinder pageFinderVia = PageFinder.via(viewOnClickListenerC601260NbN.b);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    String strLIZ = C605970Niy.LIZ(null, pageFinderVia, strTakeIfNotEmpty2, "a1.b6269.c5887.d3813");
                    if (strLIZ != null) {
                        ECRouterService.INSTANCE.openSchema(viewOnClickListenerC601260NbN.a, strLIZ);
                        ECStoreViewModel eCStoreViewModel13 = viewOnClickListenerC601260NbN.c;
                        if (eCStoreViewModel13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            eCStoreViewModel13 = null;
                        }
                        eCStoreViewModel13.doEventAction("click_order_entrance", "a1.b6269.c5887.d3813", PageFinder.via(v), TuplesKt.to("enter_from", "others_store_page"), TuplesKt.to("click_area", "menu"));
                    }
                } else if (id == R.id.g_k_res_0x7f0a32b9) {
                    ECStoreViewModel eCStoreViewModel14 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel14 = null;
                    }
                    eCStoreViewModel14.H2 = true;
                    ECStoreViewModel eCStoreViewModel15 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel15 = null;
                    }
                    C0NXQ value3 = eCStoreViewModel15.f7288m.getValue();
                    if (value3 != null && (c600060NYr2 = value3.LJ) != null && (str = c600060NYr2.LJIILIIL) != null && StringUtilsKt.isNonNullOrEmpty(str)) {
                        ECRouterService.INSTANCE.openSchema(viewOnClickListenerC601260NbN.a, str);
                    }
                } else if (id == R.id.g_h_res_0x7f0a32b6) {
                    ECStoreViewModel eCStoreViewModel16 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel16 = null;
                    }
                    eCStoreViewModel16.H2 = true;
                    ECStoreViewModel eCStoreViewModel17 = viewOnClickListenerC601260NbN.c;
                    if (eCStoreViewModel17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCStoreViewModel17 = null;
                    }
                    C0NXQ value4 = eCStoreViewModel17.f7288m.getValue();
                    if (value4 != null && (c600060NYr = value4.LJ) != null && (storeCartEntryConfig = c600060NYr.LIZLLL) != null && (jumpUrl = storeCartEntryConfig.getJumpUrl()) != null && !StringsKt__StringsKt.isBlank(jumpUrl)) {
                        ECStoreViewModel eCStoreViewModel18 = viewOnClickListenerC601260NbN.c;
                        if (eCStoreViewModel18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            eCStoreViewModel18 = null;
                        }
                        PageFinder pageFinderVia2 = PageFinder.via(viewOnClickListenerC601260NbN.b);
                        Pair<String, String>[] pairArr2 = new Pair[6];
                        pairArr2[0] = TuplesKt.to("page_name", "store_page");
                        pairArr2[1] = TuplesKt.to("store_type", "shop");
                        pairArr2[2] = TuplesKt.to("click_area", "menu");
                        ECStoreViewModel eCStoreViewModel19 = viewOnClickListenerC601260NbN.c;
                        if (eCStoreViewModel19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            eCStoreViewModel19 = null;
                        }
                        pairArr2[3] = TuplesKt.to("author_id", eCStoreViewModel19.f.getStoreAccountParam().getUserId());
                        ECStoreViewModel eCStoreViewModel20 = viewOnClickListenerC601260NbN.c;
                        if (eCStoreViewModel20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            eCStoreViewModel20 = null;
                        }
                        pairArr2[4] = TuplesKt.to("shop_id", eCStoreViewModel20.f.getShopId());
                        ECStoreViewModel eCStoreViewModel21 = viewOnClickListenerC601260NbN.c;
                        if (eCStoreViewModel21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            eCStoreViewModel21 = null;
                        }
                        pairArr2[5] = TuplesKt.to("sec_shop_id", eCStoreViewModel21.f.getSecShopId());
                        eCStoreViewModel18.doEventAction("click_cart_entrance", "a1.b6269.c5887.d31199", pageFinderVia2, pairArr2);
                        String jumpUrl2 = storeCartEntryConfig.getJumpUrl();
                        PageFinder pageFinderVia3 = PageFinder.via(viewOnClickListenerC601260NbN.b);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
                        String strLIZ2 = C605970Niy.LIZ(null, pageFinderVia3, jumpUrl2, "a1.b6269.c5887.d31199");
                        if (strLIZ2 != null) {
                            ECRouterService.INSTANCE.openSchema(viewOnClickListenerC601260NbN.a, strLIZ2);
                        }
                    }
                } else {
                    ECStoreViewModel eCStoreViewModel22 = null;
                    if (id == R.id.g_n_res_0x7f0a32bc) {
                        ECStoreApi.LIZ.getClass();
                        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
                        if (eCStoreApi != null) {
                            Pair[] pairArr3 = new Pair[2];
                            ECStoreViewModel eCStoreViewModel23 = viewOnClickListenerC601260NbN.c;
                            if (eCStoreViewModel23 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                eCStoreViewModel23 = null;
                            }
                            pairArr3[0] = TuplesKt.to("sec_shop_id", eCStoreViewModel23.f.getSecShopId());
                            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(LIZLLL(viewOnClickListenerC601260NbN.b)), 20, false);
                            if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            pairArr3[1] = TuplesKt.to("bcm_chain", C337620D5h.LJIIIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                            Observable<ShopCommitIMResponse> imCardInfo = eCStoreApi.getImCardInfo("commodity_msg_shop_store", ECHybridGsonUtilKt.toJSONString(MapsKt__MapsKt.mutableMapOf(pairArr3)));
                            if (imCardInfo != null && (observableIo2main = SchedulerUtilKt.io2main(imCardInfo)) != null && (disposableSubscribe = observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(viewOnClickListenerC601260NbN, 306), 59))) != null) {
                                ECStoreViewModel eCStoreViewModel24 = viewOnClickListenerC601260NbN.c;
                                if (eCStoreViewModel24 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    eCStoreViewModel24 = null;
                                }
                                DisposableScopeKt.addTo(disposableSubscribe, eCStoreViewModel24);
                            }
                        }
                        ECStoreViewModel eCStoreViewModel25 = viewOnClickListenerC601260NbN.c;
                        if (eCStoreViewModel25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            eCStoreViewModel22 = eCStoreViewModel25;
                        }
                        eCStoreViewModel22.doEventAction("click_share_entrance", TuplesKt.to("click_area", "menu"));
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewOnClickListenerC601260NbN);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC601260NbN.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStorePopupMenu", "com_bytedance_android_shopping_store_home_view_ECStorePopupMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
