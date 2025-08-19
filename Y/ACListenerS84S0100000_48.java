package Y;

import O.O;
import X.AbstractViewOnClickListenerC2252161Cyh;
import X.AnonymousClass0528;
import X.C057X;
import X.C0FEA;
import X.C0FXT;
import X.C0LKR;
import X.C0XNL;
import X.C116P;
import X.C1344910kze;
import X.C1373505Ja;
import X.C1382170lxk;
import X.C1489205lX;
import X.C1511300pK1;
import X.C1656140t5d;
import X.C1723450uqC;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1740710vI2;
import X.C1741630vJW;
import X.C1744080vNT;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1844710xzm;
import X.C1854550yFe;
import X.C1865790yXm;
import X.C1DDK;
import X.C1DDL;
import X.C1DDM;
import X.C1DDO;
import X.C1DDQ;
import X.C1DXP;
import X.C1DXQ;
import X.C20300514Oq;
import X.C2238431CcY;
import X.C2238841CdD;
import X.C2239531CeK;
import X.C2246721Cpv;
import X.C2247201Cqh;
import X.C2247371Cqy;
import X.C2247561CrH;
import X.C2247571CrI;
import X.C2247641CrP;
import X.C2248461Csj;
import X.C2249621Cub;
import X.C2249631Cuc;
import X.C2251901CyH;
import X.C2262271DZu;
import X.C2262291DZw;
import X.C2341301Ge5;
import X.C2341311Ge6;
import X.C2341321Ge7;
import X.C2341331Ge8;
import X.C2343081Ggx;
import X.C2343091Ggy;
import X.C2343101Ggz;
import X.C2343141Gh3;
import X.C2343151Gh4;
import X.C2343331GhM;
import X.C2343341GhN;
import X.C559630LqQ;
import X.C571090MLg;
import X.C576790Md0;
import X.C763260Tq5;
import X.C857530Xdk;
import X.C904430ZTi;
import X.InterfaceC1344650kzE;
import X.InterfaceC1866230yYU;
import X.InterfaceC19498211Ab;
import X.InterfaceC205053155k;
import X.InterfaceC2238241CcF;
import X.InterfaceC2238801Cd9;
import X.InterfaceC2238831CdC;
import X.InterfaceC2251081Cwx;
import X.ViewOnClickListenerC2244461CmH;
import X.ViewOnClickListenerC2244471CmI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.PanelType;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.common.utils.UExKt;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.autoretry.CancelPublishDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiComposeActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogEvent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoublePermissionSettingDialog;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.LiveAnnouncementStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeSocialInnerPushWidget;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.PublishCommonDialogFragment;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class ACListenerS84S0100000_48 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$17(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((PrivacyPolicyDialog) aCListenerS84S0100000_48.l0).lambda$showDetainment$9(view);
    }

    public static final void onClick$18(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((PrivacyPolicyDialog) aCListenerS84S0100000_48.l0).lambda$showDetainment$10(view);
    }

    public static final void onClick$19(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((PrivacyPolicyDialog) aCListenerS84S0100000_48.l0).lambda$showDetainment$11(view);
    }

    public static final void onClick$20(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((PrivacyPolicyDialog) aCListenerS84S0100000_48.l0).lambda$showDetainment$12(view);
    }

    public static final void onClick$21(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((PrivacyPolicyDialog) aCListenerS84S0100000_48.l0).lambda$onCreate$7(view);
    }

    public static final void onClick$22(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((PrivacyPolicyDialog) aCListenerS84S0100000_48.l0).lambda$showRejectable1$8(view);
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
        }
    }

    public static final void onClick$24(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((HeaderDetailActivity) aCListenerS84S0100000_48.l0).onBackPressed();
    }

    public static final void onClick$25(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((HeaderDetailActivity) aCListenerS84S0100000_48.l0).n4();
    }

    public static final void onClick$26(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((HeaderDetailActivity) aCListenerS84S0100000_48.l0).d4();
    }

    public static final void onClick$29(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((DouYinSettingNewVersionActivity) aCListenerS84S0100000_48.l0).V4();
    }

    public static final void onClick$30(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((AbstractViewOnClickListenerC2252161Cyh) aCListenerS84S0100000_48.l0).onVersionClick(view);
    }

    public static final void onClick$31(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((AbstractViewOnClickListenerC2252161Cyh) aCListenerS84S0100000_48.l0).onUserInfoClick(view);
    }

    public static final void onClick$33(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((C1DXP) aCListenerS84S0100000_48.l0).x2(view);
    }

    public static final void onClick$36(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ((C1DXQ) aCListenerS84S0100000_48.l0).r2(view);
    }

    public ACListenerS84S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$34(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        C2262271DZu c2262271DZu = (C2262271DZu) aCListenerS84S0100000_48.l0;
        int i = C2262271DZu.v1;
        c2262271DZu.tryRefreshList();
    }

    public static final void onClick$35(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        C2262271DZu c2262271DZu = (C2262271DZu) aCListenerS84S0100000_48.l0;
        int i = C2262271DZu.v1;
        c2262271DZu.tryRefreshList();
    }

    public static final void onClick$37(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        C2262291DZw c2262291DZw = (C2262291DZw) aCListenerS84S0100000_48.l0;
        int i = C2262291DZw.U;
        c2262291DZw.tryRefreshList();
    }

    public static final void onClick$0(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$0(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$1(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$1(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$10(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$10(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$11(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$11(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$12(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$12(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$13(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$13(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$14(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$14(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$15(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$15(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$16(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$16(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$2(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$2(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$23(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$17(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$28(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aCListenerS84S0100000_48.l0;
        settingCommonProtocolActivity.getClass();
        SmartRouter.buildRoute(settingCommonProtocolActivity, "//setting/pip").open();
    }

    public static final void onClick$3(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$3(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$32(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$18(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$4(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$4(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$40(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$19(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$43(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        C2251901CyH c2251901CyH = (C2251901CyH) aCListenerS84S0100000_48.l0;
        InterfaceC1344650kzE interfaceC1344650kzE = c2251901CyH.c.g;
        if (interfaceC1344650kzE != null) {
            interfaceC1344650kzE.loadMore();
        }
        C1344910kze c1344910kze = c2251901CyH.a;
        if (c1344910kze != null) {
            c1344910kze.c = false;
        }
    }

    public static final void onClick$5(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$5(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$6(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$6(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$7(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$7(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$8(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$8(aCListenerS84S0100000_48, view);
        }
    }

    public static final void onClick$9(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS84S0100000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS84S0100000_48.class.getName());
            LIZ$9(aCListenerS84S0100000_48, view);
        }
    }

    public static void LIZ$4(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        String simpleName;
        MutableLiveData<DialogEvent> mutableLiveData;
        C763260Tq5 c763260Tq5;
        InterfaceC2238241CcF interfaceC2238241CcF;
        C1656140t5d c1656140t5d = ((C2248461Csj) aCListenerS84S0100000_48.l0).c;
        if (c1656140t5d != null && (c763260Tq5 = c1656140t5d.b) != null && (interfaceC2238241CcF = c763260Tq5.LJIJI) != null) {
            interfaceC2238241CcF.onCancel();
        }
        C2238431CcY c2238431CcY = ((C2248461Csj) aCListenerS84S0100000_48.l0).f;
        if (c2238431CcY != null && (mutableLiveData = c2238431CcY.b) != null) {
            mutableLiveData.postValue(DialogEvent.HIDE_CANCEL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.edi41.q.QuickShareTitlePresenter$initView$1", "com_ss_android_ugc_aweme_forward_editdialog_quick_QuickShareTitlePresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$27(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aCListenerS84S0100000_48.l0;
        headerDetailActivity.getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(headerDetailActivity, "//tools/ai_creation/profile/portrait");
        if (headerDetailActivity.b1 != null) {
            smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
            smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) headerDetailActivity.V0);
            smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) headerDetailActivity.b1);
            smartRouteBuildRoute.withParam("enter_timestamp", System.currentTimeMillis());
        } else if (headerDetailActivity.V0 != null) {
            smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
            smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) headerDetailActivity.V0);
            smartRouteBuildRoute.withParam("enter_timestamp", System.currentTimeMillis());
        }
        smartRouteBuildRoute.open();
    }

    public static void LIZ$0(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        aCListenerS84S0100000_48.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            int id = view.getId();
            if (id == R.id.ly7) {
                ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).switchToVoiceInput();
                ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).currentMode = PanelType.VOICE;
            } else if (id == R.id.jec) {
                ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).switchToTextInput();
                ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).currentMode = PanelType.SoftKeyBoard;
            } else {
                FormatLiveInputUI formatLiveInputUI = (FormatLiveInputUI) aCListenerS84S0100000_48.l0;
                if (formatLiveInputUI.currentMode == PanelType.SoftKeyBoard) {
                    IFormatLiveConvContentPlayerApi playerApi = formatLiveInputUI.getPlayerApi();
                    if (playerApi != null) {
                        playerApi.dismissVolatileComponent();
                    }
                    ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).showInputDialog();
                    FormatLiveLogServiceLogic logServiceLogic = ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).getLogServiceLogic();
                    if (logServiceLogic != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("input_content_type", ((FormatLiveInputUI) aCListenerS84S0100000_48.l0).currentMode.getTypeName());
                        logServiceLogic.LJIIZILJ("avatar_live_click_input", linkedHashMap);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS84S0100000_48.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.inp.FormatLiveInputUI$onViewCreated$clickListener$1", "com_bytedance_android_format_live_rips_interaction_cleanscreen_input_FormatLiveInputUI$onViewCreated$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        FragmentActivity fragmentActivity;
        C2343141Gh3 c2343141Gh3LIZ;
        ((C2343081Ggx) aCListenerS84S0100000_48.l0).p.LIZ();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((C2343081Ggx) aCListenerS84S0100000_48.l0).a);
        String simpleName = null;
        if (liveLocalLifeViewModelLIZ != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
            C2343081Ggx c2343081Ggx = (C2343081Ggx) aCListenerS84S0100000_48.l0;
            Activity activity = c2343081Ggx.f4914m;
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            C2341321Ge7 c2341321Ge7LJIIJ = c2343081Ggx.LJIIJ();
            if (c2341321Ge7LJIIJ != null) {
                c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ();
            } else {
                c2343141Gh3LIZ = null;
            }
            liveLocalLifeCardTrackerGl1.LJ(fragmentActivity, c2343141Gh3LIZ, ((C2343081Ggx) aCListenerS84S0100000_48.l0).LJIILIIL(), ((C2343081Ggx) aCListenerS84S0100000_48.l0).LJJII(), ((C2343081Ggx) aCListenerS84S0100000_48.l0).LJIILLIIL());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.car.LiveLocalLifeCard$initView$1", "com_bytedance_locallife_live_card_LiveLocalLifeCard$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws NumberFormatException {
        ShareLiveContent shareLiveContent;
        String roomOwnerId;
        String str;
        BaseContent baseContent = ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).C1;
        String simpleName = null;
        if ((baseContent instanceof ShareLiveContent) && (shareLiveContent = (ShareLiveContent) baseContent) != null && (roomOwnerId = shareLiveContent.getRoomOwnerId()) != null) {
            long j = Long.parseLong(roomOwnerId);
            C1489205lX c1489205lXLJJLJ = LiveOuterService.LLLLLLIL().LJJLJ();
            Context context = ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ShareLiveViewHolder shareLiveViewHolder = (ShareLiveViewHolder) aCListenerS84S0100000_48.l0;
            long j2 = shareLiveViewHolder.P5;
            ChatRoomLiveStateManager chatRoomLiveStateManager = shareLiveViewHolder.R5;
            if (chatRoomLiveStateManager != null && ConversationExtKt.LLD(C1723450uqC.LIZ().LJII(chatRoomLiveStateManager.b))) {
                str = "fansgroup";
            } else {
                str = "im_other";
            }
            C2239531CeK callback = (C2239531CeK) ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).Q5.getValue();
            c1489205lXLJJLJ.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            ILiveService service = Live.getService();
            if (service != null) {
                service.showNotificationSettingBottomDialog(context, j2, String.valueOf(j), str, callback);
            }
            Context context2 = ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C576790Md0.LJIIIZ(((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).Z2(), context2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.l.ShareLiveViewHolder$setOnClickListeners$4", "com_ss_android_ugc_aweme_im_sdk_chat_refactor_vh_live_ShareLiveViewHolder$setOnClickListeners$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        C2343101Ggz c2343101GgzGl1;
        FragmentActivity fragmentActivity;
        C2343151Gh4 c2343151Gh4LIZ;
        ((C2343091Ggy) aCListenerS84S0100000_48.l0).p.LIZ();
        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((C2343091Ggy) aCListenerS84S0100000_48.l0).a);
        String simpleName = null;
        if (liveLocalLifeViewModelLIZ != null && (c2343101GgzGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
            C2343091Ggy c2343091Ggy = (C2343091Ggy) aCListenerS84S0100000_48.l0;
            Activity activity = c2343091Ggy.f4918m;
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            C2341331Ge8 c2341331Ge8LJIIJ = c2343091Ggy.LJIIJ();
            if (c2341331Ge8LJIIJ != null) {
                c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ();
            } else {
                c2343151Gh4LIZ = null;
            }
            c2343101GgzGl1.LJ(fragmentActivity, c2343151Gh4LIZ, ((C2343091Ggy) aCListenerS84S0100000_48.l0).LJIILIIL(), ((C2343091Ggy) aCListenerS84S0100000_48.l0).LJJII(), ((C2343091Ggy) aCListenerS84S0100000_48.l0).LJIILLIIL());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.LiveLocalLifeCard$initView$1", "com_ss_android_ugc_aweme_live_card_LiveLocalLifeCard$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        C2343101Ggz c2343101GgzGl1;
        FragmentActivity fragmentActivity;
        C2343151Gh4 c2343151Gh4LIZ;
        C2341311Ge6 c2341311Ge6;
        aCListenerS84S0100000_48.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((C2343091Ggy) aCListenerS84S0100000_48.l0).a);
            if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
                HashMap map = new HashMap();
                map.put("module_name", "life_info_card");
                InterfaceC2238801Cd9 interfaceC2238801Cd9 = ((C2343091Ggy) aCListenerS84S0100000_48.l0).d;
                if (interfaceC2238801Cd9 != null) {
                    interfaceC2238801Cd9.sendLogger("livesdk_preview_guide_click", map);
                }
            }
            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(((C2343091Ggy) aCListenerS84S0100000_48.l0).a);
            if (liveLocalLifeViewModelLIZ2 != null && (c2343101GgzGl1 = liveLocalLifeViewModelLIZ2.gl1()) != null) {
                C2343091Ggy c2343091Ggy = (C2343091Ggy) aCListenerS84S0100000_48.l0;
                Activity activity = c2343091Ggy.f4918m;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                C2341331Ge8 c2341331Ge8LJIIJ = c2343091Ggy.LJIIJ();
                if (c2341331Ge8LJIIJ != null) {
                    c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ();
                } else {
                    c2343151Gh4LIZ = null;
                }
                C2343091Ggy c2343091Ggy2 = (C2343091Ggy) aCListenerS84S0100000_48.l0;
                IRoomState iRoomState = c2343091Ggy2.o;
                boolean zLJIILIIL = c2343091Ggy2.LJIILIIL();
                Map<String, String> mapLJJII = ((C2343091Ggy) aCListenerS84S0100000_48.l0).LJJII();
                boolean zLJIILLIIL = ((C2343091Ggy) aCListenerS84S0100000_48.l0).LJIILLIIL();
                C2343091Ggy c2343091Ggy3 = (C2343091Ggy) aCListenerS84S0100000_48.l0;
                LinearLayout linearLayout = c2343091Ggy3.q;
                C2343341GhN c2343341GhN = c2343091Ggy3.n;
                if (c2343341GhN != null) {
                    c2341311Ge6 = c2343341GhN.LIZJ;
                } else {
                    c2341311Ge6 = null;
                }
                c2343101GgzGl1.LIZLLL("card", fragmentActivity, c2343151Gh4LIZ, iRoomState, zLJIILIIL, mapLJJII, zLJIILLIIL, linearLayout, c2341311Ge6);
            }
            ((C2343091Ggy) aCListenerS84S0100000_48.l0).LJIJ("native", null, true);
            C2238841CdD.LIZ(new C20300514Oq("live_life_card_click"));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.LiveLocalLifeCard$initView$2", "com_ss_android_ugc_aweme_live_card_LiveLocalLifeCard$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        String simpleName;
        PublishCommonDialogFragment publishCommonDialogFragment = (PublishCommonDialogFragment) aCListenerS84S0100000_48.l0;
        if (publishCommonDialogFragment.f12350m != null) {
            IPublishCommonDialogCallback iPublishCommonDialogCallback = publishCommonDialogFragment.p;
            if (iPublishCommonDialogCallback != null) {
                iPublishCommonDialogCallback.onProgressViewClick();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            PublishCommonDialogFragment publishCommonDialogFragment2 = (PublishCommonDialogFragment) aCListenerS84S0100000_48.l0;
            long j = jCurrentTimeMillis - publishCommonDialogFragment2.v;
            if (publishCommonDialogFragment2.o == null) {
                publishCommonDialogFragment2.o = CancelPublishDialog.get(PublishScheduler.getFirstNotPreviewPublishId());
            }
            ((PublishCommonDialogFragment) aCListenerS84S0100000_48.l0).w.postDelayed(new ARunnableS384S0100000_48(aCListenerS84S0100000_48, 23), 500L);
            AutoRetryMob.LIZLLL(j, ((PublishCommonDialogFragment) aCListenerS84S0100000_48.l0).f12350m);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.PublishCommonDialogFragment$1", "com_ss_android_ugc_aweme_shortvideo_PublishCommonDialogFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        FragmentActivity fragmentActivity;
        C2343141Gh3 c2343141Gh3LIZ;
        C2341301Ge5 c2341301Ge5;
        aCListenerS84S0100000_48.getClass();
        String simpleName = null;
        if (!AnonymousClass0528.LIZ(view)) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((C2343081Ggx) aCListenerS84S0100000_48.l0).a);
            if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
                HashMap map = new HashMap();
                map.put("module_name", "life_info_card");
                InterfaceC2238831CdC interfaceC2238831CdC = ((C2343081Ggx) aCListenerS84S0100000_48.l0).d;
                if (interfaceC2238831CdC != null) {
                    interfaceC2238831CdC.sendLogger("livesdk_preview_guide_click", map);
                }
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(((C2343081Ggx) aCListenerS84S0100000_48.l0).a);
            if (liveLocalLifeViewModelLIZ2 != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ2.gl1()) != null) {
                C2343081Ggx c2343081Ggx = (C2343081Ggx) aCListenerS84S0100000_48.l0;
                Activity activity = c2343081Ggx.f4914m;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                C2341321Ge7 c2341321Ge7LJIIJ = c2343081Ggx.LJIIJ();
                if (c2341321Ge7LJIIJ != null) {
                    c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ();
                } else {
                    c2343141Gh3LIZ = null;
                }
                C2343081Ggx c2343081Ggx2 = (C2343081Ggx) aCListenerS84S0100000_48.l0;
                IRoomState iRoomState = c2343081Ggx2.o;
                boolean zLJIILIIL = c2343081Ggx2.LJIILIIL();
                Map<String, String> mapLJJII = ((C2343081Ggx) aCListenerS84S0100000_48.l0).LJJII();
                boolean zLJIILLIIL = ((C2343081Ggx) aCListenerS84S0100000_48.l0).LJIILLIIL();
                C2343081Ggx c2343081Ggx3 = (C2343081Ggx) aCListenerS84S0100000_48.l0;
                LinearLayout linearLayout = c2343081Ggx3.q;
                C2343331GhM c2343331GhM = c2343081Ggx3.n;
                if (c2343331GhM != null) {
                    c2341301Ge5 = c2343331GhM.LIZJ;
                } else {
                    c2341301Ge5 = null;
                }
                liveLocalLifeCardTrackerGl1.LIZLLL("card", fragmentActivity, c2343141Gh3LIZ, iRoomState, zLJIILIIL, mapLJJII, zLJIILLIIL, linearLayout, c2341301Ge5);
            }
            ((C2343081Ggx) aCListenerS84S0100000_48.l0).LJIJ("native", null, true);
            HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_card_click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.car.LiveLocalLifeCard$initView$2", "com_bytedance_locallife_live_card_LiveLocalLifeCard$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws NumberFormatException {
        ShareLiveContent shareLiveContent;
        String roomOwnerId;
        String str;
        BaseContent baseContent = ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).C1;
        String simpleName = null;
        if ((baseContent instanceof ShareLiveContent) && (shareLiveContent = (ShareLiveContent) baseContent) != null && (roomOwnerId = shareLiveContent.getRoomOwnerId()) != null) {
            long j = Long.parseLong(roomOwnerId);
            C1489205lX c1489205lXLJJLJ = LiveOuterService.LLLLLLIL().LJJLJ();
            Context context = ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ShareLiveViewHolder shareLiveViewHolder = (ShareLiveViewHolder) aCListenerS84S0100000_48.l0;
            long j2 = shareLiveViewHolder.P5;
            ChatRoomLiveStateManager chatRoomLiveStateManager = shareLiveViewHolder.R5;
            if (chatRoomLiveStateManager != null && ConversationExtKt.LLD(C1723450uqC.LIZ().LJII(chatRoomLiveStateManager.b))) {
                str = "fansgroup";
            } else {
                str = "im_other";
            }
            C2239531CeK callback = (C2239531CeK) ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).Q5.getValue();
            c1489205lXLJJLJ.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            ILiveService service = Live.getService();
            if (service != null) {
                service.showNotificationSettingBottomDialog(context, j2, String.valueOf(j), str, callback);
            }
            Context context2 = ((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C576790Md0.LJIIIZ(((ShareLiveViewHolder) aCListenerS84S0100000_48.l0).Z2(), context2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.l.ShareLiveViewHolder$setOnClickListeners$3", "com_ss_android_ugc_aweme_im_sdk_chat_refactor_vh_live_ShareLiveViewHolder$setOnClickListeners$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$38(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        int followStatus;
        ViewOnClickListenerC2244471CmI viewOnClickListenerC2244471CmI = (ViewOnClickListenerC2244471CmI) aCListenerS84S0100000_48.l0;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC2244471CmI.e, "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", "share_game");
        smartRouteBuildRoute.withParam("uid", viewOnClickListenerC2244471CmI.h);
        smartRouteBuildRoute.withParam("sec_user_id", viewOnClickListenerC2244471CmI.i);
        try {
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId()));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.sha.vie6.gam41", "lam65pro41", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("BdpCustomRouterServiceImpl", O.C("RouterService_extension open error:", MiniGameAppInfoUtil.getInstance().getAppId()));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "mp_share_page");
        eventMapBuilderNewBuilder.appendParam("to_user_id", viewOnClickListenerC2244471CmI.h);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
        IMUser iMUser = viewOnClickListenerC2244471CmI.g;
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "lambda$openProfile$0", "(Landroid/view/View;)V", "0");
    }

    public static final void onClick$39(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        int followStatus;
        ViewOnClickListenerC2244471CmI viewOnClickListenerC2244471CmI = (ViewOnClickListenerC2244471CmI) aCListenerS84S0100000_48.l0;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC2244471CmI.e, "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", "share_game");
        smartRouteBuildRoute.withParam("uid", viewOnClickListenerC2244471CmI.h);
        smartRouteBuildRoute.withParam("sec_user_id", viewOnClickListenerC2244471CmI.i);
        try {
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId()));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.sha.vie6.gam41", "lam65pro40", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("BdpCustomRouterServiceImpl", O.C("RouterService_extension open error:", MiniGameAppInfoUtil.getInstance().getAppId()));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "mp_share_page");
        eventMapBuilderNewBuilder.appendParam("to_user_id", viewOnClickListenerC2244471CmI.h);
        IMUser iMUser = viewOnClickListenerC2244471CmI.g;
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "lambda$openProfile$1", "(Landroid/view/View;)V", "0");
    }

    public static final void onClick$41(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        int followStatus;
        ViewOnClickListenerC2244461CmH viewOnClickListenerC2244461CmH = (ViewOnClickListenerC2244461CmH) aCListenerS84S0100000_48.l0;
        viewOnClickListenerC2244461CmH.getClass();
        try {
            SharePackage sharePackage = viewOnClickListenerC2244461CmH.j;
            String string = "";
            if (sharePackage != null) {
                string = sharePackage.getExtras().getString(Constants.APP_ID, "");
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC2244461CmH.e, "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "share_game");
            smartRouteBuildRoute.withParam("uid", viewOnClickListenerC2244461CmH.h);
            smartRouteBuildRoute.withParam("sec_user_id", viewOnClickListenerC2244461CmH.i);
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroGame, string));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.sha.vie6.gam41", "lam65pro41", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("GameShareViewHolder", "openProfile1:RouterService#open occurred ofg exception! err=" + e);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "mp_share_page");
        eventMapBuilderNewBuilder.appendParam("to_user_id", viewOnClickListenerC2244461CmH.h);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
        IMUser iMUser = viewOnClickListenerC2244461CmH.g;
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.viewHolder.GameShareViewHolder", "lambda$openProfile$0", "(Landroid/view/View;)V", "0");
    }

    public static final void onClick$42(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        int followStatus;
        ViewOnClickListenerC2244461CmH viewOnClickListenerC2244461CmH = (ViewOnClickListenerC2244461CmH) aCListenerS84S0100000_48.l0;
        SharePackage sharePackage = viewOnClickListenerC2244461CmH.j;
        String string = "";
        if (sharePackage != null) {
            string = sharePackage.getExtras().getString(Constants.APP_ID, "");
        }
        try {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC2244461CmH.e, "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "share_game");
            smartRouteBuildRoute.withParam("uid", viewOnClickListenerC2244461CmH.h);
            smartRouteBuildRoute.withParam("sec_user_id", viewOnClickListenerC2244461CmH.i);
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroGame, string));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.sha.vie6.gam41", "lam65pro40", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("GameShareViewHolder", "openProfile2:RouterService#open occurred ofg exception! err=" + e);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "mp_share_page");
        eventMapBuilderNewBuilder.appendParam("to_user_id", viewOnClickListenerC2244461CmH.h);
        IMUser iMUser = viewOnClickListenerC2244461CmH.g;
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.viewHolder.GameShareViewHolder", "lambda$openProfile$1", "(Landroid/view/View;)V", "0");
    }

    public static void LIZ$11(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        String uid;
        String uid2;
        String uid3;
        aCListenerS84S0100000_48.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ(view, 800L)) {
            C057X c057x = ((C2247201Cqh) aCListenerS84S0100000_48.l0).C;
            if (c057x != null) {
                c057x.LIZ();
            }
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            C2247371Cqy.LJJI("点击打招呼按钮");
            C2247201Cqh c2247201Cqh = (C2247201Cqh) aCListenerS84S0100000_48.l0;
            if (!c2247201Cqh.n) {
                EntryLightInteractionConf entryLightInteractionConf = c2247201Cqh.y;
                if (entryLightInteractionConf != null) {
                    User user = c2247201Cqh.f4668t;
                    if (user != null && (uid3 = user.getUid()) != null) {
                        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                        C1735060v8v c1735060v8v = new C1735060v8v();
                        c1735060v8v.LJFF(entryLightInteractionConf);
                        c1735060v8v.LJIILIIL(uid3);
                        c1735060v8v.LJI(new C1734970v8m("click_hello_card", c2247201Cqh.A, 4));
                        c1735060v8v.LJII(new C1382170lxk(false, 2));
                        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                        Intrinsics.checkNotNull(view);
                        C1744080vNT.LJI(view, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                        lightInteractionService.LIZJ(c1735050v8uLIZ);
                    }
                    DuxToast.showText(c2247201Cqh.getContext(), C0FEA.LIZ(R.string.__res_0x7f111b21));
                    c2247201Cqh.n = true;
                    c2247201Cqh.LJIILJJIL();
                }
                User user2 = ((C2247201Cqh) aCListenerS84S0100000_48.l0).f4668t;
                if (user2 != null && (uid2 = user2.getUid()) != null) {
                    C2247371Cqy.LJIJI(((C2247201Cqh) aCListenerS84S0100000_48.l0).A, uid2, "click_hello", "0");
                }
            } else {
                User user3 = c2247201Cqh.f4668t;
                if (user3 != null && (uid = user3.getUid()) != null) {
                    C2247201Cqh c2247201Cqh2 = (C2247201Cqh) aCListenerS84S0100000_48.l0;
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    Context context = c2247201Cqh2.getContext();
                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                    c0lkr.LIZIZ = uid;
                    c0lkr.LJI = "hello_card_quickchat";
                    c0lkr.LJII = "click_hello_card";
                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                    businessExtra.setNeedHalfScreen(true);
                    businessExtra.setEnterFromForEnterMob(c2247201Cqh2.A);
                    c0lkr.LJIIIIZZ = businessExtra;
                    iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                }
            }
            ViewTreeObserver viewTreeObserver = ((C2247201Cqh) aCListenerS84S0100000_48.l0).getViewTreeObserver();
            final C2247201Cqh c2247201Cqh3 = (C2247201Cqh) aCListenerS84S0100000_48.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Cnm
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (c2247201Cqh3.i.getMeasuredHeight() <= 0) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c2247201Cqh3.getViewTreeObserver(), this);
                    C2247201Cqh c2247201Cqh4 = c2247201Cqh3;
                    View view2 = c2247201Cqh4.i;
                    Intrinsics.checkNotNullExpressionValue(view2, "access$getMIMGreetSendBtnContainer$p(...)");
                    c2247201Cqh4.LIZLLL(view2);
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedFamiliarIMGreetSingleCardView$initIMGreetBtn$2", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedFamiliarIMGreetSingleCardView$initIMGreetBtn$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        SocialNotificationContent socialNotificationContent;
        String fromUserId;
        String fromUserId2;
        String fromUserId3;
        String fromSecUid;
        String fromUserId4;
        String fromSecUid2;
        String fromUserId5;
        aCListenerS84S0100000_48.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            CharSequence text = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mPushActionTv.getText();
            if (Intrinsics.areEqual(text, C0FEA.LIZ(R.string.__res_0x7f113fec))) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC205053155k follow = platformAbility.getFollow();
                SocialNotificationContent socialNotificationContent2 = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mCurrNotificationContent;
                if (socialNotificationContent2 != null) {
                    fromUserId4 = socialNotificationContent2.getFromUserId();
                } else {
                    fromUserId4 = null;
                }
                SocialNotificationContent socialNotificationContent3 = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mCurrNotificationContent;
                if (socialNotificationContent3 != null) {
                    fromSecUid2 = socialNotificationContent3.getFromSecUid();
                } else {
                    fromSecUid2 = null;
                }
                platformAbility.getRelation().LJJJJZ();
                platformAbility.getRelation().LJIL();
                final QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget = (QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0;
                follow.LIZ(fromUserId4, fromSecUid2, 1, 35, -1, 1, null, new C116P() { // from class: X.1CnP
                    @Override // X.C116P
                    public final void LIZIZ(String str) {
                    }

                    @Override // X.C116P
                    public final void LIZ() {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff1), 0).show();
                        qRCodeSocialInnerPushWidget.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f113fff));
                        QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget2 = qRCodeSocialInnerPushWidget;
                        qRCodeSocialInnerPushWidget2.mPushActionTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(qRCodeSocialInnerPushWidget2.getContext(), R.color.__res_0x7f060192));
                    }

                    @Override // X.C116P
                    public final void LIZJ() {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff2), 0).show();
                        qRCodeSocialInnerPushWidget.mDescriptionTv.setText(C0FEA.LIZ(R.string.__res_0x7f1146c9));
                        QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget2 = qRCodeSocialInnerPushWidget;
                        EntryLightInteractionConf entryLightInteractionConf = qRCodeSocialInnerPushWidget2.entryConf;
                        if (entryLightInteractionConf != null) {
                            DuxTextView duxTextView = qRCodeSocialInnerPushWidget2.mPushActionTv;
                            duxTextView.setText(LightInteractionService.LIZIZ.LJIIIZ(entryLightInteractionConf, duxTextView.getLineHeight()));
                            qRCodeSocialInnerPushWidget.resetWindowTimer();
                        } else {
                            qRCodeSocialInnerPushWidget2.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f113ffe));
                            QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget3 = qRCodeSocialInnerPushWidget;
                            qRCodeSocialInnerPushWidget3.mPushActionTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(qRCodeSocialInnerPushWidget3.getContext(), R.color.__res_0x7f060192));
                        }
                    }

                    @Override // X.C116P
                    public final void onFailed(Exception exc) {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff0), 0).show();
                    }
                });
                QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget2 = (QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0;
                SocialNotificationContent socialNotificationContent4 = qRCodeSocialInnerPushWidget2.mCurrNotificationContent;
                if (socialNotificationContent4 != null) {
                    fromUserId5 = socialNotificationContent4.getFromUserId();
                } else {
                    fromUserId5 = null;
                }
                qRCodeSocialInnerPushWidget2.mobFollowEvent(fromUserId5);
                ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mobInnerPushEvent("click");
            } else {
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget3 = (QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0;
                if (Intrinsics.areEqual(text, lightInteractionService.LJIIIZ(qRCodeSocialInnerPushWidget3.entryConf, qRCodeSocialInnerPushWidget3.mPushActionTv.getLineHeight())) && (socialNotificationContent = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mCurrNotificationContent) != null && (fromUserId = socialNotificationContent.getFromUserId()) != null && fromUserId.length() != 0 && ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).entryConf != null) {
                    LightInteractionService lightInteractionService2 = LightInteractionService.LIZIZ;
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LJFF(((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).entryConf);
                    SocialNotificationContent socialNotificationContent5 = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mCurrNotificationContent;
                    if (socialNotificationContent5 != null) {
                        fromUserId2 = socialNotificationContent5.getFromUserId();
                    } else {
                        fromUserId2 = null;
                    }
                    Intrinsics.checkNotNull(fromUserId2);
                    c1735060v8v.LJIILIIL(fromUserId2);
                    c1735060v8v.LJI(new C1734970v8m("click_inner_push", "qr_code_detail", 4));
                    lightInteractionService2.LIZJ(c1735060v8v.LIZ());
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    StartNodeInfo startNodeInfo = new StartNodeInfo();
                    startNodeInfo.setType("inner_push");
                    btmSDK.externalEvoke(startNodeInfo);
                    IImConversationService conversationService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService();
                    Context context = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).getContext();
                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                    SocialNotificationContent socialNotificationContent6 = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mCurrNotificationContent;
                    if (socialNotificationContent6 != null) {
                        fromUserId3 = socialNotificationContent6.getFromUserId();
                    } else {
                        fromUserId3 = null;
                    }
                    c0lkr.LIZIZ = fromUserId3;
                    SocialNotificationContent socialNotificationContent7 = ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mCurrNotificationContent;
                    if (socialNotificationContent7 != null) {
                        fromSecUid = socialNotificationContent7.getFromSecUid();
                    } else {
                        fromSecUid = null;
                    }
                    c0lkr.LIZJ = fromSecUid;
                    c0lkr.LJI = "qr_code_detail";
                    c0lkr.LJII = "scan_follow_back_push";
                    conversationService.LJIILL(context, c0lkr.LIZ(), null);
                    ((QRCodeSocialInnerPushWidget) aCListenerS84S0100000_48.l0).mobInnerPushEvent("click");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.QRCodeSocialInnerPushWidget$1", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_QRCodeSocialInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        C1DDK value = ((XEmojiComposeActivity) aCListenerS84S0100000_48.l0).Z3().getValue();
        String simpleName = null;
        if (Intrinsics.areEqual(value, C1DDM.LIZ)) {
            ((XEmojiComposeActivity) aCListenerS84S0100000_48.l0).getClass();
            XEmojiComposeActivity.h4("generate");
            if (!NetworkUtils.isNetworkAvailable((XEmojiComposeActivity) aCListenerS84S0100000_48.l0)) {
                UIUtils.displayToast((XEmojiComposeActivity) aCListenerS84S0100000_48.l0, R.string.__res_0x7f11b98a);
            } else {
                XEmojiComposeActivity xEmojiComposeActivity = (XEmojiComposeActivity) aCListenerS84S0100000_48.l0;
                String url = xEmojiComposeActivity.f;
                if (url == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPath");
                    url = null;
                }
                Intrinsics.checkNotNullParameter(url, "url");
                xEmojiComposeActivity.l4(C1DDQ.LIZ);
                ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
                IIMInternalService.Companion.getClass();
                Disposable disposableSubscribe = C1844710xzm.LIZ().getEmojiService().LJ(url).observeOn(Schedulers.io()).flatMap(new AFunctionS462S0100000_29((Function1) AFLambdaS392S0000000_34.get$arr$(12), 7)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(xEmojiComposeActivity, 83), 17), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(xEmojiComposeActivity, 84), 17));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                xEmojiComposeActivity.s.add(disposableSubscribe);
            }
        } else if (Intrinsics.areEqual(value, C1DDO.LIZ) || Intrinsics.areEqual(value, C1DDL.LIZ)) {
            ((XEmojiComposeActivity) aCListenerS84S0100000_48.l0).getClass();
            XEmojiComposeActivity.h4("fail_retake");
            ((XEmojiComposeActivity) aCListenerS84S0100000_48.l0).X3();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.xem.gen24.XEmojiComposeActivity$initView$2", "com_ss_android_ugc_aweme_emoji_xemoji_generate_XEmojiComposeActivity$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        C2249621Cub c2249621Cub = ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).noticeCache;
        String simpleName = null;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        String conversationId = ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getCurrentMessage().getConversationId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getCurrentMessage() != null) {
            C1854550yFe.LJLIL(2, conversationId, String.valueOf(((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getCurrentMessage().getSender()));
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            Integer status = imAdvancedNoticeStatusResponse.getStatus();
            int status2 = LiveAnnouncementStatus.StatusLiving.getStatus();
            if (status != null && status.intValue() == status2 && c2249621Cub.LIZ()) {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
                    Intrinsics.checkNotNull(conversationLJII);
                    if (!conversationLJII.isMember()) {
                        RecyclerView mRecyclerView = ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getMRecyclerView();
                        if (mRecyclerView != null) {
                            context4 = mRecyclerView.getContext();
                        } else {
                            context4 = null;
                        }
                        C1745020vOz.LJII(context4, R.string.__res_0x7f11488a, 0, 12);
                    } else if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                        RecyclerView mRecyclerView2 = ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getMRecyclerView();
                        if (mRecyclerView2 != null) {
                            context3 = mRecyclerView2.getContext();
                        } else {
                            context3 = null;
                        }
                        C1745020vOz.LJII(context3, R.string.__res_0x7f1140b0, 0, 12);
                    } else if (conversationLJII.isDissolved()) {
                        RecyclerView mRecyclerView3 = ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getMRecyclerView();
                        if (mRecyclerView3 != null) {
                            context2 = mRecyclerView3.getContext();
                        } else {
                            context2 = null;
                        }
                        C1745020vOz.LJII(context2, R.string.__res_0x7f114133, 0, 12);
                    }
                } else {
                    RecyclerView mRecyclerView4 = ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getMRecyclerView();
                    if (mRecyclerView4 != null) {
                        context = mRecyclerView4.getContext();
                    } else {
                        context = null;
                    }
                    C1745020vOz.LJIIIIZZ(context, "", 0, 12);
                    C571090MLg.LJI(((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).message, "enterprise_click_company_message", MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "to_live")), null, 8);
                    C1865790yXm.LJIIZILJ(view.getContext(), c2249621Cub.LJ, c2249621Cub.LJFF, c2249621Cub.LIZLLL, "live_advance_announcement", ((LiveAdvancedAnnounceCellUI) aCListenerS84S0100000_48.l0).getMSessionInfo(), null, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI$setOnClickListener$clickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_liveadvancedannounce_LiveAdvancedAnnounceCellUI$setOnClickListener$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        C2249621Cub c2249621Cub = ((C2249631Cuc) aCListenerS84S0100000_48.l0).b5;
        String simpleName = null;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        String conversationId = ((C2249631Cuc) aCListenerS84S0100000_48.l0).Z2().getConversationId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (((C2249631Cuc) aCListenerS84S0100000_48.l0).Z2() != null) {
            C1854550yFe.LJLIL(2, conversationId, String.valueOf(((C2249631Cuc) aCListenerS84S0100000_48.l0).Z2().getSender()));
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            Integer status = imAdvancedNoticeStatusResponse.getStatus();
            int status2 = LiveAnnouncementStatus.StatusLiving.getStatus();
            if (status != null && status.intValue() == status2 && c2249621Cub.LIZ()) {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
                    Intrinsics.checkNotNull(conversationLJII);
                    if (!conversationLJII.isMember()) {
                        RecyclerView recyclerView = ((C2249631Cuc) aCListenerS84S0100000_48.l0).Y4;
                        if (recyclerView != null) {
                            context4 = recyclerView.getContext();
                        } else {
                            context4 = null;
                        }
                        C1745020vOz.LJII(context4, R.string.__res_0x7f11488a, 0, 12);
                    } else if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                        RecyclerView recyclerView2 = ((C2249631Cuc) aCListenerS84S0100000_48.l0).Y4;
                        if (recyclerView2 != null) {
                            context3 = recyclerView2.getContext();
                        } else {
                            context3 = null;
                        }
                        C1745020vOz.LJII(context3, R.string.__res_0x7f1140b0, 0, 12);
                    } else if (conversationLJII.isDissolved()) {
                        RecyclerView recyclerView3 = ((C2249631Cuc) aCListenerS84S0100000_48.l0).Y4;
                        if (recyclerView3 != null) {
                            context2 = recyclerView3.getContext();
                        } else {
                            context2 = null;
                        }
                        C1745020vOz.LJII(context2, R.string.__res_0x7f114133, 0, 12);
                    }
                } else {
                    RecyclerView recyclerView4 = ((C2249631Cuc) aCListenerS84S0100000_48.l0).Y4;
                    if (recyclerView4 != null) {
                        context = recyclerView4.getContext();
                    } else {
                        context = null;
                    }
                    C1745020vOz.LJIIIIZZ(context, "", 0, 12);
                    C571090MLg.LJI(((C2249631Cuc) aCListenerS84S0100000_48.l0).a5, "enterprise_click_company_message", MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "to_live")), null, 8);
                    C1865790yXm.LJIIZILJ(view.getContext(), c2249621Cub.LJ, c2249621Cub.LJFF, c2249621Cub.LIZLLL, "live_advance_announcement", ((C2249631Cuc) aCListenerS84S0100000_48.l0).n4, null, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.LiveAdvancedAnnounceViewHolder$setOnClickListener$clickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_group_LiveAdvancedAnnounceViewHolder$setOnClickListener$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String botNickName;
        C0FXT enterParams;
        AIDoubleShowModel aIDoubleShowModel;
        String nickName;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        AIDoubleShowModel aIDoubleShowModel2;
        aCListenerS84S0100000_48.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C0FXT enterParams2 = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getEnterParams();
            if (enterParams2 != null) {
                map = enterParams2.LJFF;
            } else {
                map = null;
            }
            if (map == null) {
                C0FXT enterParams3 = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getEnterParams();
                if (enterParams3 != null) {
                    HashMap<String, String> map3 = new HashMap<>();
                    map3.put("format_owner_id", ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getCreatorUid());
                    enterParams3.LJFF = map3;
                }
            } else {
                C0FXT enterParams4 = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getEnterParams();
                if (enterParams4 != null && (map2 = enterParams4.LJFF) != null) {
                    map2.put("format_owner_id", ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getCreatorUid());
                }
            }
            C0FXT enterParams5 = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getEnterParams();
            if (enterParams5 != null && (aIDoubleShowModel2 = enterParams5.LIZ) != null) {
                botNickName = aIDoubleShowModel2.getBotNickName();
            } else {
                botNickName = null;
            }
            if ((botNickName == null || botNickName.length() == 0) && (enterParams = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getEnterParams()) != null && (aIDoubleShowModel = enterParams.LIZ) != null) {
                IMUser mAiUser = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getMAiUser();
                if (mAiUser == null || (nickName = mAiUser.getNickName()) == null) {
                    nickName = "";
                }
                aIDoubleShowModel.setBotNickName(nickName);
            }
            C0FXT enterParams6 = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getEnterParams();
            if (enterParams6 != null) {
                Context mContext = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).getMContext();
                boolean zIsPermissionOpen = ((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0).isPermissionOpen();
                AIDoubleHalfDialog callback = (AIDoubleHalfDialog) aCListenerS84S0100000_48.l0;
                Intrinsics.checkNotNullParameter(callback, "callback");
                AIDoublePermissionSettingDialog.Companion.getClass();
                AIDoublePermissionSettingDialog aIDoublePermissionSettingDialogLIZ = C2247641CrP.LIZ(enterParams6, zIsPermissionOpen, callback);
                try {
                    if ((mContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mContext) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        aIDoublePermissionSettingDialogLIZ.show(supportFragmentManager, "AIRecommendDialog");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.aid1", "opaidou1pedi", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
                AIDoubleHalfDialog.mobGroupAiRoleManage$default((AIDoubleHalfDialog) aCListenerS84S0100000_48.l0, "click_msg_status", null, 2, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoubleHalfDialog$setRightArrowIvClickListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_aidouble_AIDoubleHalfDialog$setRightArrowIvClickListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) throws JSONException {
        String simpleName;
        InterfaceC19498211Ab interfaceC19498211Ab;
        String schema;
        String strLIZ;
        String pushSource;
        String logId;
        String anchorType;
        JsonObject jsonObjectLJ;
        boolean z;
        String str;
        String string;
        LivePushExtraMessage livePushExtraMessage = ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).mLivePushExtraMessage;
        if (livePushExtraMessage != null && livePushExtraMessage.getLiveRoomMode() == 5) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_rec_enter", ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).getCommonParams(), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget$1", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            LiveNotificationWidget liveNotificationWidget = (LiveNotificationWidget) aCListenerS84S0100000_48.l0;
            InnerPushContent innerPushContent = liveNotificationWidget.mCurlivePushContent;
            if (innerPushContent != null) {
                schema = innerPushContent.getSchema();
            } else {
                schema = null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
            InterfaceC1866230yYU liveProxy = C1754270vdu.LIZ().getProxy().getLiveProxy();
            if (liveProxy != null) {
                strLIZ = ((C2246721Cpv) liveProxy).LIZ();
            } else {
                strLIZ = null;
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("request_page", strLIZ);
            LivePushExtraMessage livePushExtraMessage2 = liveNotificationWidget.mLivePushExtraMessage;
            if (livePushExtraMessage2 != null) {
                pushSource = livePushExtraMessage2.getPushSource();
            } else {
                pushSource = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("push_source", String.valueOf(pushSource));
            LivePushExtraMessage livePushExtraMessage3 = liveNotificationWidget.mLivePushExtraMessage;
            if (livePushExtraMessage3 != null) {
                logId = livePushExtraMessage3.getLogId();
            } else {
                logId = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("request_id", String.valueOf(logId));
            LivePushExtraMessage livePushExtraMessage4 = liveNotificationWidget.mLivePushExtraMessage;
            if (livePushExtraMessage4 != null) {
                anchorType = livePushExtraMessage4.getAnchorType();
            } else {
                anchorType = null;
            }
            Uri uriBuild = builderAppendQueryParameter3.appendQueryParameter("anchor_type", String.valueOf(anchorType)).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            String queryParameter = uriBuild.getQueryParameter("source_params");
            if (queryParameter != null) {
                jsonObjectLJ = UExKt.LJ(queryParameter);
            } else {
                jsonObjectLJ = null;
            }
            if (jsonObjectLJ != null && !jsonObjectLJ.has("enter_from_merge")) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (jsonObjectLJ != null) {
                    jsonObjectLJ.addProperty("enter_from_merge", "inner_push");
                }
                Uri.Builder builderBuildUpon2 = Uri.parse(liveNotificationWidget.removeQueryParameterSafely(uriBuild, "source_params").toString()).buildUpon();
                if (jsonObjectLJ != null) {
                    string = jsonObjectLJ.toString();
                } else {
                    string = null;
                }
                uriBuild = builderBuildUpon2.appendQueryParameter("source_params", string).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", uriBuild.toString());
            btmSDK.externalEvoke(startNodeInfo);
            Uri.Builder builderAppendQueryParameter4 = Uri.parse(liveNotificationWidget.removeQueryParameterSafely(liveNotificationWidget.removeQueryParameterSafely(liveNotificationWidget.removeQueryParameterSafely(liveNotificationWidget.removeQueryParameterSafely(liveNotificationWidget.removeQueryParameterSafely(liveNotificationWidget.removeQueryParameterSafely(uriBuild, "enter_from_merge"), "enter_method"), "push_type"), "event_type"), "item_type"), "template_id").toString()).buildUpon().appendQueryParameter("enter_from_merge", "inner_push").appendQueryParameter("enter_method", "inner_push").appendQueryParameter("push_type", liveNotificationWidget.pushType).appendQueryParameter("event_type", liveNotificationWidget.eventType).appendQueryParameter("item_type", liveNotificationWidget.itemType).appendQueryParameter("template_id", liveNotificationWidget.templateId);
            if (liveNotificationWidget.isDynamicAvatar()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            Uri uriBuild2 = builderAppendQueryParameter4.appendQueryParameter("is_dynamic_preview", str).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null) {
                proxy.openLiveUrl(activityLJ, uriBuild2.toString());
            }
        }
        LiveNotificationWidget liveNotificationWidget2 = (LiveNotificationWidget) aCListenerS84S0100000_48.l0;
        HashMap<String, String> map = liveNotificationWidget2.schemaExtraParams;
        if (IMExtensionsKt.isNonNullOrEmpty(liveNotificationWidget2.eventType)) {
            map.put("push_reason", ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).eventType);
            map.put("event_type", ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).eventType);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(((LiveNotificationWidget) aCListenerS84S0100000_48.l0).pushType)) {
            map.put("push_type", ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).pushType);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(((LiveNotificationWidget) aCListenerS84S0100000_48.l0).itemType)) {
            map.put("item_type", ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).itemType);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(((LiveNotificationWidget) aCListenerS84S0100000_48.l0).templateId)) {
            map.put("template_id", ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).templateId);
        }
        C1854550yFe.LLII("click", map);
        LiveNotificationWidget liveNotificationWidget3 = (LiveNotificationWidget) aCListenerS84S0100000_48.l0;
        if (liveNotificationWidget3.mCurlivePushContent != null) {
            liveNotificationWidget3.logInAppPushEvent("click");
        }
        LivePushExtraMessage livePushExtraMessage5 = ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).mLivePushExtraMessage;
        if (livePushExtraMessage5 != null && livePushExtraMessage5.getIsPaidLive() == 0) {
            LiveInnerPushHelper.LIZ.getClass();
            Keva keva = LiveInnerPushHelper.LIZJ;
            keva.storeInt("live_push_display_unclicked_times", 0);
            keva.storeInt("live_push_unclicked_records", 0);
        }
        if (!C904430ZTi.LIZIZ() && (interfaceC19498211Ab = ((LiveNotificationWidget) aCListenerS84S0100000_48.l0).mPreviewManager) != null) {
            interfaceC19498211Ab.stopPlay();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.LiveNotificationWidget$1", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS84S0100000_48 aCListenerS84S0100000_48, View view) {
        DIAweTypeEnum dIAweTypeEnum;
        String str;
        String str2;
        String idStr;
        Long lValueOf;
        String idString;
        Room room;
        com.bytedance.android.live.base.model.user.User owner;
        HashMap<String, String> mapLIZIZ;
        String str3;
        Room room2;
        Room room3;
        HashMap<String, String> mapLIZIZ2;
        HashMap<String, String> mapLIZIZ3;
        String str4;
        String str5;
        HashMap<String, String> mapLIZIZ4;
        String str6;
        HashMap<String, String> mapLIZIZ5;
        HashMap<String, String> mapLIZIZ6;
        InvitePanelConfig invitePanelConfig = ((C2247571CrI) aCListenerS84S0100000_48.l0).a;
        String simpleName = null;
        if (invitePanelConfig != null) {
            InterfaceC2251081Cwx familiarInviteService = RelationService.INSTANCE.getFamiliarInviteService();
            if (familiarInviteService != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                familiarInviteService.LJIIJ(invitePanelConfig, context);
                familiarInviteService.dismissInvitePanel();
            }
            C2247571CrI c2247571CrI = (C2247571CrI) aCListenerS84S0100000_48.l0;
            InvitePanelConfig invitePanelConfig2 = c2247571CrI.a;
            if (invitePanelConfig2 != null) {
                dIAweTypeEnum = invitePanelConfig2.LJJIJIL;
            } else {
                dIAweTypeEnum = null;
            }
            String str7 = "";
            if (dIAweTypeEnum == DIAweTypeEnum.DI_GAME_ROOM) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                InvitePanelConfig invitePanelConfig3 = c2247571CrI.a;
                if (invitePanelConfig3 == null || (mapLIZIZ6 = invitePanelConfig3.LIZIZ()) == null || (str4 = mapLIZIZ6.get("mp_id")) == null) {
                    str4 = "";
                }
                eventMapBuilderNewBuilder.appendParam("mp_id", str4);
                InvitePanelConfig invitePanelConfig4 = c2247571CrI.a;
                if (invitePanelConfig4 == null || (mapLIZIZ5 = invitePanelConfig4.LIZIZ()) == null || (str5 = mapLIZIZ5.get("room_id")) == null) {
                    str5 = "";
                }
                eventMapBuilderNewBuilder.appendParam("room_id", str5);
                eventMapBuilderNewBuilder.appendParam("enter_method", "more");
                InvitePanelConfig invitePanelConfig5 = c2247571CrI.a;
                if (invitePanelConfig5 != null && (mapLIZIZ4 = invitePanelConfig5.LIZIZ()) != null && (str6 = mapLIZIZ4.get("invite_type")) != null) {
                    str7 = str6;
                }
                eventMapBuilderNewBuilder.appendParam("invite_type", str7);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("invite_user", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.vh.MoreFriendsViewHolder", "com.ss.android.ugc.aweme.invite.vh.MoreFriendsViewHolder", "onMoreFriendsClick", "()V", "0");
            } else {
                FamiliarInviteReportParam familiarInviteReportParam = new FamiliarInviteReportParam(invitePanelConfig2);
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) familiarInviteReportParam.LIZ());
                eventMapBuilderNewBuilder2.appendParam("live_type", familiarInviteReportParam.LJ);
                eventMapBuilderNewBuilder2.appendParam("anchor_id", familiarInviteReportParam.LIZJ);
                eventMapBuilderNewBuilder2.appendParam("room_id", familiarInviteReportParam.LIZLLL);
                eventMapBuilderNewBuilder2.appendParam("function_type", familiarInviteReportParam.LJFF);
                eventMapBuilderNewBuilder2.appendParam("action_type", familiarInviteReportParam.LJIIIZ);
                eventMapBuilderNewBuilder2.appendParam("enter_from_merge", familiarInviteReportParam.LJII);
                eventMapBuilderNewBuilder2.appendParam("enter_method", familiarInviteReportParam.LJIIIIZZ);
                eventMapBuilderNewBuilder2.appendParam("request_id", familiarInviteReportParam.LJIIJ);
                eventMapBuilderNewBuilder2.appendParam("log_pb", familiarInviteReportParam.LJIIJJI);
                eventMapBuilderNewBuilder2.appendParam("video_id", familiarInviteReportParam.LJIIL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_audience_invite_user_button_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "onRecInviteMoreFriendClick", "(Lcom/ss/android/ugc/aweme/invite/model/FamiliarInviteReportParam;)V", "0");
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("enter_from", c2247571CrI.c);
                InvitePanelConfig invitePanelConfig6 = c2247571CrI.a;
                if (invitePanelConfig6 != null && (mapLIZIZ3 = invitePanelConfig6.LIZIZ()) != null) {
                    str = mapLIZIZ3.get("enter_from_merge");
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder3.appendParam("enter_from_merge", str);
                InvitePanelConfig invitePanelConfig7 = c2247571CrI.a;
                if (invitePanelConfig7 != null && (mapLIZIZ2 = invitePanelConfig7.LIZIZ()) != null) {
                    str2 = mapLIZIZ2.get("enter_method");
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder3.appendParam("enter_method", str2);
                eventMapBuilderNewBuilder3.appendParam("action_type", "click");
                InvitePanelConfig invitePanelConfig8 = c2247571CrI.a;
                if (invitePanelConfig8 != null && (room3 = invitePanelConfig8.LJIIIIZZ) != null) {
                    idStr = room3.getIdStr();
                } else {
                    idStr = null;
                }
                eventMapBuilderNewBuilder3.appendParam("anchor_id", idStr);
                eventMapBuilderNewBuilder3.appendParam("room_id", c2247571CrI.d);
                InvitePanelConfig invitePanelConfig9 = c2247571CrI.a;
                if (invitePanelConfig9 != null && (room2 = invitePanelConfig9.LJIIIIZZ) != null) {
                    lValueOf = Long.valueOf(room2.getAcquaintanceStatus());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder3.appendParam("privacy_status", C2247561CrH.LIZ(lValueOf));
                InvitePanelConfig invitePanelConfig10 = c2247571CrI.a;
                if (invitePanelConfig10 != null && (mapLIZIZ = invitePanelConfig10.LIZIZ()) != null && (str3 = mapLIZIZ.get("function_type")) != null) {
                    str7 = str3;
                }
                eventMapBuilderNewBuilder3.appendParam("function_type", str7);
                InvitePanelConfig invitePanelConfig11 = c2247571CrI.a;
                if (invitePanelConfig11 != null && (room = invitePanelConfig11.LJIIIIZZ) != null && (owner = room.getOwner()) != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
                eventMapBuilderNewBuilder3.appendParam("user_type", C2247561CrH.LIZIZ(idString));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_more_invite_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.invite.vh.MoreFriendsViewHolder", "com.ss.android.ugc.aweme.invite.vh.MoreFriendsViewHolder", "onMoreFriendsClick", "()V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS84S0100000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.vh.MoreFriendsViewHolder$bind$1", "com_ss_android_ugc_aweme_invite_vh_MoreFriendsViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$17(Y.ACListenerS84S0100000_48 r18, android.view.View r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS84S0100000_48.LIZ$17(Y.ACListenerS84S0100000_48, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03f1 A[Catch: Exception -> 0x0435, TryCatch #4 {Exception -> 0x0435, blocks: (B:132:0x03eb, B:134:0x03f1, B:136:0x03f9), top: B:149:0x03eb }] */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0223  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.HashMap, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$19(Y.ACListenerS84S0100000_48 r21, android.view.View r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS84S0100000_48.LIZ$19(Y.ACListenerS84S0100000_48, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS84S0100000_48 r19, android.view.View r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS84S0100000_48.LIZ$8(Y.ACListenerS84S0100000_48, android.view.View):void");
    }
}
