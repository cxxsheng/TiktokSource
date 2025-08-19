package Y;

import X.C0D0O;
import X.C0D3C;
import X.C0D83;
import X.C0D8U;
import X.C0D9A;
import X.C0D9B;
import X.C0D9E;
import X.C0DCU;
import X.C0DE8;
import X.C0DHT;
import X.C0DHV;
import X.C0DIB;
import X.C0DIC;
import X.C0DIL;
import X.C0DNT;
import X.C0DP0;
import X.C0DPY;
import X.C0DQ7;
import X.C0DS8;
import X.C0E05;
import X.C0E4R;
import X.C0XNL;
import X.C15VB;
import X.C2168708Uw;
import X.C2271741DpB;
import X.C291590BOg;
import X.C318920CVj;
import X.C326900Ckv;
import X.C329450Cp2;
import X.C329570CpE;
import X.C330200CqF;
import X.C331280Crz;
import X.C332720CuJ;
import X.C333250CvA;
import X.C337620D5h;
import X.C340230DFi;
import X.C342030DMg;
import X.C342070DMk;
import X.C342090DMm;
import X.C342200DMx;
import X.C342290DNg;
import X.C342770DPc;
import X.C342790DPe;
import X.C342820DPh;
import X.C342910DPq;
import X.C343730DSu;
import X.C343870DTi;
import X.C344590DWc;
import X.C348250DeG;
import X.C348550Dek;
import X.C348660Dev;
import X.C348890DfI;
import X.C349210Dfo;
import X.C349310Dfy;
import X.C349920Dgx;
import X.C350590Di2;
import X.C350610Di4;
import X.C352390Dkw;
import X.C353740Dn7;
import X.C362780E4b;
import X.C5804027z;
import X.C598970NUm;
import X.C600710NaU;
import X.C600720NaV;
import X.InterfaceC323380CfF;
import X.InterfaceC330220CqH;
import X.InterfaceC333270CvC;
import X.InterfaceC349290Dfw;
import X.ViewOnClickListenerC600610NaK;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.presenter.HeaderOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.gallery2.GalleryAdapter;
import com.bytedance.android.ec.core.gallery2.GalleryViewer;
import com.bytedance.android.ec.core.gallery2.TitleIndicator;
import com.bytedance.android.ec.core.gallery2.opt.GalleryViewerV2;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.OpenDebugPanelSource;
import com.bytedance.android.ec.local.api.slice.ISliceDebugService;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.promotion.CommentTagInfo;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.anchorv3.CategoryInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionCustomButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStoreEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTagDialog;
import com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetDialog;
import com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM;
import com.bytedance.android.shopping.anchorv3.dualstream.holders.DualStreamItemVH;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv4.dto.business.EmptyShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.feed.cardlist.contentcard.container.ContentCardInflowFragment;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;
import com.bytedance.android.shopping.feed.resourcecard.frequency.ResourceCardFreqController;
import com.bytedance.android.shopping.feed.view.InnerFeedPageRightWidget;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.action.ProductFeedActionHelper;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.ui.vh.InFeedCardProductVH;
import com.bytedance.android.shopping.inflow.product.MixedProductFeedFragment;
import com.bytedance.android.shopping.inflow.product.ProductFeedFragment;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardCartInfo;
import com.bytedance.android.shopping.inflow.product.model.FeedCardExtra;
import com.bytedance.android.shopping.inflow.product.ui.vh.FeedProductCardVH;
import com.bytedance.android.shopping.inflow.product.ui.vh.MixedProductCardVH;
import com.bytedance.android.shopping.inflow.product.viewmodel.MixedProductFeedViewModel;
import com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.searchsimilar.SimilarProductFragment;
import com.bytedance.android.shopping.sku.common.monitor.business.SkuBusinessMonitor;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.dragon.reader.lib.drawlevel.FootnoteHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiSpuRateListFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.PageFragmentViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ACListenerS44S0100000_7 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$11(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ((ToggleBottomSheetDialog) aCListenerS44S0100000_7.l0).lambda$configDialog$0(view);
    }

    public static final void onClick$36(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ((com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetDialog) aCListenerS44S0100000_7.l0).lambda$wrapInBottomSheet$0(view);
    }

    public static final void onClick$74(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ((com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetDialog) aCListenerS44S0100000_7.l0).lambda$wrapInBottomSheet$0(view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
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
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
            case 76:
                onClick$76(this, view);
                break;
            case 77:
                onClick$77(this, view);
                break;
        }
    }

    public ACListenerS44S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$0(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$1(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$10(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$10(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$12(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$11(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$13(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$12(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$14(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$13(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$15(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException, NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$14(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$16(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$15(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$17(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$16(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$18(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$17(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$19(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$18(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$2(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$2(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$20(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$19(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$21(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$20(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$22(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$21(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$23(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$22(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$24(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$23(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$25(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$24(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$26(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$25(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$27(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$26(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$28(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$27(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$29(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$28(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$3(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$3(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$30(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$29(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$31(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$30(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$32(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$31(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$33(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$32(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$34(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$33(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$35(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$34(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$37(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$35(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$38(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$36(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$39(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$37(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$4(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$4(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$40(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$38(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$41(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$39(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$42(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$40(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$43(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$41(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$44(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$42(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$45(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$43(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$46(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$44(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$47(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$45(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$48(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$46(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$49(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$47(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$5(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$5(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$50(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$48(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$51(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$49(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$52(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$50(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$53(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$51(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$54(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$52(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$55(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$53(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$56(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$54(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$57(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$55(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$58(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$56(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$59(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$57(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$6(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$6(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$60(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$58(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$61(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$59(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$62(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$60(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$63(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$61(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$64(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$62(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$65(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$63(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$66(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$64(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$67(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$65(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$68(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$66(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$69(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$67(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$7(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$7(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$70(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$68(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$71(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$69(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$72(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$70(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$73(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$71(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$75(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$72(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$76(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$73(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$77(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$74(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$74(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$8(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$8(aCListenerS44S0100000_7, view);
        }
    }

    public static final void onClick$9(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS44S0100000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0100000_7.class.getName());
            LIZ$9(aCListenerS44S0100000_7, view);
        }
    }

    public static void LIZ$0(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        ECBaseHostService.INSTANCE.getIECSPService().setBoolean("bff_snapshot_switch", ((SwitchCompat) aCListenerS44S0100000_7.l0).isChecked());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.SceneListFragment$configBffSnapshotSwitch$1$1", "com_bytedance_android_ec_common_impl_debugtool_SceneListFragment$configBffSnapshotSwitch$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        ECBaseHostService.INSTANCE.getIECSPService().setBoolean("platform_switch", ((SwitchCompat) aCListenerS44S0100000_7.l0).isChecked());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.SceneListFragment$configBffSnapshotSwitch$2$1", "com_bytedance_android_ec_common_impl_debugtool_SceneListFragment$configBffSnapshotSwitch$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = ((C342910DPq) aCListenerS44S0100000_7.l0).a;
        String simpleName = null;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        matchPurchaseGroupViewModel.n.setValue(Boolean.TRUE);
        matchPurchaseGroupViewModel.c.getClass();
        MatchPurchaseRepository.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.mat4.pre.MatchPurchaseLivePresenter$initViews$1", "com_bytedance_android_shopping_anchorv3_matchpurchase_presenter_MatchPurchaseLivePresenter$initViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ProductListManager productListManager = (ProductListManager) aCListenerS44S0100000_7.l0;
        ProductItem productItem = productListManager.f7050m;
        String simpleName = null;
        if (productItem != null) {
            if (!Intrinsics.areEqual(productItem.getPromotionId(), productListManager.l)) {
                productListManager.LJIIL(productItem, true, null);
            } else {
                productListManager.LJIIJ(true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.ProductListManager$initView$2", "com_bytedance_android_shopping_anchorv4_productlist_ProductListManager$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        GalleryFragment galleryFragment = (GalleryFragment) aCListenerS44S0100000_7.l0;
        galleryFragment.openSimilar(galleryFragment.getGalleryItem(galleryFragment.getCurrentPosition()), ((GalleryFragment) aCListenerS44S0100000_7.l0).eventManager, "bottom_left_find_same");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.GalleryFragment$onViewCreated$6$2", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_GalleryFragment$onViewCreated$6$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        GalleryFragment galleryFragment = (GalleryFragment) aCListenerS44S0100000_7.l0;
        galleryFragment.openSimilar(galleryFragment.getGalleryItem(galleryFragment.getCurrentPosition()), ((GalleryFragment) aCListenerS44S0100000_7.l0).eventManager, "bottom_left_find_same");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.GalleryFragment$onViewCreated$7$2", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_GalleryFragment$onViewCreated$7$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ISliceDebugService iSliceDebugServiceSliceDebugShopping;
        aCListenerS44S0100000_7.getClass();
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iSliceDebugServiceSliceDebugShopping = eCLocalService.sliceDebugShopping()) != null) {
            iSliceDebugServiceSliceDebugShopping.setShowSliceTag(((SwitchCompat) aCListenerS44S0100000_7.l0).isChecked());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.SceneListFragment$configBffSnapshotSwitch$3$1", "com_bytedance_android_ec_common_impl_debugtool_SceneListFragment$configBffSnapshotSwitch$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        TabIndicator tabIndicator = (TabIndicator) aCListenerS44S0100000_7.l0;
        C333250CvA c333250CvA = tabIndicator.LJIIL;
        if (c333250CvA != null) {
            View view2 = c333250CvA.LIZIZ;
            if (view2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(view2, c333250CvA.LIZJ);
            }
            PopupWindow popupWindow = c333250CvA.LIZ;
            if (popupWindow != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            }
        }
        InterfaceC333270CvC interfaceC333270CvC = tabIndicator.LJ;
        if (interfaceC333270CvC != null) {
            interfaceC333270CvC.openSimilar("top_right_find_same");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.w.TabIndicator$setup$4", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_widget_TabIndicator$setup$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((BuyNowFragment) aCListenerS44S0100000_7.l0).xV().d.LJIIIIZZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con.BuyNowFragment$initDebug$3", "com_bytedance_android_shopping_buynow_container_BuyNowFragment$initDebug$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        BuyNowLog.LIZLLL("BuyNowTouchMaskView", "loading mask onClick");
        C353740Dn7 c353740Dn7 = ((BuyNowViewModel) aCListenerS44S0100000_7.l0).c;
        if (c353740Dn7 != null) {
            c353740Dn7.LIZ("buynow_error_monitor", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "loading_mask_click")));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.wid.BuyNowTouchMaskView$setMaskOnClick$1", "com_bytedance_android_shopping_buynow_widgets_BuyNowTouchMaskView$setMaskOnClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        if (((C15VB) aCListenerS44S0100000_7.l0).d.isPlaying()) {
            ((C15VB) aCListenerS44S0100000_7.l0).pause();
        } else {
            C15VB c15vb = (C15VB) aCListenerS44S0100000_7.l0;
            c15vb.d.play();
            c15vb.i.setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentgallery.v.CommentGalleryVideoVHNew$2", "com_bytedance_android_shopping_commentgallery_view_CommentGalleryVideoVHNew$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        C0DP0 c0dp0 = ((ContentCardInflowFragment) aCListenerS44S0100000_7.l0).inflowContainer;
        if (c0dp0 != null) {
            c0dp0.LIZ().LIZJ(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.contentcard.con.ContentCardInflowFragment$onViewCreated$2", "com_bytedance_android_shopping_feed_cardlist_contentcard_container_ContentCardInflowFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        C0D8U c0d8u;
        ProductFeedContentFragment productFeedContentFragment = (ProductFeedContentFragment) aCListenerS44S0100000_7.l0;
        int i = ProductFeedContentFragment.W;
        if (!productFeedContentFragment.isDetached() && !productFeedContentFragment.isDestroyed() && productFeedContentFragment.getActivity() != null && (c0d8u = productFeedContentFragment.s) != null) {
            c0d8u.close(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.fra.ProductFeedContentFragment$closeListener$1", "com_bytedance_android_shopping_feed_fragment_ProductFeedContentFragment$closeListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        Integer numLIZIZ;
        String simpleName = null;
        if (((C0DHV) aCListenerS44S0100000_7.l0).LJIIZILJ() != 7) {
            Lazy lazy = ResourceCardFreqController.LIZ;
            C0DIC c0dicLIZJ = ((C0DHV) aCListenerS44S0100000_7.l0).LIZJ();
            if (c0dicLIZJ != null) {
                numLIZIZ = c0dicLIZJ.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            ResourceCardFreqController.LIZLLL(numLIZIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.ResourceCardView$bindNativeCard$9", "com_bytedance_android_shopping_feed_resourcecard_view_ResourceCardView$bindNativeCard$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String str;
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        IECSPService iECSPService = ECBaseHostService.INSTANCE.getIECSPService();
        if (((SwitchCompat) aCListenerS44S0100000_7.l0).isChecked()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        iECSPService.putString("ec_pdp_large_screen_switch", str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.SceneListFragment$configBffSnapshotSwitch$4$1", "com_bytedance_android_ec_common_impl_debugtool_SceneListFragment$configBffSnapshotSwitch$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        ((ProductFeedFragment) aCListenerS44S0100000_7.l0).uV().Zk1();
        C342200DMx c342200DMx = ((ProductFeedFragment) aCListenerS44S0100000_7.l0).uV().c;
        String simpleName = null;
        if (c342200DMx != null) {
            c342200DMx.LJIIJ(0, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ProductFeedFragment$setupViews$2$1", "com_bytedance_android_shopping_inflow_product_ProductFeedFragment$setupViews$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String str;
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        IECSPService iECSPService = ECBaseHostService.INSTANCE.getIECSPService();
        if (((SwitchCompat) aCListenerS44S0100000_7.l0).isChecked()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        iECSPService.putString("ec_pdp_disable_cache", str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.SceneListFragment$configBffSnapshotSwitch$5$1", "com_bytedance_android_ec_common_impl_debugtool_SceneListFragment$configBffSnapshotSwitch$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        MixedProductFeedViewModel mixedProductFeedViewModelI2 = ((MixedProductCardVH) aCListenerS44S0100000_7.l0).i2();
        MixedProductCardVH mixedProductCardVH = (MixedProductCardVH) aCListenerS44S0100000_7.l0;
        mixedProductFeedViewModelI2.bl1(mixedProductCardVH.d, "头图", mixedProductCardVH.f);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.MixedProductCardVH$bannerImageClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_MixedProductCardVH$bannerImageClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        PromoCardViewModel promoCardViewModel = (PromoCardViewModel) ((FeedCouponVH) aCListenerS44S0100000_7.l0).b.getValue();
        FeedCouponVH feedCouponVH = (FeedCouponVH) aCListenerS44S0100000_7.l0;
        promoCardViewModel.Yk1(feedCouponVH.c, feedCouponVH.h);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro131.ui.vh.cou.FeedCouponVH$onCouponClickListener$1", "com_bytedance_android_shopping_inflow_promo_ui_vh_coupon_FeedCouponVH$onCouponClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        C0E05 c0e05 = ((OrderListFragment) aCListenerS44S0100000_7.l0).I;
        if (c0e05 != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
            orderCommonBusinessMonitor.LIZ("clickBody");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.con.OrderListFragment$initClick$1$6", "com_bytedance_android_shopping_orderlist_list_container_OrderListFragment$initClick$1$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        C0E05 c0e05 = ((OrderSearchResultActivity) aCListenerS44S0100000_7.l0).s;
        if (c0e05 != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
            orderCommonBusinessMonitor.LIZ("clickBody");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.sea.con.OrderSearchResultActivity$initClick$5", "com_bytedance_android_shopping_orderlist_search_container_OrderSearchResultActivity$initClick$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        SkuBusinessMonitor skuBusinessMonitor;
        C349920Dgx c349920DgxYk1 = ((SkuYataFragment) aCListenerS44S0100000_7.l0).getViewModel().Yk1();
        if (c349920DgxYk1 != null && (skuBusinessMonitor = c349920DgxYk1.LIZJ) != null) {
            skuBusinessMonitor.LIZIZ++;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.SkuYataFragment$initView$2", "com_bytedance_android_shopping_sku_inner_container_SkuYataFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((SkuYataFragment) aCListenerS44S0100000_7.l0).getViewModel().c.LJ.updateCloseType(1);
        ((SkuYataFragment) aCListenerS44S0100000_7.l0).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.SkuYataFragment$initView$3", "com_bytedance_android_shopping_sku_inner_container_SkuYataFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((SkuYataFragment) aCListenerS44S0100000_7.l0).getViewModel().c.LJ.updateCloseType(1);
        ((SkuYataFragment) aCListenerS44S0100000_7.l0).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.SkuYataFragment$initView$4", "com_bytedance_android_shopping_sku_inner_container_SkuYataFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((SkuYataFragment) aCListenerS44S0100000_7.l0).getViewModel().c.LJ.updateCloseType(0);
        ((SkuYataFragment) aCListenerS44S0100000_7.l0).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.SkuYataFragment$initView$5", "com_bytedance_android_shopping_sku_inner_container_SkuYataFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((C598970NUm) aCListenerS44S0100000_7.l0).d0().gl1(((C598970NUm) aCListenerS44S0100000_7.l0).getQContext().context());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopLoadStatusPresenter$createFrameErrorStatusView$1", "com_bytedance_android_shopping_store_home_presenter_ECShopLoadStatusPresenter$createFrameErrorStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        aCListenerS44S0100000_7.getClass();
        if (!C362780E4b.LIZ(view.getId()) && !((ViewOnClickListenerC600610NaK) aCListenerS44S0100000_7.l0).d0().f.isPreview()) {
            ECShopBasePresenter.G0((ViewOnClickListenerC600610NaK) aCListenerS44S0100000_7.l0, null, null, null, 15);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS44S0100000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.white.ECShopInfoFirstPresenter$initSearchBtn$1", "com_bytedance_android_shopping_store_home_presenter_white_ECShopInfoFirstPresenter$initSearchBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        FootnoteHelper footnoteHelper = FootnoteHelper.INSTANCE;
        C2168708Uw c2168708Uw = (C2168708Uw) aCListenerS44S0100000_7.l0;
        footnoteHelper.getClass();
        Context context = c2168708Uw.getContext();
        if (context != null) {
            Object systemService = context.getSystemService("window");
            if (systemService != null) {
                WindowViewHook.onWindowViewRemoved(new Object[]{c2168708Uw});
                ((WindowManager) systemService).removeView(c2168708Uw);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$72(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((PoiSpuRateListFragment) aCListenerS44S0100000_7.l0).uV().d.refresh();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.rate.ui.PoiSpuRateListFragment$initView$1", "com_ss_android_ugc_aweme_poi_rate_ui_PoiSpuRateListFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$73(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((PoiSpuRateListFragment) aCListenerS44S0100000_7.l0).uV().d.refresh();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.rate.ui.PoiSpuRateListFragment$initView$emptyStatus$1", "com_ss_android_ugc_aweme_poi_rate_ui_PoiSpuRateListFragment$initView$emptyStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        C350590Di2 c350590Di2 = ((C350610Di4) aCListenerS44S0100000_7.l0).a;
        String simpleName = null;
        if (c350590Di2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c350590Di2 = null;
        }
        c350590Di2.f.setValue(new Action<>(Unit.INSTANCE));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.auc1.AuctionOfferRecordsPresenter$onBind$1", "com_bytedance_android_shopping_anchorv3_auction_AuctionOfferRecordsPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        CommentTagInfo ec_comment_rank_dialog_info = ECSettingKeys.getEC_COMMENT_RANK_DIALOG_INFO();
        if (ec_comment_rank_dialog_info != null) {
            CommentHeaderView commentHeaderView = (CommentHeaderView) aCListenerS44S0100000_7.l0;
            Context context = commentHeaderView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommentTagDialog(context, commentHeaderView.s, commentHeaderView.r, ec_comment_rank_dialog_info, "2"));
        }
        ((CommentHeaderView) aCListenerS44S0100000_7.l0).LIZJ("2", false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView$bindCommentTagNew$1$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView$bindCommentTagNew$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        Context context = ((DualStreamItemVH) aCListenerS44S0100000_7.l0).itemView.getContext();
        String commentId = String.valueOf(((PromotionProductCommentDTO) ((DualStreamItemVH) aCListenerS44S0100000_7.l0).getItem()).getId());
        String commentRank = String.valueOf(((DualStreamItemVH) aCListenerS44S0100000_7.l0).getItemPosition() + 1);
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentRank, "commentRank");
        C344590DWc c344590DWc = new C344590DWc();
        c344590DWc.a = commentId;
        c344590DWc.b = commentRank;
        C343730DSu.LIZ(c344590DWc, context);
        ((DualStreamVM) ((DualStreamItemVH) aCListenerS44S0100000_7.l0).c.getValue()).Zk1();
        ECAnchorV3Helper eCAnchorV3Helper = ECAnchorV3Helper.LIZ;
        String strValueOf = String.valueOf(((PromotionProductCommentDTO) ((DualStreamItemVH) aCListenerS44S0100000_7.l0).getItem()).getProductId());
        Long id = ((PromotionProductCommentDTO) ((DualStreamItemVH) aCListenerS44S0100000_7.l0).getItem()).getId();
        Integer numValueOf = Integer.valueOf(((DualStreamItemVH) aCListenerS44S0100000_7.l0).getItemPosition());
        Context context2 = ((DualStreamItemVH) aCListenerS44S0100000_7.l0).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        eCAnchorV3Helper.getClass();
        ECAnchorV3Helper.LIZLLL(strValueOf, id, numValueOf, "selected_comment_page", context2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.dualstream.hol1.DualStreamItemVH$1", "com_bytedance_android_shopping_anchorv3_dualstream_holders_DualStreamItemVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        if (((C329570CpE) aCListenerS44S0100000_7.l0).LJFF().isPlaying()) {
            ((C329570CpE) aCListenerS44S0100000_7.l0).LJFF().pause();
            ((ImageView) ((C329570CpE) aCListenerS44S0100000_7.l0).f1470m.getValue()).setImageResource(R.drawable.__res_0x7f08041f);
        } else {
            ((C329570CpE) aCListenerS44S0100000_7.l0).LJFF().play();
            ((ImageView) ((C329570CpE) aCListenerS44S0100000_7.l0).f1470m.getValue()).setImageResource(R.drawable.__res_0x7f08041e);
            C329570CpE.LJII((C329570CpE) aCListenerS44S0100000_7.l0, true, 2);
            C329570CpE c329570CpE = (C329570CpE) aCListenerS44S0100000_7.l0;
            C329450Cp2 c329450Cp2 = c329570CpE.e;
            if (c329450Cp2 != null) {
                c329450Cp2.LIZJ(c329570CpE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.vid82.VideoWindowSession$startInit$2", "com_bytedance_android_shopping_anchorv3_videowindow_VideoWindowSession$startInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        Map<String, String> baseParams;
        Activity activity;
        aCListenerS44S0100000_7.getClass();
        C326900Ckv c326900Ckv = C329570CpE.f1469t;
        C329570CpE c329570CpE = (C329570CpE) aCListenerS44S0100000_7.l0;
        String str = c329570CpE.d;
        InterfaceC323380CfF interfaceC323380CfF = c329570CpE.g;
        String simpleName = null;
        if (interfaceC323380CfF != null) {
            baseParams = interfaceC323380CfF.getBaseParams();
        } else {
            baseParams = null;
        }
        c326900Ckv.getClass();
        String strLIZ = C326900Ckv.LIZ(str, baseParams);
        if (strLIZ != null) {
            C329570CpE c329570CpE2 = (C329570CpE) aCListenerS44S0100000_7.l0;
            Context context = c329570CpE2.LJI().getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(strLIZ, c329570CpE2.LJI(), "a1.b8094.c49952.d9703", new Pair[0]), activity);
            }
        }
        InterfaceC323380CfF interfaceC323380CfF2 = ((C329570CpE) aCListenerS44S0100000_7.l0).g;
        if (interfaceC323380CfF2 != null) {
            interfaceC323380CfF2.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.vid82.VideoWindowSession$startInit$4", "com_bytedance_android_shopping_anchorv3_videowindow_VideoWindowSession$startInit$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        C332720CuJ c332720CuJ = (C332720CuJ) aCListenerS44S0100000_7.l0;
        GalleryViewModel.Yk1(c332720CuJ.LIZJ.LJ.a, Boolean.valueOf(!c332720CuJ.LIZ()));
        C331280Crz c331280Crz = c332720CuJ.LIZJ.LJFF;
        boolean zLIZ = c332720CuJ.LIZ();
        c331280Crz.getClass();
        C331280Crz.LIZLLL(c331280Crz, "pdp_module_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_show", Integer.valueOf(zLIZ ? 1 : 0))), null, "a1.b34986.c503191.d90177", 28);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.vh.GalleryVideoControl$setupMoreVideoHandle$2", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_vh_GalleryVideoControl$setupMoreVideoHandle$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        OpenDebugPanelSource openDebugPanelSource;
        String simpleName;
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        if (((BuyNowFragment) aCListenerS44S0100000_7.l0).xV().a.LIZIZ()) {
            openDebugPanelSource = OpenDebugPanelSource.SKU;
        } else {
            openDebugPanelSource = OpenDebugPanelSource.BUYNOW;
        }
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
            iDebugShoppingServiceDebugShopping.openDebugPanel(openDebugPanelSource);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con.BuyNowFragment$initDebug$1", "com_bytedance_android_shopping_buynow_container_BuyNowFragment$initDebug$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        aCListenerS44S0100000_7.getClass();
        Context context = ((BuyNowFragment) aCListenerS44S0100000_7.l0).getContext();
        BuyNowFragment buyNowFragment = (BuyNowFragment) aCListenerS44S0100000_7.l0;
        YaTaInstance yaTaInstance = buyNowFragment.p;
        if ((buyNowFragment.xV().a.LIZIZ() || !ECSettingKeys.getBUY_NOW_DISABLE_MASK_TOUCH()) && (!ECSettingKeys.getBUY_NOW_ENABLE_MASK_BACK_ALERT() || !C352390Dkw.LIZLLL(yaTaInstance))) {
            C352390Dkw.LIZIZ(context, "others", buyNowFragment);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con.BuyNowFragment$initView$13", "com_bytedance_android_shopping_buynow_container_BuyNowFragment$initView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        int iIntValue;
        Observable<C0DIL> observableSubscribeOn;
        Observable<C0DIL> observableObserveOn;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        PromotionProductStruct currentPromotion;
        PromotionProductExtraStruct extraInfo;
        CategoryInfo categoryInfo;
        Integer firstCid;
        C0DHV c0dhvLJIIIIZZ;
        C0DIB c0dibLJI;
        String strLIZLLL;
        Integer intOrNull;
        String simpleName;
        C0DE8 c0de8 = ((C0DHT) aCListenerS44S0100000_7.l0).f;
        if (c0de8 != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(c0de8, "change", null, null, bool, null, null);
        }
        final C0DHT c0dht = (C0DHT) aCListenerS44S0100000_7.l0;
        Disposable disposable = c0dht.k;
        int iIntValue2 = 0;
        if (disposable == null || disposable.isDisposed()) {
            InnerGuessULikeApi.LIZ.getClass();
            InnerGuessULikeApi innerGuessULikeApi = C340230DFi.LIZJ;
            if (innerGuessULikeApi != null) {
                C0DE8 c0de82 = c0dht.f;
                if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null && (c0dibLJI = c0dhvLJIIIIZZ.LJI()) != null && (strLIZLLL = c0dibLJI.LIZLLL()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZLLL)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                C0DE8 c0de83 = c0dht.f;
                if (c0de83 != null && (productFeedViewModel = c0de83.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (currentPromotion = anchorV3ParamAl1.getCurrentPromotion()) != null && (extraInfo = currentPromotion.getExtraInfo()) != null && (categoryInfo = extraInfo.getCategoryInfo()) != null && (firstCid = categoryInfo.getFirstCid()) != null) {
                    iIntValue2 = firstCid.intValue();
                }
                Observable<C0DIL> observableFetchNewerChannelCardFeed = innerGuessULikeApi.fetchNewerChannelCardFeed(ProfileManager.VERSION, iIntValue, iIntValue2);
                if (observableFetchNewerChannelCardFeed != null && (observableSubscribeOn = observableFetchNewerChannelCardFeed.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new Observer<C0DIL>() { // from class: X.0DHU
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            c0dht.LIZIZ();
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            c0dht.LIZIZ();
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable disposable2) {
                            Intrinsics.checkNotNullParameter(disposable2, "disposable");
                            C0DHT c0dht2 = c0dht;
                            c0dht2.k = disposable2;
                            c0dht2.n.setImageResource(R.drawable.__res_0x7f081249);
                            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                            rotateAnimation.setDuration(1000L);
                            c0dht.n.startAnimation(rotateAnimation);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(C0DIL c0dil) throws Exception {
                            C0DCO c0dcoLJIIJJI;
                            List<Promotion> listLJII;
                            C0DHV c0dhvLJIIIIZZ2;
                            C0DIB c0dibLJI2;
                            C0DHV c0dhvLJIIIIZZ3;
                            C0DID c0didLIZIZ;
                            String strLIZJ;
                            C0DID c0didLIZIZ2;
                            C0DHV c0dhvLJIIIIZZ4;
                            C0DCO c0dcoLJIIJJI2;
                            List<Promotion> listLJII2;
                            C0DCO c0dcoLJIIJJI3;
                            C0DIL resp = c0dil;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            C0DHV c0dhvLIZ = resp.LIZ();
                            if (c0dhvLIZ != null && (c0dcoLJIIJJI = c0dhvLIZ.LJIIJJI()) != null && (listLJII = c0dcoLJIIJJI.LJII()) != null && listLJII.size() >= 3) {
                                C0DE8 c0de84 = c0dht.f;
                                if (c0de84 != null && (c0dhvLJIIIIZZ4 = c0de84.LJIIIIZZ()) != null && (c0dcoLJIIJJI2 = c0dhvLJIIIIZZ4.LJIIJJI()) != null) {
                                    C0DHV c0dhvLIZ2 = resp.LIZ();
                                    if (c0dhvLIZ2 != null && (c0dcoLJIIJJI3 = c0dhvLIZ2.LJIIJJI()) != null) {
                                        listLJII2 = c0dcoLJIIJJI3.LJII();
                                    } else {
                                        listLJII2 = null;
                                    }
                                    c0dcoLJIIJJI2.LJIIIIZZ(listLJII2);
                                }
                                C0DE8 c0de85 = c0dht.f;
                                if (c0de85 != null && (c0dhvLJIIIIZZ3 = c0de85.LJIIIIZZ()) != null && (c0didLIZIZ = c0dhvLJIIIIZZ3.LIZIZ()) != null) {
                                    C0DHV c0dhvLIZ3 = resp.LIZ();
                                    if (c0dhvLIZ3 != null && (c0didLIZIZ2 = c0dhvLIZ3.LIZIZ()) != null) {
                                        strLIZJ = c0didLIZIZ2.LIZJ();
                                    } else {
                                        strLIZJ = null;
                                    }
                                    c0didLIZIZ.LJ(strLIZJ);
                                }
                                C0DE8 c0de86 = c0dht.f;
                                if (c0de86 != null && (c0dhvLJIIIIZZ2 = c0de86.LJIIIIZZ()) != null) {
                                    C0DHV c0dhvLIZ4 = resp.LIZ();
                                    if (c0dhvLIZ4 != null) {
                                        c0dibLJI2 = c0dhvLIZ4.LJI();
                                    } else {
                                        c0dibLJI2 = null;
                                    }
                                    c0dhvLJIIIIZZ2.LJIJI(c0dibLJI2);
                                }
                                C0DE8 c0de87 = c0dht.f;
                                if (c0de87 != null) {
                                    c0dht.LIZ(c0de87, null);
                                }
                            } else {
                                UIUtils.displayToast(c0dht.getContext(), R.string.__res_0x7f112885);
                            }
                            c0dht.o = true;
                        }
                    });
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.PanelsNodeView$1", "com_bytedance_android_shopping_feed_resourcecard_view_PanelsNodeView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        BtmItemBuilder btmItemBuilder;
        Integer numBl1 = ((InFeedCardProductVH) aCListenerS44S0100000_7.l0).i2().bl1(((InFeedCardProductVH) aCListenerS44S0100000_7.l0).e);
        int currentSelected = ((InFeedCardProductVH) aCListenerS44S0100000_7.l0).a.getHeader().getCurrentSelected();
        String simpleName = null;
        if (numBl1 != null) {
            InFeedCardProductVH inFeedCardProductVH = (InFeedCardProductVH) aCListenerS44S0100000_7.l0;
            int iIntValue = numBl1.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c0214.d9024_i");
            sb.append(iIntValue + 1);
            sb.append("_i");
            sb.append(currentSelected + 1);
            btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.TRUE);
            btmItemBuilder.withView(inFeedCardProductVH.a.getHeader());
        } else {
            btmItemBuilder = null;
        }
        ((InFeedCardProductVH) aCListenerS44S0100000_7.l0).i2().al1(((InFeedCardProductVH) aCListenerS44S0100000_7.l0).e, "头图", btmItemBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS44S0100000_7.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.com.ui.vh.InFeedCardProductVH$bannerImageClickListener$1", "com_bytedance_android_shopping_inflow_common_ui_vh_InFeedCardProductVH$bannerImageClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        MutableLiveData mutableLiveData;
        List list;
        MixedFeedCard mixedFeedCard;
        String cartUrl;
        Map<String, ? extends Object> eventParams;
        String originLogExtra;
        FeedCardCartInfo cartInfo;
        MixedProductFeedViewModel mixedProductFeedViewModelUV = ((MixedProductFeedFragment) aCListenerS44S0100000_7.l0).uV();
        Intrinsics.checkNotNull(view);
        mixedProductFeedViewModelUV.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        MixedProductFeedRepository mixedProductFeedRepository = mixedProductFeedViewModelUV.e;
        Activity activity = null;
        if (mixedProductFeedRepository != null && (mutableLiveData = mixedProductFeedRepository.f) != null && (list = (List) mutableLiveData.getValue()) != null && (mixedFeedCard = (MixedFeedCard) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            FeedCardExtra extra = mixedFeedCard.getExtra();
            if (extra != null && (cartInfo = extra.getCartInfo()) != null) {
                cartUrl = cartInfo.getCartUrl();
            } else {
                cartUrl = null;
            }
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9107.d72361", Boolean.TRUE);
            btmItemBuilder.withView(view);
            if (cartUrl != null && cartUrl.length() != 0) {
                Uri uri = Uri.parse(cartUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Uri uriLJ = C342290DNg.LJ(uri, btmItemBuilder);
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                InFeedCardActionHelper inFeedCardActionHelper = mixedProductFeedViewModelUV.c;
                if (inFeedCardActionHelper != null) {
                    activity = inFeedCardActionHelper.b;
                }
                eCRouterService.openSchema(activity, uriLJ.toString());
            }
            C342200DMx c342200DMx = mixedProductFeedViewModelUV.d;
            if (c342200DMx != null && (eventParams = c342200DMx.getEventParams()) != null) {
                C342200DMx c342200DMx2 = mixedProductFeedViewModelUV.d;
                if (c342200DMx2 != null) {
                    Pair<String, ? extends Object>[] pairArr = new Pair[1];
                    InFeedParams inFeedParams = mixedProductFeedViewModelUV.b;
                    if (inFeedParams == null || (originLogExtra = inFeedParams.getOriginLogExtra()) == null) {
                        originLogExtra = "";
                    }
                    pairArr[0] = TuplesKt.to("label_info", originLogExtra);
                    c342200DMx2.LIZ(pairArr);
                }
                C342200DMx c342200DMx3 = mixedProductFeedViewModelUV.d;
                if (c342200DMx3 != null) {
                    c342200DMx3.LJIIJ(0, btmItemBuilder);
                }
                C342200DMx c342200DMx4 = mixedProductFeedViewModelUV.d;
                if (c342200DMx4 != null) {
                    c342200DMx4.LIZJ(eventParams);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS44S0100000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.MixedProductFeedFragment$initView$4$1", "com_bytedance_android_shopping_inflow_product_MixedProductFeedFragment$initView$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        PromotionProductStruct product;
        FeedCardProduct product2;
        Context context = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).a.getContext();
        String simpleName = null;
        if (!(context instanceof Activity)) {
            context = null;
        }
        FeedCard feedCard = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        if (feedCard != null && (product2 = feedCard.getProduct()) != null) {
            product = product2.getProduct();
        } else {
            product = null;
        }
        if (context != null && product != null) {
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNullParameter(view, "view");
            C0DNT.LIZIZ = new WeakReference<>(view);
            C342070DMk c342070DMk = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).h2().b;
            if (c342070DMk != null) {
                c342070DMk.LIZLLL(product, null, null, new AddCartListener() { // from class: X.0DCc
                    @Override // com.bytedance.android.shopping.data.api.AddCartListener
                    public final void onSuccess(int i) {
                    }

                    @Override // com.bytedance.android.shopping.data.api.AddCartListener
                    public final boolean needToast() {
                        return AddCartListener.DefaultImpls.needToast(this);
                    }
                }, null);
            }
        }
        C342200DMx c342200DMx = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).h2().c;
        if (c342200DMx != null) {
            c342200DMx.LJFF(((FeedProductCardVH) aCListenerS44S0100000_7.l0).getAdapterPosition(), null, null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$abilityAddCartClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$abilityAddCartClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductLink links;
        String universalLink;
        C342070DMk c342070DMk;
        FeedCard feedCard = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        String simpleName = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            productFeedViewModelH2.getClass();
            PromotionCustomButtonStruct customButton = product2.getCustomButton();
            if (customButton != null && (links = customButton.getLinks()) != null && (universalLink = links.getUniversalLink()) != null && (c342070DMk = productFeedViewModelH2.b) != null) {
                c342070DMk.LIZJ(universalLink, null);
            }
            C342200DMx c342200DMx = feedProductCardVH.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIILJJIL(feedProductCardVH.getAdapterPosition(), null, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$abilityCommentClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$abilityCommentClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String pageName;
        FeedCard feedCard = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        String simpleName = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            InFeedParams inFeedParams = feedProductCardVH.h2().a;
            if (inFeedParams == null || (pageName = inFeedParams.getPageName()) == null) {
                pageName = "";
            }
            C342070DMk c342070DMk = feedProductCardVH.h2().b;
            if (c342070DMk != null) {
                Intrinsics.checkNotNull(view);
                ProductFeedActionHelper.LJ(c342070DMk, product2, view, pageName);
            }
            C342200DMx c342200DMx = feedProductCardVH.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJJI(feedProductCardVH.getAdapterPosition(), null, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$abilityShareClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$abilityShareClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String navLink;
        String productId;
        String prevPage;
        String pageName;
        PromotionProductStoreEntryStruct storeEntry;
        FeedCard feedCard = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        String simpleName = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            productFeedViewModelH2.getClass();
            PromotionProductAuthorEntriesStruct entryInfo = product2.getEntryInfo();
            if (entryInfo != null && (storeEntry = entryInfo.getStoreEntry()) != null) {
                navLink = storeEntry.getNavLink();
            } else {
                navLink = null;
            }
            String str = "";
            if (navLink == null) {
                navLink = "";
            }
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
                productId = "";
            }
            InFeedParams inFeedParams = productFeedViewModelH2.a;
            if (inFeedParams == null || (prevPage = inFeedParams.getPrevPage()) == null) {
                prevPage = "";
            }
            C342070DMk c342070DMk = productFeedViewModelH2.b;
            if (c342070DMk != null) {
                InFeedParams inFeedParams2 = productFeedViewModelH2.a;
                if (inFeedParams2 != null && (pageName = inFeedParams2.getPageName()) != null) {
                    str = pageName;
                }
                c342070DMk.LJFF(navLink, prevPage, productId, str, "", null);
            }
            C342200DMx c342200DMx = feedProductCardVH.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJJIII(feedProductCardVH.getAdapterPosition(), null, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$abilityShopClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$abilityShopClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = feedProductCardVH.d;
        if (feedCard != null) {
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            Context context = feedProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            productFeedViewModelH2.al1(context, feedProductCardVH.getAdapterPosition(), feedCard);
        }
        FeedCard feedCard2 = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
            FeedProductCardVH feedProductCardVH2 = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            C342200DMx c342200DMx = feedProductCardVH2.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedProductCardVH2.d, feedProductCardVH2.getAdapterPosition(), false, "头图", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$bannerImageClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$bannerImageClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = feedProductCardVH.d;
        if (feedCard != null) {
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            Context context = feedProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            productFeedViewModelH2.al1(context, feedProductCardVH.getAdapterPosition(), feedCard);
        }
        FeedCard feedCard2 = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
            FeedProductCardVH feedProductCardVH2 = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            C342200DMx c342200DMx = feedProductCardVH2.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedProductCardVH2.d, feedProductCardVH2.getAdapterPosition(), false, "价格", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$priceClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$priceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = feedProductCardVH.d;
        if (feedCard != null) {
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            Context context = feedProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            productFeedViewModelH2.al1(context, feedProductCardVH.getAdapterPosition(), feedCard);
        }
        FeedCard feedCard2 = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
            FeedProductCardVH feedProductCardVH2 = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            C342200DMx c342200DMx = feedProductCardVH2.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedProductCardVH2.d, feedProductCardVH2.getAdapterPosition(), false, "服务保障", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$recReasonClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$recReasonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = feedProductCardVH.d;
        if (feedCard != null) {
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            Context context = feedProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            productFeedViewModelH2.al1(context, feedProductCardVH.getAdapterPosition(), feedCard);
        }
        FeedCard feedCard2 = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
            FeedProductCardVH feedProductCardVH2 = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            C342200DMx c342200DMx = feedProductCardVH2.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedProductCardVH2.d, feedProductCardVH2.getAdapterPosition(), false, "销量", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$saleClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$saleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        FeedProductCardVH feedProductCardVH = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = feedProductCardVH.d;
        if (feedCard != null) {
            com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
            Context context = feedProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            productFeedViewModelH2.al1(context, feedProductCardVH.getAdapterPosition(), feedCard);
        }
        FeedCard feedCard2 = ((FeedProductCardVH) aCListenerS44S0100000_7.l0).d;
        if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
            FeedProductCardVH feedProductCardVH2 = (FeedProductCardVH) aCListenerS44S0100000_7.l0;
            C342200DMx c342200DMx = feedProductCardVH2.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedProductCardVH2.d, feedProductCardVH2.getAdapterPosition(), false, "标题", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$titleClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$titleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductLink links;
        String universalLink;
        ProductFeedActionHelper productFeedActionHelper;
        FeedCard feedCard = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).e;
        String simpleName = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            BtmItemBuilder btmItemBuilder = themeProductCardVH.k;
            themeFeedViewModelH2.getClass();
            PromotionCustomButtonStruct customButton = product2.getCustomButton();
            if (customButton != null && (links = customButton.getLinks()) != null && (universalLink = links.getUniversalLink()) != null && (productFeedActionHelper = themeFeedViewModelH2.b) != null) {
                productFeedActionHelper.LIZJ(universalLink, C342290DNg.LJIIIIZZ(btmItemBuilder, null));
            }
            C342200DMx c342200DMx = themeProductCardVH.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJIILJJIL(themeProductCardVH.getAdapterPosition(), themeProductCardVH.k, themeProductCardVH.e);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$abilityCommentClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$abilityCommentClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        PromotionProductStruct product2;
        String pageName;
        FeedCard feedCard = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).e;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
            InFeedParams inFeedParams = themeProductCardVH.h2().a;
            if (inFeedParams == null || (pageName = inFeedParams.getPageName()) == null) {
                pageName = "";
            }
            ProductFeedActionHelper productFeedActionHelper = themeProductCardVH.h2().b;
            if (productFeedActionHelper != null) {
                Intrinsics.checkNotNull(view);
                ProductFeedActionHelper.LJ(productFeedActionHelper, product2, view, pageName);
            }
            C342200DMx c342200DMx = themeProductCardVH.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJJI(themeProductCardVH.getAdapterPosition(), themeProductCardVH.j, themeProductCardVH.e);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$abilityShareClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$abilityShareClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        C342200DMx c342200DMx;
        ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = themeProductCardVH.e;
        if (feedCard != null) {
            int currentSelected = themeProductCardVH.a.getHeader().getCurrentSelected();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c0214.d9024_i");
            sb.append(themeProductCardVH.getAdapterPosition() + 1);
            sb.append("_i");
            sb.append(currentSelected + 1);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.TRUE);
            btmItemBuilder.withView(themeProductCardVH.a.getHeader());
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            Context context = themeProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            themeFeedViewModelH2.al1(context, themeProductCardVH.getAdapterPosition(), feedCard, btmItemBuilder);
            FeedCard feedCard2 = themeProductCardVH.e;
            if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null && (c342200DMx = themeProductCardVH.h2().c) != null) {
                c342200DMx.LJIL(themeProductCardVH.e, themeProductCardVH.getAdapterPosition(), false, "头图", btmItemBuilder);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$bannerImageClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$bannerImageClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        C342200DMx c342200DMx;
        ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = themeProductCardVH.e;
        if (feedCard != null) {
            int currentSelected = themeProductCardVH.a.getHeader().getCurrentSelected();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c0214.d9024_i");
            sb.append(themeProductCardVH.getAdapterPosition() + 1);
            sb.append("_i");
            sb.append(currentSelected + 1);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.TRUE);
            btmItemBuilder.withView(themeProductCardVH.a.getHeader());
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            Context context = themeProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            themeFeedViewModelH2.al1(context, themeProductCardVH.getAdapterPosition(), feedCard, btmItemBuilder);
            FeedCard feedCard2 = themeProductCardVH.e;
            if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null && (c342200DMx = themeProductCardVH.h2().c) != null) {
                c342200DMx.LJIL(themeProductCardVH.e, themeProductCardVH.getAdapterPosition(), false, "价格", btmItemBuilder);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$priceClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$priceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        C342200DMx c342200DMx;
        ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = themeProductCardVH.e;
        if (feedCard != null) {
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            Context context = themeProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            themeFeedViewModelH2.al1(context, themeProductCardVH.getAdapterPosition(), feedCard, themeProductCardVH.g);
            FeedCard feedCard2 = themeProductCardVH.e;
            if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null && (c342200DMx = themeProductCardVH.h2().c) != null) {
                c342200DMx.LJIL(themeProductCardVH.e, themeProductCardVH.getAdapterPosition(), false, "服务保障", themeProductCardVH.g);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$recReasonClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$recReasonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        C342200DMx c342200DMx;
        ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = themeProductCardVH.e;
        if (feedCard != null) {
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            Context context = themeProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            themeFeedViewModelH2.al1(context, themeProductCardVH.getAdapterPosition(), feedCard, themeProductCardVH.g);
            FeedCard feedCard2 = themeProductCardVH.e;
            if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null && (c342200DMx = themeProductCardVH.h2().c) != null) {
                c342200DMx.LJIL(themeProductCardVH.e, themeProductCardVH.getAdapterPosition(), false, "销量", themeProductCardVH.g);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$saleClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$saleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        FeedCardProduct product;
        C342200DMx c342200DMx;
        ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
        FeedCard feedCard = themeProductCardVH.e;
        if (feedCard != null) {
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            Context context = themeProductCardVH.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            themeFeedViewModelH2.al1(context, themeProductCardVH.getAdapterPosition(), feedCard, themeProductCardVH.g);
            FeedCard feedCard2 = themeProductCardVH.e;
            if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null && (c342200DMx = themeProductCardVH.h2().c) != null) {
                c342200DMx.LJIL(themeProductCardVH.e, themeProductCardVH.getAdapterPosition(), false, "标题", themeProductCardVH.g);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$titleClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$titleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$57(Y.ACListenerS44S0100000_7 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.order.PreviewPanelFragment r0 = (com.bytedance.android.shopping.order.PreviewPanelFragment) r0
            com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder r0 = r0.videoHolder
            r2 = 0
            r4 = 0
            if (r0 == 0) goto L30
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r0.l
            if (r0 == 0) goto L2e
            boolean r0 = r0.isPlaying()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.order.PreviewPanelFragment r0 = (com.bytedance.android.shopping.order.PreviewPanelFragment) r0
            com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder r0 = r0.videoHolder
            if (r0 == 0) goto L5b
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r0.l
            if (r0 == 0) goto L5b
            r0.LJJ(r2)
            goto L5b
        L2e:
            r1 = r4
            goto L16
        L30:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.order.PreviewPanelFragment r0 = (com.bytedance.android.shopping.order.PreviewPanelFragment) r0
            float r2 = r0.playProgress
            com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder r0 = r0.videoHolder
            if (r0 == 0) goto L4c
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r1 = r0.l
            if (r1 == 0) goto L4c
            X.0Cp2 r0 = r1.A
            if (r0 == 0) goto L45
            r0.LIZJ(r1)
        L45:
            com.ss.android.videoshop.api.IVideoPlayListener$Stub r0 = r1.f7025m
            if (r0 == 0) goto L4c
            r0.play()
        L4c:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.order.PreviewPanelFragment r0 = (com.bytedance.android.shopping.order.PreviewPanelFragment) r0
            com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder r0 = r0.videoHolder
            if (r0 == 0) goto L5b
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r0.l
            if (r0 == 0) goto L5b
            r0.LJJIIZ(r2)
        L5b:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La7
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto Lb3
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La7
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto Lb3
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> La7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La7
            r2.<init>()     // Catch: java.lang.Exception -> La7
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La7
            r2.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> La7
            r2.append(r0)     // Catch: java.lang.Exception -> La7
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> La7
            if (r6 == 0) goto L94
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> La7
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> La7
        L94:
            r2.append(r4)     // Catch: java.lang.Exception -> La7
            r2.append(r1)     // Catch: java.lang.Exception -> La7
            r2.append(r3)     // Catch: java.lang.Exception -> La7
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> La7
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> La7
            r0.LIZ(r1)     // Catch: java.lang.Exception -> La7
            return
        La7:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.ord.PreviewPanelFragment$addVideoVideoView$4"
            java.lang.String r2 = "com_bytedance_android_shopping_order_PreviewPanelFragment$addVideoVideoView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS44S0100000_7.LIZ$57(Y.ACListenerS44S0100000_7, android.view.View):void");
    }

    public static void LIZ$60(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        ((SimilarProductFragment) aCListenerS44S0100000_7.l0).getSimilarProductVM().Zk1();
        SimilarProductFragment similarProductFragment = (SimilarProductFragment) aCListenerS44S0100000_7.l0;
        if (similarProductFragment.isInitializeLoadingComplete) {
            RelativeLayout relativeLayout = similarProductFragment.similarProductContainer;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout = similarProductFragment.initializeLoadingContainer;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        }
        LinearLayout linearLayout2 = ((SimilarProductFragment) aCListenerS44S0100000_7.l0).netErrorContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.SimilarProductFragment$initViews$7", "com_bytedance_android_shopping_searchsimilar_SimilarProductFragment$initViews$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$65(Y.ACListenerS44S0100000_7 r5, android.view.View r6) throws org.json.JSONException {
        /*
            r5.getClass()
            int r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.getEC_SHOP_SEARCH_HOT_WORD_SCROLL()
            r3 = 0
            if (r0 == 0) goto L57
            r0 = 1
        Lb:
            java.lang.Object r2 = r5.l0
            X.0NYt r2 = (X.ViewOnClickListenerC600080NYt) r2
            if (r0 == 0) goto L34
            X.0DVF r1 = r2.w
            com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper r0 = r2.u
            if (r0 == 0) goto L1b
            int r3 = r0.getCurrentPos()
        L1b:
            java.util.List<com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord> r0 = r1.a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r3)
            com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord r0 = (com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord) r0
            if (r0 == 0) goto L2b
            java.lang.String r1 = r0.getWord()
            if (r1 != 0) goto L2d
        L2b:
            java.lang.String r1 = ""
        L2d:
            r0 = 14
            r4 = 0
            com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter.G0(r2, r1, r4, r4, r0)
            goto L59
        L34:
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r2.d0()
            X.0NdG<com.bytedance.android.shopping.store.home.entity.ECTopSearchInfo> r0 = r0.u
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.shopping.store.home.entity.ECTopSearchInfo r0 = (com.bytedance.android.shopping.store.home.entity.ECTopSearchInfo) r0
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getWords()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord r0 = (com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord) r0
            if (r0 == 0) goto L2b
            java.lang.String r1 = r0.getWord()
            if (r1 != 0) goto L2d
            goto L2b
        L57:
            r0 = 0
            goto Lb
        L59:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> La5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La5
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> La5
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> La5
            if (r6 == 0) goto L92
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> La5
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> La5
        L92:
            r2.append(r4)     // Catch: java.lang.Exception -> La5
            r2.append(r1)     // Catch: java.lang.Exception -> La5
            r2.append(r3)     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> La5
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> La5
            r0.LIZ(r1)     // Catch: java.lang.Exception -> La5
            return
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sto.hom.pre.ECShopTopBarSearchPresenterV2$initExpendSearchView$1$2"
            java.lang.String r2 = "com_bytedance_android_shopping_store_home_presenter_ECShopTopBarSearchPresenterV2$initExpendSearchView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS44S0100000_7.LIZ$65(Y.ACListenerS44S0100000_7, android.view.View):void");
    }

    public static void LIZ$67(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        if (((C598970NUm) aCListenerS44S0100000_7.l0).d0().f7288m.getValue() == null) {
            ((C598970NUm) aCListenerS44S0100000_7.l0).d0().gl1(((C598970NUm) aCListenerS44S0100000_7.l0).getQContext().context());
        } else {
            ((C598970NUm) aCListenerS44S0100000_7.l0).d0().jl1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopLoadStatusPresenter$createTabBarErrorView$2", "com_bytedance_android_shopping_store_home_presenter_ECShopLoadStatusPresenter$createTabBarErrorView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        C0D83 c0d83 = (C0D83) aCListenerS44S0100000_7.l0;
        ViewGroup viewGroup = c0d83.c;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0d83);
        }
        C600710NaU c600710NaU = C600710NaU.LIZ;
        C600720NaV c600720NaVLIZ = c600710NaU.LIZ(c0d83.a);
        c600720NaVLIZ.LIZLLL();
        C600720NaV.LJ(c600720NaVLIZ);
        C600720NaV.LJ(c600710NaU.LIZ(((C0D83) aCListenerS44S0100000_7.l0).getLifecycleOwner()));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreShareGuideBubbleView$1$1", "com_bytedance_android_shopping_store_home_view_ECStoreShareGuideBubbleView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String simpleName;
        SkuParams skuParams;
        String promotionId;
        SkuViewModel skuViewModel;
        C348550Dek c348550Dek = (C348550Dek) aCListenerS44S0100000_7.l0;
        boolean z = !c348550Dek.l;
        c348550Dek.l = z;
        if (c348550Dek.n == 0 && (skuViewModel = c348550Dek.o) != null) {
            skuViewModel.b4 = z;
        }
        c348550Dek.LIZIZ();
        C348550Dek c348550Dek2 = (C348550Dek) aCListenerS44S0100000_7.l0;
        InterfaceC349290Dfw interfaceC349290Dfw = c348550Dek2.k;
        if (interfaceC349290Dfw != null) {
            interfaceC349290Dfw.LIZ(c348550Dek2.l);
        }
        C348550Dek c348550Dek3 = (C348550Dek) aCListenerS44S0100000_7.l0;
        if (c348550Dek3.n == 0) {
            SkuViewModel skuViewModel2 = c348550Dek3.o;
            if (skuViewModel2 != null && (skuParams = skuViewModel2.b) != null && (promotionId = skuParams.getPromotionId()) != null) {
                C348550Dek c348550Dek4 = (C348550Dek) aCListenerS44S0100000_7.l0;
                C349210Dfo c349210Dfo = C349310Dfy.LIZ;
                C349310Dfy.LIZ.put(promotionId, new C348890DfI(c348550Dek4.l, System.currentTimeMillis()));
            }
            SkuViewModel skuViewModel3 = ((C348550Dek) aCListenerS44S0100000_7.l0).o;
            if (skuViewModel3 != null) {
                SkuViewModel.hl1(skuViewModel3, "sku_panel_module_click", new Pair[]{TuplesKt.to("module_name", "size_map_switch")}, null, null, null, 28);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.GroupTitleOptimizeLayout$setSwitchModeButtonClickListener$1", "com_bytedance_android_ec_common_impl_sku_view_GroupTitleOptimizeLayout$setSwitchModeButtonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        boolean z;
        C0E4R c0e4r = (C0E4R) aCListenerS44S0100000_7.l0;
        List<SearchSuggestWord> list = c0e4r.b;
        if (list != null && !list.isEmpty()) {
            c0e4r.d.setValue(c0e4r.W());
            z = false;
        } else {
            z = true;
        }
        String simpleName = null;
        if (!z) {
            View view2 = ((C0E4R) aCListenerS44S0100000_7.l0).getQuery().find(R.id.y75).view();
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(500L);
            view2.startAnimation(rotateAnimation);
            C0E4R c0e4r2 = (C0E4R) aCListenerS44S0100000_7.l0;
            ShopSearchViewModel shopSearchViewModel = c0e4r2.g;
            if (shopSearchViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel = null;
            }
            Pair<String, String>[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("store_type", "shop");
            ShopSearchViewModel shopSearchViewModel2 = c0e4r2.g;
            if (shopSearchViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel2 = null;
            }
            pairArr[1] = TuplesKt.to("author_id", shopSearchViewModel2.c.getAuthorId());
            ShopSearchViewModel shopSearchViewModel3 = c0e4r2.g;
            if (shopSearchViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopSearchViewModel3 = null;
            }
            pairArr[2] = TuplesKt.to("shop_id", shopSearchViewModel3.c.getShopId());
            shopSearchViewModel.doEventAction("search_process_page_change_click", pairArr);
            ((C0E4R) aCListenerS44S0100000_7.l0).Y();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.sea.pre.ShopSearchHotViewPresenter$initView$3", "com_bytedance_android_shopping_store_search_presenter_ShopSearchHotViewPresenter$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$74(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        C2271741DpB c2271741DpB = (C2271741DpB) aCListenerS44S0100000_7.l0;
        String simpleName = null;
        if (c2271741DpB.getArguments() != null) {
            PageFragmentViewModel pageFragmentViewModel = c2271741DpB.g;
            if (pageFragmentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                pageFragmentViewModel = null;
            }
            pageFragmentViewModel.b.setValue(new C318920CVj(0));
        }
        View view2 = ((C2271741DpB) aCListenerS44S0100000_7.l0).l;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.bot.con4.SearchResultPageFragment$mOnErrorClickListener$1", "com_ss_android_ugc_aweme_visionsearch_ui_bottom_content_SearchResultPageFragment$mOnErrorClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String str;
        String str2;
        C342790DPe c342790DPe;
        ArrayList arrayList;
        boolean z;
        aCListenerS44S0100000_7.getClass();
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = ((C0DPY) aCListenerS44S0100000_7.l0).a;
        String simpleName = null;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        boolean zAl1 = matchPurchaseGroupViewModel.al1();
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = ((C0DPY) aCListenerS44S0100000_7.l0).a;
        if (matchPurchaseGroupViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel2 = null;
        }
        Boolean value = matchPurchaseGroupViewModel2.i.getValue();
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = ((C0DPY) aCListenerS44S0100000_7.l0).a;
        if (matchPurchaseGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel3 = null;
        }
        String productId = matchPurchaseGroupViewModel3.b.getProductId();
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel4 = ((C0DPY) aCListenerS44S0100000_7.l0).a;
        if (matchPurchaseGroupViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel4 = null;
        }
        boolean zIsPicMatching = matchPurchaseGroupViewModel4.b.isPicMatching();
        if (zAl1) {
            str = "click_all_matching_middle_page";
        } else {
            str = "livesdk_click_all_matching_middle_page";
        }
        C342770DPc c342770DPc = new C342770DPc(str);
        c342770DPc.b = zIsPicMatching;
        if (Intrinsics.areEqual(value, Boolean.FALSE)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c342770DPc.d = str2;
        c342770DPc.e = productId;
        c342770DPc.post(null, null);
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel5 = ((C0DPY) aCListenerS44S0100000_7.l0).a;
        if (matchPurchaseGroupViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel5 = null;
        }
        Boolean value2 = matchPurchaseGroupViewModel5.i.getValue();
        if (value2 != null) {
            value2.booleanValue();
            matchPurchaseGroupViewModel5.i.setValue(Boolean.valueOf(!value2.booleanValue()));
            boolean z2 = !value2.booleanValue();
            List<Boolean> list = matchPurchaseGroupViewModel5.k;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue() != z2) {
                            int size = matchPurchaseGroupViewModel5.k.size();
                            for (int i = 0; i < size; i++) {
                                matchPurchaseGroupViewModel5.k.set(i, Boolean.valueOf(z2));
                            }
                            C342790DPe value3 = matchPurchaseGroupViewModel5.g.getValue();
                            if (value3 != null) {
                                String str3 = value3.LIZ;
                                List<C342820DPh> list2 = value3.LIZIZ;
                                if (list2 != null) {
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    int i2 = 0;
                                    for (Object obj : list2) {
                                        int i3 = i2 + 1;
                                        if (i2 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        C342820DPh c342820DPh = (C342820DPh) obj;
                                        if (z2) {
                                            z = c342820DPh.j;
                                        } else {
                                            z = false;
                                        }
                                        arrayList.add(C342820DPh.LIZ(c342820DPh, z, null, false, 12255));
                                        i2 = i3;
                                    }
                                } else {
                                    arrayList = null;
                                }
                                c342790DPe = new C342790DPe(str3, arrayList);
                            } else {
                                c342790DPe = null;
                            }
                            matchPurchaseGroupViewModel5.g.setValue(c342790DPe);
                            matchPurchaseGroupViewModel5.Yk1();
                        }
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
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.mat4.pre.PurchaseButtonPresenter$bindV2BuyButtonArea$2$1", "com_bytedance_android_shopping_anchorv3_matchpurchase_presenter_PurchaseButtonPresenter$bindV2BuyButtonArea$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0144 A[PHI: r12
      0x0144: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String), (r12v3 java.lang.String), (r12v3 java.lang.String) binds: [B:71:0x00f3, B:73:0x00f7, B:75:0x00fb, B:77:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0146 A[PHI: r9
      0x0146: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:53:0x00cb, B:55:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd A[PHI: r9
      0x00cd: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String) binds: [B:53:0x00cb, B:51:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f5 A[PHI: r12
      0x00f5: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:71:0x00f3, B:69:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c A[PHI: r14
      0x011c: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:86:0x011a, B:84:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0122 A[PHI: r14
      0x0122: PHI (r14v2 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:86:0x011a, B:88:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$31(Y.ACListenerS44S0100000_7 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS44S0100000_7.LIZ$31(Y.ACListenerS44S0100000_7, android.view.View):void");
    }

    public static void LIZ$32(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        String enterFrom;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        String strLJIILIIL;
        String strLJIILIIL2;
        C0DHV mallResourceCard = ((InnerFeedPageRightWidget) aCListenerS44S0100000_7.l0).getMallResourceCard();
        String simpleName = null;
        if (mallResourceCard != null && (strLJIILIIL = mallResourceCard.LJIILIIL()) != null) {
            InnerFeedPageRightWidget innerFeedPageRightWidget = (InnerFeedPageRightWidget) aCListenerS44S0100000_7.l0;
            try {
                Uri uri = Uri.parse(strLJIILIIL);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Uri uri2 = Uri.parse(Uri.parse(strLJIILIIL).getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                String string = C5804027z.LIZJ(uri, "url", C5804027z.LIZJ(uri2, "enter_from", "product_flow_page_inflow_float").toString()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ECRouterService.INSTANCE.openSchema(innerFeedPageRightWidget.getContext(), string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InnerFeedPageRightWidget$updateFloatMallVisibility$1", "com_bytedance_android_shopping_feed_view_InnerFeedPageRightWidget$updateFloatMallVisibility$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                Context context = innerFeedPageRightWidget.getContext();
                C0DHV mallResourceCard2 = innerFeedPageRightWidget.getMallResourceCard();
                if (mallResourceCard2 != null) {
                    strLJIILIIL2 = mallResourceCard2.LJIILIIL();
                } else {
                    strLJIILIIL2 = null;
                }
                eCRouterService.openSchema(context, strLJIILIIL2);
            }
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context2 = ((InnerFeedPageRightWidget) aCListenerS44S0100000_7.l0).getContext();
        ProductFeedViewModel productFeedViewModel = ((InnerFeedPageRightWidget) aCListenerS44S0100000_7.l0).f;
        if (productFeedViewModel != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            enterFrom = logExtraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        String enterFrom2 = String.valueOf(enterFrom);
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        Single.fromCallable(new ACallableS17S1200000_7(2, enterFrom2, context2, 4)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.v.InnerFeedPageRightWidget$updateFloatMallVisibility$1", "com_bytedance_android_shopping_feed_view_InnerFeedPageRightWidget$updateFloatMallVisibility$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$33(Y.ACListenerS44S0100000_7 r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS44S0100000_7.LIZ$33(Y.ACListenerS44S0100000_7, android.view.View):void");
    }

    public static void LIZ$48(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        PromotionProductStruct product;
        String promotionId;
        PromotionProductBaseStruct baseInfo;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C0DQ7 productV2;
        String strLIZ;
        C342030DMg respExtra;
        Map<String, Object> tracker;
        FeedCardProduct product2;
        Context context = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).a.getContext();
        String simpleName = null;
        if (!(context instanceof Activity)) {
            context = null;
        }
        FeedCard feedCard = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).e;
        if (feedCard != null && (product2 = feedCard.getProduct()) != null) {
            product = product2.getProduct();
        } else {
            product = null;
        }
        if (context != null && product != null) {
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNullParameter(view, "view");
            C0DNT.LIZIZ = new WeakReference<>(view);
            ProductFeedActionHelper productFeedActionHelper = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).h2().b;
            if (productFeedActionHelper != null) {
                BtmModel btmModelLJI = C342290DNg.LJI(((ThemeProductCardVH) aCListenerS44S0100000_7.l0).h, new BcmParams());
                ThemeFeedViewModel themeFeedViewModelH2 = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).h2();
                ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
                FeedCard feedCard2 = themeProductCardVH.e;
                int adapterPosition = themeProductCardVH.getAdapterPosition();
                themeFeedViewModelH2.getClass();
                try {
                    JSONObject jSONObject = new JSONObject();
                    InFeedParams inFeedParams = themeFeedViewModelH2.a;
                    if (inFeedParams != null && (tracker = inFeedParams.getTracker()) != null) {
                        ArrayList arrayList = new ArrayList(tracker.size());
                        for (Map.Entry<String, Object> entry : tracker.entrySet()) {
                            arrayList.add(jSONObject.put(entry.getKey(), entry.getValue()));
                        }
                    }
                    if (feedCard2 != null && (respExtra = feedCard2.getRespExtra()) != null) {
                        strLIZ = respExtra.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    jSONObject.put("request_id", strLIZ);
                    jSONObject.put("inflow_order", adapterPosition);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.vie1.the15", "gentifoacar1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                AddCartListener addCartListener = new AddCartListener() { // from class: X.0DMn
                    @Override // com.bytedance.android.shopping.data.api.AddCartListener
                    public final boolean needToast() {
                        return true;
                    }

                    @Override // com.bytedance.android.shopping.data.api.AddCartListener
                    public final void onSuccess(int i) {
                    }
                };
                FeedCard feedCard3 = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).e;
                if (feedCard3 != null) {
                    productV2 = feedCard3.getProductV2();
                } else {
                    productV2 = null;
                }
                productFeedActionHelper.LIZLLL(product, btmModelLJI, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, addCartListener, productV2);
            }
        }
        if (product != null && (baseInfo = product.getBaseInfo()) != null) {
            promotionId = baseInfo.getPromotionId();
        } else {
            promotionId = null;
        }
        JSONObject jSONObjectLIZ = C342090DMm.LIZ(view, promotionId);
        C342200DMx c342200DMx = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).h2().c;
        if (c342200DMx != null) {
            int adapterPosition2 = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).getAdapterPosition();
            ThemeProductCardVH themeProductCardVH2 = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
            c342200DMx.LJFF(adapterPosition2, themeProductCardVH2.h, jSONObjectLIZ, themeProductCardVH2.e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$abilityAddCartClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$abilityAddCartClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        Collection collection;
        LinkedList linkedList;
        aCListenerS44S0100000_7.getClass();
        SkuViewModel skuViewModel = ((HeaderPresenter) aCListenerS44S0100000_7.l0).a;
        String simpleName = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        if (!C348250DeG.LIZ(skuViewModel.b)) {
            SkuViewModel skuViewModel2 = ((HeaderPresenter) aCListenerS44S0100000_7.l0).a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            collection = skuViewModel2.G;
        } else {
            SkuViewModel skuViewModel3 = ((HeaderPresenter) aCListenerS44S0100000_7.l0).a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            ArrayList arrayList = (ArrayList) skuViewModel3.L4;
            boolean z = !arrayList.isEmpty();
            collection = arrayList;
            if (!z) {
                SkuViewModel skuViewModel4 = ((HeaderPresenter) aCListenerS44S0100000_7.l0).a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                collection = skuViewModel4.K4;
            }
        }
        if (collection != null) {
            HeaderPresenter headerPresenter = (HeaderPresenter) aCListenerS44S0100000_7.l0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            for (Object bigCover : collection) {
                if (bigCover == null) {
                    SkuViewModel skuViewModel5 = headerPresenter.a;
                    if (skuViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel5 = null;
                    }
                    SkuInfoVO value = skuViewModel5.a.getValue();
                    if (value == null || (bigCover = value.getBigCover()) == null) {
                        bigCover = "";
                    }
                }
                arrayList2.add(bigCover);
            }
            if (!arrayList2.isEmpty()) {
                final HeaderPresenter headerPresenter2 = (HeaderPresenter) aCListenerS44S0100000_7.l0;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
                    galleryMediaModel.setUrl(str);
                    arrayList3.add(galleryMediaModel);
                }
                GalleryViewer galleryViewer = new GalleryViewer(headerPresenter2.getQContext().context(), new GalleryAdapter());
                galleryViewer.setMedias(arrayList3);
                TitleIndicator titleIndicator = galleryViewer.getTitleIndicator();
                SkuViewModel skuViewModel6 = headerPresenter2.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                if (!C348250DeG.LIZ(skuViewModel6.b)) {
                    SkuViewModel skuViewModel7 = headerPresenter2.a;
                    if (skuViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel7 = null;
                    }
                    linkedList = new LinkedList(skuViewModel7.H);
                } else {
                    SkuViewModel skuViewModel8 = headerPresenter2.a;
                    if (skuViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel8 = null;
                    }
                    linkedList = new LinkedList(skuViewModel8.M4);
                }
                titleIndicator.setData(linkedList);
                galleryViewer.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0DSE
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                    public final void onPageSelected(int i) {
                        SkuViewModel skuViewModel9 = headerPresenter2.a;
                        if (skuViewModel9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel9 = null;
                        }
                        SkuViewModel.hl1(skuViewModel9, "slide_product_big_picture", new Pair[]{TuplesKt.to("enter_method_pic", "product_infolayer"), TuplesKt.to("enter_method_pic", "product_infolayer"), TuplesKt.to("item_order", String.valueOf(i + 1))}, null, null, null, 28);
                    }
                });
                SkuViewModel skuViewModel9 = headerPresenter2.a;
                if (skuViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel9 = null;
                }
                int i = skuViewModel9.B;
                Intrinsics.checkNotNull(view);
                galleryViewer.showAnimated(i, view);
                SkuViewModel skuViewModel10 = headerPresenter2.a;
                if (skuViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel10 = null;
                }
                SkuViewModel.hl1(skuViewModel10, "click_product_infolayer_picture", new Pair[0], null, null, null, 28);
            }
        }
        SkuViewModel skuViewModel11 = ((HeaderPresenter) aCListenerS44S0100000_7.l0).a;
        if (skuViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel11 = null;
        }
        if (skuViewModel11.b.isFromSuperMarket()) {
            SkuViewModel skuViewModel12 = ((HeaderPresenter) aCListenerS44S0100000_7.l0).a;
            if (skuViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel12 = null;
            }
            skuViewModel12.doEventAction("market_click_product_params_picture", new Pair[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.HeaderPresenter$initViews$3", "com_bytedance_android_ec_common_impl_sku_presenter_HeaderPresenter$initViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String navLink;
        String productId;
        String prevPage;
        String pageName;
        String recTopicId;
        String pageName2;
        String pageName3;
        String eSceneId;
        InFeedParams inFeedParams;
        PromotionProductStoreEntryStruct storeEntry;
        FeedCard feedCard = ((ThemeProductCardVH) aCListenerS44S0100000_7.l0).e;
        String simpleName = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            ThemeProductCardVH themeProductCardVH = (ThemeProductCardVH) aCListenerS44S0100000_7.l0;
            ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
            int adapterPosition = themeProductCardVH.getAdapterPosition();
            BtmItemBuilder btmItemBuilder = themeProductCardVH.l;
            themeFeedViewModelH2.getClass();
            PromotionProductAuthorEntriesStruct entryInfo = product2.getEntryInfo();
            if (entryInfo != null && (storeEntry = entryInfo.getStoreEntry()) != null) {
                navLink = storeEntry.getNavLink();
            } else {
                navLink = null;
            }
            String str = "";
            if (navLink == null) {
                navLink = "";
            }
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
                productId = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            InFeedParams inFeedParams2 = themeFeedViewModelH2.a;
            if (inFeedParams2 == null || (prevPage = inFeedParams2.getPrevPage()) == null) {
                prevPage = "";
            }
            sb.append(prevPage);
            sb.append("__");
            InFeedParams inFeedParams3 = themeFeedViewModelH2.a;
            if (inFeedParams3 == null || (pageName = inFeedParams3.getPageName()) == null) {
                pageName = "";
            }
            sb.append(pageName);
            sb.append("__");
            sb.append(adapterPosition);
            sb.append("__");
            InFeedParams inFeedParams4 = themeFeedViewModelH2.a;
            if (inFeedParams4 == null || (recTopicId = inFeedParams4.getRecTopicId()) == null) {
                recTopicId = "";
            }
            sb.append(recTopicId);
            String strRelease = StringBuilderCache.release(sb);
            InFeedParams inFeedParams5 = themeFeedViewModelH2.a;
            if (inFeedParams5 != null) {
                pageName2 = inFeedParams5.getPageName();
            } else {
                pageName2 = null;
            }
            if (Intrinsics.areEqual(pageName2, "feed_product_page") && ((inFeedParams = themeFeedViewModelH2.a) == null || (strRelease = inFeedParams.getPrevPage()) == null)) {
                strRelease = "";
            }
            JSONObject jSONObject = new JSONObject();
            InFeedParams inFeedParams6 = themeFeedViewModelH2.a;
            if (inFeedParams6 != null && (eSceneId = inFeedParams6.getESceneId()) != null) {
                jSONObject.put("ecom_scene_id", eSceneId);
            }
            ProductFeedActionHelper productFeedActionHelper = themeFeedViewModelH2.b;
            if (productFeedActionHelper != null) {
                InFeedParams inFeedParams7 = themeFeedViewModelH2.a;
                if (inFeedParams7 != null && (pageName3 = inFeedParams7.getPageName()) != null) {
                    str = pageName3;
                }
                productFeedActionHelper.LJFF(navLink, strRelease, productId, str, Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), C342290DNg.LJIIIIZZ(btmItemBuilder, null));
            }
            C342200DMx c342200DMx = themeProductCardVH.h2().c;
            if (c342200DMx != null) {
                c342200DMx.LJJIII(themeProductCardVH.getAdapterPosition(), themeProductCardVH.l, themeProductCardVH.e);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS44S0100000_7.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$abilityShopClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$abilityShopClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        List<String> list;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        SkuViewModel skuViewModel;
        QLiveData<SkuInfoVO> qLiveData;
        SkuInfoVO value;
        SkuViewModel skuViewModel2 = ((C348660Dev) aCListenerS44S0100000_7.l0).p;
        String simpleName = null;
        if (skuViewModel2 != null && (list = skuViewModel2.G) != null && (!list.isEmpty())) {
            C348660Dev c348660Dev = (C348660Dev) aCListenerS44S0100000_7.l0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object bigCover : list) {
                if (bigCover == null && ((skuViewModel = c348660Dev.p) == null || (qLiveData = skuViewModel.a) == null || (value = qLiveData.getValue()) == null || (bigCover = value.getBigCover()) == null)) {
                    bigCover = "";
                }
                arrayList.add(bigCover);
            }
            if (!arrayList.isEmpty()) {
                final C348660Dev c348660Dev2 = (C348660Dev) aCListenerS44S0100000_7.l0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
                    galleryMediaModel.setUrl(str);
                    arrayList2.add(galleryMediaModel);
                }
                if (ECExperiments.LJIILIIL()) {
                    Context context = c348660Dev2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    GalleryViewerV2 galleryViewerV2 = new GalleryViewerV2(context, null, false, new C0DS8());
                    galleryViewerV2.setMedias(arrayList2);
                    C291590BOg titleIndicator = galleryViewerV2.getTitleIndicator();
                    SkuViewModel skuViewModel3 = c348660Dev2.p;
                    if (skuViewModel3 == null || (listEmptyList2 = skuViewModel3.H) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    titleIndicator.setData(new LinkedList(listEmptyList2));
                    galleryViewerV2.setOnDismissListener(new OnDismissListener() { // from class: X.0DSD
                        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
                        public final void onDismiss(int i) {
                            Function1<? super Integer, Unit> function1 = c348660Dev2.r;
                            if (function1 != null) {
                                function1.invoke(Integer.valueOf(i));
                            }
                        }
                    });
                    galleryViewerV2.setOnPageSelectedListener(galleryViewerV2.getOnPageSelectedListener());
                    galleryViewerV2.show(c348660Dev2.getCurrentPosition());
                } else {
                    Context context2 = c348660Dev2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    GalleryViewer galleryViewer = new GalleryViewer(context2, new GalleryAdapter());
                    galleryViewer.setMedias(arrayList2);
                    TitleIndicator titleIndicator2 = galleryViewer.getTitleIndicator();
                    SkuViewModel skuViewModel4 = c348660Dev2.p;
                    if (skuViewModel4 == null || (listEmptyList = skuViewModel4.H) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    titleIndicator2.setData(new LinkedList(listEmptyList));
                    galleryViewer.setOnPageSelectedListener(galleryViewer.getOnPageSelectedListener());
                    galleryViewer.show(c348660Dev2.getCurrentPosition());
                }
            }
        }
        SkuViewModel skuViewModel5 = ((C348660Dev) aCListenerS44S0100000_7.l0).p;
        if (skuViewModel5 != null) {
            SkuViewModel.hl1(skuViewModel5, "sku_panel_module_click", new Pair[]{TuplesKt.to("module_name", "big_pic_choose")}, null, null, null, 28);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SpecItemOptimizeView$updateBigPicAndName$1", "com_bytedance_android_ec_common_impl_sku_view_SpecItemOptimizeView$updateBigPicAndName$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) {
        Collection collection;
        LinkedList linkedList;
        LinkedList linkedList2;
        aCListenerS44S0100000_7.getClass();
        SkuViewModel skuViewModel = ((HeaderOptimizePresenter) aCListenerS44S0100000_7.l0).a;
        String simpleName = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        if (!C348250DeG.LIZ(skuViewModel.b)) {
            SkuViewModel skuViewModel2 = ((HeaderOptimizePresenter) aCListenerS44S0100000_7.l0).a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            collection = skuViewModel2.G;
        } else {
            SkuViewModel skuViewModel3 = ((HeaderOptimizePresenter) aCListenerS44S0100000_7.l0).a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            ArrayList arrayList = (ArrayList) skuViewModel3.L4;
            boolean z = !arrayList.isEmpty();
            collection = arrayList;
            if (!z) {
                SkuViewModel skuViewModel4 = ((HeaderOptimizePresenter) aCListenerS44S0100000_7.l0).a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                collection = skuViewModel4.K4;
            }
        }
        if (collection != null) {
            HeaderOptimizePresenter headerOptimizePresenter = (HeaderOptimizePresenter) aCListenerS44S0100000_7.l0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            for (Object bigCover : collection) {
                if (bigCover == null) {
                    SkuViewModel skuViewModel5 = headerOptimizePresenter.a;
                    if (skuViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel5 = null;
                    }
                    SkuInfoVO value = skuViewModel5.a.getValue();
                    if (value == null || (bigCover = value.getBigCover()) == null) {
                        bigCover = "";
                    }
                }
                arrayList2.add(bigCover);
            }
            if (!arrayList2.isEmpty()) {
                final HeaderOptimizePresenter headerOptimizePresenter2 = (HeaderOptimizePresenter) aCListenerS44S0100000_7.l0;
                final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
                    galleryMediaModel.setUrl(str);
                    arrayList3.add(galleryMediaModel);
                }
                if (ECExperiments.LJIILIIL()) {
                    GalleryViewerV2 galleryViewerV2 = new GalleryViewerV2(headerOptimizePresenter2.getQContext().context(), null, false, new C0DS8());
                    galleryViewerV2.setMedias(arrayList3);
                    C291590BOg titleIndicator = galleryViewerV2.getTitleIndicator();
                    SkuViewModel skuViewModel6 = headerOptimizePresenter2.a;
                    if (skuViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel6 = null;
                    }
                    if (!C348250DeG.LIZ(skuViewModel6.b)) {
                        SkuViewModel skuViewModel7 = headerOptimizePresenter2.a;
                        if (skuViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel7 = null;
                        }
                        linkedList2 = new LinkedList(skuViewModel7.H);
                    } else {
                        SkuViewModel skuViewModel8 = headerOptimizePresenter2.a;
                        if (skuViewModel8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel8 = null;
                        }
                        linkedList2 = new LinkedList(skuViewModel8.M4);
                    }
                    titleIndicator.setData(linkedList2);
                    galleryViewerV2.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0DSF
                        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                        public final void onPageSelected(int i) {
                            SkuViewModel skuViewModel9 = headerOptimizePresenter2.a;
                            if (skuViewModel9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel9 = null;
                            }
                            SkuViewModel.hl1(skuViewModel9, "slide_product_big_picture", new Pair[]{TuplesKt.to("enter_method_pic", "product_infolayer"), TuplesKt.to("enter_method_pic", "product_infolayer"), TuplesKt.to("item_order", String.valueOf(i + 1))}, null, null, null, 28);
                        }
                    });
                    galleryViewerV2.setOnDismissListener(new OnDismissListener() { // from class: X.0DSH
                        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
                        public final void onDismiss(int i) {
                            if (arrayList3.size() > 1) {
                                SkuViewModel skuViewModel9 = headerOptimizePresenter2.a;
                                if (skuViewModel9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    skuViewModel9 = null;
                                }
                                skuViewModel9.x.setValue(Integer.valueOf(i));
                            }
                        }
                    });
                    SkuViewModel skuViewModel9 = headerOptimizePresenter2.a;
                    if (skuViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel9 = null;
                    }
                    galleryViewerV2.show(skuViewModel9.B);
                } else {
                    GalleryViewer galleryViewer = new GalleryViewer(headerOptimizePresenter2.getQContext().context(), new GalleryAdapter());
                    galleryViewer.setMedias(arrayList3);
                    TitleIndicator titleIndicator2 = galleryViewer.getTitleIndicator();
                    SkuViewModel skuViewModel10 = headerOptimizePresenter2.a;
                    if (skuViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel10 = null;
                    }
                    if (!C348250DeG.LIZ(skuViewModel10.b)) {
                        SkuViewModel skuViewModel11 = headerOptimizePresenter2.a;
                        if (skuViewModel11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel11 = null;
                        }
                        linkedList = new LinkedList(skuViewModel11.H);
                    } else {
                        SkuViewModel skuViewModel12 = headerOptimizePresenter2.a;
                        if (skuViewModel12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel12 = null;
                        }
                        linkedList = new LinkedList(skuViewModel12.M4);
                    }
                    titleIndicator2.setData(linkedList);
                    galleryViewer.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0DSG
                        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                        public final void onPageSelected(int i) {
                            SkuViewModel skuViewModel13 = headerOptimizePresenter2.a;
                            if (skuViewModel13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel13 = null;
                            }
                            SkuViewModel.hl1(skuViewModel13, "slide_product_big_picture", new Pair[]{TuplesKt.to("enter_method_pic", "product_infolayer"), TuplesKt.to("enter_method_pic", "product_infolayer"), TuplesKt.to("item_order", String.valueOf(i + 1))}, null, null, null, 28);
                        }
                    });
                    SkuViewModel skuViewModel13 = headerOptimizePresenter2.a;
                    if (skuViewModel13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel13 = null;
                    }
                    galleryViewer.show(skuViewModel13.B);
                }
                SkuViewModel skuViewModel14 = headerOptimizePresenter2.a;
                if (skuViewModel14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel14 = null;
                }
                SkuViewModel.hl1(skuViewModel14, "click_product_infolayer_picture", new Pair[0], null, null, null, 28);
            }
        }
        SkuViewModel skuViewModel15 = ((HeaderOptimizePresenter) aCListenerS44S0100000_7.l0).a;
        if (skuViewModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel15 = null;
        }
        if (skuViewModel15.b.isFromSuperMarket()) {
            SkuViewModel skuViewModel16 = ((HeaderOptimizePresenter) aCListenerS44S0100000_7.l0).a;
            if (skuViewModel16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel16 = null;
            }
            skuViewModel16.doEventAction("market_click_product_params_picture", new Pair[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.HeaderOptimizePresenter$initViews$2", "com_bytedance_android_ec_common_impl_sku_presenter_HeaderOptimizePresenter$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS44S0100000_7 aCListenerS44S0100000_7, View view) throws JSONException, NumberFormatException {
        String promotionId;
        String string;
        String productId;
        String strOptString;
        String metaParam;
        String strOptString2;
        String shareTemplate;
        String title;
        long jLongValue;
        ECUrlModel icon;
        ECUrlModel eCUrlModel;
        String promotionId2;
        String productId2;
        String liveWindowRoomId;
        String shopId;
        int visitorCount;
        long type;
        int i;
        String strOptString3;
        String str;
        String str2;
        int i2;
        String detailUrl;
        Observable observableOnErrorReturnItem;
        Disposable disposableSubscribe;
        PromotionProductExtraStruct extraInfo;
        Map<String, String> extra;
        String str3;
        PromotionProductExtraStruct extraInfo2;
        Map<String, String> extra2;
        JSONObject jSONObjectLJIJI;
        PromotionProductActivitiesStruct activities;
        Integer promotionSource;
        List<ECUrlModel> images;
        PromotionProductActivitiesStruct activities2;
        PromotionMarketFloor platformTextActivity;
        Long sales;
        JSONObject jSONObjectPut;
        AnchorV3PromotionRequestParam requestParam;
        String metaParam2;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectPut2;
        String promotionId3;
        String productId3;
        ECAdLogExtra adLogExtra;
        long jLongValue2;
        JSONObject jSONObjectLJIJI2;
        Integer promotionSource2;
        aCListenerS44S0100000_7.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0D9A c0d9a = (C0D9A) aCListenerS44S0100000_7.l0;
        String simpleName = null;
        if (jCurrentTimeMillis - c0d9a.LJIIJ >= 1000) {
            c0d9a.LJIIJ = jCurrentTimeMillis;
            Function0<Boolean> function0 = c0d9a.LJ;
            if ((function0 == null || !function0.invoke().booleanValue()) && ((C0D9A) aCListenerS44S0100000_7.l0).LIZJ.getAlpha() > 0.1f) {
                C0D9A c0d9a2 = (C0D9A) aCListenerS44S0100000_7.l0;
                c0d9a2.getClass();
                C0D9B c0d9b = new C0D9B();
                c0d9b.a = c0d9a2.LIZ.getRequestParam().getItemId();
                PromotionProductBaseStruct baseInfo = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo != null) {
                    promotionId = baseInfo.getPromotionId();
                } else {
                    promotionId = null;
                }
                c0d9b.b = promotionId;
                c0d9b.c = c0d9a2.LIZ.getAuthorId();
                c0d9b.g = c0d9a2.LIZ.getRequestParam().getSourcePage();
                c0d9b.d = "full_screen_card";
                String pageName = c0d9a2.LIZ.getPageName();
                if (pageName == null) {
                    pageName = "product_detail";
                }
                c0d9b.f = pageName;
                PromotionProductBaseStruct baseInfo2 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo2 != null && (promotionSource2 = baseInfo2.getPromotionSource()) != null) {
                    string = promotionSource2.toString();
                } else {
                    string = null;
                }
                c0d9b.e = string;
                c0d9b.i = c0d9a2.LIZ.getEnterMethod();
                c0d9b.h = c0d9a2.LIZ.getSourceMethod();
                PromotionProductBaseStruct baseInfo3 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo3 != null) {
                    productId = baseInfo3.getProductId();
                } else {
                    productId = null;
                }
                c0d9b.j = productId;
                c0d9b.k = c0d9a2.LIZ.getFollowStatus();
                String entranceInfo = c0d9a2.LIZ.getEntranceInfo();
                if (entranceInfo != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo)) != null) {
                    strOptString = jSONObjectLJIJI2.optString("carrier_source");
                } else {
                    strOptString = null;
                }
                c0d9b.l = strOptString;
                HashMap<String, String> map = c0d9a2.LJIIIZ;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        InterfaceC330220CqH.LIZ.getClass();
                        c0d9b.appendParam(key, value, C330200CqF.LIZIZ);
                    }
                }
                c0d9b.post(null, null);
                C0D3C c0d3c = C0D3C.LIZ;
                AnchorV3Param anchorV3Param = c0d9a2.LIZ;
                c0d3c.getClass();
                long jLongValue3 = 0;
                if (anchorV3Param != null && anchorV3Param.isLuban() && (productId3 = anchorV3Param.getProductId()) != null && (adLogExtra = anchorV3Param.getAdLogExtra()) != null) {
                    HashMap map2 = new HashMap();
                    map2.put("product_id", productId3);
                    C0DCU c0dcu = C0DCU.LIZ;
                    String creativeId = adLogExtra.getCreativeId();
                    creativeId.toString();
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
                    if (longOrNull != null) {
                        jLongValue2 = longOrNull.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    String logExtra = adLogExtra.getLogExtra();
                    String adExtraData = adLogExtra.getAdExtraData();
                    c0dcu.getClass();
                    C0DCU.LIZLLL(jLongValue2, "share_product", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map2), null));
                }
                Bundle bundle = new Bundle();
                bundle.putString("author_id", c0d9a2.LIZ.getAuthorId());
                bundle.putString("sec_author_id", c0d9a2.LIZ.getRequestParam().getSecAuthorId());
                bundle.putString("item_id", c0d9a2.LIZ.getRequestParam().getItemId());
                if (c0d9a2.LJI) {
                    PromotionProductStruct promotionProductStruct = c0d9a2.LIZIZ;
                    AnchorV3Param anchorV3Param2 = c0d9a2.LIZ;
                    boolean z = c0d9a2.LJII;
                    Intrinsics.checkNotNullParameter(promotionProductStruct, "promotionProductStruct");
                    if (anchorV3Param2 != null && (requestParam = anchorV3Param2.getRequestParam()) != null && (metaParam2 = requestParam.getMetaParam()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(metaParam2)) != null) {
                        JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(jSONObjectOrNull.optString("entrance_info"));
                        if (jSONObjectOrNull2 != null) {
                            if (z) {
                                jSONObjectOrNull2.put("ecom_group_type", "product_card");
                                jSONObjectOrNull2.put("module_label", "guess_you_like_product");
                            } else {
                                jSONObjectOrNull2.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
                            }
                            PromotionProductBaseStruct baseInfo4 = promotionProductStruct.getBaseInfo();
                            if (baseInfo4 != null) {
                                promotionId3 = baseInfo4.getPromotionId();
                            } else {
                                promotionId3 = null;
                            }
                            jSONObjectPut2 = jSONObjectOrNull2.put("promotion_id", promotionId3);
                        } else {
                            jSONObjectPut2 = null;
                        }
                        jSONObjectPut = jSONObjectOrNull.put("entrance_info", String.valueOf(jSONObjectPut2));
                    } else {
                        jSONObjectPut = null;
                    }
                    metaParam = String.valueOf(jSONObjectPut);
                } else {
                    metaParam = c0d9a2.LIZ.getRequestParam().getMetaParam();
                }
                JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(metaParam);
                if (jSONObjectLJIJI3 != null) {
                    strOptString2 = jSONObjectLJIJI3.optString("entrance_info");
                } else {
                    strOptString2 = null;
                }
                JSONObject jSONObjectLJIJI4 = C337620D5h.LJIJI(strOptString2);
                if (jSONObjectLJIJI4 != null) {
                    jSONObjectLJIJI4.remove("ecom_scene_id");
                }
                if (jSONObjectLJIJI3 != null) {
                    jSONObjectLJIJI3.put("entrance_info", String.valueOf(jSONObjectLJIJI4));
                }
                bundle.putString("meta_param", String.valueOf(jSONObjectLJIJI3));
                bundle.putString("source_page", c0d9a2.LIZ.getRequestParam().getSourcePage());
                bundle.putString("enter_method", c0d9a2.LIZ.getEnterMethod());
                PromotionProductExtraStruct extraInfo3 = c0d9a2.LIZIZ.getExtraInfo();
                if (extraInfo3 != null) {
                    shareTemplate = extraInfo3.getShareTemplate();
                } else {
                    shareTemplate = null;
                }
                bundle.putString("share_template", shareTemplate);
                PromotionProductBaseStruct baseInfo5 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo5 != null) {
                    title = baseInfo5.getTitle();
                } else {
                    title = null;
                }
                bundle.putString(MiPushMessage.KEY_TITLE, title);
                C0D9E c0d9e = C0D9E.LIZ;
                PromotionProductStruct promotionProductStruct2 = c0d9a2.LIZIZ;
                c0d9e.getClass();
                Long lLIZ = C0D9E.LIZ(promotionProductStruct2);
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                bundle.putLong("price", jLongValue);
                PromotionProductBaseStruct baseInfo6 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo6 != null && (sales = baseInfo6.getSales()) != null) {
                    jLongValue3 = sales.longValue();
                }
                bundle.putLong("sale_count", jLongValue3);
                PromotionProductPrivilegesStruct privilegeInfo = c0d9a2.LIZIZ.getPrivilegeInfo();
                if (privilegeInfo != null && (activities2 = privilegeInfo.getActivities()) != null && (platformTextActivity = activities2.getPlatformTextActivity()) != null) {
                    icon = platformTextActivity.getIcon();
                } else {
                    icon = null;
                }
                bundle.putSerializable(Constants.PHONE_BRAND, icon);
                PromotionProductBaseStruct baseInfo7 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo7 != null && (images = baseInfo7.getImages()) != null) {
                    eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
                } else {
                    eCUrlModel = null;
                }
                bundle.putSerializable("image", eCUrlModel);
                PromotionProductBaseStruct baseInfo8 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo8 != null) {
                    promotionId2 = baseInfo8.getPromotionId();
                } else {
                    promotionId2 = null;
                }
                bundle.putString("promotion_id", promotionId2);
                PromotionProductBaseStruct baseInfo9 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo9 != null) {
                    productId2 = baseInfo9.getProductId();
                } else {
                    productId2 = null;
                }
                bundle.putString("product_id", productId2);
                bundle.putString("video_id", c0d9a2.LIZ.getVideoId());
                ECUIParam uiParam = c0d9a2.LIZ.getUiParam();
                if (uiParam != null) {
                    liveWindowRoomId = uiParam.getLiveWindowRoomId();
                } else {
                    liveWindowRoomId = null;
                }
                bundle.putString("live_id", liveWindowRoomId);
                PromotionProductExtraStruct extraInfo4 = c0d9a2.LIZIZ.getExtraInfo();
                if (extraInfo4 == null || (shopId = extraInfo4.getShopId()) == null) {
                    shopId = "";
                }
                bundle.putString("shop_id", shopId);
                bundle.putString("share_action_type", "click");
                bundle.putString("inflow_product_card_mode", c0d9a2.LJIIIIZZ);
                PromotionProductExtraStruct extraInfo5 = c0d9a2.LIZIZ.getExtraInfo();
                if (extraInfo5 != null) {
                    visitorCount = (int) extraInfo5.getVisitorCount();
                } else {
                    visitorCount = 0;
                }
                bundle.putInt("visitor_count", visitorCount);
                PromotionProductBaseStruct baseInfo10 = c0d9a2.LIZIZ.getBaseInfo();
                if (baseInfo10 != null && (promotionSource = baseInfo10.getPromotionSource()) != null) {
                    type = promotionSource.intValue();
                } else {
                    type = SourceType.UNKNOWN.getType();
                }
                bundle.putLong("promotion_source", type);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("marketing_channel", c0d9a2.LIZ.getRequestParam().getMarketChannel());
                bundle.putString("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                PromotionProductPrivilegesStruct privilegeInfo2 = c0d9a2.LIZIZ.getPrivilegeInfo();
                if (privilegeInfo2 != null && (activities = privilegeInfo2.getActivities()) != null && activities.getSubsidizedActivity() != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                bundle.putInt("million_discount_product", i);
                String entranceInfo2 = c0d9a2.LIZ.getEntranceInfo();
                if (entranceInfo2 != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo2)) != null) {
                    strOptString3 = jSONObjectLJIJI.optString("carrier_source");
                } else {
                    strOptString3 = null;
                }
                bundle.putString("carrier_source", strOptString3);
                if (c0d9a2.LJI) {
                    bundle.putString("is_from_inflow_feed", ProfileManager.VERSION);
                    if (c0d9a2.LJII) {
                        bundle.putString("is_from_guess_u_like", ProfileManager.VERSION);
                    }
                }
                bundle.putString("request_additions", c0d9a2.LIZ.getRequestParam().m331getRequestAdditions());
                if (c0d9a2.LJI || c0d9a2.LJII) {
                    if (c0d9a2.LJII) {
                        str = "c3865.d3257";
                    } else {
                        str = "c4701.d559069";
                    }
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
                    btmItemBuilder.withView(c0d9a2.LIZJ);
                    bundle.putString("btm_id", btmSDK.createBtmId(btmItemBuilder.build()));
                }
                HashMap<String, String> map3 = c0d9a2.LJIIIZ;
                if (map3 != null) {
                    for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                        bundle.putString(entry2.getKey(), entry2.getValue());
                    }
                }
                PromotionProductStruct promotionProductStruct3 = c0d9a2.LIZIZ;
                if (promotionProductStruct3 != null && (extraInfo2 = promotionProductStruct3.getExtraInfo()) != null && (extra2 = extraInfo2.getExtra()) != null) {
                    str2 = extra2.get("channel_id");
                } else {
                    str2 = null;
                }
                bundle.putString("channel_id", str2);
                PromotionProductStruct promotionProductStruct4 = c0d9a2.LIZIZ;
                if (promotionProductStruct4 != null && (extraInfo = promotionProductStruct4.getExtraInfo()) != null && (extra = extraInfo.getExtra()) != null && (str3 = extra.get("channel_type")) != null) {
                    i2 = Integer.parseInt(str3);
                } else {
                    i2 = 0;
                }
                bundle.putInt("channel_type", i2);
                IDisposableScope iDisposableScope = c0d9a2.LIZLLL;
                if (iDisposableScope == null || (observableOnErrorReturnItem = SchedulerUtilKt.io2main(((AbstractFetcher) c0d9a2.LJFF.getValue()).request(Unit.INSTANCE)).onErrorReturnItem(EmptyShopGuideInfoResponse.INSTANCE)) == null || (disposableSubscribe = observableOnErrorReturnItem.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(bundle, c0d9a2, 25), 17), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(79), 17))) == null || DisposableScopeKt.addTo(disposableSubscribe, iDisposableScope) == null) {
                    PromotionProductExtraStruct extraInfo6 = c0d9a2.LIZIZ.getExtraInfo();
                    if (extraInfo6 != null) {
                        detailUrl = extraInfo6.getDetailUrl();
                    } else {
                        detailUrl = null;
                    }
                    bundle.putString("detail_url", C0D9A.LIZ(detailUrl));
                    C343870DTi c343870DTi = C343870DTi.LIZIZ;
                    c343870DTi.reportECShareClick(bundle, "click", c0d9a2.LIZ.getRequestParam().getSourcePage());
                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        IECShareHostService.DefaultImpls.shareAnchorV3Good$default(c343870DTi, bundle, currentActivity, c0d9a2.LIZJ, null, 8, null);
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
                sb.append(aCListenerS44S0100000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.sha.AnchorV3ShareBtn$1", "com_bytedance_android_shopping_anchorv3_share_AnchorV3ShareBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
