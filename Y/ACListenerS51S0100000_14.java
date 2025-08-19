package Y;

import X.C06TT;
import X.C0N1M;
import X.C0N2Y;
import X.C0N30;
import X.C0N68;
import X.C0N6L;
import X.C0N7V;
import X.C0N7Y;
import X.C0NKO;
import X.C0NS5;
import X.C0NU4;
import X.C0NVD;
import X.C0NVE;
import X.C0NVH;
import X.C0NYL;
import X.C0NYZ;
import X.C0NZX;
import X.C0NZY;
import X.C0O6J;
import X.C0OAI;
import X.C0OGK;
import X.C0OGR;
import X.C0OP7;
import X.C0ORT;
import X.C0OV6;
import X.C0OXX;
import X.C0XNL;
import X.C0YGZ;
import X.C1224330hrA;
import X.C12R8;
import X.C12RL;
import X.C12TL;
import X.C1432260nGX;
import X.C2330211G3c;
import X.C2345311GkY;
import X.C279260AqH;
import X.C279270AqI;
import X.C357750Dta;
import X.C582420Mm5;
import X.C585300Mqj;
import X.C585360Mqp;
import X.C587600MuR;
import X.C590770MzY;
import X.C590790Mza;
import X.C590980Mzt;
import X.C591040Mzz;
import X.C591820N2z;
import X.C592730N6m;
import X.C592960N7j;
import X.C598000NQt;
import X.C602170Ncq;
import X.C605970Niy;
import X.C606020Nj3;
import X.C606450Njk;
import X.C608260Nmf;
import X.C608470Nn0;
import X.C609040Nnv;
import X.C609480Nod;
import X.C611120NrH;
import X.C623410OQm;
import X.C623430OQo;
import X.C624970OWm;
import X.C625110OXa;
import X.C625320OXv;
import X.InterfaceC618630O8c;
import X.InterfaceC623490OQu;
import X.InterfaceC623500OQv;
import X.InterfaceC624990OWo;
import X.ViewOnClickListenerC600080NYt;
import X.ViewOnClickListenerC600610NaK;
import X.ViewOnClickListenerC609690Noy;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpHierarchyPicker.GamecpPickerLynxView;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.dialog.ECFlashPromotionDialog;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.playback.list.PlaybackPromotionListRootPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTopPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionCardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionV2CardPresenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentSkuPanelView;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.flexible.event.EventTrigger;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoBigCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopHorizonSortBarPresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar;
import com.bytedance.android.window.shop.holder.WindowProductEmptyWithAnchorNoticeHolder;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.holder.presenter.WindowCouponPresenter;
import com.bytedance.android.window.shop.holder.presenter.WindowProductStoreEntryPresenter;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModelDeprecated;
import com.bytedance.android.window.shop.home.tab.event.WindowCouponBannerEvent;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenterDeprecated;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.innerflow.presenter.ECWindowInnerFlowListPresenter;
import com.bytedance.android.window.shop.innerflow.presenter.ECWindowInnerFlowToolbarPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.WindowStatusView;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowStatusComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHStatusViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFTabComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.view.ViewConfigHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.test.WorldTestActivity;
import com.ss.android.ugc.aweme.hamlet.impl.test.WorldTestPerfActivity;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.AudioTrackDelayCursorView;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.KtvTuningPanelScene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ACListenerS51S0100000_14 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException, NumberFormatException {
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
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
        }
    }

    public ACListenerS51S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        BubblePopupWindow bubblePopupWindow = (BubblePopupWindow) aCListenerS51S0100000_14.l0;
        bubblePopupWindow.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
    }

    public static final void onClick$7(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        C0OAI c0oai = (C0OAI) aCListenerS51S0100000_14.l0;
        c0oai.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oai);
    }

    public static final void onClick$1(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$0(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$10(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$8(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$11(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$9(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$12(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$10(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$13(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$11(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$14(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$12(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$15(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$13(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$16(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$14(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$17(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$15(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$18(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$16(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$19(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$17(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$2(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$1(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$20(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$18(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$21(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$19(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$22(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$20(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$23(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$21(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$24(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$22(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$25(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$23(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$26(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$24(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$27(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$25(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$28(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$26(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$29(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$27(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$3(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$2(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$30(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$28(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$31(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$29(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$32(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$30(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$33(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$31(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$34(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$32(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$35(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$33(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$36(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$34(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$37(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$35(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$38(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$36(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$39(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$37(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$4(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$3(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$40(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$38(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$41(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$39(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$42(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$40(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$43(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$41(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$44(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$42(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$45(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$43(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$46(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$44(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$47(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$45(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$48(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$46(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$5(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$4(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$6(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$5(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$8(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$6(aCListenerS51S0100000_14, view);
        }
    }

    public static final void onClick$9(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS51S0100000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0100000_14.class.getName());
            LIZ$7(aCListenerS51S0100000_14, view);
        }
    }

    public static void LIZ$0(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ((GamecpPickerLynxView) aCListenerS51S0100000_14.l0).getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(((GamecpPickerLynxView) aCListenerS51S0100000_14.l0).getSign(), "onCancel"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.ui.gam130.GamecpPickerLynxView$setEvents$1$1", "com_bytedance_android_gamecp_hybrid_impl_lynx_ui_gamecpHierarchyPicker_GamecpPickerLynxView$setEvents$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        Function0<Unit> function0 = ((CommentSkuPanelView) aCListenerS51S0100000_14.l0).e;
        if (function0 != null) {
            function0.invoke();
        }
        ((CommentSkuPanelView) aCListenerS51S0100000_14.l0).setVisibility(8);
        EventBusWrapper.post(new C0O6J(false));
        ((CommentSkuPanelView) aCListenerS51S0100000_14.l0).LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentSkuPanelView$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentSkuPanelView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ((C0N1M) aCListenerS51S0100000_14.l0).p2(new C590980Mzt(EventTrigger.Click, "global_click", SetsKt__SetsJVMKt.setOf("cover_component"), null));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.flexible.car4.pro14.com7.MallFlexibleProductCard$setGlobalClick$1", "com_bytedance_android_shopping_mall_homepage_card_flexible_cards_product_components_MallFlexibleProductCard$setGlobalClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        NativeVideoBigCard nativeVideoBigCard = (NativeVideoBigCard) aCListenerS51S0100000_14.l0;
        String str = nativeVideoBigCard.z;
        if (str != null && nativeVideoBigCard.q != null) {
            boolean z = !C591040Mzz.LIZ(str);
            C591040Mzz.LIZIZ(str, z);
            nativeVideoBigCard.m2(z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.vi.NativeVideoBigCard$muteClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_video_NativeVideoBigCard$muteClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        C0NZY c0nzy;
        ECStoreViewModel eCStoreViewModelD0 = ((C0NZX) aCListenerS51S0100000_14.l0).d0();
        if (eCStoreViewModelD0 != null && (c0nzy = eCStoreViewModelD0.I) != null) {
            c0nzy.LIZ("", "fold");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopTopBarInfoPresenter$updateFollowVisibility$2$1", "com_bytedance_android_shopping_store_home_presenter_ECShopTopBarInfoPresenter$updateFollowVisibility$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        C0NS5 c0ns5 = ((ECStoreHybridTabPresenter) aCListenerS51S0100000_14.l0).c;
        String simpleName = null;
        if (c0ns5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0ns5 = null;
        }
        c0ns5.al1(((ECStoreHybridTabPresenter) aCListenerS51S0100000_14.l0).a);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hy.ECStoreHybridTabPresenter$createErrorView$1", "com_bytedance_android_shopping_store_hybrid_ECStoreHybridTabPresenter$createErrorView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        BaseFollowStoreViewModel.el1((BaseFollowStoreViewModel) ((C0NKO) aCListenerS51S0100000_14.l0).c.getValue(), LoadStatus.RefreshWhenError, null, false, null, 14);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ma.fol2.bas1.BaseFollowStoreStatusPresenter$createFrameErrorStatusView$1", "com_bytedance_android_shopping_store_mall_follows_basic_BaseFollowStoreStatusPresenter$createFrameErrorStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        aCListenerS51S0100000_14.getClass();
        if (!C06TT.LIZ(view.getId())) {
            EventBusWrapper.post(new C606450Njk(((WindowProductEmptyWithAnchorNoticeHolder.AnchorPresenter) aCListenerS51S0100000_14.l0).LLJJL().i.getSecAuthorId(), GeckoXAdapter.INVALID_BUCKET_ID, null, null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS51S0100000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.WindowProductEmptyWithAnchorNoticeHolder$AnchorPresenter$bindOnce$2$1", "com_bytedance_android_window_shop_holder_WindowProductEmptyWithAnchorNoticeHolder$AnchorPresenter$bindOnce$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        C609480Nod c609480Nod = ((ViewOnClickListenerC609690Noy) aCListenerS51S0100000_14.l0).LLJJL().N;
        if (c609480Nod.LJFF()) {
            c609480Nod.LJIIIZ(true);
        } else {
            c609480Nod.LJII(true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowHeaderAuthorInfoItemPresenter$initLiveVolumeAndHint$1", "com_bytedance_android_window_shop_holder_presenter_WindowHeaderAuthorInfoItemPresenter$initLiveVolumeAndHint$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        Context context = ((ECTitleBar) aCListenerS51S0100000_14.l0).getContext();
        if (context != null) {
            String ec_live_anchor_flash_panel_explain_url = ECLiveABUtils.INSTANCE.getEC_LIVE_ANCHOR_FLASH_PANEL_EXPLAIN_URL();
            TransmitHandler transmitHandler = C0OP7.LIZ;
            C625110OXa.LIZIZ(context, ec_live_anchor_flash_panel_explain_url);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.LiveFlashNewFragment$findViews$1$2", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment$findViews$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        ECWindowInnerFlowListPresenter eCWindowInnerFlowListPresenter = (ECWindowInnerFlowListPresenter) aCListenerS51S0100000_14.l0;
        WindowStatusView windowStatusView = eCWindowInnerFlowListPresenter.d;
        String simpleName = null;
        if (windowStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            windowStatusView = null;
        }
        windowStatusView.setVisibility(0);
        windowStatusView.setECStatus(0);
        eCWindowInnerFlowListPresenter.T().LLLLJI(FooterStatus.LOADING);
        eCWindowInnerFlowListPresenter.V();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.pre.ECWindowInnerFlowListPresenter$initStatusView$1", "com_bytedance_android_window_shop_innerflow_presenter_ECWindowInnerFlowListPresenter$initStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$35(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ((C0N6L) ((MallFollowStatusComponent) aCListenerS51S0100000_14.l0).getViewModel()).h.setValue(C592730N6m.LIZJ);
        ((MallFollowStatusComponent) aCListenerS51S0100000_14.l0).d.LJII();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.com3.MallFollowStatusComponent$initStatusView$1", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_channel_follow_component_MallFollowStatusComponent$initStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$36(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = ((MHFMiddleware) ((MHStatusViewComponent) aCListenerS51S0100000_14.l0).LIZLLL()).LJIIIZ;
        String simpleName = null;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            MHStatusViewComponent mHStatusViewComponent = (MHStatusViewComponent) aCListenerS51S0100000_14.l0;
            iECNativeHomeContainer.pageRequestRetry();
            mHStatusViewComponent.d.LJII();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.hom.MHStatusViewComponent$initStatusView$1", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_channel_home_MHStatusViewComponent$initStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        aCListenerS51S0100000_14.getClass();
        if (!C12RL.LIZJ((WorldTestActivity) aCListenerS51S0100000_14.l0)) {
            C12TL.LJ((WorldTestActivity) aCListenerS51S0100000_14.l0, "Ender启动失败，请确认此安装包是否支持Ender", new DuxToastCenterLocation(0, 0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.WorldTestActivity$onCreate$13", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity$onCreate$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        aCListenerS51S0100000_14.getClass();
        if (!C12R8.LJIIL()) {
            HamletCacheManager.LIZ(true);
            C12TL.LJ((WorldTestActivity) aCListenerS51S0100000_14.l0, "资源已清理", new DuxToastCenterLocation(0, 0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.WorldTestActivity$onCreate$15", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity$onCreate$15_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        aCListenerS51S0100000_14.getClass();
        Lazy lazy = DebugHelper.LIZ;
        HamletCacheManager.LIZ(false);
        C12TL.LJ((WorldTestActivity) aCListenerS51S0100000_14.l0, "缓存已清理", new DuxToastCenterLocation(0, 0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.WorldTestActivity$onCreate$7", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity$onCreate$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        aCListenerS51S0100000_14.getClass();
        Lazy lazy = DebugHelper.LIZ;
        HamletCacheManager.LIZ(false);
        C12TL.LJ((WorldTestPerfActivity) aCListenerS51S0100000_14.l0, "缓存已清理", new DuxToastCenterLocation(0, 0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.WorldTestPerfActivity$onCreate$2", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestPerfActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        LivePromotionListViewModel livePromotionListViewModelLLJJL = ((LivePromotionListTopPresenter) aCListenerS51S0100000_14.l0).LLJJL();
        livePromotionListViewModelLLJJL.getClass();
        C2330211G3c.LIZLLL(livePromotionListViewModelLLJJL, new C2345311GkY(false));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.pre.LivePromotionListTopPresenter$init$3", "com_bytedance_android_livesdk_livecommerce_promotionlist_presenter_LivePromotionListTopPresenter$init$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        QLiveData<C0ORT<Unit>> qLiveData;
        ExplainCardViewModel explainCardViewModel = ((AuctionCardPresenter) aCListenerS51S0100000_14.l0).b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.k) != null) {
            qLiveData.setValue(new C0ORT<>(Unit.INSTANCE));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.pre.AuctionCardPresenter$bindClick$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_presenter_AuctionCardPresenter$bindClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        View view_$_findCachedViewById = ((LiveStickerDialog) aCListenerS51S0100000_14.l0)._$_findCachedViewById(R.id.hj7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        String page = ((LiveStickerDialog) aCListenerS51S0100000_14.l0).page;
        Intrinsics.checkNotNullParameter(page, "page");
        C1432260nGX.LJI("livesdk_live_take_sticker_mock_guide", page, new HashMap());
        Disposable disposable = ((LiveStickerDialog) aCListenerS51S0100000_14.l0).mEffectPreViewDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerDialog$initEffectPreview$2", "com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog$initEffectPreview$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ECMallFragment eCMallFragment = ((C585300Mqj) aCListenerS51S0100000_14.l0).LJIILIIL().LIZ;
        ECMallFeed eCMallFeed = eCMallFragment.e;
        if (eCMallFeed != null) {
            if (eCMallFeed.LJIILL == null) {
                eCMallFeed.LJIILL = new C582420Mm5(eCMallFragment);
            }
            eCMallFeed.LJJJJLI(false);
        }
        ((C585300Mqj) aCListenerS51S0100000_14.l0).LJIILIIL().LIZ.wW(MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "click_ecom_button"), TuplesKt.to("params", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("module_name", "回到顶部"))), TuplesKt.to("btm", "c29603.d83433")));
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587600MuR.LIZIZ, "scroll to top");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.com3.ECMBackTopComponent$initBackTopView$2$1", "com_bytedance_android_shopping_mall_homepage_component_ECMBackTopComponent$initBackTopView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        aCListenerS51S0100000_14.getClass();
        C1224330hrA.LIZ(((ViewOnClickListenerC600080NYt) aCListenerS51S0100000_14.l0).getQContext().context(), view, (String) ((ViewOnClickListenerC600080NYt) aCListenerS51S0100000_14.l0).d0().f.getPassThroughParam("enter_from_second"), String.valueOf(((ViewOnClickListenerC600080NYt) aCListenerS51S0100000_14.l0).d0().f.getShopId()), "a1.b6269.c5887.d51683");
        ((ViewOnClickListenerC600080NYt) aCListenerS51S0100000_14.l0).d0().H2 = true;
        ECStoreViewModel eCStoreViewModelD0 = ((ViewOnClickListenerC600080NYt) aCListenerS51S0100000_14.l0).d0();
        PageFinder pageFinderVia = PageFinder.via(((ViewOnClickListenerC600080NYt) aCListenerS51S0100000_14.l0).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCStoreViewModelD0.doAnyEventActionWithBtm("a1.b6269.c5887.d51683", pageFinderVia, "photo_search_icon_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "shop_search_page")), new Pair[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopTopBarSearchPresenterV2$initExpendSearchView$1$1", "com_bytedance_android_shopping_store_home_presenter_ECShopTopBarSearchPresenterV2$initExpendSearchView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        C0NYZ c0nyz = (C0NYZ) aCListenerS51S0100000_14.l0;
        c0nyz.y = true;
        if (c0nyz.V() && c0nyz.q0() >= 1.0f) {
            c0nyz.d0().z.setValue(new C602170Ncq(4, ShopStatus.PREVIEW_EXPANDED, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopTopTipsPresenter$onBind$2", "com_bytedance_android_shopping_store_home_presenter_ECShopTopTipsPresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ViewOnClickListenerC600610NaK viewOnClickListenerC600610NaK = (ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0;
        if (!viewOnClickListenerC600610NaK.v && !C0NYL.LIZ(((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).getQContext().context(), viewOnClickListenerC600610NaK.d0(), "click")) {
            ((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).v = true;
        } else {
            ((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).d0().p2.LIZLLL();
            ((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).d0().doEventAction("close_store_page", TuplesKt.to("close_method", "click"));
            C0NU4.LJ("click_return", "shop", "shop_window_ad", ((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).d0().ll1(), ((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).d0().F4);
            ((ViewOnClickListenerC600610NaK) aCListenerS51S0100000_14.l0).a0();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.white.ECShopInfoFirstPresenter$initBackBtn$1", "com_bytedance_android_shopping_store_home_presenter_white_ECShopInfoFirstPresenter$initBackBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = ((LiveStickerDialogV2) aCListenerS51S0100000_14.l0).getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hj7)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        String page = ((LiveStickerDialogV2) aCListenerS51S0100000_14.l0).liveEffectScene.getPage();
        Intrinsics.checkNotNullParameter(page, "page");
        C1432260nGX.LJI("livesdk_live_take_sticker_mock_guide", page, new HashMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.LiveStickerDialogV2$tryShowEffectPreviewGuide$1", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_LiveStickerDialogV2$tryShowEffectPreviewGuide$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$20(Y.ACListenerS51S0100000_14 r5, android.view.View r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5.getClass()
            int r0 = r6.getId()
            boolean r0 = X.C362780E4b.LIZ(r0)
            if (r0 != 0) goto L87
            java.lang.Object r0 = r5.l0
            X.0NaK r0 = (X.ViewOnClickListenerC600610NaK) r0
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r0.d0()
            com.bytedance.android.shopping.store.home.api.ECStoreParam r0 = r0.f
            boolean r0 = r0.isPreview()
            if (r0 != 0) goto L87
            java.lang.Object r0 = r5.l0
            X.0NaK r0 = (X.ViewOnClickListenerC600610NaK) r0
            X.0NbN r0 = r0.w
            r3 = 0
            if (r0 == 0) goto L2e
            boolean r1 = r0.isShowing()
            r0 = 1
            if (r1 != r0) goto L2e
            goto L87
        L2e:
            java.lang.Object r1 = r5.l0
            X.0NaK r1 = (X.ViewOnClickListenerC600610NaK) r1
            X.0NbN r0 = r1.w
            if (r0 != 0) goto L5e
            androidx.fragment.app.Fragment r0 = r1.a
            if (r0 == 0) goto L87
            android.view.View r4 = r0.getView()
            if (r4 == 0) goto L87
            java.lang.Object r2 = r5.l0
            X.0NaK r2 = (X.ViewOnClickListenerC600610NaK) r2
            X.0NbN r1 = new X.0NbN
            java.lang.Object r0 = r5.l0
            X.0NaK r0 = (X.ViewOnClickListenerC600610NaK) r0
            android.app.Activity r0 = r0.o0()
            r1.<init>(r0, r4)
            java.lang.Object r0 = r5.l0
            X.0NaK r0 = (X.ViewOnClickListenerC600610NaK) r0
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r0.d0()
            r1.LIZJ(r0)
            r2.w = r1
        L5e:
            java.lang.Object r0 = r5.l0
            X.0NaK r0 = (X.ViewOnClickListenerC600610NaK) r0
            X.0NbN r2 = r0.w
            if (r2 == 0) goto L78
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.getQuery()
            r0 = 2131374541(0x7f0a31cd, float:1.8369204E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r0 = r0.view()
            r2.LIZIZ(r0)
        L78:
            java.lang.Object r0 = r5.l0
            X.0NaK r0 = (X.ViewOnClickListenerC600610NaK) r0
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r2 = r0.d0()
            java.lang.String r1 = "click_menu"
            kotlin.Pair[] r0 = new kotlin.Pair[r3]
            r2.doEventAction(r1, r0)
        L87:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld1
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld1
            if (r0 == 0) goto Ldd
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld1
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld1
            if (r0 == 0) goto Ldd
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld1
            r2.<init>()     // Catch: java.lang.Exception -> Ld1
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld1
            r2.append(r0)     // Catch: java.lang.Exception -> Ld1
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld1
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Ld1
            r2.append(r0)     // Catch: java.lang.Exception -> Ld1
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld1
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Ld1
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld1
            r2.append(r0)     // Catch: java.lang.Exception -> Ld1
            r2.append(r1)     // Catch: java.lang.Exception -> Ld1
            r2.append(r3)     // Catch: java.lang.Exception -> Ld1
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld1
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld1
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld1
            return
        Ld1:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sto.hom.pre.white.ECShopInfoFirstPresenter$initMoreBtn$1$1"
            java.lang.String r2 = "com_bytedance_android_shopping_store_home_presenter_white_ECShopInfoFirstPresenter$initMoreBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS51S0100000_14.LIZ$20(Y.ACListenerS51S0100000_14, android.view.View):void");
    }

    public static void LIZ$23(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String str;
        C598000NQt value = ((ECShopHorizonSortBarPresenter) aCListenerS51S0100000_14.l0).LLJLILLLLZIIL().y.getValue();
        String simpleName = null;
        if (value != null) {
            str = value.c;
        } else {
            str = null;
        }
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        QContext qContext = ((ECShopHorizonSortBarPresenter) aCListenerS51S0100000_14.l0).getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        eCRouterService.openSchema(fragmentActivityFindFragmentActivity, str);
        ((ECShopHorizonSortBarPresenter) aCListenerS51S0100000_14.l0).LLJZ("click_ecom_component", null);
        ((ECShopHorizonSortBarPresenter) aCListenerS51S0100000_14.l0).LLJZ("click_ecom_element", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("detail", "openlayer")));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopHorizonSortBarPresenter$initSelectPanelEntry$1$1", "com_bytedance_android_shopping_store_hybridproduct_presenter_ECShopHorizonSortBarPresenter$initSelectPanelEntry$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        C611120NrH c611120NrH;
        String strLIZLLL;
        String strLIZLLL2;
        Activity activityFindActivity;
        aCListenerS51S0100000_14.getClass();
        if (!C06TT.LIZ(view.getId()) && (c611120NrH = ((WindowCouponPresenter) aCListenerS51S0100000_14.l0).o) != null && (strLIZLLL = c611120NrH.LIZLLL()) != null) {
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            Context context = ((WindowCouponPresenter) aCListenerS51S0100000_14.l0).getQContext().context();
            WindowCouponPresenter windowCouponPresenter = (WindowCouponPresenter) aCListenerS51S0100000_14.l0;
            windowCouponPresenter.getClass();
            Uri.Builder builderAppendQueryParameter = Uri.parse(strLIZLLL).buildUpon().appendQueryParameter("sec_author_id", windowCouponPresenter.LLJJL().i.getSecAuthorId()).appendQueryParameter("author_id", windowCouponPresenter.LLJJL().i.getAuthorId());
            View view2 = windowCouponPresenter.getView();
            Intrinsics.checkNotNullParameter(view2, "<this>");
            Context context2 = view2.getContext();
            if (context2 != null && (activityFindActivity = ECUIExtensionsKt.findActivity(context2)) != null) {
                strLIZLLL2 = C608470Nn0.LIZLLL(activityFindActivity);
            } else {
                strLIZLLL2 = null;
            }
            String string = builderAppendQueryParameter.appendQueryParameter("entrance_info", strLIZLLL2).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            eCRouterService.openSchema(context, string);
            WindowCouponBannerEvent windowCouponBannerEvent = new WindowCouponBannerEvent("coupon_popup_click");
            windowCouponBannerEvent.with(((WindowCouponPresenter) aCListenerS51S0100000_14.l0).LLJJL().f7344O);
            windowCouponBannerEvent.post(null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS51S0100000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowCouponPresenter$initClickForOnce$2$1", "com_bytedance_android_window_shop_holder_presenter_WindowCouponPresenter$initClickForOnce$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String str;
        aCListenerS51S0100000_14.getClass();
        if (!C06TT.LIZ(view.getId())) {
            WindowProductStoreEntryPresenter windowProductStoreEntryPresenter = (WindowProductStoreEntryPresenter) aCListenerS51S0100000_14.l0;
            C608260Nmf c608260Nmf = windowProductStoreEntryPresenter.d;
            if (c608260Nmf != null && (str = c608260Nmf.l) != null) {
                ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                eCUrlBuilder.addParam("entrance_location", "store_page_bottom");
                String storeSourcePage = ((ECWindowViewModel) windowProductStoreEntryPresenter.e.getValue()).i.getStoreSourcePage();
                String str2 = "";
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                eCUrlBuilder.addParam("store_source_page", storeSourcePage);
                String storeSourceMethod = ((ECWindowViewModel) windowProductStoreEntryPresenter.e.getValue()).i.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "";
                }
                eCUrlBuilder.addParam("store_source_method", storeSourceMethod);
                String storeGroupType = ((ECWindowViewModel) windowProductStoreEntryPresenter.e.getValue()).i.getStoreGroupType();
                if (storeGroupType != null) {
                    str2 = storeGroupType;
                }
                eCUrlBuilder.addParam("store_group_type", str2);
                ECRouterService.INSTANCE.openSchema(windowProductStoreEntryPresenter.getQContext().context(), eCUrlBuilder.build());
            }
            ((WindowProductStoreEntryPresenter) aCListenerS51S0100000_14.l0).T(WindowTabEventReporter.EventType.CLICK);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS51S0100000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowProductStoreEntryPresenter$onBind$3", "com_bytedance_android_window_shop_holder_presenter_WindowProductStoreEntryPresenter$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$30(Y.ACListenerS51S0100000_14 r8, android.view.View r9) {
        /*
            java.lang.Object r1 = r8.l0
            com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter r1 = (com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter) r1
            r1.getClass()
            com.bytedance.android.window.shop.holder.footer.FooterStatus r0 = com.bytedance.android.window.shop.holder.footer.FooterStatus.LOADING
            r1.LLLI(r0)
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel r2 = r1.LLJZIJLIL()
            com.bytedance.android.window.shop.widget.ToolBarView r0 = r1.l
            r7 = 0
            if (r0 == 0) goto L27
            X.0NkN r0 = r0.j
            if (r0 != 0) goto L1f
            java.lang.String r0 = "toolBarVO"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r7
        L1f:
            com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType r6 = r0.k
            if (r6 != 0) goto L29
            com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType r6 = com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType.SINGLECOLUMN
            if (r6 != 0) goto L29
        L27:
            com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType r6 = com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType.SINGLECOLUMN
        L29:
            r2.getClass()
            java.lang.String r0 = "layoutType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Long r3 = r2.r
            java.lang.Boolean r4 = r2.s
            java.lang.String r5 = r2.g
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel.il1(r2, r3, r4, r5, r6, r7)
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L86
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L92
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L86
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L92
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L86
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86
            r2.<init>()     // Catch: java.lang.Exception -> L86
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L86
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> L86
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L86
            if (r9 == 0) goto L73
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> L86
            java.lang.String r7 = r0.getSimpleName()     // Catch: java.lang.Exception -> L86
        L73:
            r2.append(r7)     // Catch: java.lang.Exception -> L86
            r2.append(r1)     // Catch: java.lang.Exception -> L86
            r2.append(r3)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L86
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L86
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L86
            return
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.wi.sho1.hom.tab.pre.ECWindowHybridTabPresenter$initStatusView$1$1"
            java.lang.String r2 = "com_bytedance_android_window_shop_home_tab_presenter_ECWindowHybridTabPresenter$initStatusView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS51S0100000_14.LIZ$30(Y.ACListenerS51S0100000_14, android.view.View):void");
    }

    public static void LIZ$31(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ECWindowTabPresenter eCWindowTabPresenter = (ECWindowTabPresenter) aCListenerS51S0100000_14.l0;
        eCWindowTabPresenter.getClass();
        eCWindowTabPresenter.LLJZIJLIL(FooterStatus.LOADING);
        eCWindowTabPresenter.LLJL().o.LIZIZ(WindowTypeSeparatedAdapter.f7355t, Boolean.TRUE);
        WindowTabViewModel windowTabViewModelLLJLILLLLZIIL = eCWindowTabPresenter.LLJLILLLLZIIL();
        WindowLayoutType layoutType = eCWindowTabPresenter.LLJL().k;
        windowTabViewModelLLJLILLLLZIIL.getClass();
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        windowTabViewModelLLJLILLLLZIIL.fl1(windowTabViewModelLLJLILLLLZIIL.n, windowTabViewModelLLJLILLLLZIIL.o, windowTabViewModelLLJLILLLLZIIL.g, layoutType, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.pre.ECWindowTabPresenter$initStatusView$1$1", "com_bytedance_android_window_shop_home_tab_presenter_ECWindowTabPresenter$initStatusView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated = (ECWindowTabPresenterDeprecated) aCListenerS51S0100000_14.l0;
        eCWindowTabPresenterDeprecated.getClass();
        eCWindowTabPresenterDeprecated.LLL(FooterStatus.LOADING);
        WindowTabViewModelDeprecated windowTabViewModelDeprecatedLLJLILLLLZIIL = eCWindowTabPresenterDeprecated.LLJLILLLLZIIL();
        WindowLayoutType layoutType = eCWindowTabPresenterDeprecated.LLJL().k;
        windowTabViewModelDeprecatedLLJLILLLLZIIL.getClass();
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        windowTabViewModelDeprecatedLLJLILLLLZIIL.dl1(windowTabViewModelDeprecatedLLJLILLLLZIIL.e, windowTabViewModelDeprecatedLLJLILLLLZIIL.f, windowTabViewModelDeprecatedLLJLILLLLZIIL.g, layoutType, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.pre.ECWindowTabPresenterDeprecated$initStatusView$1$1", "com_bytedance_android_window_shop_home_tab_presenter_ECWindowTabPresenterDeprecated$initStatusView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        aCListenerS51S0100000_14.getClass();
        if (!C06TT.LIZ(view.getId())) {
            C609040Nnv.LIZLLL(((ECWindowInnerFlowToolbarPresenter) aCListenerS51S0100000_14.l0).U(), "cart", new Pair[0]);
            ECWindowInnerFlowToolbarPresenter eCWindowInnerFlowToolbarPresenter = (ECWindowInnerFlowToolbarPresenter) aCListenerS51S0100000_14.l0;
            C357750Dta c357750Dta = eCWindowInnerFlowToolbarPresenter.d;
            if (c357750Dta != null) {
                String str = c357750Dta.LIZ;
                PageFinder pageFinderVia = PageFinder.via(eCWindowInnerFlowToolbarPresenter.getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                ECRouterService.INSTANCE.openSchema(eCWindowInnerFlowToolbarPresenter.getQContext().context(), C606020Nj3.LIZJ(null, pageFinderVia, str, "a1.b76473.c411713.d15548"));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS51S0100000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.pre.ECWindowInnerFlowToolbarPresenter$initShopCart$1", "com_bytedance_android_window_shop_innerflow_presenter_ECWindowInnerFlowToolbarPresenter$initShopCart$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ItemMobParam itemMobParamLJJJIL = ((C0YGZ) aCListenerS51S0100000_14.l0).LJJJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(((C0YGZ) aCListenerS51S0100000_14.l0).itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        itemMobParamLJJJIL.LJJLJ = btmSDK.createReportParams("c88580.d61153", pageFinderVia);
        PageFinder pageFinderVia2 = PageFinder.via(((C0YGZ) aCListenerS51S0100000_14.l0).itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        ((C0YGZ) aCListenerS51S0100000_14.l0).K2("shop_button", btmSDK.createJumpSourceBtmToken("c88580.d61153", pageFinderVia2, null));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.SearchAdCommodityShopViewHolder$bindScore$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_commercialize_SearchAdCommodityShopViewHolder$bindScore$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        ECFlashPromotionDialog eCFlashPromotionDialog = (ECFlashPromotionDialog) aCListenerS51S0100000_14.l0;
        InterfaceC623490OQu interfaceC623490OQu = eCFlashPromotionDialog.mCloseListener;
        if (interfaceC623490OQu != null) {
            C623430OQo c623430OQo = (C623430OQo) interfaceC623490OQu;
            ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OQs
            };
            eCEventV3.LJ(c623430OQo.LIZ.getEventParams());
            eCEventV3.LIZLLL("anchor_id", c623430OQo.LIZIZ.LIZJ);
            eCEventV3.LIZLLL("room_id", c623430OQo.LIZIZ.LIZIZ);
            eCEventV3.LIZLLL("commodity_id", c623430OQo.LIZ.getPromotionId());
            eCEventV3.LIZLLL("commodity_type", c623430OQo.LIZ.getEventItemType());
            eCEventV3.LJII();
            eCFlashPromotionDialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ECFlashPromotionDialog$1", "com_bytedance_android_livesdk_livecommerce_dialog_ECFlashPromotionDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        aCListenerS51S0100000_14.getClass();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopEnder, isEnderOn:");
        sb.append(C12RL.LIZ);
        LogUtil.LIZ("EnderUtil", StringBuilderCache.release(sb));
        if (C12RL.LIZ) {
            C12RL.LIZ = false;
            C12RL.LIZIZ();
            C12R8.LJ();
            C12TL.LJ((WorldTestActivity) aCListenerS51S0100000_14.l0, "Ender已停止", new DuxToastCenterLocation(0, 0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS51S0100000_14.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.WorldTestActivity$onCreate$14", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity$onCreate$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        AudioTrackDelayCursorView audioTrackDelayCursorView = ((KtvTuningPanelScene) aCListenerS51S0100000_14.l0).h;
        String simpleName = null;
        if (audioTrackDelayCursorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceAudioTrackDelayCursor");
            audioTrackDelayCursorView = null;
        }
        float f = audioTrackDelayCursorView.k;
        float f2 = audioTrackDelayCursorView.j;
        float f3 = audioTrackDelayCursorView.l;
        BigDecimal bigDecimalSubtract = new BigDecimal(String.valueOf(f)).subtract(new BigDecimal(String.valueOf(f2)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(bigDecimalSubtract.floatValue(), f3);
        audioTrackDelayCursorView.k = fCoerceAtLeast;
        int iLIZ = audioTrackDelayCursorView.LIZ(fCoerceAtLeast);
        InterfaceC618630O8c interfaceC618630O8c = audioTrackDelayCursorView.n;
        if (interfaceC618630O8c != null) {
            interfaceC618630O8c.LIZ(iLIZ);
        }
        audioTrackDelayCursorView.invalidate();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.kt.edi.tuning.ui.KtvTuningPanelScene$initView$6", "com_ss_android_ugc_aweme_tools_ktv_edit_tuning_ui_KtvTuningPanelScene$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        AudioTrackDelayCursorView audioTrackDelayCursorView = ((KtvTuningPanelScene) aCListenerS51S0100000_14.l0).h;
        String simpleName = null;
        if (audioTrackDelayCursorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceAudioTrackDelayCursor");
            audioTrackDelayCursorView = null;
        }
        float f = audioTrackDelayCursorView.k;
        float f2 = audioTrackDelayCursorView.j;
        float width = audioTrackDelayCursorView.getWidth() - audioTrackDelayCursorView.l;
        BigDecimal bigDecimalAdd = new BigDecimal(String.valueOf(f)).add(new BigDecimal(String.valueOf(f2)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(bigDecimalAdd.floatValue(), width);
        audioTrackDelayCursorView.k = fCoerceAtMost;
        int iLIZ = audioTrackDelayCursorView.LIZ(fCoerceAtMost);
        InterfaceC618630O8c interfaceC618630O8c = audioTrackDelayCursorView.n;
        if (interfaceC618630O8c != null) {
            interfaceC618630O8c.LIZ(iLIZ);
        }
        audioTrackDelayCursorView.invalidate();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.kt.edi.tuning.ui.KtvTuningPanelScene$initView$7", "com_ss_android_ugc_aweme_tools_ktv_edit_tuning_ui_KtvTuningPanelScene$initView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        Object next;
        aCListenerS51S0100000_14.getClass();
        String simpleName = null;
        if ((view instanceof LottieAnimationView) && view != null) {
            Iterator it = ((ArrayList) ((C590770MzY) aCListenerS51S0100000_14.l0).i).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C590790Mza) next).LIZ, view)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C590790Mza c590790Mza = (C590790Mza) next;
            if (c590790Mza != null) {
                ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.lottieClicked", ((C590770MzY) aCListenerS51S0100000_14.l0).g, MapsKt__MapsKt.mapOf(TuplesKt.to("container_id", c590790Mza.LIZLLL), TuplesKt.to("click_id", c590790Mza.LJ)), false, false));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.js.ECMallMountLottieJsb$onLottieViewClickListener$1", "com_bytedance_android_shopping_mall_homepage_jsb_ECMallMountLottieJsb$onLottieViewClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws NumberFormatException {
        String simpleName;
        long j;
        ECFlashPromotionDialog eCFlashPromotionDialog = (ECFlashPromotionDialog) aCListenerS51S0100000_14.l0;
        InterfaceC623500OQv interfaceC623500OQv = eCFlashPromotionDialog.mGoBuyListener;
        if (interfaceC623500OQv != null) {
            final String scheme = eCFlashPromotionDialog.mECUIPromotion.getScheme();
            final ECFlashPromotionDialog eCFlashPromotionDialog2 = (ECFlashPromotionDialog) aCListenerS51S0100000_14.l0;
            final C623410OQm c623410OQm = (C623410OQm) interfaceC623500OQv;
            InterfaceC624990OWo interfaceC624990OWoLIZIZ = C624970OWm.LIZIZ();
            Context context = c623410OQm.LIZ;
            String eventItemType = c623410OQm.LIZIZ.getEventItemType();
            if (eventItemType != null) {
                try {
                    j = Long.parseLong(eventItemType);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecn5", "palon", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                interfaceC624990OWoLIZIZ.checkLawHint(context, j, new Function2<Boolean, Boolean, Unit>(scheme, eCFlashPromotionDialog2) { // from class: X.0OQj
                    public final /* synthetic */ DialogInterface a;

                    @Override // kotlin.jvm.functions.Function2
                    public final Unit invoke(Boolean bool, Boolean bool2) throws JSONException {
                        String pageId;
                        Dialog dialog;
                        JSONObject jSONObject = null;
                        if (bool.booleanValue()) {
                            C623410OQm c623410OQm2 = this.b;
                            C623390OQk c623390OQk = c623410OQm2.LJ;
                            ECUIPromotion promotion = c623410OQm2.LIZIZ;
                            Context context2 = c623410OQm2.LIZ;
                            ECFlashPromotionDialog eCFlashPromotionDialog3 = c623410OQm2.LIZJ;
                            if (c623390OQk.LJII != null) {
                                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c29961.d60805", Boolean.TRUE);
                                btmItemBuilder.withView(eCFlashPromotionDialog3.getDialogView());
                                WeakReference<Dialog> weakReference = c623390OQk.LIZ;
                                if (weakReference != null && (dialog = weakReference.get()) != null && dialog.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow()) != null) {
                                    pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow())));
                                } else {
                                    pageId = null;
                                }
                                LiveRoomParams liveRoomParams = c623390OQk.LJI;
                                Intrinsics.checkNotNullParameter(promotion, "promotion");
                                AbsBaseParams absBaseParamsOrEmpty = BaseParamsKt.orEmpty(liveRoomParams);
                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PageParams.class);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("carrier_type", "live_bubble");
                                PromotionParams promotionParams = (PromotionParams) absBaseParamsOrEmpty.buildParams(orCreateKotlinClass, new PageParams.Factory("c29961.d60805", pageId, C0OM1.LIZIZ, C624010OSu.LIZIZ, "live_button", jSONObject2, jSONObject, 64)).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(promotion));
                                IPromotionJumpDispatcher iPromotionJumpDispatcher = c623390OQk.LJII;
                                IPromotionJumpDispatcher.LIZ.getClass();
                                iPromotionJumpDispatcher.LIZJ(promotionParams, "button", C0OOF.LIZ(promotion, "button"), "c29961.d60805", btmItemBuilder, eCFlashPromotionDialog3.getDialogView(), false);
                                c623390OQk.LJII.LJII(context2, "button", promotionParams, BtmUtilsKt.LIZLLL(PageFinder.via(eCFlashPromotionDialog3.getDialogView()), "c29961.d60805"), null, eCFlashPromotionDialog3.getDialogView(), null);
                            }
                            this.a.dismiss();
                        }
                        return null;
                    }

                    {
                        this.a = eCFlashPromotionDialog2;
                    }
                });
            } else {
                j = -1;
                interfaceC624990OWoLIZIZ.checkLawHint(context, j, new Function2<Boolean, Boolean, Unit>(scheme, eCFlashPromotionDialog2) { // from class: X.0OQj
                    public final /* synthetic */ DialogInterface a;

                    @Override // kotlin.jvm.functions.Function2
                    public final Unit invoke(Boolean bool, Boolean bool2) throws JSONException {
                        String pageId;
                        Dialog dialog;
                        JSONObject jSONObject = null;
                        if (bool.booleanValue()) {
                            C623410OQm c623410OQm2 = this.b;
                            C623390OQk c623390OQk = c623410OQm2.LJ;
                            ECUIPromotion promotion = c623410OQm2.LIZIZ;
                            Context context2 = c623410OQm2.LIZ;
                            ECFlashPromotionDialog eCFlashPromotionDialog3 = c623410OQm2.LIZJ;
                            if (c623390OQk.LJII != null) {
                                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c29961.d60805", Boolean.TRUE);
                                btmItemBuilder.withView(eCFlashPromotionDialog3.getDialogView());
                                WeakReference<Dialog> weakReference = c623390OQk.LIZ;
                                if (weakReference != null && (dialog = weakReference.get()) != null && dialog.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow()) != null) {
                                    pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow())));
                                } else {
                                    pageId = null;
                                }
                                LiveRoomParams liveRoomParams = c623390OQk.LJI;
                                Intrinsics.checkNotNullParameter(promotion, "promotion");
                                AbsBaseParams absBaseParamsOrEmpty = BaseParamsKt.orEmpty(liveRoomParams);
                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PageParams.class);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("carrier_type", "live_bubble");
                                PromotionParams promotionParams = (PromotionParams) absBaseParamsOrEmpty.buildParams(orCreateKotlinClass, new PageParams.Factory("c29961.d60805", pageId, C0OM1.LIZIZ, C624010OSu.LIZIZ, "live_button", jSONObject2, jSONObject, 64)).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(promotion));
                                IPromotionJumpDispatcher iPromotionJumpDispatcher = c623390OQk.LJII;
                                IPromotionJumpDispatcher.LIZ.getClass();
                                iPromotionJumpDispatcher.LIZJ(promotionParams, "button", C0OOF.LIZ(promotion, "button"), "c29961.d60805", btmItemBuilder, eCFlashPromotionDialog3.getDialogView(), false);
                                c623390OQk.LJII.LJII(context2, "button", promotionParams, BtmUtilsKt.LIZLLL(PageFinder.via(eCFlashPromotionDialog3.getDialogView()), "c29961.d60805"), null, eCFlashPromotionDialog3.getDialogView(), null);
                            }
                            this.a.dismiss();
                        }
                        return null;
                    }

                    {
                        this.a = eCFlashPromotionDialog2;
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.di.ECFlashPromotionDialog$2", "com_bytedance_android_livesdk_livecommerce_dialog_ECFlashPromotionDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String simpleName;
        MutableLiveData<PlaybackPromotionListDataSource> mutableLiveData;
        PlaybackPromotionListDataSource value;
        C0OGK c0ogk = (C0OGK) ((PlaybackPromotionListRootPresenter) aCListenerS51S0100000_14.l0).a.getValue();
        if (c0ogk.f != PlaybackPromotionListDataSource.LoadState.LOADING && (mutableLiveData = ((C0OGR) c0ogk.h.getValue()).LIZLLL) != null && (value = mutableLiveData.getValue()) != null) {
            value.LJFF();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.lis.PlaybackPromotionListRootPresenter$onBind$1$1", "com_bytedance_android_livesdk_livecommerce_playback_list_PlaybackPromotionListRootPresenter$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String itemBtm;
        C0OXX c0oxxLIZ;
        ECUIPromotion value;
        QLiveData<ECUIPromotion> qLiveData;
        C0OV6 c0ov6;
        RealRoomController realRoomControllerLJJIIJ;
        EntryController entryControllerLJJIIJZLJL;
        C625320OXv c625320OXvLJJJJ;
        IBottomRightCardBtmInfo iBottomRightCardBtmInfo;
        ExplainCardViewModel explainCardViewModel = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
        String simpleName = null;
        if (explainCardViewModel == null || (iBottomRightCardBtmInfo = explainCardViewModel.f) == null || (itemBtm = iBottomRightCardBtmInfo.getItemBtm()) == null) {
            itemBtm = "";
        }
        ExplainCardViewModel explainCardViewModel2 = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
        if (explainCardViewModel2 != null && (c0ov6 = explainCardViewModel2.g) != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (entryControllerLJJIIJZLJL = realRoomControllerLJJIIJ.LJJIIJZLJL()) != null && (c625320OXvLJJJJ = entryControllerLJJIIJZLJL.LJJJJ()) != null) {
            c0oxxLIZ = c625320OXvLJJJJ.LIZ("livesdk_live_room", null);
        } else {
            c0oxxLIZ = null;
        }
        PageFinder pageFinderVia = PageFinder.via(((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).getView());
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "live");
        EcomBcmTracker.setUnitParams(pageFinderVia, bcmParams);
        AuctionV2CardPresenter auctionV2CardPresenter = (AuctionV2CardPresenter) aCListenerS51S0100000_14.l0;
        ExplainCardViewModel explainCardViewModel3 = auctionV2CardPresenter.b;
        if (explainCardViewModel3 != null) {
            Context context = auctionV2CardPresenter.getQContext().context();
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(itemBtm, Boolean.TRUE);
            btmItemBuilder.withView(((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).getView());
            ExplainCardViewModel.bl1(explainCardViewModel3, context, "blank", itemBtm, btmItemBuilder, BtmSDK.INSTANCE.getPageId(PageFinder.via(((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).getQuery().view())), ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).getView(), c0oxxLIZ, 260);
        }
        AuctionV2CardPresenter auctionV2CardPresenter2 = (AuctionV2CardPresenter) aCListenerS51S0100000_14.l0;
        String ec_live_auction_card_report_path = ECLiveABUtils.INSTANCE.getEC_LIVE_AUCTION_CARD_REPORT_PATH();
        Intrinsics.checkNotNullExpressionValue(ec_live_auction_card_report_path, "<get-EC_LIVE_AUCTION_CARD_REPORT_PATH>(...)");
        ExplainCardViewModel explainCardViewModel4 = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
        if (explainCardViewModel4 != null && (qLiveData = explainCardViewModel4.j) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        auctionV2CardPresenter2.V(value, ec_live_auction_card_report_path);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.pre.AuctionV2CardPresenter$bindClick$3", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_presenter_AuctionV2CardPresenter$bindClick$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        int iLJFF;
        String schema;
        String btmCD;
        Context context;
        Context context2;
        Map<String, String> bcmData;
        BaseViewHolder baseViewHolder = ((LiveHeaderView) aCListenerS51S0100000_14.l0).c;
        int iLJFF2 = -2;
        if (baseViewHolder != null) {
            iLJFF = ToolsKt.LJFF(baseViewHolder);
        } else {
            iLJFF = -2;
        }
        LiveHeaderView liveHeaderView = (LiveHeaderView) aCListenerS51S0100000_14.l0;
        Integer numValueOf = Integer.valueOf(iLJFF);
        VideoCardData.Companion.LiveHeader liveHeader = liveHeaderView.a;
        String simpleName = null;
        if (liveHeader != null && (schema = liveHeader.getSchema()) != null) {
            if (numValueOf != null) {
                iLJFF2 = numValueOf.intValue();
            } else {
                BaseViewHolder baseViewHolder2 = liveHeaderView.c;
                if (baseViewHolder2 != null) {
                    iLJFF2 = ToolsKt.LJFF(baseViewHolder2);
                }
            }
            VideoCardData.Companion.LiveHeader liveHeader2 = liveHeaderView.a;
            if (liveHeader2 == null || (btmCD = liveHeader2.getBtmCD()) == null) {
                btmCD = "c9582.d3197";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(btmCD);
            sb.append("_i");
            sb.append(iLJFF2 + 1);
            String strRelease = StringBuilderCache.release(sb);
            if (BtmSDK.INSTANCE.useV2Api()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                VideoCardData.Companion.LiveHeader liveHeader3 = liveHeaderView.a;
                if (liveHeader3 != null && (bcmData = liveHeader3.getBcmData()) != null) {
                    linkedHashMap.putAll(bcmData);
                }
                C0N2Y c0n2y = C0N2Y.LIZ;
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", strRelease), TuplesKt.to("bcm", linkedHashMap));
                PageFinder pageFinderVia = PageFinder.via(liveHeaderView.b);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                View view2 = liveHeaderView.b;
                if (view2 != null) {
                    context2 = view2.getContext();
                } else {
                    context2 = null;
                }
                c0n2y.getClass();
                schema = C0N2Y.LIZ(schema, mapMapOf, pageFinderVia, context2, false);
            } else {
                BaseViewHolder baseViewHolder3 = liveHeaderView.c;
                View view3 = liveHeaderView.b;
                if (baseViewHolder3 != null && view3 != null) {
                    ToolsKt.LJJ(baseViewHolder3, view3, strRelease, null);
                }
            }
            C591820N2z.LIZ.getClass();
            Intrinsics.checkNotNullParameter(schema, "schema");
            String strLIZ = new C279260AqH(schema, new C279270AqI(iLJFF2, C591820N2z.LIZIZ)).LIZ();
            C0N30 c0n30 = C0N30.LIZIZ;
            View view4 = liveHeaderView.b;
            if (view4 != null) {
                context = view4.getContext();
            } else {
                context = null;
            }
            c0n30.LIZIZ(context, strLIZ, null);
            Function1<? super String, Unit> function1 = liveHeaderView.e;
            if (function1 != null) {
                function1.invoke(strLIZ);
            }
        }
        ((LiveHeaderView) aCListenerS51S0100000_14.l0).E1(iLJFF, "video_live_header_click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS51S0100000_14.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.LiveHeaderView$1", "com_bytedance_android_shopping_mall_homepage_card_common_LiveHeaderView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws JSONException {
        int i;
        C0NVE c0nve = (C0NVE) aCListenerS51S0100000_14.l0;
        C0NVD c0nvd = c0nve.b;
        String simpleName = null;
        if (c0nvd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd = null;
        }
        ShopAggregateParam shopAggregateParamYk1 = c0nvd.Yk1();
        if (shopAggregateParamYk1 != null) {
            C0NVH c0nvh = new C0NVH();
            c0nvh.g = shopAggregateParamYk1.getStoreAccountParam().getUserId();
            c0nvh.b = shopAggregateParamYk1.getEntranceLocation();
            if (shopAggregateParamYk1.isPreview()) {
                i = 1;
            } else {
                i = 0;
            }
            c0nvh.d = i;
            c0nvh.e = "shop";
            c0nvh.f = shopAggregateParamYk1.getPageName();
            c0nvh.a = "store_page";
            c0nvh.c = shopAggregateParamYk1.getTempId();
            c0nvh.post(null, null);
            JSONObject jSONObject = new JSONObject();
            if (shopAggregateParamYk1.isEcShare()) {
                jSONObject.put("is_ec_shopping", 1);
                jSONObject.put("share_content", shopAggregateParamYk1.getShareContent());
                jSONObject.put("share_object", shopAggregateParamYk1.getShareObject());
            } else {
                jSONObject.put("is_ec_shopping", 0);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ECUrlBuilder eCUrlBuilder = new ECUrlBuilder("sslocal://goods/store/search");
            eCUrlBuilder.addNotNullParam("uid", shopAggregateParamYk1.getStoreAccountParam().getUserId());
            eCUrlBuilder.addNotNullParam("sec_uid", shopAggregateParamYk1.getStoreAccountParam().getSecUserId());
            eCUrlBuilder.addNotNullParam("sec_shop_id", shopAggregateParamYk1.getSecShopId());
            eCUrlBuilder.addNotNullParam("shop_id", shopAggregateParamYk1.getShopId());
            eCUrlBuilder.addNotNullParam("enter_from", shopAggregateParamYk1.getEnterFrom());
            eCUrlBuilder.addNotNullParam("enter_method", shopAggregateParamYk1.getEnterMethod());
            eCUrlBuilder.addNotNullParam("which_account", shopAggregateParamYk1.getWhichAccount());
            eCUrlBuilder.addNotNullParam("share_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            String strBuild = eCUrlBuilder.build();
            PageFinder pageFinderVia = PageFinder.via((Fragment) c0nve.a);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strLIZ = C605970Niy.LIZ(null, pageFinderVia, strBuild, "a1.b56317.c587067.d88494");
            QContext qContext = c0nve.getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            eCRouterService.openAllSchema(strLIZ, fragmentActivityFindFragmentActivity);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.agg.pre.ShopAggregatePageGroupPresenter$initSearchIcon$1$1", "com_bytedance_android_shopping_store_aggregate_presenter_ShopAggregatePageGroupPresenter$initSearchIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$26(Y.ACListenerS51S0100000_14 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS51S0100000_14.LIZ$26(Y.ACListenerS51S0100000_14, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0N7X, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public static void LIZ$37(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) throws JSONException {
        String str;
        int iLIZ;
        int iLIZ2;
        Pair<Boolean, String> pairK7;
        MutableLiveData mutableLiveData;
        C0N7V c0n7v;
        String str2 = ((C592960N7j) ((MCTFTabComponent) aCListenerS51S0100000_14.l0).getViewModel()).g;
        String simpleName = null;
        if (str2 != null) {
            MallCategoryTabLogicComponent mallCategoryTabLogicComponent = ((MCTFTabComponent) aCListenerS51S0100000_14.l0).g;
            if (mallCategoryTabLogicComponent == null || (mutableLiveData = mallCategoryTabLogicComponent.LIZLLL().d) == null || (c0n7v = (C0N7V) mutableLiveData.getValue()) == null || (str = c0n7v.LIZ) == null) {
                str = "0";
            }
            List<MallCategoryTab> list = ((MCTFMiddleware) ((MCTFTabComponent) aCListenerS51S0100000_14.l0).LIZLLL()).LJII.LIZ;
            if (list != null) {
                ViewGroup viewGroup = ((MCTFTabComponent) aCListenerS51S0100000_14.l0).d;
                if (viewGroup != null) {
                    iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(viewGroup.getTop()));
                } else {
                    iLIZ = 85;
                }
                ViewGroup viewGroup2 = ((MCTFTabComponent) aCListenerS51S0100000_14.l0).d;
                if (viewGroup2 != null) {
                    iLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(viewGroup2.getHeight()));
                } else {
                    iLIZ2 = ViewConfigHelper.LIZIZ().LJ;
                }
                final C0N7Y c0n7y = ((MCTFTabComponent) aCListenerS51S0100000_14.l0).h;
                if (c0n7y != null) {
                    if (c0n7y.LIZIZ == null) {
                        ?? r1 = new JsEventSubscriber() { // from class: X.0N7X
                            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                                String str3;
                                C0N68 c0n68LIZJ;
                                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                XReadableMap params = jsEvent.getParams();
                                if (params != null && XCollectionsKt.optStringOrNull(params, "tabId", "") != null && (str3 = c0n7y.LIZ) != null && (c0n68LIZJ = C585360Mqp.LIZJ()) != null) {
                                    c0n68LIZJ.Cp(str3);
                                }
                            }
                        };
                        EventCenter.registerJsEventSubscriber("ec.mallSelectCategoryTab", r1);
                        c0n7y.LIZIZ = r1;
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator<MallCategoryTab> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(ECHybridGsonUtilKt.toJSONObject(it.next()));
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("max_font_len", 4);
                    jSONObject.put("tabid", str);
                    jSONObject.put("top_tab", "0");
                    jSONObject.put("margintop", iLIZ + 2);
                    jSONObject.put("tab_container_height", iLIZ2);
                    jSONObject.put("mall_category_tab_list", jSONArray);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", 1);
                    jSONObject2.put("schema", str2);
                    jSONObject2.put("data", jSONObject);
                    jSONObject2.put("mask_click_close", true);
                    jSONObject2.put("enter_type", "center");
                    jSONObject2.put("use_anim", false);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("priority", 0);
                    jSONObject3.put("popup_config", jSONObject2);
                    jSONObject3.put("parent", "global");
                    jSONObject3.put("z_index", 100);
                    C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
                    if (c0n68LIZJ != null && (pairK7 = c0n68LIZJ.k7(jSONObject3)) != null && pairK7.getFirst().booleanValue()) {
                        c0n7y.LIZ = pairK7.getSecond();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.com3.MCTFTabComponent$initListener$1", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_component_MCTFTabComponent$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS51S0100000_14 aCListenerS51S0100000_14, View view) {
        String buttonBtm;
        C0OXX c0oxxLIZ;
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        ECAuctionInfo eCAuctionInfo;
        ECUIPromotion value2;
        QLiveData<ECUIPromotion> qLiveData2;
        C0OV6 c0ov6;
        RealRoomController realRoomControllerLJJIIJ;
        EntryController entryControllerLJJIIJZLJL;
        C625320OXv c625320OXvLJJJJ;
        IBottomRightCardBtmInfo iBottomRightCardBtmInfo;
        ExplainCardViewModel explainCardViewModel = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
        String simpleName = null;
        if (explainCardViewModel != null && (iBottomRightCardBtmInfo = explainCardViewModel.f) != null) {
            buttonBtm = iBottomRightCardBtmInfo.getButtonBtm();
        } else {
            buttonBtm = null;
        }
        ExplainCardViewModel explainCardViewModel2 = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
        if (explainCardViewModel2 != null && (c0ov6 = explainCardViewModel2.g) != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (entryControllerLJJIIJZLJL = realRoomControllerLJJIIJ.LJJIIJZLJL()) != null && (c625320OXvLJJJJ = entryControllerLJJIIJZLJL.LJJJJ()) != null) {
            c0oxxLIZ = c625320OXvLJJJJ.LIZ("livesdk_live_room", null);
        } else {
            c0oxxLIZ = null;
        }
        AuctionV2CardPresenter auctionV2CardPresenter = (AuctionV2CardPresenter) aCListenerS51S0100000_14.l0;
        ExplainCardViewModel explainCardViewModel3 = auctionV2CardPresenter.b;
        if (explainCardViewModel3 != null) {
            ExplainCardViewModel.bl1(explainCardViewModel3, auctionV2CardPresenter.getQContext().context(), "button", buttonBtm, null, BtmSDK.INSTANCE.getPageId(PageFinder.via(((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).getQuery().view())), ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).getQuery().view(), c0oxxLIZ, 276);
        }
        ExplainCardViewModel explainCardViewModel4 = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
        if (explainCardViewModel4 != null && (qLiveData = explainCardViewModel4.j) != null && (value = qLiveData.getValue()) != null && (eCAuctionInfo = value.auctionV2) != null && eCAuctionInfo.getStatus() == 1) {
            AuctionV2CardPresenter auctionV2CardPresenter2 = (AuctionV2CardPresenter) aCListenerS51S0100000_14.l0;
            String ec_live_auction_card_report_path = ECLiveABUtils.INSTANCE.getEC_LIVE_AUCTION_CARD_REPORT_PATH();
            Intrinsics.checkNotNullExpressionValue(ec_live_auction_card_report_path, "<get-EC_LIVE_AUCTION_CARD_REPORT_PATH>(...)");
            ExplainCardViewModel explainCardViewModel5 = ((AuctionV2CardPresenter) aCListenerS51S0100000_14.l0).b;
            if (explainCardViewModel5 != null && (qLiveData2 = explainCardViewModel5.j) != null) {
                value2 = qLiveData2.getValue();
            } else {
                value2 = null;
            }
            auctionV2CardPresenter2.V(value2, ec_live_auction_card_report_path);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0100000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.pre.AuctionV2CardPresenter$bindClick$2", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_presenter_AuctionV2CardPresenter$bindClick$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
