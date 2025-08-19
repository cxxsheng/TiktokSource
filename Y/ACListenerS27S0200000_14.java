package Y;

import X.AbstractC608550Nn8;
import X.C06TT;
import X.C0N30;
import X.C0NM4;
import X.C0NPE;
import X.C0NS0;
import X.C0NV0;
import X.C0NV3;
import X.C0NV4;
import X.C0O01;
import X.C0O02;
import X.C0O03;
import X.C0OBA;
import X.C0OG0;
import X.C0OLT;
import X.C0XNL;
import X.C1104204Dl;
import X.C337620D5h;
import X.C591040Mzz;
import X.C591700N2n;
import X.C591760N2t;
import X.C598430NSk;
import X.C598560NSx;
import X.C600010NYm;
import X.C600770Naa;
import X.C601050Nb2;
import X.C604970NhM;
import X.C605410Ni4;
import X.C605920Nit;
import X.C605970Niy;
import X.C606020Nj3;
import X.C606040Nj5;
import X.C606080Nj9;
import X.C606450Njk;
import X.C606840NkN;
import X.C608240Nmd;
import X.C608480Nn1;
import X.C608730NnQ;
import X.C608760NnT;
import X.C609920NpL;
import X.C616500Nzx;
import X.C620530OFk;
import X.InterfaceC602060Ncf;
import X.InterfaceC611160NrL;
import X.InterfaceC614420Nwb;
import X.InterfaceC614730Nx6;
import X.ViewOnClickListenerC600600NaJ;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.bytedance.android.ec.store.search.history.HistoryChip;
import com.bytedance.android.ec.store.search.history.HistoryView;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryChip;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.ECMallLoginGuideCard;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveBigCard;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageProductListPresenter;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.entity.ECShopCartInfo;
import com.bytedance.android.shopping.store.home.entity.ShopValueInfoItemWhite;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatCartEntryPresenterV2;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.dto.ShopCouponResponseDTO;
import com.bytedance.android.window.shop.holder.presenter.WindowAnchorCardPresenter;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.presenter.ECWindowFloatCartEntryPresenter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowProductSharePresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.secondary.presenter.ECWindowSecondaryHeadPresenter;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.commerce.sdk.search.SearchLiveServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchLiveService;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.viewholder.SearchResultTitleViewHolder;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ACListenerS27S0200000_14 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$0(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$1(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$1(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$10(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$10(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$11(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$11(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$12(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$12(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$13(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$13(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$14(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$14(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$15(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$15(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$16(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$16(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$17(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$17(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$18(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$18(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$19(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$19(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$2(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$2(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$20(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$20(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$21(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$21(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$22(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$22(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$23(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$23(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$24(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$24(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$3(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$3(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$4(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$4(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$5(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$5(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$6(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$6(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$7(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$7(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$8(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$8(aCListenerS27S0200000_14, view);
        }
    }

    public static final void onClick$9(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS27S0200000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0200000_14.class.getName());
            LIZ$9(aCListenerS27S0200000_14, view);
        }
    }

    public static void LIZ$5(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        NativeLiveBigCard nativeLiveBigCard = (NativeLiveBigCard) aCListenerS27S0200000_14.l0;
        String str = nativeLiveBigCard.z;
        if (str != null && ((C591040Mzz) aCListenerS27S0200000_14.l1) != null) {
            boolean z = !C591040Mzz.LIZ(str);
            C591040Mzz.LIZIZ(str, z);
            nativeLiveBigCard.u2(z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.l.NativeLiveBigCard$muteClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_live_NativeLiveBigCard$muteClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String str;
        C600770Naa c600770Naa = (C600770Naa) aCListenerS27S0200000_14.l0;
        String simpleName = null;
        if (c600770Naa != null && (str = c600770Naa.LIZJ) != null) {
            ViewOnClickListenerC600600NaJ viewOnClickListenerC600600NaJ = (ViewOnClickListenerC600600NaJ) aCListenerS27S0200000_14.l1;
            PageFinder pageFinderVia = PageFinder.via(viewOnClickListenerC600600NaJ.a);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strLIZ = C605970Niy.LIZ(null, pageFinderVia, str, "a1.b6269.c5887.d840795");
            if (strLIZ != null) {
                viewOnClickListenerC600600NaJ.F0(strLIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.kol.ECShopMiddleInfoPresenter$initReputation$9", "com_bytedance_android_shopping_store_home_presenter_kol_ECShopMiddleInfoPresenter$initReputation$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        int i;
        HistoryView historyView = (HistoryView) aCListenerS27S0200000_14.l0;
        if (historyView.c) {
            String strValueOf = String.valueOf(historyView.LIZJ((HistoryChip) aCListenerS27S0200000_14.l1));
            HistoryView historyView2 = (HistoryView) aCListenerS27S0200000_14.l0;
            Object parent = ((HistoryChip) aCListenerS27S0200000_14.l1).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(historyView2, (View) parent);
            HistoryView historyView3 = (HistoryView) aCListenerS27S0200000_14.l0;
            boolean z = true;
            if (historyView3.b == null) {
                i = 0;
            } else {
                i = 1;
            }
            if (historyView3.getChildCount() <= i) {
                z = false;
            }
            historyView3.LJFF(z);
            InterfaceC614420Nwb actionListener = ((HistoryView) aCListenerS27S0200000_14.l0).getActionListener();
            if (actionListener != null) {
                actionListener.LJ((HistoryChip) aCListenerS27S0200000_14.l1, ((HistoryView) aCListenerS27S0200000_14.l0).getHistoryChipCount(), false, strValueOf);
            }
        } else {
            InterfaceC614420Nwb actionListener2 = historyView.getActionListener();
            if (actionListener2 != null) {
                HistoryChip historyChip = (HistoryChip) aCListenerS27S0200000_14.l1;
                actionListener2.LIZLLL(historyChip, String.valueOf(((HistoryView) aCListenerS27S0200000_14.l0).LIZJ(historyChip)));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.hi.HistoryView$setupChip$2", "com_bytedance_android_ec_store_search_history_HistoryView$setupChip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        int i;
        ECWindowHistoryView eCWindowHistoryView = (ECWindowHistoryView) aCListenerS27S0200000_14.l0;
        if (eCWindowHistoryView.c) {
            String strValueOf = String.valueOf(eCWindowHistoryView.LIZJ((ECWindowHistoryChip) aCListenerS27S0200000_14.l1));
            ECWindowHistoryView eCWindowHistoryView2 = (ECWindowHistoryView) aCListenerS27S0200000_14.l0;
            Object parent = ((ECWindowHistoryChip) aCListenerS27S0200000_14.l1).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(eCWindowHistoryView2, (View) parent);
            ECWindowHistoryView eCWindowHistoryView3 = (ECWindowHistoryView) aCListenerS27S0200000_14.l0;
            boolean z = true;
            if (eCWindowHistoryView3.b == null) {
                i = 0;
            } else {
                i = 1;
            }
            if (eCWindowHistoryView3.getChildCount() <= i) {
                z = false;
            }
            eCWindowHistoryView3.LJFF(z);
            InterfaceC614730Nx6 actionListener = ((ECWindowHistoryView) aCListenerS27S0200000_14.l0).getActionListener();
            if (actionListener != null) {
                actionListener.LIZLLL((ECWindowHistoryChip) aCListenerS27S0200000_14.l1, ((ECWindowHistoryView) aCListenerS27S0200000_14.l0).getHistoryChipCount(), false, strValueOf);
            }
        } else {
            InterfaceC614730Nx6 actionListener2 = eCWindowHistoryView.getActionListener();
            if (actionListener2 != null) {
                ECWindowHistoryChip eCWindowHistoryChip = (ECWindowHistoryChip) aCListenerS27S0200000_14.l1;
                actionListener2.LJ(eCWindowHistoryChip, String.valueOf(((ECWindowHistoryView) aCListenerS27S0200000_14.l0).LIZJ(eCWindowHistoryChip)));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryView$setupChip$2", "com_bytedance_android_ec_window_base_search_history_ECWindowHistoryView$setupChip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        if (((C600010NYm) aCListenerS27S0200000_14.l0).getView().getAlpha() > 0.5d) {
            ((C600010NYm) aCListenerS27S0200000_14.l0).F0(((ShopValueInfoItemWhite) aCListenerS27S0200000_14.l1).getUrl());
            String clickEventName = ((ShopValueInfoItemWhite) aCListenerS27S0200000_14.l1).getClickEventName();
            if (clickEventName != null) {
                ((C600010NYm) aCListenerS27S0200000_14.l0).d0().doEventAction(clickEventName, ((ShopValueInfoItemWhite) aCListenerS27S0200000_14.l1).getEventParams(), new Pair[0]);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.white.ECShopInfoSecondPresenter$initItem$5", "com_bytedance_android_shopping_store_home_presenter_white_ECShopInfoSecondPresenter$initItem$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        aCListenerS27S0200000_14.getClass();
        String secAuthorId = ((WindowAnchorCardPresenter) aCListenerS27S0200000_14.l0).LLJJL().i.getSecAuthorId();
        C0NM4 c0nm4 = (C0NM4) aCListenerS27S0200000_14.l1;
        EventBusWrapper.post(new C606450Njk(secAuthorId, c0nm4.j, c0nm4.k, c0nm4.l));
        ((WindowAnchorCardPresenter) aCListenerS27S0200000_14.l0).LLJLILLLLZIIL("window_end_button_click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowAnchorCardPresenter$initView$1", "com_bytedance_android_window_shop_holder_presenter_WindowAnchorCardPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String jumpUrl;
        ((InterfaceC611160NrL) ((ECWindowFloatCartEntryPresenter) aCListenerS27S0200000_14.l0).c.getValue()).onClick();
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((ECWindowFloatCartEntryPresenter) aCListenerS27S0200000_14.l0).getQContext().context();
        WindowCartEntryConfig windowCartEntryConfig = (WindowCartEntryConfig) aCListenerS27S0200000_14.l1;
        String simpleName = null;
        if (windowCartEntryConfig != null) {
            jumpUrl = windowCartEntryConfig.getJumpUrl();
        } else {
            jumpUrl = null;
        }
        Intrinsics.checkNotNull(jumpUrl);
        PageFinder pageFinderVia = PageFinder.via(((ECWindowFloatCartEntryPresenter) aCListenerS27S0200000_14.l0).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCRouterService.openSchema(context, C606020Nj3.LIZJ(null, pageFinderVia, jumpUrl, "a1.b7635.c0697.d7518"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.pre.ECWindowFloatCartEntryPresenter$onBind$1$1", "com_bytedance_android_window_shop_home_presenter_ECWindowFloatCartEntryPresenter$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        Map<String, ? extends Map<String, String>> map;
        Map<String, String> map2;
        WindowV2ProductItemVO windowV2ProductItemVO = ((ECWindowProductCardTagInfoElementPresenter) aCListenerS27S0200000_14.l0).e;
        if (windowV2ProductItemVO != null) {
            C0NPE c0npe = (C0NPE) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJIIJ);
            C606080Nj9 c606080Nj9 = windowV2ProductItemVO.C;
            C605410Ni4<String> c605410Ni4 = C608240Nmd.LJJIIJZLJL;
            c606080Nj9.LIZLLL(c605410Ni4, ((WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) aCListenerS27S0200000_14.l1).LIZLLL());
            if (c0npe != null && (map = c0npe.e) != null && (map2 = map.get(((WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) aCListenerS27S0200000_14.l1).LIZ())) != null) {
                windowV2ProductItemVO.C.LIZLLL(C608240Nmd.LJJIIZ, map2);
            }
            ((ECWindowProductCardTagInfoElementPresenter) aCListenerS27S0200000_14.l0).b.LIZIZ(windowV2ProductItemVO);
            windowV2ProductItemVO.C.LIZJ(C608240Nmd.LJJIIZ);
            windowV2ProductItemVO.C.LIZJ(c605410Ni4);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.pro14.pre.oth5.ECWindowProductCardTagInfoElementPresenter$handleLabel$2", "com_bytedance_android_window_shop_product_presenter_others_ECWindowProductCardTagInfoElementPresenter$handleLabel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String string;
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(((C609920NpL) aCListenerS27S0200000_14.l0).LIZJ);
        ECWindowSecondaryHeadPresenter eCWindowSecondaryHeadPresenter = (ECWindowSecondaryHeadPresenter) aCListenerS27S0200000_14.l1;
        C609920NpL c609920NpL = (C609920NpL) aCListenerS27S0200000_14.l0;
        ECWindowViewModel eCWindowViewModel = eCWindowSecondaryHeadPresenter.e;
        String simpleName = null;
        if (eCWindowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel = null;
        }
        urlBuilderV2.addOrReplaceParam("author_id", eCWindowViewModel.i.getAuthorId());
        ECWindowViewModel eCWindowViewModel2 = eCWindowSecondaryHeadPresenter.e;
        if (eCWindowViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel2 = null;
        }
        urlBuilderV2.addOrReplaceParam("sec_author_id", eCWindowViewModel2.i.getSecAuthorId());
        Integer num = c609920NpL.LIZLLL;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        if (string == null) {
            string = "0";
        }
        urlBuilderV2.addOrReplaceParam("follow_status", string);
        ECWindowViewModel eCWindowViewModel3 = eCWindowSecondaryHeadPresenter.e;
        if (eCWindowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel3 = null;
        }
        urlBuilderV2.addOrReplaceParam("entrance_info", String.valueOf(eCWindowViewModel3.K));
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        QContext qContext = ((ECWindowSecondaryHeadPresenter) aCListenerS27S0200000_14.l1).getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        eCRouterService.openSchema(fragmentActivityFindFragmentActivity, urlBuilderV2.build());
        ECWindowViewModel eCWindowViewModel4 = ((ECWindowSecondaryHeadPresenter) aCListenerS27S0200000_14.l1).e;
        if (eCWindowViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel4 = null;
        }
        eCWindowViewModel4.doEventAction("window_secondary_page_click", TuplesKt.to("click_area", "101"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.secondary.pre.ECWindowSecondaryHeadPresenter$initViews$5", "com_bytedance_android_window_shop_secondary_presenter_ECWindowSecondaryHeadPresenter$initViews$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String str;
        aCListenerS27S0200000_14.getClass();
        if (!C06TT.LIZ(view.getId())) {
            C606840NkN c606840NkN = (C606840NkN) aCListenerS27S0200000_14.l0;
            WindowLayoutType windowLayoutType = c606840NkN.k;
            WindowLayoutType windowLayoutType2 = WindowLayoutType.DOUBLECOLUMN;
            if (windowLayoutType == windowLayoutType2) {
                WindowLayoutType windowLayoutType3 = WindowLayoutType.SINGLECOLUMN;
                Intrinsics.checkNotNullParameter(windowLayoutType3, "<set-?>");
                c606840NkN.k = windowLayoutType3;
            } else {
                Intrinsics.checkNotNullParameter(windowLayoutType2, "<set-?>");
                c606840NkN.k = windowLayoutType2;
            }
            Function2<String, Map<String, String>, Unit> doEventAction = ((ToolBarView) aCListenerS27S0200000_14.l1).getDoEventAction();
            if (doEventAction != null) {
                Pair[] pairArr = new Pair[1];
                if (((C606840NkN) aCListenerS27S0200000_14.l0).k == WindowLayoutType.SINGLECOLUMN) {
                    str = "single_product";
                } else {
                    str = "double_product";
                }
                pairArr[0] = TuplesKt.to("switch_type", str);
                doEventAction.invoke("store_product_form_switch_click", MapsKt__MapsKt.mutableMapOf(pairArr));
            }
            Function1<WindowLayoutType, Unit> layoutChangeCallback = ((ToolBarView) aCListenerS27S0200000_14.l1).getLayoutChangeCallback();
            if (layoutChangeCallback != null) {
                layoutChangeCallback.invoke(((C606840NkN) aCListenerS27S0200000_14.l0).k);
            }
            ((ToolBarView) aCListenerS27S0200000_14.l1).I1(((C606840NkN) aCListenerS27S0200000_14.l0).k);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS27S0200000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ToolBarView$initLayoutType$1$1", "com_bytedance_android_window_shop_widget_ToolBarView$initLayoutType$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        if (((MallCategoryTabLogicComponent) aCListenerS27S0200000_14.l0).LIZ("mall_category_tab_panel_entrance_click")) {
            ((View.OnClickListener) aCListenerS27S0200000_14.l1).onClick(view);
            EventActionImpl eventAction = ((MallCategoryTabLogicComponent) aCListenerS27S0200000_14.l0).b.LJIILJJIL;
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("action_type", "show");
            linkedHashMap.put("btm", "c698880.d15391");
            eventAction.LIZ("mall_biz_tab_panel_entrance_click", linkedHashMap, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.tab14.MallCategoryTabLogicComponent$addPanelEntranceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_tablayout_MallCategoryTabLogicComponent$addPanelEntranceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String authorId;
        ExplainPlaybackRequest explainPlaybackRequest;
        PluginHelper.getActivity((Context) aCListenerS27S0200000_14.l0).finish();
        ((C1104204Dl) aCListenerS27S0200000_14.l1).a.f = true;
        C620530OFk c620530OFk = ((C1104204Dl) aCListenerS27S0200000_14.l1).a.h;
        String simpleName = null;
        if (c620530OFk != null && (explainPlaybackRequest = c620530OFk.LIZ) != null) {
            authorId = explainPlaybackRequest.getAuthorId();
        } else {
            authorId = null;
        }
        C0OG0 c0og0 = C0OG0.LIZ;
        HashMap map = new HashMap();
        map.put("ecom_entrance_form", "replay_popup_card");
        if (authorId != null) {
            map.put("anchor_id", authorId);
        }
        c0og0.getClass();
        C0OG0.LIZJ("livesdk_explain_replay_close", null, null, map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.authorinfo.WatchUserView$1", "com_bytedance_android_livesdk_livecommerce_playback_authorinfo_WatchUserView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String roomId;
        String authorId;
        FragmentActivity activity;
        ISearchLiveService iSearchLiveServiceLIZLLL;
        String schema = ((CommodityText) aCListenerS27S0200000_14.l0).getSchema();
        String simpleName = null;
        if (schema != null) {
            SearchResultTitleViewHolder searchResultTitleViewHolder = (SearchResultTitleViewHolder) aCListenerS27S0200000_14.l1;
            Fragment fragment = searchResultTitleViewHolder.z;
            if (fragment != null && (activity = fragment.getActivity()) != null && (iSearchLiveServiceLIZLLL = SearchLiveServiceImpl.LIZLLL()) != null) {
                iSearchLiveServiceLIZLLL.LIZJ(activity);
            }
            C0OLT c0olt = new C0OLT("livesdk_click_order_entrance");
            ECSearchParam eCSearchParam = searchResultTitleViewHolder.U;
            if (eCSearchParam != null) {
                roomId = eCSearchParam.getRoomId();
            } else {
                roomId = null;
            }
            c0olt.LIZJ("room_id", roomId);
            ECSearchParam eCSearchParam2 = searchResultTitleViewHolder.U;
            if (eCSearchParam2 != null) {
                authorId = eCSearchParam2.getAuthorId();
            } else {
                authorId = null;
            }
            c0olt.LIZJ("anchor_id", authorId);
            c0olt.LIZJ("enter_from_merge", "search_live_product");
            c0olt.LIZJ("action_type", "click");
            c0olt.LIZJ("enter_method", "from_search_result");
            c0olt.LIZJ("click_area", "bottom");
            c0olt.LIZLLL();
            SmartRouter.buildRoute(view.getContext(), schema).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.vie.SearchResultTitleViewHolder$bind$3$4", "com_ss_android_ugc_aweme_search_common_result_viewholder_SearchResultTitleViewHolder$bind$3$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String roomId;
        String authorId;
        FragmentActivity activity;
        ISearchLiveService iSearchLiveServiceLIZLLL;
        String schema = ((CommodityText) aCListenerS27S0200000_14.l0).getSchema();
        String simpleName = null;
        if (schema != null) {
            SearchResultTitleViewHolder searchResultTitleViewHolder = (SearchResultTitleViewHolder) aCListenerS27S0200000_14.l1;
            Fragment fragment = searchResultTitleViewHolder.z;
            if (fragment != null && (activity = fragment.getActivity()) != null && (iSearchLiveServiceLIZLLL = SearchLiveServiceImpl.LIZLLL()) != null) {
                iSearchLiveServiceLIZLLL.LIZJ(activity);
            }
            C0OLT c0olt = new C0OLT("livesdk_click_order_entrance");
            ECSearchParam eCSearchParam = searchResultTitleViewHolder.U;
            if (eCSearchParam != null) {
                roomId = eCSearchParam.getRoomId();
            } else {
                roomId = null;
            }
            c0olt.LIZJ("room_id", roomId);
            ECSearchParam eCSearchParam2 = searchResultTitleViewHolder.U;
            if (eCSearchParam2 != null) {
                authorId = eCSearchParam2.getAuthorId();
            } else {
                authorId = null;
            }
            c0olt.LIZJ("anchor_id", authorId);
            c0olt.LIZJ("enter_from_merge", "search_live_product");
            c0olt.LIZJ("action_type", "click");
            c0olt.LIZJ("click_area", "bottom");
            c0olt.LIZJ("enter_method", "from_search_result");
            c0olt.LIZLLL();
            SmartRouter.buildRoute(view.getContext(), schema).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.vie.SearchResultTitleViewHolder$bind$3$5", "com_ss_android_ugc_aweme_search_common_result_viewholder_SearchResultTitleViewHolder$bind$3$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        boolean z;
        com.ss.android.ugc.aweme.search.common.view.HistoryView historyView = (com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0;
        if (historyView.b) {
            String.valueOf(historyView.LIZJ((com.ss.android.ugc.aweme.search.common.view.HistoryChip) aCListenerS27S0200000_14.l1));
            com.ss.android.ugc.aweme.search.common.view.HistoryView historyView2 = (com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0;
            Object parent = ((com.ss.android.ugc.aweme.search.common.view.HistoryChip) aCListenerS27S0200000_14.l1).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(historyView2, (View) parent);
            ((com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0).getClass();
            com.ss.android.ugc.aweme.search.common.view.HistoryView historyView3 = (com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0;
            if (historyView3.getChildCount() > 0) {
                z = true;
            } else {
                z = false;
            }
            historyView3.LJ(z);
            C0OBA actionListener = ((com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0).getActionListener();
            if (actionListener != null) {
                actionListener.LJ((com.ss.android.ugc.aweme.search.common.view.HistoryChip) aCListenerS27S0200000_14.l1, ((com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0).getHistoryChipCount());
            }
        } else {
            C0OBA actionListener2 = historyView.getActionListener();
            if (actionListener2 != null) {
                com.ss.android.ugc.aweme.search.common.view.HistoryChip historyChip = (com.ss.android.ugc.aweme.search.common.view.HistoryChip) aCListenerS27S0200000_14.l1;
                actionListener2.LIZLLL(historyChip, String.valueOf(((com.ss.android.ugc.aweme.search.common.view.HistoryView) aCListenerS27S0200000_14.l0).LIZJ(historyChip)));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.HistoryView$setupChip$2", "com_ss_android_ugc_aweme_search_common_view_HistoryView$setupChip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        C616500Nzx c616500Nzx = (C616500Nzx) aCListenerS27S0200000_14.l0;
        Intrinsics.checkNotNull(view);
        List events = (List) aCListenerS27S0200000_14.l1;
        c616500Nzx.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(events, "events");
        Iterator it = events.iterator();
        while (true) {
            Object obj = null;
            if (it.hasNext()) {
                C0O02 c0o02 = (C0O02) it.next();
                String strLIZIZ = c0o02.LIZIZ();
                Iterator<T> it2 = c616500Nzx.LIZ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((C0O01) next).LIZ, strLIZIZ)) {
                        obj = next;
                        break;
                    }
                }
                C0O01 c0o01 = (C0O01) obj;
                if (c0o01 == null) {
                    if (!C0O03.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("event type is ");
                        sb.append(c0o02.LIZIZ());
                        StringBuilderCache.release(sb);
                    }
                } else {
                    c0o01.LIZ(view, c0o01.LIZIZ(c0o02.LIZ()));
                }
            } else {
                try {
                    break;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.dyn8.eventhandle.EventManager$bindClickEvents$2", "com_bytedance_android_ec_window_base_dynamicview_eventhandle_EventManager$bindClickEvents$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
        }
        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS27S0200000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
        }
    }

    public static void LIZ$24(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        Map<String, ? extends Map<String, String>> map;
        Map<String, String> map2;
        WindowV2ProductItemVO windowV2ProductItemVO = ((ECWindowProductCardRecommendInfoElementPresenter) aCListenerS27S0200000_14.l0).e;
        if (windowV2ProductItemVO != null) {
            C0NPE c0npe = (C0NPE) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJIIJ);
            C606080Nj9 c606080Nj9 = windowV2ProductItemVO.C;
            C605410Ni4<String> c605410Ni4 = C608240Nmd.LJJIIJZLJL;
            c606080Nj9.LIZLLL(c605410Ni4, C337620D5h.LJIIIZ(((ECRitTag) aCListenerS27S0200000_14.l1).getJumpUrl()));
            C606080Nj9 c606080Nj92 = windowV2ProductItemVO.C;
            C605410Ni4<Boolean> c605410Ni42 = C608240Nmd.LJIJJ;
            c606080Nj92.LIZLLL(c605410Ni42, Boolean.TRUE);
            if (c0npe != null && (map = c0npe.e) != null && (map2 = map.get(((ECRitTag) aCListenerS27S0200000_14.l1).getLabelName())) != null) {
                windowV2ProductItemVO.C.LIZLLL(C608240Nmd.LJJIIZ, map2);
            }
            ((ECWindowProductCardRecommendInfoElementPresenter) aCListenerS27S0200000_14.l0).b.LIZIZ(windowV2ProductItemVO);
            windowV2ProductItemVO.C.LIZJ(C608240Nmd.LJJIIZ);
            windowV2ProductItemVO.C.LIZJ(c605410Ni4);
            windowV2ProductItemVO.C.LIZJ(c605410Ni42);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.pre.el.rec2.ECWindowProductCardRecommendInfoElementPresenter$setClick$1", "com_bytedance_android_ec_window_base_product_presenter_element_recommend_ECWindowProductCardRecommendInfoElementPresenter$setClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$3(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String simpleName;
        Activity activityFindActivity = ECHybridExtensionsKt.findActivity(((ECMallLoginGuideCard) aCListenerS27S0200000_14.l0).itemView.getContext());
        if (activityFindActivity != null) {
            C591760N2t.LIZIZ.getIHybridHostUserService().LJ(activityFindActivity, "legou_login_guide_bottom_card", "legou_login_guide_click", (Bundle) ((Ref.ObjectRef) aCListenerS27S0200000_14.l1).element, null, null);
        }
        ECMallLoginGuideCard eCMallLoginGuideCard = (ECMallLoginGuideCard) aCListenerS27S0200000_14.l0;
        eCMallLoginGuideCard.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("bcm_description", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "login_guide")));
        String strL2 = eCMallLoginGuideCard.l2();
        if (strL2 == null) {
            strL2 = "";
        }
        linkedHashMap.put("login_theme_id", strL2);
        ToolsKt.LJIJJLI(eCMallLoginGuideCard, "click_mall_login_guide_card", "c28255.d0", linkedHashMap, new JSONObject().put("type", "login_guide"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.ECMallLoginGuideCard$onBind$8", "com_bytedance_android_shopping_mall_homepage_card_ECMallLoginGuideCard$onBind$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String strT2 = ((NativeLiveBigCard) aCListenerS27S0200000_14.l0).t2();
        IHybridLiveBoxView iHybridLiveBoxView = ((NativeLiveBigCard) aCListenerS27S0200000_14.l0).N;
        String simpleName = null;
        if (iHybridLiveBoxView != null) {
            iHybridLiveBoxView.enterDetail(MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", strT2)));
        } else {
            C0N30.LIZIZ.LIZIZ(((View) aCListenerS27S0200000_14.l1).getContext(), strT2, null);
        }
        NativeLiveBigCard nativeLiveBigCard = (NativeLiveBigCard) aCListenerS27S0200000_14.l0;
        C591700N2n.LIZ(nativeLiveBigCard, nativeLiveBigCard.y, null, 6);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.l.NativeLiveBigCard$cardClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_live_NativeLiveBigCard$cardClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        String str;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = ((ShopAggregatePageProductListPresenter) aCListenerS27S0200000_14.l0).a;
        String simpleName = null;
        if (shopAggregatePageProductViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel = null;
        }
        ShopAggregateParam shopAggregateParamZk1 = shopAggregatePageProductViewModel.Zk1();
        C598560NSx c598560NSx = new C598560NSx();
        c598560NSx.d = shopAggregateParamZk1.getStoreAccountParam().getUserId();
        c598560NSx.e = shopAggregateParamZk1.getShopId();
        c598560NSx.f = shopAggregateParamZk1.getSecShopId();
        c598560NSx.g = shopAggregateParamZk1.getEntranceLocation();
        c598560NSx.a = shopAggregateParamZk1.getEnterFrom();
        c598560NSx.h = "store_page";
        c598560NSx.b = "store_page";
        c598560NSx.c = "product_list";
        c598560NSx.i = "featured";
        c598560NSx.j = shopAggregateParamZk1.getTempId();
        c598560NSx.k = shopAggregateParamZk1.getProductBasicRequestParam().getMaterialId();
        if (shopAggregateParamZk1.isPreview()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c598560NSx.l = str;
        c598560NSx.post(null, null);
        ECRouterService.INSTANCE.openSchema(((ShopAggregatePageProductListPresenter) aCListenerS27S0200000_14.l0).getQContext().context(), ((C0NS0) aCListenerS27S0200000_14.l1).LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.agg.pre.ShopAggregatePageProductListPresenter$setupFloatCartEntry$1$1", "com_bytedance_android_shopping_store_aggregate_presenter_ShopAggregatePageProductListPresenter$setupFloatCartEntry$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ((InterfaceC602060Ncf) ((ECShopFloatCartEntryPresenterV2) aCListenerS27S0200000_14.l0).c.getValue()).onClick();
        StoreCartEntryConfig storeCartEntryConfig = (StoreCartEntryConfig) aCListenerS27S0200000_14.l1;
        Intrinsics.checkNotNull(storeCartEntryConfig);
        String jumpUrl = storeCartEntryConfig.getJumpUrl();
        PageFinder pageFinderVia = PageFinder.via(((ECShopFloatCartEntryPresenterV2) aCListenerS27S0200000_14.l0).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String simpleName = null;
        String strLIZ = C605970Niy.LIZ(null, pageFinderVia, jumpUrl, "a1.b6269.c2429.d72866");
        if (strLIZ != null) {
            ECRouterService.INSTANCE.openSchema(((ECShopFloatCartEntryPresenterV2) aCListenerS27S0200000_14.l0).getQContext().context(), strLIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopFloatCartEntryPresenterV2$onBind$1$1", "com_bytedance_android_shopping_store_home_presenter_ECShopFloatCartEntryPresenterV2$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        ((InterfaceC602060Ncf) ((ECShopFloatCartEntryPresenterV2) aCListenerS27S0200000_14.l0).c.getValue()).onClick();
        String cartSchema = ((ECShopCartInfo) aCListenerS27S0200000_14.l1).getCartSchema();
        PageFinder pageFinderVia = PageFinder.via(((ECShopFloatCartEntryPresenterV2) aCListenerS27S0200000_14.l0).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String simpleName = null;
        String strLIZ = C605970Niy.LIZ(null, pageFinderVia, cartSchema, "a1.b6269.c2429.d72866");
        if (strLIZ != null) {
            ECRouterService.INSTANCE.openSchema(((ECShopFloatCartEntryPresenterV2) aCListenerS27S0200000_14.l0).getQContext().context(), strLIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopFloatCartEntryPresenterV2$onBind$2$1", "com_bytedance_android_shopping_store_home_presenter_ECShopFloatCartEntryPresenterV2$onBind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) {
        Integer numLIZ;
        Observable<ShopCouponResponseDTO> observableApplyCoupon;
        Observable observableIo2main;
        Disposable disposableSubscribe;
        String strLJ;
        C0NV3 c0nv3;
        C0NV3 c0nv32 = ((C0NV4) aCListenerS27S0200000_14.l0).g;
        String simpleName = null;
        if (c0nv32 != null) {
            numLIZ = c0nv32.LIZ();
        } else {
            numLIZ = null;
        }
        if (numLIZ != null) {
            if (numLIZ.intValue() == 1) {
                C0NV0 c0nv0 = (C0NV0) aCListenerS27S0200000_14.l1;
                C0NV4 c0nv4 = (C0NV4) aCListenerS27S0200000_14.l0;
                if (c0nv4 != null && (c0nv3 = c0nv4.g) != null) {
                    strLJ = c0nv3.LJ();
                } else {
                    strLJ = null;
                }
                c0nv0.getClass();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(c0nv0.getFragment());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                ECRouterService.INSTANCE.openSchema(c0nv0.getQContext().context(), C605970Niy.LIZIZ(strLJ, btmSDK.createJumpSourceBtmToken("a1.b6269.c2429.d73420", pageFinderVia, null)));
            } else if (numLIZ.intValue() == 2) {
                C0NV0 c0nv02 = (C0NV0) aCListenerS27S0200000_14.l1;
                C0NV3 c0nv33 = ((C0NV4) aCListenerS27S0200000_14.l0).g;
                c0nv02.getClass();
                if (c0nv33 != null && c0nv33.LIZLLL() != null) {
                    ECStoreApi.LIZ.getClass();
                    ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
                    if (eCStoreApi != null && (observableApplyCoupon = eCStoreApi.applyCoupon(c0nv33.LIZLLL(), null, (String) c0nv02.LLJJL().f.getPassThroughParam("pass_through_api"), "shop_member_card")) != null && (observableIo2main = SchedulerUtilKt.io2main(observableApplyCoupon)) != null && (disposableSubscribe = observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(c0nv02, c0nv33, 71), 63), new AConsumerS101S0100000_14(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopMemberCardPresenter$applyCoupon$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            Throwable th2 = th;
                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECShopMemberCardPresenter");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("applyCoupon：");
                            sb.append(th2);
                            eCLoggerTag.d(StringBuilderCache.release(sb));
                            EnsureManager.ensureNotReachHere(th2);
                            return Unit.INSTANCE;
                        }
                    }, 63))) != null) {
                        DisposableScopeKt.addTo(disposableSubscribe, c0nv02.LLJJL());
                    }
                }
            } else if (numLIZ.intValue() == 3) {
                C0NV0 c0nv03 = (C0NV0) aCListenerS27S0200000_14.l1;
                C0NV3 c0nv34 = ((C0NV4) aCListenerS27S0200000_14.l0).g;
                if (c0nv34 == null) {
                    c0nv03.getClass();
                } else {
                    c0nv03.LLJL(c0nv34);
                }
            }
        }
        ECShopHybridProductViewModel eCShopHybridProductViewModelLLJJL = ((C0NV0) aCListenerS27S0200000_14.l1).LLJJL();
        PageFinder pageFinderVia2 = PageFinder.via(((C0NV0) aCListenerS27S0200000_14.l1).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        eCShopHybridProductViewModelLLJJL.doAnyEventActionWithBtm("a1.b6269.c2429.d73420", pageFinderVia2, "click_ecom_component", ((C0NV4) aCListenerS27S0200000_14.l0).h, TuplesKt.to("tab_name", "products"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0200000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopMemberCardPresenter$initViews$3", "com_bytedance_android_shopping_store_hybridproduct_presenter_ECShopMemberCardPresenter$initViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[PHI: r10
      0x0019: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:7:0x0013, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[PHI: r1
      0x0030: PHI (r1v46 java.lang.String) = (r1v2 java.lang.String), (r1v47 java.lang.String) binds: [B:16:0x002e, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[PHI: r1
      0x0034: PHI (r1v45 java.lang.String) = (r1v2 java.lang.String), (r1v46 java.lang.String) binds: [B:16:0x002e, B:18:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015 A[PHI: r10
      0x0015: PHI (r10v6 java.lang.String) = (r10v0 java.lang.String), (r10v7 java.lang.String) binds: [B:7:0x0013, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$19(Y.ACListenerS27S0200000_14 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS27S0200000_14.LIZ$19(Y.ACListenerS27S0200000_14, android.view.View):void");
    }

    public static void LIZ$14(ACListenerS27S0200000_14 aCListenerS27S0200000_14, View view) throws JSONException {
        C608760NnT c608760NnT;
        C608760NnT c608760NnT2;
        List<? extends WindowV2ProductItemVO> list;
        WindowV2ProductItemVO windowV2ProductItemVO;
        String string;
        String str;
        String strLIZ;
        String strLJIIIIZZ;
        long type;
        String strOptString;
        String strLJIIIIZZ2;
        Comparable comparable;
        List<? extends WindowV2ProductItemVO> list2;
        WindowV2ProductItemVO windowV2ProductItemVO2;
        Object obj;
        aCListenerS27S0200000_14.getClass();
        if (!C06TT.LIZ(view.getId())) {
            ((ECWindowProductSharePresenter) aCListenerS27S0200000_14.l0).LLJLLL(true);
            final ECWindowProductSharePresenter eCWindowProductSharePresenter = (ECWindowProductSharePresenter) aCListenerS27S0200000_14.l0;
            C608730NnQ c608730NnQ = eCWindowProductSharePresenter.e;
            if (c608730NnQ instanceof C608760NnT) {
                c608760NnT = (C608760NnT) c608730NnQ;
            } else {
                c608760NnT = null;
            }
            Comparable comparable2 = "unknow";
            if (c608760NnT != null && (list2 = c608760NnT.q) != null && (windowV2ProductItemVO2 = (WindowV2ProductItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3129.d42889_i");
                C608730NnQ c608730NnQ2 = eCWindowProductSharePresenter.e;
                if (!(c608730NnQ2 instanceof C608760NnT) || c608730NnQ2 == null || (obj = c608730NnQ2.o) == null) {
                    obj = "unknow";
                }
                sb.append(obj);
                String strRelease = StringBuilderCache.release(sb);
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, Boolean.FALSE);
                btmItemBuilder.withBtmPage(eCWindowProductSharePresenter.g.getValue());
                final Map<String, String> mapLLJZ = eCWindowProductSharePresenter.LLJZ();
                WindowBstReport.LIZJ(eCWindowProductSharePresenter.getView(), strRelease, btmItemBuilder, windowV2ProductItemVO2, new AbstractC608550Nn8(mapLLJZ) { // from class: X.0Nn9
                    @Override // X.AbstractC608550Nn8
                    public final void LIZ(String eventName, Map<String, ? extends Object> params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        eCWindowProductSharePresenter.LLJJL().doAnyEventAction("click_product", params, new Pair[0]);
                    }
                });
            }
            C608730NnQ c608730NnQ3 = ((ECWindowProductSharePresenter) aCListenerS27S0200000_14.l0).e;
            if ((c608730NnQ3 instanceof C608760NnT) && (c608760NnT2 = (C608760NnT) c608730NnQ3) != null && (list = c608760NnT2.q) != null && (windowV2ProductItemVO = (WindowV2ProductItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                ECWindowParam eCWindowParam = ((ECWindowProductSharePresenter) aCListenerS27S0200000_14.l0).LLJJL().i;
                ECWindowProductSharePresenter eCWindowProductSharePresenter2 = (ECWindowProductSharePresenter) aCListenerS27S0200000_14.l0;
                View view2 = (View) aCListenerS27S0200000_14.l1;
                String searchParams = eCWindowProductSharePresenter2.LLJJL().i.getSearchParams();
                C606040Nj5.LIZ(windowV2ProductItemVO.a);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("c3129.d42889_i");
                C608730NnQ c608730NnQ4 = eCWindowProductSharePresenter2.e;
                if ((c608730NnQ4 instanceof C608760NnT) && c608730NnQ4 != null && (comparable = c608730NnQ4.o) != null) {
                    comparable2 = comparable;
                }
                sb2.append(comparable2);
                String strRelease2 = StringBuilderCache.release(sb2);
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[22];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", eCWindowParam.getEntranceLocation());
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("carrier_source", eCWindowParam.getPageName());
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "video_tab");
                Integer followStatus = eCWindowParam.getFollowStatus();
                String str2 = "";
                if (followStatus == null || (string = followStatus.toString()) == null) {
                    string = "";
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("follow_status", string);
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("tab_label", "list_card");
                String tempId = eCWindowParam.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("temp_id", tempId);
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_form", "double_product");
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("ecom_group_type", "product");
                String storeSourcePage = eCWindowParam.getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
                String storeSourceMethod = eCWindowParam.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
                String storeGroupType = eCWindowParam.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("pre_product_id", eCWindowProductSharePresenter2.LLJJL().i.getPreProductId());
                jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("pre_room_id", eCWindowProductSharePresenter2.LLJJL().i.getPreRoomId());
                jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("pre_group_id", eCWindowProductSharePresenter2.LLJJL().i.getPreGroupId());
                jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("store_type", "window");
                String str3 = windowV2ProductItemVO.b;
                if (str3 == null || str3.length() <= 0) {
                    str3 = windowV2ProductItemVO.a;
                }
                jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("promotion_id", str3);
                String str4 = "0";
                if (!C337620D5h.LIZJ(windowV2ProductItemVO.i)) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_price_info", str);
                if (windowV2ProductItemVO.LIZIZ() != null) {
                    str4 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("is_recommend_info", str4);
                C604970NhM c604970NhM = windowV2ProductItemVO.v;
                if (c604970NhM == null) {
                    strLIZ = "";
                } else {
                    strLIZ = c604970NhM.LIZ();
                }
                jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("content_form", strLIZ);
                jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("content_source", "shop");
                String whichAccount = eCWindowProductSharePresenter2.LLJJL().i.getWhichAccount();
                if (whichAccount == null) {
                    whichAccount = "";
                }
                jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("which_account", whichAccount);
                jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("bst_group_type", "product");
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                jSONObjectJsonObj.put("source_method_second", "video_tab_101");
                if (eCWindowParam.isEcShare()) {
                    jSONObjectJsonObj.accumulate("share_content", eCWindowParam.getShareContent());
                    jSONObjectJsonObj.accumulate("share_object", eCWindowParam.getShareObject());
                }
                Map<String, String> map = windowV2ProductItemVO.q;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                }
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) eCWindowProductSharePresenter2.LLJJL().i.getPassThroughParam("pass_through_api"));
                if (jSONObjectOrNull != null) {
                    jSONObjectJsonObj.put("ecom_scene_id", jSONObjectOrNull.optString("ecom_scene_id"));
                }
                if (C337620D5h.LIZJ(windowV2ProductItemVO.E)) {
                    String str5 = windowV2ProductItemVO.E;
                    Intrinsics.checkNotNull(str5);
                    PageFinder pageFinderVia = PageFinder.via(eCWindowProductSharePresenter2.getFragment());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    String strLIZJ = C606020Nj3.LIZJ(C606020Nj3.LIZ(windowV2ProductItemVO, eCWindowProductSharePresenter2.LLJJL().i.getAuthorId()), pageFinderVia, str5, strRelease2);
                    C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
                    Context context = eCWindowProductSharePresenter2.getQContext().context();
                    String strValueOf = String.valueOf(eCWindowParam.getFollowStatus());
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uid", eCWindowParam.getAuthorId()), TuplesKt.to("product_id", windowV2ProductItemVO.a));
                    C601050Nb2 c601050Nb2 = windowV2ProductItemVO.w;
                    if (c601050Nb2 != null) {
                        strLJIIIIZZ2 = c601050Nb2.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ2 = null;
                    }
                    c608480Nn1.LIZJ(context, strLIZJ, strValueOf, jSONObjectJsonObj, mapMutableMapOf, strLJIIIIZZ2, null, false);
                } else {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(strRelease2, null);
                    btmItemBuilder2.withView(view2);
                    btmSDK.willJumpToNextPage(btmItemBuilder2.build());
                    PageFinder pageFinderVia2 = PageFinder.via(view2);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    C605920Nit.LJFF(pageFinderVia2, eCWindowProductSharePresenter2.LLJJL().i.getAuthorId(), windowV2ProductItemVO);
                    C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
                    Context context2 = eCWindowProductSharePresenter2.getQContext().context();
                    String str6 = windowV2ProductItemVO.b;
                    if (str6 == null || str6.length() <= 0) {
                        str6 = windowV2ProductItemVO.a;
                    }
                    String pageName = eCWindowParam.getPageName();
                    String str7 = windowV2ProductItemVO.f5334m;
                    String authorId = eCWindowParam.getAuthorId();
                    String secAuthorId = eCWindowParam.getSecAuthorId();
                    String str8 = windowV2ProductItemVO.a;
                    Integer followStatus2 = eCWindowParam.getFollowStatus();
                    String whichAccount2 = eCWindowParam.getWhichAccount();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
                    JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull((String) eCWindowProductSharePresenter2.LLJJL().i.getPassThroughParam("pass_through_api"));
                    if (jSONObjectOrNull2 != null && (strOptString = jSONObjectOrNull2.optString("ecom_scene_id")) != null) {
                        str2 = strOptString;
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", str2);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    String str9 = (String) CollectionsKt___CollectionsKt.getOrNull(windowV2ProductItemVO.h, 0);
                    C601050Nb2 c601050Nb22 = windowV2ProductItemVO.w;
                    if (c601050Nb22 != null) {
                        strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    Long l = windowV2ProductItemVO.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    c608480Nn12.LIZIZ(context2, str6, pageName, str7, authorId, secAuthorId, str8, followStatus2, "list_card", whichAccount2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, searchParams, jSONObjectJsonObj2, str9, true, null, strLJIIIIZZ, type, Boolean.FALSE, null, (String) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJ), (String) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJI), null, null, null, null, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS27S0200000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.pre.ECWindowProductSharePresenter$setupSmallProductCardClickEvent$1", "com_bytedance_android_window_shop_home_tab_presenter_ECWindowProductSharePresenter$setupSmallProductCardClickEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS27S0200000_14(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
