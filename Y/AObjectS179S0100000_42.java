package Y;

import X.AbstractC207579164o;
import X.AbstractC207701169g;
import X.AnonymousClass1610;
import X.AnonymousClass1646;
import X.AnonymousClass1689;
import X.AnonymousClass1698;
import X.C02YV;
import X.C08LD;
import X.C09BC;
import X.C0D3C;
import X.C0DMN;
import X.C0DU7;
import X.C0G2R;
import X.C0O2U;
import X.C0OP7;
import X.C0W5K;
import X.C1002310c54;
import X.C1025120cfr;
import X.C15NZ;
import X.C15PA;
import X.C15PB;
import X.C15PD;
import X.C15PF;
import X.C15PJ;
import X.C15PN;
import X.C15PU;
import X.C15PZ;
import X.C15Q7;
import X.C15R8;
import X.C15RT;
import X.C15SJ;
import X.C15UM;
import X.C15YB;
import X.C15YF;
import X.C15YJ;
import X.C15YL;
import X.C15YR;
import X.C15YT;
import X.C15YU;
import X.C15YZ;
import X.C160F;
import X.C160M;
import X.C162L;
import X.C164B;
import X.C164E;
import X.C165L;
import X.C168W;
import X.C169A;
import X.C169B;
import X.C169Y;
import X.C16A5;
import X.C16A6;
import X.C16AV;
import X.C16AX;
import X.C16G3;
import X.C16GB;
import X.C16L8;
import X.C16LA;
import X.C16LB;
import X.C16LC;
import X.C16PI;
import X.C16PJ;
import X.C16PK;
import X.C16XC;
import X.C16XG;
import X.C16XM;
import X.C16XT;
import X.C16YK;
import X.C16YZ;
import X.C16Z3;
import X.C16Z4;
import X.C16Z5;
import X.C16Z6;
import X.C1707880uR5;
import X.C1876207Gj;
import X.C1903680zWt;
import X.C1907990zdq;
import X.C1909810zgm;
import X.C1913900znN;
import X.C19911712oi;
import X.C1E3I;
import X.C20033313Jw;
import X.C20520415Bf;
import X.C20548015Lv;
import X.C20556415Pb;
import X.C20557115Pi;
import X.C20557715Po;
import X.C20557815Pp;
import X.C20558715Py;
import X.C20559715Qi;
import X.C20559815Qj;
import X.C20560215Qn;
import X.C20561115Qw;
import X.C20576515Wu;
import X.C20576615Wv;
import X.C20579615Xz;
import X.C20581015Yn;
import X.C20584315Zu;
import X.C20597215bz;
import X.C20634715i2;
import X.C20637915iY;
import X.C2065507wI;
import X.C2065607wJ;
import X.C20742915zU;
import X.C207465160e;
import X.C207485160y;
import X.C207545163g;
import X.C207558163t;
import X.C207574164j;
import X.C207575164k;
import X.C207714169t;
import X.C207715169u;
import X.C20816316Ra;
import X.C20816416Rb;
import X.C20832116Xc;
import X.C20835216Yh;
import X.C20835516Yk;
import X.C20835616Yl;
import X.C20836616Yv;
import X.C20836916Yy;
import X.C2263108n4;
import X.C326420Ck9;
import X.C337620D5h;
import X.C562240Lud;
import X.C977490bR2;
import X.InterfaceC20556315Pa;
import X.InterfaceC20638115ia;
import X.InterfaceC20772416Ad;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.live.api.commerce.ISendCoupon;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentSkuGuideDialog;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentStatsLayout;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTitleBarView;
import com.bytedance.android.shopping.anchorv3.comment.widget.VisibilityEventScrollView;
import com.bytedance.android.shopping.anchorv3.commentv2.api.ToastData;
import com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentTitleBarViewV2;
import com.bytedance.android.shopping.anchorv3.commentv2.root.CommentRootLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.stat.CommentStatUI;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.singlerowtag.SingleRowTagUI;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI;
import com.bytedance.android.shopping.commentgallery.view.CommentGalleryViewer;
import com.bytedance.android.shopping.commentgallery.view.newcommentgallery.NewCommentGalleryViewer;
import com.bytedance.android.shopping.commentv3.view.CommentGalleryDialog;
import com.bytedance.android.shopping.infeed.InFeedProductFragment;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.ui.InFeedProductAdapter;
import com.bytedance.android.shopping.infeed.ui.InFeedProductRecyclerview;
import com.bytedance.android.ui.ec.widget.guide.ECFunctionGuideView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.event.DitoEventBus;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ECCommonPublishExtension;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.GeneralAnchorExtension;
import com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.ui.PoiFTaskDetailPageFragment;
import com.ss.android.ugc.aweme.dsp.settings.PublishModifyAnchorSettings;
import com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUiPullExtend;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiSearchActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV3Style;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageBackgroundView;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor;
import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;
import com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor;
import com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2;
import com.ss.android.ugc.aweme.poi.bean.PoiNearbyRecommendStruct;
import com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiChainBrand;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.helper.PoiMapNearbyRecommendModel;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceMultiCommentLynxIndicatorView;
import com.ss.android.ugc.aweme.poi.photodraweeview.videoline.PoiProgressLayout;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$PoiMapStyle;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapNewBottomLayout;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.JxReeditAnchorPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.LocationActivityPublishExtension;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView;
import com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView;
import com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.ObservableEmitter;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS618S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class AObjectS179S0100000_42 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
            case 152:
                onChanged$152(this, obj);
                break;
            case 153:
                onChanged$153(this, obj);
                break;
            case 154:
                onChanged$154(this, obj);
                break;
            case 155:
                onChanged$155(this, obj);
                break;
            case 156:
                onChanged$156(this, obj);
                break;
            case 157:
                onChanged$157(this, obj);
                break;
            case 158:
                onChanged$158(this, obj);
                break;
            case 159:
                onChanged$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                onChanged$160(this, obj);
                break;
            case 161:
                onChanged$161(this, obj);
                break;
            case 162:
                onChanged$162(this, obj);
                break;
            case 163:
                onChanged$163(this, obj);
                break;
            case 164:
                onChanged$164(this, obj);
                break;
        }
    }

    public static final void onChanged$101(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJIL();
    }

    public static final void onChanged$102(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJIJIL();
    }

    public static final void onChanged$103(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJIJL();
    }

    public static final void onChanged$120(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJIJL();
    }

    public static final void onChanged$121(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJIJIIJIL();
    }

    public static final void onChanged$122(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJIJIL();
    }

    public static final void onChanged$14(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).onAdapterDataChange();
    }

    public static final void onChanged$156(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS179S0100000_42.l0).onNext(obj);
    }

    public static final void onChanged$162(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS179S0100000_42.l0).onNext(obj);
    }

    public static final void onChanged$164(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS179S0100000_42.l0).onNext(obj);
    }

    public static final void onChanged$4(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ECBaseDialogFragment) aObjectS179S0100000_42.l0).onLoadingData();
    }

    public static final void onChanged$5(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ECBaseDialogFragment) aObjectS179S0100000_42.l0).onLoadingFinish();
    }

    public static final void onChanged$6(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ECBaseDialogFragment) aObjectS179S0100000_42.l0).onLoadingError();
    }

    public static final void onChanged$63(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C20816416Rb) aObjectS179S0100000_42.l0).LJJLIIIJLLLLLLLZ();
    }

    public AObjectS179S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$10(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).onShowCouponDetailGuide((String) obj);
    }

    public static final void onChanged$104(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C16AX c16ax = (C16AX) obj;
        PoiBaseAnchor poiBaseAnchor = (PoiBaseAnchor) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(c16ax);
        poiBaseAnchor.LJJIII(c16ax);
    }

    public static final void onChanged$108(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((EditGoodsAnchorExtension) aObjectS179S0100000_42.l0).LIZLLL(bool.booleanValue());
        }
    }

    public static final void onChanged$11(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ECFunctionGuideView eCFunctionGuideView = ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).mECFunctionGuideView;
        if (eCFunctionGuideView != null) {
            eCFunctionGuideView.setVisibility(8);
        }
    }

    public static final void onChanged$112(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        IAVPublishExtension.Callback callback;
        PoiPublishExtension poiPublishExtension = (PoiPublishExtension) aObjectS179S0100000_42.l0;
        C20832116Xc c20832116Xc = poiPublishExtension.p;
        if (c20832116Xc != null && (callback = poiPublishExtension.v) != null) {
            callback.showLayer(c20832116Xc);
        }
    }

    public static final void onChanged$12(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        View view = (View) obj;
        if (view != null) {
            ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).onShowEndCouponGuide(view);
        }
    }

    public static final void onChanged$123(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C16AX c16ax = (C16AX) obj;
        BaseAnchorV2 baseAnchorV2 = (BaseAnchorV2) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(c16ax);
        baseAnchorV2.LJJII(c16ax);
    }

    public static final void onChanged$144(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((C20836916Yy) aObjectS179S0100000_42.l0).LIZIZ(bool.booleanValue());
        }
    }

    public static final void onChanged$145(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((C16Z6) aObjectS179S0100000_42.l0).LIZ(bool.booleanValue());
        }
    }

    public static final void onChanged$146(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((C16Z4) aObjectS179S0100000_42.l0).LIZ(bool.booleanValue());
        }
    }

    public static final void onChanged$147(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((C16Z3) aObjectS179S0100000_42.l0).LIZ(bool.booleanValue());
        }
    }

    public static final void onChanged$148(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((C16Z5) aObjectS179S0100000_42.l0).LIZ(bool.booleanValue());
        }
    }

    public static final void onChanged$149(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        OldGoodsHeaderView oldGoodsHeaderView = (OldGoodsHeaderView) aObjectS179S0100000_42.l0;
        oldGoodsHeaderView.C = ((C1909810zgm) obj).LIZLLL;
        oldGoodsHeaderView.LJJLI();
    }

    public static final void onChanged$150(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20816316Ra c20816316Ra = (C20816316Ra) aObjectS179S0100000_42.l0;
        c20816316Ra.I = ((C1909810zgm) obj).LIZLLL;
        c20816316Ra.LJJLIL();
    }

    public static final void onChanged$151(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        MenuGoodsHeaderView menuGoodsHeaderView = (MenuGoodsHeaderView) aObjectS179S0100000_42.l0;
        menuGoodsHeaderView.C = ((C1909810zgm) obj).LIZLLL;
        menuGoodsHeaderView.LJJLI();
    }

    public static final void onChanged$17(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).mLoadingLayout.setVisibility(0);
    }

    public static final void onChanged$2(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C0OP7.LJIILLIIL(((ECBaseDialogFragment) aObjectS179S0100000_42.l0).getContext(), (String) obj);
    }

    public static final void onChanged$25(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C20584315Zu) aObjectS179S0100000_42.l0).h2((PagingLoadingStatus) obj);
    }

    public static final void onChanged$49(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20559715Qi c20559715Qi = (C20559715Qi) aObjectS179S0100000_42.l0;
        c20559715Qi.LJ(new ALambdaS926S0100000_42(c20559715Qi, 61));
    }

    public static final void onChanged$57(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        EventBus.getDefault().unregister((DitoEventBus) aObjectS179S0100000_42.l0);
    }

    public static final void onChanged$58(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        EventBus.getDefault().unregister((com.bytedance.locallife.dito.event.DitoEventBus) aObjectS179S0100000_42.l0);
    }

    public static final void onChanged$61(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20816416Rb c20816416Rb = (C20816416Rb) aObjectS179S0100000_42.l0;
        c20816416Rb.u1 = ((C1907990zdq) obj).LIZLLL;
        c20816416Rb.LJJLI();
    }

    public static final void onChanged$7(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((ECBaseDialogFragment) aObjectS179S0100000_42.l0).onPermissionDenied((String) obj);
    }

    public static final void onChanged$71(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((ECCommonPublishExtension) aObjectS179S0100000_42.l0).LJ(bool.booleanValue());
        }
    }

    public static final void onChanged$73(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((C20835216Yh) aObjectS179S0100000_42.l0).LIZ(bool.booleanValue());
        }
    }

    public static final void onChanged$75(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((GeneralAnchorExtension) aObjectS179S0100000_42.l0).LJFF(bool.booleanValue());
        }
    }

    public static final void onChanged$8(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).mLoadingLayout.setVisibility(8);
    }

    public static final void onChanged$85(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((EnterpriseMarketingToolPublishExtension) aObjectS179S0100000_42.l0).LIZ("star_atlas_change");
    }

    public static final void onChanged$9(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).onCouponListScroll(num.intValue());
        }
    }

    public static final void onChanged$90(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        List list = (List) obj;
        C162L c162l = ((LocationSendActivity) aObjectS179S0100000_42.l0).n;
        if (c162l != null) {
            c162l.LLLLIL(null, list);
        }
    }

    public static final void onChanged$96(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15NZ c15nz = (C15NZ) obj;
        StreakLabelUI streakLabelUI = (StreakLabelUI) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(c15nz);
        streakLabelUI.LJFF(c15nz);
    }

    public static final void onChanged$1(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C16A6 c16a6 = (C16A6) obj;
        AnonymousClass1689<C16A6> anonymousClass1689LJJI = ((CategoryAnchor) aObjectS179S0100000_42.l0).LJJI();
        Intrinsics.checkNotNull(c16a6);
        anonymousClass1689LJJI.LIZIZ(c16a6);
        ((CategoryAnchor) aObjectS179S0100000_42.l0).LJJIJIIJI();
    }

    public static final void onChanged$110(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String strLIZ;
        C16XG c16xg = (C16XG) obj;
        C20832116Xc c20832116Xc = ((PoiPublishExtension) aObjectS179S0100000_42.l0).p;
        if (c20832116Xc != null) {
            if (c16xg != null) {
                strLIZ = c16xg.LIZ();
            } else {
                strLIZ = null;
            }
            c20832116Xc.setDefaultTitleText(strLIZ);
        }
    }

    public static final void onChanged$113(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        C16XT c16xt = ((PoiPublishExtension) aObjectS179S0100000_42.l0).a;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            c16xt.f = false;
        } else {
            c16xt.getClass();
        }
    }

    public static final void onChanged$126(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C16A6 c16a6 = (C16A6) obj;
        AnonymousClass1689<C16A6> anonymousClass1689LJJ = ((AnonymousClass1698) aObjectS179S0100000_42.l0).LJJ();
        Intrinsics.checkNotNull(c16a6);
        anonymousClass1689LJJ.LIZIZ(c16a6);
        ((AnonymousClass1698) aObjectS179S0100000_42.l0).LJJIJ();
    }

    public static final void onChanged$128(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C16A5 c16a5 = (C16A5) obj;
        C169Y c169yLJJ = ((C168W) aObjectS179S0100000_42.l0).LJJ();
        Intrinsics.checkNotNull(c16a5);
        c169yLJJ.LIZIZ(c16a5);
        ((C168W) aObjectS179S0100000_42.l0).LJJIJ();
    }

    public static final void onChanged$139(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C0W5K c0w5k;
        if (((Boolean) obj).booleanValue() && (c0w5k = ((C20634715i2) aObjectS179S0100000_42.l0).x1) != null) {
            c0w5k.sendRequest(new Object[0]);
        }
    }

    public static final void onChanged$157(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        List<PromotionProductSkuStruct> list = (List) obj;
        C15PJ c15pj = (C15PJ) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(list);
        c15pj.e = list;
        ((C15PJ) aObjectS179S0100000_42.l0).LLJJL();
    }

    public static final void onChanged$158(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Map<String, String> map = (Map) obj;
        C15PJ c15pj = (C15PJ) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(map);
        c15pj.d = map;
        ((C15PJ) aObjectS179S0100000_42.l0).LLJJL();
    }

    public static final void onChanged$16(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C562240Lud c562240Lud = (C562240Lud) obj;
        if (c562240Lud != null) {
            if (c562240Lud.LJIIL == 0) {
                ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).showDistributeCouponDialog(c562240Lud);
            } else {
                ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).endDistributeCoupon(c562240Lud);
            }
        }
    }

    public static final void onChanged$161(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C16A5 c16a5 = (C16A5) obj;
        InterfaceC20772416Ad interfaceC20772416AdLJJI = ((GoodsAnchor) aObjectS179S0100000_42.l0).LJJI();
        Intrinsics.checkNotNull(c16a5);
        interfaceC20772416AdLJJI.LIZIZ(c16a5);
        ((GoodsAnchor) aObjectS179S0100000_42.l0).LJJIJIIJI();
    }

    public static final void onChanged$163(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ECFrescoHelper.bindImage((GenericDraweeView) ((C1E3I) aObjectS179S0100000_42.l0).getQuery().find(R.id.kj2).view(), (String) obj);
    }

    public static final void onChanged$19(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15YF c15yf;
        List list = (List) obj;
        if (list != null && (c15yf = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).flashListAdapter) != null) {
            ((ArrayList) c15yf.b).clear();
            ((ArrayList) c15yf.b).addAll(list);
            c15yf.notifyDataSetChanged();
        }
    }

    public static final void onChanged$3(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        Context context = ((ECBaseDialogFragment) aObjectS179S0100000_42.l0).getContext();
        if (context != null) {
            C0OP7.LJIILLIIL(context, PluginResourcesKt.string(context, num.intValue()));
        }
    }

    public static final void onChanged$31(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C15PN) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15PA) obj, 25));
    }

    public static final void onChanged$32(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((CommentRootLogic) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((ToastData) obj, 26));
    }

    public static final void onChanged$38(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C20558715Py) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15Q7) obj, 52));
    }

    public static final void onChanged$40(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C20557115Pi) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15Q7) obj, 53));
    }

    public static final void onChanged$42(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C20557815Pp) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15Q7) obj, 54));
    }

    public static final void onChanged$43(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        TextView textView;
        String str = (String) obj;
        View view = ((CommentTitleUI) aObjectS179S0100000_42.l0).d;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6)) != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    public static final void onChanged$46(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((CommentTitleLogic) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15PA) obj, 55));
    }

    public static final void onChanged$50(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((C20559815Qj) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15R8) obj, 63));
    }

    public static final void onChanged$51(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((com.bytedance.android.shopping.commentv3.uitree.root.CommentRootLogic) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((com.bytedance.android.shopping.commentv3.data.interfaces.ToastData) obj, 66));
    }

    public static final void onChanged$52(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        if (!((com.bytedance.android.shopping.commentv3.uitree.root.CommentRootLogic) aObjectS179S0100000_42.l0).LJII) {
            new C0O2U("ec_comment_verify_problem", new LinkedHashMap()).post(null, null);
            ((com.bytedance.android.shopping.commentv3.uitree.root.CommentRootLogic) aObjectS179S0100000_42.l0).LJII = true;
        }
    }

    public static final void onChanged$53(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleLogic) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42((C15PA) obj, 79));
    }

    public static final void onChanged$59(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        com.bytedance.locallife.pdp.view.MenuGoodsHeaderView menuGoodsHeaderView = (com.bytedance.locallife.pdp.view.MenuGoodsHeaderView) aObjectS179S0100000_42.l0;
        menuGoodsHeaderView.L = ((C1907990zdq) obj).LIZLLL * 1.0f;
        menuGoodsHeaderView.LJJJJLL();
    }

    public static final void onChanged$62(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        com.bytedance.locallife.pdp.view.OldGoodsHeaderView oldGoodsHeaderView = (com.bytedance.locallife.pdp.view.OldGoodsHeaderView) aObjectS179S0100000_42.l0;
        oldGoodsHeaderView.K = ((C1907990zdq) obj).LIZLLL * 1.0f;
        oldGoodsHeaderView.LJJJJLL();
    }

    public static final void onChanged$64(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C207574164j c207574164j = (C207574164j) aObjectS179S0100000_42.l0;
        TripPoiHeadWidget tripPoiHeadWidget = c207574164j.A;
        if (tripPoiHeadWidget != null) {
            tripPoiHeadWidget.LIZLLL();
        }
        PoiContentPlayerView poiContentPlayerView = c207574164j.G;
        if (poiContentPlayerView != null) {
            poiContentPlayerView.LIZJ();
        }
    }

    public static final void onChanged$65(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C207574164j c207574164j = (C207574164j) aObjectS179S0100000_42.l0;
        TripPoiHeadWidget tripPoiHeadWidget = c207574164j.A;
        if (tripPoiHeadWidget != null) {
            tripPoiHeadWidget.LJ();
        }
        PoiContentPlayerView poiContentPlayerView = c207574164j.G;
        if (poiContentPlayerView != null) {
            poiContentPlayerView.LIZLLL();
        }
    }

    public static final void onChanged$72(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        if (((Boolean) obj) != null) {
            ((GoodsPublishExtension) aObjectS179S0100000_42.l0).LJII(!r2.booleanValue());
        }
    }

    public static final void onChanged$79(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        Set<String> set = ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).U;
        if (feedPlayBaseParam == null || (id = feedPlayBaseParam.getId()) == null) {
            id = "";
        }
        set.add(id);
        ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).H0.cancel();
    }

    public static final void onChanged$87(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        InterfaceC20638115ia interfaceC20638115ia;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        C20637915iY c20637915iY = ((FamiliarCompUiPullExtend) aObjectS179S0100000_42.l0).o;
        if (c20637915iY != null && cleanModeCommand.LIZ && c20637915iY.LIZJ == 1 && (interfaceC20638115ia = c20637915iY.LIZ) != null) {
            interfaceC20638115ia.LJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$94(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((TabPushBannerUIV3) aObjectS179S0100000_42.l0).getRipsContext().LIZLLL(((TabPushBannerUIV3) aObjectS179S0100000_42.l0).getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$95(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ((TabPushBannerUIV3Style) aObjectS179S0100000_42.l0).getRipsContext().LIZLLL(((TabPushBannerUIV3Style) aObjectS179S0100000_42.l0).getClass());
    }

    public static final void onChanged$100(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        int followerStatus;
        FollowStatus followStatus = (FollowStatus) obj;
        String str = "";
        if (followStatus != null) {
            String secUserId = followStatus.getSecUserId();
            if (secUserId != null) {
                str = secUserId;
            }
            followerStatus = followStatus.getFollowerStatus();
        } else {
            followerStatus = -1;
        }
        if (!TextUtils.isEmpty(str) && followerStatus >= 0) {
            ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJIII(new C16AV(str, followerStatus));
        }
    }

    public static final void onChanged$105(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && (num.intValue() == 1 || num.intValue() == -1)) {
            ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJIJI();
        }
        IEvent iEventLJIJJ = ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJIJJ();
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (iIntValue == -1) {
            iEventLJIJJ.getClass();
        } else {
            iEventLJIJJ.LJ = iIntValue;
        }
        ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJII(num.intValue());
    }

    public static final void onChanged$107(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice size:");
        List<EntranceNoticeInfo> list = ((C16XC) obj).LJFF;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.d("PoiNoticeManager", StringBuilderCache.release(sb));
        C16XM c16xm = (C16XM) aObjectS179S0100000_42.l0;
        if (c16xm != null) {
            c16xm.LIZ();
        }
    }

    public static final void onChanged$117(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        AnchorTransData anchorData;
        AnchorChecker.CheckState checkState = (AnchorChecker.CheckState) obj;
        if (((checkState instanceof AnchorChecker.CheckState.Cancel) || (checkState instanceof AnchorChecker.CheckState.Fail)) && (anchorData = checkState.getAnchorData()) != null && anchorData.getAddFromPoiTaskExtension()) {
            PoiTaskPublishExtension poiTaskPublishExtension = (PoiTaskPublishExtension) aObjectS179S0100000_42.l0;
            poiTaskPublishExtension.a.Yk1(poiTaskPublishExtension.d);
        }
    }

    public static final void onChanged$118(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        if (obj != null) {
            String str = BaseAnchorV2.x;
            if (str != null) {
                int i = C1903680zWt.LIZ;
                C1903680zWt.LIZ(str);
            }
            BaseAnchorV2.x = null;
            BaseAnchorV2 baseAnchorV2 = (BaseAnchorV2) aObjectS179S0100000_42.l0;
            if (baseAnchorV2.a.getVisibility() == 0 && baseAnchorV2.h && baseAnchorV2.d != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                baseAnchorV2.LJJIJIIJI();
            }
        }
    }

    public static final void onChanged$119(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        int followerStatus;
        FollowStatus followStatus = (FollowStatus) obj;
        String str = "";
        if (followStatus != null) {
            String secUserId = followStatus.getSecUserId();
            if (secUserId != null) {
                str = secUserId;
            }
            followerStatus = followStatus.getFollowerStatus();
        } else {
            followerStatus = -1;
        }
        if (!TextUtils.isEmpty(str) && followerStatus >= 0) {
            ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJII(new C16AV(str, followerStatus));
        }
    }

    public static final void onChanged$124(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && (num.intValue() == 1 || num.intValue() == -1)) {
            ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJIJ();
        }
        IEvent iEventLJIJI = ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJIJI();
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (iIntValue == -1) {
            iEventLJIJI.getClass();
        } else {
            iEventLJIJI.LJ = iIntValue;
        }
        ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJIFFI(num.intValue());
    }

    public static final void onChanged$127(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Aweme aweme;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            Object obj2 = c09bc.LIZIZ;
            String secUid = null;
            if (obj2 != null && (aweme = ((C169B) aObjectS179S0100000_42.l0).LJJI().d) != null && (obj2 instanceof User)) {
                String secUid2 = ((User) obj2).getSecUid();
                User author = aweme.getAuthor();
                if (author != null) {
                    secUid = author.getSecUid();
                }
                if (Intrinsics.areEqual(secUid2, secUid)) {
                    ((C169B) aObjectS179S0100000_42.l0).LJJIZ(600L);
                }
            }
        }
    }

    public static final void onChanged$129(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Aweme aweme;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            Object obj2 = c09bc.LIZIZ;
            String secUid = null;
            if (obj2 != null && (aweme = ((GoodsFeedAnchorV2) aObjectS179S0100000_42.l0).LJJI().d) != null && (obj2 instanceof User)) {
                String secUid2 = ((User) obj2).getSecUid();
                User author = aweme.getAuthor();
                if (author != null) {
                    secUid = author.getSecUid();
                }
                if (Intrinsics.areEqual(secUid2, secUid)) {
                    ((GoodsFeedAnchorV2) aObjectS179S0100000_42.l0).LJJJI(600L);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$130(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Aweme aweme;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            Object obj2 = c09bc.LIZIZ;
            String secUid = null;
            if (obj2 != null && (aweme = ((C207714169t) ((C169A) aObjectS179S0100000_42.l0).LJJI()).d) != null && (obj2 instanceof User)) {
                String secUid2 = ((User) obj2).getSecUid();
                User author = aweme.getAuthor();
                if (author != null) {
                    secUid = author.getSecUid();
                }
                if (Intrinsics.areEqual(secUid2, secUid)) {
                    ((C169A) aObjectS179S0100000_42.l0).LJJJJJ(600L);
                }
            }
        }
    }

    public static final void onChanged$133(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        PoiMallFilterDitoView poiMallFilterDitoView = (PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(num);
        poiMallFilterDitoView.D = num.intValue();
        if (num.intValue() == 4 || num.intValue() == 6) {
            ((PoiMallFilterDitoView) aObjectS179S0100000_42.l0).C = num.intValue();
        }
    }

    public static final void onChanged$140(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        BaseShortVideoContext editModel;
        AnchorChecker.CheckState checkState = (AnchorChecker.CheckState) obj;
        if (checkState instanceof AnchorChecker.CheckState.Fail) {
            EditReportModel editReportModel = null;
            IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
            AnchorTransData anchorData = checkState.getAnchorData();
            if (anchorData != null) {
                id = anchorData.getId();
            } else {
                id = null;
            }
            IExtensionEditModelDelegate modelDelegate = ((ExtensionMisc) aObjectS179S0100000_42.l0).getModelDelegate();
            if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null) {
                editReportModel = editModel.getEditReportModel();
            }
            iAVPublishServicePublishService.trackVegaAnchor(true, id, editReportModel, VegaAnchorDeleteReason.PERMISSION);
        }
    }

    public static final void onChanged$142(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        BaseShortVideoContext editModel;
        AnchorChecker.CheckState checkState = (AnchorChecker.CheckState) obj;
        if (checkState instanceof AnchorChecker.CheckState.Fail) {
            EditReportModel editReportModel = null;
            IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
            AnchorTransData anchorData = checkState.getAnchorData();
            if (anchorData != null) {
                id = anchorData.getId();
            } else {
                id = null;
            }
            IExtensionEditModelDelegate modelDelegate = ((ExtensionMisc) aObjectS179S0100000_42.l0).getModelDelegate();
            if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null) {
                editReportModel = editModel.getEditReportModel();
            }
            iAVPublishServicePublishService.trackVegaAnchor(true, id, editReportModel, VegaAnchorDeleteReason.PERMISSION);
        }
    }

    public static final void onChanged$143(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            LocationActivityPublishExtension locationActivityPublishExtension = (LocationActivityPublishExtension) aObjectS179S0100000_42.l0;
            if (bool.booleanValue()) {
                locationActivityPublishExtension.LIZ().setAlpha(1.0f);
                locationActivityPublishExtension.LIZ().setEnabled(true);
            } else {
                locationActivityPublishExtension.LIZ().setAlpha(0.5f);
                locationActivityPublishExtension.LIZ().setEnabled(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$15(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        F f;
        Pair pair = (Pair) obj;
        if (pair != null && (f = pair.first) != 0 && pair.second != 0) {
            ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).mAdapter.notifyItemRangeInserted(((Integer) f).intValue(), ((Integer) pair.second).intValue());
        }
    }

    public static final void onChanged$159(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LinkedHashMap) ((C15PF) aObjectS179S0100000_42.l0).e).clear();
            C20560215Qn c20560215Qn = ((C15PF) aObjectS179S0100000_42.l0).a;
            if (c20560215Qn == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c20560215Qn = null;
            }
            c20560215Qn.d.postValue(new LinkedHashMap());
            ((C15PF) aObjectS179S0100000_42.l0).LLJJL();
        }
    }

    public static final void onChanged$160(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Aweme aweme;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            Object obj2 = c09bc.LIZIZ;
            String secUid = null;
            if (obj2 != null && (aweme = ((AbstractC207701169g) aObjectS179S0100000_42.l0).b.d) != null && (obj2 instanceof User)) {
                String secUid2 = ((User) obj2).getSecUid();
                User author = aweme.getAuthor();
                if (author != null) {
                    secUid = author.getSecUid();
                }
                if (Intrinsics.areEqual(secUid2, secUid)) {
                    ((AbstractC207701169g) aObjectS179S0100000_42.l0).LIZLLL(600L);
                }
            }
        }
    }

    public static final void onChanged$21(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String strString;
        Context context = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getContext();
        Context context2 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getContext();
        if (context2 != null) {
            strString = PluginResourcesKt.string(context2, R.string.__res_0x7f11283d);
        } else {
            strString = null;
        }
        C0OP7.LJIILLIIL(context, strString);
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aObjectS179S0100000_42.l0;
        liveFlashNewFragment.isNeedBlockBack = false;
        Dialog dialog = liveFlashNewFragment.loadingDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).dismiss();
    }

    public static final void onChanged$35(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        CommentAdapter commentAdapter;
        final C20556415Pb c20556415Pb = (C20556415Pb) obj;
        C15SJ c15sj = c20556415Pb.LIZ;
        if (c15sj != null && (commentAdapter = ((CommentListUI) aObjectS179S0100000_42.l0).k) != null) {
            commentAdapter.LLLLLL(c15sj);
        }
        final CommentListUI commentListUI = (CommentListUI) aObjectS179S0100000_42.l0;
        RecyclerView recyclerView = commentListUI.j;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.15Pc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C15PV c15pv = (C15PV) commentListUI.o.getValue();
                    if (c15pv != null) {
                        c15pv.LJJIIZ(false);
                    }
                    if (c20556415Pb.LIZIZ) {
                        commentListUI.LJJLIIIIJ();
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[PHI: r1
      0x0020: PHI (r1v2 java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem>) = 
      (r1v0 java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem>)
      (r1v3 java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem>)
     binds: [B:9:0x001a, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$37(Y.AObjectS179S0100000_42 r15, java.lang.Object r16) {
        /*
            r4 = r16
            X.15Q7 r4 = (X.C15Q7) r4
            r3 = r15
            java.lang.Object r0 = r3.l0
            com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI r0 = (com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI) r0
            r0.p = r4
            r2 = 0
            if (r4 == 0) goto L19
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r0 = r4.LIZLLL
            if (r0 == 0) goto L3d
            boolean r1 = r0.isEmpty()
            r0 = 1
            if (r1 != r0) goto L3d
        L19:
            r1 = 0
            if (r4 == 0) goto L20
        L1c:
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r4 = r4.LIZIZ
            if (r4 != 0) goto L35
        L20:
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r4 = new com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem
            r5 = -1
            r15 = 0
            r7 = -1
            java.lang.String r9 = ""
            r10 = r9
            r11 = -2
            r13 = 1
            r14 = r9
            r4.<init>(r5, r7, r9, r10, r11, r13, r14, r15)
            r4.setStat(r2)
        L35:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI r0 = (com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI) r0
            r0.LJJLIIIIJ(r1, r4)
            return
        L3d:
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r1 = r4.LIZJ
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$37(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[PHI: r1
      0x0020: PHI (r1v2 java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem>) = 
      (r1v0 java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem>)
      (r1v3 java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem>)
     binds: [B:9:0x001a, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$41(Y.AObjectS179S0100000_42 r15, java.lang.Object r16) {
        /*
            r4 = r16
            X.15Q7 r4 = (X.C15Q7) r4
            r3 = r15
            java.lang.Object r0 = r3.l0
            com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI r0 = (com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI) r0
            r0.s = r4
            r2 = 0
            if (r4 == 0) goto L19
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r0 = r4.LIZLLL
            if (r0 == 0) goto L3d
            boolean r1 = r0.isEmpty()
            r0 = 1
            if (r1 != r0) goto L3d
        L19:
            r1 = 0
            if (r4 == 0) goto L20
        L1c:
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r4 = r4.LIZIZ
            if (r4 != 0) goto L35
        L20:
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r4 = new com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem
            r5 = -1
            r15 = 0
            r7 = -1
            java.lang.String r9 = ""
            r10 = r9
            r11 = -2
            r13 = 1
            r14 = r9
            r4.<init>(r5, r7, r9, r10, r11, r13, r14, r15)
            r4.setStat(r2)
        L35:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI r0 = (com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI) r0
            r0.LJJLIIIJ(r1, r4)
            return
        L3d:
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r1 = r4.LIZJ
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$41(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }

    public static final void onChanged$45(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        final C15PA c15pa = (C15PA) obj;
        final CommentTitleUI commentTitleUI = (CommentTitleUI) aObjectS179S0100000_42.l0;
        CommentTitleLogic commentTitleLogic = commentTitleUI.b;
        if (commentTitleLogic != null && commentTitleLogic.LJII(c15pa)) {
            LinearLayout linearLayout = commentTitleUI.l;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = commentTitleUI.l;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new View.OnClickListener() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI$updateSkuEntrance$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, CommentTitleUI$updateSkuEntrance$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI$updateSkuEntrance$1 r14, android.view.View r15) {
                        /*
                            Method dump skipped, instructions count: 293
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI$updateSkuEntrance$1.LIZ(com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI$updateSkuEntrance$1, android.view.View):void");
                    }
                });
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = commentTitleUI.l;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(8);
    }

    public static final void onChanged$47(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        List<C0DU7> list;
        C15SJ c15sj = (C15SJ) obj;
        ArrayList arrayList = new ArrayList();
        if (c15sj != null && (list = c15sj.LIZ) != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof CommentNodeVO) {
                    arrayList.add(obj2);
                }
            }
        }
        ((CommentGalleryViewer) aObjectS179S0100000_42.l0).updateData(arrayList);
    }

    public static final void onChanged$48(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        List<C0DU7> list;
        C15SJ c15sj = (C15SJ) obj;
        ArrayList arrayList = new ArrayList();
        if (c15sj != null && (list = c15sj.LIZ) != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof CommentNodeVO) {
                    arrayList.add(obj2);
                }
            }
        }
        ((NewCommentGalleryViewer) aObjectS179S0100000_42.l0).updateData(arrayList, c15sj.LJFF);
    }

    public static final void onChanged$54(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15RT c15rt = (C15RT) obj;
        if (c15rt != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = c15rt.LIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            ((CommentGalleryDialog) aObjectS179S0100000_42.l0).updateData(arrayList, c15rt.LIZIZ);
        }
    }

    public static final void onChanged$55(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        List list = (List) obj;
        if (list != null) {
            InFeedProductFragment inFeedProductFragment = (InFeedProductFragment) aObjectS179S0100000_42.l0;
            if (!list.isEmpty()) {
                FrameLayout frameLayout = inFeedProductFragment.f7132m;
                if (frameLayout != null && frameLayout.getVisibility() == 0) {
                    frameLayout.setVisibility(8);
                    InFeedProductRecyclerview inFeedProductRecyclerview = inFeedProductFragment.j;
                    if (inFeedProductRecyclerview != null) {
                        inFeedProductRecyclerview.setVisibility(0);
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                InFeedProductAdapter inFeedProductAdapter = inFeedProductFragment.l;
                if (inFeedProductAdapter != null) {
                    DiffableAdapter.DefaultImpls.submitList(inFeedProductAdapter, arrayList);
                }
            }
        }
    }

    public static final void onChanged$56(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String innerTitle;
        String str = (String) obj;
        if (str != null) {
            InFeedProductFragment inFeedProductFragment = (InFeedProductFragment) aObjectS179S0100000_42.l0;
            InFeedQueryParam inFeedQueryParam = inFeedProductFragment.e;
            String innerTitle2 = null;
            if (inFeedQueryParam != null) {
                innerTitle = inFeedQueryParam.getInnerTitle();
            } else {
                innerTitle = null;
            }
            if (C337620D5h.LIZJ(innerTitle)) {
                TextView textView = inFeedProductFragment.h;
                if (textView != null) {
                    InFeedQueryParam inFeedQueryParam2 = inFeedProductFragment.e;
                    if (inFeedQueryParam2 != null) {
                        innerTitle2 = inFeedQueryParam2.getInnerTitle();
                    }
                    textView.setText(innerTitle2);
                    return;
                }
                return;
            }
            TextView textView2 = inFeedProductFragment.h;
            if (textView2 == null) {
                return;
            }
            textView2.setText(str);
        }
    }

    public static final void onChanged$67(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C165L c165lLIZJ;
        PoiContentPlayerView poiContentPlayerView;
        Integer it = (Integer) obj;
        C207574164j c207574164j = (C207574164j) aObjectS179S0100000_42.l0;
        if (c207574164j.y) {
            PoiSimpleLynxView poiSimpleLynxView = c207574164j.B;
            if (poiSimpleLynxView != null) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                poiSimpleLynxView.LJII(it.intValue());
                return;
            }
            return;
        }
        C977490bR2 model = c207574164j.getModel();
        if (model == null || (c165lLIZJ = model.LIZJ()) == null || !c165lLIZJ.LJIILL() || (poiContentPlayerView = ((C207574164j) aObjectS179S0100000_42.l0).G) == null) {
            return;
        }
        poiContentPlayerView.LIZIZ(it);
    }

    public static final void onChanged$70(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer it = (Integer) obj;
        com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView poiMallFilterDitoView = (com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        poiMallFilterDitoView.C = it.intValue();
        if (it.intValue() == 4 || it.intValue() == 6) {
            ((com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0).B = it.intValue();
        }
    }

    public static final void onChanged$77(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        String id2;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        PoiFTaskDetailPageFragment poiFTaskDetailPageFragment = (PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0;
        String aid = null;
        if (feedPlayBaseParam != null) {
            id = feedPlayBaseParam.getId();
        } else {
            id = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(poiFTaskDetailPageFragment.U, id)) {
            if (feedPlayBaseParam != null) {
                id2 = feedPlayBaseParam.getId();
            } else {
                id2 = null;
            }
            Aweme aweme = ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).f9332X;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (Intrinsics.areEqual(id2, aid)) {
                ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).mW();
            }
        }
    }

    public static final void onChanged$78(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        String id2;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        PoiFTaskDetailPageFragment poiFTaskDetailPageFragment = (PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0;
        String aid = null;
        if (feedPlayBaseParam != null) {
            id = feedPlayBaseParam.getId();
        } else {
            id = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(poiFTaskDetailPageFragment.U, id)) {
            if (feedPlayBaseParam != null) {
                id2 = feedPlayBaseParam.getId();
            } else {
                id2 = null;
            }
            Aweme aweme = ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).f9332X;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (Intrinsics.areEqual(id2, aid)) {
                ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).mW();
            }
        }
    }

    public static final void onChanged$80(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        String aid = null;
        if (feedPlayBaseParam != null) {
            id = feedPlayBaseParam.getId();
        } else {
            id = null;
        }
        Aweme aweme = ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).f9332X;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(id, aid)) {
            ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).H0.cancel();
        }
    }

    public static final void onChanged$81(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        String aid = null;
        if (feedPlayBaseParam != null) {
            id = feedPlayBaseParam.getId();
        } else {
            id = null;
        }
        Aweme aweme = ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).f9332X;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(id, aid)) {
            ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).mW();
        }
    }

    public static final void onChanged$82(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String id;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        String aid = null;
        if (feedPlayBaseParam != null) {
            id = feedPlayBaseParam.getId();
        } else {
            id = null;
        }
        Aweme aweme = ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).f9332X;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(id, aid)) {
            ((PoiFTaskDetailPageFragment) aObjectS179S0100000_42.l0).H0.cancel();
        }
    }

    public static final void onChanged$89(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        DmtStatusView dmtStatusView;
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadingStatus change: ");
        sb.append(num);
        IMLog.LIZIZ("im_share_location", StringBuilderCache.release(sb));
        if (num != null) {
            if (num.intValue() == 1) {
                DmtStatusView dmtStatusView2 = ((LocationDetailActivity) aObjectS179S0100000_42.l0).f;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showLoading();
                    return;
                }
                return;
            }
            if (num.intValue() != 0 || (dmtStatusView = ((LocationDetailActivity) aObjectS179S0100000_42.l0).f) == null) {
                return;
            }
            dmtStatusView.reset();
        }
    }

    public static final void onChanged$97(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20520415Bf c20520415Bf = (C20520415Bf) obj;
        HashMap map = new HashMap();
        map.put("has_pad_devices", Boolean.valueOf(c20520415Bf.LIZ));
        map.put("pad_name", c20520415Bf.LIZIZ);
        ((PublishSubject) aObjectS179S0100000_42.l0).onNext(map);
    }

    public static final void onChanged$98(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        JSONObject jSONObject = (JSONObject) obj;
        PoiBundle poiBundle = ((PoiQuickPageBackgroundView) aObjectS179S0100000_42.l0).x;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, jSONObject.optString("poi_id"))) {
            ((PoiQuickPageBackgroundView) aObjectS179S0100000_42.l0).W = jSONObject;
        }
    }

    public static final void onChanged$99(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        if (obj != null) {
            String str = PoiBaseAnchor.A;
            if (str != null) {
                int i = C1903680zWt.LIZ;
                C1903680zWt.LIZ(str);
            }
            PoiBaseAnchor.A = null;
            PoiBaseAnchor poiBaseAnchor = (PoiBaseAnchor) aObjectS179S0100000_42.l0;
            if (poiBaseAnchor.a.getVisibility() == 0 && poiBaseAnchor.k && poiBaseAnchor.e != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                poiBaseAnchor.LJJIJIIJIL();
            }
        }
    }

    public static final void onChanged$0(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer offset = (Integer) obj;
        Intrinsics.checkNotNullExpressionValue(offset, "offset");
        if (offset.intValue() >= 0 && ((C207575164k) aObjectS179S0100000_42.l0).LJII != offset.intValue()) {
            ((C207575164k) aObjectS179S0100000_42.l0).LJII = offset.intValue();
            PoiContentPlayerView poiContentPlayerView = ((C207575164k) aObjectS179S0100000_42.l0).LJIJJ;
            if (poiContentPlayerView != null) {
                int iIntValue = offset.intValue();
                poiContentPlayerView.u = (iIntValue - ((int) UIUtils.dip2Px(poiContentPlayerView.getContext(), 47.0f))) + ((int) UIUtils.dip2Px(poiContentPlayerView.getContext(), 12.0f));
                C164B c164b = poiContentPlayerView.p;
                if (c164b != null) {
                    c164b.e = iIntValue;
                    Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
                    while (it.hasNext()) {
                        AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                        if (abstractC207579164o != null) {
                            abstractC207579164o.r2(c164b.e);
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$106(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        FragmentActivity activity;
        C1025120cfr c1025120cfr;
        Float f = (Float) obj;
        IEvent iEventLJIJJ = ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJIJJ();
        Intrinsics.checkNotNull(f);
        iEventLJIJJ.LIZJ = f.floatValue();
        ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJIIJ(f.floatValue());
        if (PoiAnchorPreloadAb.LJ(((PoiBaseAnchor) aObjectS179S0100000_42.l0).n, ((PoiBaseAnchor) aObjectS179S0100000_42.l0).LJJIFFI().me())) {
            C20033313Jw c20033313Jw = C20033313Jw.LIZ;
            PoiBaseAnchor poiBaseAnchor = (PoiBaseAnchor) aObjectS179S0100000_42.l0;
            ViewGroup viewGroup = poiBaseAnchor.a;
            VideoItemParams videoItemParams = poiBaseAnchor.c;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                activity = c1025120cfr.getActivity();
            } else {
                activity = null;
            }
            PoiBaseAnchor poiBaseAnchor2 = (PoiBaseAnchor) aObjectS179S0100000_42.l0;
            c20033313Jw.LIZJ(viewGroup, activity, f, poiBaseAnchor2.n, new ALambdaS873S0100000_42(poiBaseAnchor2, 445));
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1689] */
    public static final void onChanged$109(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String aid;
        User author;
        C207715169u c207715169u = (C207715169u) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new aweme render:");
        Aweme aweme = ((PoiAnchor) aObjectS179S0100000_42.l0).n;
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", title:");
        Aweme aweme2 = ((PoiAnchor) aObjectS179S0100000_42.l0).n;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        ALog.d("PoiAnchor", StringBuilderCache.release(sb));
        ?? LJJI = ((PoiAnchor) aObjectS179S0100000_42.l0).LJJI();
        Intrinsics.checkNotNull(c207715169u);
        LJJI.LIZIZ(c207715169u);
        ((PoiAnchor) aObjectS179S0100000_42.l0).LJJIJIIJI();
    }

    public static final void onChanged$116(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        AnchorChecker.CheckState checkState = (AnchorChecker.CheckState) obj;
        if (checkState instanceof AnchorChecker.CheckState.Checking) {
            AnchorTransData anchorData = checkState.getAnchorData();
            if (anchorData != null && anchorData.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() && anchorData.getAddFromPoiExtension()) {
                ((PoiPublishExtension) aObjectS179S0100000_42.l0).n.LIZ();
                C20832116Xc c20832116Xc = ((PoiPublishExtension) aObjectS179S0100000_42.l0).p;
                if (c20832116Xc != null) {
                    c20832116Xc.LIZLLL(true);
                    return;
                }
                return;
            }
            return;
        }
        AnchorTransData anchorData2 = checkState.getAnchorData();
        if (anchorData2 == null || anchorData2.getBusinessType() != AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() || !anchorData2.getAddFromPoiExtension()) {
            return;
        }
        ((PoiPublishExtension) aObjectS179S0100000_42.l0).LJIIZILJ(!(checkState instanceof AnchorChecker.CheckState.Success));
    }

    public static final void onChanged$125(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        FragmentActivity activity;
        C1025120cfr c1025120cfr;
        Float f = (Float) obj;
        IEvent iEventLJIJI = ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJIJI();
        Intrinsics.checkNotNull(f);
        iEventLJIJI.LIZJ = f.floatValue();
        ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJIII(f.floatValue());
        if (PoiAnchorPreloadAb.LJ(((BaseAnchorV2) aObjectS179S0100000_42.l0).k, ((BaseAnchorV2) aObjectS179S0100000_42.l0).LJJI().me())) {
            C20033313Jw c20033313Jw = C20033313Jw.LIZ;
            BaseAnchorV2 baseAnchorV2 = (BaseAnchorV2) aObjectS179S0100000_42.l0;
            ViewGroup viewGroup = baseAnchorV2.a;
            VideoItemParams videoItemParams = baseAnchorV2.c;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                activity = c1025120cfr.getActivity();
            } else {
                activity = null;
            }
            BaseAnchorV2 baseAnchorV22 = (BaseAnchorV2) aObjectS179S0100000_42.l0;
            c20033313Jw.LIZJ(viewGroup, activity, f, baseAnchorV22.k, new ALambdaS873S0100000_42(baseAnchorV22, 459));
        }
    }

    public static final void onChanged$13(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) throws JSONException {
        C20597215bz c20597215bz = (C20597215bz) obj;
        if (c20597215bz != null && c20597215bz.statusCode == 0 && ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).isFromIm()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", c20597215bz.statusCode);
                jSONObject.put("msg", c20597215bz.statusMessage);
                jSONObject.put(MiPushMessage.KEY_CONTENT, ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).toJSONObject(c20597215bz.d));
                jSONObject.put("ext", ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).toJSONObject(c20597215bz.e));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.LiveRoomCouponListFragment$15", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            ISendCoupon iSendCoupon = ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).mCallback;
            if (iSendCoupon != null) {
                iSendCoupon.onSendCouponResult(jSONObject, true);
            }
            ((LiveRoomCouponListFragment) aObjectS179S0100000_42.l0).dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1689] */
    public static final void onChanged$131(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String aid;
        User author;
        C207715169u c207715169u = (C207715169u) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new aweme render:");
        Aweme aweme = ((PoiAnchorV2) aObjectS179S0100000_42.l0).k;
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", title:");
        Aweme aweme2 = ((PoiAnchorV2) aObjectS179S0100000_42.l0).k;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        ALog.d("PoiAnchor", StringBuilderCache.release(sb));
        ?? LJJ = ((PoiAnchorV2) aObjectS179S0100000_42.l0).LJJ();
        Intrinsics.checkNotNull(c207715169u);
        LJJ.LIZIZ(c207715169u);
        ((PoiAnchorV2) aObjectS179S0100000_42.l0).LJJIJ();
    }

    public static final void onChanged$134(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        MutableLiveData<C20576515Wu> mutableLiveData;
        C20576515Wu value;
        Boolean bool = (Boolean) obj;
        int i = 0;
        if (bool.booleanValue()) {
            PoiProgressLayout poiProgressLayout = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).i;
            if (poiProgressLayout != null) {
                poiProgressLayout.setVisibility(8);
            }
            CustomizedUISeekBar customizedUISeekBar = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).h;
            if (customizedUISeekBar != null) {
                customizedUISeekBar.setVisibility(0);
            }
            LifeServiceMultiCommentLynxIndicatorView lifeServiceMultiCommentLynxIndicatorView = (LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0;
            CustomizedUISeekBar customizedUISeekBar2 = lifeServiceMultiCommentLynxIndicatorView.h;
            if (customizedUISeekBar2 != null) {
                C20576615Wv c20576615Wv = lifeServiceMultiCommentLynxIndicatorView.n;
                if (c20576615Wv != null && (mutableLiveData = c20576615Wv.b) != null && (value = mutableLiveData.getValue()) != null) {
                    i = (value.LIZIZ * 10000) / value.LIZ;
                }
                customizedUISeekBar2.setProgress(i);
            }
        } else {
            PoiProgressLayout poiProgressLayout2 = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).i;
            if (poiProgressLayout2 != null) {
                poiProgressLayout2.setVisibility(0);
            }
            CustomizedUISeekBar customizedUISeekBar3 = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).h;
            if (customizedUISeekBar3 != null) {
                customizedUISeekBar3.setVisibility(8);
            }
        }
        if (bool.booleanValue()) {
            str = "stop";
        } else {
            str = "play";
        }
        C16G3 c16g3 = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).v;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        C16GB.LIZIZ("rate_item_play", c16g3, eventMapBuilderNewBuilder);
    }

    public static final void onChanged$138(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() > 0) {
            PoiMapNewBottomLayout poiMapNewBottomLayout = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
            poiMapNewBottomLayout.v = true;
            int i = poiMapNewBottomLayout.l + poiMapNewBottomLayout.f11767m + poiMapNewBottomLayout.n;
            Intrinsics.checkNotNull(num);
            int iIntValue = i + num.intValue();
            PoiMapNewBottomLayout poiMapNewBottomLayout2 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
            int i2 = ((poiMapNewBottomLayout2.h - poiMapNewBottomLayout2.g) - poiMapNewBottomLayout2.d) - (iIntValue + poiMapNewBottomLayout2.o);
            if (i2 < poiMapNewBottomLayout2.r) {
                i2 = 0;
            }
            CustomBottomBehavior<FrameLayout> customBottomBehavior = poiMapNewBottomLayout2.i;
            if (customBottomBehavior != null) {
                customBottomBehavior.LJIILLIIL(i2);
            }
            CustomBottomBehavior<FrameLayout> customBottomBehavior2 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).i;
            if (customBottomBehavior2 != null) {
                customBottomBehavior2.k = i2;
                customBottomBehavior2.d = 1;
                return;
            }
            return;
        }
        PoiMapNewBottomLayout poiMapNewBottomLayout3 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
        if (poiMapNewBottomLayout3.v) {
            return;
        }
        poiMapNewBottomLayout3.LJ();
    }

    public static final void onChanged$154(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        if (!((C207545163g) aObjectS179S0100000_42.l0).LJII && num.intValue() > 0) {
            C207545163g c207545163g = (C207545163g) aObjectS179S0100000_42.l0;
            if (c207545163g.LJIIIZ < 3 && c207545163g.LIZLLL != (-num.intValue())) {
                ((C207545163g) aObjectS179S0100000_42.l0).LIZLLL = -num.intValue();
                ((C207545163g) aObjectS179S0100000_42.l0).LJ = -num.intValue();
                ((C207545163g) aObjectS179S0100000_42.l0).LIZJ = (-num.intValue()) - 20;
                C207545163g c207545163g2 = (C207545163g) aObjectS179S0100000_42.l0;
                c207545163g2.LJI = (c207545163g2.LJ + c207545163g2.LJFF) / 2;
            }
        }
    }

    public static final void onChanged$155(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar3;
        Integer num = (Integer) obj;
        BaseDitoView<?> baseDitoView = ((C207545163g) aObjectS179S0100000_42.l0).LIZ;
        if (((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar3 = (PoiQuickPageNavigationBar) baseDitoView) != null && Intrinsics.areEqual(poiQuickPageNavigationBar3.getPageLayoutStyle(), ProfileManager.VERSION)) || num == null) {
            return;
        }
        if (num.intValue() == 4) {
            BaseDitoView<?> baseDitoView2 = ((C207545163g) aObjectS179S0100000_42.l0).LIZ;
            if (!(baseDitoView2 instanceof PoiQuickPageNavigationBar) || (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView2) == null) {
                return;
            }
            poiQuickPageNavigationBar2.LJJL(0.0f);
            return;
        }
        if (num.intValue() != 6) {
            return;
        }
        BaseDitoView<?> baseDitoView3 = ((C207545163g) aObjectS179S0100000_42.l0).LIZ;
        if (!(baseDitoView3 instanceof PoiQuickPageNavigationBar) || (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView3) == null) {
            return;
        }
        poiQuickPageNavigationBar.LJJL(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$22(Y.AObjectS179S0100000_42 r4, java.lang.Object r5) {
        /*
            X.15YK r5 = (X.C15YK) r5
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment r0 = (com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment) r0
            android.content.Context r3 = r0.getContext()
            if (r3 == 0) goto L27
            java.lang.Object r2 = r4.l0
            com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment r2 = (com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment) r2
            if (r5 == 0) goto L4c
            com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo r0 = r5.getPopupInfo()
            if (r0 == 0) goto L46
            X.15YD r1 = X.C15YD.LIZ
            com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo r0 = r5.getPopupInfo()
            r1.getClass()
            com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog r0 = X.C15YD.LIZ(r3, r0)
            r2.permissionDialog = r0
        L27:
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment r0 = (com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment) r0
            android.app.Dialog r0 = r0.loadingDialog
            if (r0 == 0) goto L32
            r0.dismiss()
        L32:
            java.lang.Object r2 = r4.l0
            com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment r2 = (com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment) r2
            android.content.Context r1 = r2.getContext()
            r0 = 2131830797(0x7f11280d, float:1.9294601E38)
            java.lang.String r1 = X.C15WS.LIZ(r0, r1)
            r0 = 1
            r2.updateButtonStateAndText(r0, r1)
            return
        L46:
            if (r5 == 0) goto L4c
            java.lang.String r0 = r5.statusMessage
            if (r0 != 0) goto L53
        L4c:
            r0 = 2131830844(0x7f11283c, float:1.9294697E38)
            java.lang.String r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r3, r0)
        L53:
            X.C0OP7.LJIILLIIL(r3, r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$22(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }

    public static final void onChanged$23(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20579615Xz c20579615Xz;
        C15YL c15yl = (C15YL) obj;
        if (c15yl != null) {
            if (!c15yl.LJIILLIIL) {
                LiveFlashNewFragment.genBarCode$default((LiveFlashNewFragment) aObjectS179S0100000_42.l0, false, 1, null);
            }
            c15yl.LJIIIIZZ = "";
            c15yl.LJIILLIIL = !c15yl.LJIILLIIL;
            LiveFlashViewModel viewModel = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
            if (viewModel != null && (c20579615Xz = viewModel.x) != null) {
                c20579615Xz.LIZ(c15yl.LIZIZ, c15yl.LJIILLIIL);
            }
            LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aObjectS179S0100000_42.l0, null, 1, null);
            ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).checkInputValidAndUpdate(false, false);
        }
    }

    public static final void onChanged$29(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        C15PU c15pu = (C15PU) obj;
        FloatWindowUI floatWindowUI = (FloatWindowUI) aObjectS179S0100000_42.l0;
        if (c15pu != null && c15pu.LIZIZ) {
            ImageView imageView = floatWindowUI.k;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            ImageView imageView2 = floatWindowUI.k;
            if (imageView2 != null) {
                ExtensionsKt.visible(imageView2);
            }
            C15UM c15um = C15UM.LIZ;
            CommentViewModelV2 commentViewModelV2 = floatWindowUI.f;
            if (commentViewModelV2 != null && commentViewModelV2.LJIIL()) {
                str = "pic";
            } else {
                str = "list";
            }
            Context context = floatWindowUI.e;
            c15um.getClass();
            C15UM.LJIILL(context, str);
        } else {
            ImageView imageView3 = floatWindowUI.k;
            if (imageView3 != null) {
                ExtensionsKt.gone(imageView3);
            }
        }
        FloatWindowUI floatWindowUI2 = (FloatWindowUI) aObjectS179S0100000_42.l0;
        if (c15pu != null && c15pu.LIZ) {
            ImageView imageView4 = floatWindowUI2.k;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f0818e1);
                return;
            }
            return;
        }
        ImageView imageView5 = floatWindowUI2.k;
        if (imageView5 == null) {
            return;
        }
        imageView5.setImageResource(R.drawable.__res_0x7f0818e3);
    }

    public static final void onChanged$30(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15PD c15pd;
        CommentTitleBarViewV2 commentTitleBarViewV2;
        CommentTitleBarViewV2 commentTitleBarViewV22;
        Context context;
        C15PA c15pa = ((C15PB) obj).LIZ;
        if (c15pa != null && (commentTitleBarViewV2 = (c15pd = (C15PD) aObjectS179S0100000_42.l0).j) != null && commentTitleBarViewV2.i && c15pd.LJIIJ(c15pa) && (commentTitleBarViewV22 = ((C15PD) aObjectS179S0100000_42.l0).j) != null) {
            commentTitleBarViewV22.c.setVisibility(0);
            ((ArrayList) commentTitleBarViewV22.j).clear();
            ((ArrayList) commentTitleBarViewV22.j).addAll(c15pa.LIZ);
            ECSPService eCSPService = ECSPService.INSTANCE;
            if (!eCSPService.getBoolean("is_comment_sku_select_guide_shown", false) && (context = commentTitleBarViewV22.getContext()) != null) {
                CommentSkuGuideDialog commentSkuGuideDialog = new CommentSkuGuideDialog(context, commentTitleBarViewV22.b);
                commentTitleBarViewV22.f = commentSkuGuideDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commentSkuGuideDialog);
                eCSPService.setBoolean("is_comment_sku_select_guide_shown", true);
            }
        }
    }

    public static final void onChanged$33(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15Q7 c15q7 = (C15Q7) obj;
        CommentStatUI commentStatUI = (CommentStatUI) aObjectS179S0100000_42.l0;
        if (c15q7 != null) {
            commentStatUI.getClass();
            if (!c15q7.LIZLLL.isEmpty()) {
                commentStatUI.j.LLLLJI(c15q7.LIZLLL, c15q7.LIZ);
                View view = commentStatUI.d;
                if (view != null) {
                    ExtensionsKt.visible(view);
                    return;
                }
                return;
            }
        }
        View view2 = commentStatUI.d;
        if (view2 != null) {
            ExtensionsKt.gone(view2);
        }
        commentStatUI.j.LLLLJI(new ArrayList(), new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L));
    }

    public static final void onChanged$36(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15SJ c15sj = (C15SJ) obj;
        if (c15sj.LJFF.needUpdateTagVisibility()) {
            if (C02YV.LIZ()) {
                C15PZ c15pz = (C15PZ) ((CommentListLogic) aObjectS179S0100000_42.l0).LJI.getValue();
                if (c15pz != null) {
                    c15pz.LJ();
                }
            } else {
                InterfaceC20556315Pa interfaceC20556315Pa = (InterfaceC20556315Pa) ((CommentListLogic) aObjectS179S0100000_42.l0).LJFF.getValue();
                if (interfaceC20556315Pa != null) {
                    interfaceC20556315Pa.LJ();
                }
            }
        }
        ((CommentListLogic) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42(c15sj, 51));
    }

    public static final void onChanged$39(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C15Q7 c15q7 = (C15Q7) obj;
        if (c15q7 != null && !c15q7.LIZJ.isEmpty()) {
            ((SingleRowTagUI) aObjectS179S0100000_42.l0).k.LLLLJI(c15q7.LIZJ, c15q7.LIZIZ);
            return;
        }
        View view = ((SingleRowTagUI) aObjectS179S0100000_42.l0).d;
        if (view != null) {
            view.setVisibility(8);
        }
        ((SingleRowTagUI) aObjectS179S0100000_42.l0).k.LLLLJI(new ArrayList(), new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L));
    }

    public static final void onChanged$44(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        View view = (View) obj;
        CommentTitleUI commentTitleUI = (CommentTitleUI) aObjectS179S0100000_42.l0;
        View view2 = commentTitleUI.d;
        if (view2 != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0p4_res_0x7f0aadec)) != null) {
            commentTitleUI.j = frameLayout;
            if (view == null) {
                frameLayout.setVisibility(8);
                commentTitleUI.LJJLIIIIJ(false);
                return;
            }
            commentTitleUI.LJJLIIIIJ(true);
            commentTitleUI.k = view;
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            FrameLayout frameLayout2 = commentTitleUI.j;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
            }
            FrameLayout frameLayout3 = commentTitleUI.j;
            if (frameLayout3 != null) {
                frameLayout3.addView(view);
            }
            FrameLayout frameLayout4 = commentTitleUI.j;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(0);
            }
            View view3 = commentTitleUI.k;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(0);
        }
    }

    public static final void onChanged$68(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        String str2;
        C165L c165lLIZJ;
        C977490bR2 model = ((C207574164j) aObjectS179S0100000_42.l0).getModel();
        if (model != null && (c165lLIZJ = model.LIZJ()) != null && c165lLIZJ.LJIILL()) {
            return;
        }
        C207574164j c207574164j = (C207574164j) aObjectS179S0100000_42.l0;
        if (c207574164j.V) {
            return;
        }
        c207574164j.V = true;
        PoiPhoto poiPhoto = c207574164j.f4234J;
        kotlin.Pair[] pairArr = new kotlin.Pair[2];
        if (c207574164j.I) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_video", str);
        PoiPhoto poiPhoto2 = ((C207574164j) aObjectS179S0100000_42.l0).f4234J;
        if (poiPhoto2 != null && poiPhoto2.mediaType == 1) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = "pic";
        }
        pairArr[1] = TuplesKt.to("pull_down_type", str2);
        c207574164j.LJJJJLI("pull_down_enlarge_poi_pic", null, null, poiPhoto, 0, 0, MapsKt__MapsKt.mapOf(pairArr));
    }

    public static final void onChanged$76(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        AnchorTransData anchorData;
        Integer source;
        AnchorChecker.CheckState checkState = (AnchorChecker.CheckState) obj;
        if (((checkState instanceof AnchorChecker.CheckState.Cancel) || (checkState instanceof AnchorChecker.CheckState.Fail)) && (anchorData = checkState.getAnchorData()) != null && (source = anchorData.getSource()) != null && source.intValue() == 999) {
            ((StarAtlasPublishExtension) aObjectS179S0100000_42.l0).LIZLLL();
            C16YK c16yk = ((StarAtlasPublishExtension) aObjectS179S0100000_42.l0).a;
            if (c16yk != null) {
                DmtToast dmtToast = c16yk.x;
                if (dmtToast != null) {
                    dmtToast.cancel();
                }
                DmtToast dmtToastMakeNegativeToast = DmtToast.makeNegativeToast(c16yk.getContext(), c16yk.getContext().getString(R.string.__res_0x7f1185af));
                c16yk.x = dmtToastMakeNegativeToast;
                if (dmtToastMakeNegativeToast != null) {
                    dmtToastMakeNegativeToast.show();
                }
            }
        }
    }

    public static final void onChanged$83(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            EnterpriseMarketingToolPublishExtension enterpriseMarketingToolPublishExtension = (EnterpriseMarketingToolPublishExtension) aObjectS179S0100000_42.l0;
            C20836616Yv c20836616Yv = null;
            if (bool.booleanValue()) {
                C20836616Yv c20836616Yv2 = enterpriseMarketingToolPublishExtension.c;
                if (c20836616Yv2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    c20836616Yv2 = null;
                }
                c20836616Yv2.setAlpha(1.0f);
                C20836616Yv c20836616Yv3 = enterpriseMarketingToolPublishExtension.c;
                if (c20836616Yv3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    c20836616Yv3 = null;
                }
                c20836616Yv3.setEnable(true);
                C20836616Yv c20836616Yv4 = enterpriseMarketingToolPublishExtension.c;
                if (c20836616Yv4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                } else {
                    c20836616Yv = c20836616Yv4;
                }
                c20836616Yv.getLeftDrawableView().setEnabled(true);
                return;
            }
            C20836616Yv c20836616Yv5 = enterpriseMarketingToolPublishExtension.c;
            if (c20836616Yv5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20836616Yv5 = null;
            }
            c20836616Yv5.setAlpha(0.5f);
            C20836616Yv c20836616Yv6 = enterpriseMarketingToolPublishExtension.c;
            if (c20836616Yv6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20836616Yv6 = null;
            }
            c20836616Yv6.setEnable(false);
            C20836616Yv c20836616Yv7 = enterpriseMarketingToolPublishExtension.c;
            if (c20836616Yv7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                c20836616Yv = c20836616Yv7;
            }
            c20836616Yv.getLeftDrawableView().setEnabled(false);
        }
    }

    public static final void onChanged$84(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String eRoleKey;
        if (((Boolean) obj).booleanValue()) {
            EnterpriseMarketingToolPublishExtension enterpriseMarketingToolPublishExtension = (EnterpriseMarketingToolPublishExtension) aObjectS179S0100000_42.l0;
            if (!enterpriseMarketingToolPublishExtension.i) {
                enterpriseMarketingToolPublishExtension.i = true;
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "publish_video");
                    EnterpriseUserInfo enterpriseUserInfo = curUser.getEnterpriseUserInfo();
                    if (enterpriseUserInfo != null) {
                        eRoleKey = enterpriseUserInfo.getERoleKey();
                    } else {
                        eRoleKey = null;
                    }
                    eventMapBuilder.appendParam("identity", eRoleKey);
                    eventMapBuilder.appendParam("is_star", !enterpriseMarketingToolPublishExtension.a.LIZ() ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_publish_poi_cell", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishExtension", "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishExtension", "poiLogShowEvent", "()V", "0");
                }
            }
        }
    }

    public static final void onChanged$88(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UnderAgeDialogServiceLogic underAgeDialogServiceLogic = (UnderAgeDialogServiceLogic) aObjectS179S0100000_42.l0;
            C20548015Lv c20548015Lv = underAgeDialogServiceLogic.j;
            Activity activity = (Activity) underAgeDialogServiceLogic.getInjectionAware().get(Activity.class, null);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ((UnderAgeDialogServiceLogic) aObjectS179S0100000_42.l0).getInjectionAware().get(LifecycleOwner.class, null);
            SingleSessionInfo singleSessionInfo = (SingleSessionInfo) ((UnderAgeDialogServiceLogic) aObjectS179S0100000_42.l0).d;
            c20548015Lv.getClass();
            underAgeDialogServiceLogic.e = C20548015Lv.LIZLLL(activity, lifecycleOwner, singleSessionInfo);
            ((UnderAgeDialogServiceLogic) aObjectS179S0100000_42.l0).f = true;
        }
    }

    public static final void onChanged$91(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        PoiViewModel poiViewModelX3 = ((LocationSendActivity) aObjectS179S0100000_42.l0).X3();
        Intrinsics.checkNotNull(num);
        poiViewModelX3.n = num.intValue();
        PoiItem poiItemCl1 = ((LocationSendActivity) aObjectS179S0100000_42.l0).X3().cl1();
        if (poiItemCl1 != null) {
            LocationSendActivity locationSendActivity = (LocationSendActivity) aObjectS179S0100000_42.l0;
            locationSendActivity.r = false;
            if (locationSendActivity.q) {
                IMapStrategy iMapStrategy = locationSendActivity.d;
                if (iMapStrategy != null) {
                    iMapStrategy.moveCameraWithGcj02(poiItemCl1.c, poiItemCl1.d, true);
                }
            } else {
                IMapStrategy iMapStrategy2 = locationSendActivity.d;
                if (iMapStrategy2 != null) {
                    iMapStrategy2.moveCamera(poiItemCl1.c, poiItemCl1.d, true);
                }
            }
            ((LocationSendActivity) aObjectS179S0100000_42.l0).getClass();
            LocationSendActivity.Y3(false);
        }
    }

    public static final void onChanged$114(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        boolean z;
        Boolean bool = (Boolean) obj;
        PoiPublishExtension poiPublishExtension = (PoiPublishExtension) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(bool);
        LinearLayout linearLayout = null;
        if (bool.booleanValue()) {
            C20832116Xc c20832116Xc = poiPublishExtension.p;
            if (c20832116Xc != null) {
                c20832116Xc.setAlpha(1.0f);
            }
            PoiStruct poiStruct = poiPublishExtension.n.LIZ;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) && poiPublishExtension.n.LIZJ == null) {
                z = false;
            } else {
                z = true;
            }
            if (poiPublishExtension.h != null && (!r0.isEmpty()) && poiPublishExtension.LJJI() && poiPublishExtension.o == null && !z) {
                LinearLayout linearLayout2 = poiPublishExtension.q;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPoiContainer");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.setVisibility(0);
            }
            C20832116Xc c20832116Xc2 = poiPublishExtension.p;
            if (c20832116Xc2 != null) {
                c20832116Xc2.setEnable(true);
                return;
            }
            return;
        }
        C20832116Xc c20832116Xc3 = poiPublishExtension.p;
        if (c20832116Xc3 != null) {
            c20832116Xc3.setAlpha(0.5f);
        }
        C20832116Xc c20832116Xc4 = poiPublishExtension.p;
        if (c20832116Xc4 != null) {
            c20832116Xc4.setDrawableRight(R.drawable.__res_0x7f08345e);
        }
        C20832116Xc c20832116Xc5 = poiPublishExtension.p;
        if (c20832116Xc5 != null) {
            c20832116Xc5.LIZ();
        }
        LinearLayout linearLayout3 = poiPublishExtension.q;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiContainer");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(8);
        C20832116Xc c20832116Xc6 = poiPublishExtension.p;
        if (c20832116Xc6 == null) {
            return;
        }
        c20832116Xc6.setEnable(false);
    }

    public static final void onChanged$132(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        int iIntValue;
        int i;
        Integer num = (Integer) obj;
        C1913900znN pageParams = ((PoiMallFilterDitoView) aObjectS179S0100000_42.l0).getPageParams();
        if (pageParams != null && pageParams.LIZ()) {
            return;
        }
        int iIntValue2 = num.intValue();
        PoiMallFilterDitoView poiMallFilterDitoView = (PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
        int i2 = iIntValue2 - poiMallFilterDitoView.w;
        Intrinsics.checkNotNull(num);
        poiMallFilterDitoView.w = num.intValue();
        Integer value = ((PoiMallFilterDitoView) aObjectS179S0100000_42.l0).getDataCenter().LJJJ().getValue();
        if (value == null || (iIntValue = value.intValue()) <= 0) {
            return;
        }
        if (i2 < 0 && num.intValue() < iIntValue) {
            PoiMallFilterDitoView poiMallFilterDitoView2 = (PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
            if (poiMallFilterDitoView2.C == 4) {
                poiMallFilterDitoView2.LJJLIIIJLJLI();
                return;
            }
        }
        if (i2 > 0) {
            int iIntValue3 = num.intValue();
            PoiMallFilterDitoView poiMallFilterDitoView3 = (PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
            if (iIntValue3 > poiMallFilterDitoView3.B && ((i = poiMallFilterDitoView3.D) == 2 || i == 3)) {
                poiMallFilterDitoView3.LJJLIIIJJIZ();
                return;
            }
        } else if (i2 < 0 && num.intValue() < iIntValue) {
            PoiMallFilterDitoView poiMallFilterDitoView4 = (PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
            if (poiMallFilterDitoView4.D == 3) {
                poiMallFilterDitoView4.LJJLIIIJLJLI();
                return;
            }
        }
        int iIntValue4 = num.intValue();
        PoiMallFilterDitoView poiMallFilterDitoView5 = (PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
        if (iIntValue4 >= poiMallFilterDitoView5.B) {
            return;
        }
        poiMallFilterDitoView5.LJJLIIIJLJLI();
    }

    public static final void onChanged$135(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20576515Wu c20576515Wu = (C20576515Wu) obj;
        PoiProgressLayout poiProgressLayout = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).i;
        if (poiProgressLayout != null) {
            poiProgressLayout.LIZLLL((c20576515Wu.LIZIZ * 10000) / c20576515Wu.LIZ);
        }
        TextView textView = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).k;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).LIZJ((c20576515Wu.LIZIZ / 1000) / 60));
            sb.append(':');
            sb.append(((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).LIZJ((c20576515Wu.LIZIZ / 1000) % 60));
            textView.setText(StringBuilderCache.release(sb));
        }
        TextView textView2 = ((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).l;
        if (textView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).LIZJ((c20576515Wu.LIZ / 1000) / 60));
            sb2.append(':');
            sb2.append(((LifeServiceMultiCommentLynxIndicatorView) aObjectS179S0100000_42.l0).LIZJ((c20576515Wu.LIZ / 1000) % 60));
            textView2.setText(StringBuilderCache.release(sb2));
        }
    }

    public static final void onChanged$153(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() >= 0 && ((C207558163t) aObjectS179S0100000_42.l0).LJII != num.intValue()) {
            C207558163t c207558163t = (C207558163t) aObjectS179S0100000_42.l0;
            Intrinsics.checkNotNull(num);
            c207558163t.LJII = num.intValue();
            com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView poiContentPlayerView = ((C207558163t) aObjectS179S0100000_42.l0).LJIJJ;
            if (poiContentPlayerView != null) {
                int iIntValue = num.intValue();
                Context context = poiContentPlayerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDip2Px = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 12.0f);
                Context context2 = poiContentPlayerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                poiContentPlayerView.f11440t = (iIntValue - ((int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context2, 47.0f))) + iDip2Px;
                AnonymousClass1646 anonymousClass1646 = poiContentPlayerView.o;
                if (anonymousClass1646 != null) {
                    anonymousClass1646.e = iIntValue;
                    Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = anonymousClass1646.q.entrySet().iterator();
                    while (it.hasNext()) {
                        C164E c164e = it.next().getValue().get();
                        if (c164e != null) {
                            c164e.r2(anonymousClass1646.e);
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$18(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C20579615Xz c20579615Xz;
        C20579615Xz c20579615Xz2;
        C20579615Xz c20579615Xz3;
        C20579615Xz c20579615Xz4;
        C20581015Yn c20581015Yn = (C20581015Yn) obj;
        if (c20581015Yn instanceof C15YT) {
            ((C15YT) c20581015Yn).LIZIZ = !r5.LIZIZ;
            LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aObjectS179S0100000_42.l0, null, 1, null);
            LiveFlashViewModel viewModel = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
            if (viewModel != null && (c20579615Xz4 = viewModel.x) != null) {
                c20579615Xz4.LIZIZ("more");
                return;
            }
            return;
        }
        if (c20581015Yn instanceof C15YB) {
            if (c20581015Yn instanceof C15YL) {
                LiveFlashViewModel viewModel2 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
                if (viewModel2 != null && (c20579615Xz3 = viewModel2.x) != null) {
                    C15YL c15yl = (C15YL) c20581015Yn;
                    c20579615Xz3.LIZJ(c15yl.LIZIZ, "blank", c15yl.LJIILLIIL);
                }
            } else {
                LiveFlashViewModel viewModel3 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
                if (viewModel3 != null && (c20579615Xz2 = viewModel3.x) != null) {
                    c20579615Xz2.LIZIZ(((C15YR) c20581015Yn).LIZIZ);
                }
            }
            C15YB c15yb = (C15YB) c20581015Yn;
            if (c15yb.LJ) {
                ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).selectCategory();
                return;
            }
            if (c15yb.LJFF) {
                ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).showQuery(c15yb);
                return;
            }
            if (c15yb.LIZLLL) {
                ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).showEdit(c20581015Yn);
                return;
            } else if (c15yb.LJI) {
                ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).showMultiSelect(c15yb);
                return;
            } else {
                ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).showSelect(c15yb);
                return;
            }
        }
        if (!(c20581015Yn instanceof C15YJ)) {
            return;
        }
        LiveFlashViewModel viewModel4 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
        if (viewModel4 != null && (c20579615Xz = viewModel4.x) != null) {
            c20579615Xz.LIZIZ(((C15YR) c20581015Yn).LIZIZ);
        }
        ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).showEdit(c20581015Yn);
    }

    public static final void onChanged$20(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String strAl1;
        Object first;
        C15YZ c15yz;
        String strLJ;
        LiveFlashViewModel viewModel;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        List<C20581015Yn> listLIZ;
        String str;
        C15YZ c15yz2;
        kotlin.Pair pair = (kotlin.Pair) obj;
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aObjectS179S0100000_42.l0;
        Dialog dialog = liveFlashNewFragment.loadingDialog;
        if (dialog != null) {
            liveFlashNewFragment.hideDialog(dialog);
        }
        LiveFlashViewModel viewModel2 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
        if (viewModel2 != null) {
            viewModel2.z = true;
        }
        LiveFlashViewModel viewModel3 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
        if (viewModel3 != null) {
            strAl1 = viewModel3.al1();
        } else {
            strAl1 = null;
        }
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, strAl1) && ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).isShowing()) {
            LiveFlashViewModel viewModel4 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
            if (viewModel4 != null && (mutableLiveDataBl1 = viewModel4.bl1()) != null) {
                LiveFlashNewFragment liveFlashNewFragment2 = (LiveFlashNewFragment) aObjectS179S0100000_42.l0;
                C15YU c15yu = liveFlashNewFragment2.flashHelper;
                if (c15yu != null) {
                    LiveFlashViewModel viewModel5 = liveFlashNewFragment2.getViewModel();
                    if (viewModel5 != null) {
                        str = viewModel5.f6814m;
                    } else {
                        str = null;
                    }
                    if (pair != null) {
                        c15yz2 = (C15YZ) pair.getSecond();
                    } else {
                        c15yz2 = null;
                    }
                    listLIZ = c15yu.LIZ(str, c15yz2, true);
                } else {
                    listLIZ = null;
                }
                mutableLiveDataBl1.setValue(listLIZ);
            }
            ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).checkInputValidAndUpdate(false, false);
        } else {
            LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aObjectS179S0100000_42.l0, null, 1, null);
        }
        if (pair != null && (c15yz = (C15YZ) pair.getSecond()) != null && (strLJ = c15yz.LJ()) != null && strLJ.length() > 0 && (viewModel = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel()) != null) {
            String name = StringsKt__StringsJVMKt.replace$default(strLJ, "*", "?", false, 4, (Object) null);
            Intrinsics.checkNotNullParameter(name, "name");
            viewModel.f6815t = name;
        }
    }

    public static final void onChanged$24(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String strString;
        C20579615Xz c20579615Xz;
        C15YL c15yl;
        C20579615Xz c20579615Xz2;
        C15YL c15yl2;
        C15YL c15yl3;
        String str = (String) obj;
        String str2 = "";
        String str3 = null;
        if (str != null) {
            LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aObjectS179S0100000_42.l0;
            C15YU c15yu = liveFlashNewFragment.flashHelper;
            if (c15yu != null && (c15yl3 = c15yu.LJIIJ) != null) {
                c15yl3.LJIIIIZZ = str;
            }
            LiveFlashNewFragment.updateListView$default(liveFlashNewFragment, null, 1, null);
            LiveFlashViewModel viewModel = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
            if (viewModel != null && (c20579615Xz2 = viewModel.x) != null) {
                C15YU c15yu2 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).flashHelper;
                if (c15yu2 != null && (c15yl2 = c15yu2.LJIIJ) != null) {
                    str3 = c15yl2.LIZIZ;
                }
                final String str4 = c20579615Xz2.LIZ;
                final String str5 = c20579615Xz2.LIZIZ;
                final String str6 = c20579615Xz2.LIZJ;
                ECEventV3 eCEventV3 = new ECEventV3(str4, str5, str6) { // from class: X.15Y5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("livesdk_create_product_buynow_sku_success");
                        Intrinsics.checkNotNullParameter(str6, "productType");
                        LIZLLL("anchor_id", str4);
                        LIZLLL("room_id", str5);
                        LIZLLL("live_product_type", str6);
                    }
                };
                if (str3 != null) {
                    str2 = str3;
                }
                eCEventV3.LIZLLL("attribute_name", str2);
                eCEventV3.LJII();
            }
            ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).checkInputValidAndUpdate(false, false);
            return;
        }
        Context context = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getContext();
        Context context2 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getContext();
        if (context2 != null) {
            strString = PluginResourcesKt.string(context2, R.string.__res_0x7f112826);
        } else {
            strString = null;
        }
        C0OP7.LJIILLIIL(context, strString);
        LiveFlashViewModel viewModel2 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).getViewModel();
        if (viewModel2 == null || (c20579615Xz = viewModel2.x) == null) {
            return;
        }
        C15YU c15yu3 = ((LiveFlashNewFragment) aObjectS179S0100000_42.l0).flashHelper;
        if (c15yu3 != null && (c15yl = c15yu3.LJIIJ) != null) {
            str3 = c15yl.LIZIZ;
        }
        final String str7 = c20579615Xz.LIZ;
        final String str8 = c20579615Xz.LIZIZ;
        final String str9 = c20579615Xz.LIZJ;
        ECEventV3 eCEventV32 = new ECEventV3(str7, str8, str9) { // from class: X.15Y3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("livesdk_create_product_buynow_sku_fail");
                Intrinsics.checkNotNullParameter(str9, "productType");
                LIZLLL("anchor_id", str7);
                LIZLLL("room_id", str8);
                LIZLLL("live_product_type", str9);
            }
        };
        if (str3 != null) {
            str2 = str3;
        }
        eCEventV32.LIZLLL("attribute_name", str2);
        eCEventV32.LJII();
    }

    public static final void onChanged$28(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Context context;
        C15PA c15pa = (C15PA) obj;
        CommentTitleBarView commentTitleBarView = ((CommentFragment) aObjectS179S0100000_42.l0).s;
        CommentTitleBarView commentTitleBarView2 = null;
        if (commentTitleBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
            commentTitleBarView = null;
        }
        if (commentTitleBarView.j) {
            CommentFragment commentFragment = (CommentFragment) aObjectS179S0100000_42.l0;
            Intrinsics.checkNotNull(c15pa);
            commentFragment.getClass();
            Iterator<T> it = c15pa.LIZ.iterator();
            while (it.hasNext()) {
                List<String> specNameList = ((PromotionProductSkuStruct) it.next()).getSpecNameList();
                if (specNameList != null && specNameList.size() > 1) {
                    CommentTitleBarView commentTitleBarView3 = ((CommentFragment) aObjectS179S0100000_42.l0).s;
                    if (commentTitleBarView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
                    } else {
                        commentTitleBarView2 = commentTitleBarView3;
                    }
                    commentTitleBarView2.getClass();
                    commentTitleBarView2.c.setVisibility(0);
                    ((ArrayList) commentTitleBarView2.k).clear();
                    ((ArrayList) commentTitleBarView2.k).addAll(c15pa.LIZ);
                    ECSPService eCSPService = ECSPService.INSTANCE;
                    if (!eCSPService.getBoolean("is_comment_sku_select_guide_shown", false) && (context = commentTitleBarView2.getContext()) != null) {
                        CommentSkuGuideDialog commentSkuGuideDialog = new CommentSkuGuideDialog(context, commentTitleBarView2.b);
                        commentTitleBarView2.g = commentSkuGuideDialog;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commentSkuGuideDialog);
                        eCSPService.setBoolean("is_comment_sku_select_guide_shown", true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void onChanged$69(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        int i;
        Integer num = (Integer) obj;
        C1913900znN pageParams = ((com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0).getPageParams();
        if (pageParams != null && pageParams.LIZ()) {
            return;
        }
        int iIntValue = num.intValue();
        com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView poiMallFilterDitoView = (com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
        int i2 = iIntValue - poiMallFilterDitoView.v;
        poiMallFilterDitoView.v = num.intValue();
        Integer value = ((com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0).getDataCenter().LJJJI().getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue2 = value.intValue();
        if (iIntValue2 <= 0) {
            return;
        }
        if (i2 < 0 && num.intValue() < iIntValue2) {
            com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView poiMallFilterDitoView2 = (com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
            if (poiMallFilterDitoView2.B == 4) {
                poiMallFilterDitoView2.LJJJZ();
                return;
            }
        }
        if (i2 > 0) {
            int iIntValue3 = num.intValue();
            com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView poiMallFilterDitoView3 = (com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
            if (iIntValue3 > poiMallFilterDitoView3.A && ((i = poiMallFilterDitoView3.C) == 2 || i == 3)) {
                poiMallFilterDitoView3.LJJJLZIJ();
                return;
            }
        } else if (i2 < 0 && num.intValue() < iIntValue2) {
            com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView poiMallFilterDitoView4 = (com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
            if (poiMallFilterDitoView4.C == 3) {
                poiMallFilterDitoView4.LJJJZ();
                return;
            }
        }
        int iIntValue4 = num.intValue();
        com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView poiMallFilterDitoView5 = (com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView) aObjectS179S0100000_42.l0;
        if (iIntValue4 >= poiMallFilterDitoView5.A) {
            return;
        }
        poiMallFilterDitoView5.LJJJZ();
    }

    public static final void onChanged$92(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadingStatus change: ");
        sb.append(num);
        IMLog.LIZIZ("im_share_location", StringBuilderCache.release(sb));
        if (num != null) {
            if (num.intValue() == 1) {
                DmtStatusView dmtStatusView = ((LocationSendActivity) aObjectS179S0100000_42.l0).f10651m;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
                RecyclerView recyclerView = ((LocationSendActivity) aObjectS179S0100000_42.l0).k;
                if (recyclerView != null) {
                    C1707880uR5.LIZLLL(recyclerView);
                    return;
                }
                return;
            }
            if (num.intValue() != 4 && num.intValue() != 0) {
                if (num.intValue() == 3) {
                    DmtStatusView dmtStatusView2 = ((LocationSendActivity) aObjectS179S0100000_42.l0).f10651m;
                    if (dmtStatusView2 != null) {
                        dmtStatusView2.showEmpty();
                    }
                    RecyclerView recyclerView2 = ((LocationSendActivity) aObjectS179S0100000_42.l0).k;
                    if (recyclerView2 == null) {
                        return;
                    }
                    C1707880uR5.LIZLLL(recyclerView2);
                    return;
                }
                if (num.intValue() == 6) {
                    DmtStatusView dmtStatusView3 = ((LocationSendActivity) aObjectS179S0100000_42.l0).f10651m;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.showError(false);
                    }
                    RecyclerView recyclerView3 = ((LocationSendActivity) aObjectS179S0100000_42.l0).k;
                    if (recyclerView3 == null) {
                        return;
                    }
                    C1707880uR5.LIZLLL(recyclerView3);
                    return;
                }
                if (num.intValue() != 5) {
                    return;
                }
                DmtStatusView dmtStatusView4 = ((LocationSendActivity) aObjectS179S0100000_42.l0).f10651m;
                if (dmtStatusView4 != null) {
                    dmtStatusView4.reset();
                }
                RecyclerView recyclerView4 = ((LocationSendActivity) aObjectS179S0100000_42.l0).k;
                if (recyclerView4 == null) {
                    return;
                }
                C1707880uR5.LJFF(recyclerView4);
                return;
            }
            DmtStatusView dmtStatusView5 = ((LocationSendActivity) aObjectS179S0100000_42.l0).f10651m;
            if (dmtStatusView5 != null) {
                dmtStatusView5.reset();
            }
            RecyclerView recyclerView5 = ((LocationSendActivity) aObjectS179S0100000_42.l0).k;
            if (recyclerView5 == null) {
                return;
            }
            C1707880uR5.LJFF(recyclerView5);
        }
    }

    public static final void onChanged$93(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadingStatus change: ");
        sb.append(num);
        IMLog.LIZIZ("im_share_location", StringBuilderCache.release(sb));
        if (num != null) {
            if (num.intValue() == 1) {
                DmtStatusView dmtStatusView = ((PoiSearchActivity) aObjectS179S0100000_42.l0).i;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
                RecyclerView recyclerView = ((PoiSearchActivity) aObjectS179S0100000_42.l0).l;
                if (recyclerView != null) {
                    C1707880uR5.LIZLLL(recyclerView);
                    return;
                }
                return;
            }
            if (num.intValue() != 4 && num.intValue() != 0) {
                if (num.intValue() == 3) {
                    DmtStatusView dmtStatusView2 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).i;
                    if (dmtStatusView2 != null) {
                        dmtStatusView2.showEmpty();
                    }
                    RecyclerView recyclerView2 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).l;
                    if (recyclerView2 == null) {
                        return;
                    }
                    C1707880uR5.LIZLLL(recyclerView2);
                    return;
                }
                if (num.intValue() == 6) {
                    DmtStatusView dmtStatusView3 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).i;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.showError(false);
                    }
                    RecyclerView recyclerView3 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).l;
                    if (recyclerView3 == null) {
                        return;
                    }
                    C1707880uR5.LIZLLL(recyclerView3);
                    return;
                }
                if (num.intValue() != 5) {
                    return;
                }
                DmtStatusView dmtStatusView4 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).i;
                if (dmtStatusView4 != null) {
                    dmtStatusView4.reset();
                }
                RecyclerView recyclerView4 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).l;
                if (recyclerView4 == null) {
                    return;
                }
                C1707880uR5.LJFF(recyclerView4);
                return;
            }
            DmtStatusView dmtStatusView5 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).i;
            if (dmtStatusView5 != null) {
                dmtStatusView5.reset();
            }
            RecyclerView recyclerView5 = ((PoiSearchActivity) aObjectS179S0100000_42.l0).l;
            if (recyclerView5 == null) {
                return;
            }
            C1707880uR5.LJFF(recyclerView5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$115(Y.AObjectS179S0100000_42 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$115(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }

    public static final void onChanged$137(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String lynxUrl;
        String rawData;
        List<T> list;
        C0G2R c0g2r;
        C160F mapModel;
        C207485160y c207485160y;
        String poiId;
        String poiLongitude;
        PoiMapParams poiMapParams;
        String poiLatitude;
        PoiMapParams poiMapParams2;
        PoiMapParams poiMapParams3;
        PoiNearbyRecommendStruct poiNearbyRecommendStruct = (PoiNearbyRecommendStruct) obj;
        if (poiNearbyRecommendStruct.getStatusCode() == 10001) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Out of range, code:");
            sb.append(poiNearbyRecommendStruct.getStatusCode());
            sb.append(", msg:");
            sb.append(poiNearbyRecommendStruct.getStatusMsg());
            CrashlyticsWrapper.log(4, "PoiMapNewBottomLayout", StringBuilderCache.release(sb));
            PoiMapNewBottomLayout poiMapNewBottomLayout = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
            if (poiMapNewBottomLayout.getHasHotPoiAweme()) {
                C160F mapModel2 = poiMapNewBottomLayout.getMapModel();
                if (mapModel2 != null && (c0g2r = mapModel2.h) != null && c0g2r.isDataEmpty() && (mapModel = poiMapNewBottomLayout.getMapModel()) != null && (c207485160y = mapModel.i) != null) {
                    Object[] objArr = new Object[4];
                    objArr[0] = 1;
                    C160F mapModel3 = poiMapNewBottomLayout.getMapModel();
                    if (mapModel3 != null && (poiMapParams3 = mapModel3.c) != null) {
                        poiId = poiMapParams3.getPoiId();
                    } else {
                        poiId = null;
                    }
                    objArr[1] = poiId;
                    C160F mapModel4 = poiMapNewBottomLayout.getMapModel();
                    String str = "";
                    if (mapModel4 == null || (poiMapParams2 = mapModel4.c) == null || (poiLongitude = poiMapParams2.getPoiLongitude()) == null) {
                        poiLongitude = "";
                    }
                    objArr[2] = poiLongitude;
                    C160F mapModel5 = poiMapNewBottomLayout.getMapModel();
                    if (mapModel5 != null && (poiMapParams = mapModel5.c) != null && (poiLatitude = poiMapParams.getPoiLatitude()) != null) {
                        str = poiLatitude;
                    }
                    objArr[3] = str;
                    c207485160y.sendRequest(objArr);
                    return;
                }
                return;
            }
            poiMapNewBottomLayout.LJ();
            return;
        }
        if (poiNearbyRecommendStruct.getStatusCode() == 0 && poiNearbyRecommendStruct.getLynxData() != null && (lynxUrl = poiNearbyRecommendStruct.getLynxData().getLynxUrl()) != null && lynxUrl.length() != 0 && (rawData = poiNearbyRecommendStruct.getLynxData().getRawData()) != null && rawData.length() != 0) {
            AnonymousClass1610 anonymousClass1610 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).f;
            if (anonymousClass1610 != null) {
                anonymousClass1610.LLLLZIL();
            }
            AnonymousClass1610 anonymousClass16102 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).f;
            if (anonymousClass16102 != null && (list = anonymousClass16102.mItems) != 0) {
                list.add(new C19911712oi(3, poiNearbyRecommendStruct.getLynxData()));
            }
            AnonymousClass1610 anonymousClass16103 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).f;
            if (anonymousClass16103 == null) {
                return;
            }
            anonymousClass16103.notifyItemRangeChanged(1, 1);
            return;
        }
        ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).LJ();
    }

    public static final void onChanged$141(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        boolean z;
        Integer numValueOf;
        String anchorContent;
        Boolean canModifyAnchor;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        JxReeditAnchorPublishExtension jxReeditAnchorPublishExtension = (JxReeditAnchorPublishExtension) aObjectS179S0100000_42.l0;
        int iIntValue = 0;
        if (anchorTransData != null && anchorTransData.getBusinessType() == AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
            z = true;
        } else {
            z = false;
        }
        C08LD c08ldLIZIZ = jxReeditAnchorPublishExtension.LIZIZ();
        if (z) {
            c08ldLIZIZ.d.setVisibility(8);
            c08ldLIZIZ.e.setVisibility(0);
        } else {
            c08ldLIZIZ.d.setVisibility(0);
            c08ldLIZIZ.e.setVisibility(8);
        }
        ((JxReeditAnchorPublishExtension) aObjectS179S0100000_42.l0).LIZLLL();
        JxReeditAnchorPublishExtension jxReeditAnchorPublishExtension2 = (JxReeditAnchorPublishExtension) aObjectS179S0100000_42.l0;
        CommerceModel commerceModelLIZ = jxReeditAnchorPublishExtension2.LIZ();
        Anchor anchor = commerceModelLIZ.getAnchor();
        if (anchor == null) {
            anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        }
        if (anchorTransData != null) {
            anchor.setType(anchorTransData.getBusinessType());
            anchor.setContent(anchorTransData.getAnchorContent());
            anchor.setTitle(anchorTransData.getTitle());
            anchor.setTag(anchorTransData.getAnchorTag());
            anchor.setId(anchorTransData.getId());
            anchor.setIcon(anchorTransData.getAnchorIcon());
            Integer source = anchorTransData.getSource();
            if (source != null) {
                iIntValue = source.intValue();
            }
            anchor.setSource(iIntValue);
            Map<String, String> publishParams = anchorTransData.getPublishParams();
            if (publishParams != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(publishParams);
                anchor.getPublishParams().clear();
                anchor.getPublishParams().putAll(linkedHashMap);
            }
            Map<String, String> finishEventParams = anchorTransData.getFinishEventParams();
            if (finishEventParams != null) {
                anchor.getLifePublishFinishParams().clear();
                anchor.getLifePublishFinishParams().putAll(finishEventParams);
            }
            anchor.setSilentAdd(anchorTransData.isSilentAdd());
            anchor.setFrom(anchorTransData.getFrom());
        } else {
            anchor.setType(AnchorBusinessType.NO_TYPE.getTYPE());
            anchor.setId("");
            anchor.setIcon(null);
            anchor.setContent("");
            anchor.setSource(0);
            anchor.setTitle("");
            anchor.setTag("");
            anchor.setSilentAdd(null);
            anchor.setFrom(null);
            commerceModelLIZ.setSeedId("");
            commerceModelLIZ.setSeedName("");
        }
        if (PublishModifyAnchorSettings.INSTANCE.enable()) {
            if (anchorTransData != null) {
                canModifyAnchor = anchorTransData.getCanModifyAnchor();
            } else {
                canModifyAnchor = null;
            }
            anchor.setCanModifyAnchor(canModifyAnchor);
        }
        commerceModelLIZ.setAnchor(anchor);
        jxReeditAnchorPublishExtension2.c = commerceModelLIZ;
        C16YZ publishExtensionDataContainer = jxReeditAnchorPublishExtension2.getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            CommerceModel commerceModel = jxReeditAnchorPublishExtension2.c;
            if (commerceModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                commerceModel = null;
            }
            publishExtensionDataContainer.setCommerceModel(commerceModel);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublishData, extensionMisc.publishExtensionDataContainer is ");
        sb.append(jxReeditAnchorPublishExtension2.getExtensionMisc().getPublishExtensionDataContainer());
        sb.append("type=");
        if (anchorTransData != null) {
            numValueOf = Integer.valueOf(anchorTransData.getBusinessType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", content=");
        if (anchorTransData != null) {
            anchorContent = anchorTransData.getAnchorContent();
        } else {
            anchorContent = null;
        }
        sb.append(anchorContent);
        ALog.i("EcomAnchorInfo", StringBuilderCache.release(sb));
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            ((JxReeditAnchorPublishExtension) aObjectS179S0100000_42.l0).refreshAnchorShow();
        }
    }

    public static final void onChanged$152(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        int iIntValue;
        Integer numLJJIIZ;
        View viewLJJJJZI;
        kotlin.Pair pair = (kotlin.Pair) obj;
        if (pair != null) {
            if (((Number) pair.getSecond()).intValue() > 0 && (viewLJJJJZI = ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).LJJJJZI(R.id.uje)) != null) {
                viewLJJJJZI.setBackgroundColor(((Number) pair.getSecond()).intValue());
            }
            int iIntValue2 = ((Number) pair.getFirst()).intValue();
            if (iIntValue2 != 0) {
                if (iIntValue2 != 1) {
                    if (iIntValue2 != 2) {
                        if (iIntValue2 == 3) {
                            ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).R.set(3);
                            DmtStatusView dmtStatusView = (DmtStatusView) ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).LJJJJZI(R.id.uje);
                            if (dmtStatusView != null) {
                                dmtStatusView.showEmpty();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).R.set(2);
                    NewGoodsDetailStatusView newGoodsDetailStatusView = (NewGoodsDetailStatusView) aObjectS179S0100000_42.l0;
                    IPoiLynxKitDelegate iPoiLynxKitDelegate = newGoodsDetailStatusView.f13648O;
                    if (iPoiLynxKitDelegate != null) {
                        IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rawData", newGoodsDetailStatusView.getRawData())), null, 4, null);
                    }
                    DmtStatusView dmtStatusView2 = (DmtStatusView) ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).LJJJJZI(R.id.uje);
                    if (dmtStatusView2 == null) {
                        return;
                    }
                    dmtStatusView2.showError();
                    return;
                }
                ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).Q = System.currentTimeMillis();
                ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).R.set(1);
                ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).getDataCenter().LJJLJLI().removeObserver(aObjectS179S0100000_42);
                if (((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).S.get()) {
                    ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).LJJJLIIL();
                    return;
                }
                TransmitHandler transmitHandler = ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).T;
                String[] strArr = C16PJ.LIZ;
                C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi != null && (numLJJIIZ = c16pi.LJJIIZ()) != null) {
                    iIntValue = numLJJIIZ.intValue();
                } else {
                    iIntValue = 1000;
                }
                transmitHandler.sendEmptyMessageDelayed(123, iIntValue);
                return;
            }
            DmtStatusView dmtStatusView3 = (DmtStatusView) ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).LJJJJZI(R.id.uje);
            if (dmtStatusView3 != null) {
                dmtStatusView3.showLoading();
            }
            HashMap<String, String> mapInvoke = ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).y.invoke();
            if (!C2065607wJ.LIZ(mapInvoke)) {
                return;
            }
            NewGoodsDetailStatusView newGoodsDetailStatusView2 = (NewGoodsDetailStatusView) aObjectS179S0100000_42.l0;
            if (newGoodsDetailStatusView2.f13647J) {
                return;
            }
            C2263108n4 c2263108n4 = newGoodsDetailStatusView2.H;
            if (c2263108n4 != null) {
                c2263108n4.LJFF();
            }
            C2263108n4 c2263108n42 = ((NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).H;
            if (c2263108n42 == null || !c2263108n42.LIZJ()) {
                return;
            }
            HashMap map = new HashMap();
            if (mapInvoke != null && (str = mapInvoke.get("detail_enter_page")) != null) {
                map.put("detail_enter_page", str);
            }
            map.put("enter_method", "project_detail");
            C1002310c54.LIZJ("life_slogan_show", map);
        }
    }

    public static final void onChanged$26(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        ViewTreeObserver viewTreeObserver;
        Integer numValueOf;
        final C15Q7 headVO = (C15Q7) obj;
        CommentFragment commentFragment = (CommentFragment) aObjectS179S0100000_42.l0;
        Intrinsics.checkNotNull(headVO);
        commentFragment.getClass();
        Intrinsics.checkNotNullParameter(headVO, "headVO");
        String productId = null;
        if (!headVO.LIZLLL.isEmpty()) {
            commentFragment.uV(headVO);
            CommentStatsLayout commentStatsLayout = commentFragment.n;
            if (commentStatsLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentStatusLayout");
                commentStatsLayout = null;
            }
            commentStatsLayout.setOnItemClickListener(new ALambdaS618S0200000_42(commentFragment, headVO, 1));
            final CommentStatsLayout commentStatsLayout2 = commentFragment.n;
            if (commentStatsLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentStatusLayout");
                commentStatsLayout2 = null;
            }
            CommentViewModel commentViewModel = commentFragment.u;
            Function0<Unit> function0 = commentFragment.K;
            commentStatsLayout2.getClass();
            commentStatsLayout2.d = commentViewModel;
            commentStatsLayout2.g = function0;
            VisibilityEventScrollView visibilityEventScrollView = commentStatsLayout2.e;
            if (visibilityEventScrollView != null) {
                visibilityEventScrollView.a = commentViewModel;
                visibilityEventScrollView.b = headVO;
            }
            if (headVO.LIZLLL.isEmpty()) {
                ViewGroup viewGroup = commentStatsLayout2.b;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            } else if (!headVO.LIZLLL.isEmpty()) {
                ViewGroup viewGroup2 = commentStatsLayout2.b;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ((ArrayList) commentStatsLayout2.a).clear();
                ViewGroup viewGroup3 = commentStatsLayout2.b;
                if (viewGroup3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                }
                int i = 0;
                for (Object obj2 : headVO.LIZLLL) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StatTagItem statTagItem = (StatTagItem) obj2;
                    Context context = commentStatsLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    StatTagItem statTagItem2 = headVO.LIZIZ;
                    TextView textView = new TextView(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(-2, -2));
                    int iLIZ = C326420Ck9.LIZ(6.0d);
                    int iLIZ2 = C326420Ck9.LIZ(9.0d);
                    if (i == 0) {
                        textView.setPadding(0, iLIZ, iLIZ2, iLIZ);
                    } else {
                        textView.setPadding(iLIZ2, iLIZ, iLIZ2, iLIZ);
                    }
                    commentStatsLayout2.LIZ(textView, statTagItem, false);
                    textView.setGravity(17);
                    if (statTagItem.getId() == statTagItem2.getId() && statTagItem2.isStat()) {
                        commentStatsLayout2.LIZ(textView, statTagItem, true);
                    } else {
                        commentStatsLayout2.LIZ(textView, statTagItem, false);
                    }
                    ViewGroup viewGroup4 = commentStatsLayout2.b;
                    if (viewGroup4 != null) {
                        viewGroup4.addView(textView);
                    }
                    ((ArrayList) commentStatsLayout2.a).add(textView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0201000_2(i, commentStatsLayout2, statTagItem, 4));
                    i = i2;
                }
            } else if (((ArrayList) commentStatsLayout2.a).size() == headVO.LIZLLL.size()) {
                Iterator it = ((ArrayList) commentStatsLayout2.a).iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    TextView textView2 = (TextView) next;
                    StatTagItem statTagItem3 = headVO.LIZLLL.get(i3);
                    StatTagItem statTagItem4 = headVO.LIZIZ;
                    if (statTagItem3.getId() == statTagItem4.getId() && statTagItem4.isStat()) {
                        commentStatsLayout2.LIZ(textView2, statTagItem3, true);
                    } else {
                        commentStatsLayout2.LIZ(textView2, statTagItem3, false);
                    }
                    i3 = i4;
                }
            }
            ImageView imageView = commentStatsLayout2.c;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (commentStatsLayout2.h) {
                commentStatsLayout2.h = false;
                C15UM c15um = C15UM.LIZ;
                CommentViewModel commentViewModel2 = commentStatsLayout2.d;
                if (commentViewModel2 != null) {
                    numValueOf = Integer.valueOf(commentViewModel2.s);
                } else {
                    numValueOf = null;
                }
                Context context2 = commentStatsLayout2.getContext();
                c15um.getClass();
                C15UM.LIZLLL(context2, numValueOf, "show_comment_sort", false);
            }
            VisibilityEventScrollView visibilityEventScrollView2 = commentStatsLayout2.e;
            if (visibilityEventScrollView2 != null && (viewTreeObserver = visibilityEventScrollView2.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.15P2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewTreeObserver viewTreeObserver2;
                        List<View> children;
                        View view;
                        List<View> children2;
                        TextView textView3;
                        CommentViewModel commentViewModel3;
                        Set<String> set;
                        String tagName;
                        Set<String> set2;
                        VisibilityEventScrollView visibilityEventScrollView3 = commentStatsLayout2.e;
                        if (visibilityEventScrollView3 != null && (children = ViewKt.getChildren(visibilityEventScrollView3)) != null && (view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) children)) != null && (children2 = ViewKt.getChildren(view)) != null) {
                            CommentStatsLayout commentStatsLayout3 = commentStatsLayout2;
                            C15Q7 c15q7 = headVO;
                            int i5 = 0;
                            for (Object obj3 : children2) {
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                View view2 = (View) obj3;
                                Long lValueOf = null;
                                if ((view2 instanceof TextView) && (textView3 = (TextView) view2) != null && textView3.getLocalVisibleRect(new Rect()) && (commentViewModel3 = commentStatsLayout3.d) != null && (set = commentViewModel3.r) != null && !set.contains(textView3.getText().toString())) {
                                    CommentViewModel commentViewModel4 = commentStatsLayout3.d;
                                    if (commentViewModel4 != null && (set2 = commentViewModel4.r) != null) {
                                        set2.add(textView3.getText().toString());
                                    }
                                    C15UM c15um2 = C15UM.LIZ;
                                    StatTagItem statTagItem5 = (StatTagItem) CollectionsKt___CollectionsKt.getOrNull(c15q7.LIZLLL, i5);
                                    if (statTagItem5 != null) {
                                        tagName = statTagItem5.getTagName();
                                    } else {
                                        tagName = null;
                                    }
                                    StatTagItem statTagItem6 = (StatTagItem) CollectionsKt___CollectionsKt.getOrNull(c15q7.LIZLLL, i5);
                                    if (statTagItem6 != null) {
                                        lValueOf = Long.valueOf(statTagItem6.getCount());
                                    }
                                    Integer numValueOf2 = Integer.valueOf(i6);
                                    Context context3 = commentStatsLayout3.getContext();
                                    c15um2.getClass();
                                    C15UM.LJ("show_comment_tab", tagName, lValueOf, numValueOf2, context3, null);
                                }
                                i5 = i6;
                            }
                        }
                        VisibilityEventScrollView visibilityEventScrollView4 = commentStatsLayout2.e;
                        if (visibilityEventScrollView4 != null && (viewTreeObserver2 = visibilityEventScrollView4.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    }
                });
            }
            CommentStatsLayout commentStatsLayout3 = commentFragment.n;
            if (commentStatsLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentStatusLayout");
                commentStatsLayout3 = null;
            }
            commentStatsLayout3.setVisibility(0);
        } else {
            CommentStatsLayout commentStatsLayout4 = commentFragment.n;
            if (commentStatsLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentStatusLayout");
                commentStatsLayout4 = null;
            }
            commentStatsLayout4.setVisibility(8);
        }
        ((CommentFragment) aObjectS179S0100000_42.l0).zV(headVO);
        if (!headVO.LIZLLL.isEmpty()) {
            ((CommentFragment) aObjectS179S0100000_42.l0).uV(headVO);
            CommentFragment commentFragment2 = (CommentFragment) aObjectS179S0100000_42.l0;
            if (!commentFragment2.z) {
                C15UM c15um2 = C15UM.LIZ;
                CommentParams commentParams = commentFragment2.u.b;
                if (commentParams != null) {
                    productId = commentParams.getProductId();
                }
                boolean z = headVO.LJFF;
                Context context3 = ((CommentFragment) aObjectS179S0100000_42.l0).getContext();
                c15um2.getClass();
                C15UM.LJI(context3, z, 0, 0, productId);
                ((CommentFragment) aObjectS179S0100000_42.l0).z = true;
            }
        }
    }

    public static final void onChanged$60(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        C1876207Gj c1876207Gj;
        int iIntValue;
        Integer numLJJIIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        kotlin.Pair pair = (kotlin.Pair) obj;
        if (pair != null) {
            if (((Number) pair.getSecond()).intValue() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0, R.id.uje)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(((Number) pair.getSecond()).intValue());
            }
            int iIntValue2 = ((Number) pair.getFirst()).intValue();
            if (iIntValue2 != 0) {
                if (iIntValue2 != 1) {
                    if (iIntValue2 != 2) {
                        if (iIntValue2 == 3) {
                            ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).Q.set(3);
                            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0, R.id.uje);
                            if (dmtStatusView != null) {
                                dmtStatusView.showEmpty();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).Q.set(2);
                    com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView newGoodsDetailStatusView = (com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0;
                    com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegate = newGoodsDetailStatusView.N;
                    if (iPoiLynxKitDelegate != null) {
                        IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rawData", newGoodsDetailStatusView.getRawData())), null, 4, null);
                    }
                    DmtStatusView dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0, R.id.uje);
                    if (dmtStatusView2 == null) {
                        return;
                    }
                    dmtStatusView2.showError();
                    return;
                }
                ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).P = System.currentTimeMillis();
                ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).Q.set(1);
                ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).getDataCenter().LJJLL().removeObserver(aObjectS179S0100000_42);
                if (((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).R.get()) {
                    ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).LJJJJIZL();
                    return;
                }
                TransmitHandler transmitHandler = ((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).S;
                HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
                HostServiceUtilsKt.LJIIZILJ().LIZLLL();
                C16PI c16pi = C16PK.LIZ;
                if (c16pi != null && (numLJJIIZ = c16pi.LJJIIZ()) != null) {
                    iIntValue = numLJJIIZ.intValue();
                } else {
                    iIntValue = 1000;
                }
                transmitHandler.sendEmptyMessageDelayed(123, iIntValue);
                return;
            }
            DmtStatusView dmtStatusView3 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0, R.id.uje);
            if (dmtStatusView3 != null) {
                dmtStatusView3.showLoading();
            }
            if (!C2065507wI.LIZ(((com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0).y.invoke())) {
                return;
            }
            com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView newGoodsDetailStatusView2 = (com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView) aObjectS179S0100000_42.l0;
            if (newGoodsDetailStatusView2.I || (c1876207Gj = newGoodsDetailStatusView2.G) == null || c1876207Gj.a.getVisibility() != 0) {
                return;
            }
            c1876207Gj.a.startAnimate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$66(Y.AObjectS179S0100000_42 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$66(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }

    public static final void onChanged$74(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        if (anchorTransData != null) {
            C20835516Yk c20835516Yk = (C20835516Yk) aObjectS179S0100000_42.l0;
            int businessType = anchorTransData.getBusinessType();
            AnchorBusinessType anchorBusinessType = AnchorBusinessType.ORDER_SHOW_ANCHOR;
            C20835616Yl c20835616Yl = null;
            String content = null;
            if (businessType == anchorBusinessType.getTYPE()) {
                C20835616Yl c20835616Yl2 = c20835516Yk.a;
                if (c20835616Yl2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c20835616Yl2 = null;
                }
                int iIntValue = 0;
                c20835616Yl2.setVisibility(0);
                C20835616Yl c20835616Yl3 = c20835516Yk.a;
                if (c20835616Yl3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c20835616Yl3 = null;
                }
                c20835616Yl3.LJI(anchorTransData);
                CommerceModel commerceModelLIZ = c20835516Yk.LIZ();
                Anchor anchor = commerceModelLIZ.getAnchor();
                if (anchor == null) {
                    anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
                }
                commerceModelLIZ.setAnchor(anchor);
                Anchor anchor2 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor2);
                anchor2.setType(anchorTransData.getBusinessType());
                Anchor anchor3 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor3);
                anchor3.setContent(anchorTransData.getAnchorContent());
                Anchor anchor4 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor4);
                anchor4.setTitle(anchorTransData.getTitle());
                Anchor anchor5 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor5);
                anchor5.setTag(anchorTransData.getAnchorTag());
                Anchor anchor6 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor6);
                anchor6.setId(anchorTransData.getId());
                Anchor anchor7 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor7);
                anchor7.setIcon(anchorTransData.getAnchorIcon());
                Anchor anchor8 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor8);
                Integer source = anchorTransData.getSource();
                if (source != null) {
                    iIntValue = source.intValue();
                }
                anchor8.setSource(iIntValue);
                Anchor anchor9 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor9);
                anchor9.setSilentAdd(anchorTransData.isSilentAdd());
                Anchor anchor10 = commerceModelLIZ.getAnchor();
                Intrinsics.checkNotNull(anchor10);
                anchor10.setFrom(anchorTransData.getFrom());
                c20835516Yk.c = commerceModelLIZ;
                C16YZ publishExtensionDataContainer = c20835516Yk.getExtensionMisc().getPublishExtensionDataContainer();
                if (publishExtensionDataContainer != null) {
                    CommerceModel commerceModel = c20835516Yk.c;
                    if (commerceModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishData");
                        commerceModel = null;
                    }
                    publishExtensionDataContainer.setCommerceModel(commerceModel);
                }
                Anchor anchor11 = c20835516Yk.LIZ().getAnchor();
                if (anchor11 != null) {
                    content = anchor11.getContent();
                }
                AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c20835516Yk, StringUtilKt.isNotNullOrEmpty(content), Integer.valueOf(anchorBusinessType.getTYPE()), null, 4, null);
                return;
            }
            C20835616Yl c20835616Yl4 = c20835516Yk.a;
            if (c20835616Yl4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c20835616Yl = c20835616Yl4;
            }
            c20835616Yl.setVisibility(8);
        }
    }

    public static final void onChanged$86(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        String str;
        boolean zIsCollected;
        Aweme aweme;
        PoiStruct poiStruct;
        boolean z;
        Aweme aweme2;
        PoiStruct poiStruct2;
        Boolean bool = (Boolean) obj;
        VideoItemParams videoItemParams = ((C16L8) aObjectS179S0100000_42.l0).videoItemParams;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (poiStruct2 = aweme2.getPoiStruct()) != null) {
            str = poiStruct2.poiId;
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageSelectCompleteObserver, ");
        sb.append(str);
        sb.append(", selected:");
        sb.append(bool);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        int i = 0;
        if (!bool.booleanValue()) {
            C16L8 c16l8 = (C16L8) aObjectS179S0100000_42.l0;
            if (c16l8.f != c16l8.T() && ((C16L8) aObjectS179S0100000_42.l0).f) {
                z = true;
            } else {
                z = false;
            }
            C16LC c16lc = ((C16L8) aObjectS179S0100000_42.l0).e;
            c16lc.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("markCollectButtonOpState,hasOp:");
            sb2.append(z);
            sb2.append(", ruleEnable:");
            sb2.append(c16lc.LIZ);
            ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb2));
            if (c16lc.LIZ && str != null) {
                HashSet<String> hashSet = C16LC.LJ;
                if (!hashSet.contains(str)) {
                    hashSet.add(str);
                    C16LB c16lb = C16LC.LIZJ;
                    c16lb.getClass();
                    if (c16lb.LIZ()) {
                        if (!z) {
                            i = c16lb.LIZIZ + 1;
                        }
                        c16lb.LIZIZ = i;
                        ALog.d("RecommendFeedCollectActionPresenter", "update poiId:" + str + ", hasOp:" + z + ", value:" + c16lb.LIZIZ + ", max:" + c16lb.LIZLLL);
                        if (c16lb.LIZIZ > c16lb.LIZLLL) {
                            c16lb.LIZJ = System.currentTimeMillis() + (c16lb.LJ * 86400000);
                            ((Keva) c16lb.LIZ.getValue()).storeLong("key_collect_hide_expired_time", c16lb.LIZJ);
                            ((Keva) c16lb.LIZ.getValue()).erase("key_collect_no_op_count");
                            return;
                        }
                        ((Keva) c16lb.LIZ.getValue()).storeInt("key_collect_no_op_count", c16lb.LIZIZ);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C16L8 c16l82 = (C16L8) aObjectS179S0100000_42.l0;
        VideoItemParams videoItemParams2 = c16l82.videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != null) {
            zIsCollected = poiStruct.isCollected();
        } else {
            zIsCollected = false;
        }
        c16l82.f = zIsCollected;
        C16L8 c16l83 = (C16L8) aObjectS179S0100000_42.l0;
        C207465160e c207465160e = c16l83.b;
        if (c207465160e != null) {
            c207465160e.LIZJ(c16l83.f, false);
        }
        C20742915zU c20742915zU = ((C16L8) aObjectS179S0100000_42.l0).d;
        c20742915zU.getClass();
        Map<String, String> mapBuilder = c20742915zU.LIZIZ().builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_favourite_poi_button", mapBuilder);
        C16LC c16lc2 = ((C16L8) aObjectS179S0100000_42.l0).e;
        c16lc2.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("markCollectButtonShow, ruleEnable:");
        sb3.append(c16lc2.LIZ);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb3));
        if (!c16lc2.LIZ || str == null) {
            return;
        }
        HashSet<String> hashSet2 = C16LC.LIZLLL;
        if (hashSet2.contains(str)) {
            return;
        }
        hashSet2.add(str);
        C16LA c16la = C16LC.LIZIZ;
        c16la.getClass();
        boolean zLIZ = C16LA.LIZ(c16la.LIZIZ, System.currentTimeMillis());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("update frequency poiId:");
        sb4.append(str);
        sb4.append(", value:");
        sb4.append(c16la.LIZJ);
        sb4.append(", isNewDay:");
        sb4.append(zLIZ);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb4));
        if (zLIZ) {
            c16la.LIZIZ();
        }
        c16la.LIZJ++;
        ((Keva) c16la.LIZ.getValue()).storeInt("key_collect_button_show_count", c16la.LIZJ);
    }

    public static final void onChanged$136(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        boolean z;
        C160F mapModel;
        PoiMapParams poiMapParams;
        String poiId;
        PoiMapParams poiMapParams2;
        String saleChannel;
        PoiMapParams poiMapParams3;
        MutableLiveData<PoiDetail> mutableLiveData;
        PoiDetail value;
        PoiExtension poiExtension;
        PoiChainBrand poiChainBrand;
        PoiStruct poiStruct;
        String str;
        String str2;
        String str3;
        String str4;
        PoiBundle poiBundle;
        PoiMapParams poiMapParams4;
        PoiBundle poiBundle2;
        PoiBundle poiBundle3;
        PoiBundle poiBundle4;
        MutableLiveData<PoiDetail> mutableLiveData2;
        PoiDetail value2;
        ViewGroup.LayoutParams layoutParams;
        Integer num = (Integer) obj;
        String str5 = "";
        if (num.intValue() > 0) {
            if (num.intValue() != ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).f11767m) {
                PoiMapNewBottomLayout poiMapNewBottomLayout = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
                Intrinsics.checkNotNull(num);
                poiMapNewBottomLayout.f11767m = num.intValue();
                PoiMapNewBottomLayout poiMapNewBottomLayout2 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
                poiMapNewBottomLayout2.s = poiMapNewBottomLayout2.LIZJ(poiMapNewBottomLayout2.x);
                View viewLIZ = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).LIZ(R.id.kk4);
                if (viewLIZ != null && (layoutParams = viewLIZ.getLayoutParams()) != null) {
                    PoiMapNewBottomLayout poiMapNewBottomLayout3 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
                    layoutParams.height = num.intValue();
                    View viewLIZ2 = poiMapNewBottomLayout3.LIZ(R.id.kk4);
                    if (viewLIZ2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams);
                    }
                }
                ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).LIZLLL();
                PoiMapNewBottomLayout poiMapNewBottomLayout4 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
                C160F mapModel2 = poiMapNewBottomLayout4.getMapModel();
                if (mapModel2 != null && (mutableLiveData = mapModel2.f) != null && (value = mutableLiveData.getValue()) != null && (poiExtension = value.poiExtension) != null && (poiChainBrand = poiExtension.poiChainBrand) != null) {
                    poiMapNewBottomLayout4.LIZ(R.id.ttr).setVisibility(0);
                    String title = poiChainBrand.getTitle();
                    if (title != null && title.length() != 0) {
                        ((TextView) poiMapNewBottomLayout4.LIZ(R.id.tts)).setText(poiChainBrand.getTitle());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiMapNewBottomLayout4.LIZ(R.id.ttr), new ACListenerS18S0200000_4(poiMapNewBottomLayout4, poiChainBrand, 308));
                    C160F mapModel3 = poiMapNewBottomLayout4.getMapModel();
                    String previousPage = null;
                    if (mapModel3 != null && (mutableLiveData2 = mapModel3.f) != null && (value2 = mutableLiveData2.getValue()) != null) {
                        poiStruct = value2.poiStruct;
                    } else {
                        poiStruct = null;
                    }
                    boolean zLIZIZ = C160M.LIZIZ(poiStruct);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
                    C160F mapModel4 = poiMapNewBottomLayout4.getMapModel();
                    if (mapModel4 == null || (poiBundle4 = mapModel4.g) == null || (str = poiBundle4.poiId) == null) {
                        str = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_id", str);
                    C160F mapModel5 = poiMapNewBottomLayout4.getMapModel();
                    if (mapModel5 == null || (poiBundle3 = mapModel5.g) == null || (str2 = poiBundle3.poiBackendTypeCode) == null) {
                        str2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_backend_type", str2);
                    C160F mapModel6 = poiMapNewBottomLayout4.getMapModel();
                    if (mapModel6 != null && (poiBundle2 = mapModel6.g) != null) {
                        str3 = poiBundle2.enterMethod;
                    } else {
                        str3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_enter_method", str3);
                    eventMapBuilderNewBuilder.appendParam("poi_device_samecity", zLIZIZ ? 1 : 0);
                    C160F mapModel7 = poiMapNewBottomLayout4.getMapModel();
                    if (mapModel7 != null && (poiMapParams4 = mapModel7.c) != null) {
                        previousPage = poiMapParams4.getPreviousPage();
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
                    C160F mapModel8 = poiMapNewBottomLayout4.getMapModel();
                    if (mapModel8 == null || (poiBundle = mapModel8.g) == null || (str4 = poiBundle.sessionId) == null) {
                        str4 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_enter_id", str4);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("show_branch_store_list_entrance", mapBuilder);
                }
                ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).LIZIZ();
            } else {
                return;
            }
        }
        C160F mapModel9 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).getMapModel();
        if (mapModel9 != null && (poiMapParams3 = mapModel9.c) != null && poiMapParams3.getPoiMapStyle() == PoiMapConstants$PoiMapStyle.SIMPLE.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PoiMapNewBottomLayout poiMapNewBottomLayout5 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
            if (!poiMapNewBottomLayout5.w && (mapModel = poiMapNewBottomLayout5.getMapModel()) != null && (poiMapParams = mapModel.c) != null && (poiId = poiMapParams.getPoiId()) != null) {
                PoiMapNewBottomLayout poiMapNewBottomLayout6 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
                poiMapNewBottomLayout6.w = true;
                C160F mapModel10 = poiMapNewBottomLayout6.getMapModel();
                if (mapModel10 != null) {
                    C160F mapModel11 = poiMapNewBottomLayout6.getMapModel();
                    if (mapModel11 != null && (poiMapParams2 = mapModel11.c) != null && (saleChannel = poiMapParams2.getSaleChannel()) != null) {
                        str5 = saleChannel;
                    }
                    PoiMapNearbyRecommendModel poiMapNearbyRecommendModel = mapModel10.b;
                    MutableLiveData<PoiNearbyRecommendStruct> mutableLiveData3 = mapModel10.k;
                    poiMapNearbyRecommendModel.getClass();
                    PoiMapNearbyRecommendModel.LIZ(poiId, str5, mutableLiveData3);
                }
            }
            PoiMapNewBottomLayout poiMapNewBottomLayout7 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
            CustomBottomBehavior<FrameLayout> customBottomBehavior = poiMapNewBottomLayout7.i;
            if (customBottomBehavior != null) {
                customBottomBehavior.LJIIZILJ(poiMapNewBottomLayout7.s, false);
            }
            CustomBottomBehavior<FrameLayout> customBottomBehavior2 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).i;
            if (customBottomBehavior2 != null) {
                customBottomBehavior2.LJIILLIIL(0);
            }
            CustomBottomBehavior<FrameLayout> customBottomBehavior3 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).i;
            if (customBottomBehavior3 != null) {
                customBottomBehavior3.k = 0;
                customBottomBehavior3.setState(4);
            }
            PoiMapNewBottomLayout poiMapNewBottomLayout8 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
            Function2<? super Integer, ? super Integer, Unit> function2 = poiMapNewBottomLayout8.c;
            if (function2 != null) {
                Integer numValueOf = Integer.valueOf(poiMapNewBottomLayout8.g + poiMapNewBottomLayout8.d + poiMapNewBottomLayout8.e);
                PoiMapNewBottomLayout poiMapNewBottomLayout9 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
                function2.invoke(numValueOf, Integer.valueOf(poiMapNewBottomLayout9.s + poiMapNewBottomLayout9.e));
                return;
            }
            return;
        }
        PoiMapNewBottomLayout poiMapNewBottomLayout10 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
        poiMapNewBottomLayout10.x = true;
        poiMapNewBottomLayout10.s = poiMapNewBottomLayout10.LIZJ(true);
        ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).LIZ(R.id.ts5).setVisibility(8);
        AnonymousClass1610 anonymousClass1610 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).f;
        if (anonymousClass1610 != null) {
            anonymousClass1610.LLLLZIL();
        }
        PoiMapNewBottomLayout poiMapNewBottomLayout11 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
        CustomBottomBehavior<FrameLayout> customBottomBehavior4 = poiMapNewBottomLayout11.i;
        if (customBottomBehavior4 != null) {
            customBottomBehavior4.d = 3;
        }
        poiMapNewBottomLayout11.LIZIZ();
        PoiMapNewBottomLayout poiMapNewBottomLayout12 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
        CustomBottomBehavior<FrameLayout> customBottomBehavior5 = poiMapNewBottomLayout12.i;
        if (customBottomBehavior5 != null) {
            customBottomBehavior5.LJIIZILJ(poiMapNewBottomLayout12.s, false);
        }
        CustomBottomBehavior<FrameLayout> customBottomBehavior6 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).i;
        if (customBottomBehavior6 != null) {
            customBottomBehavior6.LJIILLIIL(0);
        }
        CustomBottomBehavior<FrameLayout> customBottomBehavior7 = ((PoiMapNewBottomLayout) aObjectS179S0100000_42.l0).i;
        if (customBottomBehavior7 != null) {
            customBottomBehavior7.k = 0;
            customBottomBehavior7.setState(4);
        }
        PoiMapNewBottomLayout poiMapNewBottomLayout13 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
        Function2<? super Integer, ? super Integer, Unit> function22 = poiMapNewBottomLayout13.c;
        if (function22 == null) {
            return;
        }
        Integer numValueOf2 = Integer.valueOf(poiMapNewBottomLayout13.g + poiMapNewBottomLayout13.d + poiMapNewBottomLayout13.e);
        PoiMapNewBottomLayout poiMapNewBottomLayout14 = (PoiMapNewBottomLayout) aObjectS179S0100000_42.l0;
        function22.invoke(numValueOf2, Integer.valueOf(poiMapNewBottomLayout14.s + poiMapNewBottomLayout14.e));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$27(Y.AObjectS179S0100000_42 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$27(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }

    public static final void onChanged$34(AObjectS179S0100000_42 aObjectS179S0100000_42, Object obj) {
        boolean z;
        boolean z2;
        String strLJJJJIZL;
        Map linkedHashMap;
        CommentParams commentParams;
        Map linkedHashMap2;
        C15Q7 c15q7LJIL;
        C15Q7 c15q7LJIL2;
        boolean z3;
        Map linkedHashMap3;
        C15Q7 c15q7LJIL3;
        String strLJJJJIZL2;
        Map<String, String> map;
        C15Q7 c15q7 = (C15Q7) obj;
        ((C20557715Po) aObjectS179S0100000_42.l0).LJ(new ALambdaS926S0100000_42(c15q7, 42));
        C20557715Po c20557715Po = (C20557715Po) aObjectS179S0100000_42.l0;
        c20557715Po.getClass();
        if (c15q7 != null) {
            if (!C20561115Qw.LIZ("comment_keyword_tab_show")) {
                C15UM c15um = C15UM.LIZ;
                Context contextLJFF = c20557715Po.LJFF();
                Map map2 = c15q7.LJII;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                c15um.getClass();
                C15UM.LJIJI(contextLJFF, "comment_keyword_tab_show", map2);
            }
            if ((!c15q7.LIZJ.isEmpty()) || (!c15q7.LIZLLL.isEmpty())) {
                CommentViewModelV2 commentViewModelV2LJI = c20557715Po.LJI();
                if (commentViewModelV2LJI != null && (map = commentViewModelV2LJI.q) != null && (!map.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                Iterator<T> it = c15q7.LIZJ.iterator();
                int i = 0;
                while (true) {
                    CommentParams commentParams2 = null;
                    String str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StatTagItem statTagItem = (StatTagItem) next;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(statTagItem.getName());
                    sb.append(statTagItem.getId());
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("comment_key_word_show");
                    sb2.append(strRelease);
                    if (!C20561115Qw.LIZ(StringBuilderCache.release(sb2))) {
                        C15UM c15um2 = C15UM.LIZ;
                        Context contextLJFF2 = c20557715Po.LJFF();
                        if (c15q7.LIZIZ.getId() != -1 && statTagItem.getId() == c15q7.LIZIZ.getId()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        CommentViewModelV2 commentViewModelV2LJI2 = c20557715Po.LJI();
                        if (commentViewModelV2LJI2 != null && (strLJJJJIZL2 = commentViewModelV2LJI2.LJJJJIZL()) != null) {
                            str = strLJJJJIZL2;
                        }
                        CommentViewModelV2 commentViewModelV2LJI3 = c20557715Po.LJI();
                        if (commentViewModelV2LJI3 == null || (c15q7LJIL3 = commentViewModelV2LJI3.LJIL()) == null || (linkedHashMap3 = c15q7LJIL3.LJII) == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        c15um2.getClass();
                        C15UM.LJIL(contextLJFF2, statTagItem, i2, z, "comment_card", z3, ProfileManager.VERSION, str, linkedHashMap3);
                        C0D3C c0d3c = C0D3C.LIZ;
                        CommentViewModelV2 commentViewModelV2LJI4 = c20557715Po.LJI();
                        if (commentViewModelV2LJI4 != null) {
                            commentParams2 = commentViewModelV2LJI4.u;
                        }
                        c0d3c.getClass();
                        C0D3C.LIZJ(commentParams2);
                        c20557715Po.LJFF.add(strRelease);
                    }
                    i = i2;
                }
                int i3 = 0;
                for (Object obj2 : c15q7.LIZLLL) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StatTagItem statTagItem2 = (StatTagItem) obj2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(statTagItem2.getName());
                    sb3.append(statTagItem2.getId());
                    String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("comment_key_word_show");
                    sb4.append(strRelease2);
                    if (!C20561115Qw.LIZ(StringBuilderCache.release(sb4))) {
                        C15UM c15um3 = C15UM.LIZ;
                        Context contextLJFF3 = c20557715Po.LJFF();
                        if (c15q7.LIZ.getId() != -1 && statTagItem2.getId() == c15q7.LIZ.getId()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        CommentViewModelV2 commentViewModelV2LJI5 = c20557715Po.LJI();
                        if (commentViewModelV2LJI5 == null || (strLJJJJIZL = commentViewModelV2LJI5.LJJJJIZL()) == null) {
                            strLJJJJIZL = "";
                        }
                        CommentViewModelV2 commentViewModelV2LJI6 = c20557715Po.LJI();
                        if (commentViewModelV2LJI6 == null || (c15q7LJIL2 = commentViewModelV2LJI6.LJIL()) == null || (linkedHashMap = c15q7LJIL2.LJII) == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        c15um3.getClass();
                        C15UM.LJIL(contextLJFF3, statTagItem2, i4, z, "comment_card", z2, "0", strLJJJJIZL, linkedHashMap);
                        C0D3C c0d3c2 = C0D3C.LIZ;
                        CommentViewModelV2 commentViewModelV2LJI7 = c20557715Po.LJI();
                        if (commentViewModelV2LJI7 != null) {
                            commentParams = commentViewModelV2LJI7.u;
                        } else {
                            commentParams = null;
                        }
                        c0d3c2.getClass();
                        C0D3C.LIZJ(commentParams);
                        String tagName = statTagItem2.getTagName();
                        Long lValueOf = Long.valueOf(statTagItem2.getCount());
                        Integer numValueOf = Integer.valueOf(i4);
                        Context contextLJFF4 = c20557715Po.LJFF();
                        CommentViewModelV2 commentViewModelV2LJI8 = c20557715Po.LJI();
                        if (commentViewModelV2LJI8 == null || (c15q7LJIL = commentViewModelV2LJI8.LJIL()) == null || (linkedHashMap2 = c15q7LJIL.LJII) == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        C15UM.LJ("show_comment_tab", tagName, lValueOf, numValueOf, contextLJFF4, linkedHashMap2);
                        c20557715Po.LJFF.add(strRelease2);
                    }
                    i3 = i4;
                }
                CommentViewModelV2 commentViewModelV2LJI9 = c20557715Po.LJI();
                if (commentViewModelV2LJI9 != null) {
                    HashMap<String, Boolean> map3 = commentViewModelV2LJI9.C;
                    C0DMN.LIZ.getClass();
                    map3.put(C0DMN.LIZIZ, Boolean.TRUE);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$111(Y.AObjectS179S0100000_42 r29, java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 1963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS179S0100000_42.onChanged$111(Y.AObjectS179S0100000_42, java.lang.Object):void");
    }
}
