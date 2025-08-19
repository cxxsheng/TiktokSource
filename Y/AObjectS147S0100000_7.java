package Y;

import X.AbstractC1066603zZ;
import X.C08O9;
import X.C0BCR;
import X.C0BPW;
import X.C0DBG;
import X.C0DBH;
import X.C0DBS;
import X.C0DCZ;
import X.C0DD2;
import X.C0DD5;
import X.C0DD9;
import X.C0DE8;
import X.C0DF6;
import X.C0DFG;
import X.C0DFS;
import X.C0DGI;
import X.C0DI4;
import X.C0DNN;
import X.C0DNR;
import X.C0DPI;
import X.C0DPY;
import X.C0DPZ;
import X.C0DQ0;
import X.C0DQ5;
import X.C0DQA;
import X.C0DSI;
import X.C0DU9;
import X.C0DX1;
import X.C0DYA;
import X.C0E4W;
import X.C0E5M;
import X.C1221770hn2;
import X.C1221780hn3;
import X.C1742606lJ;
import X.C20589215ah;
import X.C20591515b4;
import X.C20618115fM;
import X.C332270Cta;
import X.C333070Cus;
import X.C333640Cvn;
import X.C335400Cyd;
import X.C335740CzB;
import X.C337620D5h;
import X.C338620D9d;
import X.C339620DCz;
import X.C340180DFd;
import X.C341770DLg;
import X.C342660DOr;
import X.C342790DPe;
import X.C342820DPh;
import X.C342910DPq;
import X.C342960DPv;
import X.C343000DPz;
import X.C343080DQh;
import X.C343090DQi;
import X.C343140DQn;
import X.C343170DQq;
import X.C343690DSq;
import X.C344050DUa;
import X.C344770DWu;
import X.C347650DdI;
import X.C347680DdL;
import X.C348080Ddz;
import X.C348090De0;
import X.C348100De1;
import X.C348120De3;
import X.C348230DeE;
import X.C348240DeF;
import X.C348310DeM;
import X.C348420DeX;
import X.C348460Deb;
import X.C348470Dec;
import X.C348520Deh;
import X.C348580Den;
import X.C348670Dew;
import X.C348690Dey;
import X.C348700Dez;
import X.C348710Df0;
import X.C348720Df1;
import X.C348730Df2;
import X.C350610Di4;
import X.C357750Dta;
import X.C357840Dtj;
import X.C362400E2p;
import X.C362770E4a;
import X.C363000E4x;
import X.C596310NKg;
import X.C598120NRf;
import X.C600310NZq;
import X.InterfaceC338530D8u;
import X.InterfaceC341800DLj;
import X.ViewOnClickListenerC348500Def;
import X.ViewOnClickListenerC348510Deg;
import X.ViewOnClickListenerC600080NYt;
import X.ViewOnClickListenerC600600NaJ;
import X.ViewOnClickListenerC600610NaK;
import Y.ACallableS143S0200000_52;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.impl.sku.SkuFragment;
import com.bytedance.android.ec.common.impl.sku.SkuPanelFragment;
import com.bytedance.android.ec.common.impl.sku.SkuPanelOptimizeFragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuBannerStruct;
import com.bytedance.android.ec.common.impl.sku.model.SkuDiscountDescText;
import com.bytedance.android.ec.common.impl.sku.model.SkuDiscountInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem;
import com.bytedance.android.ec.common.impl.sku.model.SpecInfo;
import com.bytedance.android.ec.common.impl.sku.module.TradeModeModule;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.CarModelOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.CarModelPresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.HeaderOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter;
import com.bytedance.android.ec.common.impl.sku.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.common.impl.sku.view.SpecItemOptimizeGroupLayout;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.jedi.PullUpLoadMoreHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxAnimation;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.model.event.CartCountChangeEvent;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.ECCheckPayNotificationVO;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.anchorv3.GroupAvatarTimeStruct;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.TradeModeSelection;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.PurchaseButtonVO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.SkuSelectStruct;
import com.bytedance.android.shopping.anchorv3.matchpurchase.module.CombinationSkusModule;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.MatchPurchaseFragment;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.MatchPurchasePagerFragment;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.shopping.anchorv4.containers.PadLandscapeAnchorFragment;
import com.bytedance.android.shopping.anchorv4.containers.PadPortraitAnchorFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4RulePresenter;
import com.bytedance.android.shopping.api.ICommerceInteractiveListener;
import com.bytedance.android.shopping.commentfeed.model.CommentDetailParams;
import com.bytedance.android.shopping.commentfeed.model.CommentFragmentParams;
import com.bytedance.android.shopping.commentfeed.view.CommentDetailFragment;
import com.bytedance.android.shopping.commentfeed.view.CommentItemFragment;
import com.bytedance.android.shopping.commentfeed.widget.OverScrolledViewPager;
import com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager;
import com.bytedance.android.shopping.deepfeed.DeepFeedProductFragment;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductRecyclerview;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.fullproductinflow.view.combinationview.topview.TopView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.viewholder.ProductFeedDividerVH;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InflowCardBuyButton;
import com.bytedance.android.shopping.fullscreen.CommerceInteractiveHandler;
import com.bytedance.android.shopping.infeed.InFeedProductFragment;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.ui.InFeedProductAdapter;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityBar;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.ui.InFeedCardAdapter;
import com.bytedance.android.shopping.inflow.common.ui.vh.InFeedCardProductVH;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.inflow.product.MixedProductFeedFragment;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.ui.MixedProductFeedAdapter;
import com.bytedance.android.shopping.inflow.product.ui.vh.MixedProductCardVH;
import com.bytedance.android.shopping.inflow.promo.PromoListStyleProductFeedFragment;
import com.bytedance.android.shopping.inflow.promo.PromoProductFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeListStyleFeedFragment;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.order.PreviewPanelFragment;
import com.bytedance.android.shopping.slice.elements.liveplayer.SlcPdpLivePlayerView;
import com.bytedance.android.shopping.store.home.presenter.ECShopHeaderLivePresenter;
import com.bytedance.android.shopping.threed.repository.dto.BuyButtonComponent;
import com.bytedance.android.shopping.widget.buybutton.ShoppingPurchaseButton;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.innerflow.presenter.ECWindowInnerFlowToolbarPresenter;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class AObjectS147S0100000_7 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
            case 87:
                onChanged$87(this, obj);
                break;
            case 88:
                onChanged$88(this, obj);
                break;
            case 89:
                onChanged$89(this, obj);
                break;
            case 90:
                onChanged$90(this, obj);
                break;
            case 91:
                onChanged$91(this, obj);
                break;
            case 92:
                onChanged$92(this, obj);
                break;
            case 93:
                onChanged$93(this, obj);
                break;
            case 94:
                onChanged$94(this, obj);
                break;
            case 95:
                onChanged$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onChanged$96(this, obj);
                break;
            case 97:
                onChanged$97(this, obj);
                break;
            case 98:
                onChanged$98(this, obj);
                break;
            case 99:
                onChanged$99(this, obj);
                break;
            case 100:
                onChanged$100(this, obj);
                break;
            case 101:
                onChanged$101(this, obj);
                break;
            case 102:
                onChanged$102(this, obj);
                break;
            case 103:
                onChanged$103(this, obj);
                break;
            case 104:
                onChanged$104(this, obj);
                break;
            case 105:
                onChanged$105(this, obj);
                break;
            case 106:
                onChanged$106(this, obj);
                break;
            case 107:
                onChanged$107(this, obj);
                break;
            case 108:
                onChanged$108(this, obj);
                break;
            case 109:
                onChanged$109(this, obj);
                break;
            case 110:
                onChanged$110(this, obj);
                break;
            case 111:
                onChanged$111(this, obj);
                break;
            case 112:
                onChanged$112(this, obj);
                break;
            case 113:
                onChanged$113(this, obj);
                break;
            case 114:
                onChanged$114(this, obj);
                break;
            case 115:
                onChanged$115(this, obj);
                break;
            case 116:
                onChanged$116(this, obj);
                break;
            case 117:
                onChanged$117(this, obj);
                break;
            case 118:
                onChanged$118(this, obj);
                break;
            case 119:
                onChanged$119(this, obj);
                break;
            case 120:
                onChanged$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onChanged$121(this, obj);
                break;
            case 122:
                onChanged$122(this, obj);
                break;
            case 123:
                onChanged$123(this, obj);
                break;
            case 124:
                onChanged$124(this, obj);
                break;
            case 125:
                onChanged$125(this, obj);
                break;
            case 126:
                onChanged$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onChanged$127(this, obj);
                break;
            case 128:
                onChanged$128(this, obj);
                break;
            case 129:
                onChanged$129(this, obj);
                break;
            case 130:
                onChanged$130(this, obj);
                break;
            case 131:
                onChanged$131(this, obj);
                break;
            case 132:
                onChanged$132(this, obj);
                break;
            case 133:
                onChanged$133(this, obj);
                break;
            case 134:
                onChanged$134(this, obj);
                break;
            case 135:
                onChanged$135(this, obj);
                break;
            case 136:
                onChanged$136(this, obj);
                break;
            case 137:
                onChanged$137(this, obj);
                break;
            case 138:
                onChanged$138(this, obj);
                break;
            case 139:
                onChanged$139(this, obj);
                break;
            case 140:
                onChanged$140(this, obj);
                break;
            case 141:
                onChanged$141(this, obj);
                break;
            case 142:
                onChanged$142(this, obj);
                break;
            case 143:
                onChanged$143(this, obj);
                break;
            case 144:
                onChanged$144(this, obj);
                break;
            case 145:
                onChanged$145(this, obj);
                break;
            case 146:
                onChanged$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onChanged$147(this, obj);
                break;
            case 148:
                onChanged$148(this, obj);
                break;
            case 149:
                onChanged$149(this, obj);
                break;
            case 150:
                onChanged$150(this, obj);
                break;
            case 151:
                onChanged$151(this, obj);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:420:0x0aaa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$41(Y.AObjectS147S0100000_7 r70, java.lang.Object r71) {
        /*
            Method dump skipped, instructions count: 2742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$41(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0981  */
    /* JADX WARN: Type inference failed for: r31v1, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$24(Y.AObjectS147S0100000_7 r54, java.lang.Object r55) {
        /*
            Method dump skipped, instructions count: 2437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$24(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }

    public static final void onChanged$17(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ViewOnClickListenerC348510Deg) aObjectS147S0100000_7.l0).LLJL();
    }

    public static final void onChanged$19(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ViewOnClickListenerC348510Deg) aObjectS147S0100000_7.l0).LLJL();
    }

    public static final void onChanged$2(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((SkuFragment) aObjectS147S0100000_7.l0).hide();
    }

    public static final void onChanged$22(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ViewOnClickListenerC348510Deg) aObjectS147S0100000_7.l0).LLJL();
    }

    public static final void onChanged$23(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348700Dez) aObjectS147S0100000_7.l0).LLJLIL();
    }

    public static final void onChanged$25(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).LLLFZ();
    }

    public static final void onChanged$27(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348700Dez) aObjectS147S0100000_7.l0).LLJLIL();
    }

    public static final void onChanged$29(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).LLLFZ();
    }

    public static final void onChanged$35(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).LLLFZ();
    }

    public static final void onChanged$36(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((HeaderOptimizePresenter) aObjectS147S0100000_7.l0).LLJLILLLLZIIL();
    }

    public static final void onChanged$40(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348690Dey) aObjectS147S0100000_7.l0).LLJLIL();
    }

    public static final void onChanged$42(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348690Dey) aObjectS147S0100000_7.l0).LLJLIL();
    }

    public static final void onChanged$45(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348690Dey) aObjectS147S0100000_7.l0).LLJLILLLLZIIL();
    }

    public static final void onChanged$47(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFFI();
    }

    public static final void onChanged$48(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348690Dey) aObjectS147S0100000_7.l0).LLJLILLLLZIIL();
    }

    public static final void onChanged$49(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFFI();
    }

    public static final void onChanged$52(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFFI();
    }

    public static final void onChanged$55(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((HeaderPresenter) aObjectS147S0100000_7.l0).LLJZIJLIL();
    }

    public static final void onChanged$63(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348420DeX) aObjectS147S0100000_7.l0).LLJLIL();
    }

    public static final void onChanged$77(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348710Df0) aObjectS147S0100000_7.l0).LLJJL();
    }

    public static final void onChanged$78(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0).LLJL();
    }

    public static final void onChanged$9(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0).LLJL();
    }

    public AObjectS147S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$103(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        InflowGuessFeedResponse inflowGuessFeedResponse = (InflowGuessFeedResponse) obj;
        if (inflowGuessFeedResponse != null) {
            ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).xV().il1(inflowGuessFeedResponse);
        }
    }

    public static final void onChanged$108(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C0DD9) aObjectS147S0100000_7.l0);
        }
    }

    public static final void onChanged$109(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C0DD5) aObjectS147S0100000_7.l0);
        }
    }

    public static final void onChanged$136(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((SlcPdpLivePlayerView) aObjectS147S0100000_7.l0).c.setVisibility(0);
    }

    public static final void onChanged$149(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List list = (List) obj;
        C596310NKg c596310NKg = (C596310NKg) aObjectS147S0100000_7.l0;
        Intrinsics.checkNotNull(list);
        c596310NKg.setData(list);
    }

    public static final void onChanged$21(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).LLLI((ButtonTipComponent) obj);
    }

    public static final void onChanged$4(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Dialog dialog = ((SkuPanelFragment) aObjectS147S0100000_7.l0).getDialog();
        if (dialog != null) {
            dialog.hide();
        }
    }

    public static final void onChanged$6(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Dialog dialog = ((SkuPanelOptimizeFragment) aObjectS147S0100000_7.l0).getDialog();
        if (dialog != null) {
            dialog.hide();
        }
    }

    public static final void onChanged$68(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((CarModelOptimizePresenter) aObjectS147S0100000_7.l0).LLJJL((CarAdaptComponent) obj);
    }

    public static final void onChanged$72(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((CarModelPresenter) aObjectS147S0100000_7.l0).LLJJL((CarAdaptComponent) obj);
    }

    public static final void onChanged$76(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((HeaderPresenter) aObjectS147S0100000_7.l0).LLJLLL((String) ((Action) obj).peekContent());
    }

    public static final void onChanged$89(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MatchPurchaseFragment) aObjectS147S0100000_7.l0).dismissAllowingStateLoss();
        }
    }

    public static final void onChanged$91(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        PadPortraitAnchorFragment padPortraitAnchorFragment = (PadPortraitAnchorFragment) aObjectS147S0100000_7.l0;
        padPortraitAnchorFragment.closeByChangeOrientation = true;
        padPortraitAnchorFragment.dismissAllowingStateLoss();
    }

    public static final void onChanged$99(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        UIUtils.displayToast(((ProductFeedContentFragment) aObjectS147S0100000_7.l0).getContext(), (String) obj, 0);
    }

    public static final void onChanged$0(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        TopView topView = (TopView) aObjectS147S0100000_7.l0;
        ((Boolean) obj).booleanValue();
        topView.getClass();
        ((TopView) aObjectS147S0100000_7.l0).LIZ();
    }

    public static final void onChanged$1(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Action action = (Action) obj;
        if (action != null) {
            ((SkuFragment) aObjectS147S0100000_7.l0).hide();
            Function0 function0 = (Function0) action.peekContent();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void onChanged$102(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        InflowGuessFeedResponse inflowGuessFeedResponse = (InflowGuessFeedResponse) obj;
        if (inflowGuessFeedResponse != null) {
            ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).xV().gl1(inflowGuessFeedResponse, false);
        } else {
            ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).xV().hl1("Preload error");
        }
    }

    public static final void onChanged$113(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List list = (List) obj;
        if (list != null) {
            MixedProductFeedFragment mixedProductFeedFragment = (MixedProductFeedFragment) aObjectS147S0100000_7.l0;
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                MixedProductFeedAdapter mixedProductFeedAdapter = mixedProductFeedFragment.k;
                if (mixedProductFeedAdapter != null) {
                    DiffableAdapter.DefaultImpls.submitList(mixedProductFeedAdapter, arrayList);
                }
            }
        }
    }

    public static final void onChanged$116(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C343170DQq t2 = (C343170DQq) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C343090DQi c343090DQi = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).o;
        if (c343090DQi != null) {
            c343090DQi.j2(t2);
        }
        ECFrescoHelper.bindImage(((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).l, t2.LIZIZ());
    }

    public static final void onChanged$117(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List<FeedCard> t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C343090DQi c343090DQi = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).o;
        if (c343090DQi != null) {
            c343090DQi.k2(t2);
        }
    }

    public static final void onChanged$121(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C343170DQq config = (C343170DQq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        C343090DQi c343090DQi = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).p;
        if (c343090DQi != null) {
            c343090DQi.j2(config);
        }
        ECFrescoHelper.bindImage(((PromoProductFeedFragment) aObjectS147S0100000_7.l0).f7149m, config.LIZIZ());
    }

    public static final void onChanged$122(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List<FeedCard> feed = (List) obj;
        Intrinsics.checkNotNullParameter(feed, "feed");
        C343090DQi c343090DQi = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).p;
        if (c343090DQi != null) {
            c343090DQi.k2(feed);
        }
    }

    public static final void onChanged$131(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            SlcPdpLivePlayerView slcPdpLivePlayerView = (SlcPdpLivePlayerView) aObjectS147S0100000_7.l0;
            if (bool.booleanValue()) {
                slcPdpLivePlayerView.c.setVisibility(8);
            }
        }
    }

    public static final void onChanged$132(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            SlcPdpLivePlayerView slcPdpLivePlayerView = (SlcPdpLivePlayerView) aObjectS147S0100000_7.l0;
            if (bool.booleanValue()) {
                slcPdpLivePlayerView.c.setVisibility(0);
            }
        }
    }

    public static final void onChanged$133(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            SlcPdpLivePlayerView slcPdpLivePlayerView = (SlcPdpLivePlayerView) aObjectS147S0100000_7.l0;
            if (bool.booleanValue()) {
                slcPdpLivePlayerView.c.setVisibility(0);
            }
        }
    }

    public static final void onChanged$134(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            SlcPdpLivePlayerView slcPdpLivePlayerView = (SlcPdpLivePlayerView) aObjectS147S0100000_7.l0;
            if (bool.booleanValue()) {
                slcPdpLivePlayerView.c.setVisibility(0);
            }
        }
    }

    public static final void onChanged$135(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            SlcPdpLivePlayerView slcPdpLivePlayerView = (SlcPdpLivePlayerView) aObjectS147S0100000_7.l0;
            if (bool.booleanValue()) {
                slcPdpLivePlayerView.c.setVisibility(0);
            }
        }
    }

    public static final void onChanged$140(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        int i;
        View view = ((C0E4W) aObjectS147S0100000_7.l0).s;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveTipsContainer");
            view = null;
        }
        if (((C0E4W) aObjectS147S0100000_7.l0).T()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void onChanged$141(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        int i;
        View view = ((C0E4W) aObjectS147S0100000_7.l0).s;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveTipsContainer");
            view = null;
        }
        if (((C0E4W) aObjectS147S0100000_7.l0).T()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void onChanged$144(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Float f = (Float) obj;
        ViewOnClickListenerC600080NYt viewOnClickListenerC600080NYt = (ViewOnClickListenerC600080NYt) aObjectS147S0100000_7.l0;
        Intrinsics.checkNotNull(f);
        viewOnClickListenerC600080NYt.U0(f.floatValue());
    }

    public static final void onChanged$20(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SkuInstallmentItemInfo installmentInfo;
        SkuInfoVO skuInfoVO = (SkuInfoVO) obj;
        C348700Dez c348700Dez = (C348700Dez) aObjectS147S0100000_7.l0;
        if (skuInfoVO != null) {
            installmentInfo = skuInfoVO.getInstallmentInfo();
        } else {
            installmentInfo = null;
        }
        c348700Dez.LLJJL(installmentInfo, true);
    }

    public static final void onChanged$37(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SkuInstallmentItemInfo installmentInfo;
        SkuInfoVO skuInfoVO = (SkuInfoVO) obj;
        C348690Dey c348690Dey = (C348690Dey) aObjectS147S0100000_7.l0;
        if (skuInfoVO != null) {
            installmentInfo = skuInfoVO.getInstallmentInfo();
        } else {
            installmentInfo = null;
        }
        c348690Dey.LLJJL(installmentInfo, true);
    }

    public static final void onChanged$53(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SkuInstallmentItemInfo installmentInfo;
        SkuInfoVO skuInfoVO = (SkuInfoVO) obj;
        C347680DdL c347680DdL = (C347680DdL) aObjectS147S0100000_7.l0;
        if (skuInfoVO != null) {
            installmentInfo = skuInfoVO.getInstallmentInfo();
        } else {
            installmentInfo = null;
        }
        c347680DdL.LLJLIL(installmentInfo);
    }

    public static final void onChanged$61(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            SkuViewModel skuViewModel = ((ButtonPresenter) aObjectS147S0100000_7.l0).a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            skuViewModel.zl1();
        }
    }

    public static final void onChanged$67(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C348420DeX) aObjectS147S0100000_7.l0).LLJZ();
        ((C348420DeX) aObjectS147S0100000_7.l0).LLJZIJLIL();
        ((C348420DeX) aObjectS147S0100000_7.l0).LLJLLL();
    }

    public static final void onChanged$7(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Integer num = (Integer) obj;
        SkuPanelOptimizeFragment skuPanelOptimizeFragment = (SkuPanelOptimizeFragment) aObjectS147S0100000_7.l0;
        Intrinsics.checkNotNull(num);
        skuPanelOptimizeFragment.scrollToUncheckSpec(num.intValue());
    }

    public static final void onChanged$79(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        PagedList pagedList = (PagedList) obj;
        C20591515b4 c20591515b4 = ((C350610Di4) aObjectS147S0100000_7.l0).b;
        if (c20591515b4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerRecordsAdapter");
            c20591515b4 = null;
        }
        c20591515b4.LLLLLIL(pagedList);
    }

    public static final void onChanged$83(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List<SkuSelectStruct> list = (List) obj;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = ((C0DPZ) aObjectS147S0100000_7.l0).a;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        Intrinsics.checkNotNull(list);
        matchPurchaseGroupViewModel.bl1(list);
    }

    public static final void onChanged$86(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ((C342910DPq) aObjectS147S0100000_7.l0).getQuery().find(R.id.qky).text((String) obj);
    }

    public static final void onChanged$90(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        PadLandscapeAnchorFragment padLandscapeAnchorFragment = (PadLandscapeAnchorFragment) aObjectS147S0100000_7.l0;
        padLandscapeAnchorFragment.closeByChangeOrientation = true;
        IECPadSplitService splitService = padLandscapeAnchorFragment.getSplitService();
        if (splitService != null) {
            splitService.LIZIZ(((PadLandscapeAnchorFragment) aObjectS147S0100000_7.l0).getActivity(), null);
        }
    }

    public static final void onChanged$98(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Function0<Unit> function0;
        if (((Boolean) obj).booleanValue() && (function0 = ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).w) != null) {
            function0.invoke();
        }
    }

    public static final void onChanged$100(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        MutableLiveData<InflowGuessFeedResponse> mutableLiveData;
        MutableLiveData<InflowGuessFeedResponse> mutableLiveData2;
        ProductFeedContentFragment productFeedContentFragment = (ProductFeedContentFragment) aObjectS147S0100000_7.l0;
        C0DBH c0dbh = productFeedContentFragment.A;
        if (c0dbh != null && (mutableLiveData2 = c0dbh.LIZIZ) != null) {
            mutableLiveData2.observe(productFeedContentFragment, new AObjectS147S0100000_7(productFeedContentFragment, 102));
        }
        ProductFeedContentFragment productFeedContentFragment2 = (ProductFeedContentFragment) aObjectS147S0100000_7.l0;
        C0DBH c0dbh2 = productFeedContentFragment2.A;
        if (c0dbh2 != null && (mutableLiveData = c0dbh2.LIZJ) != null) {
            mutableLiveData.observe(productFeedContentFragment2, new AObjectS147S0100000_7(productFeedContentFragment2, 103));
        }
    }

    public static final void onChanged$101(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        AnchorV3Param anchorV3Param = (AnchorV3Param) obj;
        Context contextRequireContext = ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNull(anchorV3Param);
        C0DFG.LIZ(contextRequireContext, C338620D9d.LIZ(anchorV3Param, BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) aObjectS147S0100000_7.l0))));
    }

    public static final void onChanged$110(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        PromotionProductStruct product;
        ProductCardAbilityBar productCardAbilityBar;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) obj;
        FeedCardProduct feedCardProduct = ((CommerceInteractiveHandler) aObjectS147S0100000_7.l0).g;
        if (feedCardProduct != null) {
            product = feedCardProduct.getProduct();
        } else {
            product = null;
        }
        if (Intrinsics.areEqual(promotionProductStruct, product) && (productCardAbilityBar = ((CommerceInteractiveHandler) aObjectS147S0100000_7.l0).c) != null) {
            Intrinsics.checkNotNull(promotionProductStruct);
            productCardAbilityBar.LIZ(promotionProductStruct, false, Contants$InflowType.MIXED_INFLOW_PRODUCT);
        }
    }

    public static final void onChanged$111(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ICommerceInteractiveListener iCommerceInteractiveListener;
        Pair pair = (Pair) obj;
        if (Intrinsics.areEqual(pair.getFirst(), ((CommerceInteractiveHandler) aObjectS147S0100000_7.l0).g) && (iCommerceInteractiveListener = ((CommerceInteractiveHandler) aObjectS147S0100000_7.l0).f) != null) {
            iCommerceInteractiveListener.onAddCartSuccess(((Number) pair.getSecond()).intValue());
        }
    }

    public static final void onChanged$112(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        LoadStatus loadStatus = (LoadStatus) obj;
        if (loadStatus != null) {
            InFeedProductFragment inFeedProductFragment = (InFeedProductFragment) aObjectS147S0100000_7.l0;
            int i = C343140DQn.LIZ[loadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    InFeedProductAdapter inFeedProductAdapter = inFeedProductFragment.l;
                    if (inFeedProductAdapter != null) {
                        inFeedProductAdapter.resetLoadMoreState();
                        return;
                    }
                    return;
                }
                InFeedProductAdapter inFeedProductAdapter2 = inFeedProductFragment.l;
                if (inFeedProductAdapter2 == null) {
                    return;
                }
                inFeedProductAdapter2.LLLLLILLIL();
                return;
            }
            InFeedProductAdapter inFeedProductAdapter3 = inFeedProductFragment.l;
            if (inFeedProductAdapter3 == null) {
                return;
            }
            inFeedProductAdapter3.showLoadMoreLoading();
        }
    }

    public static final void onChanged$114(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        LoadStatus loadStatus = (LoadStatus) obj;
        if (loadStatus != null) {
            MixedProductFeedFragment mixedProductFeedFragment = (MixedProductFeedFragment) aObjectS147S0100000_7.l0;
            int i = C0DNN.LIZ[loadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    MixedProductFeedAdapter mixedProductFeedAdapter = mixedProductFeedFragment.k;
                    if (mixedProductFeedAdapter != null) {
                        mixedProductFeedAdapter.resetLoadMoreState();
                        return;
                    }
                    return;
                }
                MixedProductFeedAdapter mixedProductFeedAdapter2 = mixedProductFeedFragment.k;
                if (mixedProductFeedAdapter2 == null) {
                    return;
                }
                mixedProductFeedAdapter2.LLLLLILLIL();
                return;
            }
            MixedProductFeedAdapter mixedProductFeedAdapter3 = mixedProductFeedFragment.k;
            if (mixedProductFeedAdapter3 == null) {
                return;
            }
            mixedProductFeedAdapter3.showLoadMoreLoading();
        }
    }

    public static final void onChanged$115(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        MixedProductCardVH mixedProductCardVH;
        MixedFeedCard mixedFeedCard = (MixedFeedCard) obj;
        if (mixedFeedCard != null) {
            MixedProductFeedFragment mixedProductFeedFragment = (MixedProductFeedFragment) aObjectS147S0100000_7.l0;
            Integer numCl1 = mixedProductFeedFragment.uV().cl1(mixedFeedCard);
            if (numCl1 != null) {
                int iIntValue = numCl1.intValue();
                RecyclerView recyclerView = mixedProductFeedFragment.h;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof MixedProductCardVH) && (mixedProductCardVH = (MixedProductCardVH) viewHolderFindViewHolderForAdapterPosition) != null && Intrinsics.areEqual(mixedFeedCard, mixedProductCardVH.d)) {
                    mixedProductCardVH.onBind(mixedFeedCard);
                }
            }
        }
    }

    public static final void onChanged$118(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        FeedCard card = (FeedCard) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        Integer numZk1 = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).vV().Zk1(card);
        if (numZk1 != null) {
            int iIntValue = numZk1.intValue();
            C343090DQi c343090DQi = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).o;
            if (c343090DQi != null) {
                c343090DQi.h2(card, iIntValue);
            }
        }
    }

    public static final void onChanged$119(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!t2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(t2);
            C0DQ5 c0dq5 = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).q;
            if (c0dq5 != null) {
                DiffableAdapter.DefaultImpls.submitList(c0dq5, arrayList);
            }
        }
    }

    public static final void onChanged$12(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Long l = (Long) obj;
        if (l != null) {
            l.longValue();
            SkuViewModel skuViewModel = ((C348460Deb) aObjectS147S0100000_7.l0).a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            SkuRestoreState skuRestoreState = skuViewModel.p1;
            if (skuRestoreState != null) {
                skuRestoreState.setProductCount(l.longValue());
            }
        }
    }

    public static final void onChanged$120(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        LoadStatus t2 = (LoadStatus) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        int i = C343080DQh.LIZ[t2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                C0DQ5 c0dq5 = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).q;
                if (c0dq5 != null) {
                    c0dq5.resetLoadMoreState();
                    return;
                }
                return;
            }
            C0DQ5 c0dq52 = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).q;
            if (c0dq52 == null) {
                return;
            }
            c0dq52.LLLLLILLIL();
            return;
        }
        C0DQ5 c0dq53 = ((PromoListStyleProductFeedFragment) aObjectS147S0100000_7.l0).q;
        if (c0dq53 == null) {
            return;
        }
        c0dq53.showLoadMoreLoading();
    }

    public static final void onChanged$123(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        FeedCard card = (FeedCard) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        Integer numZk1 = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).vV().Zk1(card);
        if (numZk1 != null) {
            int iIntValue = numZk1.intValue();
            C343090DQi c343090DQi = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).p;
            if (c343090DQi != null) {
                c343090DQi.h2(card, iIntValue);
            }
        }
    }

    public static final void onChanged$124(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List listEmptyList;
        List feed = (List) obj;
        Intrinsics.checkNotNullParameter(feed, "feed");
        if (!feed.isEmpty()) {
            InFeedCardAdapter inFeedCardAdapter = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).s;
            if (inFeedCardAdapter == null || (listEmptyList = DiffableAdapter.DefaultImpls.getCurrentList(inFeedCardAdapter)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C0DNR.LIZ(listEmptyList, feed);
            InFeedCardAdapter inFeedCardAdapter2 = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).s;
            if (inFeedCardAdapter2 != null) {
                DiffableAdapter.DefaultImpls.submitList(inFeedCardAdapter2, feed);
            }
        }
    }

    public static final void onChanged$125(AObjectS147S0100000_7 aObjectS147S0100000_7, Object loadStatus) {
        InFeedCardAdapter inFeedCardAdapter;
        InFeedCardAdapter inFeedCardAdapter2;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (loadStatus != LoadStatus.LOADING && (inFeedCardAdapter2 = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).s) != null) {
            inFeedCardAdapter2.resetLoadMoreState();
        }
        if (loadStatus == LoadStatus.FINISH_NO_MORE && (inFeedCardAdapter = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).s) != null) {
            inFeedCardAdapter.LLLLLILLIL();
        }
    }

    public static final void onChanged$126(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        InFeedCardProductVH inFeedCardProductVH;
        FeedCard card = (FeedCard) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        Integer numBl1 = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).uV().bl1(card);
        if (numBl1 != null) {
            int iIntValue = numBl1.intValue();
            RecyclerView recyclerView = ((PromoProductFeedFragment) aObjectS147S0100000_7.l0).h;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue + 1);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof InFeedCardProductVH) && (inFeedCardProductVH = (InFeedCardProductVH) viewHolderFindViewHolderForAdapterPosition) != null && Intrinsics.areEqual(card, inFeedCardProductVH.e)) {
                inFeedCardProductVH.onBind(card);
            }
        }
    }

    public static final void onChanged$127(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!t2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(t2);
            C0DQ5 c0dq5 = ((ThemeListStyleFeedFragment) aObjectS147S0100000_7.l0).l;
            if (c0dq5 != null) {
                DiffableAdapter.DefaultImpls.submitList(c0dq5, arrayList);
            }
        }
    }

    public static final void onChanged$128(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        LoadStatus t2 = (LoadStatus) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        int i = C0DQA.LIZ[t2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                C0DQ5 c0dq5 = ((ThemeListStyleFeedFragment) aObjectS147S0100000_7.l0).l;
                if (c0dq5 != null) {
                    c0dq5.resetLoadMoreState();
                    return;
                }
                return;
            }
            C0DQ5 c0dq52 = ((ThemeListStyleFeedFragment) aObjectS147S0100000_7.l0).l;
            if (c0dq52 == null) {
                return;
            }
            c0dq52.LLLLLILLIL();
            return;
        }
        C0DQ5 c0dq53 = ((ThemeListStyleFeedFragment) aObjectS147S0100000_7.l0).l;
        if (c0dq53 == null) {
            return;
        }
        c0dq53.showLoadMoreLoading();
    }

    public static final void onChanged$129(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C0DYA c0dya;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                C0DYA c0dya2 = ((PreviewPanelFragment) aObjectS147S0100000_7.l0).jsBridgeCallBack;
                if (c0dya2 != null) {
                    c0dya2.LIZIZ();
                }
                ((PreviewPanelFragment) aObjectS147S0100000_7.l0).dismiss();
                return;
            }
            if (num.intValue() != 2 || (c0dya = ((PreviewPanelFragment) aObjectS147S0100000_7.l0).jsBridgeCallBack) == null) {
                return;
            }
            c0dya.onFailed();
        }
    }

    public static final void onChanged$138(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C598120NRf c598120NRf;
        C598120NRf c598120NRf2 = (C598120NRf) obj;
        if (c598120NRf2.LJFF() || ((c598120NRf = c598120NRf2.LIZ) != null && c598120NRf.LJFF())) {
            ECViewFlipper eCViewFlipper = ((ViewOnClickListenerC600080NYt) aObjectS147S0100000_7.l0).u;
            if (eCViewFlipper != null) {
                eCViewFlipper.stopFlipping();
                return;
            }
            return;
        }
        ECViewFlipper eCViewFlipper2 = ((ViewOnClickListenerC600080NYt) aObjectS147S0100000_7.l0).u;
        if (eCViewFlipper2 == null) {
            return;
        }
        eCViewFlipper2.startFlipping();
    }

    public static final void onChanged$142(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        GradientDrawable gradientDrawable;
        C0E4W c0e4w = (C0E4W) aObjectS147S0100000_7.l0;
        View view = c0e4w.r;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoGroupArea");
            view = null;
        }
        Drawable background = view.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            float fR0 = (1.0f - c0e4w.r0(0.5f)) * c0e4w.f1529t;
            gradientDrawable.setCornerRadii(C363000E4x.LIZIZ(fR0, fR0, 0.0f, 0.0f));
        }
    }

    public static final void onChanged$147(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C333070Cus.LIZLLL(((C362770E4a) aObjectS147S0100000_7.l0).getView(), 0, 0, 0, 0);
        } else {
            C333070Cus.LIZLLL(((C362770E4a) aObjectS147S0100000_7.l0).getView(), 0, ExtensionsKt.LIZ(8), 0, 0);
        }
    }

    public static final void onChanged$148(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue() & ViewCompat.MEASURED_SIZE_MASK;
        View view = (View) aObjectS147S0100000_7.l0;
        view.setVisibility(0);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{num.intValue(), iIntValue});
        int i = C363000E4x.LIZ;
        view.setBackground(gradientDrawable);
    }

    public static final void onChanged$150(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C357750Dta c357750Dta = (C357750Dta) obj;
        if (c357750Dta != null) {
            ECWindowInnerFlowToolbarPresenter eCWindowInnerFlowToolbarPresenter = (ECWindowInnerFlowToolbarPresenter) aObjectS147S0100000_7.l0;
            eCWindowInnerFlowToolbarPresenter.d = c357750Dta;
            if (((AbstractC1066603zZ) eCWindowInnerFlowToolbarPresenter.b.getValue()).b != null) {
                EventBusWrapper.post(new CartCountChangeEvent(c357750Dta.LIZIZ));
            } else {
                ((AbstractC1066603zZ) eCWindowInnerFlowToolbarPresenter.b.getValue()).LIZJ(c357750Dta.LIZIZ);
            }
        }
    }

    public static final void onChanged$26(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        TextView textView = (TextView) ((ViewOnClickListenerC348510Deg) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_a_res_0x7f0abe3e).view();
        if (C348120De3.LIZ(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }

    public static final void onChanged$28(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((C348310DeM) obj).LIZ == LoadingStatus.SUCCESS) {
            SkuViewModel skuViewModel = ((C348080Ddz) aObjectS147S0100000_7.l0).a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            C348580Den.LIZLLL(skuViewModel, ((C348080Ddz) aObjectS147S0100000_7.l0).getQContext());
        }
    }

    public static final void onChanged$3(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Action action = (Action) obj;
        if (action != null) {
            if (((SkuPanelFragment) aObjectS147S0100000_7.l0).getFragmentManager() != null) {
                ((SkuPanelFragment) aObjectS147S0100000_7.l0).dismissAllowingStateLoss();
            }
            Function0 function0 = (Function0) action.peekContent();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void onChanged$30(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C348700Dez c348700Dez = (C348700Dez) aObjectS147S0100000_7.l0;
        LinearLayout linearLayout = c348700Dez.b;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            LinearLayout linearLayout2 = c348700Dez.b;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout2 = null;
            }
            View childAt = linearLayout2.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C348670Dew) {
                C348670Dew c348670Dew = (C348670Dew) childAt;
                c348670Dew.setSelectedStatus(c348670Dew.getSelectedStatus());
            }
        }
    }

    public static final void onChanged$31(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SkuViewModel skuViewModel = ((C348080Ddz) aObjectS147S0100000_7.l0).a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        if (C348100De1.LIZ(skuViewModel)) {
            SkuViewModel skuViewModel3 = ((C348080Ddz) aObjectS147S0100000_7.l0).a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel3;
            }
            skuViewModel2.P0.observe(ECQuickUtilKt.lifecycleOwnerSafe(((C348080Ddz) aObjectS147S0100000_7.l0).getQContext()), new AObjectS147S0100000_7((C348080Ddz) aObjectS147S0100000_7.l0, 28));
        }
    }

    public static final void onChanged$33(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        if (System.currentTimeMillis() - ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).j > 500) {
            if (str == null || str.length() == 0) {
                SkuViewModel skuViewModel = ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).a;
                if (skuViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel = null;
                }
                skuViewModel.zl1();
                ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).j = System.currentTimeMillis();
            }
        }
    }

    public static final void onChanged$43(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                Lazy<ActivityCountDownTimer> lazy = ActivityCountDownTimer.LIZJ;
                C344050DUa.LIZ().LIZIZ();
                SkuViewModel skuViewModel = ((ButtonPresenter) aObjectS147S0100000_7.l0).a;
                if (skuViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel = null;
                }
                ISkuLiveService iSkuLiveService = skuViewModel.c;
                if (iSkuLiveService != null) {
                    iSkuLiveService.unRegisterTickListener(((ButtonPresenter) aObjectS147S0100000_7.l0).LLJLLL());
                }
            }
        }
    }

    public static final void onChanged$46(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((C348310DeM) obj).LIZ == LoadingStatus.SUCCESS) {
            SkuViewModel skuViewModel = ((C348090De0) aObjectS147S0100000_7.l0).a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            C348580Den.LIZLLL(skuViewModel, ((C348090De0) aObjectS147S0100000_7.l0).getQContext());
        }
    }

    public static final void onChanged$5(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Action action = (Action) obj;
        if (action != null) {
            if (((SkuPanelOptimizeFragment) aObjectS147S0100000_7.l0).getFragmentManager() != null) {
                ((SkuPanelOptimizeFragment) aObjectS147S0100000_7.l0).dismissAllowingStateLoss();
            }
            Function0 function0 = (Function0) action.peekContent();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void onChanged$51(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ProductSelectPoiInfo productSelectPoiInfo = (ProductSelectPoiInfo) obj;
        SkuViewModel skuViewModel = ((C347680DdL) aObjectS147S0100000_7.l0).a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuViewModel.hl1(skuViewModel, "change_offline_store", new Pair[]{TuplesKt.to("entrance_location", "sku")}, null, null, null, 28);
        ((C347680DdL) aObjectS147S0100000_7.l0).LLJJL(productSelectPoiInfo);
    }

    public static final void onChanged$54(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ButtonPresenter buttonPresenter = (ButtonPresenter) aObjectS147S0100000_7.l0;
        SkuViewModel skuViewModel = buttonPresenter.a;
        List<SkuBottomButtons> defaultButtons = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null) {
            defaultButtons = value.getDefaultButtons();
        }
        buttonPresenter.LLJZ(defaultButtons);
        ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFFI();
    }

    public static final void onChanged$59(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Long l = (Long) obj;
        if (l != null) {
            l.longValue();
            SkuViewModel skuViewModel = ((C348420DeX) aObjectS147S0100000_7.l0).a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            SkuRestoreState skuRestoreState = skuViewModel.p1;
            if (skuRestoreState != null) {
                skuRestoreState.setProductCount(l.longValue());
            }
        }
    }

    public static final void onChanged$60(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ProductSelectPoiInfo productSelectPoiInfo = (ProductSelectPoiInfo) obj;
        SkuViewModel skuViewModel = ((C347650DdI) aObjectS147S0100000_7.l0).a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuViewModel.hl1(skuViewModel, "change_offline_store", new Pair[]{TuplesKt.to("entrance_location", "sku")}, null, null, null, 28);
        ((C347650DdI) aObjectS147S0100000_7.l0).LLJJL(productSelectPoiInfo);
    }

    public static final void onChanged$65(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = ((C348420DeX) aObjectS147S0100000_7.l0).c;
        if (specItemOptimizeGroupLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            specItemOptimizeGroupLayout = null;
        }
        Iterator it = ((ArrayList) specItemOptimizeGroupLayout.e).iterator();
        while (it.hasNext()) {
            C348520Deh c348520Deh = (C348520Deh) it.next();
            C348730Df2 c348730Df2 = c348520Deh.f;
            if (c348730Df2 != null) {
                c348520Deh.LIZJ(c348730Df2.LIZ);
            }
        }
    }

    public static final void onChanged$70(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SkuViewModel skuViewModel = ((C348420DeX) aObjectS147S0100000_7.l0).a;
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = null;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            QLiveData<Integer> qLiveData = skuViewModel.i;
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout2 = ((C348420DeX) aObjectS147S0100000_7.l0).c;
            if (specItemOptimizeGroupLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            } else {
                specItemOptimizeGroupLayout = specItemOptimizeGroupLayout2;
            }
            qLiveData.setValue(Integer.valueOf(specItemOptimizeGroupLayout.getUncheckSpecOffset()));
        }
    }

    public static final void onChanged$73(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Integer num = (Integer) obj;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = ((C348420DeX) aObjectS147S0100000_7.l0).c;
        if (specItemOptimizeGroupLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            specItemOptimizeGroupLayout = null;
        }
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        C348520Deh c348520Deh = (C348520Deh) CollectionsKt___CollectionsKt.firstOrNull((List) specItemOptimizeGroupLayout.e);
        if (c348520Deh != null) {
            c348520Deh.LIZIZ(iIntValue);
        }
    }

    public static final void onChanged$82(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        final FragmentActivity fragmentActivity;
        VerticalViewPager verticalViewPager;
        Integer num = (Integer) obj;
        if (num != null) {
            C342960DPv c342960DPv = (C342960DPv) aObjectS147S0100000_7.l0;
            final int iIntValue = num.intValue();
            c342960DPv.getClass();
            C332270Cta c332270Cta = C332270Cta.LIZ;
            Context context = c342960DPv.getQContext().context();
            c332270Cta.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (verticalViewPager = c342960DPv.b) != null) {
                final MatchPurchaseParams matchPurchaseParams = c342960DPv.c;
                verticalViewPager.setAdapter(new FragmentPagerAdapter(fragmentActivity, iIntValue, matchPurchaseParams) { // from class: X.0DPd
                    public final int a;
                    public final MatchPurchaseParams b;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return this.a;
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i) {
                        MatchPurchaseParams matchPurchaseParamsCopy;
                        Bundle arguments;
                        MatchPurchaseParams matchPurchaseParams2 = this.b;
                        if (matchPurchaseParams2 != null) {
                            matchPurchaseParamsCopy = matchPurchaseParams2.copy(matchPurchaseParams2.productId, matchPurchaseParams2.promotionId, matchPurchaseParams2.combinationIds, matchPurchaseParams2.tag, i, matchPurchaseParams2.enterFrom, matchPurchaseParams2.sourcePage, matchPurchaseParams2.kolId, matchPurchaseParams2.metaParam, matchPurchaseParams2.requestAdditions, matchPurchaseParams2.entranceInfo, matchPurchaseParams2.cpsTrack, matchPurchaseParams2.marketingChannel, matchPurchaseParams2.newSourceType, matchPurchaseParams2.heightPercent, matchPurchaseParams2.isPicMatching, matchPurchaseParams2.isFullScreen, matchPurchaseParams2.sourceBtmToken, matchPurchaseParams2.combinationPromotionList);
                        } else {
                            matchPurchaseParamsCopy = null;
                        }
                        MatchPurchasePagerFragment matchPurchasePagerFragment = new MatchPurchasePagerFragment();
                        if (matchPurchasePagerFragment.getArguments() == null) {
                            arguments = new Bundle();
                        } else {
                            arguments = matchPurchasePagerFragment.getArguments();
                        }
                        matchPurchasePagerFragment.setArguments(arguments);
                        Bundle arguments2 = matchPurchasePagerFragment.getArguments();
                        if (arguments2 != null) {
                            arguments2.putSerializable("match_purchase_param", matchPurchaseParamsCopy);
                        }
                        return matchPurchasePagerFragment;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragmentActivity.getSupportFragmentManager());
                        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
                        this.a = iIntValue;
                        this.b = matchPurchaseParams;
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$84(Y.AObjectS147S0100000_7 r3, java.lang.Object r4) {
        /*
            X.0CUt r4 = (X.C318760CUt) r4
            if (r4 == 0) goto L24
            java.lang.String r2 = r4.LIZ
            if (r2 == 0) goto L25
            int r0 = r2.length()
            if (r0 == 0) goto L25
            r0 = 0
        Lf:
            r1 = 2131409977(0x7f0abc39, float:1.8441077E38)
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.l0
            X.0DPZ r0 = (X.C0DPZ) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            r0.gone()
            return
        L24:
            r2 = 0
        L25:
            r0 = 1
            goto Lf
        L27:
            java.lang.Object r0 = r3.l0
            X.0DPZ r0 = (X.C0DPZ) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            r0.visible()
            r0.text(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$84(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }

    public static final void onChanged$88(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool = (Boolean) obj;
        MatchPurchaseHelper.LIZ.getClass();
        if (MatchPurchaseHelper.LIZ()) {
            CompoundButton compoundButton = (CompoundButton) ((C0DPY) aObjectS147S0100000_7.l0).getQuery().find(R.id.c9n).view();
            Intrinsics.checkNotNull(bool);
            compoundButton.setChecked(bool.booleanValue());
        }
    }

    public static final void onChanged$95(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        List list = (List) obj;
        if (list != null) {
            DeepFeedProductFragment deepFeedProductFragment = (DeepFeedProductFragment) aObjectS147S0100000_7.l0;
            if (!list.isEmpty()) {
                FrameLayout frameLayout = deepFeedProductFragment.j;
                if (frameLayout != null && frameLayout.getVisibility() == 0) {
                    frameLayout.setVisibility(8);
                    DeepFeedProductRecyclerview deepFeedProductRecyclerview = deepFeedProductFragment.f;
                    if (deepFeedProductRecyclerview != null) {
                        deepFeedProductRecyclerview.setVisibility(0);
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                C20618115fM c20618115fM = deepFeedProductFragment.h;
                if (c20618115fM != null) {
                    DiffableAdapter.DefaultImpls.submitList(c20618115fM, arrayList, new ALambdaS532S0200000_7((List) arrayList, (List<InFeedProductV2>) deepFeedProductFragment, (DeepFeedProductFragment) 97));
                }
            }
        }
    }

    public static final void onChanged$97(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).getContext();
            if (context != null) {
                C1742606lJ.LIZIZ(context, R.string.__res_0x7f1127dd);
            }
            Function1<? super Integer, Unit> function1 = ((ProductFeedContentFragment) aObjectS147S0100000_7.l0).x;
            if (function1 != null) {
                function1.invoke(3);
            }
        }
    }

    public static final void onChanged$105(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Boolean bool;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        InflowCardBuyButton inflowCardBuyButton;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        C0DCZ c0dcz = (C0DCZ) obj;
        InflowFeedBottomBarView inflowFeedBottomBarView = (InflowFeedBottomBarView) aObjectS147S0100000_7.l0;
        String str = c0dcz.LIZIZ;
        C0DE8 c0de8 = inflowFeedBottomBarView.b;
        String productId = null;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        }
        if (Intrinsics.areEqual(str, productId) && (bool = c0dcz.LIZ) != null) {
            bool.booleanValue();
            C0DE8 c0de82 = inflowFeedBottomBarView.b;
            if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                View childAt = inflowFeedBottomBarView.g.getChildAt(0);
                if ((childAt instanceof InflowCardBuyButton) && (inflowCardBuyButton = (InflowCardBuyButton) childAt) != null) {
                    inflowCardBuyButton.bind(promotionInfo);
                }
            }
        }
    }

    public static final void onChanged$106(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            View view = ((ProductFeedDividerVH) aObjectS147S0100000_7.l0).itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.ProductFeedDividerView");
            final C0DF6 c0df6 = (C0DF6) view;
            if (c0df6.getAdapter().y != 0) {
                ECSPService eCSPService = ECSPService.INSTANCE;
                if (!eCSPService.getBoolean("has_show_list_switch_toast", false) && !c0df6.e) {
                    c0df6.LIZ(R.id.znx).setVisibility(0);
                    TimonTransmit.android_view_View_postDelayed(c0df6, new Runnable() { // from class: X.0DFn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c0df6.LIZ(R.id.znx).setVisibility(8);
                        }
                    }, 5000L);
                    c0df6.e = true;
                    eCSPService.setBoolean("has_show_list_switch_toast", true);
                }
            }
        }
    }

    public static final void onChanged$11(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        View view = ((ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_a_res_0x7f0abe3e).view();
        ViewOnClickListenerC348500Def viewOnClickListenerC348500Def = (ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0;
        TextView textView = (TextView) view;
        if (C348120De3.LIZ(str)) {
            textView.setVisibility(0);
            textView.setText(str);
            if (viewOnClickListenerC348500Def.getQuery().find(R.id._2_6_res_0x7f0abe36).view().getVisibility() == 0) {
                viewOnClickListenerC348500Def.getQuery().find(R.id._2_r_res_0x7f0abe27).view().setVisibility(0);
                return;
            }
            return;
        }
        textView.setVisibility(8);
        viewOnClickListenerC348500Def.getQuery().find(R.id._2_r_res_0x7f0abe27).view().setVisibility(8);
    }

    public static final void onChanged$13(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        View view = ((ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_6_res_0x7f0abe36).view();
        ViewOnClickListenerC348500Def viewOnClickListenerC348500Def = (ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0;
        TextView textView = (TextView) view;
        if (C348120De3.LIZ(str)) {
            textView.setVisibility(0);
            textView.setText(str);
            if (viewOnClickListenerC348500Def.getQuery().find(R.id._2_a_res_0x7f0abe3e).view().getVisibility() == 0) {
                viewOnClickListenerC348500Def.getQuery().find(R.id._2_r_res_0x7f0abe27).view().setVisibility(0);
                return;
            }
            return;
        }
        textView.setVisibility(8);
        viewOnClickListenerC348500Def.getQuery().find(R.id._2_r_res_0x7f0abe27).view().setVisibility(8);
    }

    public static final void onChanged$130(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String strLIZJ;
        String strLIZIZ;
        String strLIZJ2;
        C20589215ah c20589215ah = (C20589215ah) obj;
        String strLIZIZ2 = null;
        if (c20589215ah != null) {
            strLIZJ = c20589215ah.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (C337620D5h.LIZJ(strLIZJ)) {
            View view = ((PreviewPanelFragment) aObjectS147S0100000_7.l0).commentFirstLineContainer;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = ((PreviewPanelFragment) aObjectS147S0100000_7.l0).videoTitle;
            if (textView != null) {
                if (c20589215ah != null) {
                    strLIZJ2 = c20589215ah.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                textView.setText(strLIZJ2);
            }
        }
        if (c20589215ah != null && (strLIZIZ = c20589215ah.LIZIZ()) != null && strLIZIZ.length() != 0) {
            TextView textView2 = ((PreviewPanelFragment) aObjectS147S0100000_7.l0).videoContent;
            if (textView2 != null) {
                if (c20589215ah != null) {
                    strLIZIZ2 = c20589215ah.LIZIZ();
                }
                textView2.setText(strLIZIZ2);
                return;
            }
            return;
        }
        TextView textView3 = ((PreviewPanelFragment) aObjectS147S0100000_7.l0).videoContent;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    public static final void onChanged$139(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C333070Cus.LIZ(((C600310NZq) aObjectS147S0100000_7.l0).getQuery().find(R.id.g88).view(), C357840Dtj.LIZIZ(58));
            C333070Cus.LIZ(((C600310NZq) aObjectS147S0100000_7.l0).getQuery().find(R.id.g87).view(), C357840Dtj.LIZIZ(122));
        }
    }

    public static final void onChanged$143(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Float f = (Float) obj;
        if (Intrinsics.areEqual(((C0E4W) aObjectS147S0100000_7.l0).d0().n.getValue(), Boolean.TRUE)) {
            ((C0E4W) aObjectS147S0100000_7.l0).getView().setAlpha(1.0f);
            return;
        }
        float fCoerceAtLeast = 0.0f;
        if (f.floatValue() < 0.7f) {
            fCoerceAtLeast = 1.0f - RangesKt___RangesKt.coerceAtLeast(f.floatValue() / 0.7f, 0.0f);
        }
        ((C0E4W) aObjectS147S0100000_7.l0).getView().setAlpha(fCoerceAtLeast);
    }

    public static final void onChanged$145(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Float f = (Float) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("切tab时表现");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upglideFactor:");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(f);
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(1 - f.floatValue(), 0.0f), 1.0f);
        ((ViewOnClickListenerC600600NaJ) aObjectS147S0100000_7.l0).getQuery().find(R.id.g39).view().setAlpha(fCoerceAtMost);
        ((ViewOnClickListenerC600600NaJ) aObjectS147S0100000_7.l0).getQuery().find(R.id.g4h).view().setAlpha(fCoerceAtMost);
    }

    public static final void onChanged$146(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Float f = (Float) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("切tab时表现");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upglideFactor:");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(f);
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(1 - f.floatValue(), 0.0f), 1.0f);
        ((ViewOnClickListenerC600610NaK) aObjectS147S0100000_7.l0).getQuery().find(R.id.g30).view().setAlpha(fCoerceAtMost);
        ((ViewOnClickListenerC600610NaK) aObjectS147S0100000_7.l0).getQuery().find(R.id.g39).view().setAlpha(fCoerceAtMost);
        ((ViewOnClickListenerC600610NaK) aObjectS147S0100000_7.l0).getQuery().find(R.id.g4g).view().setAlpha(fCoerceAtMost);
    }

    public static final void onChanged$15(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C348460Deb c348460Deb = (C348460Deb) aObjectS147S0100000_7.l0;
        SkuViewModel skuViewModel = c348460Deb.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuRestoreState skuRestoreState = skuViewModel.p1;
        if (skuRestoreState != null) {
            C348470Dec c348470Dec = c348460Deb.c;
            if (c348470Dec == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                c348470Dec = null;
            }
            String[] checkedIdArray = c348470Dec.getCheckedIdArray();
            SkuViewModel skuViewModel3 = c348460Deb.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            Long lValueOf = Long.valueOf(skuViewModel3.il1());
            SkuViewModel skuViewModel4 = c348460Deb.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel4;
            }
            skuRestoreState.saveSelectedSpec(checkedIdArray, lValueOf, skuViewModel2.A, null, null, null, 1);
        }
    }

    public static final void onChanged$32(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ButtonOptimizePresenter buttonOptimizePresenter = (ButtonOptimizePresenter) aObjectS147S0100000_7.l0;
        SkuViewModel skuViewModel = buttonOptimizePresenter.a;
        List<SkuBottomButtons> defaultButtons = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        Integer value = skuViewModel.f5291X.getValue();
        if (value != null && value.intValue() > 0) {
            SkuViewModel skuViewModel2 = buttonOptimizePresenter.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            TradeModeSelection value2 = skuViewModel2.f5292Y.getValue();
            if (value2 != null) {
                defaultButtons = value2.getSkuBottomButtons();
            }
            buttonOptimizePresenter.LLJLLL(defaultButtons);
        } else {
            SkuViewModel skuViewModel3 = buttonOptimizePresenter.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            SkuInfoVO value3 = skuViewModel3.a.getValue();
            if (value3 != null) {
                defaultButtons = value3.getDefaultButtons();
            }
            buttonOptimizePresenter.LLJLLL(defaultButtons);
        }
        ((ButtonOptimizePresenter) aObjectS147S0100000_7.l0).LLLFZ();
    }

    public static final void onChanged$38(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        StatusView statusView = (StatusView) ((C348090De0) aObjectS147S0100000_7.l0).getQuery().find(R.id.zk__res_0x7f0aa6de).view();
        int i = C348230DeE.LIZ[((C348310DeM) obj).LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    statusView.showError();
                    return;
                }
                return;
            } else {
                ((C348090De0) aObjectS147S0100000_7.l0).getQuery().find(R.id.psd).view().setVisibility(0);
                statusView.reset();
                return;
            }
        }
        ((C348090De0) aObjectS147S0100000_7.l0).getQuery().find(R.id.psd).view().setVisibility(4);
        statusView.showLoading();
    }

    public static final void onChanged$39(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            GenericDraweeView genericDraweeView = (GenericDraweeView) ((HeaderOptimizePresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.w0c).view();
            SkuViewModel skuViewModel = ((HeaderOptimizePresenter) aObjectS147S0100000_7.l0).a;
            String cover = null;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            SkuInfoVO value = skuViewModel.a.getValue();
            if (value != null) {
                cover = value.getCover();
            }
            ECFrescoHelper.bindImage(genericDraweeView, cover);
            return;
        }
        ECFrescoHelper.bindImage((GenericDraweeView) ((HeaderOptimizePresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.w0c).view(), str);
    }

    public static final void onChanged$50(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Integer num = (Integer) obj;
        HeaderOptimizePresenter headerOptimizePresenter = (HeaderOptimizePresenter) aObjectS147S0100000_7.l0;
        headerOptimizePresenter.getClass();
        if (num != null && num.intValue() == 2) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ("#9E2DF5");
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                headerOptimizePresenter.LLJLIL(iIntValue);
                headerOptimizePresenter.LLJZ(iIntValue);
                return;
            }
            return;
        }
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ2 = ECColorUtils.LIZIZ("#FF3B52");
        if (numLIZIZ2 == null) {
            return;
        }
        int iIntValue2 = numLIZIZ2.intValue();
        headerOptimizePresenter.LLJLIL(iIntValue2);
        headerOptimizePresenter.LLJZ(iIntValue2);
    }

    public static final void onChanged$66(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            GenericDraweeView genericDraweeView = (GenericDraweeView) ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.w0c).view();
            SkuViewModel skuViewModel = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            String cover = null;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            SkuInfoVO value = skuViewModel.a.getValue();
            if (value != null) {
                cover = value.getCover();
            }
            ECFrescoHelper.bindImage(genericDraweeView, cover);
            return;
        }
        ECFrescoHelper.bindImage((GenericDraweeView) ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.w0c).view(), str);
    }

    public static final void onChanged$71(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String strPeekContent;
        Map<String, SkuItemInfoVO> skuList;
        SkuViewModel skuViewModel = ((C348710Df0) aObjectS147S0100000_7.l0).a;
        SkuItemInfoVO skuItemInfoVO = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        SkuViewModel skuViewModel2 = ((C348710Df0) aObjectS147S0100000_7.l0).a;
        if (skuViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel2 = null;
        }
        Action<String> value2 = skuViewModel2.J4.getValue();
        if (value2 != null) {
            strPeekContent = value2.peekContent();
        } else {
            strPeekContent = null;
        }
        if (value != null && (skuList = value.getSkuList()) != null) {
            skuItemInfoVO = skuList.get(strPeekContent);
        }
        if (skuItemInfoVO != null && Intrinsics.areEqual(skuItemInfoVO.getHideTradeIn(), Boolean.TRUE)) {
            ((C348710Df0) aObjectS147S0100000_7.l0).getQContext().getUiManager().setVisibility(TradeModeModule.class, 8);
        } else {
            ((C348710Df0) aObjectS147S0100000_7.l0).getQContext().getUiManager().setVisibility(TradeModeModule.class, 0);
        }
    }

    public static final void onChanged$74(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Integer type;
        C348710Df0 c348710Df0 = (C348710Df0) aObjectS147S0100000_7.l0;
        LinearLayout linearLayout = c348710Df0.b;
        SkuViewModel skuViewModel = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            LinearLayout linearLayout2 = c348710Df0.b;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout2 = null;
            }
            View childAt = linearLayout2.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C348720Df1) {
                ((C348720Df1) childAt).setSelectStatus(i);
            }
        }
        SkuViewModel skuViewModel2 = ((C348710Df0) aObjectS147S0100000_7.l0).a;
        if (skuViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel2 = null;
        }
        SkuViewModel skuViewModel3 = ((C348710Df0) aObjectS147S0100000_7.l0).a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel = skuViewModel3;
        }
        TradeModeSelection value = skuViewModel.f5292Y.getValue();
        if (value != null && (type = value.getType()) != null && type.intValue() == 2) {
            z = true;
        }
        skuViewModel2.o4 = z;
        ((C348710Df0) aObjectS147S0100000_7.l0).LLJJL();
    }

    public static final void onChanged$75(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) throws JSONException {
        String[] selectSkuKeys;
        ((ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0).LLJL();
        JSONArray jSONArray = new JSONArray();
        SkuViewModel skuViewModel = ((ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0).a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuRestoreState skuRestoreState = skuViewModel.p1;
        if (skuRestoreState != null && (selectSkuKeys = skuRestoreState.getSelectSkuKeys()) != null) {
            for (String str : selectSkuKeys) {
                if (str == null) {
                    str = "";
                }
                jSONArray.put(str);
            }
        }
        JSONObject jSONObject = new JSONObject();
        ViewOnClickListenerC348500Def viewOnClickListenerC348500Def = (ViewOnClickListenerC348500Def) aObjectS147S0100000_7.l0;
        SkuViewModel skuViewModel3 = viewOnClickListenerC348500Def.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        jSONObject.put("sku_session_id", skuViewModel3.b.getSkuSessionId());
        SkuViewModel skuViewModel4 = viewOnClickListenerC348500Def.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel4;
        }
        jSONObject.put("combo_num", skuViewModel2.q.getValue());
        jSONObject.put("select_spec_ids", jSONArray);
        ECLiveHybridUtil.enqueueEvent("ecom.sku.spec.change", jSONObject);
    }

    public static final void onChanged$8(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String strPeekContent;
        Map<String, SkuItemInfoVO> skuList;
        Map<String, String> showTrackParams;
        SkuItemInfoVO skuItemInfoVO;
        SkuInfoVO value = ((SkuPanelOptimizeFragment) aObjectS147S0100000_7.l0).getViewModel().a.getValue();
        Action<String> value2 = ((SkuPanelOptimizeFragment) aObjectS147S0100000_7.l0).getViewModel().J4.getValue();
        String str = null;
        if (value2 != null) {
            strPeekContent = value2.peekContent();
        } else {
            strPeekContent = null;
        }
        if (value != null && (((skuList = value.getSkuList()) != null && (skuItemInfoVO = skuList.get(strPeekContent)) != null && (showTrackParams = skuItemInfoVO.getShowEventTrack()) != null) || (showTrackParams = value.getShowTrackParams()) != null)) {
            str = showTrackParams.get("bcm_event_track");
        }
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via((Fragment) aObjectS147S0100000_7.l0), BcmParams.Companion.fromJSON(str), true);
    }

    public static final void onChanged$80(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        LoadingStatus loadingStatus = (LoadingStatus) obj;
        ECStatusView eCStatusView = (ECStatusView) ((C350610Di4) aObjectS147S0100000_7.l0).getQuery().find(R.id.l7m).view();
        Query queryFind = ((C350610Di4) aObjectS147S0100000_7.l0).getQuery().find(R.id.container);
        if (loadingStatus != null) {
            int i = C348240DeF.LIZ[loadingStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        eCStatusView.reset();
                        queryFind.visible();
                        return;
                    }
                } else {
                    eCStatusView.showError();
                    queryFind.invisible();
                    return;
                }
            } else {
                eCStatusView.showLoading();
                queryFind.invisible();
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List<X.0DPh>] */
    public static final void onChanged$81(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ?? productList;
        C342790DPe c342790DPe = (C342790DPe) obj;
        if (c342790DPe != null) {
            C343000DPz c343000DPz = (C343000DPz) aObjectS147S0100000_7.l0;
            C0DQ0 c0dq0 = null;
            if (c343000DPz.d) {
                c343000DPz.d = false;
                productList = c342790DPe.LIZIZ;
            } else {
                List<C342820DPh> list = c342790DPe.LIZIZ;
                if (list != null) {
                    productList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        productList.add(C342820DPh.LIZ((C342820DPh) it.next(), false, null, false, 16382));
                    }
                } else {
                    productList = 0;
                }
            }
            C0DQ0 c0dq02 = c343000DPz.c;
            if (c0dq02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
            } else {
                c0dq0 = c0dq02;
            }
            if (productList == 0) {
                productList = CollectionsKt__CollectionsKt.emptyList();
            }
            c0dq0.getClass();
            Intrinsics.checkNotNullParameter(productList, "productList");
            c0dq0.c.submitList(productList);
            return;
        }
        ((C343000DPz) aObjectS147S0100000_7.l0).getQContext().getUiManager().setVisibility(CombinationSkusModule.class, 8);
    }

    public static final void onChanged$94(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        boolean z;
        Pair t2 = (Pair) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        CommentDetailFragment commentDetailFragment = (CommentDetailFragment) aObjectS147S0100000_7.l0;
        if (((Boolean) t2.getFirst()).booleanValue() && ((Number) t2.getSecond()).intValue() > 0) {
            CommentDetailFragment commentDetailFragment2 = (CommentDetailFragment) aObjectS147S0100000_7.l0;
            if (commentDetailFragment2.o) {
                commentDetailFragment2.vV(false);
            }
        } else {
            z = true;
            ((CommentDetailFragment) aObjectS147S0100000_7.l0).vV(true);
            if (((Boolean) t2.getFirst()).booleanValue()) {
            }
            commentDetailFragment.o = z;
            ((CommentDetailFragment) aObjectS147S0100000_7.l0).uV(false);
        }
        z = false;
        commentDetailFragment.o = z;
        ((CommentDetailFragment) aObjectS147S0100000_7.l0).uV(false);
    }

    public static final void onChanged$96(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        C20618115fM c20618115fM;
        LoadStatus loadStatus = (LoadStatus) obj;
        if (loadStatus != null) {
            DeepFeedProductFragment deepFeedProductFragment = (DeepFeedProductFragment) aObjectS147S0100000_7.l0;
            int i = C342660DOr.LIZ[loadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        C20618115fM c20618115fM2 = deepFeedProductFragment.h;
                        if (c20618115fM2 != null) {
                            c20618115fM2.resetLoadMoreState();
                            return;
                        }
                        return;
                    }
                    DeepFeedProductRecyclerview deepFeedProductRecyclerview = deepFeedProductFragment.f;
                    if (deepFeedProductRecyclerview == null || (c20618115fM = deepFeedProductFragment.h) == null) {
                        return;
                    }
                    String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f1182f8);
                    C0BCR c0bcr = c20618115fM.q;
                    if (c0bcr != null) {
                        View view = c0bcr.itemView;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
                        LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) view;
                        if (!TextUtils.equals(c0bcr.a.getText(), strLIZJ)) {
                            c0bcr.a.setText(strLIZJ);
                        }
                        loadMoreStatusView.showECError();
                        if (c0bcr.b == null) {
                            c0bcr.b = new PullUpLoadMoreHelper(deepFeedProductRecyclerview, c0bcr.c.r);
                        }
                        PullUpLoadMoreHelper pullUpLoadMoreHelper = c0bcr.b;
                        if (pullUpLoadMoreHelper != null) {
                            pullUpLoadMoreHelper.setWaitingToLoadMore(true);
                        }
                    }
                    c20618115fM.a = 2;
                    return;
                }
                C20618115fM c20618115fM3 = deepFeedProductFragment.h;
                if (c20618115fM3 == null) {
                    return;
                }
                c20618115fM3.LLLLLILLIL();
                return;
            }
            C20618115fM c20618115fM4 = deepFeedProductFragment.h;
            if (c20618115fM4 == null) {
                return;
            }
            c20618115fM4.showLoadMoreLoading();
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0DFo] */
    public static final void onChanged$107(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        FrameLayout frameLayout;
        String productId;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        C0DFS c0dfs = (C0DFS) obj;
        BaseCardDetailView baseCardDetailView = (BaseCardDetailView) aObjectS147S0100000_7.l0;
        Intrinsics.checkNotNull(c0dfs);
        baseCardDetailView.getClass();
        if (Intrinsics.areEqual(c0dfs.LIZ, Boolean.TRUE)) {
            String str = c0dfs.LIZIZ;
            C0DE8 c0de8 = baseCardDetailView.u;
            if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            if (Intrinsics.areEqual(str, productId) && (frameLayout2 = baseCardDetailView.o) != null && frameLayout2.getChildCount() == 0 && (frameLayout3 = baseCardDetailView.o) != null && frameLayout3.getVisibility() == 8) {
                final FrameLayout frameLayout4 = baseCardDetailView.o;
                if (frameLayout4 != null) {
                    Context context = frameLayout4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    frameLayout4.addView(new C341770DLg(context, new InterfaceC341800DLj() { // from class: X.0DFo
                        @Override // X.InterfaceC341800DLj
                        public final void LIZIZ() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
                            frameLayout4.setVisibility(8);
                        }

                        @Override // X.InterfaceC341800DLj
                        public final void onAnimationEnd() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
                            frameLayout4.setVisibility(8);
                        }
                    }));
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout4, new ATListenerS616S0100000_6(frameLayout4, 9));
                    frameLayout4.setVisibility(0);
                    C0DI4.LIZ.getClass();
                    ECSPService eCSPService = ECSPService.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ec_inflow_long_press_gesture_times_");
                    sb.append(ECUserService.INSTANCE.getCurrentUserId());
                    eCSPService.setInt(StringBuilderCache.release(sb), 1);
                    return;
                }
                return;
            }
        }
        FrameLayout frameLayout5 = baseCardDetailView.o;
        if (frameLayout5 == null || frameLayout5.getVisibility() != 0 || (frameLayout = baseCardDetailView.o) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        frameLayout.setVisibility(8);
    }

    public static final void onChanged$137(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        Integer num = (Integer) obj;
        if (Intrinsics.areEqual(((ECShopHeaderLivePresenter) aObjectS147S0100000_7.l0).d0().f7289t.getValue(), Boolean.TRUE)) {
            int iIntValue = num.intValue() + ((ECShopHeaderLivePresenter) aObjectS147S0100000_7.l0).d0().ul1();
            ECShopHeaderLivePresenter eCShopHeaderLivePresenter = (ECShopHeaderLivePresenter) aObjectS147S0100000_7.l0;
            int dimensionPixelSize = iIntValue - ((((PluginResourcesKt.pluginContext(eCShopHeaderLivePresenter.getQContext().context(), true).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070556) + C357840Dtj.LIZIZ(24)) + PluginResourcesKt.pluginContext(eCShopHeaderLivePresenter.getQContext().context(), true).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070571)) + (PluginResourcesKt.pluginContext(eCShopHeaderLivePresenter.getQContext().context(), true).getResources().getDimensionPixelSize(R.dimen.__res_0x7f07055a) + eCShopHeaderLivePresenter.d0().ul1())) + ((Number) eCShopHeaderLivePresenter.g.getValue()).intValue());
            if (dimensionPixelSize < 0) {
                int iAbs = Math.abs(dimensionPixelSize);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ECShopHeaderLivePresenter) aObjectS147S0100000_7.l0).getView(), R.id.gzz);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                C0DU9.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false, 0, 0, 0, iAbs);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ECShopHeaderLivePresenter) aObjectS147S0100000_7.l0).getView(), R.id.gzy);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(-657671);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).height = iAbs;
            }
        }
    }

    public static final void onChanged$151(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String strOptString;
        final C343690DSq data = (C343690DSq) obj;
        if (((C340180DFd) aObjectS147S0100000_7.l0).LIZJ != null) {
            final C08O9 c08o9 = new C08O9(((C340180DFd) aObjectS147S0100000_7.l0).LIZJ);
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(((C340180DFd) aObjectS147S0100000_7.l0).LIZ.getEntranceInfo());
            Intrinsics.checkNotNull(data);
            String authorId = ((C340180DFd) aObjectS147S0100000_7.l0).LIZ.getAuthorId();
            String strOptString2 = null;
            if (jSONObjectLJIJI != null) {
                strOptString = jSONObjectLJIJI.optString("ecom_scene_id");
            } else {
                strOptString = null;
            }
            String strLIZ = C1221770hn2.LIZ(((C340180DFd) aObjectS147S0100000_7.l0).LIZ.getRequestParam().getEnterFrom());
            String productId = ((C340180DFd) aObjectS147S0100000_7.l0).LIZ.getProductId();
            if (jSONObjectLJIJI != null) {
                strOptString2 = jSONObjectLJIJI.optString("group_id");
            }
            final C1221780hn3 c1221780hn3 = new C1221780hn3(authorId, strOptString, "product_flow_page", strLIZ, "default_search_keyword", productId, strOptString2, null);
            View view = ((C340180DFd) aObjectS147S0100000_7.l0).LJI;
            Intrinsics.checkNotNullParameter(data, "data");
            c08o9.a.setText(data.LIZ);
            if (view != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0DFc
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action == 1) {
                                C08O9 c08o92 = c08o9;
                                if (c08o92.c) {
                                    c08o92.b.getGlobalVisibleRect(c08o92.getRect());
                                    if (c08o9.getRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                        C08O9 c08o93 = c08o9;
                                        C343690DSq c343690DSq = data;
                                        C1221780hn3 c1221780hn32 = c1221780hn3;
                                        c08o93.getClass();
                                        C1221770hn2.LIZIZ(c343690DSq, c1221780hn32, c08o93.getContext(), true, false, "input_short");
                                        Single.fromCallable(new ACallableS143S0200000_52(c343690DSq, c1221780hn32, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        C08O9 c08o94 = c08o9;
                        c08o94.b.getGlobalVisibleRect(c08o94.getRect());
                        C08O9 c08o95 = c08o9;
                        c08o95.c = c08o95.getRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        if (c08o9.c) {
                            return true;
                        }
                        return false;
                    }
                });
                Single.fromCallable(new ACallableS143S0200000_52(data, c1221780hn3, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
            }
            ((C340180DFd) aObjectS147S0100000_7.l0).LIZIZ.addView(c08o9);
            ((C340180DFd) aObjectS147S0100000_7.l0).LIZIZ.setTranslationY(C357840Dtj.LIZIZ(-45));
        }
    }

    public static final void onChanged$16(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SkuBannerStruct skuBanner;
        SkuInfoVO skuInfoVO = (SkuInfoVO) obj;
        if (skuInfoVO != null && (skuBanner = skuInfoVO.getSkuBanner()) != null) {
            C0DSI c0dsi = (C0DSI) aObjectS147S0100000_7.l0;
            SkuViewModel skuViewModel = c0dsi.a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            SkuViewModel.hl1(skuViewModel, "comment_key_word_show", new Pair[]{TuplesKt.to("page_name", "product_params_detail"), TuplesKt.to("comment_module", "product_comment"), TuplesKt.to("word_name", skuBanner.getTitle())}, null, null, null, 28);
            c0dsi.getView().setVisibility(0);
            ECFrescoHelper.bindImage((GenericDraweeView) c0dsi.getQuery().find(R.id.yhk).view(), skuBanner.getIcon());
            ((TextView) c0dsi.getQuery().find(R.id.yhl).view()).setText(skuBanner.getTitle());
            ((TextView) c0dsi.getQuery().find(R.id.yhj).view()).setText(skuBanner.getDesc());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0dsi.getView(), new ACListenerS20S0200000_7(skuBanner, c0dsi, 2));
        }
    }

    public static final void onChanged$18(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        boolean zBooleanValue;
        boolean zAreEqual;
        SkuTermInfo termInfo;
        SkuInstallmentItemInfo installmentInfo;
        SkuTermInfo termInfo2;
        String creditTip;
        SkuTermInfo termInfo3;
        Boolean selectable;
        SkuInstallmentItemInfo skuInstallmentItemInfo = (SkuInstallmentItemInfo) obj;
        C348700Dez c348700Dez = (C348700Dez) aObjectS147S0100000_7.l0;
        if (skuInstallmentItemInfo != null && (termInfo3 = skuInstallmentItemInfo.getTermInfo()) != null && (selectable = termInfo3.getSelectable()) != null) {
            zBooleanValue = selectable.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c348700Dez.LLJJL(skuInstallmentItemInfo, zBooleanValue);
        if (skuInstallmentItemInfo != null) {
            SkuTermInfo termInfo4 = skuInstallmentItemInfo.getTermInfo();
            if (termInfo4 != null) {
                zAreEqual = Intrinsics.areEqual(termInfo4.getSelectable(), Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                SkuViewModel skuViewModel = ((C348700Dez) aObjectS147S0100000_7.l0).a;
                if (skuViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel = null;
                }
                SkuInfoVO value = skuViewModel.a.getValue();
                if (value != null && (installmentInfo = value.getInstallmentInfo()) != null && (termInfo2 = installmentInfo.getTermInfo()) != null && (creditTip = termInfo2.getCreditTip()) != null) {
                    TextView textView = (TextView) ((C348700Dez) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_w_res_0x7f0abe2c).view();
                    textView.setText(creditTip);
                    textView.setVisibility(0);
                    return;
                }
                return;
            }
            if (skuInstallmentItemInfo == null || (termInfo = skuInstallmentItemInfo.getTermInfo()) == null || !Intrinsics.areEqual(termInfo.getSelectable(), Boolean.TRUE)) {
                return;
            }
            ((C348700Dez) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_w_res_0x7f0abe2c).view().setVisibility(8);
        }
    }

    public static final void onChanged$34(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        boolean zBooleanValue;
        boolean zAreEqual;
        SkuTermInfo termInfo;
        SkuInstallmentItemInfo installmentInfo;
        SkuTermInfo termInfo2;
        String creditTip;
        SkuTermInfo termInfo3;
        Boolean selectable;
        SkuInstallmentItemInfo skuInstallmentItemInfo = (SkuInstallmentItemInfo) obj;
        C348690Dey c348690Dey = (C348690Dey) aObjectS147S0100000_7.l0;
        if (skuInstallmentItemInfo != null && (termInfo3 = skuInstallmentItemInfo.getTermInfo()) != null && (selectable = termInfo3.getSelectable()) != null) {
            zBooleanValue = selectable.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c348690Dey.LLJJL(skuInstallmentItemInfo, zBooleanValue);
        if (skuInstallmentItemInfo != null) {
            SkuTermInfo termInfo4 = skuInstallmentItemInfo.getTermInfo();
            if (termInfo4 != null) {
                zAreEqual = Intrinsics.areEqual(termInfo4.getSelectable(), Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                SkuViewModel skuViewModel = ((C348690Dey) aObjectS147S0100000_7.l0).a;
                if (skuViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel = null;
                }
                SkuInfoVO value = skuViewModel.a.getValue();
                if (value != null && (installmentInfo = value.getInstallmentInfo()) != null && (termInfo2 = installmentInfo.getTermInfo()) != null && (creditTip = termInfo2.getCreditTip()) != null) {
                    TextView textView = (TextView) ((C348690Dey) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_w_res_0x7f0abe2c).view();
                    textView.setText(creditTip);
                    textView.setVisibility(0);
                    return;
                }
                return;
            }
            if (skuInstallmentItemInfo == null || (termInfo = skuInstallmentItemInfo.getTermInfo()) == null || !Intrinsics.areEqual(termInfo.getSelectable(), Boolean.TRUE)) {
                return;
            }
            ((C348690Dey) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_w_res_0x7f0abe2c).view().setVisibility(8);
        }
    }

    public static final void onChanged$57(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        ECCheckPayNotificationVO eCCheckPayNotificationVO = (ECCheckPayNotificationVO) obj;
        if (eCCheckPayNotificationVO != null) {
            SkuViewModel skuViewModel = null;
            if (eCCheckPayNotificationVO.getHasStock() > 0) {
                ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFZ(false);
                View view = ((ButtonPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.pr_).view();
                view.setBackgroundResource(R.drawable.__res_0x7f085a8f);
                view.setClickable(true);
                ((TextView) ((ButtonPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.pr7).view()).setEnabled(true);
                SkuViewModel skuViewModel2 = ((ButtonPresenter) aObjectS147S0100000_7.l0).a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel = skuViewModel2;
                }
                ISkuLiveService iSkuLiveService = skuViewModel.c;
                if (iSkuLiveService != null) {
                    iSkuLiveService.unRegisterTickListener(((ButtonPresenter) aObjectS147S0100000_7.l0).LLJLLL());
                    return;
                }
                return;
            }
            if (eCCheckPayNotificationVO.isSoldOut()) {
                ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFZ(false);
                SkuViewModel skuViewModel3 = ((ButtonPresenter) aObjectS147S0100000_7.l0).a;
                if (skuViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel = skuViewModel3;
                }
                ISkuLiveService iSkuLiveService2 = skuViewModel.c;
                if (iSkuLiveService2 != null) {
                    iSkuLiveService2.unRegisterTickListener(((ButtonPresenter) aObjectS147S0100000_7.l0).LLJLLL());
                }
            } else {
                ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFZ(true);
                ((ButtonPresenter) aObjectS147S0100000_7.l0).LLLFF(eCCheckPayNotificationVO);
                SkuViewModel skuViewModel4 = ((ButtonPresenter) aObjectS147S0100000_7.l0).a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel = skuViewModel4;
                }
                ISkuLiveService iSkuLiveService3 = skuViewModel.c;
                if (iSkuLiveService3 != null) {
                    iSkuLiveService3.registerTickListener(((ButtonPresenter) aObjectS147S0100000_7.l0).LLJLLL());
                }
            }
            View view2 = ((ButtonPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.pr_).view();
            view2.setBackgroundResource(R.drawable.__res_0x7f085a6b);
            view2.setClickable(false);
            ((TextView) ((ButtonPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id.pr7).view()).setEnabled(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$62(Y.AObjectS147S0100000_7 r5, java.lang.Object r6) {
        /*
            com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo r6 = (com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo) r6
            java.lang.Object r0 = r5.l0
            com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter r0 = (com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter) r0
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r0.a
            java.lang.String r4 = "viewModel"
            r3 = 0
            if (r0 != 0) goto L11
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L11:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem> r0 = r0.U
            java.lang.Object r0 = r0.getValue()
            r1 = 2131410475(0x7f0abe2b, float:1.8442087E38)
            if (r0 == 0) goto L73
            if (r6 == 0) goto L71
            com.bytedance.android.ec.common.impl.sku.model.SkuTermInfo r0 = r6.getTermInfo()
            if (r0 == 0) goto L71
            java.util.List r2 = r0.getItemList()
            if (r2 == 0) goto L71
            java.lang.Object r0 = r5.l0
            com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter r0 = (com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter) r0
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r0.a
            if (r0 != 0) goto L36
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L36:
            int r0 = r0.W
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)
            com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem r0 = (com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem) r0
            if (r0 == 0) goto L71
            com.bytedance.android.ec.common.impl.sku.model.SkuDiscountDescText r2 = r0.getDescText()
            if (r2 == 0) goto L4a
            java.lang.String r3 = r2.getText()
        L4a:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L70
            java.lang.Object r0 = r5.l0
            com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter r0 = (com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            android.view.View r1 = r0.view()
            java.lang.Object r0 = r5.l0
            com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter r0 = (com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter) r0
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.getClass()
            android.text.SpannableStringBuilder r0 = com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter.LLJZ(r2)
            r1.setText(r0)
        L70:
            return
        L71:
            r2 = r3
            goto L4a
        L73:
            if (r6 == 0) goto Lb8
            com.bytedance.android.ec.common.impl.sku.model.SkuDiscountInfo r0 = r6.getDiscountInfo()
            if (r0 == 0) goto Lb8
            com.bytedance.android.ec.common.impl.sku.model.SkuDiscountDescText r0 = r0.getDescText()
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getText()
        L85:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L70
            java.lang.Object r0 = r5.l0
            com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter r0 = (com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            android.view.View r2 = r0.view()
            java.lang.Object r1 = r5.l0
            com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter r1 = (com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter) r1
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r6 == 0) goto Lad
            com.bytedance.android.ec.common.impl.sku.model.SkuDiscountInfo r0 = r6.getDiscountInfo()
            if (r0 == 0) goto Lad
            com.bytedance.android.ec.common.impl.sku.model.SkuDiscountDescText r3 = r0.getDescText()
        Lad:
            r1.getClass()
            android.text.SpannableStringBuilder r0 = com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter.LLJZ(r3)
            r2.setText(r0)
            return
        Lb8:
            r0 = r3
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$62(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }

    public static final void onChanged$64(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        long jLongValue;
        String newBonusText;
        Long l = (Long) obj;
        if (l != null) {
            l.longValue();
            SkuViewModel skuViewModel = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            SkuViewModel skuViewModel2 = null;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            Long value = skuViewModel.g.getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            SkuViewModel skuViewModel3 = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            SkuInfoVO value2 = skuViewModel3.a.getValue();
            String strString = PluginResourcesKt.string(((HeaderPresenter) aObjectS147S0100000_7.l0).getQContext().context(), R.string.__res_0x7f11832e, l);
            if (value2 != null) {
                newBonusText = value2.getNewBonusText();
            } else {
                newBonusText = null;
            }
            HeaderPresenter headerPresenter = (HeaderPresenter) aObjectS147S0100000_7.l0;
            StringUtilKt.isNotNullOrEmpty(newBonusText);
            SkuViewModel skuViewModel4 = headerPresenter.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            Long value3 = skuViewModel4.q.getValue();
            if (value3 != null && value3.longValue() > 1 && newBonusText != null) {
                HeaderPresenter headerPresenter2 = (HeaderPresenter) aObjectS147S0100000_7.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strString);
                if (jLongValue > 0) {
                    SkuViewModel skuViewModel5 = headerPresenter2.a;
                    if (skuViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        skuViewModel2 = skuViewModel5;
                    }
                    newBonusText = skuViewModel2.p;
                }
                sb.append(newBonusText);
                strString = StringBuilderCache.release(sb);
            }
            ((TextView) ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2___res_0x7f0abe3a).view()).setText(strString);
            ((HeaderPresenter) aObjectS147S0100000_7.l0).d = strString;
        }
    }

    public static final void onChanged$69(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        long jLongValue;
        String newBonusText;
        Long l = (Long) obj;
        if (l != null) {
            l.longValue();
            SkuViewModel skuViewModel = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            SkuViewModel skuViewModel2 = null;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            SkuInfoVO value = skuViewModel.a.getValue();
            SkuViewModel skuViewModel3 = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            Long value2 = skuViewModel3.g.getValue();
            if (value2 != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            Context context = ((HeaderPresenter) aObjectS147S0100000_7.l0).getQContext().context();
            Object[] objArr = new Object[1];
            SkuViewModel skuViewModel4 = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            objArr[0] = skuViewModel4.f.getValue();
            String strString = PluginResourcesKt.string(context, R.string.__res_0x7f11832e, objArr);
            if (value != null) {
                newBonusText = value.getNewBonusText();
            } else {
                newBonusText = null;
            }
            StringUtilKt.isNotNullOrEmpty(newBonusText);
            if (l.longValue() > 1 && newBonusText != null) {
                HeaderPresenter headerPresenter = (HeaderPresenter) aObjectS147S0100000_7.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strString);
                if (jLongValue > 0) {
                    SkuViewModel skuViewModel5 = headerPresenter.a;
                    if (skuViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        skuViewModel2 = skuViewModel5;
                    }
                    newBonusText = skuViewModel2.p;
                }
                sb.append(newBonusText);
                strString = StringBuilderCache.release(sb);
            }
            ((TextView) ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2___res_0x7f0abe3a).view()).setText(strString);
        }
    }

    public static final void onChanged$85(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        final String str;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            C335400Cyd c335400Cyd = C335400Cyd.LIZ;
            final Context context = ((C0DPZ) aObjectS147S0100000_7.l0).getQContext().context();
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = ((C0DPZ) aObjectS147S0100000_7.l0).a;
            if (matchPurchaseGroupViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel = null;
            }
            final String str2 = matchPurchaseGroupViewModel.s;
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = ((C0DPZ) aObjectS147S0100000_7.l0).a;
            if (matchPurchaseGroupViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel2 = null;
            }
            final String productId = matchPurchaseGroupViewModel2.b.getProductId();
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = ((C0DPZ) aObjectS147S0100000_7.l0).a;
            if (matchPurchaseGroupViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel3 = null;
            }
            boolean zAl1 = matchPurchaseGroupViewModel3.al1();
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel4 = ((C0DPZ) aObjectS147S0100000_7.l0).a;
            if (matchPurchaseGroupViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel4 = null;
            }
            final boolean zIsPicMatching = matchPurchaseGroupViewModel4.b.isPicMatching();
            c335400Cyd.getClass();
            if (zAl1) {
                str = "matching_product_middle_page_show";
            } else {
                str = "livesdk_matching_product_middle_page_show";
            }
            C335740CzB.LIZ.getClass();
            if (!C335740CzB.LIZ()) {
                C0DBS c0dbs = new C0DBS(str);
                c0dbs.b = zIsPicMatching;
                c0dbs.d = productId;
                c0dbs.e = str2;
                c0dbs.post(null, null);
                return;
            }
            Single.fromCallable(new Callable() { // from class: X.0DBT
                public final /* synthetic */ int a = 2;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C0DBS c0dbs2 = new C0DBS(str);
                    c0dbs2.b = zIsPicMatching;
                    c0dbs2.d = productId;
                    c0dbs2.e = str2;
                    int i = this.a;
                    if (i != 0) {
                        if (i == 2) {
                            C335970CzY.LIZIZ(c0dbs2, context);
                        }
                    } else {
                        C335970CzY.LIZJ(c0dbs2, context);
                    }
                    c0dbs2.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c0dbs2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c0dbs2;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
        }
    }

    public static final void onChanged$93(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) throws Resources.NotFoundException {
        String commentId;
        String string;
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            CommentDetailFragment commentDetailFragment = (CommentDetailFragment) aObjectS147S0100000_7.l0;
            commentDetailFragment.vV(false);
            C0DX1 c0dx1 = commentDetailFragment.h;
            if (c0dx1 != null) {
                ((ArrayList) c0dx1.b).clear();
                if (list != null) {
                    ((ArrayList) c0dx1.b).addAll(list);
                }
                Iterator it = ((ArrayList) c0dx1.b).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    List<CommentItemFragment> list2 = c0dx1.c;
                    CommentFragmentParams commentFragmentParams = new CommentFragmentParams((PromotionProductCommentDTO) next, i);
                    CommentItemFragment commentItemFragment = new CommentItemFragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("comment_item", commentFragmentParams);
                    commentItemFragment.setArguments(bundle);
                    ((ArrayList) list2).add(commentItemFragment);
                    i = i2;
                }
                c0dx1.notifyDataSetChanged();
            }
            if (commentDetailFragment.j) {
                CommentDetailParams commentDetailParams = commentDetailFragment.g;
                if (commentDetailParams != null && (commentId = commentDetailParams.getCommentId()) != null && commentId.length() > 0) {
                    OverScrolledViewPager overScrolledViewPager = null;
                    if (1 != 0 && list != null) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            Long id = ((PromotionProductCommentDTO) next2).getId();
                            if (id != null) {
                                string = id.toString();
                            } else {
                                string = null;
                            }
                            if (Intrinsics.areEqual(string, commentId)) {
                                if (next2 != null) {
                                    C344770DWu c344770DWu = (C344770DWu) commentDetailFragment.c.getValue();
                                    if (c344770DWu != null) {
                                        c344770DWu.c = list.indexOf(next2);
                                    }
                                    OverScrolledViewPager overScrolledViewPager2 = commentDetailFragment.d;
                                    if (overScrolledViewPager2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                                    } else {
                                        overScrolledViewPager = overScrolledViewPager2;
                                    }
                                    int iIndexOf = list.indexOf(next2);
                                    overScrolledViewPager.w = false;
                                    overScrolledViewPager.LJIJI(iIndexOf, false, false, 0);
                                }
                            }
                        }
                    }
                }
                commentDetailFragment.j = false;
            }
        }
    }

    public static final void onChanged$104(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        boolean z;
        int i;
        C339620DCz c339620DCz;
        ProductCardViewModel productCardViewModel;
        int i2;
        C339620DCz c339620DCz2;
        ProductCardViewModel productCardViewModel2;
        C0DGI c0dgi = (C0DGI) obj;
        ImageViewHolder imageViewHolder = (ImageViewHolder) aObjectS147S0100000_7.l0;
        Intrinsics.checkNotNull(c0dgi);
        float fJ2 = imageViewHolder.j2();
        if (0.95f <= fJ2 && fJ2 <= 1.05f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int iL2 = imageViewHolder.l2();
            C0DD2 c0dd2 = imageViewHolder.i;
            if (c0dd2 != null && (c339620DCz2 = c0dd2.LIZIZ) != null && (productCardViewModel2 = c339620DCz2.LJIJI) != null) {
                i2 = productCardViewModel2.LJIIIIZZ;
            } else {
                i2 = 0;
            }
            int i3 = iL2 + i2;
            int i4 = c0dgi.LIZIZ;
            if (i3 >= i4) {
                FrameLayout frameLayout = imageViewHolder.c;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                imageViewHolder.m2(0);
                return;
            }
            int i5 = i4 - i3;
            if (i5 > C357840Dtj.LIZIZ(10) && !c0dgi.LIZ) {
                FrameLayout frameLayout2 = imageViewHolder.c;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                float fLIZIZ = (i5 - C357840Dtj.LIZIZ(10)) / 2.0f;
                FrameLayout frameLayout3 = imageViewHolder.c;
                if (frameLayout3 != null) {
                    ImageViewHolder.p2((int) fLIZIZ, frameLayout3);
                }
                imageViewHolder.m2((int) (((i5 - C357840Dtj.LIZIZ(10)) / 2.0f) + C357840Dtj.LIZIZ(10)));
                return;
            }
            FrameLayout frameLayout4 = imageViewHolder.c;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(8);
            }
            imageViewHolder.m2(i5);
            return;
        }
        int iIntValue = imageViewHolder.k2(c0dgi).getSecond().intValue();
        C0DD2 c0dd22 = imageViewHolder.i;
        if (c0dd22 != null && (c339620DCz = c0dd22.LIZIZ) != null && (productCardViewModel = c339620DCz.LJIJI) != null) {
            i = productCardViewModel.LJIIIIZZ;
        } else {
            i = 0;
        }
        int i6 = i + iIntValue;
        int i7 = c0dgi.LIZIZ;
        if (i6 >= i7) {
            FrameLayout frameLayout5 = imageViewHolder.c;
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(8);
            }
            imageViewHolder.m2(0);
            return;
        }
        int i8 = i7 - i6;
        if (i8 > C357840Dtj.LIZIZ(10) && !c0dgi.LIZ) {
            FrameLayout frameLayout6 = imageViewHolder.c;
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(0);
            }
            float fLIZIZ2 = (i8 - C357840Dtj.LIZIZ(10)) / 2.0f;
            ECDraweeView eCDraweeView = imageViewHolder.d;
            if (eCDraweeView != null) {
                ImageViewHolder.p2(iIntValue, eCDraweeView);
            }
            FrameLayout frameLayout7 = imageViewHolder.e;
            if (frameLayout7 != null) {
                ImageViewHolder.p2(iIntValue, frameLayout7);
            }
            ECDraweeView eCDraweeView2 = imageViewHolder.f;
            if (eCDraweeView2 != null) {
                ImageViewHolder.p2(iIntValue, eCDraweeView2);
            }
            FrameLayout frameLayout8 = imageViewHolder.c;
            if (frameLayout8 != null) {
                ImageViewHolder.p2((int) fLIZIZ2, frameLayout8);
            }
            imageViewHolder.m2((int) (((i8 - C357840Dtj.LIZIZ(10)) / 2.0f) + C357840Dtj.LIZIZ(10)));
            return;
        }
        FrameLayout frameLayout9 = imageViewHolder.c;
        if (frameLayout9 != null) {
            frameLayout9.setVisibility(8);
        }
        imageViewHolder.m2(i8);
        imageViewHolder.o2(c0dgi);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$44(Y.AObjectS147S0100000_7 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$44(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }

    public static final void onChanged$56(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        String[] selectSkuKeys;
        int length;
        String[] selectSkuKeys2;
        String[] selectSkuKeys3;
        String id;
        String selectedSkuId;
        SkuInfoVO skuInfoVO = (SkuInfoVO) obj;
        if (skuInfoVO != null) {
            C348420DeX c348420DeX = (C348420DeX) aObjectS147S0100000_7.l0;
            SkuViewModel skuViewModel = c348420DeX.a;
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = null;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            if (skuViewModel.p1 == null) {
                SkuViewModel skuViewModel2 = c348420DeX.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                skuViewModel2.p1 = new SkuRestoreState(skuInfoVO.getSpecInfoList().size());
            }
            SkuViewModel skuViewModel3 = c348420DeX.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            SkuRestoreState skuRestoreState = skuViewModel3.p1;
            if (skuRestoreState != null && ArraysKt___ArraysKt.filterNotNull(skuRestoreState.getSelectSkuKeys()).isEmpty()) {
                for (String str : skuInfoVO.getSkuList().keySet()) {
                    SkuItemInfoVO skuItemInfoVO = skuInfoVO.getSkuList().get(str);
                    if (skuItemInfoVO != null) {
                        id = skuItemInfoVO.getId();
                    } else {
                        id = null;
                    }
                    SkuViewModel skuViewModel4 = c348420DeX.a;
                    if (skuViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel4 = null;
                    }
                    SkuRestoreState skuRestoreState2 = skuViewModel4.p1;
                    if (skuRestoreState2 != null) {
                        selectedSkuId = skuRestoreState2.getSelectedSkuId();
                    } else {
                        selectedSkuId = null;
                    }
                    if (Intrinsics.areEqual(id, selectedSkuId)) {
                        SkuViewModel skuViewModel5 = c348420DeX.a;
                        if (skuViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel5 = null;
                        }
                        SkuRestoreState skuRestoreState3 = skuViewModel5.p1;
                        if (skuRestoreState3 != null) {
                            skuRestoreState3.setSelectSkuKeys((String[]) new Regex("_").split(str, 0).toArray(new String[0]));
                        }
                    }
                }
            }
            int i = 0;
            for (Object obj2 : skuInfoVO.getSpecInfoList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((SpecInfo) obj2).getHideSpec(), Boolean.TRUE)) {
                    SkuViewModel skuViewModel6 = c348420DeX.a;
                    if (skuViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel6 = null;
                    }
                    SkuRestoreState skuRestoreState4 = skuViewModel6.p1;
                    if (skuRestoreState4 != null && (selectSkuKeys3 = skuRestoreState4.getSelectSkuKeys()) != null) {
                        length = selectSkuKeys3.length;
                    } else {
                        length = 0;
                    }
                    if (i < length) {
                        SkuViewModel skuViewModel7 = c348420DeX.a;
                        if (skuViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel7 = null;
                        }
                        SkuRestoreState skuRestoreState5 = skuViewModel7.p1;
                        if (skuRestoreState5 != null && (selectSkuKeys2 = skuRestoreState5.getSelectSkuKeys()) != null) {
                            selectSkuKeys2[i] = null;
                        }
                    }
                }
                i = i2;
            }
            c348420DeX.LLJL();
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout2 = c348420DeX.c;
            if (specItemOptimizeGroupLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                specItemOptimizeGroupLayout2 = null;
            }
            SkuViewModel skuViewModel8 = c348420DeX.a;
            if (skuViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel8 = null;
            }
            SkuRestoreState skuRestoreState6 = skuViewModel8.p1;
            if (skuRestoreState6 != null) {
                selectSkuKeys = skuRestoreState6.getSelectSkuKeys();
            } else {
                selectSkuKeys = null;
            }
            SkuViewModel skuViewModel9 = c348420DeX.a;
            if (skuViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel9 = null;
            }
            int sceneType = skuViewModel9.b.getSceneType();
            SkuViewModel skuViewModel10 = c348420DeX.a;
            if (skuViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel10 = null;
            }
            String baseParamsJson = skuViewModel10.getBaseParamsJson();
            SkuViewModel skuViewModel11 = c348420DeX.a;
            if (skuViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel11 = null;
            }
            SkuViewModel skuViewModel12 = c348420DeX.a;
            if (skuViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel12 = null;
            }
            specItemOptimizeGroupLayout2.LIZIZ(skuInfoVO, selectSkuKeys, sceneType, baseParamsJson, skuViewModel11, skuViewModel12.b.getHeightPercent());
            SkuViewModel skuViewModel13 = c348420DeX.a;
            if (skuViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel13 = null;
            }
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout3 = c348420DeX.c;
            if (specItemOptimizeGroupLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                specItemOptimizeGroupLayout3 = null;
            }
            skuViewModel13.G = specItemOptimizeGroupLayout3.getImageUrlList();
            SkuViewModel skuViewModel14 = c348420DeX.a;
            if (skuViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel14 = null;
            }
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout4 = c348420DeX.c;
            if (specItemOptimizeGroupLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                specItemOptimizeGroupLayout4 = null;
            }
            skuViewModel14.H = specItemOptimizeGroupLayout4.getNameList();
            SkuViewModel skuViewModel15 = c348420DeX.a;
            if (skuViewModel15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel15 = null;
            }
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout5 = c348420DeX.c;
            if (specItemOptimizeGroupLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            } else {
                specItemOptimizeGroupLayout = specItemOptimizeGroupLayout5;
            }
            skuViewModel15.F = specItemOptimizeGroupLayout.getFirstIdList();
            c348420DeX.LLJLILLLLZIIL(false);
        }
    }

    public static final void onChanged$58(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        SkuInfoVO value;
        SkuInfoVO value2;
        SkuInstallmentItemInfo installmentInfo;
        SkuDiscountInfo discountInfo;
        String text;
        SkuDiscountDescText descText;
        SkuTermInfoItem skuTermInfoItem = (SkuTermInfoItem) obj;
        String text2 = null;
        SkuViewModel skuViewModel = null;
        if (skuTermInfoItem == null) {
            SkuViewModel skuViewModel2 = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            QLiveData<SkuInfoVO> qLiveData = skuViewModel2.a;
            if (qLiveData != null && (value2 = qLiveData.getValue()) != null && (installmentInfo = value2.getInstallmentInfo()) != null && (discountInfo = installmentInfo.getDiscountInfo()) != null && Intrinsics.areEqual(discountInfo.getShowFlag(), Boolean.TRUE)) {
                if (discountInfo != null && (descText = discountInfo.getDescText()) != null) {
                    text = descText.getText();
                } else {
                    text = null;
                }
                if (StringUtilKt.isNotNullOrEmpty(text)) {
                    View view = ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_v_res_0x7f0abe2b).view();
                    HeaderPresenter headerPresenter = (HeaderPresenter) aObjectS147S0100000_7.l0;
                    TextView textView = (TextView) view;
                    SkuDiscountDescText descText2 = discountInfo.getDescText();
                    headerPresenter.getClass();
                    textView.setText(HeaderPresenter.LLJZ(descText2));
                    textView.setVisibility(0);
                    ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2___res_0x7f0abe3a).view().setVisibility(4);
                    return;
                }
            }
            SkuViewModel skuViewModel3 = ((HeaderPresenter) aObjectS147S0100000_7.l0).a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel = skuViewModel3;
            }
            QLiveData<SkuInfoVO> qLiveData2 = skuViewModel.a;
            if (qLiveData2 == null || (value = qLiveData2.getValue()) == null || !value.getShowStock()) {
                return;
            }
            TextView textView2 = (TextView) ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2___res_0x7f0abe3a).view();
            textView2.setText(((HeaderPresenter) aObjectS147S0100000_7.l0).d);
            textView2.setVisibility(0);
            ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_v_res_0x7f0abe2b).view().setVisibility(8);
            return;
        }
        SkuDiscountDescText descText3 = skuTermInfoItem.getDescText();
        if (descText3 != null) {
            text2 = descText3.getText();
        }
        if (!StringUtilKt.isNotNullOrEmpty(text2)) {
            return;
        }
        View view2 = ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2_v_res_0x7f0abe2b).view();
        HeaderPresenter headerPresenter2 = (HeaderPresenter) aObjectS147S0100000_7.l0;
        TextView textView3 = (TextView) view2;
        textView3.setVisibility(0);
        SkuDiscountDescText descText4 = skuTermInfoItem.getDescText();
        headerPresenter2.getClass();
        textView3.setText(HeaderPresenter.LLJZ(descText4));
        ((HeaderPresenter) aObjectS147S0100000_7.l0).getQuery().find(R.id._2___res_0x7f0abe3a).view().setVisibility(4);
    }

    public static final void onChanged$92(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) throws Throwable {
        List<GroupAvatarTimeStruct> listEmptyList;
        final GroupInfo groupInfo = (GroupInfo) obj;
        if (groupInfo != null && (!Intrinsics.areEqual(groupInfo, ((AnchorV4RulePresenter) aObjectS147S0100000_7.l0).e))) {
            AnchorV4RulePresenter anchorV4RulePresenter = (AnchorV4RulePresenter) aObjectS147S0100000_7.l0;
            if (groupInfo.getAvatars().isEmpty()) {
                GroupInfo groupInfo2 = anchorV4RulePresenter.e;
                if (groupInfo2 == null || (listEmptyList = groupInfo2.getAvatars()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                groupInfo.setAvatars(listEmptyList);
            }
            anchorV4RulePresenter.e = groupInfo;
            anchorV4RulePresenter.getQuery().find(R.id.j9w).visible();
            Disposable disposable = anchorV4RulePresenter.d;
            if (disposable != null) {
                anchorV4RulePresenter.remove(disposable);
            }
            final ViewGroup avatarContainer = (ViewGroup) anchorV4RulePresenter.getQuery().find(R.id.bgj).view();
            Intrinsics.checkNotNullParameter(avatarContainer, "avatarContainer");
            RxAnimation rxAnimation = RxAnimation.INSTANCE;
            Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: X.0DT7
                @Override // io.reactivex.CompletableOnSubscribe
                public final void subscribe(CompletableEmitter emitter) {
                    List listListOf;
                    int dp;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        if (avatarContainer.getChildCount() > 0) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(avatarContainer);
                        }
                        List<GroupAvatarTimeStruct> avatars = groupInfo.getAvatars();
                        if (avatars != null && !avatars.isEmpty()) {
                            listListOf = CollectionsKt___CollectionsKt.take(avatars, 5);
                        } else {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new GroupAvatarTimeStruct("http://p26-item.ecombdimg.com/tos-cn-i-5mmsx3fupr/2b7995a8c4a1a9776150d9cb2461ddae.png~tplv-5mmsx3fupr-origin-png.png", 0L));
                        }
                        ViewGroup viewGroup = avatarContainer;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
                        int i = 0;
                        for (Object obj2 : listListOf) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Context context = viewGroup.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            SimpleDraweeView simpleDraweeViewLIZ = C0DT8.LIZ(context, (GroupAvatarTimeStruct) obj2);
                            if (i == 0) {
                                dp = 0;
                            } else {
                                dp = DimensUtilKt.getDp(-8);
                            }
                            ViewGroup.LayoutParams layoutParams = simpleDraweeViewLIZ.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.leftMargin = dp;
                            }
                            arrayList.add(simpleDraweeViewLIZ);
                            i = i2;
                        }
                        ViewGroup viewGroup2 = avatarContainer;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            viewGroup2.addView((View) it.next());
                        }
                        emitter.onComplete();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.bas45.DoExpandGroupAnimKt$addAvatars$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        emitter.onError(th);
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
            Completable completableSequentially = rxAnimation.sequentially(completableCreate);
            final ViewGroup groupContainer = (ViewGroup) anchorV4RulePresenter.getQuery().find(R.id.j9w).view();
            final ViewGroup avatarContainer2 = (ViewGroup) anchorV4RulePresenter.getQuery().find(R.id.bgj).view();
            final TextView tvTip = (TextView) anchorV4RulePresenter.getQuery().find(R.id.yfk).view();
            Intrinsics.checkNotNullParameter(groupContainer, "groupContainer");
            Intrinsics.checkNotNullParameter(avatarContainer2, "avatarContainer");
            Intrinsics.checkNotNullParameter(tvTip, "tvTip");
            Completable completableDoOnComplete = RxViewAnimationExtensionKt.alpha(tvTip, 0.0f, 500L, null, null, false).doOnComplete(new AActionS573S0100000_7(tvTip, 2));
            Intrinsics.checkNotNullExpressionValue(completableDoOnComplete, "doOnComplete(...)");
            Completable completableDoOnSubscribe = RxViewAnimationExtensionKt.alpha(tvTip, 1.0f, 500L, null, null, false).doOnSubscribe(new AConsumerS95S0100000_7((Function1) new Function1<Disposable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.DoExpandGroupAnimKt$doShowTipAnim$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Disposable disposable2) {
                    Drawable drawableShapeDrawable;
                    ViewGroup parent = groupContainer;
                    ViewGroup sibling = avatarContainer2;
                    TextView textView = tvTip;
                    GroupInfo groupInfo3 = groupInfo;
                    textView.setVisibility(0);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    int groupSize = groupInfo3.getGroupSize();
                    int joined = groupInfo3.getJoined();
                    if (joined == 0) {
                        SpannableString spannableString = new SpannableString(ResUtilKt.format(R.string.__res_0x7f1182d6, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(groupSize))));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), 0, String.valueOf(groupSize).length() + 1, 17);
                        spannableStringBuilder.append((CharSequence) spannableString);
                    } else if (joined < groupSize) {
                        int i = groupSize - joined;
                        SpannableString spannableString2 = new SpannableString(ResUtilKt.format(R.string.__res_0x7f1182d5, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i))));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), 2, String.valueOf(i).length() + 2 + 1, 17);
                        spannableStringBuilder.append((CharSequence) spannableString2);
                    } else {
                        SpannableString spannableString3 = new SpannableString(ResUtilKt.getString(R.string.__res_0x7f1182d4));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), 0, spannableString3.length(), 17);
                        spannableStringBuilder.append((CharSequence) spannableString3);
                    }
                    textView.setText(spannableStringBuilder);
                    if (groupInfo3.getJoined() > 0 && groupInfo3.getJoined() >= groupInfo3.getGroupSize()) {
                        drawableShapeDrawable = DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(115));
                    } else {
                        drawableShapeDrawable = DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(116));
                    }
                    textView.setBackground(drawableShapeDrawable);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(sibling, "sibling");
                    int measuredWidth = parent.getMeasuredWidth();
                    int measuredWidth2 = sibling.getMeasuredWidth();
                    float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
                    int paddingRight = (measuredWidth - measuredWidth2) - (textView.getPaddingRight() * 2);
                    while (true) {
                        if (paddingRight >= fMeasureText) {
                            break;
                        }
                        float textSize = textView.getTextSize() - UIUtils.sp2px(textView.getContext(), 1.0f);
                        if (textSize < 0.0f) {
                            textView.setVisibility(8);
                            break;
                        }
                        textView.setTextSize(0, textSize);
                        fMeasureText = textView.getPaint().measureText(textView.getText().toString());
                    }
                    return Unit.INSTANCE;
                }
            }, 40));
            Intrinsics.checkNotNullExpressionValue(completableDoOnSubscribe, "doOnSubscribe(...)");
            Disposable disposableSubscribe = rxAnimation.sequentially(completableSequentially, rxAnimation.sequentially(completableDoOnComplete, completableDoOnSubscribe)).subscribe(new io.reactivex.functions.Action() { // from class: X.0DV7
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(114), 39));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            anchorV4RulePresenter.d = C362400E2p.LIZ(disposableSubscribe, anchorV4RulePresenter);
        }
    }

    public static final void onChanged$87(AObjectS147S0100000_7 aObjectS147S0100000_7, Object obj) {
        final String str;
        ArrayList arrayList;
        Boolean boolValueOf;
        BuyButtonComponent buyButtonComponent;
        PromotionProductLink links;
        String h5Url;
        PurchaseButtonVO purchaseButtonVO = (PurchaseButtonVO) obj;
        MatchPurchaseHelper.LIZ.getClass();
        ShoppingPurchaseButton shoppingPurchaseButton = null;
        if (MatchPurchaseHelper.LIZ()) {
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = ((C0DPY) aObjectS147S0100000_7.l0).a;
            if (matchPurchaseGroupViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel = null;
            }
            String entranceInfo = matchPurchaseGroupViewModel.b.getEntranceInfo();
            Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
            if (purchaseButtonVO != null) {
                List<BuyButtonComponent> buttonComponent = purchaseButtonVO.getButtonComponent();
                if (buttonComponent != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(buttonComponent, 10));
                    for (BuyButtonComponent buyButtonComponent2 : buttonComponent) {
                        arrayList.add(buyButtonComponent2.copy(buyButtonComponent2.links, C333640Cvn.LIZJ(R.string.__res_0x7f111738), null, buyButtonComponent2.orderStatus, buyButtonComponent2.applyCoupon, buyButtonComponent2.applyCouponPrice, buyButtonComponent2.alreadyBuy, buyButtonComponent2.needCheckSku, buyButtonComponent2.payType, buyButtonComponent2.buttonTips, buyButtonComponent2.wordColor, buyButtonComponent2.grayButton, buyButtonComponent2.buttonTime, buyButtonComponent2.buttonType, buyButtonComponent2.tips, buyButtonComponent2.discountPrice));
                    }
                } else {
                    arrayList = null;
                }
                C0DPI c0dpi = new C0DPI(arrayList, MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_info", entranceInfo)), 30);
                C0DPY c0dpy = (C0DPY) aObjectS147S0100000_7.l0;
                ShoppingPurchaseButton shoppingPurchaseButton2 = c0dpy.b;
                if (shoppingPurchaseButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purchaseButton");
                    shoppingPurchaseButton2 = null;
                }
                shoppingPurchaseButton2.LJIIJ();
                ShoppingPurchaseButton shoppingPurchaseButton3 = c0dpy.b;
                if (shoppingPurchaseButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purchaseButton");
                    shoppingPurchaseButton3 = null;
                }
                shoppingPurchaseButton3.LJIIIZ(c0dpi);
                ShoppingPurchaseButton shoppingPurchaseButton4 = c0dpy.b;
                if (shoppingPurchaseButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purchaseButton");
                    shoppingPurchaseButton4 = null;
                }
                for (View view : ViewKt.getChildren(shoppingPurchaseButton4.d)) {
                    if (view instanceof C0BPW) {
                        C0BPW c0bpw = (C0BPW) view;
                        View view2 = c0bpw.a;
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        layoutParams.height = C357840Dtj.LIZIZ(44);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                        View view3 = c0bpw.b;
                        if (view3 != null) {
                            view3.setBackgroundResource(R.drawable.__res_0x7f085abf);
                        }
                    }
                }
                List<BuyButtonComponent> list = c0dpi.LIZ;
                if (list != null && (buyButtonComponent = (BuyButtonComponent) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (links = buyButtonComponent.getLinks()) != null && (h5Url = links.getH5Url()) != null) {
                    boolValueOf = Boolean.valueOf(C337620D5h.LIZJ(h5Url));
                } else {
                    boolValueOf = null;
                }
                c0dpy.c = boolValueOf;
            }
            C0DPY c0dpy2 = (C0DPY) aObjectS147S0100000_7.l0;
            if (purchaseButtonVO == null) {
                c0dpy2.getClass();
            } else {
                TextView textView = (TextView) c0dpy2.getQuery().find(R.id._1t3_res_0x7f0ab4ea).view();
                String mpV2DiscountTip = purchaseButtonVO.getMpV2DiscountTip();
                if (mpV2DiscountTip != null && mpV2DiscountTip.length() != 0) {
                    textView.setVisibility(0);
                    MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = c0dpy2.a;
                    if (matchPurchaseGroupViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        matchPurchaseGroupViewModel2 = null;
                    }
                    if (matchPurchaseGroupViewModel2.al1()) {
                        str = "middle_page_yellowbar_show";
                    } else {
                        str = "livesdk_middle_page_yellowbar_show";
                    }
                    new C0DBG(str) { // from class: X.0DPQ
                        public static final /* synthetic */ int d = 0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(str);
                            Intrinsics.checkNotNullParameter(str, "eventName");
                        }
                    }.post(null, null);
                } else {
                    textView.setVisibility(8);
                }
                textView.setText(purchaseButtonVO.getMpV2DiscountTip());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0dpy2.getQuery().find(R.id.p_y_res_0x7f0a6c56).view(), new ACListenerS44S0100000_7(c0dpy2, 14));
                ((PriceView) c0dpy2.getQuery().find(R.id.u_g_res_0x7f0a8b3e).view()).updatePrice(new ALambdaS891S0100000_7(purchaseButtonVO, 76));
            }
        } else {
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = ((C0DPY) aObjectS147S0100000_7.l0).a;
            if (matchPurchaseGroupViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel3 = null;
            }
            String entranceInfo2 = matchPurchaseGroupViewModel3.b.getEntranceInfo();
            Intrinsics.checkNotNullParameter(entranceInfo2, "entranceInfo");
            if (purchaseButtonVO != null) {
                C0DPI c0dpi2 = new C0DPI(purchaseButtonVO.getButtonComponent(), MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_info", entranceInfo2)), 30);
                C0DPY c0dpy3 = (C0DPY) aObjectS147S0100000_7.l0;
                ShoppingPurchaseButton shoppingPurchaseButton5 = c0dpy3.b;
                if (shoppingPurchaseButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purchaseButton");
                    shoppingPurchaseButton5 = null;
                }
                shoppingPurchaseButton5.LJIIJ();
                ShoppingPurchaseButton shoppingPurchaseButton6 = c0dpy3.b;
                if (shoppingPurchaseButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purchaseButton");
                } else {
                    shoppingPurchaseButton = shoppingPurchaseButton6;
                }
                shoppingPurchaseButton.LJIIIZ(c0dpi2);
            }
        }
        ((C0DPY) aObjectS147S0100000_7.l0).getClass();
        C0E5M c0e5m = C0E5M.LIZ;
        MatchPurchaseHelper.LIZ.getClass();
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(MatchPurchaseHelper.LIZIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_end");
        }
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(MatchPurchaseHelper.LIZIZ);
        if (interfaceC338530D8u2 != null) {
            interfaceC338530D8u2.report();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04f3  */
    /* JADX WARN: Type inference failed for: r2v21, types: [X.0Dem, android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView] */
    /* JADX WARN: Type inference failed for: r2v22, types: [X.0Dem] */
    /* JADX WARN: Type inference failed for: r2v23, types: [X.0Dem] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.08Sd, X.0Ded, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.0Df7] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$10(Y.AObjectS147S0100000_7 r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 1813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$10(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0427  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$14(Y.AObjectS147S0100000_7 r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS147S0100000_7.onChanged$14(Y.AObjectS147S0100000_7, java.lang.Object):void");
    }
}
