package Y;

import X.AbstractC207476160p;
import X.AnonymousClass0528;
import X.AnonymousClass0958;
import X.AnonymousClass1607;
import X.AnonymousClass1608;
import X.AnonymousClass1612;
import X.AnonymousClass1662;
import X.C028L;
import X.C028M;
import X.C029F;
import X.C029G;
import X.C096Q;
import X.C0DMN;
import X.C0G2R;
import X.C0HDD;
import X.C0OP7;
import X.C0OY9;
import X.C0OYD;
import X.C0W6O;
import X.C0XNL;
import X.C0XUD;
import X.C1002310c54;
import X.C1015280cPz;
import X.C1015870cQw;
import X.C1081320e8V;
import X.C1094410eTc;
import X.C10Z3;
import X.C1373505Ja;
import X.C1489590ol0;
import X.C14PZ;
import X.C15IU;
import X.C15IW;
import X.C15IX;
import X.C15JN;
import X.C15KJ;
import X.C15KM;
import X.C15KU;
import X.C15S3;
import X.C15SC;
import X.C15SE;
import X.C15T7;
import X.C15TZ;
import X.C15UM;
import X.C15Y7;
import X.C15YL;
import X.C15Z7;
import X.C15Z8;
import X.C15ZF;
import X.C15ZH;
import X.C160D;
import X.C160F;
import X.C160M;
import X.C161L;
import X.C163C;
import X.C163H;
import X.C163L;
import X.C163M;
import X.C163N;
import X.C166Q;
import X.C167H;
import X.C1696880u9L;
import X.C16BM;
import X.C16DW;
import X.C16EO;
import X.C16KA;
import X.C1866710yZG;
import X.C1908970zfQ;
import X.C1909040zfX;
import X.C1909190zfm;
import X.C1909230zfq;
import X.C19888612kz;
import X.C19N0;
import X.C20543415Kb;
import X.C20554115Oe;
import X.C20560015Ql;
import X.C20562315Ri;
import X.C20565815Sr;
import X.C20578915Xs;
import X.C20579015Xt;
import X.C20579615Xz;
import X.C20581015Yn;
import X.C20595515bi;
import X.C20611015eD;
import X.C20611215eF;
import X.C20617415fF;
import X.C20617715fI;
import X.C20626915gm;
import X.C20627015gn;
import X.C20635015i5;
import X.C20635215i7;
import X.C20653915l8;
import X.C20657215lf;
import X.C20669715ng;
import X.C20670315nm;
import X.C20686815qR;
import X.C20687115qU;
import X.C20687215qV;
import X.C20687315qW;
import X.C20688115qe;
import X.C20688215qf;
import X.C20688315qg;
import X.C20744915zo;
import X.C207521162i;
import X.C207522162j;
import X.C207526162n;
import X.C207527162o;
import X.C207530162r;
import X.C207531162s;
import X.C207532162t;
import X.C207613165w;
import X.C20835816Yn;
import X.C20840716aA;
import X.C20842216aP;
import X.C21569919Mw;
import X.C2227408hJ;
import X.C2320308wI;
import X.C2397141Ilx;
import X.C2401111IsM;
import X.C3067010s;
import X.C342290DNg;
import X.C562600LvD;
import X.C624970OWm;
import X.C625110OXa;
import X.C685560Qo3;
import X.C791700Uur;
import X.C817760Vvn;
import X.C929003dN;
import X.C943603fj;
import X.InterfaceC1094210eTI;
import X.InterfaceC1321840kOR;
import X.InterfaceC1507250pDU;
import X.InterfaceC1863300yTl;
import X.InterfaceC19284810Pz;
import X.InterfaceC19884712kM;
import X.InterfaceC20565515So;
import X.InterfaceC20626815gl;
import X.InterfaceC20645715jo;
import X.InterfaceC20692015rH;
import X.InterfaceC20796116Jg;
import X.InterfaceC20840316a6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.state.ECUserState;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.process.ProcessDomain;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.ECWebFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.select.LiveFlashSelectDialogFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPublicBottomScreenProduct;
import com.bytedance.android.livesdk.livecommerce.room.widgets.publicscreen.PublicScreenBottomWidget;
import com.bytedance.android.livesdk.livecommerce.room.widgets.publicscreen.PublicScreenBottomWidgetV2;
import com.bytedance.android.livesdk.livecommerce.room.widgets.start_live.StartLivePromotionButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.view.MeaningLessCommentActivity;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHalfScreenSkuFragment;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentStatsLayout;
import com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.InteractionTypeEnum;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.CommentBtmId;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.deepfeed.DeepFeedProductFragment;
import com.bytedance.android.shopping.deepfeed.action.DeepFeedProductActionHelper;
import com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository;
import com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH;
import com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel;
import com.bytedance.android.shopping.infeed.InFeedProductFragment;
import com.bytedance.android.shopping.infeed.action.InFeedProductActionHelperV2;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleState;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.poi.view.PoiGridFeedAwemeView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.pdp.view.MenuGoodsHeaderView;
import com.bytedance.locallife.pdp.view.OldGoodsHeaderView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadTagsWidget;
import com.bytedance.locallife.poi.view.mall.model.CommonSpuInfo;
import com.bytedance.locallife.poi.view.mall.model.MallPoiCell;
import com.bytedance.locallife.poi.view.mall.view.PoiMallCellDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.backflow.textcode.TextTokenShareDialogV2;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectCardNew;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCard;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGrouponInfo;
import com.ss.android.ugc.aweme.commerce.sdk.collection.WillingListItemTag;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.BaseFloaterPanel$handleButtonClick$1;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.StandardFloaterPanel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeButton;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.CompilationCollectionListDialog;
import com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.adapter.viewholder.PoiMapOptHeaderViewHolder;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.model.PoiSpuEntryStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.services.clonex.IProfile;
import com.ss.android.ugc.aweme.services.clonex.IShare;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.setting.model.WebShareModeOrder;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsShareHandle;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsSharePackage;
import com.ss.android.ugc.aweme.trade.goods.share.PoiGoodsShareHandle;
import com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ACListenerS54S0200000_42 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$45(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ((BaseQRCodeShareDialog) aCListenerS54S0200000_42.l0).lambda$initShareContainerView$2((InterfaceC1094210eTI) aCListenerS54S0200000_42.l1, view);
    }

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
        }
    }

    public static final void onClick$53(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        InterfaceC20796116Jg interfaceC20796116Jg = (InterfaceC20796116Jg) aCListenerS54S0200000_42.l0;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aCListenerS54S0200000_42.l1;
        interfaceC20796116Jg.onClose();
        bottomSheetDialog.dismiss();
    }

    public static final void onClick$54(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        InterfaceC20796116Jg interfaceC20796116Jg = (InterfaceC20796116Jg) aCListenerS54S0200000_42.l0;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aCListenerS54S0200000_42.l1;
        interfaceC20796116Jg.onCancel();
        bottomSheetDialog.dismiss();
    }

    public static final void onClick$0(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$0(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$1(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$10(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$10(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$11(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$11(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$12(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$12(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$13(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$13(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$14(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$14(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$15(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$15(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$16(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$16(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$17(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$17(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$18(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$18(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$19(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$19(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$2(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$2(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$20(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$20(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$21(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$21(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$22(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$22(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$23(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$23(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$24(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$24(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$25(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$25(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$26(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$26(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$27(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$27(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$28(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$28(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$29(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$29(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$3(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$3(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$30(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$30(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$31(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$31(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$32(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$32(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$33(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$33(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$34(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$34(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$35(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$35(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$36(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$36(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$37(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$37(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$38(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$38(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$39(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$39(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$4(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$4(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$40(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$40(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$41(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$41(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$42(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$42(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$43(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        C163H c163h = (C163H) aCListenerS54S0200000_42.l0;
        InterfaceC1321840kOR interfaceC1321840kOR = (InterfaceC1321840kOR) aCListenerS54S0200000_42.l1;
        if (interfaceC1321840kOR != null) {
            interfaceC1321840kOR.LLFII(c163h.c);
        } else {
            c163h.getClass();
        }
    }

    public static final void onClick$44(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$43(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$46(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$44(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$47(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$45(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$48(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$46(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$49(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$47(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$5(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$5(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$50(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$48(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$51(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$49(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$52(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        SmartRouter.buildRoute(((C161L) aCListenerS54S0200000_42.l0).itemView.getContext(), ((PoiClassRankBannerStruct) aCListenerS54S0200000_42.l1).getSchema()).open();
    }

    public static final void onClick$6(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$6(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$7(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$7(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$8(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$8(aCListenerS54S0200000_42, view);
        }
    }

    public static final void onClick$9(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS54S0200000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0200000_42.class.getName());
            LIZ$9(aCListenerS54S0200000_42, view);
        }
    }

    public static void LIZ$0(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        C20595515bi viewModel = ((C15ZH) aCListenerS54S0200000_42.l1).b.getViewModel();
        Context context = (Context) aCListenerS54S0200000_42.l0;
        FragmentManager fragmentManager = ((C15ZH) aCListenerS54S0200000_42.l1).b.getFragmentManager();
        viewModel.getClass();
        ECWebFragment.newInstance(PluginResourcesKt.string(context, R.string.__res_0x7f11278d), viewModel.w).show(fragmentManager, "coupon_introduction_fragment");
        C15ZF c15zf = new C15ZF();
        c15zf.LIZLLL("anchor_id", ((C15ZH) aCListenerS54S0200000_42.l1).b.mAnchorId);
        c15zf.LIZLLL("room_id", ((C15ZH) aCListenerS54S0200000_42.l1).b.mRoomId);
        c15zf.LIZLLL("bubble_type", "coupon_detail");
        c15zf.LIZLLL("page_name", "within_live");
        c15zf.LIZLLL("carrier_type", "bubble");
        c15zf.LJII();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.LiveRoomCouponListFragment$17$1", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment$17$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        Iterator<T> it = ((LiveFlashSelectDialogFragment) aCListenerS54S0200000_42.l0).itemList.iterator();
        while (it.hasNext()) {
            ((C791700Uur) it.next()).LIZIZ = false;
        }
        int childAdapterPosition = ((RecyclerView) aCListenerS54S0200000_42.l1).getChildAdapterPosition(view);
        if (childAdapterPosition >= 0) {
            ((LiveFlashSelectDialogFragment) aCListenerS54S0200000_42.l0).itemList.get(childAdapterPosition).LIZIZ = true;
            RecyclerView.Adapter adapter = ((RecyclerView) aCListenerS54S0200000_42.l1).getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            LiveFlashSelectDialogFragment liveFlashSelectDialogFragment = (LiveFlashSelectDialogFragment) aCListenerS54S0200000_42.l0;
            Function1<? super String, Unit> function1 = liveFlashSelectDialogFragment.callback;
            if (function1 != null) {
                function1.invoke(liveFlashSelectDialogFragment.itemList.get(childAdapterPosition).LIZ);
            }
            LiveFlashSelectDialogFragment liveFlashSelectDialogFragment2 = (LiveFlashSelectDialogFragment) aCListenerS54S0200000_42.l0;
            C20579615Xz c20579615Xz = liveFlashSelectDialogFragment2.eventHelper;
            if (c20579615Xz != null) {
                String str = liveFlashSelectDialogFragment2.property;
                final String str2 = c20579615Xz.LIZ;
                final String str3 = c20579615Xz.LIZIZ;
                final String str4 = c20579615Xz.LIZJ;
                ECEventV3 eCEventV3 = new ECEventV3(str2, str3, str4) { // from class: X.15Xj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("livesdk_create_product_buynow_attribute_click");
                        Intrinsics.checkNotNullParameter(str4, "productType");
                        LIZLLL("anchor_id", str2);
                        LIZLLL("room_id", str3);
                        LIZLLL("live_product_type", str4);
                    }
                };
                if (str == null) {
                    str = "";
                }
                eCEventV3.LIZLLL("attribute_name", str);
                eCEventV3.LJII();
            }
        }
        ((LiveFlashSelectDialogFragment) aCListenerS54S0200000_42.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.sel2.LiveFlashSelectDialogFragment$onViewCreated$2$1", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_select_LiveFlashSelectDialogFragment$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        InFeedProductV2 inFeedProductV2;
        List<String> list;
        String str;
        Context context;
        DeepFeedProductViewModel deepFeedProductViewModelXV = ((DeepFeedProductFragment) aCListenerS54S0200000_42.l0).xV();
        DeepFeedProductVH deepFeedProductVH = ((DeepFeedProductFragment) aCListenerS54S0200000_42.l0).p;
        String simpleName = null;
        if (deepFeedProductVH != null) {
            inFeedProductV2 = deepFeedProductVH.g;
        } else {
            inFeedProductV2 = null;
        }
        View view2 = (View) aCListenerS54S0200000_42.l1;
        if (deepFeedProductVH != null) {
            list = deepFeedProductVH.o;
        } else {
            list = null;
        }
        deepFeedProductViewModelXV.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        DeepFeedProductRepository deepFeedProductRepository = deepFeedProductViewModelXV.e;
        if (deepFeedProductRepository != null && (str = deepFeedProductRepository.f7104m) != null) {
            String strLJII = C342290DNg.LJII(view2, null, "c958668.d226180");
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri uriLJFF = C342290DNg.LJFF(uri, strLJII);
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            DeepFeedProductActionHelper deepFeedProductActionHelper = deepFeedProductViewModelXV.c;
            if (deepFeedProductActionHelper != null) {
                context = deepFeedProductActionHelper.b;
            } else {
                context = null;
            }
            eCRouterService.openSchema(context, uriLJFF.toString());
        }
        C20617415fF c20617415fF = deepFeedProductViewModelXV.d;
        if (c20617415fF != null) {
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inflow_order", -1));
            C342290DNg.LIZ(view2, "c958668.d226180", mapMutableMapOf);
            c20617415fF.LIZ("click_cart_entrance", mapMutableMapOf);
        }
        Integer numAl1 = deepFeedProductViewModelXV.al1(inFeedProductV2);
        if (numAl1 != null) {
            int iIntValue = numAl1.intValue();
            C20617415fF c20617415fF2 = deepFeedProductViewModelXV.d;
            if (c20617415fF2 != null) {
                c20617415fF2.LIZJ(iIntValue, inFeedProductV2, "购物车", "c958668.d226180", view2, list);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.DeepFeedProductFragment$initView$3$1", "com_bytedance_android_shopping_deepfeed_DeepFeedProductFragment$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String str;
        String outflowEcomType;
        Context context;
        InFeedProductViewModel inFeedProductViewModelXV = ((InFeedProductFragment) aCListenerS54S0200000_42.l0).xV();
        View view2 = (View) aCListenerS54S0200000_42.l1;
        inFeedProductViewModelXV.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        InFeedProductRepository inFeedProductRepository = inFeedProductViewModelXV.e;
        String simpleName = null;
        if (inFeedProductRepository != null) {
            str = inFeedProductRepository.p;
        } else {
            str = null;
        }
        if (str != null) {
            String strLJII = C342290DNg.LJII(view2, null, "c9107.d72361");
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri uriLJFF = C342290DNg.LJFF(uri, strLJII);
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            InFeedProductActionHelperV2 inFeedProductActionHelperV2 = inFeedProductViewModelXV.c;
            if (inFeedProductActionHelperV2 != null) {
                context = inFeedProductActionHelperV2.b;
            } else {
                context = null;
            }
            eCRouterService.openSchema(context, uriLJFF.toString());
        }
        C20617715fI c20617715fI = inFeedProductViewModelXV.d;
        if (c20617715fI != null) {
            InFeedQueryParam inFeedQueryParam = inFeedProductViewModelXV.b;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("inflow_order", -1);
            if (inFeedQueryParam == null || (outflowEcomType = inFeedQueryParam.getOutflowEcomType()) == null) {
                outflowEcomType = "";
            }
            pairArr[1] = TuplesKt.to("outflow_ecom_type", outflowEcomType);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C342290DNg.LIZ(view2, "c9107.d72361", mapMutableMapOf);
            c20617715fI.LIZ("click_cart_entrance", mapMutableMapOf);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.InFeedProductFragment$initView$3$1", "com_bytedance_android_shopping_infeed_InFeedProductFragment$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        boolean z;
        View view_$_findCachedViewById;
        Dialog dialog;
        Dialog dialogShare;
        String string;
        aCListenerS54S0200000_42.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - C15JN.LIZ;
        if (j > 1500) {
            C15JN.LIZ = jElapsedRealtime;
            z = false;
        } else {
            if (j < 0) {
                C15JN.LIZ = 0L;
            }
            z = true;
        }
        String simpleName = null;
        if (!z && (((view_$_findCachedViewById = ((ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l1)._$_findCachedViewById(R.id.mo2)) == null || view_$_findCachedViewById.getVisibility() != 0) && ((dialog = ((ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l1).q) == null || !dialog.isShowing()))) {
            ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = (ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l1;
            if (profileNaviVirtualRoleFragment.g != null) {
                profileNaviVirtualRoleFragment.d = "click_share_button";
                IShare iShare = ProfileNaviService.LJI;
                if (iShare != null) {
                    FragmentActivity fragmentActivityRequireActivity = profileNaviVirtualRoleFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment2 = (ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l1;
                    Bitmap bitmap = profileNaviVirtualRoleFragment2.g;
                    String str = profileNaviVirtualRoleFragment2.d;
                    Bundle arguments = profileNaviVirtualRoleFragment2.getArguments();
                    if (arguments != null) {
                        string = arguments.getString("enter_from");
                    } else {
                        string = null;
                    }
                    dialogShare = iShare.share(fragmentActivityRequireActivity, bitmap, "avatar_detail", str, string);
                } else {
                    dialogShare = null;
                }
                profileNaviVirtualRoleFragment.q = dialogShare;
            } else {
                C685560Qo3.LIZIZ("分享失败");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.virtualRole.ProfileNaviVirtualRoleFragment$initUIElements$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ui_for_d_view_virtualRole_ProfileNaviVirtualRoleFragment$initUIElements$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        ((TripPoiHeadTagsWidget) aCListenerS54S0200000_42.l0).v = !r1.v;
        HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", "poi_head_video_play_mute_status", ((TripPoiHeadTagsWidget) aCListenerS54S0200000_42.l0).v);
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget = (TripPoiHeadTagsWidget) aCListenerS54S0200000_42.l0;
        tripPoiHeadTagsWidget.setVideoMuteRes(tripPoiHeadTagsWidget.v);
        ((InterfaceC20645715jo) aCListenerS54S0200000_42.l1).LJ(((TripPoiHeadTagsWidget) aCListenerS54S0200000_42.l0).v, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadTagsWidget$setItemDataAndListener$4", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadTagsWidget$setItemDataAndListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        LiveData liveData;
        C20579615Xz c20579615Xz;
        LiveFlashViewModel liveFlashViewModel = ((C15Y7) aCListenerS54S0200000_42.l0).a;
        if (liveFlashViewModel != null && (c20579615Xz = liveFlashViewModel.x) != null) {
            C15YL c15yl = (C15YL) ((C20581015Yn) aCListenerS54S0200000_42.l1);
            c20579615Xz.LIZJ(c15yl.LIZIZ, "button", c15yl.LJIILLIIL);
        }
        LiveFlashViewModel liveFlashViewModel2 = ((C15Y7) aCListenerS54S0200000_42.l0).a;
        if (liveFlashViewModel2 != null && (liveData = (LiveData) liveFlashViewModel2.G.getValue()) != null) {
            liveData.setValue((C20581015Yn) aCListenerS54S0200000_42.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.ViewHolderBarCode$bindView$1$1", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_ViewHolderBarCode$bindView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS54S0200000_42.l0)) {
            C20670315nm tokenPresenter = ((TextTokenShareDialogV2) aCListenerS54S0200000_42.l1).getTokenPresenter();
            TokenShareDialogParams tokenShareDialogParams = ((TextTokenShareDialogV2) aCListenerS54S0200000_42.l1).dialogParams;
            if (tokenPresenter != null && tokenShareDialogParams != null && !(!TextUtils.isEmpty(tokenPresenter.LIZ.LIZLLL))) {
                C20669715ng.LIZ(tokenPresenter, tokenShareDialogParams);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.TextTokenShareDialogV2$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_backflow_textcode_TextTokenShareDialogV2$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String schema;
        WillingListItemTag tagInfo = ((CollectionGood) aCListenerS54S0200000_42.l0).getTagInfo();
        String simpleName = null;
        if (tagInfo != null) {
            schema = tagInfo.getSchema();
        } else {
            schema = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        C20626915gm c20626915gm = (C20626915gm) aCListenerS54S0200000_42.l1;
        String strK2 = c20626915gm.k2(c20626915gm.a, null);
        if (AnchorV3ParamKt.isNotNullOrEmpty(strK2)) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strK2);
        }
        SmartRouter.buildRoute(((C20626915gm) aCListenerS54S0200000_42.l1).a.getContext(), builderBuildUpon.build().toString()).open();
        BstSDK.INSTANCE.clickTrack(((C20626915gm) aCListenerS54S0200000_42.l1).i2("click_product"));
        C20626915gm c20626915gm2 = (C20626915gm) aCListenerS54S0200000_42.l1;
        InterfaceC20626815gl interfaceC20626815gl = c20626915gm2.d;
        c20626915gm2.getItemPosition();
        interfaceC20626815gl.LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$6", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String schema;
        WillingListItemTag tagInfo = ((CollectionGood) aCListenerS54S0200000_42.l0).getTagInfo();
        String simpleName = null;
        if (tagInfo != null) {
            schema = tagInfo.getSchema();
        } else {
            schema = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        C20627015gn c20627015gn = (C20627015gn) aCListenerS54S0200000_42.l1;
        String strJ2 = c20627015gn.j2(c20627015gn.a, null);
        if (AnchorV3ParamKt.isNotNullOrEmpty(strJ2)) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strJ2);
        }
        SmartRouter.buildRoute(((C20627015gn) aCListenerS54S0200000_42.l1).a.getContext(), builderBuildUpon.build().toString()).open();
        BstSDK.INSTANCE.clickTrack(((C20627015gn) aCListenerS54S0200000_42.l1).h2("click_product"));
        C20627015gn c20627015gn2 = (C20627015gn) aCListenerS54S0200000_42.l1;
        InterfaceC20626815gl interfaceC20626815gl = c20627015gn2.d;
        c20627015gn2.getItemPosition();
        interfaceC20626815gl.LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$4", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        aCListenerS54S0200000_42.getClass();
        new C20578915Xs("livesdk_video_product_comment_click", ((ECPublicBottomScreenProduct) aCListenerS54S0200000_42.l0).getProductId()).LJII();
        try {
            Context context = ((PublicScreenBottomWidget) aCListenerS54S0200000_42.l1).c;
            String schema = ((ECPublicBottomScreenProduct) aCListenerS54S0200000_42.l0).getSchema();
            if (schema == null) {
                schema = "";
            }
            TransmitHandler transmitHandler = C0OP7.LIZ;
            C625110OXa.LIZIZ(context, schema);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pub.PublicScreenBottomWidget$handleResponse$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_publicscreen_PublicScreenBottomWidget$handleResponse$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.r.wid.pub.PublicScreenBottomWidget$handleResponse$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_publicscreen_PublicScreenBottomWidget$handleResponse$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        aCListenerS54S0200000_42.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            View view2 = ((CreateGroupShareQrCodeDialog) aCListenerS54S0200000_42.l0).failLayout;
            if (view2 != null) {
                ViewExtensionsKt.LJII(view2);
            }
            ShareQrCodeManager.LIZIZ(((CreateGroupShareQrCodeDialog) aCListenerS54S0200000_42.l0).config, (C20554115Oe) aCListenerS54S0200000_42.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.gr.CreateGroupShareQrCodeDialog$1$loadFail$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_share_group_CreateGroupShareQrCodeDialog$1$loadFail$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        C0G2R c0g2r;
        C160F c160f = (C160F) C0XUD.LIZ(((AnonymousClass1612) aCListenerS54S0200000_42.l0).itemView.getContext(), C160F.class);
        String simpleName = null;
        if (c160f != null) {
            c0g2r = c160f.h;
        } else {
            c0g2r = null;
        }
        C562600LvD.LIZ = c0g2r;
        Bundle bundle = new Bundle();
        bundle.putString("id", ((Aweme) aCListenerS54S0200000_42.l1).getAid());
        bundle.putString("video_from", "poi_bottom_map");
        bundle.putString("refer", "poi_map");
        bundle.putInt("profile_enterprise_type", ((Aweme) aCListenerS54S0200000_42.l1).getEnterpriseType());
        bundle.putInt("page_type", 23);
        bundle.putString("content_source", "poi_map");
        String str = ((AnonymousClass1612) aCListenerS54S0200000_42.l0).d;
        if (str == null) {
            str = "";
        }
        bundle.putString("related_gid", str);
        C16DW c16dw = new C16DW();
        AnonymousClass1612 anonymousClass1612 = (AnonymousClass1612) aCListenerS54S0200000_42.l0;
        c16dw.LJJJ = anonymousClass1612.a;
        c16dw.LJJJI = anonymousClass1612.b;
        c16dw.LJJIJL = anonymousClass1612.c;
        bundle.putSerializable("poi_feed_param", c16dw.LIZIZ());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((AnonymousClass1612) aCListenerS54S0200000_42.l0).itemView.getContext(), "//detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapAwemeViewHolder$bindClick$1", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiMapAwemeViewHolder$bindClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<RoutePlan> mutableLiveData;
        PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
        RoutePlan routePlan = poiMapOptHeaderViewHolder.f;
        RoutePlan routePlan2 = RoutePlan.RouteDrive;
        String simpleName = null;
        if (routePlan != routePlan2) {
            AnonymousClass1608.LIZJ(poiMapOptHeaderViewHolder.d, routePlan, routePlan2);
            C160D c160d = (C160D) aCListenerS54S0200000_42.l1;
            if (c160d != null) {
                numValueOf = Integer.valueOf(c160d.LIZLLL);
            } else {
                numValueOf = null;
            }
            if (AnonymousClass1607.LIZ(numValueOf)) {
                DmtToast.makeNeutralToast(((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).a.getContext(), R.string.__res_0x7f116a07, 0).show();
            } else {
                View view2 = ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).b.getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t91);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                AbstractC207476160p.LIZLLL((AbstractC207476160p) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, routePlan2, false, 6);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder2 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                poiMapOptHeaderViewHolder2.f = routePlan2;
                poiMapOptHeaderViewHolder2.m2(routePlan2, true);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteBus, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteRide, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteWalk, false);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder3 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                C160F c160f = poiMapOptHeaderViewHolder3.d;
                if (c160f != null && (mutableLiveData = c160f.r) != null) {
                    mutableLiveData.setValue(poiMapOptHeaderViewHolder3.f);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$initClickListener$1", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiMapOptHeaderViewHolder$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<RoutePlan> mutableLiveData;
        PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
        RoutePlan routePlan = poiMapOptHeaderViewHolder.f;
        RoutePlan routePlan2 = RoutePlan.RouteBus;
        String simpleName = null;
        if (routePlan != routePlan2) {
            AnonymousClass1608.LIZJ(poiMapOptHeaderViewHolder.d, routePlan, routePlan2);
            C160D c160d = (C160D) aCListenerS54S0200000_42.l1;
            if (c160d != null) {
                numValueOf = Integer.valueOf(c160d.LIZJ);
            } else {
                numValueOf = null;
            }
            if (AnonymousClass1607.LIZ(numValueOf)) {
                DmtToast.makeNeutralToast(((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).a.getContext(), R.string.__res_0x7f116a07, 0).show();
            } else {
                View view2 = ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).b.getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t91);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                AbstractC207476160p.LIZLLL((AbstractC207476160p) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, routePlan2, false, 6);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder2 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                poiMapOptHeaderViewHolder2.f = routePlan2;
                poiMapOptHeaderViewHolder2.m2(RoutePlan.RouteDrive, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(routePlan2, true);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteRide, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteWalk, false);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder3 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                C160F c160f = poiMapOptHeaderViewHolder3.d;
                if (c160f != null && (mutableLiveData = c160f.r) != null) {
                    mutableLiveData.setValue(poiMapOptHeaderViewHolder3.f);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$initClickListener$2", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiMapOptHeaderViewHolder$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        aCListenerS54S0200000_42.getClass();
        new C20579015Xt("livesdk_video_product_comment_click", ((ECPublicBottomScreenProduct) aCListenerS54S0200000_42.l0).getProductId()).LJII();
        try {
            Context context = ((PublicScreenBottomWidgetV2) aCListenerS54S0200000_42.l1).c;
            String schema = ((ECPublicBottomScreenProduct) aCListenerS54S0200000_42.l0).getSchema();
            if (schema == null) {
                schema = "";
            }
            TransmitHandler transmitHandler = C0OP7.LIZ;
            C625110OXa.LIZIZ(context, schema);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pub.PublicScreenBottomWidgetV2$handleResponse$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_publicscreen_PublicScreenBottomWidgetV2$handleResponse$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.r.wid.pub.PublicScreenBottomWidgetV2$handleResponse$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_publicscreen_PublicScreenBottomWidgetV2$handleResponse$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<RoutePlan> mutableLiveData;
        PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
        RoutePlan routePlan = poiMapOptHeaderViewHolder.f;
        RoutePlan routePlan2 = RoutePlan.RouteRide;
        String simpleName = null;
        if (routePlan != routePlan2) {
            AnonymousClass1608.LIZJ(poiMapOptHeaderViewHolder.d, routePlan, routePlan2);
            C160D c160d = (C160D) aCListenerS54S0200000_42.l1;
            if (c160d != null) {
                numValueOf = Integer.valueOf(c160d.LIZIZ);
            } else {
                numValueOf = null;
            }
            if (AnonymousClass1607.LIZ(numValueOf)) {
                DmtToast.makeNeutralToast(((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).a.getContext(), R.string.__res_0x7f116a07, 0).show();
            } else {
                View view2 = ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).b.getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t91);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                AbstractC207476160p.LIZLLL((AbstractC207476160p) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, routePlan2, false, 6);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder2 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                poiMapOptHeaderViewHolder2.f = routePlan2;
                poiMapOptHeaderViewHolder2.m2(RoutePlan.RouteDrive, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteBus, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(routePlan2, true);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteWalk, false);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder3 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                C160F c160f = poiMapOptHeaderViewHolder3.d;
                if (c160f != null && (mutableLiveData = c160f.r) != null) {
                    mutableLiveData.setValue(poiMapOptHeaderViewHolder3.f);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$initClickListener$3", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiMapOptHeaderViewHolder$initClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<RoutePlan> mutableLiveData;
        PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
        RoutePlan routePlan = poiMapOptHeaderViewHolder.f;
        RoutePlan routePlan2 = RoutePlan.RouteWalk;
        String simpleName = null;
        if (routePlan != routePlan2) {
            AnonymousClass1608.LIZJ(poiMapOptHeaderViewHolder.d, routePlan, routePlan2);
            C160D c160d = (C160D) aCListenerS54S0200000_42.l1;
            if (c160d != null) {
                numValueOf = Integer.valueOf(c160d.LIZ);
            } else {
                numValueOf = null;
            }
            if (AnonymousClass1607.LIZ(numValueOf)) {
                DmtToast.makeNeutralToast(((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).a.getContext(), R.string.__res_0x7f116a07, 0).show();
            } else {
                View view2 = ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).b.getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t91);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                AbstractC207476160p.LIZLLL((AbstractC207476160p) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, routePlan2, false, 6);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder2 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                poiMapOptHeaderViewHolder2.f = routePlan2;
                poiMapOptHeaderViewHolder2.m2(RoutePlan.RouteDrive, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteBus, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(RoutePlan.RouteRide, false);
                ((PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0).m2(routePlan2, true);
                PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder3 = (PoiMapOptHeaderViewHolder) aCListenerS54S0200000_42.l0;
                C160F c160f = poiMapOptHeaderViewHolder3.d;
                if (c160f != null && (mutableLiveData = c160f.r) != null) {
                    mutableLiveData.setValue(poiMapOptHeaderViewHolder3.f);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$initClickListener$4", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiMapOptHeaderViewHolder$initClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        C15IX c15ix = ((C19N0) aCListenerS54S0200000_42.l1).c;
        DevelopApp developApp = (DevelopApp) aCListenerS54S0200000_42.l0;
        C15IW c15iw = (C15IW) c15ix;
        c15iw.getClass();
        C21569919Mw.LJ().getClass();
        String simpleName = null;
        if (C21569919Mw.LJIIIZ()) {
            SmartRouter.buildRoute(c15iw.LIZ.getApplicationContext(), developApp.toUri("//openplatform/miniapp_debug_setting")).open();
        } else {
            DuxToast.showToast(c15iw.LIZ, R.string.__res_0x7f115c1c, (Drawable) null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.ada.DevelopModeAdapter$1", "com_ss_android_ugc_aweme_sandbox_adapter_DevelopModeAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        Integer numValueOf;
        CommentStatsLayout commentStatsLayout = (CommentStatsLayout) aCListenerS54S0200000_42.l0;
        CommentViewModel commentViewModel = commentStatsLayout.d;
        String simpleName = null;
        if (commentViewModel != null) {
            Context context = (Context) aCListenerS54S0200000_42.l1;
            C15UM c15um = C15UM.LIZ;
            Integer numValueOf2 = Integer.valueOf(commentViewModel.s);
            c15um.getClass();
            C15UM.LIZLLL(context, numValueOf2, "click_comment_sort", false);
            if (commentViewModel.s == 0) {
                ImageView imageView = commentStatsLayout.c;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f081937);
                }
                commentViewModel.s = 1;
                UIUtils.displayToast(context, ResourceHelper.Companion.getString(context, R.string.__res_0x7f11191f, new Object[0]));
            } else {
                ImageView imageView2 = commentStatsLayout.c;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f081936);
                }
                commentViewModel.s = 0;
                UIUtils.displayToast(context, ResourceHelper.Companion.getString(context, R.string.__res_0x7f11191e, new Object[0]));
            }
            StatTagItem curCheckedTagItem = commentViewModel.z.LJII;
            Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
            C15SE c15se = commentViewModel.z;
            c15se.getClass();
            c15se.LJII(curCheckedTagItem, true);
            Function0<Unit> function0 = commentStatsLayout.g;
            if (function0 != null) {
                function0.invoke();
            }
            CommentViewModel commentViewModel2 = commentStatsLayout.d;
            if (commentViewModel2 != null) {
                numValueOf = Integer.valueOf(commentViewModel2.s);
            } else {
                numValueOf = null;
            }
            C15UM.LIZLLL(context, numValueOf, "show_comment_sort", false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentStatsLayout$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentStatsLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        IProfile iProfile;
        IProfile iProfile2;
        aCListenerS54S0200000_42.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - C15JN.LIZ;
        if (j > 800) {
            C15JN.LIZ = jElapsedRealtime;
            ProfileNaviViewModel naviViewModel = ((ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l0).getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = ((ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            List<UserStruct> users = naviViewModel.Yk1(fragmentActivityRequireActivity).getUsers();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(users, 10));
            Iterator<T> it = users.iterator();
            while (it.hasNext()) {
                arrayList.add(((UserStruct) it.next()).getUid());
            }
            if (((ProfileNaviVirtualRoleState) aCListenerS54S0200000_42.l1).isMyself()) {
                if ((!arrayList.isEmpty()) && (iProfile2 = ProfileNaviService.LJII) != null) {
                    FragmentActivity fragmentActivityRequireActivity2 = ((ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l0).requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    iProfile2.enterProfile(fragmentActivityRequireActivity2, (String) arrayList.get(0));
                }
            } else if (arrayList.size() > 1 && (iProfile = ProfileNaviService.LJII) != null) {
                FragmentActivity fragmentActivityRequireActivity3 = ((ProfileNaviVirtualRoleFragment) aCListenerS54S0200000_42.l0).requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                iProfile.enterProfile(fragmentActivityRequireActivity3, (String) arrayList.get(1));
            }
        } else if (j < 0) {
            C15JN.LIZ = 0L;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.virtualRole.ProfileNaviVirtualRoleFragment$initUIElements$2", "com_bytedance_ies_ui_for_d_view_virtualRole_ProfileNaviVirtualRoleFragment$initUIElements$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName = null;
        ((MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).G.LIZJ("groupon_share_click", "groupon_payment", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "share");
        linkedHashMap.put("enter_from", "project_detail_page");
        String strLJ = ((C20688215qf) aCListenerS54S0200000_42.l1).LJ();
        if (strLJ != null && strLJ.length() != 0) {
            Intrinsics.checkNotNull(strLJ);
            linkedHashMap.putAll(HostServiceUtilsKt.LJJJJLL().LJJJI(strLJ));
        }
        ((MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).G.LIZIZ("groupbuy_detail_click", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = ((MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).T;
        if (str != null) {
            linkedHashMap2.put("activity_id", str);
        }
        String str2 = ((MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).U;
        if (str2 != null) {
            linkedHashMap2.put("enterprise_tab_extra", str2);
        }
        List<String> list = C028M.LIZ;
        String strLIZ = C028M.LIZ(((C20688215qf) aCListenerS54S0200000_42.l1).LJIILLIIL(), linkedHashMap2);
        String strLIZ2 = C028M.LIZ(((C20688215qf) aCListenerS54S0200000_42.l1).LJI(), linkedHashMap2);
        C20687215qV c20687215qV = new C20687215qV(((C20688215qf) aCListenerS54S0200000_42.l1).LJIIL(), strLIZ2, CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), ((C20688215qf) aCListenerS54S0200000_42.l1).LJIILIIL(), strLIZ, "share_native", ((C20688215qf) aCListenerS54S0200000_42.l1).LJII(), CollectionsKt__CollectionsKt.listOf((Object[]) new C14PZ[]{new C14PZ("chat_merge", "", 1, null), new C14PZ("weixin_moments", "", 5, null), new C14PZ("weixin", "", 5, null), new C14PZ("qq", "", 5, null), new C14PZ("weibo", "", 5, null)}));
        MenuGoodsHeaderView menuGoodsHeaderView = (MenuGoodsHeaderView) aCListenerS54S0200000_42.l0;
        C20688215qf c20688215qf = (C20688215qf) aCListenerS54S0200000_42.l1;
        menuGoodsHeaderView.getClass();
        InterfaceC20692015rH interfaceC20692015rHLJJJJLL = HostServiceUtilsKt.LJJJJLL();
        if (interfaceC20692015rHLJJJJLL != null) {
            Context context = menuGoodsHeaderView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            interfaceC20692015rHLJJJJLL.LJJIZ((Activity) context, C20688315qg.LIZ(c20687215qV, c20688215qf), menuGoodsHeaderView.G.LIZ(), menuGoodsHeaderView.T, menuGoodsHeaderView.F.getTraceSessionId(), menuGoodsHeaderView.getRootView(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.MenuGoodsHeaderView$handleShareButton$1", "com_bytedance_locallife_pdp_view_MenuGoodsHeaderView$handleShareButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName = null;
        ((OldGoodsHeaderView) aCListenerS54S0200000_42.l0).F.LIZJ("groupon_share_click", "groupon_payment", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "share");
        linkedHashMap.put("enter_from", "project_detail_page");
        String strLJ = ((C20688215qf) aCListenerS54S0200000_42.l1).LJ();
        if (strLJ != null && strLJ.length() != 0) {
            Intrinsics.checkNotNull(strLJ);
            linkedHashMap.putAll(HostServiceUtilsKt.LJJJJLL().LJJJI(strLJ));
        }
        ((OldGoodsHeaderView) aCListenerS54S0200000_42.l0).F.LIZIZ("groupbuy_detail_click", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = ((OldGoodsHeaderView) aCListenerS54S0200000_42.l0).S;
        if (str != null) {
            linkedHashMap2.put("activity_id", str);
        }
        String str2 = ((OldGoodsHeaderView) aCListenerS54S0200000_42.l0).T;
        if (str2 != null) {
            linkedHashMap2.put("enterprise_tab_extra", str2);
        }
        List<String> list = C028M.LIZ;
        String strLIZ = C028M.LIZ(((C20688215qf) aCListenerS54S0200000_42.l1).LJIILLIIL(), linkedHashMap2);
        String strLIZ2 = C028M.LIZ(((C20688215qf) aCListenerS54S0200000_42.l1).LJI(), linkedHashMap2);
        C20687215qV c20687215qV = new C20687215qV(((C20688215qf) aCListenerS54S0200000_42.l1).LJIIL(), strLIZ2, CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), ((C20688215qf) aCListenerS54S0200000_42.l1).LJIILIIL(), strLIZ, "share_native", ((C20688215qf) aCListenerS54S0200000_42.l1).LJII(), CollectionsKt__CollectionsKt.listOf((Object[]) new C14PZ[]{new C14PZ("chat_merge", "", 1, null), new C14PZ("weixin_moments", "", 5, null), new C14PZ("weixin", "", 5, null), new C14PZ("qq", "", 5, null), new C14PZ("weibo", "", 5, null)}));
        OldGoodsHeaderView oldGoodsHeaderView = (OldGoodsHeaderView) aCListenerS54S0200000_42.l0;
        C20688215qf c20688215qf = (C20688215qf) aCListenerS54S0200000_42.l1;
        oldGoodsHeaderView.getClass();
        InterfaceC20692015rH interfaceC20692015rHLJJJJLL = HostServiceUtilsKt.LJJJJLL();
        Context context = oldGoodsHeaderView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        interfaceC20692015rHLJJJJLL.LJJIZ((Activity) context, C20688315qg.LIZ(c20687215qV, c20688215qf), oldGoodsHeaderView.F.LIZ(), oldGoodsHeaderView.S, oldGoodsHeaderView.E.getTraceSessionId(), oldGoodsHeaderView.getRootView(), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.OldGoodsHeaderView$handleShareButton$1", "com_bytedance_locallife_pdp_view_OldGoodsHeaderView$handleShareButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        PoiSpuEntryStruct entryStruct;
        String url;
        PoiSpuEntryStruct entryStruct2;
        Integer schemaType;
        String str;
        SimplePoiInfoStruct poiInfo;
        PoiSpuStruct poiSpuStructLJFF;
        String str2;
        SimplePoiInfoStruct poiInfo2;
        PoiSpuStruct poiSpuStructLJFF2;
        DitoPoiCollectGroupBuyCard ditoPoiCollectGroupBuyCard = (DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0;
        String str3 = ditoPoiCollectGroupBuyCard.w;
        String simpleName = null;
        if (str3 != null) {
            Object obj = ditoPoiCollectGroupBuyCard.getDitoViewModel().z.get("enter_from");
            if (obj instanceof String) {
                str2 = (String) obj;
            } else {
                str2 = null;
            }
            int position = ditoPoiCollectGroupBuyCard.getPosition();
            C207526162n c207526162n = ditoPoiCollectGroupBuyCard.x;
            if (c207526162n != null && (poiSpuStructLJFF2 = c207526162n.LJFF()) != null) {
                poiInfo2 = poiSpuStructLJFF2.getPoiInfo();
            } else {
                poiInfo2 = null;
            }
            EventMapBuilder eventMapBuilderLIZLLL = C207521162i.LIZLLL("collection_goods", "click_collection_goods", str2, position, poiInfo2, "collection_poi");
            eventMapBuilderLIZLLL.appendParam("detail_enter_page", "collection_poi");
            eventMapBuilderLIZLLL.appendParam("detail_enter_method", "click_goods");
            C167H.LJII(str3, new HashMap(eventMapBuilderLIZLLL.builder()));
        }
        PoiSpuStruct poiSpuStructLJFF3 = ((C207526162n) aCListenerS54S0200000_42.l1).LJFF();
        if (poiSpuStructLJFF3 != null && (entryStruct = poiSpuStructLJFF3.getEntryStruct()) != null && (url = entryStruct.getUrl()) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            String str4 = ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).w;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            builderBuildUpon.appendQueryParameter("trace_session_id", str4);
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C029F c029fLIZ = C029G.LIZ(string);
            String str6 = ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).w;
            if (str6 != null) {
                str5 = str6;
            }
            c029fLIZ.LIZ("trace_session_id", str5);
            String string2 = c029fLIZ.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Context context = ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PoiSpuStruct poiSpuStructLJFF4 = ((C207526162n) aCListenerS54S0200000_42.l1).LJFF();
            if (poiSpuStructLJFF4 != null && (entryStruct2 = poiSpuStructLJFF4.getEntryStruct()) != null && (schemaType = entryStruct2.getSchemaType()) != null) {
                C207522162j.LIZIZ(schemaType.intValue(), context, string2);
                int position2 = ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).getPosition();
                Object obj2 = ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).getDitoViewModel().z.get("enter_from");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                C207526162n c207526162n2 = ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).x;
                if (c207526162n2 != null && (poiSpuStructLJFF = c207526162n2.LJFF()) != null) {
                    poiInfo = poiSpuStructLJFF.getPoiInfo();
                } else {
                    poiInfo = null;
                }
                EventMapBuilder eventMapBuilderLIZJ = C207521162i.LIZJ(position2, str, poiInfo, ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).x, "collection_goods", "collection_poi", new Function1[0]);
                C207521162i.LIZIZ(eventMapBuilderLIZJ, ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).getDitoViewModel());
                C207521162i.LIZ(eventMapBuilderLIZJ, ((DitoPoiCollectGroupBuyCard) aCListenerS54S0200000_42.l0).getDitoViewModel());
                Map<String, String> mapBuilder = eventMapBuilderLIZJ.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("collection_goods_click", mapBuilder);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectGroupBuyCard$onBindData$9", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectGroupBuyCard$onBindData$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        SimplePoiInfoStruct simplePoiInfoStructLJ;
        SimplePoiInfoStruct simplePoiInfoStructLJ2;
        C207532162t c207532162tLIZJ;
        C207532162t c207532162tLIZJ2;
        C207530162r c207530162r = (C207530162r) aCListenerS54S0200000_42.l0;
        C943603fj model = c207530162r.getModel();
        String simpleName = null;
        if (model != null && (c207532162tLIZJ2 = model.LIZJ()) != null) {
            simplePoiInfoStructLJ = c207532162tLIZJ2.LJ();
        } else {
            simplePoiInfoStructLJ = null;
        }
        c207530162r.LJJJLL(simplePoiInfoStructLJ, "cover");
        C207530162r c207530162r2 = (C207530162r) aCListenerS54S0200000_42.l0;
        Aweme awemeLIZ = ((C207532162t) aCListenerS54S0200000_42.l1).LIZ();
        if (awemeLIZ == null) {
            c207530162r2.getClass();
        } else {
            C943603fj model2 = c207530162r2.getModel();
            if (model2 != null && (c207532162tLIZJ = model2.LIZJ()) != null) {
                simplePoiInfoStructLJ2 = c207532162tLIZJ.LJ();
            } else {
                simplePoiInfoStructLJ2 = null;
            }
            PoiBundle poiBundleLJJJLIIL = c207530162r2.LJJJLIIL(simplePoiInfoStructLJ2);
            C943603fj model3 = c207530162r2.getModel();
            Intrinsics.checkNotNull(model3);
            C166Q.LIZJ("collection_poi", model3);
            Bundle bundle = new Bundle();
            bundle.putString("id", awemeLIZ.getAid());
            bundle.putString("refer", "life_personal_favourite_page");
            bundle.putString("enter_method", "click_like_video");
            bundle.putString("video_from", "poi_page");
            bundle.putInt("profile_enterprise_type", awemeLIZ.getEnterpriseType());
            bundle.putInt("page_type", 10);
            bundle.putString("previous_page", poiBundleLJJJLIIL.from);
            bundle.putString("related_gid", poiBundleLJJJLIIL.awemeid);
            bundle.putString("life_enter_method", "click_like_video_label");
            bundle.putString("previous_enter_from", C163C.LJ(c207530162r2.getDitoViewModel()));
            bundle.putString("previous_enter_method", C163C.LJFF(c207530162r2.getDitoViewModel()));
            JSONObject jSONObject = new JSONObject();
            C163C.LIZ(jSONObject, c207530162r2.getDitoViewModel());
            bundle.putString("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            AnonymousClass1662.LIZ(C2320308wI.LIZ(c207530162r2), bundle, c207530162r2, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoCollectDiggCardView$onBindData$5", "com_ss_android_ugc_aweme_collect_component_DitoCollectDiggCardView$onBindData$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        String simpleName;
        DitoPoiCollectCardNew ditoPoiCollectCardNew;
        C929003dN model;
        C207527162o c207527162oLIZJ;
        Aweme awemeLIZ;
        SimplePoiInfoStruct simplePoiInfoStructLJI;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS54S0200000_42.l0) && (model = (ditoPoiCollectCardNew = (DitoPoiCollectCardNew) aCListenerS54S0200000_42.l1).getModel()) != null && (c207527162oLIZJ = model.LIZJ()) != null && (awemeLIZ = c207527162oLIZJ.LIZ()) != null && (simplePoiInfoStructLJI = c207527162oLIZJ.LJI()) != null) {
            DitoViewModel ditoViewModel = ditoPoiCollectCardNew.getDitoViewModel();
            int position = ditoPoiCollectCardNew.getPosition();
            Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
            PoiBundle poiBundle = new PoiBundle();
            poiBundle.poiId = simplePoiInfoStructLJI.getPoiId();
            poiBundle.poiName = simplePoiInfoStructLJI.getPoiName();
            poiBundle.from = "life_personal_favourite_page";
            poiBundle.enterMethod = "click_like_video_label";
            poiBundle.filterOption = C207521162i.LJFF(ditoViewModel);
            poiBundle.sortOption = C207521162i.LJIIIIZZ(ditoViewModel);
            poiBundle.collectRank = String.valueOf(position);
            Pair<String, String> pairLJII = C207521162i.LJII(ditoViewModel);
            poiBundle.quickFilterTypeService = pairLJII.getFirst();
            poiBundle.quickFilterTypeClass = pairLJII.getSecond();
            poiBundle.tabName = "collection_poi";
            C163C.LIZIZ(ditoViewModel, poiBundle);
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObject = new JSONObject();
            C163C.LIZ(jSONObject, ditoViewModel);
            if (!TextUtils.isEmpty(ditoViewModel.y.get("life_homepage_fresh_type"))) {
                map.put("life_homepage_fresh_type", ditoViewModel.y.get("life_homepage_fresh_type"));
                try {
                    jSONObject.put("life_homepage_fresh_type", ditoViewModel.y.get("life_homepage_fresh_type"));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.uti.col10", "apcol5mpar", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            map.put("tab_city", ditoViewModel.y.get("tab_city"));
            map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            poiBundle.extraSessionParams = map;
            C2401111IsM.LIZIZ.LLLLLILLIL().LJFF();
            NearbyStateMobHelper nearbyStateMobHelper = NearbyStateMobHelper.LIZ;
            String tabName = poiBundle.tabName;
            Intrinsics.checkNotNullExpressionValue(tabName, "tabName");
            nearbyStateMobHelper.LJIILLIIL(tabName, poiBundle.extraSessionParams);
            C207531162s.LIZIZ(awemeLIZ, ditoPoiCollectCardNew, poiBundle);
            ditoPoiCollectCardNew.LJJJLZIJ(new ALambdaS926S0100000_42(ditoPoiCollectCardNew, 158));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.col.com3.DitoPoiCollectCardNew$setCardClickListener$lambda$25$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectCardNew$setCardClickListener$lambda$25$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String url;
        String url2;
        String string;
        String productType;
        String str;
        boolean z;
        Bundle arguments;
        Bundle arguments2;
        CollectionGrouponInfo grouponInfo = ((CollectionGood) aCListenerS54S0200000_42.l0).getGrouponInfo();
        String simpleName = null;
        if (grouponInfo != null) {
            url = grouponInfo.getUrl();
        } else {
            url = null;
        }
        if (!TextUtils.isEmpty(url)) {
            CollectionGrouponInfo grouponInfo2 = ((CollectionGood) aCListenerS54S0200000_42.l0).getGrouponInfo();
            if (grouponInfo2 != null) {
                url2 = grouponInfo2.getUrl();
            } else {
                url2 = null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(url2).buildUpon();
            if (builderBuildUpon != null) {
                C20626915gm c20626915gm = (C20626915gm) aCListenerS54S0200000_42.l1;
                Fragment fragment = c20626915gm.g;
                if (fragment != null && (arguments2 = fragment.getArguments()) != null && arguments2.getBoolean("is_my_profile", false)) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                builderBuildUpon.appendQueryParameter("detail_enter_page", str);
                builderBuildUpon.appendQueryParameter("detail_enter_method", "click_goods_list");
                String strK2 = c20626915gm.k2(c20626915gm.a, null);
                if (AnchorV3ParamKt.isNotNullOrEmpty(strK2)) {
                    builderBuildUpon.appendQueryParameter("source_btm_token", strK2);
                }
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                HashMap<String, String> map = new HashMap<>();
                map.put("tab_name", "collection_goods");
                InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService = ProfileServiceImpl.LIZ().collectionFolderService();
                if (interfaceC19284810PzCollectionFolderService != null) {
                    Fragment fragment2 = c20626915gm.g;
                    if (fragment2 != null && (arguments = fragment2.getArguments()) != null) {
                        z = arguments.getBoolean("is_my_profile", false);
                    } else {
                        z = false;
                    }
                    String strLIZLLL = interfaceC19284810PzCollectionFolderService.LIZLLL(fragment2, z);
                    if (strLIZLLL != null && strLIZLLL.length() > 0) {
                        map.put("previous_enter_from", strLIZLLL);
                        if (!z) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("personal_enter_page", strLIZLLL);
                                map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.col1.col22", "apper5enpagifnee", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                    String strLJFF = interfaceC19284810PzCollectionFolderService.LJFF(fragment2, z);
                    if (strLJFF != null && strLJFF.length() > 0) {
                        map.put("previous_enter_method", strLJFF);
                    }
                }
                builderBuildUpon.appendQueryParameter("trace_session_id", iPoiServiceLLJJJJLIIL.generateSession(map));
            } else {
                builderBuildUpon = null;
            }
            Context context = ((C20626915gm) aCListenerS54S0200000_42.l1).a.getContext();
            if (builderBuildUpon == null || (string = builderBuildUpon.toString()) == null) {
                string = "";
            }
            SmartRouter.buildRoute(context, string).open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "collection_goods");
            CollectionGrouponInfo grouponInfo3 = ((CollectionGood) aCListenerS54S0200000_42.l0).getGrouponInfo();
            if (grouponInfo3 != null) {
                productType = grouponInfo3.getProductType();
            } else {
                productType = null;
            }
            eventMapBuilderNewBuilder.appendParam("service_type", PoiMobConstants.LIZ(productType));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter", "com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$5", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$5__onClick$___twin___", "(Landroid/view/View;)V", "0");
            BstSDK.INSTANCE.clickTrack(((C20626915gm) aCListenerS54S0200000_42.l1).i2("click_product"));
            C20626915gm c20626915gm2 = (C20626915gm) aCListenerS54S0200000_42.l1;
            InterfaceC20626815gl interfaceC20626815gl = c20626915gm2.d;
            c20626915gm2.getItemPosition();
            interfaceC20626815gl.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$5", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String url;
        String url2;
        String string;
        String productType;
        String str;
        boolean z;
        Bundle arguments;
        Bundle arguments2;
        CollectionGrouponInfo grouponInfo = ((CollectionGood) aCListenerS54S0200000_42.l0).getGrouponInfo();
        String simpleName = null;
        if (grouponInfo != null) {
            url = grouponInfo.getUrl();
        } else {
            url = null;
        }
        if (!TextUtils.isEmpty(url)) {
            CollectionGrouponInfo grouponInfo2 = ((CollectionGood) aCListenerS54S0200000_42.l0).getGrouponInfo();
            if (grouponInfo2 != null) {
                url2 = grouponInfo2.getUrl();
            } else {
                url2 = null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(url2).buildUpon();
            if (builderBuildUpon != null) {
                C20627015gn c20627015gn = (C20627015gn) aCListenerS54S0200000_42.l1;
                Fragment fragment = c20627015gn.g;
                if (fragment != null && (arguments2 = fragment.getArguments()) != null && arguments2.getBoolean("is_my_profile", false)) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                builderBuildUpon.appendQueryParameter("detail_enter_page", str);
                builderBuildUpon.appendQueryParameter("detail_enter_method", "click_goods_list");
                String strJ2 = c20627015gn.j2(c20627015gn.a, null);
                if (AnchorV3ParamKt.isNotNullOrEmpty(strJ2)) {
                    builderBuildUpon.appendQueryParameter("source_btm_token", strJ2);
                }
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                HashMap<String, String> map = new HashMap<>();
                map.put("tab_name", "collection_goods");
                InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService = ProfileServiceImpl.LIZ().collectionFolderService();
                if (interfaceC19284810PzCollectionFolderService != null) {
                    Fragment fragment2 = c20627015gn.g;
                    if (fragment2 != null && (arguments = fragment2.getArguments()) != null) {
                        z = arguments.getBoolean("is_my_profile", false);
                    } else {
                        z = false;
                    }
                    String strLIZLLL = interfaceC19284810PzCollectionFolderService.LIZLLL(fragment2, z);
                    if (strLIZLLL != null && strLIZLLL.length() > 0) {
                        map.put("previous_enter_from", strLIZLLL);
                        if (!z) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("personal_enter_page", strLIZLLL);
                                map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.col1.col26", "apper5enpagifnee", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                    String strLJFF = interfaceC19284810PzCollectionFolderService.LJFF(fragment2, z);
                    if (strLJFF != null && strLJFF.length() > 0) {
                        map.put("previous_enter_method", strLJFF);
                    }
                }
                builderBuildUpon.appendQueryParameter("trace_session_id", iPoiServiceLLJJJJLIIL.generateSession(map));
            } else {
                builderBuildUpon = null;
            }
            Context context = ((C20627015gn) aCListenerS54S0200000_42.l1).a.getContext();
            if (builderBuildUpon == null || (string = builderBuildUpon.toString()) == null) {
                string = "";
            }
            SmartRouter.buildRoute(context, string).open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "collection_goods");
            CollectionGrouponInfo grouponInfo3 = ((CollectionGood) aCListenerS54S0200000_42.l0).getGrouponInfo();
            if (grouponInfo3 != null) {
                productType = grouponInfo3.getProductType();
            } else {
                productType = null;
            }
            eventMapBuilderNewBuilder.appendParam("service_type", PoiMobConstants.LIZ(productType));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter", "com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$3", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
            BstSDK.INSTANCE.clickTrack(((C20627015gn) aCListenerS54S0200000_42.l1).h2("click_product"));
            C20627015gn c20627015gn2 = (C20627015gn) aCListenerS54S0200000_42.l1;
            InterfaceC20626815gl interfaceC20626815gl = c20627015gn2.d;
            c20627015gn2.getItemPosition();
            interfaceC20626815gl.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$3", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName = null;
        if (((CornerExtensionsView) aCListenerS54S0200000_42.l0).i.invoke().booleanValue()) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            int i = 0;
            if (iAccountUserServiceUserService != null && !iAccountUserServiceUserService.isLogin()) {
                AccountProxyService.showLogin((Context) aCListenerS54S0200000_42.l1, "homepage_hot", "click_plus_entrance", new Bundle(), null);
            } else {
                List<C20611215eF> list = ((CornerExtensionsView) aCListenerS54S0200000_42.l0).g;
                if (list != null && !list.isEmpty()) {
                    if (!((CornerExtensionsView) aCListenerS54S0200000_42.l0).getPopupWindow().isShowing()) {
                        ((CornerExtensionsView) aCListenerS54S0200000_42.l0).getPopupWindow().LIZLLL(((CornerExtensionsView) aCListenerS54S0200000_42.l0).g);
                        CornerExtensionsOperationsPopupWindow popupWindow = ((CornerExtensionsView) aCListenerS54S0200000_42.l0).getPopupWindow();
                        C20611015eD popupWindowAnchorOffSet = ((CornerExtensionsView) aCListenerS54S0200000_42.l0).getPopupWindowAnchorOffSet();
                        float f = ((CornerExtensionsView) aCListenerS54S0200000_42.l0).getPopupWindowAnchorOffSet().LIZ;
                        if (ViewUtils.LJI(((CornerExtensionsView) aCListenerS54S0200000_42.l0).getDotView())) {
                            i = -2;
                        }
                        C20611015eD c20611015eDLIZ = C20611015eD.LIZ(popupWindowAnchorOffSet, f + i);
                        popupWindow.getClass();
                        Intrinsics.checkNotNullParameter(c20611015eDLIZ, "<set-?>");
                        popupWindow.LJIILL = c20611015eDLIZ;
                        ((CornerExtensionsView) aCListenerS54S0200000_42.l0).getPopupWindow().LIZJ(((CornerExtensionsView) aCListenerS54S0200000_42.l0).m833getIconView());
                        ((CornerExtensionsView) aCListenerS54S0200000_42.l0).getDotView().clearAnimation();
                        Function1<? super View, Unit> function1 = ((CornerExtensionsView) aCListenerS54S0200000_42.l0).h;
                        if (function1 != null) {
                            Intrinsics.checkNotNull(view);
                            function1.invoke(view);
                        }
                    }
                } else {
                    Function1<? super View, Unit> function12 = ((CornerExtensionsView) aCListenerS54S0200000_42.l0).h;
                    if (function12 != null) {
                        Intrinsics.checkNotNull(view);
                        function12.invoke(view);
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
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.ui.CornerExtensionsView$2", "com_ss_android_ugc_aweme_familiar_ui_CornerExtensionsView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        C15KM c15km;
        SkyEyeContentConfig skyEyeContentConfig;
        LifecycleCoroutineScope lifecycleScope;
        String str;
        Object next;
        StandardFloaterPanel standardFloaterPanel = (StandardFloaterPanel) aCListenerS54S0200000_42.l0;
        Intrinsics.checkNotNull(view);
        SkyEyeButton config = (SkyEyeButton) aCListenerS54S0200000_42.l1;
        standardFloaterPanel.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        List list = null;
        if (!C1373505Ja.LIZIZ(view, 1200) && !PlatformAbility.LIZIZ.getInnerPush().LJII() && (c15km = standardFloaterPanel.LIZIZ) != null) {
            String strLIZLLL = config.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = config.LJFF();
            }
            List<SkyEyeContentConfig> listLIZIZ = c15km.LJ.LIZIZ();
            if (listLIZIZ != null) {
                Iterator<T> it = listLIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        SkyEyeContentConfig skyEyeContentConfig2 = (SkyEyeContentConfig) next;
                        if (skyEyeContentConfig2 != null && skyEyeContentConfig2.LIZ() != null && Intrinsics.areEqual(skyEyeContentConfig2.LIZ(), config.LIZJ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                skyEyeContentConfig = (SkyEyeContentConfig) next;
            } else {
                skyEyeContentConfig = null;
            }
            if (skyEyeContentConfig != null) {
                C20543415Kb.LIZ(ActivityStack.getTopActivity(), c15km.LIZ, c15km.LIZIZ, c15km.LIZJ, c15km.LIZLLL, skyEyeContentConfig, "floater");
                standardFloaterPanel.LIZ();
            } else {
                String strLJIIJJI = GsonUtil.LJIIJJI(CollectionsKt__CollectionsJVMKt.listOf(new C15KJ(Integer.valueOf(standardFloaterPanel.LIZIZ()), strLIZLLL, null)));
                if (strLJIIJJI == null) {
                    strLJIIJJI = "";
                }
                List<String> listLIZ = config.LIZ();
                if (listLIZ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZ) {
                        String str2 = (String) obj;
                        if (str2 != null && str2.length() != 0) {
                            arrayList.add(obj);
                        }
                    }
                    list = CollectionsKt___CollectionsKt.toList(arrayList);
                }
                if ((list instanceof List) && list != null && !list.isEmpty()) {
                    WeakReference weakReference = new WeakReference(standardFloaterPanel.LIZJ);
                    WeakReference weakReference2 = new WeakReference(standardFloaterPanel);
                    Context context = standardFloaterPanel.LIZJ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
                    if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new BaseFloaterPanel$handleButtonClick$1(list, weakReference, c15km, strLJIIJJI, weakReference2, null), 3, null);
                    }
                } else {
                    C15KU.LIZIZ(c15km.LIZJ, c15km.LIZ, c15km.LIZIZ, c15km.LIZLLL, strLJIIJJI);
                    standardFloaterPanel.LIZ();
                }
            }
            JSONObject jSONObject = new JSONObject();
            C15KM c15km2 = standardFloaterPanel.LIZIZ;
            if (c15km2 == null || (str = c15km2.LIZIZ) == null) {
                str = "";
            }
            jSONObject.put("toast_code", str);
            jSONObject.put("config_id", standardFloaterPanel.LIZIZ());
            jSONObject.put("ui_type", standardFloaterPanel.LIZJ());
            jSONObject.put("action_type", "click_button");
            jSONObject.put("report_value", strLIZLLL);
            jSONObject.put("skyeye_extra", c15km.LIZLLL);
            C1866710yZG.LJI("im_warning_global_floater", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS54S0200000_42.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.glo.flo38.pa.StandardFloaterPanel$bindButton$1", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_global_floater_panel_StandardFloaterPanel$bindButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        int size;
        boolean z;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        FragmentManager fragmentManagerLIZ;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        aCListenerS54S0200000_42.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            AddCompilationViewModel addCompilationViewModel = ((AddCompilationPublishExtension) aCListenerS54S0200000_42.l0).n;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null) {
                size = ((ArrayList) listNl1).size();
            } else {
                size = 0;
            }
            if (size == 0) {
                z = true;
            } else {
                z = false;
            }
            AddCompilationPublishExtension addCompilationPublishExtension = (AddCompilationPublishExtension) aCListenerS54S0200000_42.l0;
            if (addCompilationPublishExtension.p) {
                Context context = view.getContext();
                if (context != null) {
                    DuxToast.showText(context, C817760Vvn.LJFF(R.string.__res_0x7f115d78));
                }
            } else if (!addCompilationPublishExtension.o) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115d77);
                if (strLJFF == null) {
                    strLJFF = "";
                }
                linkedHashMap.put("toast_content", strLJFF);
                C20840716aA.LIZIZ("video_post_page", linkedHashMap, z);
                Context context2 = view.getContext();
                if (context2 != null) {
                    DuxToast.showText(context2, C817760Vvn.LJFF(R.string.__res_0x7f115d77));
                }
            } else {
                C20840716aA.LJ("video_post_page", addCompilationPublishExtension.f11299m, z);
                if (!z) {
                    C20842216aP c20842216aP = CompilationCollectionListDialog.Companion;
                    InterfaceC20840316a6 interfaceC20840316a6 = ((AddCompilationPublishExtension) aCListenerS54S0200000_42.l0).c;
                    if (interfaceC20840316a6 != null) {
                        fragmentManagerLIZ = interfaceC20840316a6.LIZ();
                    } else {
                        fragmentManagerLIZ = null;
                    }
                    HashMap<String, String> map = ((AddCompilationPublishExtension) aCListenerS54S0200000_42.l0).f11299m;
                    c20842216aP.getClass();
                    C20842216aP.LIZ(fragmentManagerLIZ, "video_post_page", null, map);
                } else {
                    String strLJI = C10Z3.LIZ().LJI();
                    if (strLJI != null && strLJI.length() > 0 && (strLIZ = AnonymousClass0958.LIZ(strLJI, "user_id", AccountProxyService.userService().getCurUserId())) != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "enter_from", "video_post_page")) != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ2, "create_source", "4")) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "enter_method", "default")) != null) {
                        SmartRouter.buildRoute(((AVPublishExtensionComponent) aCListenerS54S0200000_42.l1).getComponentContext(), strLIZ4).open();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ5 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ5);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pu.ui.AddCompilationPublishExtension$onCreate$3", "com_ss_android_ugc_aweme_mix_publish_ui_AddCompilationPublishExtension$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        int size;
        boolean z;
        MixStruct mixStruct;
        String str;
        FrameLayout rightClickRegion;
        FrameLayout rightClickRegion2;
        FrameLayout rightClickRegion3;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        FragmentManager fragmentManagerLIZ;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        aCListenerS54S0200000_42.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            AddCompilationViewModel addCompilationViewModel = ((AddCompilationPublishExtension) aCListenerS54S0200000_42.l0).n;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null) {
                size = ((ArrayList) listNl1).size();
            } else {
                size = 0;
            }
            if (size == 0) {
                z = true;
            } else {
                z = false;
            }
            AddCompilationPublishExtension addCompilationPublishExtension = (AddCompilationPublishExtension) aCListenerS54S0200000_42.l0;
            if (addCompilationPublishExtension.p) {
                Context context = view.getContext();
                if (context != null) {
                    DuxToast.showText(context, C817760Vvn.LJFF(R.string.__res_0x7f115d78));
                }
            } else if (!addCompilationPublishExtension.o) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115d77);
                if (strLJFF == null) {
                    strLJFF = "";
                }
                linkedHashMap.put("toast_content", strLJFF);
                C20840716aA.LIZIZ("video_post_page", linkedHashMap, z);
                Context context2 = view.getContext();
                if (context2 != null) {
                    DuxToast.showText(context2, C817760Vvn.LJFF(R.string.__res_0x7f115d77));
                }
            } else {
                AddCompilationViewModel addCompilationViewModel2 = addCompilationPublishExtension.n;
                if (addCompilationViewModel2 != null) {
                    mixStruct = addCompilationViewModel2.e;
                } else {
                    mixStruct = null;
                }
                if (mixStruct == null) {
                    C20840716aA.LJ("video_post_page", addCompilationPublishExtension.f11299m, z);
                    if (!z) {
                        C20842216aP c20842216aP = CompilationCollectionListDialog.Companion;
                        InterfaceC20840316a6 interfaceC20840316a6 = ((AddCompilationPublishExtension) aCListenerS54S0200000_42.l0).c;
                        if (interfaceC20840316a6 != null) {
                            fragmentManagerLIZ = interfaceC20840316a6.LIZ();
                        } else {
                            fragmentManagerLIZ = null;
                        }
                        HashMap<String, String> map = ((AddCompilationPublishExtension) aCListenerS54S0200000_42.l0).f11299m;
                        c20842216aP.getClass();
                        C20842216aP.LIZ(fragmentManagerLIZ, "video_post_page", null, map);
                    } else {
                        String strLJI = C10Z3.LIZ().LJI();
                        if (strLJI != null && strLJI.length() > 0 && (strLIZ = AnonymousClass0958.LIZ(strLJI, "user_id", AccountProxyService.userService().getCurUserId())) != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "enter_from", "video_post_page")) != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ2, "create_source", "4")) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "enter_method", "default")) != null) {
                            SmartRouter.buildRoute(((AVPublishExtensionComponent) aCListenerS54S0200000_42.l1).getComponentContext(), strLIZ4).open();
                        }
                    }
                } else {
                    Context componentContext = ((AVPublishExtensionComponent) aCListenerS54S0200000_42.l1).getComponentContext();
                    if (addCompilationPublishExtension.j) {
                        str = "create_compilation_cell_cancel";
                    } else {
                        str = "add_compilation_cell_cancel";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobSettingCancel", "(Ljava/lang/String;Z)V", "0");
                    CrashlyticsWrapper.log("AddCompilation", "unselected compilation");
                    if (!addCompilationPublishExtension.j && !Intrinsics.areEqual(addCompilationPublishExtension.g, addCompilationPublishExtension.f)) {
                        C20835816Yn c20835816Yn = addCompilationPublishExtension.d;
                        if (c20835816Yn != null && (rightClickRegion3 = c20835816Yn.getRightClickRegion()) != null) {
                            rightClickRegion3.setContentDescription("已取消加入合集");
                        }
                        C20835816Yn c20835816Yn2 = addCompilationPublishExtension.d;
                        if (c20835816Yn2 != null && (rightClickRegion2 = c20835816Yn2.getRightClickRegion()) != null) {
                            rightClickRegion2.sendAccessibilityEvent(1);
                        }
                        C20835816Yn c20835816Yn3 = addCompilationPublishExtension.d;
                        if (c20835816Yn3 != null && (rightClickRegion = c20835816Yn3.getRightClickRegion()) != null) {
                            rightClickRegion.setContentDescription("取消加入合集，按钮");
                        }
                        addCompilationPublishExtension.LIZ(false);
                    } else if (componentContext != null) {
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(componentContext);
                        duxAlertDialogBuilder.title("是否删除刚刚创建的合集");
                        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        duxAlertDialogBuilder.positiveButton("确定", new ALambdaS979S0100000_42(addCompilationPublishExtension, 45));
                        duxAlertDialogBuilder.show();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ5 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ5);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pu.ui.AddCompilationPublishExtension$onCreate$4", "com_ss_android_ugc_aweme_mix_publish_ui_AddCompilationPublishExtension$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$35(Y.ACListenerS54S0200000_42 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$35(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$46(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).x.LIZJ("groupon_share_click", "groupon_payment", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "share");
        linkedHashMap.put("enter_from", "project_detail_page");
        String strLJ = ((C20688115qe) aCListenerS54S0200000_42.l1).LJ();
        if (strLJ != null && strLJ.length() != 0) {
            Intrinsics.checkNotNull(strLJ);
            linkedHashMap.putAll(PoiMobUtils.LJIIZILJ(((CommandShareParams) com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(strLJ, CommandShareParams.class)).getLifeShareExt()));
        }
        ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).x.LIZIZ("groupbuy_detail_click", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).K;
        if (str != null) {
            linkedHashMap2.put("activity_id", str);
        }
        String str2 = ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS54S0200000_42.l0).L;
        if (str2 != null) {
            linkedHashMap2.put("enterprise_tab_extra", str2);
        }
        List<String> list = C028L.LIZ;
        String strLIZ = C028L.LIZ(((C20688115qe) aCListenerS54S0200000_42.l1).LJIIZILJ(), linkedHashMap2, null, 12);
        String strLIZ2 = C028L.LIZ(((C20688115qe) aCListenerS54S0200000_42.l1).LJI(), linkedHashMap2, null, 12);
        C20687115qU c20687115qU = new C20687115qU(((C20688115qe) aCListenerS54S0200000_42.l1).LJIIL(), strLIZ2, CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), ((C20688115qe) aCListenerS54S0200000_42.l1).LJIILIIL(), strLIZ, "share_native", ((C20688115qe) aCListenerS54S0200000_42.l1).LJII(), CollectionsKt__CollectionsKt.listOf((Object[]) new WebShareMode[]{new WebShareMode("chat_merge", "", 1, null), new WebShareMode("weixin_moments", "", 5, null), new WebShareMode("weixin", "", 5, null), new WebShareMode("qq", "", 5, null), new WebShareMode("weibo", "", 5, null)}));
        com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView menuGoodsHeaderView = (com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS54S0200000_42.l0;
        C20688115qe c20688115qe = (C20688115qe) aCListenerS54S0200000_42.l1;
        menuGoodsHeaderView.getClass();
        Context context = menuGoodsHeaderView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        PoiGoodsShareHandle.LIZ((Activity) context, C20686815qR.LIZ(c20687115qU, c20688115qe), menuGoodsHeaderView.x.LIZ(), menuGoodsHeaderView.K, menuGoodsHeaderView.w.getTraceSessionId(), new FloatingTipsParams(menuGoodsHeaderView.getRootView(), objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 62), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.MenuGoodsHeaderView$handleShareButton$1", "com_ss_android_ugc_aweme_trade_goods_view_MenuGoodsHeaderView$handleShareButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$47(Y.ACListenerS54S0200000_42 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$47(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$48(Y.ACListenerS54S0200000_42 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$48(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    public static void LIZ$5(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String uid;
        Object uid2;
        Pair[] pairArr = new Pair[2];
        ECUserState eCUserStateInvoke = ((StartLivePromotionButton) aCListenerS54S0200000_42.l0).c.invoke();
        String simpleName = null;
        if (eCUserStateInvoke != null) {
            uid = eCUserStateInvoke.getUid();
        } else {
            uid = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(uid));
        pairArr[1] = TuplesKt.to("event_page", "live_take_page");
        C625110OXa.LJ("livesdk_product_icon_click", MapsKt__MapsKt.mapOf(pairArr));
        StartLivePromotionButton startLivePromotionButton = (StartLivePromotionButton) aCListenerS54S0200000_42.l0;
        if (startLivePromotionButton.h.getValue(startLivePromotionButton, StartLivePromotionButton.j[1]).booleanValue()) {
            ECUserState eCUserStateInvoke2 = ((StartLivePromotionButton) aCListenerS54S0200000_42.l0).c.invoke();
            if (eCUserStateInvoke2 == null || (uid2 = eCUserStateInvoke2.getUid()) == null) {
                uid2 = 0L;
            }
            C625110OXa.LJ("livesdk_mp_remind_toast_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("anchor_id", String.valueOf(uid2)), TuplesKt.to("_param_live_platform", "live"), TuplesKt.to("live_status_type", "live_before")));
            ECToast eCToast = ECToast.INSTANCE;
            Context context = (Context) aCListenerS54S0200000_42.l1;
            eCToast.showToast(context, PluginResourcesKt.string(context, R.string.__res_0x7f112857), Boolean.TRUE);
        } else {
            ECUserState eCUserStateInvoke3 = ((StartLivePromotionButton) aCListenerS54S0200000_42.l0).c.invoke();
            if (eCUserStateInvoke3 != null) {
                StartLivePromotionButton startLivePromotionButton2 = (StartLivePromotionButton) aCListenerS54S0200000_42.l0;
                Context context2 = (Context) aCListenerS54S0200000_42.l1;
                if (eCUserStateInvoke3.getExtra().getBoolean(ECUserState.Companion.getEXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE(), false)) {
                    startLivePromotionButton2.c.invoke();
                    C0OP7.LJIIJ(context2, ECSettingKeys.getECOM_ANCHOR_MANAGE_SCHEME().LIZ());
                    C15Z7.LIZJ(ProcessDomain.LIVE, "开播页", "跳转全屏管理页");
                } else {
                    startLivePromotionButton2.getClass();
                    if (C624970OWm.LJI()) {
                        ALambdaS515S0200000_42 aLambdaS515S0200000_42 = new ALambdaS515S0200000_42(startLivePromotionButton2, context2, 6);
                        String str = C0OY9.LIZ;
                        startLivePromotionButton2.LJIJ().add(C0OY9.LIZIZ(C0OYD.LJJIJL, new InterfaceC19884712kM<C19888612kz>() { // from class: X.12kj
                            @Override // X.InterfaceC19884712kM
                            public final C21386718g2<C19888612kz> execute() {
                                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJJIJL, filterNullArrayList), C19888612kz.class), C19884412kJ.LIZ(filterNullArrayList), null);
                            }
                        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS512S0200000_39((Function1) aLambdaS515S0200000_42, (Function1<? super C15Z8, Unit>) context2, (Context) 134), 7), new AConsumerS129S0100000_42((Function1) new ALambdaS923S0100000_39(context2, 369), 7)));
                    } else {
                        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                        if (iAdapterService != null) {
                            iAdapterService.requestForShoppingAccess(context2, "live_broadcast_preview");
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
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.start_live.StartLivePromotionButton$createButtonView$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_start_live_StartLivePromotionButton$createButtonView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String productId;
        aCListenerS54S0200000_42.getClass();
        C15UM c15um = C15UM.LIZ;
        CommentParams commentParams = ((CommentHalfScreenSkuFragment) aCListenerS54S0200000_42.l0).commentParams;
        Context context = ((ImageView) aCListenerS54S0200000_42.l1).getContext();
        String strLIZ = C20560015Ql.LIZ(((CommentHalfScreenSkuFragment) aCListenerS54S0200000_42.l0).getViewModel().d.getValue());
        c15um.getClass();
        C15UM.LJFF(commentParams, "close", strLIZ, context);
        C20562315Ri c20562315Ri = ((CommentHalfScreenSkuFragment) aCListenerS54S0200000_42.l0).actionContext;
        String event = EventName.CLICK.getEvent();
        String type = EntranceType.SKU_CLOSE.getType();
        Pair[] pairArr = new Pair[3];
        C0DMN.LIZ.getClass();
        pairArr[0] = TuplesKt.to("comment_module", C0DMN.LIZIZ);
        CommentParams commentParams2 = ((CommentHalfScreenSkuFragment) aCListenerS54S0200000_42.l0).commentParams;
        String simpleName = null;
        if (commentParams2 != null) {
            productId = commentParams2.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        pairArr[2] = TuplesKt.to("comfirm_status", C20560015Ql.LIZ(((CommentHalfScreenSkuFragment) aCListenerS54S0200000_42.l0).getViewModel().d.getValue()));
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), CommentBtmId.SKU_PANEL_CLOSE.getId(), (ImageView) aCListenerS54S0200000_42.l1, 48);
        Dialog dialog = ((CommentHalfScreenSkuFragment) aCListenerS54S0200000_42.l0).getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHalfScreenSkuFragment$initView$1$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHalfScreenSkuFragment$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        Integer numValueOf;
        String str;
        String extraStr;
        InterfaceC20565515So interfaceC20565515So;
        TabModel tabModelLJJJ;
        long tagVersion;
        String str2;
        TabModel tabModelLJJJ2;
        CommentParams commentParamsLJI;
        List<String> listLJJJI;
        aCListenerS54S0200000_42.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C15TZ c15tz = (C15TZ) aCListenerS54S0200000_42.l0;
        long j = jCurrentTimeMillis - c15tz.s;
        String simpleName = null;
        if (j >= 500) {
            c15tz.s = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("meaningless-v2-");
            sb.append(((C15TZ) aCListenerS54S0200000_42.l0).s);
            String strRelease = StringBuilderCache.release(sb);
            Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
            CommentPerformanceMonitor commentPerformanceMonitorLIZ = C15SC.LIZ(strRelease);
            String interactionType = InteractionTypeEnum.CLICK_MEANINGLESS.getType();
            Intrinsics.checkNotNullParameter(interactionType, "interactionType");
            String str3 = "";
            commentPerformanceMonitorLIZ.LIZJ = System.currentTimeMillis();
            commentPerformanceMonitorLIZ.LIZ = interactionType;
            commentPerformanceMonitorLIZ.LIZIZ = "";
            Intent intent = new Intent(((C15TZ) aCListenerS54S0200000_42.l0).getContext(), (Class<?>) MeaningLessCommentActivity.class);
            Bundle bundle = ((C20565815Sr) aCListenerS54S0200000_42.l1).b;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            C15TZ c15tz2 = (C15TZ) aCListenerS54S0200000_42.l0;
            intent.putExtra("perf_mob_key", strRelease);
            InterfaceC20565515So interfaceC20565515So2 = c15tz2.f4175t;
            if (interfaceC20565515So2 != null) {
                numValueOf = Integer.valueOf(interfaceC20565515So2.getDataType());
            } else {
                numValueOf = null;
            }
            intent.putExtra("data_type", numValueOf);
            C0DMN.LIZ.getClass();
            if (C0DMN.LIZIZ()) {
                str = "goods";
            } else {
                str = "shop";
            }
            intent.putExtra("type", str);
            ArrayList<String> arrayList = new ArrayList<>();
            InterfaceC20565515So interfaceC20565515So3 = c15tz2.f4175t;
            if (interfaceC20565515So3 != null && (listLJJJI = interfaceC20565515So3.LJJJI()) != null) {
                arrayList.addAll(listLJJJI);
            }
            intent.putStringArrayListExtra("sku_spec_name", arrayList);
            intent.putExtra("use_new_interface", true);
            InterfaceC20565515So interfaceC20565515So4 = c15tz2.f4175t;
            if (interfaceC20565515So4 == null || (commentParamsLJI = interfaceC20565515So4.LJI()) == null || (extraStr = commentParamsLJI.getExtraStr(null)) == null) {
                extraStr = "";
            }
            intent.putExtra(MiPushMessage.KEY_EXTRA, extraStr);
            InterfaceC20565515So interfaceC20565515So5 = c15tz2.f4175t;
            if ((interfaceC20565515So5 != null && (tabModelLJJJ2 = interfaceC20565515So5.LJJJ()) != null && tabModelLJJJ2.isStat()) || (interfaceC20565515So = c15tz2.f4175t) == null || (tabModelLJJJ = interfaceC20565515So.LJJJ()) == null) {
                tagVersion = 0;
            } else {
                tagVersion = tabModelLJJJ.getTagVersion();
            }
            intent.putExtra("tag_version", tagVersion);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(((C15TZ) aCListenerS54S0200000_42.l0).getContext(), intent);
            C15UM c15um = C15UM.LIZ;
            Context context = ((C15TZ) aCListenerS54S0200000_42.l0).getContext();
            HashMap<String, String> map = ((C20565815Sr) aCListenerS54S0200000_42.l1).d;
            if (map != null && (str2 = map.get("num")) != null) {
                str3 = str2;
            }
            c15um.getClass();
            C15UM.LJIILIIL(context, str3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.AnchorV3CommentNodeView$bindMeaninglessData$1", "com_bytedance_android_shopping_anchorv3_comment_widget_AnchorV3CommentNodeView$bindMeaninglessData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String str;
        String extraStr;
        long tagVersion;
        String str2;
        aCListenerS54S0200000_42.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C15T7 c15t7 = (C15T7) aCListenerS54S0200000_42.l0;
        long j = jCurrentTimeMillis - c15t7.c;
        String simpleName = null;
        if (j >= 500) {
            c15t7.c = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("meaningless-v2-top-");
            sb.append(((C15T7) aCListenerS54S0200000_42.l0).c);
            String strRelease = StringBuilderCache.release(sb);
            Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
            CommentPerformanceMonitor commentPerformanceMonitorLIZ = C15SC.LIZ(strRelease);
            String interactionType = InteractionTypeEnum.CLICK_MEANINGLESS.getType();
            Intrinsics.checkNotNullParameter(interactionType, "interactionType");
            String str3 = "";
            commentPerformanceMonitorLIZ.LIZJ = System.currentTimeMillis();
            commentPerformanceMonitorLIZ.LIZ = interactionType;
            commentPerformanceMonitorLIZ.LIZIZ = "";
            Intent intent = new Intent(((C15T7) aCListenerS54S0200000_42.l0).itemView.getContext(), (Class<?>) MeaningLessCommentActivity.class);
            Bundle bundle = ((C20565815Sr) aCListenerS54S0200000_42.l1).b;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            C15T7 c15t72 = (C15T7) aCListenerS54S0200000_42.l0;
            intent.putExtra("perf_mob_key", strRelease);
            intent.putExtra("data_type", c15t72.a.getDataType());
            C0DMN.LIZ.getClass();
            if (C0DMN.LIZIZ()) {
                str = "goods";
            } else {
                str = "shop";
            }
            intent.putExtra("type", str);
            ArrayList<String> arrayList = new ArrayList<>();
            List<String> listLJJJI = c15t72.a.LJJJI();
            if (listLJJJI != null) {
                arrayList.addAll(listLJJJI);
            }
            intent.putStringArrayListExtra("sku_spec_name", arrayList);
            intent.putExtra("use_new_interface", true);
            CommentParams commentParamsLJI = c15t72.a.LJI();
            if (commentParamsLJI == null || (extraStr = commentParamsLJI.getExtraStr(null)) == null) {
                extraStr = "";
            }
            intent.putExtra(MiPushMessage.KEY_EXTRA, extraStr);
            if (c15t72.a.LJJJ().isStat()) {
                tagVersion = 0;
            } else {
                tagVersion = c15t72.a.LJJJ().getTagVersion();
            }
            intent.putExtra("tag_version", tagVersion);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(((C15T7) aCListenerS54S0200000_42.l0).itemView.getContext(), intent);
            C15UM c15um = C15UM.LIZ;
            Context context = ((C15T7) aCListenerS54S0200000_42.l0).itemView.getContext();
            HashMap<String, String> map = ((C20565815Sr) aCListenerS54S0200000_42.l1).d;
            if (map != null && (str2 = map.get("num")) != null) {
                str3 = str2;
            }
            c15um.getClass();
            C15UM.LJIILIIL(context, str3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.tag1.lis.vie.CommentMeaninglessUiV2VH$bind$1", "com_bytedance_android_shopping_anchorv3_commentv2_taglist_list_viewholder_CommentMeaninglessUiV2VH$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$12(Y.ACListenerS54S0200000_42 r40, android.view.View r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$12(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    public static void LIZ$15(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        boolean z;
        String str;
        String str2;
        PoiStruct poiStruct;
        String str3;
        String backendTypeCode;
        String str4;
        String poiId;
        String backendType;
        String str5;
        String str6;
        String str7;
        Aweme awemeLIZJ;
        AwemeStatus status = ((Aweme) aCListenerS54S0200000_42.l0).getStatus();
        if (status != null && status.isDelete()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            DmtToast.makeNeutralToast(((PoiGridFeedAwemeView) aCListenerS54S0200000_42.l1).getContext(), R.string.__res_0x7f11b6e3).show();
        } else {
            PoiGridFeedAwemeView poiGridFeedAwemeView = (PoiGridFeedAwemeView) aCListenerS54S0200000_42.l1;
            Aweme aweme = (Aweme) aCListenerS54S0200000_42.l0;
            poiGridFeedAwemeView.getClass();
            C16BM c16bmLIZIZ = HostServiceUtilsKt.LIZIZ();
            C16KA model = poiGridFeedAwemeView.getModel();
            Intrinsics.checkNotNull(model);
            c16bmLIZIZ.LJJJJLI(model);
            AnonymousClass1662.LIZ(C096Q.LIZ(poiGridFeedAwemeView), C163L.LIZ(aweme, "poi_page", poiGridFeedAwemeView.H, poiGridFeedAwemeView.f7996J, poiGridFeedAwemeView.getDitoViewModel().z.get("dito_trace_session_id")), poiGridFeedAwemeView, null);
            C1696880u9L.LIZ(aweme);
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(10, aweme);
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
            jSONObjectLIZ.put("order", poiGridFeedAwemeView.getPosition());
            jSONObjectLIZ.put("is_photo", C16EO.LJIILLIIL(aweme));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("feed_enter");
            mobClickObtain.setLabelName("poi_page");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(jSONObjectLIZ);
            MobClickHelper.onEvent(mobClickObtain);
            PoiBundle poiBundle = poiGridFeedAwemeView.H;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("poi_id", C16EO.LJJIFFI(aweme));
            eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
            PoiBundle poiBundle2 = poiGridFeedAwemeView.H;
            if (poiBundle2 != null) {
                str = poiBundle2.from;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str);
            PoiBundle poiBundle3 = poiGridFeedAwemeView.H;
            if (poiBundle3 == null || (str2 = poiBundle3.enterId) == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
            C1015870cQw.LIZLLL(eventMapBuilderNewBuilder, poiGridFeedAwemeView, "c3033.d4114", true);
            C1002310c54.LIZ(eventMapBuilderNewBuilder, EventType.CLICK);
            C207613165w.LIZLLL(poiBundle, "feed_enter", eventMapBuilderNewBuilder);
            C16KA model2 = poiGridFeedAwemeView.getModel();
            if (model2 != null && (awemeLIZJ = model2.LIZJ()) != null) {
                poiStruct = awemeLIZJ.getPoiStruct();
            } else {
                poiStruct = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            if (poiStruct != null) {
                str3 = poiStruct.poiId;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_id", str3);
            if (poiStruct != null) {
                backendTypeCode = poiStruct.getBackendTypeCode();
            } else {
                backendTypeCode = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_backend_type", backendTypeCode);
            PoiBundle poiBundle4 = poiGridFeedAwemeView.H;
            if (poiBundle4 != null) {
                str4 = poiBundle4.enterId;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_enter_id", str4);
            PoiDetail poiDetail = poiGridFeedAwemeView.I;
            if (poiDetail != null) {
                poiId = poiDetail.getPoiId();
            } else {
                poiId = null;
            }
            eventMapBuilderNewBuilder2.appendParam("page_poi_id", poiId);
            PoiDetail poiDetail2 = poiGridFeedAwemeView.I;
            if (poiDetail2 != null) {
                backendType = poiDetail2.getBackendType();
            } else {
                backendType = null;
            }
            eventMapBuilderNewBuilder2.appendParam("page_poi_backend_type", backendType);
            if (C160M.LIZIZ(aweme.getPoiStruct())) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            eventMapBuilderNewBuilder2.appendParam("poi_device_samecity", str5);
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str6 = mobParams.get("tt_log_id");
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("tt_log_id", str6);
            eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder2.appendParam("order", String.valueOf(poiGridFeedAwemeView.getPosition() + 1));
            eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
            Object obj = poiGridFeedAwemeView.getDitoViewModel().A.get("city_tab_name");
            if (obj instanceof String) {
                str7 = (String) obj;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("tab_name", str7);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1015280cPz.LIZJ("poi_video_click", mapBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.PoiGridFeedAwemeView$bind$1", "com_bytedance_locallife_host_poi_view_PoiGridFeedAwemeView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$24(Y.ACListenerS54S0200000_42 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$24(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    public static void LIZ$36(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        boolean z;
        String str;
        String str2;
        PoiPhoto poiPhoto;
        String str3;
        String backendType;
        boolean z2;
        PoiAddress poiAddress;
        String poiName;
        String poiId;
        UrlModel urlModelLIZ;
        boolean z3;
        String lat;
        String lng;
        String collectCount;
        String viewCount;
        String backendType2;
        String str4;
        String str5;
        String poiId2;
        String backendType3;
        boolean z4;
        String str6;
        CollectTextConfig collectTextConfig;
        String str7;
        PoiStruct poiStruct;
        String str8;
        String backendTypeCode;
        String str9;
        String poiId3;
        String backendType4;
        String str10;
        String str11;
        String str12;
        Aweme awemeLIZJ;
        String str13;
        PoiStruct poiStruct2;
        PoiImageUrlModel poiImageUrlModel;
        List<PoiPhoto> poiTopPhoto;
        String simpleName;
        AwemeStatus status = ((Aweme) aCListenerS54S0200000_42.l0).getStatus();
        if (status != null && status.isDelete()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DmtToast.makeNeutralToast(((com.ss.android.ugc.aweme.newdetail.component.feed.grid.PoiGridFeedAwemeView) aCListenerS54S0200000_42.l1).getContext(), R.string.__res_0x7f11b6e3).show();
        } else {
            com.ss.android.ugc.aweme.newdetail.component.feed.grid.PoiGridFeedAwemeView poiGridFeedAwemeView = (com.ss.android.ugc.aweme.newdetail.component.feed.grid.PoiGridFeedAwemeView) aCListenerS54S0200000_42.l1;
            Aweme aweme = (Aweme) aCListenerS54S0200000_42.l0;
            C1908970zfQ model = poiGridFeedAwemeView.getModel();
            Intrinsics.checkNotNull(model);
            C166Q.LIZJ("poi_page", model);
            Bundle bundle = new Bundle();
            bundle.putString("id", aweme.getAid());
            bundle.putString("refer", "poi_page");
            bundle.putString("video_from", "poi_page");
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putInt("page_type", 10);
            PoiBundle poiBundle = poiGridFeedAwemeView.H;
            if (poiBundle != null) {
                str = poiBundle.from;
            } else {
                str = null;
            }
            bundle.putString("previous_page", str);
            PoiBundle poiBundle2 = poiGridFeedAwemeView.H;
            if (poiBundle2 != null) {
                str2 = poiBundle2.awemeid;
            } else {
                str2 = null;
            }
            bundle.putString("related_gid", str2);
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail = poiGridFeedAwemeView.I;
            if (poiDetail != null && (poiTopPhoto = poiDetail.getPoiTopPhoto()) != null && poiTopPhoto.size() > 0) {
                poiPhoto = poiTopPhoto.get(0);
            } else {
                poiPhoto = null;
            }
            C16DW c16dw = new C16DW();
            PoiBundle poiBundle3 = poiGridFeedAwemeView.H;
            String str14 = "";
            if (poiBundle3 == null || (str3 = poiBundle3.previousEnterFrom) == null) {
                str3 = "";
            }
            c16dw.LJIIIZ = str3;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail2 = poiGridFeedAwemeView.I;
            if (poiDetail2 != null) {
                backendType = poiDetail2.getBackendType();
            } else {
                backendType = null;
            }
            c16dw.LJJIIJZLJL = backendType;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail3 = poiGridFeedAwemeView.I;
            if (poiDetail3 != null && poiDetail3.poiKeyUserRateInfoStruct != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            c16dw.LJJLIIIJILLIZJL = z2;
            if (poiDetail3 != null) {
                poiAddress = poiDetail3.getPoiAddress();
            } else {
                poiAddress = null;
            }
            c16dw.LJJJJJL = poiAddress;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail4 = poiGridFeedAwemeView.I;
            if (poiDetail4 != null) {
                poiName = poiDetail4.getPoiName();
            } else {
                poiName = null;
            }
            c16dw.LJJJJ = poiName;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail5 = poiGridFeedAwemeView.I;
            if (poiDetail5 != null) {
                poiId = poiDetail5.getPoiId();
            } else {
                poiId = null;
            }
            c16dw.LJIIL = poiId;
            if (poiPhoto != null && (poiImageUrlModel = poiPhoto.picMedium) != null) {
                urlModelLIZ = C2227408hJ.LIZ(poiImageUrlModel);
            } else {
                urlModelLIZ = null;
            }
            c16dw.LJJJIL = urlModelLIZ;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail6 = poiGridFeedAwemeView.I;
            if (poiDetail6 != null && poiDetail6.isCollected()) {
                z3 = true;
            } else {
                z3 = false;
            }
            c16dw.LJJJJIZL = z3;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail7 = poiGridFeedAwemeView.I;
            if (poiDetail7 != null) {
                lat = poiDetail7.getLat();
            } else {
                lat = null;
            }
            c16dw.LJJJ = lat;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail8 = poiGridFeedAwemeView.I;
            if (poiDetail8 != null) {
                lng = poiDetail8.getLng();
            } else {
                lng = null;
            }
            c16dw.LJJJI = lng;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail9 = poiGridFeedAwemeView.I;
            if (poiDetail9 != null) {
                collectCount = poiDetail9.getCollectCount();
            } else {
                collectCount = null;
            }
            c16dw.LJJJJI = collectCount;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail10 = poiGridFeedAwemeView.I;
            if (poiDetail10 != null) {
                viewCount = poiDetail10.getViewCount();
            } else {
                viewCount = null;
            }
            c16dw.LJJJJJ = viewCount;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail11 = poiGridFeedAwemeView.I;
            if (poiDetail11 != null) {
                backendType2 = poiDetail11.getBackendType();
            } else {
                backendType2 = null;
            }
            c16dw.LJJJJLI = PoiMobConstants.LIZIZ(backendType2);
            PoiBundle poiBundle4 = poiGridFeedAwemeView.H;
            if (poiBundle4 != null) {
                str4 = poiBundle4.awemeid;
            } else {
                str4 = null;
            }
            c16dw.LJJJJLL = str4;
            if (poiBundle4 != null) {
                str5 = poiBundle4.enterId;
            } else {
                str5 = null;
            }
            c16dw.LIZIZ = str5;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail12 = poiGridFeedAwemeView.I;
            if (poiDetail12 != null) {
                poiId2 = poiDetail12.getPoiId();
            } else {
                poiId2 = null;
            }
            c16dw.LJJIJL = poiId2;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail13 = poiGridFeedAwemeView.I;
            if (poiDetail13 != null) {
                backendType3 = poiDetail13.getBackendType();
            } else {
                backendType3 = null;
            }
            c16dw.LJJIJLIJ = backendType3;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail14 = poiGridFeedAwemeView.I;
            if (poiDetail14 != null && (poiStruct2 = poiDetail14.poiStruct) != null) {
                z4 = poiStruct2.isAdminArea;
            } else {
                z4 = false;
            }
            c16dw.LJJJJL = z4;
            String str15 = poiGridFeedAwemeView.getDitoViewModel().y.get("dito_trace_session_id");
            if (str15 == null) {
                str15 = "";
            }
            c16dw.LJJLIIIJL = str15;
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str6 = mobParams.get("tt_log_id");
            } else {
                str6 = null;
            }
            c16dw.LIZ = str6;
            String str16 = C163N.LIZ;
            c16dw.LIZ(C163M.LIZ());
            c16dw.LJJIZ = "poi_city";
            bundle.putString("page_type", "xiang_guang_shi_ping");
            bundle.putString("tab_name", "xiang_guang_shi_ping");
            PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail15 = poiGridFeedAwemeView.I;
            if (poiDetail15 != null) {
                collectTextConfig = poiDetail15.collectTextConfig;
            } else {
                collectTextConfig = null;
            }
            poiFeedParamLIZIZ.setCollectConfig(collectTextConfig);
            bundle.putSerializable("poi_feed_param", poiFeedParamLIZIZ);
            AnonymousClass1662.LIZ(C2320308wI.LIZ(poiGridFeedAwemeView), bundle, poiGridFeedAwemeView, null);
            C1696880u9L.LIZ(aweme);
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(10, aweme);
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
            jSONObjectLIZ.put("order", poiGridFeedAwemeView.getPosition());
            jSONObjectLIZ.put("is_photo", C16EO.LJIILLIIL(aweme));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("feed_enter");
            mobClickObtain.setLabelName("poi_page");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(jSONObjectLIZ);
            MobClickHelper.onEvent(mobClickObtain);
            PoiBundle poiBundle5 = poiGridFeedAwemeView.H;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("poi_id", C16EO.LJJIFFI(aweme));
            eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
            PoiBundle poiBundle6 = poiGridFeedAwemeView.H;
            if (poiBundle6 != null) {
                str7 = poiBundle6.from;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str7);
            PoiBundle poiBundle7 = poiGridFeedAwemeView.H;
            if (poiBundle7 != null && (str13 = poiBundle7.enterId) != null) {
                str14 = str13;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str14);
            C1015870cQw.LIZLLL(eventMapBuilderNewBuilder, poiGridFeedAwemeView, "c3033.d4114", true);
            C1002310c54.LIZ(eventMapBuilderNewBuilder, EventType.CLICK);
            C207613165w.LIZLLL(poiBundle5, "feed_enter", eventMapBuilderNewBuilder);
            C1908970zfQ model2 = poiGridFeedAwemeView.getModel();
            if (model2 != null && (awemeLIZJ = model2.LIZJ()) != null) {
                poiStruct = awemeLIZJ.getPoiStruct();
            } else {
                poiStruct = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            if (poiStruct != null) {
                str8 = poiStruct.poiId;
            } else {
                str8 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_id", str8);
            if (poiStruct != null) {
                backendTypeCode = poiStruct.getBackendTypeCode();
            } else {
                backendTypeCode = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_backend_type", backendTypeCode);
            PoiBundle poiBundle8 = poiGridFeedAwemeView.H;
            if (poiBundle8 != null) {
                str9 = poiBundle8.enterId;
            } else {
                str9 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_enter_id", str9);
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail16 = poiGridFeedAwemeView.I;
            if (poiDetail16 != null) {
                poiId3 = poiDetail16.getPoiId();
            } else {
                poiId3 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("page_poi_id", poiId3);
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail17 = poiGridFeedAwemeView.I;
            if (poiDetail17 != null) {
                backendType4 = poiDetail17.getBackendType();
            } else {
                backendType4 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("page_poi_backend_type", backendType4);
            if (C160M.LIZIZ(aweme.getPoiStruct())) {
                str10 = ProfileManager.VERSION;
            } else {
                str10 = "0";
            }
            eventMapBuilderNewBuilder2.appendParam("poi_device_samecity", str10);
            HashMap<String, String> mobParams2 = aweme.getMobParams();
            if (mobParams2 != null) {
                str11 = mobParams2.get("tt_log_id");
            } else {
                str11 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("tt_log_id", str11);
            eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder2.appendParam("order", String.valueOf(poiGridFeedAwemeView.getPosition() + 1));
            eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
            Object obj = poiGridFeedAwemeView.getDitoViewModel().z.get("city_tab_name");
            if (obj instanceof String) {
                str12 = (String) obj;
            } else {
                str12 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("tab_name", str12);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_video_click", mapBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.gri.PoiGridFeedAwemeView$bind$1", "com_ss_android_ugc_aweme_newdetail_component_feed_grid_PoiGridFeedAwemeView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$43(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName;
        Object[] objArr;
        Object[] objArr2;
        if (((C20635215i7) aCListenerS54S0200000_42.l1).isViewValid() && ((C20635215i7) aCListenerS54S0200000_42.l1).getContext() != null) {
            C20635015i5 c20635015i5 = (C20635015i5) ((CommonItemView) aCListenerS54S0200000_42.l0).getTag();
            String str = c20635015i5.LIZ;
            String str2 = "off";
            if (TextUtils.equals(str, "live_inner_push")) {
                InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                if (((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ()) {
                    objArr2 = "off";
                } else {
                    objArr2 = "on";
                }
                mobService.getClass();
                HashMap map = new HashMap();
                map.put("to_status", objArr2);
                C1866710yZG.LJFF("live_inner_push_setting", map);
                NotificationManager.LIZ().LJIL(Integer.valueOf(!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "im_inner_push")) {
                InterfaceC1863300yTl mobService2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                if (((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ()) {
                    objArr = "off";
                } else {
                    objArr = "on";
                }
                mobService2.getClass();
                HashMap map2 = new HashMap();
                map2.put("to_status", objArr);
                C1866710yZG.LJFF("inner_push_setting", map2);
                NotificationManager.LIZ().LJJIJIIJI(Integer.valueOf(!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "notice_inapp_push")) {
                NotificationManager.LIZ().LJIIJJI(Integer.valueOf(!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "friend_new_video_inapp_push")) {
                NotificationManager.LIZ().LJJJJIZL(Integer.valueOf(!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "follow_tab_yellow_point")) {
                C2397141Ilx.LIZIZ.LJJIII().LJII(!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ() ? 1 : 0);
                if (!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ()) {
                    NoticeCountServiceImpl.LIZIZ().pullUnReadSocialCount(new BDNetworkTagContextProviderAdapter(), true, 0);
                }
            } else if (TextUtils.equals(str, "familiar_tab_yellow_point")) {
                FamiliarTabService.INSTANCE.dotService().LJIL(Integer.valueOf(!((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ() ? 1 : 0));
            } else {
                C20635215i7 c20635215i7 = (C20635215i7) aCListenerS54S0200000_42.l1;
                if (!C0HDD.LIZJ(c20635215i7.getContext())) {
                    C15IU.LJ(c20635215i7.getContext(), true);
                }
            }
            if (TextUtils.equals(str, "live_push")) {
                C0W6O c0w6o = C0W6O.a;
                C0W6O.b = !((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ();
            }
            if (Build.VERSION.SDK_INT >= 26 && !((C20635215i7) aCListenerS54S0200000_42.l1).uV(str)) {
                if (!c20635015i5.LIZIZ && !c20635015i5.LIZJ) {
                    C20635215i7 c20635215i72 = (C20635215i7) aCListenerS54S0200000_42.l1;
                    if (c20635215i72.f4215J == null) {
                        c20635215i72.f4215J = Keva.getRepo("need_sync");
                    }
                    c20635215i72.f4215J.storeString("need_sync_channel_name", str);
                }
                C20635215i7 c20635215i73 = (C20635215i7) aCListenerS54S0200000_42.l1;
                c20635215i73.getClass();
                Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                intent.setFlags(268435456);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                intent.putExtra("android.provider.extra.APP_PACKAGE", appContextManager.getApplicationContext().getPackageName());
                intent.putExtra("android.provider.extra.CHANNEL_ID", str);
                if (c20635215i73.H == null) {
                    c20635215i73.H = appContextManager.getApplicationContext().getPackageManager();
                }
                if (c20635215i73.H.resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != null) {
                    c20635215i73.startActivity(intent);
                }
            } else {
                boolean z = !((CommonItemView) aCListenerS54S0200000_42.l0).LJIIIZ();
                ((CommonItemView) aCListenerS54S0200000_42.l0).setChecked(z);
                c20635015i5.LIZIZ = z;
                ((C20635215i7) aCListenerS54S0200000_42.l1).vV().onNext((CommonItemView) aCListenerS54S0200000_42.l0);
                ((C20635215i7) aCListenerS54S0200000_42.l1).getClass();
                if (z) {
                    str2 = "on";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("label", str);
                eventMapBuilderNewBuilder.appendParam("to_status", str2);
                if (TextUtils.equals(str, "live_push")) {
                    eventMapBuilderNewBuilder.appendParam("request_page", "setting");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragmentSecondVersion", "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragmentSecondVersion", "pushEvent", "(Ljava/lang/String;Z)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.PushSettingManagerFragmentSecondVersion$4", "com_ss_android_ugc_aweme_setting_serverpush_ui_PushSettingManagerFragmentSecondVersion$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$44(Y.ACListenerS54S0200000_42 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$44(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$45(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) {
        String simpleName = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS54S0200000_42.l0).x.LIZJ("groupon_share_click", "groupon_payment", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "share");
        linkedHashMap.put("enter_from", "project_detail_page");
        String strLJ = ((C20688115qe) aCListenerS54S0200000_42.l1).LJ();
        if (strLJ != null && strLJ.length() != 0) {
            Intrinsics.checkNotNull(strLJ);
            linkedHashMap.putAll(PoiMobUtils.LJIIZILJ(((CommandShareParams) com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(strLJ, CommandShareParams.class)).getLifeShareExt()));
        }
        ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS54S0200000_42.l0).x.LIZIZ("groupbuy_detail_click", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS54S0200000_42.l0).K;
        if (str != null) {
            linkedHashMap2.put("activity_id", str);
        }
        String str2 = ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS54S0200000_42.l0).L;
        if (str2 != null) {
            linkedHashMap2.put("enterprise_tab_extra", str2);
        }
        List<String> list = C028L.LIZ;
        String strLIZ = C028L.LIZ(((C20688115qe) aCListenerS54S0200000_42.l1).LJIIZILJ(), linkedHashMap2, null, 12);
        C20687115qU c20687115qU = new C20687115qU(((C20688115qe) aCListenerS54S0200000_42.l1).LJIIL(), C028L.LIZ(((C20688115qe) aCListenerS54S0200000_42.l1).LJI(), linkedHashMap2, null, 12), CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), ((C20688115qe) aCListenerS54S0200000_42.l1).LJIILIIL(), strLIZ, "share_native", ((C20688115qe) aCListenerS54S0200000_42.l1).LJII(), CollectionsKt__CollectionsKt.listOf((Object[]) new WebShareMode[]{new WebShareMode("chat_merge", "", 1, null), new WebShareMode("weixin_moments", "", 5, null), new WebShareMode("weixin", "", 5, null), new WebShareMode("qq", "", 5, null), new WebShareMode("weibo", "", 5, null)}));
        com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView oldGoodsHeaderView = (com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS54S0200000_42.l0;
        C20688115qe c20688115qe = (C20688115qe) aCListenerS54S0200000_42.l1;
        oldGoodsHeaderView.getClass();
        if (c20688115qe.LJIILLIIL() == 1) {
            Context context = oldGoodsHeaderView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            PoiGoodsShareHandle.LIZ((Activity) context, C20686815qR.LIZ(c20687115qU, c20688115qe), oldGoodsHeaderView.x.LIZ(), oldGoodsHeaderView.K, oldGoodsHeaderView.w.getTraceSessionId(), new FloatingTipsParams(oldGoodsHeaderView.getRootView(), objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 62), null);
        } else {
            Context context2 = oldGoodsHeaderView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            GoodsShareHandle goodsShareHandle = new GoodsShareHandle((Activity) context2, c20687115qU, c20688115qe, oldGoodsHeaderView.x.LIZ(), oldGoodsHeaderView.K, oldGoodsHeaderView.w.getTraceSessionId());
            List<WebShareMode> listLIZLLL = goodsShareHandle.LIZIZ.LIZLLL();
            WebShareInfo webShareInfo = new WebShareInfo(goodsShareHandle.LIZIZ.LJ(), goodsShareHandle.LIZIZ.LIZ(), goodsShareHandle.LIZIZ.LIZIZ(), goodsShareHandle.LIZIZ.LJFF(), "", "", null, "");
            FrescoHelper.LJIJJ(webShareInfo.getImage(), null);
            C20687315qW c20687315qWLIZ = C20686815qR.LIZ(goodsShareHandle.LIZIZ, goodsShareHandle.LIZJ);
            Activity activity = goodsShareHandle.LIZ;
            String strLIZJ = goodsShareHandle.LIZIZ.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            GoodsSharePackage goodsSharePackageLIZJ = C20686815qR.LIZJ(activity, webShareInfo, strLIZJ, c20687315qWLIZ, goodsShareHandle.LIZLLL, goodsShareHandle.LJ, goodsShareHandle.LJFF, null);
            SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
            builder.supportIm(!IMProxy.get().isImReduction());
            if (!IMProxy.get().isImReduction()) {
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(goodsSharePackageLIZJ, "", -1, null);
                Intrinsics.checkNotNull(imChannelLJJJI);
                builder.addChannel(new GoodsShareHandle.JsbShareImChannel(imChannelLJJJI, goodsSharePackageLIZJ));
            }
            builder.sharePackage(goodsSharePackageLIZJ);
            builder.addChannel(GoodsShareHandle.LIZ(new WechatChannel(), goodsSharePackageLIZJ));
            builder.addChannel(GoodsShareHandle.LIZ(new WechatMomentChannel(), goodsSharePackageLIZJ));
            builder.addChannel(GoodsShareHandle.LIZ(new QQChannel(), goodsSharePackageLIZJ));
            builder.addChannel(GoodsShareHandle.LIZ(new QzoneChannel(), goodsSharePackageLIZJ));
            builder.addChannel(GoodsShareHandle.LIZ(new WeiboChannel(goodsShareHandle.LIZ, null, 2, null), goodsSharePackageLIZJ));
            builder.shareTitle(R.string.__res_0x7f1181c2);
            builder.cancelTitle(R.string.__res_0x7f110cca);
            builder.channelComparator(new WebShareModeOrder(listLIZLLL));
            builder.hideNotInstalledChannel(true);
            String strLJIIIZ = goodsShareHandle.LIZJ.LJIIIZ();
            if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                builder.addSheetAction(new C20657215lf(goodsShareHandle.LIZJ.LJIIIZ()));
            }
            builder.addSheetAction(new C20653915l8(goodsSharePackageLIZJ));
            if (C3067010s.LIZ() && goodsSharePackageLIZJ.a != null) {
                builder.addSheetAction(new QrCodeSharePlatformAction(45, goodsSharePackageLIZJ, null, PoiGoodsQrCodeParams.INSTANCE));
            }
            builder.banChannel("qzone");
            builder.setSchemeType(45);
            builder.listener(new C1094410eTc() { // from class: X.0eTd
                @Override // X.C1094410eTc, X.InterfaceC1093650eSO
                public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context3) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context3, "context");
                }

                @Override // X.C1094410eTc, X.InterfaceC1093660eSP
                public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context3) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(context3, "context");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "h5_page");
                    eventMapBuilderNewBuilder.appendParam("platform", channel.key());
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("h5_share", mapBuilder);
                }
            });
            ShareDependService.LIZ.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(goodsShareHandle.LIZ, builder.build(), R.style.__res_0x7f120718));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.OldGoodsHeaderView$handleShareButton$1", "com_ss_android_ugc_aweme_trade_goods_view_OldGoodsHeaderView$handleShareButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        String simpleName;
        PoiBundle poiBundle;
        String str;
        boolean z;
        Object obj;
        String reqId;
        String sortId;
        String sortSessionId;
        String str2;
        String str3;
        String strOptString;
        String str4;
        String str5;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String strOptString5;
        String str14;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String reqId2;
        String sortId2;
        String sortSessionId2;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        MallPoiCell mallPoiCellLIZJ;
        String reqId3;
        MallPoiCell mallPoiCellLIZJ2;
        MallPoiCell mallPoiCellLIZJ3;
        MallPoiCell mallPoiCellLIZJ4;
        MallPoiCell mallPoiCellLIZJ5;
        List<CommonSpuInfo> spuInfo;
        MallPoiCell mallPoiCellLIZJ6;
        MallPoiCell mallPoiCellLIZJ7;
        MallPoiCell mallPoiCellLIZJ8;
        MallPoiCell mallPoiCellLIZJ9;
        List<CommonSpuInfo> spuInfo2;
        if (!AnonymousClass0528.LIZ((View) aCListenerS54S0200000_42.l0) && (poiBundle = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x) != null && (str = poiBundle.sessionId) != null) {
            JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(str);
            String strLJJJJIZL = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).LJJJJIZL(jSONObjectLIZJ);
            PoiMallCellDitoView poiMallCellDitoView = (PoiMallCellDitoView) aCListenerS54S0200000_42.l1;
            PoiBundle poiBundle2 = poiMallCellDitoView.x;
            PoiBundle poiBundle3 = poiMallCellDitoView.y;
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("rank", String.valueOf(poiMallCellDitoView.getPosition() + 1));
            C1909040zfX model = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model != null && (mallPoiCellLIZJ9 = model.LIZJ()) != null && (spuInfo2 = mallPoiCellLIZJ9.getSpuInfo()) != null && spuInfo2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            String str20 = "0";
            if (z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("has_service", obj);
            C1909040zfX model2 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            String str21 = "";
            if (model2 == null || (mallPoiCellLIZJ8 = model2.LIZJ()) == null || (reqId = mallPoiCellLIZJ8.getReqId()) == null) {
                reqId = "";
            }
            pairArr[2] = TuplesKt.to("req_id", reqId);
            C1909040zfX model3 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model3 == null || (mallPoiCellLIZJ7 = model3.LIZJ()) == null || (sortId = mallPoiCellLIZJ7.getSortId()) == null) {
                sortId = "";
            }
            pairArr[3] = TuplesKt.to("sort_id", sortId);
            C1909040zfX model4 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model4 == null || (mallPoiCellLIZJ6 = model4.LIZJ()) == null || (sortSessionId = mallPoiCellLIZJ6.getSortSessionId()) == null) {
                sortSessionId = "";
            }
            pairArr[4] = TuplesKt.to("sort_session_id", sortSessionId);
            pairArr[5] = TuplesKt.to("poi_device_distance_m", ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getPoiDeviceSameCityM());
            pairArr[6] = TuplesKt.to("life_mall_poi_show_id", strLJJJJIZL);
            Map extraParams = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "life_mall_channel");
            if (poiBundle2 != null) {
                str2 = poiBundle2.cityCode;
            } else {
                str2 = null;
            }
            c1909230zfq.LJ("channel_city", str2);
            if (poiBundle2 != null) {
                str3 = poiBundle2.enterId;
            } else {
                str3 = null;
            }
            c1909230zfq.LJ("life_mall_session_id", str3);
            if (jSONObjectLIZJ != null) {
                strOptString = jSONObjectLIZJ.optString("life_mall_filter_session_id");
            } else {
                strOptString = null;
            }
            c1909230zfq.LJ("life_mall_filter_session_id", strOptString);
            if (poiBundle3 != null) {
                str4 = poiBundle3.poiId;
            } else {
                str4 = null;
            }
            c1909230zfq.LJ("poi_id", str4);
            if (poiBundle3 != null) {
                str5 = poiBundle3.backendType;
            } else {
                str5 = null;
            }
            c1909230zfq.LJ("poi_backend_type", str5);
            c1909230zfq.LJ("poi_device_samecity", C20744915zo.LIZ(poiBundle2));
            c1909230zfq.LJ("poi_device_distance_m", (String) extraParams.get("poi_device_distance_m"));
            c1909230zfq.LJ("has_service", (String) extraParams.get("has_service"));
            c1909230zfq.LJ("rank", (String) extraParams.get("rank"));
            if (jSONObjectLIZJ != null) {
                strOptString2 = jSONObjectLIZJ.optString("rank_type");
            } else {
                strOptString2 = null;
            }
            c1909230zfq.LJ("rank_type", strOptString2);
            if (jSONObjectLIZJ != null) {
                strOptString3 = jSONObjectLIZJ.optString("hot_type");
            } else {
                strOptString3 = null;
            }
            c1909230zfq.LJ("hot_type", strOptString3);
            if (jSONObjectLIZJ != null) {
                strOptString4 = jSONObjectLIZJ.optString("region_type");
            } else {
                strOptString4 = null;
            }
            c1909230zfq.LJ("region_type", strOptString4);
            c1909230zfq.LJ("life_mall_poi_show_id", (String) extraParams.get("life_mall_poi_show_id"));
            c1909230zfq.LJ("sort_id", (String) extraParams.get("sort_id"));
            c1909230zfq.LJ("req_id", (String) extraParams.get("req_id"));
            c1909230zfq.LJ("sort_session_id", (String) extraParams.get("sort_session_id"));
            c1909230zfq.LJ("previous_enter_from", "shangchang_poi_page");
            c1909230zfq.LJ("previous_enter_method", "bottom_list");
            c1909230zfq.LJ("frontend_typecode_l1", "000000");
            c1909230zfq.LJ("to_filter_text", "全部");
            if (poiBundle2 != null) {
                str6 = poiBundle2.enterId;
            } else {
                str6 = null;
            }
            c1909230zfq.LJ("previous_page_poi_enter_id", str6);
            if (poiBundle2 != null) {
                str7 = poiBundle2.poiId;
            } else {
                str7 = null;
            }
            c1909230zfq.LJ("previous_page_poi_id", str7);
            if (poiBundle2 != null) {
                str8 = poiBundle2.backendType;
            } else {
                str8 = null;
            }
            c1909230zfq.LJ("previous_page_poi_backend_type", str8);
            c1909230zfq.LJ("previous_page_poi_device_samecity", C20744915zo.LIZ(poiBundle2));
            if (poiBundle2 != null) {
                str9 = poiBundle2.awemeid;
            } else {
                str9 = null;
            }
            c1909230zfq.LJ("group_id", str9);
            if (poiBundle2 != null) {
                str10 = poiBundle2.authorId;
            } else {
                str10 = null;
            }
            c1909230zfq.LJ("author_id", str10);
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
            C1015280cPz.LIZJ("life_mall_channel_poi_click", map);
            Uri.Builder builderBuildUpon = Uri.parse("aweme://poi/detail?").buildUpon();
            builderBuildUpon.appendQueryParameter("enter_from", "life_mall_channel");
            PoiBundle poiBundle4 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle4 != null) {
                str11 = poiBundle4.poiId;
            } else {
                str11 = null;
            }
            builderBuildUpon.appendQueryParameter("id", str11);
            builderBuildUpon.appendQueryParameter("track_enter_detail", ProfileManager.VERSION);
            PoiBundle poiBundle5 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle5 != null) {
                str12 = poiBundle5.fromGroupId;
            } else {
                str12 = null;
            }
            builderBuildUpon.appendQueryParameter("group_id", str12);
            builderBuildUpon.appendQueryParameter("trace_session_id", str);
            JSONObject jSONObject = new JSONObject();
            PoiBundle poiBundle6 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle6 != null) {
                str13 = poiBundle6.enterId;
            } else {
                str13 = null;
            }
            jSONObject.put("life_mall_session_id", str13);
            if (jSONObjectLIZJ != null) {
                strOptString5 = jSONObjectLIZJ.optString("life_mall_filter_session_id");
            } else {
                strOptString5 = null;
            }
            jSONObject.put("life_mall_filter_session_id", strOptString5);
            C1909040zfX model5 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model5 == null || (mallPoiCellLIZJ5 = model5.LIZJ()) == null || (spuInfo = mallPoiCellLIZJ5.getSpuInfo()) == null || !spuInfo.isEmpty()) {
                str20 = ProfileManager.VERSION;
            }
            jSONObject.put("has_service", str20);
            PoiBundle poiBundle7 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle7 != null) {
                str14 = poiBundle7.cityCode;
            } else {
                str14 = null;
            }
            jSONObject.put("channel_city", str14);
            jSONObject.put("poi_device_distance_m", ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getPoiDeviceSameCityM());
            jSONObject.put("rank", ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getPosition() + 1);
            if (jSONObjectLIZJ != null) {
                strOptString6 = jSONObjectLIZJ.optString("rank_type");
            } else {
                strOptString6 = null;
            }
            jSONObject.put("rank_type", strOptString6);
            if (jSONObjectLIZJ != null) {
                strOptString7 = jSONObjectLIZJ.optString("region_type");
            } else {
                strOptString7 = null;
            }
            jSONObject.put("region_type", strOptString7);
            if (jSONObjectLIZJ != null) {
                strOptString8 = jSONObjectLIZJ.optString("hot_type");
            } else {
                strOptString8 = null;
            }
            jSONObject.put("hot_type", strOptString8);
            jSONObject.put("life_mall_poi_show_id", strLJJJJIZL);
            C1909040zfX model6 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model6 != null && (mallPoiCellLIZJ4 = model6.LIZJ()) != null) {
                reqId2 = mallPoiCellLIZJ4.getReqId();
            } else {
                reqId2 = null;
            }
            jSONObject.put("req_id", reqId2);
            C1909040zfX model7 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model7 != null && (mallPoiCellLIZJ3 = model7.LIZJ()) != null) {
                sortId2 = mallPoiCellLIZJ3.getSortId();
            } else {
                sortId2 = null;
            }
            jSONObject.put("sort_id", sortId2);
            C1909040zfX model8 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model8 != null && (mallPoiCellLIZJ2 = model8.LIZJ()) != null) {
                sortSessionId2 = mallPoiCellLIZJ2.getSortSessionId();
            } else {
                sortSessionId2 = null;
            }
            jSONObject.put("sort_session_id", sortSessionId2);
            jSONObject.put("frontend_typecode_l1", "000000");
            jSONObject.put("to_filter_text", "全部");
            jSONObject.put("previous_enter_from", "shangchang_poi_page");
            jSONObject.put("previous_enter_method", "bottom_list");
            PoiBundle poiBundle8 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle8 != null) {
                str15 = poiBundle8.enterId;
            } else {
                str15 = null;
            }
            jSONObject.put("previous_page_poi_enter_id", str15);
            PoiBundle poiBundle9 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle9 != null) {
                str16 = poiBundle9.poiId;
            } else {
                str16 = null;
            }
            jSONObject.put("previous_page_poi_id", str16);
            PoiBundle poiBundle10 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle10 != null) {
                str17 = poiBundle10.backendType;
            } else {
                str17 = null;
            }
            jSONObject.put("previous_page_poi_backend_type", str17);
            jSONObject.put("previous_page_poi_device_samecity", C20744915zo.LIZ(((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x));
            PoiBundle poiBundle11 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle11 != null) {
                str18 = poiBundle11.authorId;
            } else {
                str18 = null;
            }
            jSONObject.put("author_id", str18);
            PoiBundle poiBundle12 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).x;
            if (poiBundle12 != null) {
                str19 = poiBundle12.fromGroupId;
            } else {
                str19 = null;
            }
            jSONObject.put("group_id", str19);
            builderBuildUpon.appendQueryParameter("track_enter_detail_extra_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("life_mall_channel_enter_from", "shangchang_poi_page");
            jSONObject3.put("life_mall_channel_enter_method", "bottom_list");
            C1909040zfX model9 = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model9 != null && (mallPoiCellLIZJ = model9.LIZJ()) != null && (reqId3 = mallPoiCellLIZJ.getReqId()) != null) {
                str21 = reqId3;
            }
            jSONObject3.put("life_mall_channel_req_id", str21);
            jSONObject3.put("frontend_typecode_l1", "000000");
            jSONObject2.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            builderBuildUpon.appendQueryParameter("extra_session_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
            Context context = ((PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "this.context");
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
            interfaceC1507250pDULJJJJI.LJFF(context, string).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallCellDitoView$setCardClickListener$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_view_mall_view_PoiMallCellDitoView$setCardClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$29(Y.ACListenerS54S0200000_42 r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0200000_42.LIZ$29(Y.ACListenerS54S0200000_42, android.view.View):void");
    }

    public static void LIZ$42(ACListenerS54S0200000_42 aCListenerS54S0200000_42, View view) throws JSONException {
        String simpleName;
        PoiBundle poiBundle;
        String str;
        boolean z;
        Object obj;
        String reqId;
        String sortId;
        String sortSessionId;
        String str2;
        String str3;
        String strOptString;
        String str4;
        String str5;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String strOptString5;
        String str14;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String reqId2;
        String sortId2;
        String sortSessionId2;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ;
        String reqId3;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ2;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ3;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ4;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ5;
        List<com.ss.android.ugc.aweme.poi.mall.model.CommonSpuInfo> spuInfo;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ6;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ7;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ8;
        com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell mallPoiCellLIZJ9;
        List<com.ss.android.ugc.aweme.poi.mall.model.CommonSpuInfo> spuInfo2;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS54S0200000_42.l0) && (poiBundle = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y) != null && (str = poiBundle.sessionId) != null) {
            JSONObject jSONObjectLJ = C167H.LJ(str);
            String strLJJJLIIL = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).LJJJLIIL(jSONObjectLJ);
            com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView poiMallCellDitoView = (com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1;
            PoiBundle poiBundle2 = poiMallCellDitoView.y;
            PoiBundle poiBundle3 = poiMallCellDitoView.z;
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("rank", String.valueOf(poiMallCellDitoView.getPosition() + 1));
            C1909190zfm model = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model != null && (mallPoiCellLIZJ9 = model.LIZJ()) != null && (spuInfo2 = mallPoiCellLIZJ9.getSpuInfo()) != null && spuInfo2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            String str20 = "0";
            if (z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("has_service", obj);
            C1909190zfm model2 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            String str21 = "";
            if (model2 == null || (mallPoiCellLIZJ8 = model2.LIZJ()) == null || (reqId = mallPoiCellLIZJ8.getReqId()) == null) {
                reqId = "";
            }
            pairArr[2] = TuplesKt.to("req_id", reqId);
            C1909190zfm model3 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model3 == null || (mallPoiCellLIZJ7 = model3.LIZJ()) == null || (sortId = mallPoiCellLIZJ7.getSortId()) == null) {
                sortId = "";
            }
            pairArr[3] = TuplesKt.to("sort_id", sortId);
            C1909190zfm model4 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model4 == null || (mallPoiCellLIZJ6 = model4.LIZJ()) == null || (sortSessionId = mallPoiCellLIZJ6.getSortSessionId()) == null) {
                sortSessionId = "";
            }
            pairArr[4] = TuplesKt.to("sort_session_id", sortSessionId);
            pairArr[5] = TuplesKt.to("poi_device_distance_m", ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getPoiDeviceSameCityM());
            pairArr[6] = TuplesKt.to("life_mall_poi_show_id", strLJJJLIIL);
            Map extraParams = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "life_mall_channel");
            if (poiBundle2 != null) {
                str2 = poiBundle2.cityCode;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("channel_city", str2);
            if (poiBundle2 != null) {
                str3 = poiBundle2.enterId;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("life_mall_session_id", str3);
            if (jSONObjectLJ != null) {
                strOptString = jSONObjectLJ.optString("life_mall_filter_session_id");
            } else {
                strOptString = null;
            }
            eventMapBuilderNewBuilder.appendParam("life_mall_filter_session_id", strOptString);
            if (poiBundle3 != null) {
                str4 = poiBundle3.poiId;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str4);
            if (poiBundle3 != null) {
                str5 = poiBundle3.backendType;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", str5);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", C1489590ol0.LIZ(poiBundle2));
            eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", (String) extraParams.get("poi_device_distance_m"));
            eventMapBuilderNewBuilder.appendParam("has_service", (String) extraParams.get("has_service"));
            eventMapBuilderNewBuilder.appendParam("rank", (String) extraParams.get("rank"));
            if (jSONObjectLJ != null) {
                strOptString2 = jSONObjectLJ.optString("rank_type");
            } else {
                strOptString2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("rank_type", strOptString2);
            if (jSONObjectLJ != null) {
                strOptString3 = jSONObjectLJ.optString("hot_type");
            } else {
                strOptString3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("hot_type", strOptString3);
            if (jSONObjectLJ != null) {
                strOptString4 = jSONObjectLJ.optString("region_type");
            } else {
                strOptString4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("region_type", strOptString4);
            eventMapBuilderNewBuilder.appendParam("life_mall_poi_show_id", (String) extraParams.get("life_mall_poi_show_id"));
            eventMapBuilderNewBuilder.appendParam("sort_id", (String) extraParams.get("sort_id"));
            eventMapBuilderNewBuilder.appendParam("req_id", (String) extraParams.get("req_id"));
            eventMapBuilderNewBuilder.appendParam("sort_session_id", (String) extraParams.get("sort_session_id"));
            eventMapBuilderNewBuilder.appendParam("previous_enter_from", "shangchang_poi_page");
            eventMapBuilderNewBuilder.appendParam("previous_enter_method", "bottom_list");
            eventMapBuilderNewBuilder.appendParam("frontend_typecode_l1", "000000");
            eventMapBuilderNewBuilder.appendParam("to_filter_text", "全部");
            if (poiBundle2 != null) {
                str6 = poiBundle2.enterId;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_enter_id", str6);
            if (poiBundle2 != null) {
                str7 = poiBundle2.poiId;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_id", str7);
            if (poiBundle2 != null) {
                str8 = poiBundle2.backendType;
            } else {
                str8 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_backend_type", str8);
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_device_samecity", C1489590ol0.LIZ(poiBundle2));
            if (poiBundle2 != null) {
                str9 = poiBundle2.awemeid;
            } else {
                str9 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str9);
            if (poiBundle2 != null) {
                str10 = poiBundle2.authorId;
            } else {
                str10 = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str10);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_mall_channel_poi_click", mapBuilder);
            Uri.Builder builderBuildUpon = Uri.parse("aweme://poi/detail?").buildUpon();
            builderBuildUpon.appendQueryParameter("enter_from", "life_mall_channel");
            PoiBundle poiBundle4 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).z;
            if (poiBundle4 != null) {
                str11 = poiBundle4.poiId;
            } else {
                str11 = null;
            }
            builderBuildUpon.appendQueryParameter("id", str11);
            builderBuildUpon.appendQueryParameter("track_enter_detail", ProfileManager.VERSION);
            PoiBundle poiBundle5 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).z;
            if (poiBundle5 != null) {
                str12 = poiBundle5.fromGroupId;
            } else {
                str12 = null;
            }
            builderBuildUpon.appendQueryParameter("group_id", str12);
            builderBuildUpon.appendQueryParameter("trace_session_id", str);
            JSONObject jSONObject = new JSONObject();
            PoiBundle poiBundle6 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle6 != null) {
                str13 = poiBundle6.enterId;
            } else {
                str13 = null;
            }
            jSONObject.put("life_mall_session_id", str13);
            if (jSONObjectLJ != null) {
                strOptString5 = jSONObjectLJ.optString("life_mall_filter_session_id");
            } else {
                strOptString5 = null;
            }
            jSONObject.put("life_mall_filter_session_id", strOptString5);
            C1909190zfm model5 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model5 == null || (mallPoiCellLIZJ5 = model5.LIZJ()) == null || (spuInfo = mallPoiCellLIZJ5.getSpuInfo()) == null || !spuInfo.isEmpty()) {
                str20 = ProfileManager.VERSION;
            }
            jSONObject.put("has_service", str20);
            PoiBundle poiBundle7 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle7 != null) {
                str14 = poiBundle7.cityCode;
            } else {
                str14 = null;
            }
            jSONObject.put("channel_city", str14);
            jSONObject.put("poi_device_distance_m", ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getPoiDeviceSameCityM());
            jSONObject.put("rank", ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getPosition() + 1);
            if (jSONObjectLJ != null) {
                strOptString6 = jSONObjectLJ.optString("rank_type");
            } else {
                strOptString6 = null;
            }
            jSONObject.put("rank_type", strOptString6);
            if (jSONObjectLJ != null) {
                strOptString7 = jSONObjectLJ.optString("region_type");
            } else {
                strOptString7 = null;
            }
            jSONObject.put("region_type", strOptString7);
            if (jSONObjectLJ != null) {
                strOptString8 = jSONObjectLJ.optString("hot_type");
            } else {
                strOptString8 = null;
            }
            jSONObject.put("hot_type", strOptString8);
            jSONObject.put("life_mall_poi_show_id", strLJJJLIIL);
            C1909190zfm model6 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model6 != null && (mallPoiCellLIZJ4 = model6.LIZJ()) != null) {
                reqId2 = mallPoiCellLIZJ4.getReqId();
            } else {
                reqId2 = null;
            }
            jSONObject.put("req_id", reqId2);
            C1909190zfm model7 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model7 != null && (mallPoiCellLIZJ3 = model7.LIZJ()) != null) {
                sortId2 = mallPoiCellLIZJ3.getSortId();
            } else {
                sortId2 = null;
            }
            jSONObject.put("sort_id", sortId2);
            C1909190zfm model8 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model8 != null && (mallPoiCellLIZJ2 = model8.LIZJ()) != null) {
                sortSessionId2 = mallPoiCellLIZJ2.getSortSessionId();
            } else {
                sortSessionId2 = null;
            }
            jSONObject.put("sort_session_id", sortSessionId2);
            jSONObject.put("frontend_typecode_l1", "000000");
            jSONObject.put("to_filter_text", "全部");
            jSONObject.put("previous_enter_from", "shangchang_poi_page");
            jSONObject.put("previous_enter_method", "bottom_list");
            PoiBundle poiBundle8 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle8 != null) {
                str15 = poiBundle8.enterId;
            } else {
                str15 = null;
            }
            jSONObject.put("previous_page_poi_enter_id", str15);
            PoiBundle poiBundle9 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle9 != null) {
                str16 = poiBundle9.poiId;
            } else {
                str16 = null;
            }
            jSONObject.put("previous_page_poi_id", str16);
            PoiBundle poiBundle10 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle10 != null) {
                str17 = poiBundle10.backendType;
            } else {
                str17 = null;
            }
            jSONObject.put("previous_page_poi_backend_type", str17);
            jSONObject.put("previous_page_poi_device_samecity", C1489590ol0.LIZ(((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y));
            PoiBundle poiBundle11 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle11 != null) {
                str18 = poiBundle11.authorId;
            } else {
                str18 = null;
            }
            jSONObject.put("author_id", str18);
            PoiBundle poiBundle12 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).y;
            if (poiBundle12 != null) {
                str19 = poiBundle12.fromGroupId;
            } else {
                str19 = null;
            }
            jSONObject.put("group_id", str19);
            builderBuildUpon.appendQueryParameter("track_enter_detail_extra_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("life_mall_channel_enter_from", "shangchang_poi_page");
            jSONObject3.put("life_mall_channel_enter_method", "bottom_list");
            C1909190zfm model9 = ((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getModel();
            if (model9 != null && (mallPoiCellLIZJ = model9.LIZJ()) != null && (reqId3 = mallPoiCellLIZJ.getReqId()) != null) {
                str21 = reqId3;
            }
            jSONObject3.put("life_mall_channel_req_id", str21);
            jSONObject3.put("frontend_typecode_l1", "000000");
            jSONObject2.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            builderBuildUpon.appendQueryParameter("extra_session_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            SmartRouter.buildRoute(((com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView) aCListenerS54S0200000_42.l1).getContext(), builderBuildUpon.build().toString()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0200000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallCellDitoView$setCardClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallCellDitoView$setCardClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS54S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
