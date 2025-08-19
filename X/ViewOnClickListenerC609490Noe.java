package X;

import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.model.GoodShareParam;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Noe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC609490Noe extends PopupWindow implements View.OnClickListener {
    public static final String e;
    public final Activity a;
    public ECWindowViewModel b;
    public View c;
    public int d;

    static {
        String str;
        if (ECAppInfoService.INSTANCE.isDyLite()) {
            str = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall_awemelite%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dpersonal_homepage%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&web_bg_color=ffffff&show_back=0&inject_config_channel=ecom_mall_awemelite&inject_scene=default&enable_latch=1";
        } else {
            str = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-ecom-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fecom%2Flynx%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dpersonal_homepage%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1";
        }
        e = str;
    }

    public final boolean LIZIZ() {
        C609660Nov c609660Nov;
        WindowCartEntryConfig windowCartEntryConfig;
        ECWindowViewModel eCWindowViewModel = this.b;
        String jumpUrl = null;
        if (eCWindowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel = null;
        }
        C0NP7 value = eCWindowViewModel.k.getValue();
        if (value != null && (c609660Nov = value.LIZJ) != null && (windowCartEntryConfig = c609660Nov.LIZIZ) != null) {
            jumpUrl = windowCartEntryConfig.getJumpUrl();
        }
        return C337620D5h.LIZJ(jumpUrl);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC609490Noe(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC609490Noe.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC609490Noe viewOnClickListenerC609490Noe, View v) {
        C609660Nov c609660Nov;
        WindowCartEntryConfig windowCartEntryConfig;
        String jumpUrl;
        String str;
        C609660Nov c609660Nov2;
        viewOnClickListenerC609490Noe.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C06TT.LIZ(v.getId())) {
            int id = v.getId();
            ECWindowViewModel eCWindowViewModel = null;
            if (id == R.id.g5x) {
                ECWindowViewModel eCWindowViewModel2 = viewOnClickListenerC609490Noe.b;
                if (eCWindowViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    eCWindowViewModel2 = null;
                }
                C0NP7 value = eCWindowViewModel2.k.getValue();
                if (value != null && (c609660Nov2 = value.LIZJ) != null) {
                    str = c609660Nov2.LIZJ;
                } else {
                    str = null;
                }
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
                if (strTakeIfNotEmpty == null) {
                    strTakeIfNotEmpty = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getOrderSchema();
                }
                String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(strTakeIfNotEmpty);
                if (strTakeIfNotEmpty2 == null) {
                    strTakeIfNotEmpty2 = e;
                }
                PageFinder pageFinderVia = PageFinder.via(v);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                ECRouterService.INSTANCE.openSchema(viewOnClickListenerC609490Noe.a, C606020Nj3.LIZJ(null, pageFinderVia, strTakeIfNotEmpty2, "a1.b7635.c2240.d3515"));
                ECWindowViewModel eCWindowViewModel3 = viewOnClickListenerC609490Noe.b;
                if (eCWindowViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    eCWindowViewModel = eCWindowViewModel3;
                }
                eCWindowViewModel.doEventAction("click_order_entrance", TuplesKt.to("enter_from", "others_store_page"), C0DTW.LIZ("a1.b7635.c2240.d3515", false));
            } else if (id == R.id.g5z) {
                IECStoreHostService iECStoreHostService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECStoreHostService();
                if (iECStoreHostService != null) {
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7635.c2240.d7148", null);
                    btmItemBuilder.withPageFinder(PageFinder.via(viewOnClickListenerC609490Noe.a));
                    btmItemBuilder.willJumpToNextPage();
                    Activity activity = viewOnClickListenerC609490Noe.a;
                    ECWindowViewModel eCWindowViewModel4 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel4 = null;
                    }
                    iECStoreHostService.requestForShoppingAccess(activity, eCWindowViewModel4.i.getPageName());
                    ECWindowViewModel eCWindowViewModel5 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        eCWindowViewModel = eCWindowViewModel5;
                    }
                    eCWindowViewModel.doEventAction("click_join_seller", C0DTW.LIZ("a1.b7635.c2240.d7148", false));
                }
            } else if (id == R.id.g5w) {
                ECWindowViewModel eCWindowViewModel6 = viewOnClickListenerC609490Noe.b;
                if (eCWindowViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    eCWindowViewModel6 = null;
                }
                C0NP7 value2 = eCWindowViewModel6.k.getValue();
                if (value2 != null && (c609660Nov = value2.LIZJ) != null && (windowCartEntryConfig = c609660Nov.LIZIZ) != null && (jumpUrl = windowCartEntryConfig.getJumpUrl()) != null && (!StringsKt__StringsKt.isBlank(jumpUrl))) {
                    ECWindowViewModel eCWindowViewModel7 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel7 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("page_name", "store_page");
                    pairArr[1] = TuplesKt.to("store_type", "window");
                    pairArr[2] = TuplesKt.to("click_area", "menu");
                    ECWindowViewModel eCWindowViewModel8 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel8 = null;
                    }
                    pairArr[3] = TuplesKt.to("author_id", eCWindowViewModel8.i.getAuthorId());
                    pairArr[4] = C0DTW.LIZ("a1.b7635.c2240.d60817", false);
                    eCWindowViewModel7.doEventAction("click_cart_entrance", pairArr);
                    ECRouterService eCRouterService = ECRouterService.INSTANCE;
                    Activity activity2 = viewOnClickListenerC609490Noe.a;
                    PageFinder pageFinderVia2 = PageFinder.via(activity2);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    eCRouterService.openSchema(activity2, C606020Nj3.LIZJ(null, pageFinderVia2, jumpUrl, "a1.b7635.c2240.d60817"));
                }
            } else if (id == R.id.g5y) {
                IECShareHostService iECHostShareService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostShareService();
                if (iECHostShareService != null) {
                    Activity activity3 = viewOnClickListenerC609490Noe.a;
                    View view = viewOnClickListenerC609490Noe.c;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view = null;
                    }
                    ECWindowViewModel eCWindowViewModel9 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel9 = null;
                    }
                    String authorId = eCWindowViewModel9.i.getAuthorId();
                    ECWindowViewModel eCWindowViewModel10 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel10 = null;
                    }
                    String secAuthorId = eCWindowViewModel10.i.getSecAuthorId();
                    ECWindowViewModel eCWindowViewModel11 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel11 = null;
                    }
                    ECUrlModel avatarMedium = eCWindowViewModel11.i.getShareInfo().getAvatarMedium();
                    ECWindowViewModel eCWindowViewModel12 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel12 = null;
                    }
                    iECHostShareService.shareGoodWindow(activity3, view, authorId, secAuthorId, avatarMedium, eCWindowViewModel12.i.getShareInfo().getNickName());
                }
                ECWindowViewModel eCWindowViewModel13 = viewOnClickListenerC609490Noe.b;
                if (eCWindowViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    eCWindowViewModel13 = null;
                }
                eCWindowViewModel13.doEventAction("share_store", C0DTW.LIZ("a1.b7635.c2240.d5363", false));
                if (iECHostShareService != null) {
                    ECWindowViewModel eCWindowViewModel14 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCWindowViewModel14 = null;
                    }
                    GoodShareParam goodShareParam = new GoodShareParam(eCWindowViewModel14.i.getAuthorId(), null);
                    ECWindowViewModel eCWindowViewModel15 = viewOnClickListenerC609490Noe.b;
                    if (eCWindowViewModel15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        eCWindowViewModel = eCWindowViewModel15;
                    }
                    iECHostShareService.reportECShareClick(goodShareParam, "click", eCWindowViewModel.i.getPageName());
                }
                C0O0W.LIZJ("window_click_share_window", PostActionType.DO);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewOnClickListenerC609490Noe);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC609490Noe.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.hom.v.ECWindowPopupMenu", "com_bytedance_android_window_shop_home_view_ECWindowPopupMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
