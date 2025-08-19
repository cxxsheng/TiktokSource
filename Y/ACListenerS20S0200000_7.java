package Y;

import X.AnonymousClass0424;
import X.C0CWP;
import X.C0CWZ;
import X.C0CYM;
import X.C0D0O;
import X.C0D4L;
import X.C0D93;
import X.C0D9W;
import X.C0DA5;
import X.C0DAQ;
import X.C0DC7;
import X.C0DCC;
import X.C0DDL;
import X.C0DE8;
import X.C0DF6;
import X.C0DHV;
import X.C0DIP;
import X.C0DK4;
import X.C0DK5;
import X.C0DKA;
import X.C0DKC;
import X.C0DPJ;
import X.C0DPK;
import X.C0DPP;
import X.C0E4R;
import X.C0E62;
import X.C0E6Y;
import X.C0XNL;
import X.C1EE3;
import X.C1EEM;
import X.C288070BAs;
import X.C320660Car;
import X.C321760Ccd;
import X.C322310CdW;
import X.C322370Cdc;
import X.C322400Cdf;
import X.C322830CeM;
import X.C322850CeO;
import X.C326700Ckb;
import X.C326810Ckm;
import X.C328180Cmz;
import X.C330100Cq5;
import X.C331280Crz;
import X.C331500CsL;
import X.C332170CtQ;
import X.C332790CuQ;
import X.C333600Cvj;
import X.C334190Cwg;
import X.C334960Cxv;
import X.C335420Cyf;
import X.C337300D4b;
import X.C337520D4x;
import X.C337620D5h;
import X.C338330D8a;
import X.C339330DBw;
import X.C340830DHq;
import X.C340840DHr;
import X.C340850DHs;
import X.C341290DJk;
import X.C341890DLs;
import X.C341900DLt;
import X.C342110DMo;
import X.C342200DMx;
import X.C342290DNg;
import X.C344180DUn;
import X.C344210DUq;
import X.C352500Dl7;
import X.C352880Dlj;
import X.C357840Dtj;
import X.C360400Dxr;
import X.C610000NpT;
import X.InterfaceC321340Cbx;
import X.InterfaceC321780Ccf;
import X.InterfaceC321930Ccu;
import X.InterfaceC331340Cs5;
import X.InterfaceC352640DlL;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.promotion.CommentTagInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStoreEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTagDialog;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesComponent;
import com.bytedance.android.shopping.anchorv4.bottom.EnterShopMeta;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent;
import com.bytedance.android.shopping.anchorv4.containers.FullScreenGalleryDialogActivity;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.business.VideoHolderItem;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.BaseGalleryCallback;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant.TabClickType;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.android.shopping.buynow.controller.BuyNowElevatorGuideController;
import com.bytedance.android.shopping.buynow.widgets.BuyNowErrorView;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.productcard.doublefeedproductcard.view.DoubleFeedFlowProductCardView;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.view.InnerFeedPageRightWidget;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedListStyleCardViewModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardCartInfo;
import com.bytedance.android.shopping.inflow.product.model.FeedCardExtra;
import com.bytedance.android.shopping.inflow.promo.PromoListStyleProductFeedFragment;
import com.bytedance.android.shopping.inflow.promo.PromoProductFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeListStyleFeedFragment;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.ECCartLoadingView;
import com.bytedance.android.shopping.searchsimilar.model.SimilarProductParam;
import com.bytedance.android.shopping.searchsimilar.view.SimilarProductFeedbackView;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.bdp.app.miniapp.se.debug.ProjectSettingsActivity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.widget.ECAgreeGuide;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductFeedbackView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedShoppingVideoCardView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ACListenerS20S0200000_7 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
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

    public static final void onClick$0(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$0(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$1(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$10(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$10(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$11(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$11(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$12(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$12(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$13(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$13(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$14(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$14(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$15(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$15(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$16(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$16(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$17(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$17(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$18(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$18(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$19(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$19(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$2(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$2(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$20(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$20(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$21(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$21(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$22(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$22(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$23(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$23(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$24(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$24(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$25(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$25(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$26(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$26(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$27(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$27(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$28(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$28(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$29(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$29(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$3(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$3(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$30(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$30(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$31(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$31(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$32(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$32(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$33(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$33(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$34(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$34(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$35(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$35(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$36(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$36(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$37(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$37(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$38(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$38(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$39(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$39(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$4(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$4(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$40(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$40(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$41(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$41(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$42(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$42(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$43(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$43(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$44(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$44(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$45(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$45(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$46(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$46(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$47(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$47(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$48(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$48(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$5(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$5(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$6(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$6(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$7(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$7(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$8(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$8(aCListenerS20S0200000_7, view);
        }
    }

    public static final void onClick$9(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS20S0200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0200000_7.class.getName());
            LIZ$9(aCListenerS20S0200000_7, view);
        }
    }

    public static void LIZ$29(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9107.d72361", Boolean.TRUE);
        btmItemBuilder.withView((View) aCListenerS20S0200000_7.l0);
        InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = ((PromoListStyleProductFeedFragment) aCListenerS20S0200000_7.l1).uV();
        if (inFeedListStyleCardViewModelUV != null) {
            inFeedListStyleCardViewModelUV.Yk1(btmItemBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro131.PromoListStyleProductFeedFragment$initView$3$1", "com_bytedance_android_shopping_inflow_promo_PromoListStyleProductFeedFragment$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9107.d72361", Boolean.TRUE);
        btmItemBuilder.withView((View) aCListenerS20S0200000_7.l0);
        ((ThemeFeedFragment) aCListenerS20S0200000_7.l1).uV().Zk1(btmItemBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ThemeFeedFragment$initView$4$1", "com_bytedance_android_shopping_inflow_theme_ThemeFeedFragment$initView$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9107.d72361", Boolean.TRUE);
        btmItemBuilder.withView((View) aCListenerS20S0200000_7.l0);
        ((ThemeListStyleFeedFragment) aCListenerS20S0200000_7.l1).uV().Yk1(btmItemBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ThemeListStyleFeedFragment$initView$3$1", "com_bytedance_android_shopping_inflow_theme_ThemeListStyleFeedFragment$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        DoubleFeedShoppingVideoCardView doubleFeedShoppingVideoCardView = (DoubleFeedShoppingVideoCardView) aCListenerS20S0200000_7.l0;
        SmartRouter.buildRoute((Context) aCListenerS20S0200000_7.l1, C344180DUn.LIZIZ(doubleFeedShoppingVideoCardView.n, doubleFeedShoppingVideoCardView.j, true, doubleFeedShoppingVideoCardView.f9121m)).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedShoppingVideoCardView$3", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedShoppingVideoCardView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String strLJIILIIL;
        C0DHV c0dhvLJIIIIZZ;
        String strCreateBtmId;
        C0DHV c0dhvLJIIIIZZ2;
        Integer numValueOf;
        C0DHV c0dhvLJIIIIZZ3;
        C0DE8 c0de8 = (C0DE8) aCListenerS20S0200000_7.l0;
        String simpleName = null;
        if (c0de8 != null && (c0dhvLJIIIIZZ3 = c0de8.LJIIIIZZ()) != null) {
            strLJIILIIL = c0dhvLJIIIIZZ3.LJIILIIL();
        } else {
            strLJIILIIL = null;
        }
        C0DE8 c0de82 = (C0DE8) aCListenerS20S0200000_7.l0;
        if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LJIIZILJ() == 12 && strLJIILIIL != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            C0DE8 c0de83 = (C0DE8) aCListenerS20S0200000_7.l0;
            C0DK4 c0dk4 = (C0DK4) aCListenerS20S0200000_7.l1;
            c0dk4.getClass();
            if (c0de83 != null && (c0dhvLJIIIIZZ2 = c0de83.LJIIIIZZ()) != null && (numValueOf = Integer.valueOf(c0dhvLJIIIIZZ2.LJIIZILJ())) != null && numValueOf.intValue() == 12) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7365.c2695.d3104", Boolean.TRUE);
                btmItemBuilder.withView(c0dk4);
                strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            } else {
                strCreateBtmId = null;
            }
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(c0de83, "coupon", null, null, bool, null, strCreateBtmId);
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via((View) aCListenerS20S0200000_7.l1);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            ECRouterService.INSTANCE.openSchema(view.getContext(), C0DA5.LIZ(strLJIILIIL, btmSDK2.createJumpSourceBtmToken("c870003.d993139", pageFinderVia, null)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.cou24.CouponNodeViewStyleCouponDivert$bindDataInternal$4", "com_bytedance_android_shopping_feed_resourcecard_view_coupon_divert_CouponNodeViewStyleCouponDivert$bindDataInternal$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DKA c0dkaLIZJ;
        C0DE8 anchorInflowFeedItem = ((C0DK5) aCListenerS20S0200000_7.l0).getAnchorInflowFeedItem();
        if (anchorInflowFeedItem != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(anchorInflowFeedItem, "others", null, null, bool, null, null);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) aCListenerS20S0200000_7.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c870003.d993139", pageFinderVia, null);
        C0DKC headerNode = ((C0DK5) aCListenerS20S0200000_7.l0).getHeaderNode();
        if (headerNode != null && (c0dkaLIZJ = headerNode.LIZJ()) != null) {
            ECRouterService.INSTANCE.openSchema((Context) aCListenerS20S0200000_7.l1, C0DA5.LIZ(c0dkaLIZJ.LIZJ(), strCreateJumpSourceBtmToken));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.cou24.HeaderNodeViewStyleCouponDivert$1", "com_bytedance_android_shopping_feed_resourcecard_view_coupon_divert_HeaderNodeViewStyleCouponDivert$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C331280Crz c331280Crz = ((TabIndicator) aCListenerS20S0200000_7.l0).LIZJ;
        String str = ((C332790CuQ) aCListenerS20S0200000_7.l1).LIZLLL;
        c331280Crz.getClass();
        if (str == null) {
            str = "";
        }
        C331280Crz.LIZLLL(c331280Crz, "pdp_module_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", str)), null, "a1.b34986.c442582.d324529", 28);
        ((TabIndicator) aCListenerS20S0200000_7.l0).LIZIZ.invoke(Integer.valueOf(((C332790CuQ) aCListenerS20S0200000_7.l1).LIZ));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.w.TabIndicator$setup$7$1$1", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_widget_TabIndicator$setup$7$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ((C331500CsL) aCListenerS20S0200000_7.l0).b = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout((AnonymousClass0424) aCListenerS20S0200000_7.l1);
        ((C331500CsL) aCListenerS20S0200000_7.l0).LJIIJJI();
        String simpleName = null;
        ((C331500CsL) aCListenerS20S0200000_7.l0).a.getLogAbility().LJI(TabClickType.TYPE_EXPAND.getType(), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.pen1.FoldableTabIndicatorLayout$update$1$2$1", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_pendant_FoldableTabIndicatorLayout$update$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        InterfaceC352640DlL interfaceC352640DlL;
        String simpleName;
        BuyNowErrorView buyNowErrorView = (BuyNowErrorView) aCListenerS20S0200000_7.l0;
        String strLIZ = ((C352500Dl7) aCListenerS20S0200000_7.l1).LIZ();
        Integer numLIZJ = ((C352500Dl7) aCListenerS20S0200000_7.l1).LIZJ();
        buyNowErrorView.getClass();
        if (Intrinsics.areEqual(strLIZ, "refresh")) {
            if (C337620D5h.LJII(buyNowErrorView.c) <= 0) {
                buyNowErrorView.c = Long.valueOf(System.currentTimeMillis());
            }
            if (C337620D5h.LJI(numLIZJ) > 0) {
                if (C337620D5h.LJII(Long.valueOf(System.currentTimeMillis() - C337620D5h.LJII(buyNowErrorView.c))) <= C337620D5h.LJI(numLIZJ)) {
                    InterfaceC352640DlL interfaceC352640DlL2 = buyNowErrorView.b;
                    if (interfaceC352640DlL2 != null) {
                        interfaceC352640DlL2.LIZJ();
                    }
                } else {
                    InterfaceC352640DlL interfaceC352640DlL3 = buyNowErrorView.b;
                    if (interfaceC352640DlL3 != null) {
                        interfaceC352640DlL3.LIZ();
                    }
                    buyNowErrorView.c = 0L;
                }
            } else {
                InterfaceC352640DlL interfaceC352640DlL4 = buyNowErrorView.b;
                if (interfaceC352640DlL4 != null) {
                    interfaceC352640DlL4.LIZ();
                }
            }
        } else if (Intrinsics.areEqual(strLIZ, "return") && (interfaceC352640DlL = buyNowErrorView.b) != null) {
            interfaceC352640DlL.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.wid.BuyNowErrorView$bindErrorForm$1", "com_bytedance_android_shopping_buynow_widgets_BuyNowErrorView$bindErrorForm$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DE8 c0de8 = (C0DE8) aCListenerS20S0200000_7.l0;
        if (c0de8 != null) {
            DoubleFeedFlowProductCardView doubleFeedFlowProductCardView = (DoubleFeedFlowProductCardView) aCListenerS20S0200000_7.l1;
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = doubleFeedFlowProductCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FeedProductEventTracker.LJIJJLI(feedProductEventTracker, context, c0de8, "pic", null, false, null, 120);
        }
        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
        C0DE8 c0de82 = (C0DE8) aCListenerS20S0200000_7.l0;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker2.getClass();
        FeedProductEventTracker.LJIIJJI(c0de82, "pic", null, null, bool, null, null);
        Context context2 = ((DoubleFeedFlowProductCardView) aCListenerS20S0200000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ProductFeedActionHelper.LJ(context2, (C0DE8) aCListenerS20S0200000_7.l0, "click", "click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro104.doublefeedproductcard.v.DoubleFeedFlowProductCardView$bind$3", "com_bytedance_android_shopping_feed_productcard_doublefeedproductcard_view_DoubleFeedFlowProductCardView$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DE8 c0de8 = (C0DE8) aCListenerS20S0200000_7.l0;
        if (c0de8 != null) {
            DoubleFeedFlowProductCardView doubleFeedFlowProductCardView = (DoubleFeedFlowProductCardView) aCListenerS20S0200000_7.l1;
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = doubleFeedFlowProductCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FeedProductEventTracker.LJIJJLI(feedProductEventTracker, context, c0de8, "blank", null, false, null, 120);
        }
        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
        C0DE8 c0de82 = (C0DE8) aCListenerS20S0200000_7.l0;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker2.getClass();
        FeedProductEventTracker.LJIIJJI(c0de82, "blank", null, null, bool, null, null);
        Context context2 = ((DoubleFeedFlowProductCardView) aCListenerS20S0200000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ProductFeedActionHelper.LJ(context2, (C0DE8) aCListenerS20S0200000_7.l0, "click", "click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro104.doublefeedproductcard.v.DoubleFeedFlowProductCardView$bind$4", "com_bytedance_android_shopping_feed_productcard_doublefeedproductcard_view_DoubleFeedFlowProductCardView$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String productId;
        String link;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        aCListenerS20S0200000_7.getClass();
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Promotion promotion = ((C0DCC) aCListenerS20S0200000_7.l0).getPromotion();
        Promotion promotion2 = ((C0DCC) aCListenerS20S0200000_7.l0).getPromotion();
        String simpleName = null;
        if (promotion2 != null && (promotionInfo = promotion2.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        C0DE8 c0de8 = (C0DE8) aCListenerS20S0200000_7.l1;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de8, "pic", productId, promotion, bool, null, null);
        Promotion promotion3 = ((C0DCC) aCListenerS20S0200000_7.l0).getPromotion();
        if (promotion3 != null && (link = promotion3.getLink()) != null) {
            ECRouterService.INSTANCE.openSchema(((C0DCC) aCListenerS20S0200000_7.l0).getContext(), link);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.RowPanelViewStyle67$bind$1$1", "com_bytedance_android_shopping_feed_resourcecard_view_RowPanelViewStyle67$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        C0DHV c0dhvLJIIIIZZ;
        Integer numValueOf;
        String strLIZ;
        String id;
        Integer numValueOf2;
        Promotion promotionLJFF;
        C0CYM c0cymLJI;
        C0DKA c0dkaLIZJ;
        C0DKC headerNode = ((C340840DHr) aCListenerS20S0200000_7.l0).getHeaderNode();
        if (headerNode != null && (c0dkaLIZJ = headerNode.LIZJ()) != null) {
            ECRouterService.INSTANCE.openSchema((Context) aCListenerS20S0200000_7.l1, c0dkaLIZJ.LIZJ());
        }
        C0DE8 anchorInflowFeedItem = ((C340840DHr) aCListenerS20S0200000_7.l0).getAnchorInflowFeedItem();
        if (anchorInflowFeedItem != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(anchorInflowFeedItem, "rank_entrance", null, null, bool, null, null);
        }
        C0DE8 anchorInflowFeedItem2 = ((C340840DHr) aCListenerS20S0200000_7.l0).getAnchorInflowFeedItem();
        String simpleName = null;
        if (anchorInflowFeedItem2 != null && (c0dhvLJIIIIZZ = anchorInflowFeedItem2.LJIIIIZZ()) != null && (numValueOf = Integer.valueOf(c0dhvLJIIIIZZ.LJIIZILJ())) != null && numValueOf.intValue() == 2) {
            C0DDL c0ddl = new C0DDL();
            C340840DHr c340840DHr = (C340840DHr) aCListenerS20S0200000_7.l0;
            c0ddl.a = "product_flow_page";
            C0DE8 anchorInflowFeedItem3 = c340840DHr.getAnchorInflowFeedItem();
            if (anchorInflowFeedItem3 != null && (c0cymLJI = anchorInflowFeedItem3.LJI()) != null) {
                strLIZ = c0cymLJI.LIZ();
            } else {
                strLIZ = null;
            }
            c0ddl.k = strLIZ;
            C0DE8 anchorInflowFeedItem4 = c340840DHr.getAnchorInflowFeedItem();
            if (anchorInflowFeedItem4 != null && (promotionLJFF = anchorInflowFeedItem4.LJFF()) != null) {
                id = promotionLJFF.getId();
            } else {
                id = null;
            }
            c0ddl.l = id;
            C0DE8 anchorInflowFeedItem5 = c340840DHr.getAnchorInflowFeedItem();
            if (anchorInflowFeedItem5 != null) {
                numValueOf2 = Integer.valueOf(anchorInflowFeedItem5.LJIL);
            } else {
                numValueOf2 = null;
            }
            c0ddl.c = String.valueOf(numValueOf2);
            c0ddl.post(null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.HeaderNodeViewStyle1$1", "com_bytedance_android_shopping_feed_resourcecard_view_HeaderNodeViewStyle1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DKA c0dkaLIZJ;
        C0DKC headerNode = ((C340830DHq) aCListenerS20S0200000_7.l0).getHeaderNode();
        if (headerNode != null && (c0dkaLIZJ = headerNode.LIZJ()) != null) {
            ECRouterService.INSTANCE.openSchema((Context) aCListenerS20S0200000_7.l1, c0dkaLIZJ.LIZJ());
        }
        C0DE8 anchorInflowFeedItem = ((C340830DHq) aCListenerS20S0200000_7.l0).getAnchorInflowFeedItem();
        if (anchorInflowFeedItem != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(anchorInflowFeedItem, "button", null, null, bool, null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.HeaderNodeViewStyle4$1", "com_bytedance_android_shopping_feed_resourcecard_view_HeaderNodeViewStyle4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DKA c0dkaLIZJ;
        C0DE8 anchorInflowFeedItem = ((C340850DHs) aCListenerS20S0200000_7.l0).getAnchorInflowFeedItem();
        if (anchorInflowFeedItem != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(anchorInflowFeedItem, "button", null, null, bool, null, null);
        }
        C0DKC headerNode = ((C340850DHs) aCListenerS20S0200000_7.l0).getHeaderNode();
        if (headerNode != null && (c0dkaLIZJ = headerNode.LIZJ()) != null) {
            ECRouterService.INSTANCE.openSchema((Context) aCListenerS20S0200000_7.l1, c0dkaLIZJ.LIZJ());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.HeaderNodeViewStyle67$1", "com_bytedance_android_shopping_feed_resourcecard_view_HeaderNodeViewStyle67$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String cartUrl;
        PromotionProductStruct currentPromotion;
        PromotionProductExtraStruct extraInfo;
        aCListenerS20S0200000_7.getClass();
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((InnerFeedPageRightWidget) aCListenerS20S0200000_7.l0).getContext();
        AnchorV3Param anchorV3ParamAl1 = ((ProductFeedViewModel) aCListenerS20S0200000_7.l1).al1();
        String simpleName = null;
        if (anchorV3ParamAl1 != null && (currentPromotion = anchorV3ParamAl1.getCurrentPromotion()) != null && (extraInfo = currentPromotion.getExtraInfo()) != null) {
            cartUrl = extraInfo.getCartUrl();
        } else {
            cartUrl = null;
        }
        eCRouterService.openSchema(context, cartUrl);
        Context context2 = ((InnerFeedPageRightWidget) aCListenerS20S0200000_7.l0).getContext();
        if (context2 != null) {
            FeedProductEventTracker.LJIIJ(FeedProductEventTracker.LIZ, context2, null, null, 14);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InnerFeedPageRightWidget$bind$1", "com_bytedance_android_shopping_feed_view_InnerFeedPageRightWidget$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        aCListenerS20S0200000_7.getClass();
        Single.fromCallable(new ACallableS46S0300000_7(2, (Context) aCListenerS20S0200000_7.l0, (C341890DLs) aCListenerS20S0200000_7.l1, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        C341890DLs c341890DLs = (C341890DLs) aCListenerS20S0200000_7.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c341890DLs.a, c341890DLs);
        String simpleName = null;
        QmiHandler.removeCallbacksAndMessages2(c341890DLs.q, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowBenefitBannerView$2", "com_bytedance_android_shopping_feed_view_InflowBenefitBannerView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        Single.fromCallable(new ACallableS46S0300000_7(2, (Context) aCListenerS20S0200000_7.l0, (C341900DLt) aCListenerS20S0200000_7.l1, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        C341900DLt c341900DLt = (C341900DLt) aCListenerS20S0200000_7.l1;
        c341900DLt.getClass();
        ExtensionsKt.gone(c341900DLt);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowRedPacketView$2", "com_bytedance_android_shopping_feed_view_InflowRedPacketView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DE8 c0de8 = ((C339330DBw) aCListenerS20S0200000_7.l0).d;
        if (c0de8 != null) {
            FeedProductEventTracker.LJIJJLI(FeedProductEventTracker.LIZ, (Context) aCListenerS20S0200000_7.l1, c0de8, "pic", null, false, null, 120);
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de82 = ((C339330DBw) aCListenerS20S0200000_7.l0).d;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de82, "pic", null, null, bool, null, null);
        ProductFeedActionHelper.LJ((Context) aCListenerS20S0200000_7.l1, ((C339330DBw) aCListenerS20S0200000_7.l0).d, "click", "click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.FlowTinyProductCard$1", "com_bytedance_android_shopping_feed_widget_FlowTinyProductCard$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DE8 c0de8 = ((C339330DBw) aCListenerS20S0200000_7.l0).d;
        if (c0de8 != null) {
            FeedProductEventTracker.LJIJJLI(FeedProductEventTracker.LIZ, (Context) aCListenerS20S0200000_7.l1, c0de8, "blank", null, false, null, 120);
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de82 = ((C339330DBw) aCListenerS20S0200000_7.l0).d;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de82, "blank", null, null, bool, null, null);
        ProductFeedActionHelper.LJ((Context) aCListenerS20S0200000_7.l1, ((C339330DBw) aCListenerS20S0200000_7.l0).d, "click", "click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.FlowTinyProductCard$2", "com_bytedance_android_shopping_feed_widget_FlowTinyProductCard$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        String schema;
        String id;
        TopicItemInfo topicItemInfo = ((C0DIP) aCListenerS20S0200000_7.l0).d;
        String simpleName = null;
        if (topicItemInfo != null && (schema = topicItemInfo.getSchema()) != null) {
            Context context = (Context) aCListenerS20S0200000_7.l1;
            C0DIP c0dip = (C0DIP) aCListenerS20S0200000_7.l0;
            TopicItemInfo topicItemInfo2 = c0dip.d;
            if (topicItemInfo2 != null) {
                id = topicItemInfo2.getId();
            } else {
                id = null;
            }
            C0DC7.LIZIZ(context, schema, id, c0dip.e, c0dip.f, c0dip.g);
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context2 = (Context) aCListenerS20S0200000_7.l1;
        TopicItemInfo topicItemInfo3 = ((C0DIP) aCListenerS20S0200000_7.l0).d;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIJIIJIL(context2, "label_click", topicItemInfo3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ProductTopicItemView$1", "com_bytedance_android_shopping_feed_widget_ProductTopicItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        aCListenerS20S0200000_7.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7365.c686480.d42999", null);
        btmItemBuilder.withView(((C288070BAs) aCListenerS20S0200000_7.l0).a);
        btmSDK.willJumpToNextPage(btmItemBuilder.build());
        Intrinsics.checkNotNull(view);
        ProductFeedActionHelper.LJII(view, (C0DE8) aCListenerS20S0200000_7.l1, null, null, null, null, 124);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS20S0200000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.SoldOutMainProductCard$bind$2", "com_bytedance_android_shopping_feed_widget_SoldOutMainProductCard$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) aCListenerS20S0200000_7.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        final String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1.b8094.c86220.d94403", pageFinderVia, null);
        final Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            final C333600Cvj c333600Cvj = (C333600Cvj) aCListenerS20S0200000_7.l1;
            ECFrescoService eCFrescoService = ECFrescoService.INSTANCE;
            String str = c333600Cvj.c;
            if (str == null) {
                str = "";
            }
            eCFrescoService.downloadImageToCache(currentActivity, str, new DownloadImageToCacheCallback() { // from class: X.0Cvk
                @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                public final void onError(String str2) {
                }

                @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                public final void onFinish(String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    String str2 = c333600Cvj.f;
                    if (str2 != null) {
                        String str3 = strCreateJumpSourceBtmToken;
                        Activity activity = currentActivity;
                        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
                        builderBuildUpon.appendQueryParameter("file_path", path);
                        AnchorV4DataManager.LIZ.getClass();
                        builderBuildUpon.appendQueryParameter("identifier", AnchorV4DataManager.LJ);
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        String string = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        eCRouterService.openAllSchema(C0D0O.LIZLLL(string, str3), activity);
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.gallery2.PhotoWithBtnVH$1", "com_bytedance_android_shopping_gallery2_PhotoWithBtnVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS20S0200000_7 r5, android.view.View r6) {
        /*
            java.lang.Object r1 = r5.l0
            X.0Ded r1 = (X.C348480Ded) r1
            boolean r0 = r1.b
            r4 = 0
            if (r0 == 0) goto L83
            java.lang.Object r0 = r5.l1
            X.0Df7 r0 = (X.C348780Df7) r0
            boolean r0 = r0.LJ
            if (r0 == 0) goto L83
            X.0Df7 r0 = r1.i
            r3 = 0
            if (r0 == 0) goto L5c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZ
            java.lang.Object r0 = r5.l1
            X.0Df7 r0 = (X.C348780Df7) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r5.l0
            X.0Ded r0 = (X.C348480Ded) r0
            r0.i = r4
            r0.j = r3
            r0.LJ(r4)
        L32:
            java.lang.Object r0 = r5.l0
            X.0Ded r0 = (X.C348480Ded) r0
            X.0Dfc r0 = r0.f1523m
            if (r0 == 0) goto L3d
            r0.LIZ()
        L3d:
            java.lang.Object r0 = r5.l0
            X.0Ded r0 = (X.C348480Ded) r0
            X.0Dfc r2 = r0.f1523m
            if (r2 == 0) goto L4c
            int r1 = r0.l
            X.0Df7 r0 = r0.i
            r2.LIZLLL(r1, r0, r3)
        L4c:
            java.lang.Object r1 = r5.l0
            X.0Ded r1 = (X.C348480Ded) r1
            X.0Df7 r0 = r1.i
            if (r0 == 0) goto L83
            X.0Dfc r0 = r1.f1523m
            if (r0 == 0) goto L83
            r0.LIZIZ()
            goto L83
        L5c:
            java.lang.Object r2 = r5.l1
            X.0Df7 r2 = (X.C348780Df7) r2
            boolean r0 = r2.LJ
            if (r0 == 0) goto L32
            java.lang.Object r1 = r5.l0
            X.0Ded r1 = (X.C348480Ded) r1
            r1.i = r2
            r0 = 1
            r1.j = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = r2.LIZ
            r1.LJ(r0)
            java.lang.Object r0 = r5.l0
            X.0Ded r0 = (X.C348480Ded) r0
            X.0Dfc r1 = r0.f1523m
            if (r1 == 0) goto L32
            int r0 = r0.l
            r1.LIZJ(r0)
            goto L32
        L83:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto Ldb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto Ldb
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lcf
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcf
            r2.<init>()     // Catch: java.lang.Exception -> Lcf
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lcf
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lcf
            r2.append(r0)     // Catch: java.lang.Exception -> Lcf
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lcf
            if (r6 == 0) goto Lbc
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lcf
        Lbc:
            r2.append(r4)     // Catch: java.lang.Exception -> Lcf
            r2.append(r1)     // Catch: java.lang.Exception -> Lcf
            r2.append(r3)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lcf
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lcf
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lcf
            return
        Lcf:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.com.im.sk.v.SpecItemLayout$setSpecItemInfo$3"
            java.lang.String r2 = "com_bytedance_android_ec_common_impl_sku_view_SpecItemLayout$setSpecItemInfo$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS20S0200000_7.LIZ$3(Y.ACListenerS20S0200000_7, android.view.View):void");
    }

    public static void LIZ$30(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        FeedCard feedCard;
        String cartUrl;
        Map<String, ? extends Object> eventParams;
        String originLogExtra;
        Activity activity;
        FeedCardCartInfo cartInfo;
        aCListenerS20S0200000_7.getClass();
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9107.d72361", Boolean.TRUE);
        btmItemBuilder.withView((View) aCListenerS20S0200000_7.l0);
        InFeedCardViewModel inFeedCardViewModelUV = ((PromoProductFeedFragment) aCListenerS20S0200000_7.l1).uV();
        List list = (List) inFeedCardViewModelUV.g.getValue();
        String simpleName = null;
        if (list != null && (feedCard = (FeedCard) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            FeedCardExtra extra = feedCard.getExtra();
            if (extra != null && (cartInfo = extra.getCartInfo()) != null) {
                cartUrl = cartInfo.getCartUrl();
            } else {
                cartUrl = null;
            }
            if (cartUrl != null && cartUrl.length() != 0) {
                Uri uri = Uri.parse(cartUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Uri uriLJ = C342290DNg.LJ(uri, btmItemBuilder);
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                InFeedCardActionHelper inFeedCardActionHelper = inFeedCardViewModelUV.c;
                if (inFeedCardActionHelper != null) {
                    activity = inFeedCardActionHelper.b;
                } else {
                    activity = null;
                }
                eCRouterService.openSchema(activity, uriLJ.toString());
            }
            C342200DMx c342200DMx = inFeedCardViewModelUV.d;
            if (c342200DMx != null && (eventParams = c342200DMx.getEventParams()) != null) {
                C342200DMx c342200DMx2 = inFeedCardViewModelUV.d;
                if (c342200DMx2 != null) {
                    Pair<String, ? extends Object>[] pairArr = new Pair[1];
                    InFeedParams inFeedParams = inFeedCardViewModelUV.b;
                    if (inFeedParams == null || (originLogExtra = inFeedParams.getOriginLogExtra()) == null) {
                        originLogExtra = "";
                    }
                    pairArr[0] = TuplesKt.to("label_info", originLogExtra);
                    c342200DMx2.LIZ(pairArr);
                }
                C342200DMx c342200DMx3 = inFeedCardViewModelUV.d;
                if (c342200DMx3 != null) {
                    c342200DMx3.LJIIJ(0, btmItemBuilder);
                }
                C342200DMx c342200DMx4 = inFeedCardViewModelUV.d;
                if (c342200DMx4 != null) {
                    c342200DMx4.LIZJ(eventParams);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro131.PromoProductFeedFragment$initView$3$1", "com_bytedance_android_shopping_inflow_promo_PromoProductFeedFragment$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        ((CartBackToTopBtnManageComponent) aCListenerS20S0200000_7.l0).LIZ.LIZ.Zk1("cart_list_tab_click", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", "back_to_top_button")));
        ExtensionsKt.gone((View) aCListenerS20S0200000_7.l1);
        CartBodyComponent cartBodyComponent = (CartBodyComponent) ((CartBackToTopBtnManageComponent) aCListenerS20S0200000_7.l0).LIZLLL.getValue();
        if (cartBodyComponent != null) {
            cartBodyComponent.LJIIZILJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.com7.CartBackToTopBtnManageComponent$onCreate$1$1", "com_bytedance_android_shopping_new_cart_components_CartBackToTopBtnManageComponent$onCreate$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        DialogFragment dialogFragment;
        NewCartActivity newCartActivity;
        CartViewModel cartViewModel = ((ECCartLoadingView) aCListenerS20S0200000_7.l0).getCartObjectContainer().LIZ;
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJI(cartViewModel, "LOADING_VIEW_EXIT", "", MapsKt__MapsKt.emptyMap());
        Context context = ((View) aCListenerS20S0200000_7.l1).getContext();
        String simpleName = null;
        if ((context instanceof NewCartActivity) && (newCartActivity = (NewCartActivity) context) != null) {
            newCartActivity.finish();
        }
        Fragment fragment = ((ECCartLoadingView) aCListenerS20S0200000_7.l0).getCartObjectContainer().LIZJ;
        if ((fragment instanceof CartDialogFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.ECCartLoadingView$initBar$1$1", "com_bytedance_android_shopping_new_cart_widgets_ECCartLoadingView$initBar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        C0DPP c0dpp = ((C0DPK) aCListenerS20S0200000_7.l0).c;
        if (c0dpp != null) {
            c0dpp.LIZJ();
        }
        if (Intrinsics.areEqual(((ClickButtonParam) aCListenerS20S0200000_7.l1).getEnterFrom(), "product_detail")) {
            C0DPP c0dpp2 = ((C0DPK) aCListenerS20S0200000_7.l0).c;
            if (c0dpp2 != null) {
                c0dpp2.LIZ();
            }
        } else {
            C0DPK c0dpk = (C0DPK) aCListenerS20S0200000_7.l0;
            C0DPJ c0dpj = c0dpk.a;
            String str = c0dpk.b.LIZJ;
            Pair[] pairArr = new Pair[1];
            String enterFrom = ((ClickButtonParam) aCListenerS20S0200000_7.l1).getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            pairArr[0] = TuplesKt.to("source_3d", enterFrom);
            c0dpj.LIZIZ(str, MapsKt__MapsKt.hashMapOf(pairArr), MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_info", ((ClickButtonParam) aCListenerS20S0200000_7.l1).getEntranceInfo())));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.w.buy2.ShoppingPurchaseButtonPresenter$refreshButton$1", "com_bytedance_android_shopping_widget_buybutton_ShoppingPurchaseButtonPresenter$refreshButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws Throwable {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        AlertDialog.Builder builder = new AlertDialog.Builder((ProjectSettingsActivity) aCListenerS20S0200000_7.l1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aCListenerS20S0200000_7.l0, R.layout.__res_0x7f0d24ce, ((ProjectSettingsActivity) aCListenerS20S0200000_7.l1).a, false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder.setTitle("clear sp file").setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).setMessage("pleas input the sp name").setPositiveButton("delete", new ACListenerS246S0200000_11(aCListenerS20S0200000_7, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0)).setNegativeButton("cancel", new DialogInterface.OnClickListener() { // from class: X.0Dbm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                BdpLogger.d("ProjectSettingsActivity", "clear sp dialog click cancel");
            }
        }));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.ProjectSettingsActivity$21", "com_bytedance_bdp_app_miniapp_se_debug_ProjectSettingsActivity$21_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS20S0200000_7 aCListenerS20S0200000_7, final View view) {
        aCListenerS20S0200000_7.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0DOQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        Context context = ((ECAgreeGuide) aCListenerS20S0200000_7.l1).getContext();
        Object obj = "aweme://webview/?url=https%3A%2F%2Fschool.jinritemai.com%2Fdoudian%2Fweb%2Farticle%2FaHyhYTmN5whH&trans_status_bar=0&use_webview_title=1&nav_bar_color=%23161823FF&title_color=%23FFFFFFFF&status_bar_bg_color=%23161823FF&status_font_mode=light&disable_pia=true";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_detail_text", String.class, "aweme://webview/?url=https%3A%2F%2Fschool.jinritemai.com%2Fdoudian%2Fweb%2Farticle%2FaHyhYTmN5whH&trans_status_bar=0&use_webview_title=1&nav_bar_color=%23161823FF&title_color=%23FFFFFFFF&status_bar_bg_color=%23161823FF&status_font_mode=light&disable_pia=true", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.sch25", "getCOMMERCE_LLM_SHOPPING_GUIDE_DETAIL_TEXT", "java/lang/Exception", ProfileManager.VERSION);
        }
        SmartRouter.buildRoute(context, (String) obj).open();
        Function0<Unit> function0 = ((ECAgreeGuide) aCListenerS20S0200000_7.l1).a;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS20S0200000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ass1.w.ECAgreeGuide$special$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_commerce_sdk_assistant_widget_ECAgreeGuide$special$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String simpleName;
        aCListenerS20S0200000_7.getClass();
        CommentTagInfo ec_comment_rank_dialog_info = ECSettingKeys.getEC_COMMENT_RANK_DIALOG_INFO();
        if (ec_comment_rank_dialog_info != null) {
            Context context = (Context) aCListenerS20S0200000_7.l1;
            CommentHeaderView commentHeaderView = (CommentHeaderView) aCListenerS20S0200000_7.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommentTagDialog(context, commentHeaderView.s, commentHeaderView.r, ec_comment_rank_dialog_info, "2"));
        }
        ((CommentHeaderView) aCListenerS20S0200000_7.l0).LIZJ("2", false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String string;
        aCListenerS20S0200000_7.getClass();
        Context context = (Context) aCListenerS20S0200000_7.l0;
        Integer num = ((C344210DUq) aCListenerS20S0200000_7.l1).g;
        String simpleName = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C344210DUq c344210DUq = (C344210DUq) aCListenerS20S0200000_7.l1;
        C1EEM.LJII(context, "click_similar_card", string, c344210DUq.h, c344210DUq.k, false);
        C344210DUq c344210DUq2 = (C344210DUq) aCListenerS20S0200000_7.l1;
        DoubleFeedViewModel doubleFeedViewModel = c344210DUq2.h;
        if (doubleFeedViewModel != null) {
            doubleFeedViewModel.q = true;
        }
        Aweme aweme = c344210DUq2.f;
        if (aweme != null) {
            Context context2 = (Context) aCListenerS20S0200000_7.l0;
            if (doubleFeedViewModel != null) {
                C1EE3.LIZ(context2, c344210DUq2.k, aweme, doubleFeedViewModel, c344210DUq2.j, c344210DUq2.i);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedEvaluationCardView$1", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedEvaluationCardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        String authorUid;
        Aweme aweme = ((C344210DUq) aCListenerS20S0200000_7.l0).f;
        String simpleName = null;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        SmartRouter.buildRoute((Context) aCListenerS20S0200000_7.l1, StringsKt__StringsJVMKt.replace$default("aweme://user/profile/#click_video_author_id", "#click_video_author_id", authorUid, false, 4, (Object) null)).open();
        Context context = (Context) aCListenerS20S0200000_7.l1;
        C344210DUq c344210DUq = (C344210DUq) aCListenerS20S0200000_7.l0;
        C1EEM.LIZLLL(context, c344210DUq.h, c344210DUq.k);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedEvaluationCardView$2", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedEvaluationCardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        boolean z;
        String string;
        DoubleFeedProductCardView doubleFeedProductCardView = (DoubleFeedProductCardView) aCListenerS20S0200000_7.l0;
        DoubleFeedProductFeedbackView doubleFeedProductFeedbackView = doubleFeedProductCardView.n;
        if (doubleFeedProductFeedbackView != null) {
            doubleFeedProductFeedbackView.LIZ(doubleFeedProductCardView);
        }
        DoubleFeedProductFeedbackView doubleFeedProductFeedbackView2 = ((DoubleFeedProductCardView) aCListenerS20S0200000_7.l0).n;
        if (doubleFeedProductFeedbackView2 != null && doubleFeedProductFeedbackView2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            DoubleFeedProductCardView doubleFeedProductCardView2 = (DoubleFeedProductCardView) aCListenerS20S0200000_7.l0;
            DoubleFeedProductFeedbackView doubleFeedProductFeedbackView3 = doubleFeedProductCardView2.n;
            if (doubleFeedProductFeedbackView3 != null) {
                doubleFeedProductFeedbackView3.LIZIZ(doubleFeedProductCardView2, false);
            }
        } else {
            DoubleFeedProductCardView doubleFeedProductCardView3 = (DoubleFeedProductCardView) aCListenerS20S0200000_7.l0;
            SmartRouter.buildRoute((Context) aCListenerS20S0200000_7.l1, C344180DUn.LIZIZ(doubleFeedProductCardView3.v, doubleFeedProductCardView3.q, false, null)).open();
            Context context = (Context) aCListenerS20S0200000_7.l1;
            Integer num = ((DoubleFeedProductCardView) aCListenerS20S0200000_7.l0).p;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            DoubleFeedProductCardView doubleFeedProductCardView4 = (DoubleFeedProductCardView) aCListenerS20S0200000_7.l0;
            C1EEM.LJ(context, "click_similar_card", string, doubleFeedProductCardView4.q, doubleFeedProductCardView4.v);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedProductCardView$1", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedProductCardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String string;
        String shopAuthorId;
        String navLink;
        String enterFrom;
        Context context = (Context) aCListenerS20S0200000_7.l0;
        DoubleFeedProductCardView doubleFeedProductCardView = (DoubleFeedProductCardView) aCListenerS20S0200000_7.l1;
        PromotionProductStoreEntryStruct promotionProductStoreEntryStruct = doubleFeedProductCardView.u;
        DoubleFeedViewModel doubleFeedViewModel = doubleFeedProductCardView.q;
        String simpleName = null;
        if (doubleFeedViewModel != null && promotionProductStoreEntryStruct != null && (navLink = promotionProductStoreEntryStruct.getNavLink()) != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(navLink).buildUpon().appendQueryParameter("entrance_location", "similar_product_homepage");
            VideoDoubleFeedParam videoDoubleFeedParam = doubleFeedViewModel.d;
            if (videoDoubleFeedParam != null) {
                enterFrom = videoDoubleFeedParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            string = builderAppendQueryParameter.appendQueryParameter("store_source_page", enterFrom).appendQueryParameter("store_source_method", "similar_product_homepage").appendQueryParameter("store_group_type", "product_card").appendQueryParameter("uid", promotionProductStoreEntryStruct.getShopAuthorId()).build().toString();
        } else {
            string = null;
        }
        SmartRouter.buildRoute(context, string).open();
        Context context2 = (Context) aCListenerS20S0200000_7.l0;
        DoubleFeedProductCardView doubleFeedProductCardView2 = (DoubleFeedProductCardView) aCListenerS20S0200000_7.l1;
        DoubleFeedViewModel doubleFeedViewModel2 = doubleFeedProductCardView2.q;
        Promotion promotion = doubleFeedProductCardView2.o;
        PromotionProductStoreEntryStruct promotionProductStoreEntryStruct2 = doubleFeedProductCardView2.u;
        if (promotionProductStoreEntryStruct2 != null) {
            shopAuthorId = promotionProductStoreEntryStruct2.getShopAuthorId();
        } else {
            shopAuthorId = null;
        }
        C1EEM.LJI(context2, "click_store_entrance", doubleFeedViewModel2, promotion, shopAuthorId);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedProductCardView$3", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedProductCardView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String string;
        aCListenerS20S0200000_7.getClass();
        Context context = (Context) aCListenerS20S0200000_7.l0;
        Integer num = ((DoubleFeedShoppingVideoCardView) aCListenerS20S0200000_7.l1).i;
        String simpleName = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        DoubleFeedShoppingVideoCardView doubleFeedShoppingVideoCardView = (DoubleFeedShoppingVideoCardView) aCListenerS20S0200000_7.l1;
        C1EEM.LJII(context, "click_similar_card", string, doubleFeedShoppingVideoCardView.j, doubleFeedShoppingVideoCardView.n, true);
        DoubleFeedShoppingVideoCardView doubleFeedShoppingVideoCardView2 = (DoubleFeedShoppingVideoCardView) aCListenerS20S0200000_7.l1;
        DoubleFeedViewModel doubleFeedViewModel = doubleFeedShoppingVideoCardView2.j;
        if (doubleFeedViewModel != null) {
            doubleFeedViewModel.q = true;
        }
        Aweme aweme = doubleFeedShoppingVideoCardView2.h;
        if (aweme != null) {
            Context context2 = (Context) aCListenerS20S0200000_7.l0;
            if (doubleFeedViewModel != null) {
                C1EE3.LIZ(context2, doubleFeedShoppingVideoCardView2.n, aweme, doubleFeedViewModel, doubleFeedShoppingVideoCardView2.l, doubleFeedShoppingVideoCardView2.k);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedShoppingVideoCardView$1", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedShoppingVideoCardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        String authorUid;
        Aweme aweme = ((DoubleFeedShoppingVideoCardView) aCListenerS20S0200000_7.l0).h;
        String simpleName = null;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        SmartRouter.buildRoute((Context) aCListenerS20S0200000_7.l1, StringsKt__StringsJVMKt.replace$default("aweme://user/profile/#click_video_author_id", "#click_video_author_id", authorUid, false, 4, (Object) null)).open();
        Context context = (Context) aCListenerS20S0200000_7.l1;
        DoubleFeedShoppingVideoCardView doubleFeedShoppingVideoCardView = (DoubleFeedShoppingVideoCardView) aCListenerS20S0200000_7.l0;
        C1EEM.LIZLLL(context, doubleFeedShoppingVideoCardView.j, doubleFeedShoppingVideoCardView.n);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedShoppingVideoCardView$2", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedShoppingVideoCardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        ((C322370Cdc) aCListenerS20S0200000_7.l0).d.setVisibility(8);
        ((C322370Cdc) aCListenerS20S0200000_7.l0).e.setVisibility(0);
        ((C322400Cdf) aCListenerS20S0200000_7.l1).LJ = true;
        InterfaceC321930Ccu logAction = ((C322370Cdc) aCListenerS20S0200000_7.l0).getLogAction();
        String simpleName = null;
        if (logAction != null) {
            C320660Car.LJJIJIL.getClass();
            HashMap<Integer, String> map = C320660Car.LJJIJL;
            Object obj = ((C322370Cdc) aCListenerS20S0200000_7.l0).o;
            if (obj == null) {
                obj = -1;
            }
            String str = map.get(obj);
            if (str == null) {
                str = "";
            }
            logAction.LJIILLIIL("expand", str, null, null);
        }
        C322370Cdc c322370Cdc = (C322370Cdc) aCListenerS20S0200000_7.l0;
        c322370Cdc.LIZLLL(c322370Cdc.n, c322370Cdc.o, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4FoldableTabIndicator$updateTabTags$2$4", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4FoldableTabIndicator$updateTabTags$2$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        C337300D4b c337300D4b = (C337300D4b) aCListenerS20S0200000_7.l0;
        String simpleName = null;
        if (!c337300D4b.e) {
            PromotionProductStruct promotionProductStruct = c337300D4b.c;
            String pageType = c337300D4b.getPageType();
            Context context = (Context) aCListenerS20S0200000_7.l1;
            if (!C0DAQ.LIZLLL()) {
                C338330D8a c338330D8a = new C338330D8a("brand_name_click");
                c338330D8a.a = C0D9W.LIZLLL(promotionProductStruct);
                c338330D8a.b = pageType;
                C0D93.LIZJ(c338330D8a, context, null);
            } else {
                Single.fromCallable(new ACallableS0S2300000_7((Object) 2, (Object) context, "brand_name_click", (Object) promotionProductStruct, pageType, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.de.w.AnchorV3ProductBrandView$1", "com_bytedance_android_shopping_inflow_detail_widget_AnchorV3ProductBrandView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        Context context = ((C326700Ckb) aCListenerS20S0200000_7.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String productIconLink = ((PromotionProductBaseStruct) aCListenerS20S0200000_7.l1).getProductIconLink();
        if (productIconLink == null) {
            productIconLink = "";
        }
        ECLiveHybridUtil.LIZLLL(context, productIconLink, null, false, false);
        C0D4L c0d4l = C0D4L.LIZ;
        Context context2 = ((C326700Ckb) aCListenerS20S0200000_7.l0).getContext();
        c0d4l.getClass();
        String simpleName = null;
        C335420Cyf.LIZJ(new BaseMetricsEvent() { // from class: X.0Cev
            @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
            public final void buildParams() {
            }
        }, context2, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3CrossborderInfoLayout$bindCrossBorderInfo$1$2$2", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3CrossborderInfoLayout$bindCrossBorderInfo$1$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        DetailCombinePropertiesComponent detailCombinePropertiesComponent;
        TabLayout.Tab tab = (TabLayout.Tab) aCListenerS20S0200000_7.l0;
        if (tab != null) {
            tab.select();
        }
        C322850CeO c322850CeO = C322850CeO.LIZ;
        C322830CeM c322830CeM = (C322830CeM) aCListenerS20S0200000_7.l1;
        AnchorV4VM anchorV4VM = c322830CeM.n;
        C0CWZ c0cwz = c322830CeM.o;
        String simpleName = null;
        if (c0cwz != null) {
            detailCombinePropertiesComponent = c0cwz.f;
        } else {
            detailCombinePropertiesComponent = null;
        }
        c322850CeO.getClass();
        String tabType = C322850CeO.LIZIZ(detailCombinePropertiesComponent);
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C326810Ckm.LIZ.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", tabType));
            anchorV4TrackerImplLIZIZ.LIZ("product_feature_tab_click", true, "", false, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det20.AnchorV4DetailHeadView$bindCombineProductFormat$3$1", "com_bytedance_android_shopping_anchorv4_voavhs_detailhead_AnchorV4DetailHeadView$bindCombineProductFormat$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
        Integer type;
        InterfaceC321340Cbx interfaceC321340Cbx;
        String strLIZJ;
        Integer type2;
        String schema;
        C0CWP c0cwp = ((C321760Ccd) aCListenerS20S0200000_7.l0).a;
        String simpleName = null;
        if (c0cwp != null && (interfaceC321340Cbx = c0cwp.LIZIZ) != null) {
            CommonFindSameElement commonFindSameElement = ((C320660Car) aCListenerS20S0200000_7.l1).LJIIZILJ;
            if (commonFindSameElement != null && (schema = commonFindSameElement.getSchema()) != null) {
                strLIZJ = C0D0O.LIZJ(schema, (C321760Ccd) aCListenerS20S0200000_7.l0, "a1.b8094.c86220.d09040", new Pair[0]);
            } else {
                strLIZJ = null;
            }
            C320660Car c320660Car = (C320660Car) aCListenerS20S0200000_7.l1;
            InterfaceC321780Ccf interfaceC321780Ccf = c320660Car.LJIJ;
            CommonFindSameElement commonFindSameElement2 = c320660Car.LJIIZILJ;
            if (commonFindSameElement2 != null) {
                type2 = commonFindSameElement2.getType();
            } else {
                type2 = null;
            }
            interfaceC321340Cbx.LJ(strLIZJ, interfaceC321780Ccf, type2);
        }
        InterfaceC321340Cbx interfaceC321340Cbx2 = ((C321760Ccd) aCListenerS20S0200000_7.l0).b;
        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx2.LJIILJJIL()) != null) {
            CommonFindSameElement commonFindSameElement3 = ((C320660Car) aCListenerS20S0200000_7.l1).LJIIZILJ;
            if (commonFindSameElement3 != null) {
                type = commonFindSameElement3.getType();
            } else {
                type = null;
            }
            interfaceC321930CcuLJIILJJIL.LJJIIJZLJL(3, 0, type);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FindSameView$update$5", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FindSameView$update$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        NodeData nodeData;
        NodeData nodeData2;
        int iLIZIZ;
        String str;
        String str2;
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        BuyNowElevatorGuideController buyNowElevatorGuideController = (BuyNowElevatorGuideController) aCListenerS20S0200000_7.l0;
        RecyclerView recyclerView = (RecyclerView) aCListenerS20S0200000_7.l1;
        C0E6Y c0e6yLIZIZ = buyNowElevatorGuideController.LIZIZ();
        String simpleName = null;
        if (c0e6yLIZIZ != null && (nodeData = c0e6yLIZIZ.getNodeInfo().getNodeData()) != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("target_yata_key", Reflection.getOrCreateKotlinClass(String.class));
            if (!(objLJIIIZ instanceof String)) {
                objLJIIIZ = null;
            }
            String str3 = (String) objLJIIIZ;
            if (str3 != null && (nodeData2 = c0e6yLIZIZ.getNodeInfo().getNodeData()) != null) {
                Object objLJIIIZ2 = nodeData2.LJIIIZ("target_component_name", Reflection.getOrCreateKotlinClass(String.class));
                if (!(objLJIIIZ2 instanceof String)) {
                    objLJIIIZ2 = null;
                }
                String str4 = (String) objLJIIIZ2;
                if (str4 != null && (iLIZIZ = C352880Dlj.LIZIZ(buyNowElevatorGuideController.LIZIZ.e, str4, str3)) >= 0) {
                    NodeData nodeData3 = c0e6yLIZIZ.getNodeInfo().getNodeData();
                    if (nodeData3 != null) {
                        Object objLJIIIZ3 = nodeData3.LJIIIZ("click_elevator_event_name", Reflection.getOrCreateKotlinClass(String.class));
                        if (!(objLJIIIZ3 instanceof String)) {
                            objLJIIIZ3 = null;
                        }
                        str = (String) objLJIIIZ3;
                    } else {
                        str = null;
                    }
                    if (str != null && str.length() > 0) {
                        recyclerView.smoothScrollToPosition(iLIZIZ);
                    }
                    buyNowElevatorGuideController.LIZ.setVisibility(8);
                    buyNowElevatorGuideController.LIZLLL = false;
                    NodeData nodeData4 = c0e6yLIZIZ.getNodeInfo().getNodeData();
                    if (nodeData4 != null) {
                        Object objLJIIIZ4 = nodeData4.LJIIIZ("click_elevator_event_name", Reflection.getOrCreateKotlinClass(String.class));
                        if (!(objLJIIIZ4 instanceof String)) {
                            objLJIIIZ4 = null;
                        }
                        str2 = (String) objLJIIIZ4;
                    } else {
                        str2 = null;
                    }
                    YaTaInstance yaTaInstance = buyNowElevatorGuideController.LIZJ;
                    if (yaTaInstance != null && (absYataEventCenterLJIIJJI = yaTaInstance.LJIIJJI()) != null) {
                        absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(buyNowElevatorGuideController.LIZJ, null, c0e6yLIZIZ.getKey(), str2, null, "onElevatorGuideClicked"));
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
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con2.BuyNowElevatorGuideController$calcVisibility$1", "com_bytedance_android_shopping_buynow_controller_BuyNowElevatorGuideController$calcVisibility$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        InnerFlowAdRawData adInnerFlowLogExtra;
        String str;
        MutableLiveData<AnchorV3Param> mutableLiveData;
        AnchorV3Param value;
        ProductFeedViewModel productFeedViewModel = ((C0DF6) aCListenerS20S0200000_7.l0).g;
        String simpleName = null;
        if (productFeedViewModel != null && (mutableLiveData = productFeedViewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            adInnerFlowLogExtra = value.getAdInnerFlowLogExtra();
        } else {
            adInnerFlowLogExtra = null;
        }
        if (adInnerFlowLogExtra == null) {
            Object shopSetting = "以下商品是平台根据您的偏好所做展示，并非平台收费推广商品，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。";
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("inner_feed_product_attention", String.class, "以下商品是平台根据您的偏好所做展示，并非平台收费推广商品，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。", Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("inner_feed_product_attention", obj, "以下商品是平台根据您的偏好所做展示，并非平台收费推广商品，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。");
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("inner_feed_product_attention", String.class, "以下商品是平台根据您的偏好所做展示，并非平台收费推广商品，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.set3", "get32fee1pro9att7", "java/lang/Throwable", ProfileManager.VERSION);
            }
            str = (String) shopSetting;
        } else {
            Object shopSetting2 = "以下商品是平台根据您的偏好所做展示，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。";
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj3 = ExperimentEntityUtiilKt.setting("inner_feed_product_attention_ad", String.class, "以下商品是平台根据您的偏好所做展示，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。", Setting.INSTANCE.isSticky());
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("inner_feed_product_attention_ad", obj3, "以下商品是平台根据您的偏好所做展示，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。");
                } else {
                    Object obj4 = ExperimentEntityUtiilKt.setting("inner_feed_product_attention_ad", String.class, "以下商品是平台根据您的偏好所做展示，与视频内容无关。请您在了解商品情况后购买，售后问题可向商家或平台客服反馈。", Setting.INSTANCE.isSticky());
                    if (obj4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = obj4;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.f.ab.set3", "get32fee1pro9att7ad", "java/lang/Throwable", ProfileManager.VERSION);
            }
            str = (String) shopSetting2;
        }
        ECAlertDialog eCAlertDialog = new ECAlertDialog((Context) aCListenerS20S0200000_7.l1);
        Context context = (Context) aCListenerS20S0200000_7.l1;
        if (C337520D4x.LJ(C337520D4x.LIZIZ())) {
            View view2 = new View(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, C357840Dtj.LIZIZ(24)));
            eCAlertDialog.setTopCustomView(view2);
        }
        eCAlertDialog.setMessage(str);
        eCAlertDialog.setPositiveButton(ResUtilKt.getString(R.string.__res_0x7f113a6b), new ACListenerS536S0100000_7(eCAlertDialog, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ProductFeedDividerView$1", "com_bytedance_android_shopping_feed_widget_ProductFeedDividerView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) throws JSONException {
        boolean z;
        String strValueOf;
        String string;
        Promotion promotionLJFF;
        String link;
        String enterFrom;
        String similarProductType;
        String awemeId;
        String authorId;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        C341290DJk c341290DJk = (C341290DJk) aCListenerS20S0200000_7.l0;
        SimilarProductFeedbackView similarProductFeedbackView = c341290DJk.h;
        if (similarProductFeedbackView != null) {
            similarProductFeedbackView.LIZ(c341290DJk);
        }
        SimilarProductFeedbackView similarProductFeedbackView2 = ((C341290DJk) aCListenerS20S0200000_7.l0).h;
        if (similarProductFeedbackView2 != null && similarProductFeedbackView2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            C341290DJk c341290DJk2 = (C341290DJk) aCListenerS20S0200000_7.l0;
            SimilarProductFeedbackView similarProductFeedbackView3 = c341290DJk2.h;
            if (similarProductFeedbackView3 != null) {
                similarProductFeedbackView3.LIZIZ(c341290DJk2, false);
            }
        } else {
            Context context = (Context) aCListenerS20S0200000_7.l1;
            Integer num = ((C341290DJk) aCListenerS20S0200000_7.l0).f1506m;
            if (num != null) {
                strValueOf = String.valueOf(num.intValue() + 1);
            } else {
                strValueOf = null;
            }
            C341290DJk c341290DJk3 = (C341290DJk) aCListenerS20S0200000_7.l0;
            C342110DMo.LIZ(context, "click_product", strValueOf, c341290DJk3.n, c341290DJk3.l);
            C341290DJk c341290DJk4 = (C341290DJk) aCListenerS20S0200000_7.l0;
            C0DE8 c0de8 = c341290DJk4.l;
            SimilarProductVM similarProductVM = c341290DJk4.n;
            if (similarProductVM != null && c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (link = promotionLJFF.getLink()) != null) {
                Uri uri = Uri.parse(link);
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("meta_params"));
                if (jSONObjectLJIJI == null) {
                    jSONObjectLJIJI = new JSONObject();
                }
                JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(jSONObjectLJIJI.optString("entrance_info"));
                if (jSONObjectLJIJI2 == null) {
                    jSONObjectLJIJI2 = new JSONObject();
                }
                SimilarProductParam similarProductParam = similarProductVM.e;
                if (similarProductParam != null) {
                    enterFrom = similarProductParam.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                jSONObjectLJIJI2.put("carrier_source", enterFrom);
                jSONObjectLJIJI2.put("source_method", "similar_product_homepage");
                jSONObjectLJIJI2.put("ecom_group_type", "product_card");
                jSONObjectLJIJI2.put("key_id", similarProductVM.h);
                jSONObjectLJIJI2.put("key_rank", similarProductVM.n);
                Promotion promotionLJFF2 = c0de8.LJFF();
                if (promotionLJFF2 != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null) {
                    similarProductType = extraInfo.getSimilarProductType();
                } else {
                    similarProductType = null;
                }
                jSONObjectLJIJI2.put("similar_type", similarProductType);
                jSONObjectLJIJI.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI2));
                Intrinsics.checkNotNull(uri);
                Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                if (queryParameterNamesSafely != null) {
                    for (String str : queryParameterNamesSafely) {
                        if (!StringsKt__StringsJVMKt.equals$default(str, "meta_params", false, 2, null)) {
                            builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                        } else {
                            builderClearQuery.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI));
                        }
                    }
                }
                SimilarProductParam similarProductParam2 = similarProductVM.e;
                if (similarProductParam2 != null) {
                    awemeId = similarProductParam2.getAwemeId();
                } else {
                    awemeId = null;
                }
                Uri.Builder builderAppendQueryParameter = builderClearQuery.appendQueryParameter("item_id", awemeId);
                SimilarProductParam similarProductParam3 = similarProductVM.e;
                if (similarProductParam3 != null) {
                    authorId = similarProductParam3.getAuthorId();
                } else {
                    authorId = null;
                }
                string = builderAppendQueryParameter.appendQueryParameter("kol_id", authorId).build().toString();
            } else {
                string = null;
            }
            ECRouterService.INSTANCE.openSchema((Context) aCListenerS20S0200000_7.l1, string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductCardView$1", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductCardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String word = ((SearchSuggestWord) aCListenerS20S0200000_7.l0).getWord();
        if (word == null) {
            word = "";
        }
        ShopSearchViewModel shopSearchViewModel = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        String simpleName = null;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        shopSearchViewModel.c.setSearchKeyword(word);
        ShopSearchViewModel shopSearchViewModel2 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel2 = null;
        }
        shopSearchViewModel2.c.setStoreHotSearch(true);
        ShopSearchViewModel shopSearchViewModel3 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        shopSearchViewModel3.c.putPassThroughParam("is_store_hot_search", Boolean.TRUE);
        ShopSearchViewModel shopSearchViewModel4 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel4 = null;
        }
        shopSearchViewModel4.c.putPassThroughParam("page_name", "ecom_shop_search");
        ShopSearchViewModel shopSearchViewModel5 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel5 = null;
        }
        shopSearchViewModel5.c.setSearchSource("shop_hot_search");
        ShopSearchViewModel shopSearchViewModel6 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel6 = null;
        }
        shopSearchViewModel6.c.setFromSug(false);
        ((C0E4R) aCListenerS20S0200000_7.l1).Z(true, (SearchSuggestWord) aCListenerS20S0200000_7.l0);
        QContext qContext = ((C0E4R) aCListenerS20S0200000_7.l1).getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        ShopSearchViewModel shopSearchViewModel7 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel7 = null;
        }
        ECShopSearchParam eCShopSearchParam = shopSearchViewModel7.c;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b8121.c369113.d675871_i");
        sb.append(((SearchSuggestWord) aCListenerS20S0200000_7.l0).getIndex() + 1);
        String strRelease = StringBuilderCache.release(sb);
        PageFinder pageFinderVia = PageFinder.via(((C0E4R) aCListenerS20S0200000_7.l1).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        C610000NpT.LIZ(fragmentActivityFindFragmentActivity, eCShopSearchParam, btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, null));
        ShopSearchViewModel shopSearchViewModel8 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel8 = null;
        }
        shopSearchViewModel8.e.setValue(word);
        ShopSearchViewModel shopSearchViewModel9 = ((C0E4R) aCListenerS20S0200000_7.l1).g;
        if (shopSearchViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel9 = null;
        }
        shopSearchViewModel9.g.setValue(word);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.sea.pre.ShopSearchHotViewPresenter$createItemView$2$1", "com_bytedance_android_shopping_store_search_presenter_ShopSearchHotViewPresenter$createItemView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        String shopPortfolioUrl;
        LinkedTreeMap<String, Object> trackMeta;
        String strOptString;
        Map<String, Object> mapLIZ;
        String strLIZIZ;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        AnchorV4ShopAndStoreBusinessMeta businessMeta;
        aCListenerS20S0200000_7.getClass();
        AnchorV4ShopAndStoreMeta meta = ((ShopFloatEntryVO) aCListenerS20S0200000_7.l0).getMeta();
        String simpleName = null;
        if (meta != null && (businessMeta = meta.getBusinessMeta()) != null) {
            shopPortfolioUrl = businessMeta.getShopPortfolioUrl();
        } else {
            shopPortfolioUrl = null;
        }
        AnchorV4ShopAndStoreMeta meta2 = ((ShopFloatEntryVO) aCListenerS20S0200000_7.l0).getMeta();
        if (meta2 != null) {
            trackMeta = meta2.getTrackMeta();
        } else {
            trackMeta = null;
        }
        EnterShopMeta enterShopMeta = new EnterShopMeta(shopPortfolioUrl, trackMeta, false, null, null, null, null);
        enterShopMeta.fillCommonMeta(((TabBindAndScrollReactComponent) aCListenerS20S0200000_7.l1).c.bl1());
        new C334960Cxv(enterShopMeta, ((TabBindAndScrollReactComponent) aCListenerS20S0200000_7.l1).c).LIZ(((TabBindAndScrollReactComponent) aCListenerS20S0200000_7.l1).k, "a1.b8094.c45662.d99516", "product_detail_float", "shop", "click_store_entrance", false);
        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = (TabBindAndScrollReactComponent) aCListenerS20S0200000_7.l1;
        CommonMeta commonMetaBl1 = tabBindAndScrollReactComponent.c.bl1();
        if (commonMetaBl1 != null && (entranceInfo = commonMetaBl1.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            strOptString = jSONObjectLJIJI.optString("log_extra");
        } else {
            strOptString = null;
        }
        CommonMeta commonMetaBl12 = tabBindAndScrollReactComponent.c.bl1();
        if (commonMetaBl12 != null && (mapLIZ = C328180Cmz.LIZ(commonMetaBl12)) != null) {
            mapLIZ.put("module", "进店逛逛");
        } else {
            mapLIZ = null;
        }
        CommonMeta commonMetaBl13 = tabBindAndScrollReactComponent.c.bl1();
        if (commonMetaBl13 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl13)) != null) {
            AdLogUtils.LIZ.getClass();
            AdLogUtils.LJFF(strLIZIZ, strOptString, mapLIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.TabBindAndScrollReactComponent$bindShopFloatEntryImpl$1", "com_bytedance_android_shopping_anchorv4_components_TabBindAndScrollReactComponent$bindShopFloatEntryImpl$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view) {
        Map<String, Object> track;
        String simpleName;
        ECUrlModel remote;
        C330100Cq5 c330100Cq5 = (C330100Cq5) aCListenerS20S0200000_7.l0;
        HeadMoreVideo headMoreVideo = (HeadMoreVideo) aCListenerS20S0200000_7.l1;
        c330100Cq5.getClass();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = c330100Cq5.c;
        if (headMoreVideo != null) {
            track = headMoreVideo.getTrack();
        } else {
            track = null;
        }
        int i = 0;
        C326810Ckm.LIZ(c326810Ckm, anchorV4VM, "pdp_module_click", track, false, false, null, "a1.b8094.c05258.d150175", null, 376);
        C330100Cq5 c330100Cq52 = (C330100Cq5) aCListenerS20S0200000_7.l0;
        HeadMoreVideo headMoreVideo2 = (HeadMoreVideo) aCListenerS20S0200000_7.l1;
        Intrinsics.checkNotNull(view);
        c330100Cq52.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<VideoHolderItem> videoHolderList = headMoreVideo2.getVideoHolderList();
        int i2 = 0;
        if (videoHolderList != null) {
            for (Object obj : videoHolderList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final VideoHolderItem videoHolderItem = (VideoHolderItem) obj;
                if (videoHolderItem.getVideo() != null) {
                    ImageModel posterImage = videoHolderItem.getVideo().getPosterImage();
                    if (posterImage != null) {
                        remote = posterImage.getRemote();
                    } else {
                        remote = null;
                    }
                    arrayList.add(new C332170CtQ(remote, null, null, new InterfaceC331340Cs5() { // from class: X.0CpJ
                        @Override // X.InterfaceC331340Cs5
                        public final AbstractC329930Cpo LIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC331340Cs5
                        public final Integer LIZIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC333440CvT
                        public final PlayerBlock getPlayer() {
                            return null;
                        }

                        @Override // X.InterfaceC333440CvT
                        public final void onTransitionBegin(int i4) {
                        }

                        @Override // X.InterfaceC333440CvT
                        public final void onTransitionChanged(int i4, float f) {
                        }

                        @Override // X.InterfaceC331340Cs5
                        public final C329630CpK getPlayInfo() {
                            return videoHolderItem.getVideoModel(PlayerViewScene.SCENE_HEAD_GALLERY_VIDEO);
                        }
                    }, null, null, null, i, null, 886));
                    arrayList2.add(videoHolderItem.getTabName());
                    if (i == headMoreVideo2.getAnchorIndex()) {
                        i2 = i;
                    }
                }
                i = i3;
            }
        }
        C332790CuQ c332790CuQ = new C332790CuQ("视频", 0, arrayList.size(), "videos", arrayList2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C332170CtQ) it.next()).LJIIIZ = c332790CuQ;
        }
        List<C332790CuQ> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c332790CuQ);
        if (arrayList.isEmpty()) {
            simpleName = null;
        } else {
            C322310CdW c322310CdW = C322310CdW.LIZ;
            simpleName = null;
            GalleryFragment galleryFragment = new GalleryFragment(new BaseGalleryCallback(c330100Cq52.c, GalleryFromType.MoreVideo), null);
            galleryFragment.setGalleryData(arrayList, listListOf);
            C334190Cwg c334190Cwg = FullScreenGalleryDialogActivity.c;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GalleryViewerParams galleryViewerParams = new GalleryViewerParams(i2);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm("a1.b8094.c05258.d150175");
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btmModel);
            c334190Cwg.getClass();
            C334190Cwg.LIZ(context, galleryViewerParams, strCreateJumpSourceBtmToken);
            c322310CdW.getClass();
            C322310CdW.LIZIZ = galleryFragment;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.MoreVideoComponent$bindVideoData$3", "com_bytedance_android_shopping_anchorv4_components_MoreVideoComponent$bindVideoData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS20S0200000_7 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS20S0200000_7.LIZ$2(Y.ACListenerS20S0200000_7, android.view.View):void");
    }

    public ACListenerS20S0200000_7(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS20S0200000_7(android.content.Context r2, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 42 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS20S0200000_7.<init>(android.content.Context, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS20S0200000_7(android.content.Context r2, X.C344210DUq r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 40 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS20S0200000_7.<init>(android.content.Context, X.0DUq, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS20S0200000_7(android.content.Context r2, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedShoppingVideoCardView r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 44 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS20S0200000_7.<init>(android.content.Context, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedShoppingVideoCardView, int):void");
    }
}
