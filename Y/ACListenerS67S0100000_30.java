package Y;

import X.C06XQ;
import X.C079B;
import X.C0AY7;
import X.C0BEL;
import X.C0BK1;
import X.C0BVO;
import X.C0PLY;
import X.C0QF2;
import X.C0QFO;
import X.C0QFP;
import X.C0QIQ;
import X.C0QIS;
import X.C0WW3;
import X.C0XNL;
import X.C12M5;
import X.C1414670moA;
import X.C1416260mqj;
import X.C1417590mss;
import X.C1424200n3X;
import X.C1424860n4b;
import X.C1424990n4o;
import X.C1425000n4p;
import X.C1430440nDb;
import X.C1430450nDc;
import X.C1432250nGW;
import X.C1434470nK6;
import X.C1435400nLb;
import X.C1438660nQr;
import X.C1440830nUM;
import X.C1442240nWd;
import X.C1446170ncy;
import X.C1447570nfE;
import X.C1448100ng5;
import X.C1450030njC;
import X.C1450740nkL;
import X.C1450940nkf;
import X.C1451120nkx;
import X.C1451130nky;
import X.C1454450nqK;
import X.C1454470nqM;
import X.C1454500nqP;
import X.C1456350ntO;
import X.C1456850nuC;
import X.C1457080nuZ;
import X.C1457430nv8;
import X.C1458540nwv;
import X.C1459110nxq;
import X.C1461530o1k;
import X.C1461580o1p;
import X.C1461640o1v;
import X.C1461930o2O;
import X.C1462070o2c;
import X.C1462200o2p;
import X.C1464310o6E;
import X.C1468990oDm;
import X.C1469180oE5;
import X.C1469600oEl;
import X.C1470080oFX;
import X.C1471600oHz;
import X.C1472240oJ1;
import X.C1473060oKL;
import X.C1473370oKq;
import X.C1474120oM3;
import X.C1478810oTc;
import X.C1486800ogV;
import X.C1536570pym;
import X.C1576560r1H;
import X.C1581550r9K;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C1646760sqV;
import X.C1650630swk;
import X.C1686506cG;
import X.C17AI;
import X.C183P;
import X.C1EWD;
import X.C21109917cU;
import X.C21146617iP;
import X.C21164317lG;
import X.C21244117y8;
import X.C2359291HGy;
import X.C268930AZc;
import X.C274780Aj3;
import X.C289910BHu;
import X.C658270Pl8;
import X.C910530Zh2;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1414680moB;
import X.InterfaceC1422810n1I;
import X.InterfaceC1428110n9q;
import X.InterfaceC1428300nA9;
import X.InterfaceC1432320nGd;
import X.InterfaceC1459190nxy;
import X.InterfaceC1469380oEP;
import X.InterfaceC1486810ogW;
import X.InterfaceC1614080rzn;
import X.InterfaceC1616790s4A;
import X.InterfaceC1774330wAG;
import X.InterfaceC639450Ovs;
import X.InterfaceC824070WEg;
import X.InterfaceC918970Zue;
import X.InterfaceC957220auL;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.live.base.model.message.IRoomIndicatorMessage;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common.FullExpandedView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.AnchorSubInteractionFragment;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.utils.VideoProbeTraceUtil;
import com.bytedance.android.live.broadcast.view.PreviewAddPoiSelectDialog;
import com.bytedance.android.live.broadcast.viewmodel.VideoBWProbeContext;
import com.bytedance.android.live.broadcast.widget.BetterCdnDialogFragment;
import com.bytedance.android.live.broadcast.widget.InteractToolPerformanceWidget;
import com.bytedance.android.live.broadcast.widget.TestStatus;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportSubmitDialog;
import com.bytedance.android.live.broadcastgame.opengame.control.out_report.ReportSubmitControl;
import com.bytedance.android.live.broadcastgame.opengame.network.GameReportApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog;
import com.bytedance.android.live.broadcastgame.opengame.view.PanelTopRightButtonView;
import com.bytedance.android.live.broadcastgame.xplay.XplayMoreDialog;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.verify.api.VerifyApi;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustFragment;
import com.bytedance.android.live.effect.beauty.BeautyModeSelectPanel;
import com.bytedance.android.live.effect.beauty.LiveBeautyTemplateDetailFragment;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyListFragment;
import com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecondLevelFragment;
import com.bytedance.android.live.effect.sticker.presenter.BeautyModeInfo;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.MiniAppExplainCardApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.repository.MiniAppListRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.respository.MiniAppChooseSearchRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardCoverActionSheetDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardTitleEditorDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.BaseAnchorShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.viewmodel.BaseAnchorShelfDisplayViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModelV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.preview.PreviewShelfManagementViewModel;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view.AudienceShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.AudienceMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.MiniGameDetailPageDialog;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideService;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.ReplayDetailSettingDialog;
import com.bytedance.android.livesdk.chatroom.ui.decoration.SetupPreviewStickerFragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIRechargeView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTabViewHolder;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickTabItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGuideItemClick;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.roomindicator.CommonBizInfo;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveMediaRecordActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.SingleSubject;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ACListenerS67S0100000_30 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
        }
    }

    public static final void onClick$50(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ((C1450030njC) aCListenerS67S0100000_30.l0).vV();
    }

    public ACListenerS67S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) throws JSONException {
        C1417590mss c1417590mss = (C1417590mss) aCListenerS67S0100000_30.l0;
        InterfaceC1422810n1I interfaceC1422810n1I = c1417590mss.LIZ;
        if (interfaceC1422810n1I != null) {
            interfaceC1422810n1I.dismissSelf();
        }
        InterfaceC1414680moB interfaceC1414680moB = c1417590mss.LIZIZ;
        if (interfaceC1414680moB != null) {
            ((C1414670moA) interfaceC1414680moB).LIZ.lambda$invoke$0(false);
        }
    }

    public static final void onClick$1(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$0(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$10(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$8(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$11(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$9(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$12(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$10(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$13(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$11(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$14(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$12(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$15(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$13(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$16(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$14(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$17(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$15(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$18(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$16(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$19(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$17(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$2(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$1(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$20(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$18(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$21(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$19(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$22(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$20(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$23(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$21(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$24(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$22(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$25(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$23(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$26(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$24(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$27(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$25(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$28(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$26(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$29(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$27(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$3(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$2(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$30(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$28(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$31(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$29(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$32(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$30(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$33(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$31(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$34(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$32(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$35(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$33(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$36(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$34(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$37(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$35(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$38(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$36(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$39(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$37(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$4(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$3(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$40(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$38(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$41(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$39(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$42(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$40(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$43(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$41(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$44(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$42(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$45(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$43(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$46(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$44(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$47(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$45(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$48(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$46(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$49(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$47(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$5(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$4(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$51(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$48(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$52(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$49(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$53(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$50(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$54(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$51(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$55(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$52(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$57(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$53(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$58(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$54(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$59(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$55(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$6(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        C1450740nkL c1450740nkL = (C1450740nkL) aCListenerS67S0100000_30.l0;
        C1461640o1v c1461640o1v = c1450740nkL.f;
        if (c1461640o1v != null) {
            c1461640o1v.LJJJLIIL();
            c1450740nkL.b.dismiss();
        }
    }

    public static final void onClick$60(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$56(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$7(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$5(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$8(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$6(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$9(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS67S0100000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS67S0100000_30.class.getName());
            LIZ$7(aCListenerS67S0100000_30, view);
        }
    }

    public static final void onClick$61(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        C21164317lG c21164317lG = (C21164317lG) aCListenerS67S0100000_30.l0;
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context context = c21164317lG.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        interfaceC824070WEg.S(context, (String) C21146617iP.LJII.getValue(null, C21146617iP.LIZ[6]));
    }

    public static void LIZ$14(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        aCListenerS67S0100000_30.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1434470nK6.LIZIZ(C1435400nLb.LIZ(((LiveColorAdjustFragment) aCListenerS67S0100000_30.l0).c).LIZIZ().LJIIZILJ(), ((LiveColorAdjustFragment) aCListenerS67S0100000_30.l0).n, 2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ava3.LiveColorAdjustFragment$initView$1", "com_bytedance_android_live_effect_avadjust_LiveColorAdjustFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        aCListenerS67S0100000_30.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(((LiveBodyBeautyListFragment) aCListenerS67S0100000_30.l0).k).LIZIZ().LJIJ().LIZIZ(((LiveBodyBeautyListFragment) aCListenerS67S0100000_30.l0).f5768t);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.body.LiveBodyBeautyListFragment$initView$1", "com_bytedance_android_live_effect_beauty_body_LiveBodyBeautyListFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        aCListenerS67S0100000_30.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(((LiveMakeupsBeautyFragment) aCListenerS67S0100000_30.l0).h).LIZIZ().LJIIJJI().LJFF(((LiveMakeupsBeautyFragment) aCListenerS67S0100000_30.l0).n);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.makeups.LiveMakeupsBeautyFragment$initView$1", "com_bytedance_android_live_effect_beauty_makeups_LiveMakeupsBeautyFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        aCListenerS67S0100000_30.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(((LiveStickerDialog) aCListenerS67S0100000_30.l0).type).LJII().LIZJ("");
        C1432250nGW c1432250nGW = ((LiveStickerDialog) aCListenerS67S0100000_30.l0).adapter;
        String simpleName = null;
        if (c1432250nGW != null) {
            C1432250nGW.LJJIIZ(c1432250nGW, 0, null, false, 12);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerDialog$initPanelView$2", "com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog$initPanelView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        MiniAppChooseSearchRepository miniAppChooseSearchRepository;
        LinkedList<String> linkedList;
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel = ((MiniAppChooseSearchFragment) aCListenerS67S0100000_30.l0).e;
        if (miniAppChooseSearchViewModel != null && (miniAppChooseSearchRepository = miniAppChooseSearchViewModel.c) != null && (linkedList = miniAppChooseSearchRepository.b.LIZ) != null) {
            C268930AZc.LIZJ("choose_search", "delete all history");
            linkedList.clear();
            miniAppChooseSearchRepository.b.LIZ(linkedList);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.sea.MiniAppChooseSearchFragment$initView$8", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_search_MiniAppChooseSearchFragment$initView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        GiftTabViewHolder giftTabViewHolder = (GiftTabViewHolder) aCListenerS67S0100000_30.l0;
        giftTabViewHolder.LJIILJJIL(new ClickTabItem(giftTabViewHolder.LJIILL(), -1, false));
        ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("giftPanelTabChanged", new LinkedHashMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftTabViewHolder$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_adapter_GiftTabViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        aCListenerS67S0100000_30.getClass();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1461580o1p c1461580o1p = (C1461580o1p) aCListenerS67S0100000_30.l0;
        rxBusLIZJ.LIZ(new C1471600oHz(1, c1461580o1p.a, c1461580o1p.b));
        OpenPlatformContext openPlatformContextLIZ = ((C1461580o1p) aCListenerS67S0100000_30.l0).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportCardMorePanelClick(str, "click_explanation_card");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.v.ExplainCardSettingItemView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_view_ExplainCardSettingItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        if (((PanelTopRightButtonView) aCListenerS67S0100000_30.l0).a.getPluginInfo().LJIILLIIL) {
            ((PanelTopRightButtonView) aCListenerS67S0100000_30.l0).a.startHidePanelOnCasting();
        } else {
            int i = SPHelper.getSp().getInt("live.key.KEY_GAME_DIALOG_CLiCK_X_TOAST_START", 0);
            if (i < 3) {
                SPHelper.getSp().edit().putInt("live.key.KEY_GAME_DIALOG_CLiCK_X_TOAST_START", i + 1).apply();
                ToastUtil.centerToast("玩法最小化");
            }
            ((PanelTopRightButtonView) aCListenerS67S0100000_30.l0).a.getRuntime().LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.PanelTopRightButtonView$4", "com_bytedance_android_live_broadcastgame_opengame_view_PanelTopRightButtonView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        String simpleName;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk13;
        aCListenerS67S0100000_30.getClass();
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        boolean z = false;
        if (c0qfpLIZ != null && (interfaceC1162204ZtZk13 = c0qfpLIZ.Zk1()) != null && interfaceC1162204ZtZk13.getValue().booleanValue()) {
            str = "退出清屏";
        } else {
            str = "清屏";
        }
        C1464310o6E c1464310o6E = ((XplayMoreDialog) aCListenerS67S0100000_30.l0).newEnv.LJII;
        C1462070o2c.LIZ(c1464310o6E.LIZIZ, c1464310o6E.LIZJ, str);
        C0QFP c0qfpLIZ2 = C0QFO.LIZ();
        if (c0qfpLIZ2 != null && (interfaceC1162204ZtZk1 = c0qfpLIZ2.Zk1()) != null) {
            C0QFP c0qfpLIZ3 = C0QFO.LIZ();
            if (c0qfpLIZ3 != null && (interfaceC1162204ZtZk12 = c0qfpLIZ3.Zk1()) != null && interfaceC1162204ZtZk12.getValue().booleanValue()) {
                z = true;
            }
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(true ^ z));
        }
        ((XplayMoreDialog) aCListenerS67S0100000_30.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.XplayMoreDialog$onCreate$3", "com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View p0) {
        aCListenerS67S0100000_30.getClass();
        Intrinsics.checkNotNullParameter(p0, "p0");
        XplayFloatWindowView.ViewHolder viewHolder = (XplayFloatWindowView.ViewHolder) aCListenerS67S0100000_30.l0;
        viewHolder.getClass();
        if (C06XQ.LIZ()) {
            viewHolder.LJIJJ.H1(1);
            XplayFloatWindowView xplayFloatWindowView = viewHolder.LJIJJ;
            boolean z = true ^ xplayFloatWindowView.a;
            xplayFloatWindowView.a = z;
            viewHolder.LIZ.LIZIZ.LIZJ(Boolean.valueOf(z));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS67S0100000_30.toString() + ',' + p0.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView$ViewHolder$1", "com_bytedance_android_live_broadcastgame_xplay_floatwindow_XplayFloatWindowView$ViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        BeautyModeSelectPanel beautyModeSelectPanel = (BeautyModeSelectPanel) ((LiveBeautifyDialogFragment) aCListenerS67S0100000_30.l0)._$_findCachedViewById(R.id.bvb);
        if (beautyModeSelectPanel != null) {
            Map<String, BeautyModeInfo> mapLIZJ = ((LiveBeautifyDialogFragment) aCListenerS67S0100000_30.l0).getBeautyModeManager().LIZJ();
            Object first = InterfaceC1432320nGd.LJJJJZ.LIZ(((LiveBeautifyDialogFragment) aCListenerS67S0100000_30.l0).type).first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            beautyModeSelectPanel.D1((String) first, mapLIZJ);
        }
        View view_$_findCachedViewById = ((LiveBeautifyDialogFragment) aCListenerS67S0100000_30.l0)._$_findCachedViewById(R.id.bvb);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view_$_findCachedViewById, "translationY", view_$_findCachedViewById.getHeight(), 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
        final LiveBeautifyDialogFragment liveBeautifyDialogFragment = (LiveBeautifyDialogFragment) aCListenerS67S0100000_30.l0;
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0nOl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view_$_findCachedViewById2 = liveBeautifyDialogFragment._$_findCachedViewById(R.id.tj__res_0x7f0a80b7);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(0);
                }
            }
        }, 300L);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.LiveBeautifyDialogFragment$initView$4", "com_bytedance_android_live_effect_LiveBeautifyDialogFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        LiveBodyBeautyListFragment liveBodyBeautyListFragment = (LiveBodyBeautyListFragment) aCListenerS67S0100000_30.l0;
        liveBodyBeautyListFragment.getClass();
        C1456850nuC c1456850nuC = new C1456850nuC(liveBodyBeautyListFragment.getContext(), 2);
        c1456850nuC.LIZ.LJIJI = false;
        c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f1195e2), new ACListenerS554S0100000_30(liveBodyBeautyListFragment, 49));
        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f119607), new DialogInterface.OnClickListener() { // from class: X.0n4n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                HashMap map = new HashMap();
                map.put("is_reset", "0");
                C1425000n4p.LIZIZ("livesdk_anchor_beautybody_reset_confirm", C1424990n4o.LIZ, map);
            }
        });
        c1456850nuC.LIZ.LJI = C1621630sBy.LJJIII(R.string.__res_0x7f1195e3);
        c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f1195e4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1456850nuC.LIZ());
        C1425000n4p.LIZIZ("livesdk_anchor_beautybody_reset_click", C1424990n4o.LIZ, new HashMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.body.LiveBodyBeautyListFragment$initView$3", "com_bytedance_android_live_effect_beauty_body_LiveBodyBeautyListFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        ((LoadingStatusView) ((LiveBeautyTemplateDetailFragment) aCListenerS67S0100000_30.l0)._$_findCachedViewById(R.id.ylz)).LIZLLL();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(((LiveBeautyTemplateDetailFragment) aCListenerS67S0100000_30.l0).g).LIZIZ().LJIILLIIL().LIZJ("style", ((LiveBeautyTemplateDetailFragment) aCListenerS67S0100000_30.l0).g, new WeakReference<>(((LiveBeautyTemplateDetailFragment) aCListenerS67S0100000_30.l0).o), false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.LiveBeautyTemplateDetailFragment$initView$1", "com_bytedance_android_live_effect_beauty_LiveBeautyTemplateDetailFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        ((LoadingStatusView) ((LiveBeautySecondLevelFragment) aCListenerS67S0100000_30.l0)._$_findCachedViewById(R.id.ylz)).LIZLLL();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(((LiveBeautySecondLevelFragment) aCListenerS67S0100000_30.l0).l).LIZIZ().LJIILLIIL().LIZJ("beautyclassify", ((LiveBeautySecondLevelFragment) aCListenerS67S0100000_30.l0).l, new WeakReference<>(((LiveBeautySecondLevelFragment) aCListenerS67S0100000_30.l0).y), false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.LiveBeautySecondLevelFragment$initView$1", "com_bytedance_android_live_effect_beauty_smallitem_LiveBeautySecondLevelFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        aCListenerS67S0100000_30.getClass();
        C1456350ntO.LIZ("close_window");
        C1456350ntO.LJIILLIIL(((FullPanelTouchListener) aCListenerS67S0100000_30.l0).LIZ.LIZ());
        FullPanelTouchListener fullPanelTouchListener = (FullPanelTouchListener) aCListenerS67S0100000_30.l0;
        fullPanelTouchListener.LIZ.LIZIZ(fullPanelTouchListener, new C1459110nxq(fullPanelTouchListener.LIZIZ.d));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.tou.FullPanelTouchListener$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_touch_FullPanelTouchListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        Context context;
        MiniAppChooseScope miniAppChooseScope = ((MiniAppChooseListFragment) aCListenerS67S0100000_30.l0).f;
        String simpleName = null;
        if (miniAppChooseScope != null && (context = miniAppChooseScope.getContext()) != null) {
            MiniAppChooseListFragment miniAppChooseListFragment = (MiniAppChooseListFragment) aCListenerS67S0100000_30.l0;
            ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).openCouponPage(context, 3, null);
            if (C1468990oDm.LIZ(miniAppChooseListFragment.f) != null) {
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_add_coupon_icon_click", false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app")), Room.class);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.MiniAppChooseListFragment$initCouponView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_MiniAppChooseListFragment$initCouponView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        InterfaceC1428300nA9 container;
        C1469180oE5 c1469180oE5LIZ = C1468990oDm.LIZ(((MiniAppChooseListFragment) aCListenerS67S0100000_30.l0).f);
        if (c1469180oE5LIZ != null) {
            if (C1468990oDm.LIZLLL(c1469180oE5LIZ.a)) {
                C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_search_click", MapsKt__MapsKt.mutableMapOf(new Pair("entrance_type", "search_bar")), Room.class);
            } else {
                C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_function_panel_search_click", MapsKt__MapsKt.mutableMapOf(new Pair("entrance_type", "search_bar")), new Object[0]);
            }
        }
        MiniAppChooseScope miniAppChooseScope = ((MiniAppChooseListFragment) aCListenerS67S0100000_30.l0).f;
        if (miniAppChooseScope != null && (container = miniAppChooseScope.getContainer()) != null) {
            container.openSearchFragment();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.MiniAppChooseListFragment$initSearchView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_MiniAppChooseListFragment$initSearchView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        long j;
        ((CoordinatorLayout) ((MiniAppChooseListFragment) aCListenerS67S0100000_30.l0)._$_findCachedViewById(R.id.wy1)).setVisibility(0);
        MiniAppChooseListViewModel miniAppChooseListViewModel = ((MiniAppChooseListFragment) aCListenerS67S0100000_30.l0).g;
        if (miniAppChooseListViewModel != null) {
            miniAppChooseListViewModel.d.setValue(C1473060oKL.LIZ);
            MiniAppListRepository miniAppListRepository = miniAppChooseListViewModel.c;
            if (miniAppListRepository != null) {
                if (C1468990oDm.LIZLLL(miniAppChooseListViewModel.b)) {
                    j = 2;
                } else {
                    j = 1;
                }
                miniAppListRepository.LJI(j, miniAppChooseListViewModel.getRoomId());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.MiniAppChooseListFragment$observeUiStateChange$1$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_MiniAppChooseListFragment$observeUiStateChange$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        OpenPlatformContext openPlatformContextLIZ = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            String strZk1 = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).Y3().Zk1();
            if (strZk1 == null) {
                strZk1 = "";
            }
            anchorMiniAppAppLogContextService.reportExplainCardClickEdit(strZk1);
        }
        OpenPlatformContext openPlatformContextLIZ2 = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ2 != null) {
            ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportReSetMiniCardTitle();
        }
        ExplainCardTitleEditorDialog.Companion.getClass();
        ExplainCardTitleEditorDialog explainCardTitleEditorDialog = new ExplainCardTitleEditorDialog();
        ExplainCardSettingDialog explainCardSettingDialog = (ExplainCardSettingDialog) aCListenerS67S0100000_30.l0;
        Bundle bundle = new Bundle();
        bundle.putInt("editor_type", 1);
        bundle.putString("editor_label_title", C1621630sBy.LJJIII(R.string.__res_0x7f11a89d));
        bundle.putString("editor_title", (String) ((C0BEL) explainCardSettingDialog.Y3().g.getValue()).LIZ.getValue());
        explainCardTitleEditorDialog.setArguments(bundle);
        explainCardTitleEditorDialog.show(explainCardSettingDialog.getSupportFragmentManager(), "MiniAppTitleEditorDialogFragment");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog$initView$11", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog$initView$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        String schema;
        String strLJJIJIIJI;
        ExplainCardSettingViewModel explainCardSettingViewModelY3 = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).Y3();
        explainCardSettingViewModelY3.gl1((C0BEL) explainCardSettingViewModelY3.d.getValue(), Boolean.TRUE);
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        MiniAppExplainCardApi miniAppExplainCardApi = (MiniAppExplainCardApi) C1474120oM3.LIZ().LIZ(MiniAppExplainCardApi.class);
        ExplainCardSettingsInfo explainCardSettingsInfo = explainCardSettingViewModelY3.j;
        String simpleName = null;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfoLJFF = explainCardSettingsInfo.LJFF();
        if (shelfMicroAppInfoLJFF != null) {
            str = shelfMicroAppInfoLJFF.a;
        } else {
            str = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo2 = explainCardSettingViewModelY3.j;
        if (explainCardSettingsInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo2 = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo2.b;
        if (shelfCardInfo != null) {
            schema = shelfCardInfo.getSchema();
        } else {
            schema = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo3 = explainCardSettingViewModelY3.j;
        if (explainCardSettingsInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo3 = null;
        }
        ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo3.b;
        if (shelfCardInfo2 != null) {
            strLJJIJIIJI = shelfCardInfo2.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        Observable<C12M5<GetPresetCardResponse>> presetCard = miniAppExplainCardApi.getPresetCard(str, schema, strLJJIJIIJI, false);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = presetCard.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(explainCardSettingViewModelY3, 883), 389), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(explainCardSettingViewModelY3, 884), 389));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        explainCardSettingViewModelY3.a.LIZ(disposableSubscribe);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog$initView$6", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String string;
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        BaseAnchorShelfDisplayViewModel shelfDisplayViewModel = ((BaseAnchorShelfDisplayDialog) aCListenerS67S0100000_30.l0).getShelfDisplayViewModel();
        Bundle arguments = ((BaseAnchorShelfDisplayDialog) aCListenerS67S0100000_30.l0).getArguments();
        if (arguments == null || (string = arguments.getString("click_source")) == null) {
            string = "";
        }
        shelfDisplayViewModel.getClass();
        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE);
        c1470080oFXLIZIZ.LJIILL();
        C1473370oKq.LIZ(c1470080oFXLIZIZ, "manangement");
        OpenPlatformContext openPlatformContextLIZ = shelfDisplayViewModel.hl1().LIZ();
        String simpleName = null;
        if (openPlatformContextLIZ != null) {
            AnchorShelfContextService anchorShelfContextService = (AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
                value = interfaceC1162704ZyZk1.getValue();
            } else {
                value = null;
            }
            anchorShelfContextService.openShelfManagementPage(value, string);
        }
        ((BaseAnchorShelfDisplayDialog) aCListenerS67S0100000_30.l0).tryReportAnchorShelfDisplayDialogShowDuration();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.dis22.v.BaseAnchorShelfDisplayDialog$initTitleBar$1$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_display_view_BaseAnchorShelfDisplayDialog$initTitleBar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) throws JSONException {
        boolean z;
        ((C1457430nv8) aCListenerS67S0100000_30.l0).getCallback().LIZIZ(((C1457430nv8) aCListenerS67S0100000_30.l0).x);
        C1457430nv8 c1457430nv8 = (C1457430nv8) aCListenerS67S0100000_30.l0;
        int i = c1457430nv8.x;
        if (i != 1007 && i != 1008) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            c1457430nv8.LJI(i, null, false);
        }
        C1451130nky.LIZIZ(((C1457430nv8) aCListenerS67S0100000_30.l0).x, 11);
        C1451120nkx.LIZIZ(((C1457430nv8) aCListenerS67S0100000_30.l0).x, 11);
        FloatWindowTrace.LJII(((C1457430nv8) aCListenerS67S0100000_30.l0).x, "game_float_window_click_float_msg", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.msg21.LiveGameMsgView$4", "com_bytedance_android_live_broadcast_bgbroadcast_game_window_msgwindow_LiveGameMsgView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        String str2;
        Context context = ((BaseAnchorShelfDisplayDialog) aCListenerS67S0100000_30.l0).getContext();
        if (context != null) {
            BaseAnchorShelfDisplayViewModel shelfDisplayViewModel = ((BaseAnchorShelfDisplayDialog) aCListenerS67S0100000_30.l0).getShelfDisplayViewModel();
            shelfDisplayViewModel.getClass();
            OpenPlatformContext openPlatformContextLIZ = shelfDisplayViewModel.hl1().LIZ();
            String str3 = "";
            if (openPlatformContextLIZ != null) {
                AnchorCouponContextService anchorCouponContextService = (AnchorCouponContextService) openPlatformContextLIZ.LIZIZ(AnchorCouponContextService.class);
                String[] strArr = new String[1];
                ShelfMicroAppInfo value = shelfDisplayViewModel.b.getValue();
                if (value == null || (str2 = value.a) == null) {
                    str2 = "";
                }
                strArr[0] = str2;
                anchorCouponContextService.LJIIIIZZ(context, 1, CollectionsKt__CollectionsKt.arrayListOf(strArr));
            }
            OpenPlatformContext openPlatformContextLIZ2 = shelfDisplayViewModel.hl1().LIZ();
            if (openPlatformContextLIZ2 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo value2 = shelfDisplayViewModel.b.getValue();
                if (value2 != null && (str = value2.a) != null) {
                    str3 = str;
                }
                anchorMiniAppAppLogContextService.reportCouponEntranceClick(str3, "shelf_show_page");
            }
        }
        ((BaseAnchorShelfDisplayDialog) aCListenerS67S0100000_30.l0).tryReportAnchorShelfDisplayDialogShowDuration();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.dis22.v.BaseAnchorShelfDisplayDialog$initTitleBar$3$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_display_view_BaseAnchorShelfDisplayDialog$initTitleBar$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        int iIntValue;
        ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().i.setValue(Boolean.TRUE);
        OpenPlatformContext openPlatformContextLIZ = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            Integer value = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str, "click_edit", iIntValue, -1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivity$initView$12", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivity$initView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        aCListenerS67S0100000_30.getClass();
        C268930AZc.LIZJ("PreviewShelfManagementActivity", "on explain notice open btn clicked");
        ToastUtil.centerToast(R.string.__res_0x7f11a91c);
        ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).X3().updateMemoryStatus(2, true);
        ILiveDuxPopupNotice iLiveDuxPopupNotice = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).h;
        if (iLiveDuxPopupNotice != null) {
            iLiveDuxPopupNotice.hide();
        }
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportDefaultOpenFirstExplainCardOn(str, "reminder");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivity$showOpenExplainCardNotice$1$2$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivity$showOpenExplainCardNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        int iIntValue;
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            Integer value = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str, "click_close", iIntValue, -1);
        }
        ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).a4();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivityV2$initView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivityV2$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        int iIntValue;
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            Integer value = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str, "click_begin_live", iIntValue, -1);
        }
        ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).a4();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivityV2$initView$2", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivityV2$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        int i;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        AnchorSubInteractionFragment anchorSubInteractionFragment = (AnchorSubInteractionFragment) aCListenerS67S0100000_30.l0;
        C0BVO c0bvo = anchorSubInteractionFragment.rtcManager;
        if (c0bvo != null) {
            boolean zLJIILIIL = c0bvo.LJIILIIL();
            C1454450nqK c1454450nqK = anchorSubInteractionFragment.viewModel;
            if (c1454450nqK != null && (mutableLiveData = c1454450nqK.c) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
                PadOrientationHelperKt.centerToast("暂停期间不可使用");
            } else {
                c0bvo.LJIIL(!zLJIILIIL);
                if (!zLJIILIIL) {
                    i = 5;
                } else {
                    i = 8;
                }
                C1454500nqP c1454500nqP = new C1454500nqP(1, i);
                C1454470nqM c1454470nqM = anchorSubInteractionFragment.volumeStatusView;
                if (c1454470nqM != null) {
                    c1454470nqM.LIZIZ(c1454500nqP);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.c.b.a.l.bro.AnchorSubInteractionFragment$initViews$2$1", "com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_AnchorSubInteractionFragment$initViews$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String str;
        aCListenerS67S0100000_30.getClass();
        C268930AZc.LIZJ("PreviewShelfManagementActivity", "on explain notice open btn clicked");
        ToastUtil.centerToast(R.string.__res_0x7f11a91c);
        ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).X3().updateMemoryStatus(2, true);
        ILiveDuxPopupNotice iLiveDuxPopupNotice = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).i;
        if (iLiveDuxPopupNotice != null) {
            iLiveDuxPopupNotice.hide();
        }
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportDefaultOpenFirstExplainCardOn(str, "reminder");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivityV2$showOpenExplainCardNotice$1$2$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivityV2$showOpenExplainCardNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        OpenPlatformContext openPlatformContext = ((AudienceShelfDisplayDialog) aCListenerS67S0100000_30.l0).openPlatformContext;
        if (openPlatformContext != null) {
            ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportShelfTopMpEntranceClick(((AudienceShelfDisplayDialog) aCListenerS67S0100000_30.l0).isSecurityDeposit());
        }
        OpenPlatformContext openPlatformContext2 = ((AudienceShelfDisplayDialog) aCListenerS67S0100000_30.l0).openPlatformContext;
        String simpleName = null;
        if (openPlatformContext2 != null) {
            ((AudienceLaunchContextService) openPlatformContext2.LIZIZ(AudienceLaunchContextService.class)).openMiniApp(MountedMiniAppSource.ShelfPageMicroApp, MapsKt__MapsKt.emptyMap());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.she.v.AudienceShelfDisplayDialog$initTitleBar$1", "com_bytedance_android_live_openplatform_impl_miniappaudience_shelf_view_AudienceShelfDisplayDialog$initTitleBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        ((MiniGameDetailPageDialog) aCListenerS67S0100000_30.l0).dismiss();
        OpenPlatformContext openPlatformContext = ((MiniGameDetailPageDialog) aCListenerS67S0100000_30.l0).openPlatformContext;
        if (openPlatformContext != null) {
            AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            MiniGameDetailPageDialog miniGameDetailPageDialog = (MiniGameDetailPageDialog) aCListenerS67S0100000_30.l0;
            map.put("location", miniGameDetailPageDialog.getLocation());
            map.put("click_type", "close");
            map.put("duration", String.valueOf(System.currentTimeMillis() - miniGameDetailPageDialog.showTimeStamp));
            miniGameDetailPageDialog.addExtraParams(map);
            audienceMiniGameAppLogContextService.LJIIIIZZ("mp_game_detail_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.to.MiniGameDetailPageDialog$initView$3", "com_bytedance_android_live_openplatform_impl_minigameaudience_toolbar_MiniGameDetailPageDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        IRoomIndicatorMessage iRoomIndicatorMessage;
        String str;
        CommonBizInfo commonBizInfo;
        IRoomIndicatorMessage iRoomIndicatorMessage2;
        CommonBizInfo commonBizInfo2;
        String str2;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        aCListenerS67S0100000_30.getClass();
        String simpleName = null;
        if (Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.0OlB
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue(), Boolean.TRUE)) {
            RoomIndicatorHolder roomIndicatorHolder = (RoomIndicatorHolder) aCListenerS67S0100000_30.l0;
            IMessage iMessage = roomIndicatorHolder.LJII;
            if ((iMessage instanceof IRoomIndicatorMessage) && (iRoomIndicatorMessage2 = (IRoomIndicatorMessage) iMessage) != null && (commonBizInfo2 = iRoomIndicatorMessage2.d) != null && (str2 = commonBizInfo2.b) != null && (!StringsKt__StringsKt.isBlank(str2)) && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)) != null) {
                iBaseLiveActionHandler.handle(roomIndicatorHolder.LIZIZ.getContext(), str2);
            }
        }
        RoomIndicatorHolder roomIndicatorHolder2 = (RoomIndicatorHolder) aCListenerS67S0100000_30.l0;
        IMessage iMessage2 = roomIndicatorHolder2.LJII;
        if (iMessage2 instanceof IRoomIndicatorMessage) {
            iRoomIndicatorMessage = (IRoomIndicatorMessage) iMessage2;
        } else {
            iRoomIndicatorMessage = null;
        }
        HashMap map = new HashMap();
        if (iRoomIndicatorMessage != null) {
            map.put("biz_type", String.valueOf(iRoomIndicatorMessage.b));
        }
        DataCenter dataCenter = roomIndicatorHolder2.LIZ;
        if (iRoomIndicatorMessage != null && (commonBizInfo = iRoomIndicatorMessage.d) != null) {
            str = commonBizInfo.c;
        } else {
            str = null;
        }
        C079B.LIZ(dataCenter, "livesdk_new_anchor_support_plan_click", str, map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.inc8.vie.RoomIndicatorHolder$onInit$2", "com_bytedance_android_live_room_incentiveinfo_viewholder_RoomIndicatorHolder$onInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        LiveSwitchButton liveSwitchButton;
        C1448100ng5 replaySwitchItem = ((ReplayDetailSettingDialog) aCListenerS67S0100000_30.l0).getReplaySwitchItem();
        if (replaySwitchItem != null && (liveSwitchButton = replaySwitchItem.LIZIZ) != null && liveSwitchButton.isChecked()) {
            if (!LivePluginProperties.LJIIIZ.LIZ().booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(((ReplayDetailSettingDialog) aCListenerS67S0100000_30.l0).getMConfirmDialog());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(((ReplayDetailSettingDialog) aCListenerS67S0100000_30.l0).getForbidCloseRealTimePlaybackDialog());
            }
        } else {
            Function2<LiveSwitchButton, Context, Unit> playToggleAction = ((ReplayDetailSettingDialog) aCListenerS67S0100000_30.l0).getPlayToggleAction();
            if (playToggleAction != null) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton");
                Context context = ((ReplayDetailSettingDialog) aCListenerS67S0100000_30.l0).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                playToggleAction.invoke(view, context);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ReplayDetailSettingDialog$onCreate$2", "com_bytedance_android_livesdk_chatroom_ui_ReplayDetailSettingDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        DialogFragment dialogFragment;
        SetupPreviewStickerFragment setupPreviewStickerFragment = (SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0;
        RoomDecoration roomDecoration = setupPreviewStickerFragment.d;
        String simpleName = null;
        if (roomDecoration != null) {
            if (!setupPreviewStickerFragment.f.LIZLLL() && !((SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0).f.LIZJ()) {
                roomDecoration.setContent(((SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0).f.LIZ());
                ((SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0).f.LIZLLL = null;
            } else if (((SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0).f.LIZJ()) {
                SetupPreviewStickerFragment setupPreviewStickerFragment2 = (SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0;
                setupPreviewStickerFragment2.f.LIZLLL = String.valueOf(((AppCompatEditText) setupPreviewStickerFragment2._$_findCachedViewById(R.id.hev)).getText());
            }
            roomDecoration.selectedComposeOption = ((SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0).f;
            RxBus.LIZJ().LIZ(new C0BK1(roomDecoration));
            Fragment parentFragment = ((SetupPreviewStickerFragment) aCListenerS67S0100000_30.l0).getParentFragment();
            if ((parentFragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) parentFragment) != null) {
                dialogFragment.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.dec9.SetupPreviewStickerFragment$onViewCreated$4", "com_bytedance_android_livesdk_chatroom_ui_decoration_SetupPreviewStickerFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        final boolean zIsChecked;
        Object systemService;
        InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl1;
        Vibrator vibrator;
        LiveSwitchButton liveSwitchButton = ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).switchButton;
        boolean zIsChecked2 = false;
        if (liveSwitchButton != null) {
            zIsChecked = liveSwitchButton.isChecked();
        } else {
            zIsChecked = false;
        }
        Activity activity = ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).getActivity();
        String simpleName = null;
        if (activity != null) {
            systemService = activity.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            vibrator.vibrate(50L);
        }
        if (!zIsChecked) {
            ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).setLocationShowState(1);
            if (!((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).checkLocationPermissionWithNewMethod()) {
                Activity activity2 = ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).getActivity();
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                C21244117y8 c21244117y8 = new C21244117y8(activity2);
                c21244117y8.LIZLLL = new Runnable() { // from class: X.0nXG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1445700ncD.LJ("show", null);
                    }
                };
                c21244117y8.LJ = new Runnable() { // from class: X.0nXF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1445700ncD.LJ("click", "confirm");
                    }
                };
                final PreviewAddPoiSelectDialog previewAddPoiSelectDialog = (PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0;
                c21244117y8.LIZJ(new InterfaceC1774330wAG() { // from class: X.0nWs
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... permissions) {
                        boolean zIsChecked3;
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        previewAddPoiSelectDialog.refreshView();
                        PreviewAddPoiSelectDialog previewAddPoiSelectDialog2 = previewAddPoiSelectDialog;
                        boolean z = zIsChecked;
                        LiveSwitchButton liveSwitchButton2 = previewAddPoiSelectDialog2.switchButton;
                        if (liveSwitchButton2 != null) {
                            zIsChecked3 = liveSwitchButton2.isChecked();
                        } else {
                            zIsChecked3 = false;
                        }
                        previewAddPoiSelectDialog2.logSwitchButtonClick(z, zIsChecked3);
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... permissions) {
                        boolean zIsChecked3;
                        InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl12;
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        StartLiveViewModel startLiveViewModel = previewAddPoiSelectDialog.getStartLiveViewModel();
                        if (startLiveViewModel != null && (interfaceC1162204ZtHl12 = startLiveViewModel.Hl1()) != null) {
                            interfaceC1162204ZtHl12.setValue(new C1442240nWd());
                        }
                        previewAddPoiSelectDialog.refreshView();
                        PreviewAddPoiSelectDialog previewAddPoiSelectDialog2 = previewAddPoiSelectDialog;
                        boolean z = zIsChecked;
                        LiveSwitchButton liveSwitchButton2 = previewAddPoiSelectDialog2.switchButton;
                        if (liveSwitchButton2 != null) {
                            zIsChecked3 = liveSwitchButton2.isChecked();
                        } else {
                            zIsChecked3 = false;
                        }
                        previewAddPoiSelectDialog2.logSwitchButtonClick(z, zIsChecked3);
                    }
                }, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
            } else {
                ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).refreshView();
                PreviewAddPoiSelectDialog previewAddPoiSelectDialog2 = (PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0;
                LiveSwitchButton liveSwitchButton2 = previewAddPoiSelectDialog2.switchButton;
                if (liveSwitchButton2 != null) {
                    zIsChecked2 = liveSwitchButton2.isChecked();
                }
                previewAddPoiSelectDialog2.logSwitchButtonClick(zIsChecked, zIsChecked2);
            }
            StartLiveViewModel startLiveViewModel = ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).getStartLiveViewModel();
            if (startLiveViewModel != null && (interfaceC1162204ZtHl1 = startLiveViewModel.Hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(new C1442240nWd());
            }
        } else {
            ((PreviewAddPoiSelectDialog) aCListenerS67S0100000_30.l0).tryShowLocationActionPickerDialog();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.PreviewAddPoiSelectDialog$initView$1", "com_bytedance_android_live_broadcast_view_PreviewAddPoiSelectDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        aCListenerS67S0100000_30.getClass();
        if (C1646760sqV.LJ()) {
            ((C21109917cU) aCListenerS67S0100000_30.l0).LJIILJJIL(new OnGuideItemClick(15));
        } else {
            ((C21109917cU) aCListenerS67S0100000_30.l0).LJIILJJIL(new ClickTabItem(0, 15, true));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftGuideViewHolderItem$onAttach$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_adapter_GiftGuideViewHolderItem$onAttach$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        Object objLJFF;
        aCListenerS67S0100000_30.getClass();
        String simpleName = null;
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftInRoomService.class);
            } else {
                objLJFF = null;
            }
            GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF;
            if (giftInRoomService != null) {
                giftInRoomService.LIZ(1003);
            }
        } else {
            ((InterfaceC1428110n9q) C658270Pl8.LIZ(InterfaceC1428110n9q.class)).pb1();
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(((GiftMVIRechargeView) aCListenerS67S0100000_30.l0).LJII, "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVIRechargeView$adjustExchangeDouyinDiamond$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVIRechargeView$adjustExchangeDouyinDiamond$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        FansClubEntranceParams.Page page;
        InterfaceC957220auL interfaceC957220auLSD;
        C0AY7 c0ay7 = ((C1581550r9K) aCListenerS67S0100000_30.l0).l;
        String simpleName = null;
        if (c0ay7 != null) {
            str = c0ay7.d;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
            if (liveService != null) {
                liveService.handleSchema(((C1581550r9K) aCListenerS67S0100000_30.l0).getContext(), Uri.parse(str));
            }
        } else {
            if (LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE.INSTANCE.getValue().booleanValue()) {
                page = FansClubEntranceParams.Page.VIP;
            } else {
                page = FansClubEntranceParams.Page.Default;
            }
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(page, false, "subscribe_emoji_panel", (String) null, FansClubEntranceParams.Entrance.SubscribeEmojiPanel, true, (String) null, 154))) != null) {
                interfaceC957220auLSD.show();
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_livevip_emoji_panel_purchase_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("livevip_status", C1576560r1H.LIZ())), IRoom.class, C274780Aj3.class);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ui.sub.SubscribeSelectPanel$initView$1", "com_bytedance_android_livesdk_widget_ui_subscribe_SubscribeSelectPanel$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        InterfaceC1428300nA9 container;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        MiniAppEntrancePermissionResponse value;
        aCListenerS67S0100000_30.getClass();
        C2359291HGy.LIZLLL().sendLog("livesdk_live_introduce_panel_click", ((C1438660nQr) aCListenerS67S0100000_30.l0).uV(), new Object[0]);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            value.showIntroPanel = false;
        }
        MiniAppChooseScope miniAppChooseScope = ((C1438660nQr) aCListenerS67S0100000_30.l0).d;
        if (miniAppChooseScope != null && (container = miniAppChooseScope.getContainer()) != null) {
            container.qb();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.int14.MiniAppChooseIntroFragment$initView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_intro_MiniAppChooseIntroFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        aCListenerS67S0100000_30.getClass();
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(((IContainer) aCListenerS67S0100000_30.l0).getBid(), C1536570pym.class);
        if (c1536570pym != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1430450nDc c1430450nDc = new C1430440nDb().LIZ;
            c1430450nDc.LIZJ = "search_web_title";
            c1536570pym.LJJLL(context, c1430450nDc);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.tit.AnnieXSearchTitleBar$createSearchComponent$1$1", "com_ss_android_ugc_aweme_bullet_views_titlebar_AnnieXSearchTitleBar$createSearchComponent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        C1424860n4b c1424860n4bLIZLLL;
        aCListenerS67S0100000_30.getClass();
        Intrinsics.checkNotNull(view);
        InteractTool interactTool = ((InteractToolPerformanceWidget) aCListenerS67S0100000_30.l0).c;
        if (interactTool != null && (c1424860n4bLIZLLL = interactTool.LIZLLL()) != null) {
            str = c1424860n4bLIZLLL.LIZIZ;
        } else {
            str = null;
        }
        C0QF2.LIZ(view, str, MapsKt__MapsKt.emptyMap(), false);
        RxBus.LIZJ().LIZ(new C1424200n3X(true));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS67S0100000_30.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.InteractToolPerformanceWidget$showPerformancePanel$1", "com_bytedance_android_live_broadcast_widget_InteractToolPerformanceWidget$showPerformancePanel$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        String simpleName;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl13;
        aCListenerS67S0100000_30.getClass();
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        boolean z = false;
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtAl13 = interactGameContextLIZJ.al1()) != null && interfaceC1162204ZtAl13.getValue().booleanValue()) {
            str = "退出清屏";
        } else {
            str = "清屏";
        }
        C1462070o2c.LIZ(((OPPluginMoreDialog) aCListenerS67S0100000_30.l0).pluginContext.getPluginInfo().LIZIZ, ((OPPluginMoreDialog) aCListenerS67S0100000_30.l0).pluginContext.getPluginInfo().LIZIZ(true), str);
        InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ2 != null && (interfaceC1162204ZtAl1 = interactGameContextLIZJ2.al1()) != null) {
            InteractGameContext interactGameContextLIZJ3 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ3 != null && (interfaceC1162204ZtAl12 = interactGameContextLIZJ3.al1()) != null && interfaceC1162204ZtAl12.getValue().booleanValue()) {
                z = true;
            }
            interfaceC1162204ZtAl1.setValue(Boolean.valueOf(true ^ z));
        }
        ((OPPluginMoreDialog) aCListenerS67S0100000_30.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.OPPluginMoreDialog$onCreate$2", "com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$56(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        InterfaceC1614080rzn interfaceC1614080rznLIZJ;
        String strValueOf;
        C1686506cG c1686506cG = (C1686506cG) aCListenerS67S0100000_30.l0;
        if (c1686506cG.c != null && c1686506cG.dataCenter != null && (interfaceC1614080rznLIZJ = C1635900sYz.LIZJ()) != null) {
            FansClubEntranceParams.Page page = FansClubEntranceParams.Page.Default;
            if (LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE.INSTANCE.getValue().booleanValue()) {
                page = FansClubEntranceParams.Page.FansClub;
            }
            InterfaceC957220auL interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(page, false, "fans_club_button", "top", "", FansClubEntranceParams.Entrance.Unspecified, false, ""));
            if (interfaceC957220auLSD != null) {
                interfaceC957220auLSD.show();
                HashMap map = new HashMap();
                map.put("anchor_id", String.valueOf(c1686506cG.s.getIdStr()));
                map.put("room_id", String.valueOf(c1686506cG.c.getId()));
                if (c1686506cG.d) {
                    strValueOf = "3";
                } else {
                    strValueOf = String.valueOf(interfaceC1614080rznLIZJ.Cp());
                }
                map.put("fans_status", strValueOf);
                C2359291HGy.LIZLLL().sendLog("livesdk_fans_club_entrance_click", map, new Object[0]);
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_fans_club_audience_open");
    }

    public static void LIZ$1(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        InterfaceC1162704Zy<BroadcastPauseEvent> interfaceC1162704ZyGl1;
        BroadcastPauseEvent value;
        Integer numValueOf;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1457080nuZ c1457080nuZ;
        InterfaceC1616790s4A interfaceC1616790s4A;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Integer num;
        Integer value2;
        boolean z;
        boolean z2;
        IPushStreamService iPushStreamService;
        InterfaceC639450Ovs pushLiveStream;
        LiveCore liveCore;
        LiveCore.Builder builder;
        C1457080nuZ c1457080nuZ2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyFl1;
        Integer value3;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyFl12;
        aCListenerS67S0100000_30.getClass();
        C1456350ntO.LIZ("pause_live");
        C1457080nuZ c1457080nuZ3 = ((FullExpandedView) aCListenerS67S0100000_30.l0).f5581t;
        String simpleName = null;
        if (c1457080nuZ3 != null && (interfaceC1162704ZyGl1 = c1457080nuZ3.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null && (numValueOf = Integer.valueOf(value.LIZ)) != null) {
            if (numValueOf.intValue() == 3) {
                FullExpandedView fullExpandedView = (FullExpandedView) aCListenerS67S0100000_30.l0;
                C1457080nuZ c1457080nuZ4 = fullExpandedView.f5581t;
                if (c1457080nuZ4 != null && (interfaceC1162704ZyFl12 = c1457080nuZ4.fl1()) != null) {
                    value2 = interfaceC1162704ZyFl12.getValue();
                } else {
                    value2 = null;
                }
                if (value2 == null || ((c1457080nuZ2 = fullExpandedView.f5581t) != null && (interfaceC1162704ZyFl1 = c1457080nuZ2.fl1()) != null && (value3 = interfaceC1162704ZyFl1.getValue()) != null && value3.intValue() == 0)) {
                    if (com.bytedance.android.livesdk.sharedpref.LivePluginProperties.BROADCAST_PAUSE_TIMES_PER_EACH.LIZ().intValue() <= 0) {
                        Context context = fullExpandedView.a;
                        if (context != null) {
                            C1478810oTc.LIZJ(context, context.getString(R.string.__res_0x7f118e96), 1L);
                        }
                    } else {
                        PluginProperty<Integer> pluginProperty = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.BROADCAST_PAUSE_TIMES_PER_EACH;
                        Integer numLIZ = pluginProperty.LIZ();
                        if (!C0QIQ.LIZ.getValue().booleanValue()) {
                            C289910BHu.LJ(pluginProperty, Integer.valueOf(numLIZ.intValue() - 1));
                        }
                        C0QIS c0qis = C0QIS.LIZ;
                        if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (C0PLY.LIZ.getValue().booleanValue() && (iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class)) != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null && (liveCore = pushLiveStream.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null && builder.getVideoCaptureDevice() == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z && !z2) {
                            RxBus.LIZJ().LIZ(new LiveEvent(75));
                        } else {
                            C1450940nkf c1450940nkf = new C1450940nkf();
                            c1450940nkf.LIZ = 0;
                            RxBus.LIZJ().LIZ(c1450940nkf);
                        }
                    }
                } else {
                    C1478810oTc.LIZJ(fullExpandedView.a, C1621630sBy.LJJIII(R.string.__res_0x7f1197f2), 1L);
                }
            }
            if (numValueOf.intValue() == 1 || numValueOf.intValue() == 2) {
                FullExpandedView fullExpandedView2 = (FullExpandedView) aCListenerS67S0100000_30.l0;
                C1457080nuZ c1457080nuZ5 = fullExpandedView2.f5581t;
                if (c1457080nuZ5 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1457080nuZ5.x.LIZ(c1457080nuZ5, C1457080nuZ.E[22])) == null || interfaceC1162304Zu.getValue() == null || ((c1457080nuZ = fullExpandedView2.f5581t) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1457080nuZ.x.LIZ(c1457080nuZ, C1457080nuZ.E[22])) != null && (num = (Integer) interfaceC1162304Zu2.getValue()) != null && num.intValue() == 0)) {
                    C1450940nkf c1450940nkf2 = new C1450940nkf();
                    c1450940nkf2.LIZ = 1;
                    RxBus.LIZJ().LIZ(c1450940nkf2);
                } else {
                    C1457080nuZ c1457080nuZ6 = fullExpandedView2.f5581t;
                    if (c1457080nuZ6 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1457080nuZ6.y.LIZ(c1457080nuZ6, C1457080nuZ.E[23])) != null) {
                        interfaceC1616790s4A.LIZ(Boolean.TRUE);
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
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.com.FullExpandedView$onShowFullPanel$7", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_impl_common_FullExpandedView$onShowFullPanel$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ExplainCardSettingViewModel explainCardSettingViewModelY3 = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).Y3();
        OpenPlatformContext openPlatformContextLIZ = explainCardSettingViewModelY3.bl1().LIZ();
        if (openPlatformContextLIZ != null && ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).isMounted() && !explainCardSettingViewModelY3.el1()) {
            ExplainCardSettingDialog explainCardSettingDialog = (ExplainCardSettingDialog) aCListenerS67S0100000_30.l0;
            explainCardSettingDialog.getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(explainCardSettingDialog, 7);
            builder.LIZJ(1, explainCardSettingDialog.getString(R.string.__res_0x7f11a68c), new ACListenerS554S0100000_30(explainCardSettingDialog, 56));
            builder.LIZJ(0, explainCardSettingDialog.getString(R.string.__res_0x7f11a68d), new DialogInterface.OnClickListener() { // from class: X.0oHe
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LIZLLL(0, true);
            builder.LJ(16.0f);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && value.LJ()) {
                if (!((Boolean) explainCardSettingDialog.Y3().o.getValue()).booleanValue()) {
                    builder.LJI(R.string.__res_0x7f11a93b);
                    builder.LJFF(R.string.__res_0x7f11a93a);
                } else {
                    builder.LJI(R.string.__res_0x7f11a93b);
                }
            } else {
                builder.LJI(R.string.__res_0x7f11a694);
            }
            builder.LJII();
        } else {
            ExplainCardSettingDialog explainCardSettingDialog2 = (ExplainCardSettingDialog) aCListenerS67S0100000_30.l0;
            explainCardSettingDialog2.j = true;
            explainCardSettingDialog2.Y3().il1();
            ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog$initView$12", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog$initView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        boolean zLJIIL;
        boolean z;
        String strLJJIIZ;
        String strLJJII;
        String strLJJIJIIJIL;
        ShelfCardInfo shelfCardInfo;
        OpenPlatformContext openPlatformContextLIZ = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportReSetMiniCardCover();
        }
        OpenPlatformContext openPlatformContextLIZ2 = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).X3().LIZ();
        String str = "";
        if (openPlatformContextLIZ2 != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
            String strZk1 = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).Y3().Zk1();
            if (strZk1 == null) {
                strZk1 = "";
            }
            anchorMiniAppAppLogContextService.reportExplainCardSettingChangeCover(strZk1);
        }
        ExplainCardSettingsInfo explainCardSettingsInfo = ((ExplainCardSettingDialog) aCListenerS67S0100000_30.l0).Y3().j;
        boolean z2 = true;
        if (explainCardSettingsInfo != null && (shelfCardInfo = explainCardSettingsInfo.b) != null) {
            zLJIIL = shelfCardInfo.LJIIL();
        } else {
            zLJIIL = true;
        }
        String simpleName = null;
        if (!zLJIIL) {
            ToastUtil.centerToast(R.string.__res_0x7f11a888);
        } else {
            ExplainCardCoverActionSheetDialog explainCardCoverActionSheetDialog = new ExplainCardCoverActionSheetDialog();
            ExplainCardSettingDialog explainCardSettingDialog = (ExplainCardSettingDialog) aCListenerS67S0100000_30.l0;
            Bundle bundle = new Bundle();
            ExplainCardSettingViewModel explainCardSettingViewModelY3 = explainCardSettingDialog.Y3();
            explainCardSettingViewModelY3.getClass();
            ExplainCardSettingsInfo explainCardSettingsInfo2 = explainCardSettingViewModelY3.j;
            if (explainCardSettingsInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo2 = null;
            }
            ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo2.b;
            if (shelfCardInfo2 != null && (strLJJIJIIJIL = shelfCardInfo2.LJJIJIIJIL()) != null) {
                str = strLJJIJIIJIL;
            }
            ExplainCardSettingsInfo explainCardSettingsInfo3 = explainCardSettingViewModelY3.j;
            if (explainCardSettingsInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo3 = null;
            }
            ShelfCardInfo shelfCardInfo3 = explainCardSettingsInfo3.b;
            if (shelfCardInfo3 != null && (strLJJII = shelfCardInfo3.LJJII()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJJII)) {
                z = true;
            } else {
                z = false;
            }
            ExplainCardSettingsInfo explainCardSettingsInfo4 = explainCardSettingViewModelY3.j;
            if (explainCardSettingsInfo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo4 = null;
            }
            ShelfCardInfo shelfCardInfo4 = explainCardSettingsInfo4.b;
            if (shelfCardInfo4 == null || (strLJJIIZ = shelfCardInfo4.LJJIIZ()) == null || !IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJJIIZ)) {
                z2 = false;
            }
            bundle.putParcelable("cover_action_sheet_dialog_config", new ExplainCardCoverActionSheetDialog.Config(str, z, z2));
            explainCardCoverActionSheetDialog.setArguments(bundle);
            explainCardCoverActionSheetDialog.show(explainCardSettingDialog.getSupportFragmentManager(), "ExplainCardCoverActionSheetDialog");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog$initView$8", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog$initView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        String simpleName;
        ShelfCardInfo shelfCardInfo;
        String schema;
        String str2;
        int iIntValue;
        OpenPlatformContext openPlatformContextLIZ = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).X3().LIZ();
        String str3 = "";
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str2 = shelfMicroAppInfo.a) == null) {
                str2 = "";
            }
            Integer value = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str2, "click_setting", iIntValue, -1);
        }
        C1461530o1k c1461530o1k = ShelfManagementSettingDialog.Companion;
        ShelfManagementActivity activity = (ShelfManagementActivity) aCListenerS67S0100000_30.l0;
        Bundle bundle = new Bundle();
        ShelfManagementActivity shelfManagementActivity = (ShelfManagementActivity) aCListenerS67S0100000_30.l0;
        ShelfMicroAppInfo shelfMicroAppInfo2 = shelfManagementActivity.Y3().e;
        if (shelfMicroAppInfo2 == null || (str = shelfMicroAppInfo2.a) == null) {
            str = "";
        }
        bundle.putString(Constants.APP_ID, str);
        List<ShelfCardInfo> value2 = shelfManagementActivity.Y3().g.getValue();
        if (value2 != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) value2)) != null && (schema = shelfCardInfo.getSchema()) != null) {
            str3 = schema;
        }
        bundle.putString("schema", str3);
        c1461530o1k.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        ShelfManagementSettingDialog shelfManagementSettingDialog = new ShelfManagementSettingDialog();
        shelfManagementSettingDialog.setArguments(bundle);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        shelfManagementSettingDialog.show(supportFragmentManager, "ShelfManagementSettingDialog");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivity$initView$3", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivity$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ShelfInfo shelfInfo;
        String str;
        OpenPlatformContext openPlatformContextLIZ;
        String str2;
        String str3;
        String simpleName;
        ShelfManagementViewModel shelfManagementViewModelY3 = ((ShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3();
        ShelfInfo shelfInfo2 = shelfManagementViewModelY3.d;
        int iIntValue = 0;
        if ((shelfInfo2 != null && shelfInfo2.LJ()) || ((shelfInfo = shelfManagementViewModelY3.d) != null && shelfInfo.LIZLLL())) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a939));
        } else {
            OpenPlatformContext openPlatformContextLIZ2 = shelfManagementViewModelY3.al1().LIZ();
            String str4 = "";
            if (openPlatformContextLIZ2 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo = shelfManagementViewModelY3.e;
                if (shelfMicroAppInfo == null || (str3 = shelfMicroAppInfo.a) == null) {
                    str3 = "";
                }
                anchorMiniAppAppLogContextService.reportMpClick(str3, "shelf_setting_page");
            }
            OpenPlatformContext openPlatformContextLIZ3 = shelfManagementViewModelY3.al1().LIZ();
            if (openPlatformContextLIZ3 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo2 = shelfManagementViewModelY3.e;
                if (shelfMicroAppInfo2 == null || (str2 = shelfMicroAppInfo2.a) == null) {
                    str2 = "";
                }
                Integer value = shelfManagementViewModelY3.f.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                }
                anchorMiniAppAppLogContextService2.reportShelfSettingPageOperate(str2, "click_adding_page", iIntValue, -1);
            }
            ShelfInfo shelfInfo3 = shelfManagementViewModelY3.d;
            if (shelfInfo3 != null && (openPlatformContextLIZ = shelfManagementViewModelY3.al1().LIZ()) != null) {
                ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).copyShelfInfoTemp(shelfInfo3);
            }
            InterfaceC1469380oEP interfaceC1469380oEPAl1 = shelfManagementViewModelY3.al1();
            ShelfMicroAppInfo shelfMicroAppInfo3 = shelfManagementViewModelY3.e;
            if (shelfMicroAppInfo3 != null && (str = shelfMicroAppInfo3.d) != null) {
                str4 = str;
            }
            interfaceC1469380oEPAl1.openMiniApp(str4, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "live", "preview", "solid_entrance", "live_take_page", "shelf_setting_page", null, null, null, false, true, null, 12224));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivity$initView$6", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivity$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String str;
        String simpleName;
        C1472240oJ1 c1472240oJ1;
        ShelfCardInfo shelfCardInfo;
        String schema;
        String str2;
        int iIntValue;
        OpenPlatformContext openPlatformContextLIZ = ((ShelfManagementActivityV2) aCListenerS67S0100000_30.l0).X3().LIZ();
        String str3 = "";
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((ShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str2 = shelfMicroAppInfo.a) == null) {
                str2 = "";
            }
            Integer value = ((ShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str2, "click_setting", iIntValue, -1);
        }
        C1461530o1k c1461530o1k = ShelfManagementSettingDialog.Companion;
        ShelfManagementActivityV2 activity = (ShelfManagementActivityV2) aCListenerS67S0100000_30.l0;
        Bundle bundle = new Bundle();
        ShelfManagementActivityV2 shelfManagementActivityV2 = (ShelfManagementActivityV2) aCListenerS67S0100000_30.l0;
        ShelfMicroAppInfo shelfMicroAppInfo2 = shelfManagementActivityV2.Y3().e;
        if (shelfMicroAppInfo2 == null || (str = shelfMicroAppInfo2.a) == null) {
            str = "";
        }
        bundle.putString(Constants.APP_ID, str);
        List<C1472240oJ1> value2 = shelfManagementActivityV2.Y3().g.getValue();
        if (value2 != null && (c1472240oJ1 = (C1472240oJ1) CollectionsKt___CollectionsKt.firstOrNull((List) value2)) != null && (shelfCardInfo = c1472240oJ1.LIZ) != null && (schema = shelfCardInfo.getSchema()) != null) {
            str3 = schema;
        }
        bundle.putString("schema", str3);
        c1461530o1k.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        ShelfManagementSettingDialog shelfManagementSettingDialog = new ShelfManagementSettingDialog();
        shelfManagementSettingDialog.setArguments(bundle);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        shelfManagementSettingDialog.show(supportFragmentManager, "ShelfManagementSettingDialog");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivityV2$initView$3", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivityV2$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        ShelfInfo shelfInfo;
        String str;
        OpenPlatformContext openPlatformContextLIZ;
        String str2;
        String str3;
        String simpleName;
        ShelfManagementViewModelV2 shelfManagementViewModelV2Y3 = ((ShelfManagementActivityV2) aCListenerS67S0100000_30.l0).Y3();
        ShelfInfo shelfInfo2 = shelfManagementViewModelV2Y3.d;
        int iIntValue = 0;
        if ((shelfInfo2 != null && shelfInfo2.LJ()) || ((shelfInfo = shelfManagementViewModelV2Y3.d) != null && shelfInfo.LIZLLL())) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a939));
        } else {
            OpenPlatformContext openPlatformContextLIZ2 = shelfManagementViewModelV2Y3.cl1().LIZ();
            String str4 = "";
            if (openPlatformContextLIZ2 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo = shelfManagementViewModelV2Y3.e;
                if (shelfMicroAppInfo == null || (str3 = shelfMicroAppInfo.a) == null) {
                    str3 = "";
                }
                anchorMiniAppAppLogContextService.reportMpClick(str3, "shelf_setting_page");
            }
            OpenPlatformContext openPlatformContextLIZ3 = shelfManagementViewModelV2Y3.cl1().LIZ();
            if (openPlatformContextLIZ3 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo shelfMicroAppInfo2 = shelfManagementViewModelV2Y3.e;
                if (shelfMicroAppInfo2 == null || (str2 = shelfMicroAppInfo2.a) == null) {
                    str2 = "";
                }
                Integer value = shelfManagementViewModelV2Y3.f.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                }
                anchorMiniAppAppLogContextService2.reportShelfSettingPageOperate(str2, "click_adding_page", iIntValue, -1);
            }
            ShelfInfo shelfInfo3 = shelfManagementViewModelV2Y3.d;
            if (shelfInfo3 != null && (openPlatformContextLIZ = shelfManagementViewModelV2Y3.cl1().LIZ()) != null) {
                ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).copyShelfInfoTemp(shelfInfo3);
            }
            InterfaceC1469380oEP interfaceC1469380oEPCl1 = shelfManagementViewModelV2Y3.cl1();
            ShelfMicroAppInfo shelfMicroAppInfo3 = shelfManagementViewModelV2Y3.e;
            if (shelfMicroAppInfo3 != null && (str = shelfMicroAppInfo3.d) != null) {
                str4 = str;
            }
            interfaceC1469380oEPCl1.openMiniApp(str4, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "live", "preview", "solid_entrance", "live_take_page", "shelf_setting_page", null, null, null, false, true, null, 12224));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementActivityV2$initView$6", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementActivityV2$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        boolean z;
        ShelfInfo shelfInfo;
        List<ShelfCardInfo> list;
        String str;
        String str2;
        int iIntValue;
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).X3().LIZ();
        String str3 = "";
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str2 = shelfMicroAppInfo.a) == null) {
                str2 = "";
            }
            Integer value = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().f.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str2, "click_begin_live", iIntValue, -1);
        }
        PreviewShelfManagementViewModel previewShelfManagementViewModelY3 = ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3();
        previewShelfManagementViewModelY3.getClass();
        if (com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_OPEN_PLATFORM_CHECK_DEFAULT_TITLE.LIZ().booleanValue() && (shelfInfo = previewShelfManagementViewModelY3.d) != null && (list = shelfInfo.b) != null) {
            ShelfMicroAppInfo shelfMicroAppInfo2 = shelfInfo.a;
            if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.b) != null) {
                str3 = str;
            }
            loop0: for (ShelfCardInfo shelfCardInfo : list) {
                String strLJI = shelfCardInfo.LJI();
                String strLJII = shelfCardInfo.LJII(str3);
                for (ShelfCardInfo shelfCardInfo2 : list) {
                    if (shelfCardInfo != shelfCardInfo2 && Intrinsics.areEqual(strLJI, shelfCardInfo2.LJI()) && Intrinsics.areEqual(strLJII, shelfCardInfo2.LJII(str3))) {
                        z = true;
                        break loop0;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            View viewInflate = LayoutInflater.from((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).inflate(R.layout.__res_0x7f0d3ad1, (ViewGroup) null);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dm)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a873));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uvg)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a872));
            LiveDialog.Builder builder = new LiveDialog.Builder((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0, 7);
            builder.LIZ.LJFF = viewInflate;
            builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11a87d), new ACListenerS257S0200000_30(viewInflate, (PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0, 16));
            builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a868), new DialogInterface.OnClickListener() { // from class: X.0oJT
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJ(16.0f);
            builder.LIZLLL(0, true);
            builder.LJII();
        } else {
            ((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0).Y3().hl1((PreviewShelfManagementActivity) aCListenerS67S0100000_30.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.pre2.PreviewShelfManagementActivity$initView$2", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_preview_PreviewShelfManagementActivity$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$43(Y.ACListenerS67S0100000_30 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS67S0100000_30.LIZ$43(Y.ACListenerS67S0100000_30, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$44(Y.ACListenerS67S0100000_30 r4, android.view.View r5) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS67S0100000_30.LIZ$44(Y.ACListenerS67S0100000_30, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$46(Y.ACListenerS67S0100000_30 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS67S0100000_30.LIZ$46(Y.ACListenerS67S0100000_30, android.view.View):void");
    }

    public static void LIZ$47(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String strLJJIII;
        String strLJJIII2;
        String str;
        aCListenerS67S0100000_30.getClass();
        if (view.isActivated()) {
            SingleSubject<Boolean> singleSubject = AuthorizeGuideService.LIZIZ;
            if (singleSubject != null) {
                singleSubject.onSuccess(Boolean.valueOf(((AuthorizeGuideService.AuthorizeGuideDialog) aCListenerS67S0100000_30.l0).taskCompleted));
            }
            AuthorizeGuideViewModel authorizeGuideViewModel = ((AuthorizeGuideService.AuthorizeGuideDialog) aCListenerS67S0100000_30.l0).viewModel;
            if (authorizeGuideViewModel != null) {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                pairArr[1] = TuplesKt.to("scene_type", authorizeGuideViewModel.b);
                if (Intrinsics.areEqual(authorizeGuideViewModel.j.getValue(), Boolean.TRUE)) {
                    str = "yes";
                } else {
                    str = "no";
                }
                pairArr[2] = TuplesKt.to("is_relation", str);
                iLiveLoggerLIZLLL.sendLog("authorize_button_submit_success", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
            }
            AuthorizeGuideViewModel authorizeGuideViewModel2 = ((AuthorizeGuideService.AuthorizeGuideDialog) aCListenerS67S0100000_30.l0).viewModel;
            if (authorizeGuideViewModel2 != null) {
                Boolean value = authorizeGuideViewModel2.l.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    if (Intrinsics.areEqual(authorizeGuideViewModel2.j.getValue(), bool)) {
                        strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1190a4);
                    } else {
                        strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1190a6);
                    }
                    if (strLJJIII2 != null) {
                        ToastUtil.centerToast(strLJJIII2);
                    }
                }
            }
        } else {
            AuthorizeGuideViewModel authorizeGuideViewModel3 = ((AuthorizeGuideService.AuthorizeGuideDialog) aCListenerS67S0100000_30.l0).viewModel;
            if (authorizeGuideViewModel3 != null) {
                Boolean value2 = authorizeGuideViewModel3.l.getValue();
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(value2, bool2)) {
                    Boolean value3 = authorizeGuideViewModel3.h.getValue();
                    Boolean bool3 = Boolean.FALSE;
                    if (Intrinsics.areEqual(value3, bool3) && Intrinsics.areEqual(authorizeGuideViewModel3.a, VcdAuthorizationSource.LINK_IN_ROOM.getSource())) {
                        if (Intrinsics.areEqual(authorizeGuideViewModel3.i.getValue(), bool2)) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1190b0);
                        } else {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1190ac);
                        }
                    } else if (Intrinsics.areEqual(authorizeGuideViewModel3.i.getValue(), bool3)) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1190a5);
                    }
                    if (strLJJIII != null) {
                        ToastUtil.centerToast(strLJJIII);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS67S0100000_30.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.aut7.AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$4", "com_bytedance_android_livesdk_authorize_AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        LiveMediaRecordActivity liveMediaRecordActivity = (LiveMediaRecordActivity) aCListenerS67S0100000_30.l0;
        final String videoPath = liveMediaRecordActivity.w;
        String simpleName = null;
        if (videoPath == null) {
            Intrinsics.throwUninitializedPropertyAccessException("savePath");
            videoPath = null;
        }
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        File file = new File(videoPath);
        if (file.exists()) {
            try {
                if (ParcelFileDescriptor.open(file, 268435456) != null) {
                    liveMediaRecordActivity.n = ProgressDialog.show(liveMediaRecordActivity, "视频上传", "视频上传中", true, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("uploadVideo,path:");
                    sb.append(videoPath);
                    sb.append(",uploadUrl:");
                    sb.append(liveMediaRecordActivity.r);
                    C1EWD.LIZJ(4, "LiveMediaRecordActivity", StringBuilderCache.release(sb));
                    liveMediaRecordActivity.p = Observable.create(new ObservableOnSubscribe() { // from class: X.02KK
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<File> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            emitter.onNext(new File(videoPath));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS463S0100000_30((Function1) new ALambdaS155S1100000_30(liveMediaRecordActivity, liveMediaRecordActivity.r, 25), 55)).map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(liveMediaRecordActivity, 1181), 55)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(liveMediaRecordActivity, 1182), 569), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(liveMediaRecordActivity, 1183), 569));
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMediaRecordActivity", "getParcelFileDescriptorFromPath", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS67S0100000_30.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.LiveMediaRecordActivity$initClickListener$5", "com_ss_android_ugc_aweme_live_LiveMediaRecordActivity$initClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        InterfaceC1616790s4A interfaceC1616790s4A;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        StartLiveViewModel startLiveViewModel = ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).mStartLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtKl1 = startLiveViewModel.Kl1()) != null && interfaceC1162204ZtKl1.getValue().intValue() == 0) {
            interfaceC1162204ZtKl1.setValue(6);
        }
        int i = C1447570nfE.LIZ[((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).mCurrentStatus.ordinal()];
        try {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        StartLiveEventViewModel startLiveEventViewModel = ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).mEventModel;
                        if (startLiveEventViewModel != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) startLiveEventViewModel.o.LIZ(startLiveEventViewModel, StartLiveEventViewModel.q[0])) != null) {
                            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
                        }
                        C910530Zh2.LIZLLL(1);
                        if (C1440830nUM.LIZJ()) {
                            ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).dismiss();
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    BetterCdnDialogFragment betterCdnDialogFragment = (BetterCdnDialogFragment) aCListenerS67S0100000_30.l0;
                    betterCdnDialogFragment.mCurrentStatus = TestStatus.START;
                    betterCdnDialogFragment.stopAll();
                    ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).initAllView();
                    Map<String, String> mapLIZIZ = C910530Zh2.LIZIZ();
                    mapLIZIZ.put("stop_type", String.valueOf(0));
                    C2359291HGy.LIZLLL().sendLog("live_take_nettesting_board_stop", mapLIZIZ, new Object[0]);
                }
            } else {
                BetterCdnDialogFragment betterCdnDialogFragment2 = (BetterCdnDialogFragment) aCListenerS67S0100000_30.l0;
                betterCdnDialogFragment2.mForceStopTest = false;
                if (betterCdnDialogFragment2.mCurrentStatus == TestStatus.START) {
                    C2359291HGy.LIZLLL().sendLog("live_take_nettest_board_click", C910530Zh2.LIZIZ(), new Object[0]);
                } else {
                    if (betterCdnDialogFragment2.isCdnUnTestable()) {
                        ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).dismiss();
                        if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(aCListenerS67S0100000_30.toString());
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
                            return;
                        }
                        return;
                    }
                    C910530Zh2.LIZLLL(0);
                }
                BetterCdnDialogFragment betterCdnDialogFragment3 = (BetterCdnDialogFragment) aCListenerS67S0100000_30.l0;
                TestStatus testStatus = TestStatus.LOADING;
                betterCdnDialogFragment3.mCurrentStatus = testStatus;
                betterCdnDialogFragment3.mTestGroupNum = 1;
                betterCdnDialogFragment3.mNullUrlNum = 1;
                betterCdnDialogFragment3.mUnreachableServerNum = 1;
                betterCdnDialogFragment3.switchToTestLoadingUi();
                BetterCdnDialogFragment betterCdnDialogFragment4 = (BetterCdnDialogFragment) aCListenerS67S0100000_30.l0;
                betterCdnDialogFragment4.refreshItemUiByStatus(betterCdnDialogFragment4.mSpeedTestUiGroupList, betterCdnDialogFragment4.mTestGroupNum, testStatus);
                ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).getPrePushStreamTestUrl();
                if (C1446170ncy.LIZIZ() && ((BetterCdnDialogFragment) aCListenerS67S0100000_30.l0).mLiveMode == LiveMode.VIDEO) {
                    if (C1446170ncy.LIZIZ()) {
                        Lazy lazy = VideoProbeTraceUtil.LIZ;
                        VideoProbeTraceUtil.LJ(VideoProbeTraceUtil.StatusCode.RELEASE_BY_CDN, new JSONObject());
                    }
                    VideoBWProbeContext videoBWProbeContext = (VideoBWProbeContext) C183P.LJFF(VideoBWProbeContext.class);
                    if (videoBWProbeContext != null) {
                        videoBWProbeContext.release();
                    }
                }
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.BetterCdnDialogFragment$mOnClickListener$1", "com_bytedance_android_live_broadcast_widget_BetterCdnDialogFragment$mOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        BetterCdnDialogFragment betterCdnDialogFragment5 = (BetterCdnDialogFragment) aCListenerS67S0100000_30.l0;
        betterCdnDialogFragment5.refreshButtonUi(betterCdnDialogFragment5.mCurrentStatus);
    }

    public static void LIZ$8(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        String simpleName;
        String reportDesc;
        String reportDesc2;
        String strLIZ;
        String reportDesc3;
        ReportSubmitControl reportSubmitControl = ((OpenGameReportSubmitDialog) aCListenerS67S0100000_30.l0).submitControl;
        if (reportSubmitControl != null) {
            HashMap map = new HashMap();
            map.put("user_id", String.valueOf(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString()));
            map.put("room_id", "-1L");
            map.put("program_id", reportSubmitControl.LIZJ);
            map.put("program_name", reportSubmitControl.LIZLLL);
            map.put("user_type", "anchor");
            map.put(MiPushCommandMessage.KEY_REASON, reportSubmitControl.LIZIZ.LIZIZ);
            InterfaceC1459190nxy interfaceC1459190nxy = reportSubmitControl.LJFF;
            String str = "";
            if (interfaceC1459190nxy == null || (reportDesc = interfaceC1459190nxy.getReportDesc()) == null) {
                reportDesc = "";
            }
            map.put("detail", reportDesc);
            C2359291HGy.LIZLLL().sendLog("livesdk_open_platform_report_submit", map, new Object[0]);
            HashMap map2 = new HashMap();
            map2.put("user_id", String.valueOf(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString()));
            map2.put("room_id", "-1L");
            map2.put("program_id", reportSubmitControl.LIZJ);
            map2.put("program_name", reportSubmitControl.LIZLLL);
            map2.put("user_type", "anchor");
            map2.put("submit_status", ProfileManager.VERSION);
            map2.put("submit_reason", reportSubmitControl.LIZIZ.LIZIZ);
            InterfaceC1459190nxy interfaceC1459190nxy2 = reportSubmitControl.LJFF;
            if (interfaceC1459190nxy2 == null || (reportDesc2 = interfaceC1459190nxy2.getReportDesc()) == null) {
                reportDesc2 = "";
            }
            map2.put("detail", reportDesc2);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_small_program_more_panel_report_click", map2, new Object[0]);
            JSONArray jSONArray = new JSONArray();
            UploadResult uploadResult = reportSubmitControl.LJII;
            if (uploadResult != null) {
                strLIZ = uploadResult.LIZ();
            } else {
                strLIZ = null;
            }
            jSONArray.put(strLIZ);
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            GameReportApi gameReportApi = (GameReportApi) C1458540nwv.LIZ().LIZ(GameReportApi.class);
            String str2 = reportSubmitControl.LIZJ;
            String strValueOf = String.valueOf(reportSubmitControl.LIZIZ.LIZ);
            InterfaceC1459190nxy interfaceC1459190nxy3 = reportSubmitControl.LJFF;
            if (interfaceC1459190nxy3 != null && (reportDesc3 = interfaceC1459190nxy3.getReportDesc()) != null) {
                str = reportDesc3;
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            gameReportApi.submitReportBaseInfoRequest(str2, strValueOf, str, string, 0L, reportSubmitControl.LIZIZ.LIZIZ, Boolean.TRUE, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(reportSubmitControl, 534), 239), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(reportSubmitControl, 535), 239));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS67S0100000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.con7.out_report.OpenGameReportSubmitDialog$onCreate$3", "com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$62(ACListenerS67S0100000_30 aCListenerS67S0100000_30, View view) {
        C1416260mqj c1416260mqj = (C1416260mqj) aCListenerS67S0100000_30.l0;
        c1416260mqj.getClass();
        HashMap map = new HashMap();
        map.put("request_page", c1416260mqj.g);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_name_certification_submit", map, C274780Aj3.class, Room.class);
        String string = c1416260mqj.c.getText().toString();
        if (TextUtils.isEmpty(string)) {
            ToastUtil.centerToast(R.string.__res_0x7f1193ba);
            return;
        }
        String string2 = c1416260mqj.d.getText().toString();
        if (TextUtils.isEmpty(string2)) {
            ToastUtil.centerToast(R.string.__res_0x7f1193b7);
            return;
        }
        FragmentActivity activity = c1416260mqj.getActivity();
        if (activity != null && !activity.isFinishing()) {
            if (c1416260mqj.f == null) {
                c1416260mqj.f = new LiveLoadingDialog(c1416260mqj.getActivity());
            }
            c1416260mqj.f.setCancelable(false);
            c1416260mqj.f.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c1416260mqj.f);
        }
        if (TextUtils.equals("consume_certifi", c1416260mqj.j)) {
            HashMap map2 = new HashMap();
            map2.put("cert_name", string);
            map2.put("cert_id", string2);
            Observable<C941030aUE<CertificationSubmit>> certificationVerify = ((VerifyApi) LiveClient.get().getService(VerifyApi.class)).getCertificationVerify(map2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) certificationVerify.compose(new C945080aal()).as(C1634230sWI.LIZLLL(c1416260mqj))).LIZJ(new AConsumerS117S0100000_30(c1416260mqj, 574), new AConsumerS117S0100000_30(c1416260mqj, 575));
            return;
        }
        ZhimaVerifyApi zhimaVerifyApi = (ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class);
        Map<String, String> mapLIZIZ = IdentityVerifyUtil.LIZIZ(IdentityVerifyUtil.LJFF(), view.getContext());
        HashMap map3 = (HashMap) mapLIZIZ;
        map3.put("real_name", string);
        map3.put("cert_id", string2);
        map3.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
        Observable<C941030aUE<CertificationSubmit>> certificationCommonSubmit = zhimaVerifyApi.getCertificationCommonSubmit(mapLIZIZ);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        ((InterfaceC918970Zue) certificationCommonSubmit.compose(new C945080aal()).as(C1634230sWI.LIZLLL(c1416260mqj))).LIZJ(new AConsumerS28S2100000_30(c1416260mqj, string, string2, 2), new AConsumerS117S0100000_30(c1416260mqj, 575));
    }
}
