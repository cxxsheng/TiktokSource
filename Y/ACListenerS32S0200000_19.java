package Y;

import X.AbstractC800750VMo;
import X.AbstractC922680a0d;
import X.AnonymousClass1457;
import X.C034V;
import X.C09DR;
import X.C0ULD;
import X.C0V7K;
import X.C0VXJ;
import X.C0VXM;
import X.C0VXN;
import X.C0VXO;
import X.C0W0I;
import X.C0W0Z;
import X.C0W21;
import X.C0W50;
import X.C0XNL;
import X.C1008460cEz;
import X.C1083530eC4;
import X.C1146250fpE;
import X.C1150310fvm;
import X.C1155580g4H;
import X.C1291704um;
import X.C1331180kdV;
import X.C1440650nU4;
import X.C1577630r30;
import X.C1584370rDs;
import X.C1697090u9g;
import X.C1700180uEf;
import X.C1700740uFZ;
import X.C19343610fH;
import X.C19471010zp;
import X.C20634715i2;
import X.C2240301CfZ;
import X.C2249061Cth;
import X.C2253641D2p;
import X.C409001bh;
import X.C620150ODy;
import X.C775420UNd;
import X.C788130Up6;
import X.C793240UxL;
import X.C797120V8p;
import X.C797130V8q;
import X.C797140V8r;
import X.C797150V8s;
import X.C797160V8t;
import X.C797170V8u;
import X.C797180V8v;
import X.C797450V9w;
import X.C800000VJr;
import X.C802290VSm;
import X.C803430VWw;
import X.C807480VfD;
import X.C807860Vfp;
import X.C812630VnW;
import X.C815870Vsk;
import X.C817310Vv4;
import X.C817330Vv6;
import X.C817570VvU;
import X.C817580VvV;
import X.C817590VvW;
import X.C818730VxM;
import X.C819800Vz5;
import X.C820380W0b;
import X.C820400W0d;
import X.C820410W0e;
import X.C821120W2x;
import X.C821460W4f;
import X.C821720W5f;
import X.C823920WDr;
import X.C855730Xaq;
import X.C856560XcB;
import X.C873020Y6n;
import X.C923160a1P;
import X.C979750bUg;
import X.C995400btv;
import X.InterfaceC1146810fq8;
import X.InterfaceC1303100juD;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684230tow;
import X.InterfaceC19331810dN;
import X.InterfaceC19333710dg;
import X.InterfaceC19353310gq;
import X.InterfaceC19891312lQ;
import X.InterfaceC807570VfM;
import X.InterfaceC807590VfO;
import X.InterfaceC820910W2c;
import X.InterpolatorC699100RNp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.common.view.ui.settings.AccountActivity;
import com.bytedance.oscar.common.view.ui.settings.PassportDialog;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.sdk.bridge.js.util.StringUtil;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ug.sdk.luckycat.impl.project.ProjectActivity;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.experiment.AccountBindManagerDetailUrlSettings;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStep;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountDialog;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper;
import com.ss.android.ugc.aweme.account.business.subaccount.DialogType;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthViewHolder;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.BottomLoginGuideTransferTitle;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonKeva;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonPresenter;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.CommentVideoAbstractSectionViewHolder;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.llm.api.LLMApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.PoiInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListViewModel;
import com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.interaction.api.mention.AllowMentionToMeScope;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoMidAdsBtnPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideContentType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter;
import com.ss.android.ugc.aweme.payment.trackevent.CeRePurChaseButtonStatus;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import com.ss.android.ugc.aweme.poi.ocr.model.Status;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promote.PromoteProgramDialog;
import com.ss.android.ugc.aweme.promote.PromoteProgramRequestApiManager;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videoabstract.SearchVideoAbstractSectionViewHolder;
import com.ss.android.ugc.aweme.search.videoabstract.mob.SearchVideoAbstractEvent;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNoteEvent;
import com.ss.android.ugc.aweme.search.videonotes.detailbutton.SearchVideoNotesBottomBtnPresenter;
import com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushCheckDialog;
import com.ss.android.ugc.aweme.setting.ui.SettingDppPauseDialog;
import com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.RelevantLive;
import com.ss.ugc.aweme.SeriesItemPaidInfoStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class ACListenerS32S0200000_19 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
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
        }
    }

    public static final void onClick$0(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$0(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$1(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$1(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$10(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$9(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$11(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$10(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$12(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$11(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$13(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$12(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$14(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$13(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$15(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$14(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$16(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$15(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$17(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$16(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$18(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$17(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$19(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$18(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$20(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$19(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$21(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$20(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$22(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$21(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$23(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$22(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$24(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$23(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$25(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$24(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$26(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$25(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$27(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$26(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$28(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$27(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$29(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$28(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$3(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$2(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$30(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$29(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$31(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$30(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$32(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$31(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$33(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$32(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$34(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$33(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$35(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$34(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$36(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$35(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$37(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$36(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$38(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$37(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$39(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$38(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$4(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$3(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$40(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$39(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$41(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$40(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$42(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$41(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$43(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$42(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$44(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$43(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$46(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$44(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$47(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$45(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$48(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$46(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$49(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$47(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$5(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$4(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$50(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$48(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$51(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$49(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$52(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$50(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$53(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$51(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$54(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$52(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$55(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$53(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$56(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$54(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$57(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$55(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$6(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$5(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$7(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$6(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$8(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$7(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$9(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS32S0200000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0200000_19.class.getName());
            LIZ$8(aCListenerS32S0200000_19, view);
        }
    }

    public static final void onClick$45(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        C20634715i2 c20634715i2 = (C20634715i2) aCListenerS32S0200000_19.l0;
        SettingBottomPushCheckDialog settingBottomPushCheckDialog = (SettingBottomPushCheckDialog) aCListenerS32S0200000_19.l1;
        c20634715i2.getClass();
        settingBottomPushCheckDialog.dismiss();
        Integer num = (Integer) ((HashMap) c20634715i2.C1).get("update_video_push");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c20634715i2.getContext(), "//following/update_settings");
        smartRouteBuildRoute.withParam("whenToPush", (Serializable) ((HashMap) c20634715i2.C1).get("when_to_push"));
        smartRouteBuildRoute.withParam("videoPush", num);
        smartRouteBuildRoute.open();
    }

    public static void LIZ$10(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797130V8q.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$2$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797170V8u.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$3$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797140V8r.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$4$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$4$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797120V8p.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$5$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797180V8v.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$6$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$6$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797150V8s.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$7$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$7$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C803430VWw c803430VWw = (C803430VWw) ((AccountOtherLoginSectionView) aCListenerS32S0200000_19.l0).getUiDiffer().LIZ();
        if (c803430VWw != null && c803430VWw.LIZ) {
            ((Function1) aCListenerS32S0200000_19.l1).invoke(C797160V8t.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView$init$8$2", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView$init$8$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        User user;
        FriendList friendList = (FriendList) aCListenerS32S0200000_19.l0;
        if (friendList.usedForRecent && (user = friendList.getUser()) != null) {
            RawFriendListViewModel rawFriendListViewModel = ((RawFriendListItemViewHolder) aCListenerS32S0200000_19.l1).o;
            rawFriendListViewModel.getClass();
            rawFriendListViewModel.bl1(new ALambdaS903S0100000_19(user, 474));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.fri3.RawFriendListItemViewHolder$bind$4", "com_ss_android_ugc_aweme_friends_friendlist_RawFriendListItemViewHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        aCListenerS32S0200000_19.getClass();
        C1083530eC4 c1083530eC4 = new C1083530eC4((ActionsManager) aCListenerS32S0200000_19.l0, ((C793240UxL) aCListenerS32S0200000_19.l1).getData().LJ);
        Intrinsics.checkNotNull(view);
        c1083530eC4.LIZIZ(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.ShareMoreItemView$1", "com_ss_android_ugc_aweme_im_sdk_share_helper_ShareMoreItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        EditText editText = ((FrequentChatSecondaryFragment) aCListenerS32S0200000_19.l0).editTextView;
        String simpleName = null;
        if (editText != null) {
            int i = C1584370rDs.LIZ;
            CharSequence text = ((TextView) aCListenerS32S0200000_19.l1).getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            C1584370rDs.LIZ(editText, text, C1584370rDs.LIZ, true);
            C1577630r30.LIZ("livesdk_common_comment_recommend_click", Boolean.valueOf(((FrequentChatSecondaryFragment) aCListenerS32S0200000_19.l0).panelBridge.LJJJLZIJ()), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.v.FrequentChatSecondaryFragment$Adapter$onBindViewHolder$1", "com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatSecondaryFragment$Adapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$17(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        C807480VfD c807480VfD = (C807480VfD) aCListenerS32S0200000_19.l0;
        c807480VfD.LIZ(c807480VfD.LIZJ, PopViewClickType.CLOSE, "close");
        C807480VfD c807480VfD2 = (C807480VfD) aCListenerS32S0200000_19.l0;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS32S0200000_19.l1).element;
        PopViewCloseType popViewCloseType = PopViewCloseType.CLOSE_BY_X_BTN;
        if (dialogFragment != null) {
            c807480VfD2.getClass();
            dialogFragment.dismiss();
        }
        if (!c807480VfD2.LJFF) {
            c807480VfD2.LJFF = true;
            C856560XcB.LIZIZ.LIZ(c807480VfD2.LIZIZ, popViewCloseType);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.credential.pop2.AccountCredentialPopTask$ShowDialogAction$show$2", "com_ss_android_ugc_aweme_account_credential_pop_AccountCredentialPopTask$ShowDialogAction$show$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$18(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        C807480VfD c807480VfD = (C807480VfD) aCListenerS32S0200000_19.l0;
        String simpleName = null;
        c807480VfD.LIZ(c807480VfD.LIZJ, null, "quit");
        C807480VfD c807480VfD2 = (C807480VfD) aCListenerS32S0200000_19.l0;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS32S0200000_19.l1).element;
        PopViewCloseType popViewCloseType = PopViewCloseType.CLICK_OUTSIDE_CLOSE;
        if (dialogFragment != null) {
            c807480VfD2.getClass();
            dialogFragment.dismiss();
        }
        if (!c807480VfD2.LJFF) {
            c807480VfD2.LJFF = true;
            C856560XcB.LIZIZ.LIZ(c807480VfD2.LIZIZ, popViewCloseType);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.credential.pop2.AccountCredentialPopTask$ShowDialogAction$show$4", "com_ss_android_ugc_aweme_account_credential_pop_AccountCredentialPopTask$ShowDialogAction$show$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        aCListenerS32S0200000_19.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (!NetworkUtils.isNetworkAvailable(view.getContext())) {
                DmtToast.makeNegativeToast(((LoginGuideButtonPresenter) aCListenerS32S0200000_19.l0).getQContext().context(), "网络不可用").show();
            } else {
                Set<String> set = C807860Vfp.LIZ;
                FragmentActivity activity = ((VideoItemParams) aCListenerS32S0200000_19.l1).fragment.getActivity();
                C807860Vfp.LIZIZ("click", ((LoginGuideButtonPresenter) aCListenerS32S0200000_19.l0).p);
                AccountProxyService.loginService().LJJIJL(activity, (String) BottomLoginGuideTransferTitle.LIZ.getValue());
                LoginGuideButtonKeva.LIZ().erase("show_times");
                ((LoginGuideButtonPresenter) aCListenerS32S0200000_19.l0).n.LIZJ(false, BtnUnitType.SINGLE, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.biz1.log4.feedbutton.LoginGuideButtonPresenter$bind$1$1$1", "com_ss_android_ugc_aweme_bizlogic_login_feedbutton_LoginGuideButtonPresenter$bind$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        int value;
        int value2;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            Bundle arguments = ((C797450V9w) aCListenerS32S0200000_19.l1).getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            ModifyMobileStep modifyMobileStep = ModifyMobileStep.ORIGINAL_NUMBER_DETAIL;
            arguments.putInt("current_modify_step", modifyMobileStep.getValue());
            if (arguments.getBoolean("get_ticket_when_init")) {
                value = ModifyMobileStep.INPUT_NEW_NUMBER.getValue();
                value2 = modifyMobileStep.getValue();
            } else {
                value = ModifyMobileStep.INPUT_ORIGINAL_NUMBER.getValue();
                value2 = modifyMobileStep.getValue();
            }
            arguments.putInt("flow_step", value - value2);
            ((C797450V9w) aCListenerS32S0200000_19.l1).notifyResult(arguments, modifyMobileStep.getValue());
            ((C797450V9w) aCListenerS32S0200000_19.l1).mobClick("go_change");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileOriginPhoneDetailFragment$initModifyBtn$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileOriginPhoneDetailFragment$initModifyBtn$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String cid;
        String simpleName;
        C817580VvV c817580VvV = (C817580VvV) aCListenerS32S0200000_19.l0;
        SeriesStructV2 seriesStructV2 = (SeriesStructV2) aCListenerS32S0200000_19.l1;
        c817580VvV.getClass();
        Bundle bundle = new Bundle();
        Challenge challenge = c817580VvV.f2354m;
        if (challenge == null || (cid = challenge.getCid()) == null) {
            cid = "";
        }
        bundle.putString("tag_id", cid);
        IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
        Context mContext = c817580VvV.a;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        String seriesId = seriesStructV2.seriesId;
        Intrinsics.checkNotNullExpressionValue(seriesId, "seriesId");
        iPlayletActivityStartServiceActivity.LIZIZ(mContext, seriesId, "", "challenge", "detail", null, null, null, bundle, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.SeriesWidget$bindReadMore$2", "com_ss_android_ugc_aweme_challenge_ui_header_widget_SeriesWidget$bindReadMore$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        String aid;
        if (((CommentVideoAbstractSectionViewHolder) aCListenerS32S0200000_19.l0).h >= 0) {
            C0VXN c0vxn = new C0VXN();
            c0vxn.LIZIZ = 2;
            Aweme aweme = ((C0VXM) aCListenerS32S0200000_19.l1).c;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c0vxn.LIZ = aid;
            c0vxn.LIZJ = ((CommentVideoAbstractSectionViewHolder) aCListenerS32S0200000_19.l0).h;
            NextLiveData<C0VXN> nextLiveData = C0VXO.LIZ;
            C0VXO.LIZ.setValue(c0vxn);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.videoabstract.CommentVideoAbstractSectionAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_comment_adapter_videoabstract_CommentVideoAbstractSectionAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        IGrowthShoppingService iGrowthShoppingServiceLJIL;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            if (Intrinsics.areEqual(((TabLandGuideVideoViewHolder) aCListenerS32S0200000_19.l1).w4, "homepage_shopping_lite") && (iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL()) != null) {
                ((TabLandGuideVideoViewHolder) aCListenerS32S0200000_19.l1).getVideoItemParams();
                iGrowthShoppingServiceLJIL.LJIIIZ();
            }
            ((TabLandGuideVideoViewHolder) aCListenerS32S0200000_19.l1).LJLJL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.vie.TabLandGuideVideoViewHolder$initClickEvent$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_tablandguide_viewholder_TabLandGuideVideoViewHolder$initClickEvent$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            C2240301CfZ c2240301CfZ = (C2240301CfZ) aCListenerS32S0200000_19.l1;
            c2240301CfZ.LJJLL("onClickCancelRec");
            c2240301CfZ.LJJZ(c2240301CfZ.LJJLIIIJLLLLLLLZ(), "cancel");
            FeedBottomBaseRecWordPresenter.LJJZZI(c2240301CfZ, 1, 0, 2);
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111bdd);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c2240301CfZ.LJLJJL(string, null, true);
            Aweme awemeLJJIJLIJ = c2240301CfZ.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                LLMApi.LJ(awemeLJJIJLIJ, 1, 0, 124);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomRecAssistantPresenter$onClickUseRecWord$1$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomRecAssistantPresenter$onClickUseRecWord$1$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            C2240301CfZ c2240301CfZ = (C2240301CfZ) aCListenerS32S0200000_19.l1;
            c2240301CfZ.LJJLL("onClickUseRecWord");
            c2240301CfZ.LJJZ(c2240301CfZ.LJJLIIIJLLLLLLLZ(), "confirm");
            FeedBottomBaseRecWordPresenter.LJJZZI(c2240301CfZ, 0, 0, 2);
            c2240301CfZ.LJLJJL(c2240301CfZ.LJJLIL(1), new ALambdaS195S1100000_19(c2240301CfZ, FeedBottomBaseRecWordPresenter.LJJLIIIJILLIZJL(c2240301CfZ, 1, 0, 2), 12), false);
            Aweme awemeLJJIJLIJ = c2240301CfZ.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                LLMApi.LJ(awemeLJJIJLIJ, 0, 0, 124);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomRecAssistantPresenter$onBottomBarShow$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomRecAssistantPresenter$onBottomBarShow$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        aCListenerS32S0200000_19.getClass();
        InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        TokenCert tokenCertWith = TokenCert.Companion.with(((RawFindFriendsFragment) aCListenerS32S0200000_19.l0).F);
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ("personal_homepage");
        c1146250fpE.LJ("find_friends");
        C821120W2x c821120W2x = new C821120W2x(validTopActivity, tokenCertWith, c1146250fpE.LIZ());
        final RawFindFriendsFragment rawFindFriendsFragment = (RawFindFriendsFragment) aCListenerS32S0200000_19.l0;
        final InterfaceC19331810dN interfaceC19331810dN = (InterfaceC19331810dN) aCListenerS32S0200000_19.l1;
        c821120W2x.LIZLLL = new InterfaceC19353310gq() { // from class: X.0W2y
            @Override // X.InterfaceC19353310gq
            public final void onFail() {
            }

            @Override // X.InterfaceC19353310gq
            public final void onSuccess() {
                View view2 = rawFindFriendsFragment.I;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                interfaceC19331810dN.LJFF();
                rawFindFriendsFragment.jC();
            }
        };
        c821120W2x.LJ = true;
        c821120W2x.LJFF = false;
        c821120W2x.LJI = false;
        interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("browse_contacts_friends_button_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment$initAuthAddressView$1$2", "com_ss_android_ugc_aweme_friends_ui_RawFindFriendsFragment$initAuthAddressView$1$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.RawFindFriendsFragment$initAuthAddressView$1$2", "com_ss_android_ugc_aweme_friends_ui_RawFindFriendsFragment$initAuthAddressView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = ((C800000VJr) aCListenerS32S0200000_19.l1).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            final PopupToast popupToastLJ = DuxToastV2.LJ(duxToastV2, fragmentActivityRequireActivity, null, true, false, "撤销中", 26);
            popupToastLJ.makeShow(3000, 17);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("abandon", ProfileManager.VERSION));
            ICommonRequestApi commonRequestProxy = BDAccountDelegate.getCommonRequestProxy();
            final C800000VJr c800000VJr = (C800000VJr) aCListenerS32S0200000_19.l1;
            commonRequestProxy.LIZIZ("/passport/user/manual_review/abandon/", mapMutableMapOf, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VJt
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    boolean z;
                    popupToastLJ.dismiss();
                    if (baseApiResponse != null && baseApiResponse.success) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                        FragmentActivity fragmentActivityRequireActivity2 = c800000VJr.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                        DuxToastV2.makeShowSystemToast$default(duxToastV22, fragmentActivityRequireActivity2, "已撤销换绑手机号申请", null, null, 0, false, null, false, 252, null);
                        IBindService iBindServiceBindService = AccountProxyService.bindService();
                        FragmentActivity fragmentActivityRequireActivity3 = c800000VJr.requireActivity();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("ignore_schema_fetch", true);
                        bundle.putBoolean("need_rebind_rules", true);
                        ((C0VMG) iBindServiceBindService).LJIIIZ(fragmentActivityRequireActivity3, "cancel_review", bundle, null);
                        FragmentActivity activity = c800000VJr.getActivity();
                        if (activity != null) {
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    DuxToastV2 duxToastV23 = DuxToastV2.INSTANCE;
                    FragmentActivity fragmentActivityRequireActivity4 = c800000VJr.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV23, fragmentActivityRequireActivity4, "撤销失败，请重试", null, null, 0, false, null, false, 252, null);
                }
            });
            ((C800000VJr) aCListenerS32S0200000_19.l1).mobClick("cancel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileStatusFragment$onViewCreated$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileStatusFragment$onViewCreated$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        Aweme aweme;
        C09DR player;
        AnonymousClass1457 anonymousClass1457 = ((C817330Vv6) aCListenerS32S0200000_19.l0).v;
        if (anonymousClass1457 != null) {
            anonymousClass1457.g = FreeSpaceBox.TYPE;
        }
        InterfaceC1684230tow interfaceC1684230tow = ((C817330Vv6) aCListenerS32S0200000_19.l0).h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.seek(((C817310Vv4) aCListenerS32S0200000_19.l1).LIZLLL);
        }
        C817330Vv6 c817330Vv6 = (C817330Vv6) aCListenerS32S0200000_19.l0;
        LandscapeFeedItem landscapeFeedItem = c817330Vv6.u;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_landscape", ProfileManager.VERSION);
            linkedHashMap.put("bar_text", c817330Vv6.E);
            linkedHashMap.put("bar_content_type", "button");
            C1697090u9g.LJIILJJIL(c817330Vv6.LLJZ().g1, "interstitial_ad_bar_click", linkedHashMap, aweme, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsTipPresenter$enterMidAd$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_opresenter_LandscapeMLVideoMidAdsTipPresenter$enterMidAd$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        aCListenerS32S0200000_19.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((AwemeAuthFragment) aCListenerS32S0200000_19.l0).viewFinish("reject");
            if (((AwemeAuthFragment) aCListenerS32S0200000_19.l0).isHalfAndNewStyle() && ((PageInfo) aCListenerS32S0200000_19.l1).getScopes().contains("user_info")) {
                AuthLevelViewModel authLevelViewModel = ((AwemeAuthFragment) aCListenerS32S0200000_19.l0).authLevelViewModel;
                if (authLevelViewModel != null) {
                    authLevelViewModel.Al1();
                }
            } else {
                AuthLevelViewModel authLevelViewModel2 = ((AwemeAuthFragment) aCListenerS32S0200000_19.l0).authLevelViewModel;
                if (authLevelViewModel2 != null) {
                    authLevelViewModel2.Cl1();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AwemeAuthFragment$bindPageInfo$13$1", "com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment$bindPageInfo$13$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            CompletionBlock<InterfaceC807570VfM> completionBlock = LifeServiceOCRScanActivity.y;
            if (completionBlock != null) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC807570VfM.class);
                InterfaceC807570VfM interfaceC807570VfM = (InterfaceC807570VfM) xBaseModelCreateXModel;
                interfaceC807570VfM.setStatus(Integer.valueOf(Status.ICON_CLOSE.getValue()));
                interfaceC807570VfM.setResult("");
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
            InterfaceC807590VfO interfaceC807590VfO = LifeServiceOCRScanActivity.z;
            if (interfaceC807590VfO != null) {
                interfaceC807590VfO.LIZ("", Integer.valueOf(Status.ICON_CLOSE.getValue()), null);
            }
            ((LifeServiceOCRScanActivity) aCListenerS32S0200000_19.l1).finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.LifeServiceOCRScanActivity$initMaskLayout$lambda$13$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ocr_LifeServiceOCRScanActivity$initMaskLayout$lambda$13$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) throws Resources.NotFoundException {
        String simpleName;
        aCListenerS32S0200000_19.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("creative_permission_yes", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.promote.PromoteProgramDialog", "com.ss.android.ugc.aweme.promote.PromoteProgramDialog$1", "com_ss_android_ugc_aweme_promote_PromoteProgramDialog$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        if (((Integer) aCListenerS32S0200000_19.l0).intValue() == 0) {
            ((PromoteProgramDialog) aCListenerS32S0200000_19.l1).showLoadDialog(true);
            WeakHandler weakHandler = ((PromoteProgramDialog) aCListenerS32S0200000_19.l1).mHandler;
            PromoteProgramRequestApiManager.PromoteProgramRequestApi promoteProgramRequestApi = PromoteProgramRequestApiManager.LIZ;
            C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS219S0000000_19(7), 1);
        } else if (((Integer) aCListenerS32S0200000_19.l0).intValue() == 1) {
            PromoteProgramDialog promoteProgramDialog = (PromoteProgramDialog) aCListenerS32S0200000_19.l1;
            ((C818730VxM) promoteProgramDialog.mPromoteProgramPresenter).LIZ(promoteProgramDialog.mContext, promoteProgramDialog.mLinkUrl, promoteProgramDialog.mStrRegular);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro151.PromoteProgramDialog$1", "com_ss_android_ugc_aweme_promote_PromoteProgramDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        Activity activity = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getActivity();
        String enterFrom = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
        boolean z = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getParams().LJ;
        accountSwitcher.getClass();
        Bundle bundleLIZ = AccountSwitcher.LIZ(z);
        bundleLIZ.putStringArrayList("trust_user_filter_list", C409001bh.LIZ(((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getParams().LJFF));
        AccountProxyService.showLogin(activity, enterFrom, "add_account", bundleLIZ);
        CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
        String enterFrom2 = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getEnterFrom();
        DialogType dialogType = (DialogType) aCListenerS32S0200000_19.l1;
        createSubAccountHelper.getClass();
        CreateSubAccountHelper.LIZIZ(enterFrom2, dialogType, "add", 0, "");
        ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountDialog$initAddAccountClickListener$1", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountDialog$initAddAccountClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String searchParams;
        SearchVideoNotesBottomBtnPresenter.LJJJJLL((VideoItemParams) aCListenerS32S0200000_19.l1, ((SearchVideoNotesBottomBtnPresenter) aCListenerS32S0200000_19.l0).getQContext().activity());
        SearchVideoNotesBottomBtnPresenter searchVideoNotesBottomBtnPresenter = (SearchVideoNotesBottomBtnPresenter) aCListenerS32S0200000_19.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aCListenerS32S0200000_19.l1;
        searchVideoNotesBottomBtnPresenter.getClass();
        SearchJson searchJson = SearchJson.LIZ;
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String simpleName = null;
        if (feedParamLJJ != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        SearchVideoNoteEvent searchVideoNoteEvent = new SearchVideoNoteEvent("search_video_note_click");
        searchVideoNoteEvent.appendCustomParams("note_page", "video_detail");
        searchVideoNoteEvent.enterFrom("general_search");
        SearchVideoNoteEvent searchVideoNoteEvent2 = searchVideoNoteEvent;
        searchVideoNoteEvent2.appendCustomParams("author_id", videoItemParams.getAweme().getAuthorUid());
        searchVideoNoteEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoNoteEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoNoteEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoNoteEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        searchVideoNoteEvent2.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videonotes.det34.SearchVideoNotesBottomBtnPresenter$onSyncBind$1$onCompleted$1$1", "com_ss_android_ugc_aweme_search_videonotes_detailbutton_SearchVideoNotesBottomBtnPresenter$onSyncBind$1$onCompleted$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        aCListenerS32S0200000_19.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            VideoSummaryBottomBtnPresenter.LJJJLL(((VideoSummaryBottomBtnPresenter) aCListenerS32S0200000_19.l0).getQContext().activity(), (VideoItemParams) aCListenerS32S0200000_19.l1, false);
            VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter = (VideoSummaryBottomBtnPresenter) aCListenerS32S0200000_19.l0;
            IFeedBottomBtnAbility iFeedBottomBtnAbilityLJJJJZ = videoSummaryBottomBtnPresenter.LJJJJZ();
            BtnUnitType btnUnitType = BtnUnitType.SINGLE;
            Map<String, String> mapLJJJJLL = VideoSummaryBottomBtnPresenter.LJJJJLL(videoSummaryBottomBtnPresenter.LJJIZ());
            mapLJJJJLL.put("action_type", "click");
            iFeedBottomBtnAbilityLJJJJZ.LIZJ(false, btnUnitType, mapLJJJJLL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videosummary.det34.VideoSummaryBottomBtnPresenter$bindView$6", "com_ss_android_ugc_aweme_search_videosummary_detailbutton_VideoSummaryBottomBtnPresenter$bindView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0W5i] */
    public static void LIZ$43(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        boolean z;
        AmeActivity ameActivity;
        Integer num = (Integer) ((LinkedHashMap) ((C821720W5f) aCListenerS32S0200000_19.l0).k).get("duoshan25_push");
        final boolean z2 = false;
        if (num != null && num.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        try {
            if (z) {
                ((C821720W5f) aCListenerS32S0200000_19.l0).uV(0);
            } else {
                Context context = ((CommonItemView) aCListenerS32S0200000_19.l1).getContext();
                if (context != null) {
                    if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                        ((C821720W5f) aCListenerS32S0200000_19.l0).uV(1);
                    } else {
                        DefaultIMOpenPushService.LJIILIIL().LJIIIZ();
                        ?? r3 = new IPushPermissionRequestCallback(z2) { // from class: X.0W5i
                            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                            public final void onPermissionDenied() {
                                DefaultIMOpenPushService.LJIILIIL().LIZJ();
                            }

                            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                            public final void onPermissionGranted() {
                                DefaultIMOpenPushService.LJIILIIL().LIZJ();
                            }
                        };
                        if ((context instanceof AmeActivity) && (ameActivity = (AmeActivity) context) != null) {
                            ameActivity.putRequestPermissionResultListener("mayaNoticePage", new InterfaceC1303100juD() { // from class: X.0jjy
                                @Override // X.InterfaceC1303100juD
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1303100juD
                                public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                                    C454070HkY.LIZ().onRequestPermissionResult(i, permissions, grantResults);
                                }
                            });
                        }
                        C034V.LIZIZ.LIZ(IMExtensionsKt.LIZ(context), r3);
                        DefaultIMOpenPushService.LJIILIIL().LJIIJJI();
                        ((C821720W5f) aCListenerS32S0200000_19.l0).uV(1);
                    }
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS32S0200000_19.toString());
                    sb.append(',');
                    if (view != null) {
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
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.NoticeSettingManagerFragmentDS$initViews$3$1", "com_ss_android_ugc_aweme_setting_serverpush_ui_NoticeSettingManagerFragmentDS$initViews$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        C0W50.LIZLLL("duoshan25_push", !z, "notification_setting");
    }

    public static void LIZ$45(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            View view2 = (View) aCListenerS32S0200000_19.l0;
            SettingDppPauseDialog settingDppPauseDialog = (SettingDppPauseDialog) aCListenerS32S0200000_19.l1;
            boolean z = !settingDppPauseDialog.enableDppPauseEntry;
            settingDppPauseDialog.enableDppPauseEntry = z;
            DmtSettingSwitch dmtSettingSwitch = settingDppPauseDialog.switchView;
            if (dmtSettingSwitch != null) {
                dmtSettingSwitch.setChecked(z);
            }
            SettingDppPauseDialog settingDppPauseDialog2 = (SettingDppPauseDialog) aCListenerS32S0200000_19.l1;
            settingDppPauseDialog2.setContentDescription(view2, settingDppPauseDialog2.switchView);
            C855730Xaq.LIZJ.LIZLLL(((SettingDppPauseDialog) aCListenerS32S0200000_19.l1).enableDppPauseEntry ? 1 : 0, "show_dpp_pause_entry");
            Function1<Boolean, Unit> onSettingUpdate = ((SettingDppPauseDialog) aCListenerS32S0200000_19.l1).getOnSettingUpdate();
            if (onSettingUpdate != null) {
                onSettingUpdate.invoke(Boolean.valueOf(((SettingDppPauseDialog) aCListenerS32S0200000_19.l1).enableDppPauseEntry));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingDppPauseDialog$initWidgets$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_setting_ui_SettingDppPauseDialog$initWidgets$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View curItemView) {
        Object next;
        Dialog dialog;
        aCListenerS32S0200000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS32S0200000_19.l0).setChecked(curItemView);
        Iterator it = ((ArrayList) ((C820410W0e) aCListenerS32S0200000_19.l1).LIZJ()).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (curItemView.getId() != ((C820380W0b) next).LJ);
        C820380W0b c820380W0b = (C820380W0b) next;
        if (c820380W0b != null) {
            C820410W0e c820410W0e = (C820410W0e) aCListenerS32S0200000_19.l1;
            if (c820380W0b.LIZ != c820410W0e.LIZIZ()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_status", c820380W0b.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("from_status", c820410W0e.LIZLLL(c820410W0e.LIZIZ()).LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enter_from", c820410W0e.b.d);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_n_fans_list_public_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyFollowingAndFollowerListItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyFollowingAndFollowerListItemAction", "mobChangeFollowingAndFansStatus", "(Lcom/ss/android/ugc/aweme/setting/ui/action/FollowingAndFollowerPermissionItem;)V", "0");
            }
            int i = c820380W0b.LIZ;
            c820410W0e.b.al1(i, "following_follower_permission", new ALambdaS123S0101000_19(c820410W0e, i, 15));
        }
        Object obj = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyFollowingAndFollowerListItemAction$setFollowingAndFansItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyFollowingAndFollowerListItemAction$setFollowingAndFansItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$47(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View curItemView) {
        Dialog dialog;
        Dialog dialog2;
        aCListenerS32S0200000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        if (curItemView.getId() == R.id.xxr) {
            ((C0W21) aCListenerS32S0200000_19.l0).b.getClass();
            Integer num = (Integer) PrivacySettingViewModel.gl1().getValue();
            if (num != null && num.intValue() == 0) {
                Object obj = (ISettingControlItemDialog) aCListenerS32S0200000_19.l1;
                if ((obj instanceof Dialog) && (dialog2 = (Dialog) obj) != null) {
                    dialog2.dismiss();
                }
            } else {
                C2253641D2p.LIZIZ.LJJLIIIJILLIZJL("click_mutual", ((C0W21) aCListenerS32S0200000_19.l0).d);
                ((C0W21) aCListenerS32S0200000_19.l0).LIZJ((ISettingControlItemDialog) aCListenerS32S0200000_19.l1, curItemView, 0);
            }
        } else if (curItemView.getId() == R.id.xxk) {
            ((C0W21) aCListenerS32S0200000_19.l0).b.getClass();
            Integer num2 = (Integer) PrivacySettingViewModel.gl1().getValue();
            if (num2 != null && num2.intValue() == 1) {
                Object obj2 = (ISettingControlItemDialog) aCListenerS32S0200000_19.l1;
                if ((obj2 instanceof Dialog) && (dialog = (Dialog) obj2) != null) {
                    dialog.dismiss();
                }
            } else {
                C2253641D2p.LIZIZ.LJJLIIIJILLIZJL("click_fans", ((C0W21) aCListenerS32S0200000_19.l0).d);
                ((C0W21) aCListenerS32S0200000_19.l0).LIZJ((ISettingControlItemDialog) aCListenerS32S0200000_19.l1, curItemView, 1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyRecommendItemAction$setRecommendPermissionData$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyRecommendItemAction$setRecommendPermissionData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View curItemView) {
        Dialog dialog;
        aCListenerS32S0200000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS32S0200000_19.l0).setChecked(curItemView);
        int id = curItemView.getId();
        if (id == R.id.xxh) {
            ((MentionToMeControlItemAction) aCListenerS32S0200000_19.l1).LIZ(AllowMentionToMeScope.ALLOW_EVERYONE.getValue());
        } else if (id == R.id.xxm) {
            ((MentionToMeControlItemAction) aCListenerS32S0200000_19.l1).LIZ(AllowMentionToMeScope.ALLOW_FOLLOWING.getValue());
        } else if (id == R.id.xxo) {
            ((MentionToMeControlItemAction) aCListenerS32S0200000_19.l1).LIZ(AllowMentionToMeScope.ALLOW_MUTUAL_FOLLOWED.getValue());
        } else if (id == R.id.xxq) {
            ((MentionToMeControlItemAction) aCListenerS32S0200000_19.l1).LIZ(AllowMentionToMeScope.ALLOW_MATE.getValue());
        }
        Object obj = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.MentionToMeControlItemAction$setSettingDialogItems$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_MentionToMeControlItemAction$setSettingDialogItems$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View curItemView) {
        Object next;
        Dialog dialog;
        aCListenerS32S0200000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS32S0200000_19.l0).setChecked(curItemView);
        Iterator it = ((ArrayList) ((C0W0Z) aCListenerS32S0200000_19.l1).LIZIZ()).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (curItemView.getId() != ((C820380W0b) next).LJ);
        C820380W0b c820380W0b = (C820380W0b) next;
        if (c820380W0b != null) {
            C0W0Z c0w0z = (C0W0Z) aCListenerS32S0200000_19.l1;
            c0w0z.b.getClass();
            Integer value = PrivacySettingViewModel.r.getValue().getValue();
            if (value != null) {
                value.intValue();
            }
            int i = c820380W0b.LIZ;
            c0w0z.b.al1(i, "fans_page_permission", new ALambdaS123S0101000_19(c0w0z, i, 13));
        }
        Object obj = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyFansPageItemAction$setFansItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyFansPageItemAction$setFansItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        Activity activity = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getActivity();
        String enterFrom = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        AccountSwitcher.LIZ.getClass();
        AccountProxyService.showLogin(activity, enterFrom, "create_mobile", AccountSwitcher.LIZ(false));
        CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
        String enterFrom2 = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getEnterFrom();
        DialogType dialogType = (DialogType) aCListenerS32S0200000_19.l1;
        createSubAccountHelper.getClass();
        CreateSubAccountHelper.LIZIZ(enterFrom2, dialogType, "create_mobile", 0, "");
        ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountDialog$initCreateByMobileClickListener$1", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountDialog$initCreateByMobileClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View curItemView) {
        Object next;
        Dialog dialog;
        aCListenerS32S0200000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS32S0200000_19.l0).setChecked(curItemView);
        Iterator it = ((ArrayList) ((C820400W0d) aCListenerS32S0200000_19.l1).LIZJ()).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (curItemView.getId() != ((C820380W0b) next).LJ);
        C820380W0b c820380W0b = (C820380W0b) next;
        if (c820380W0b != null) {
            C820400W0d c820400W0d = (C820400W0d) aCListenerS32S0200000_19.l1;
            if (c820380W0b.LIZ != c820400W0d.LIZIZ()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_status", c820380W0b.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("from_status", c820400W0d.LIZLLL(c820400W0d.LIZIZ()).LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enter_from", c820400W0d.b.d);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_n_fans_list_public_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyFollowListItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyFollowListItemAction", "mobChangeFollowingAndFansStatus", "(Lcom/ss/android/ugc/aweme/setting/ui/action/FollowingAndFollowerPermissionItem;)V", "0");
            }
            int i = c820380W0b.LIZ;
            c820400W0d.b.al1(i, "following_follower_permission", new ALambdaS123S0101000_19(c820400W0d, i, 14));
        }
        Object obj = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyFollowListItemAction$setFollowingAndFansItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyFollowListItemAction$setFollowingAndFansItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String url;
        PoiInfo poiInfo;
        aCListenerS32S0200000_19.getClass();
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        SearchExtraStruct searchExtraStruct = ((Aweme) aCListenerS32S0200000_19.l0).getSearchExtraStruct();
        String simpleName = null;
        if (searchExtraStruct != null && (poiInfo = searchExtraStruct.getPoiInfo()) != null) {
            url = poiInfo.getUrl();
        } else {
            url = null;
        }
        c2249061Cth.LJIIIZ(url);
        C873020Y6n c873020Y6n = (C873020Y6n) aCListenerS32S0200000_19.l1;
        c873020Y6n.n.LIZ("clickCellWithIndex", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(c873020Y6n.getPosition())), TuplesKt.to("type", "anchor")));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.cityhorizontal.it.SearchPoiHorizontalVideoViewHolder$bindPoiInfo$1", "com_ss_android_ugc_aweme_xsearch_cityhorizontal_item_SearchPoiHorizontalVideoViewHolder$bindPoiInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        String strTrim = ((EditText) aCListenerS32S0200000_19.l0).getText().toString().trim();
        if (!TextUtils.isEmpty(strTrim)) {
            C1150310fvm.LIZ().LJI("ab_test", strTrim);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) aCListenerS32S0200000_19.l1, "保存成功", 1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$12", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String string = ((EditText) aCListenerS32S0200000_19.l0).getText().toString();
        String simpleName = null;
        if (StringUtil.isEmpty(string)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) aCListenerS32S0200000_19.l1, "proxy schema为空", 0));
        } else {
            C1155580g4H.LIZJ((ProjectActivity) aCListenerS32S0200000_19.l1, string, null, null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$20", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$20_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        LifecycleOwner lifecycleOwner;
        Object context = ((TextView) aCListenerS32S0200000_19.l0).getContext();
        String simpleName = null;
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
            TextView textView = (TextView) aCListenerS32S0200000_19.l0;
            C995400btv c995400btv = (C995400btv) aCListenerS32S0200000_19.l1;
            C788130Up6.LIZ.getClass();
            InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, lifecycleOwner);
            if (interfaceC1146810fq8 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("tabid", "homepage_hot");
                bundle.putString("route_cid", "NearbyC2EmptyCard_click_btn_nearby_c2_empty");
                interfaceC1146810fq8.z81(bundle, lifecycleOwner);
            } else {
                Context context2 = textView.getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://land_tab?tabid=homepage_hot&enter_from=");
                sb.append(C979750bUg.LJIIJ(c995400btv.f.getPageType()));
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, StringBuilderCache.release(sb));
                smartRouteBuildRoute.withParam("route_cid", "NearbyC2EmptyCard_click_btn_nearby_c2_empty");
                smartRouteBuildRoute.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.car.NearbyC2EmptyCard$onCreateCard$1$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_card_NearbyC2EmptyCard$onCreateCard$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> mCallback = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getMCallback();
        String simpleName = null;
        if (mCallback != null) {
            mCallback.invoke(SubAccountCallbackType.ADD_ACCOUNT_BTN, null);
        }
        CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
        String enterFrom = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getEnterFrom();
        DialogType dialogType = (DialogType) aCListenerS32S0200000_19.l1;
        createSubAccountHelper.getClass();
        CreateSubAccountHelper.LIZIZ(enterFrom, dialogType, "add", 0, "");
        ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountDialog$initDialogType$1", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountDialog$initDialogType$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        int iIntValue;
        String simpleName;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getActivity(), "//account/choose_register_way");
        Bundle bundle = new Bundle();
        CreateSubAccountDialog createSubAccountDialog = (CreateSubAccountDialog) aCListenerS32S0200000_19.l0;
        Integer mErrorCode = createSubAccountDialog.getMErrorCode();
        if (mErrorCode != null) {
            iIntValue = mErrorCode.intValue();
        } else {
            iIntValue = -1;
        }
        bundle.putInt("create_dialog_error_code", iIntValue);
        bundle.putString("CREATE_DIALOG_ERROR_MSG", createSubAccountDialog.getMErrorMsg());
        bundle.putString("enter_from", createSubAccountDialog.getEnterFrom());
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
        CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
        String enterFrom = ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).getEnterFrom();
        DialogType dialogType = (DialogType) aCListenerS32S0200000_19.l1;
        createSubAccountHelper.getClass();
        CreateSubAccountHelper.LIZIZ(enterFrom, dialogType, "create", 0, "");
        ((CreateSubAccountDialog) aCListenerS32S0200000_19.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountDialog$initDialogType$3", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountDialog$initDialogType$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        boolean z;
        TwoStepAuthViewHolder twoStepAuthViewHolder = (TwoStepAuthViewHolder) aCListenerS32S0200000_19.l0;
        AbstractC800750VMo abstractC800750VMo = (AbstractC800750VMo) aCListenerS32S0200000_19.l1;
        twoStepAuthViewHolder.getClass();
        if ((abstractC800750VMo instanceof C0V7K) && abstractC800750VMo.LIZ == TwoStepAuthWayType.FACELIVENESS_VERIFY) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            AbstractC800750VMo abstractC800750VMo2 = (AbstractC800750VMo) aCListenerS32S0200000_19.l1;
            if ((abstractC800750VMo2 instanceof C0V7K) && abstractC800750VMo2 != null) {
                C0V7K.LJFF(((TwoStepAuthViewHolder) aCListenerS32S0200000_19.l0).b);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.fra15.TwoStepAuthViewHolder$update$1", "com_ss_android_ugc_aweme_account_business_twostep_fragments_TwoStepAuthViewHolder$update$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        boolean z;
        TwoStepAuthViewHolder twoStepAuthViewHolder = (TwoStepAuthViewHolder) aCListenerS32S0200000_19.l0;
        AbstractC800750VMo abstractC800750VMo = (AbstractC800750VMo) aCListenerS32S0200000_19.l1;
        twoStepAuthViewHolder.getClass();
        if ((abstractC800750VMo instanceof C0V7K) && abstractC800750VMo.LIZ == TwoStepAuthWayType.FACELIVENESS_VERIFY) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            AbstractC800750VMo abstractC800750VMo2 = (AbstractC800750VMo) aCListenerS32S0200000_19.l1;
            if ((abstractC800750VMo2 instanceof C0V7K) && abstractC800750VMo2 != null) {
                C0V7K.LJFF(((TwoStepAuthViewHolder) aCListenerS32S0200000_19.l0).b);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.fra15.TwoStepAuthViewHolder$update$2", "com_ss_android_ugc_aweme_account_business_twostep_fragments_TwoStepAuthViewHolder$update$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$2(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aCListenerS32S0200000_19.l0;
        C802290VSm c802290VSm = (C802290VSm) aCListenerS32S0200000_19.l1;
        accountManagerActivity.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game_");
        sb.append(c802290VSm.LIZ());
        String platformName = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("auth_type", platformName);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("third_auth_bind_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "mobTPBindPageClick", "(Ljava/lang/String;)V", "0");
        Map<String, String> extraMap = c802290VSm.LIZLLL();
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        C1440650nU4 c1440650nU4 = new C1440650nU4((String) AccountBindManagerDetailUrlSettings.LIZ.getValue());
        c1440650nU4.LIZIZ("use_forest", 1);
        c1440650nU4.LIZLLL("loader_name", "forest");
        c1440650nU4.LIZLLL("enable_preload", "main");
        c1440650nU4.LIZLLL("bind_type", "game");
        for (Map.Entry entry : ((HashMap) extraMap).entrySet()) {
            c1440650nU4.LIZLLL((String) entry.getKey(), (String) entry.getValue());
        }
        String strLJ = c1440650nU4.LJ();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(accountManagerActivity, "aweme://webview/?");
        smartRouteBuildRoute.withParam("url", strLJ);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.withParam("should_full_screen", true);
        smartRouteBuildRoute.open();
    }

    public static void LIZ$1(final ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        EditText et_phone = (EditText) ((PassportDialog) aCListenerS32S0200000_19.l0).findViewById(R.id.hxz);
        Intrinsics.checkExpressionValueIsNotNull(et_phone, "et_phone");
        final String string = et_phone.getText().toString();
        EditText et_password = (EditText) ((PassportDialog) aCListenerS32S0200000_19.l0).findViewById(R.id.hxy);
        Intrinsics.checkExpressionValueIsNotNull(et_password, "et_password");
        final String string2 = et_password.getText().toString();
        EditText et_owner = (EditText) ((PassportDialog) aCListenerS32S0200000_19.l0).findViewById(R.id.hxw);
        Intrinsics.checkExpressionValueIsNotNull(et_owner, "et_owner");
        final String string3 = et_owner.getText().toString();
        EditText et_name = (EditText) ((PassportDialog) aCListenerS32S0200000_19.l0).findViewById(R.id.f_w);
        Intrinsics.checkExpressionValueIsNotNull(et_name, "et_name");
        final String string4 = et_name.getText().toString();
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
            AccountActivity accountActivity = ((PassportDialog) aCListenerS32S0200000_19.l0).activity;
            RelativeLayout relativeLayout = accountActivity.b;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            ConstraintLayout constraintLayout = accountActivity.c;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            Observable.create(new ObservableOnSubscribe<AccountInfo>() { // from class: X.0WWG
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<AccountInfo> observableEmitter) {
                    Object objInvoke;
                    DirectorModuleApi directorModuleApi;
                    Boolean boolValueOf;
                    Object objInvoke2;
                    DirectorModuleApi directorModuleApi2;
                    Object objInvoke3;
                    Object objInvoke4;
                    String userAccountName = null;
                    if (C0WE2.LIZ) {
                        Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                        if (function0 != null) {
                            objInvoke4 = function0.invoke();
                        } else {
                            objInvoke4 = null;
                        }
                        if (!(objInvoke4 instanceof DirectorModuleApi)) {
                            objInvoke4 = null;
                        }
                        directorModuleApi = (DirectorModuleApi) objInvoke4;
                        if (directorModuleApi == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get ");
                            sb.append(DirectorModuleApi.class.getName());
                            sb.append(" before init, ");
                            sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                            throw new RuntimeException(StringBuilderCache.release(sb));
                        }
                    } else {
                        try {
                            Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                            if (function02 != null) {
                                objInvoke = function02.invoke();
                            } else {
                                objInvoke = null;
                            }
                            if (!(objInvoke instanceof DirectorModuleApi)) {
                                objInvoke = null;
                            }
                            directorModuleApi = (DirectorModuleApi) objInvoke;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.os.com.v.ui.set1.PassportDialog$onCreate$3$dispose$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    if (directorModuleApi != null) {
                        boolValueOf = Boolean.valueOf(directorModuleApi.saveAccountInfo(string, string2, string3, string4, ((Ref.IntRef) this.LIZ.l1).element));
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        int i = ((PassportDialog) this.LIZ.l0).position;
                        if (i == 0) {
                            if (C0WE2.LIZ) {
                                Function0<Object> function03 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                                if (function03 != null) {
                                    objInvoke3 = function03.invoke();
                                } else {
                                    objInvoke3 = null;
                                }
                                if (!(objInvoke3 instanceof DirectorModuleApi)) {
                                    objInvoke3 = null;
                                }
                                directorModuleApi2 = (DirectorModuleApi) objInvoke3;
                                if (directorModuleApi2 == null) {
                                    throw new RuntimeException("get " + DirectorModuleApi.class.getName() + " before init, please check your init logic, and ensure deploy by reflect in SpearCollector");
                                }
                            } else {
                                try {
                                    Function0<Object> function04 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                                    if (function04 != null) {
                                        objInvoke2 = function04.invoke();
                                    } else {
                                        objInvoke2 = null;
                                    }
                                    if (!(objInvoke2 instanceof DirectorModuleApi)) {
                                        objInvoke2 = null;
                                    }
                                    directorModuleApi2 = (DirectorModuleApi) objInvoke2;
                                    if (directorModuleApi2 != null) {
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.os.com.v.ui.set1.PassportDialog$onCreate$3$dispose$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                C0WWH.LIZ(userAccountName, 0, new C0WWK() { // from class: X.0WWI
                                    @Override // X.C0WWK
                                    public final void onError() {
                                        observableEmitter.onError(new Throwable("refreshSingleData failed"));
                                    }

                                    @Override // X.C0WWK
                                    public final void LIZ(AccountInfo accountInfo) {
                                        if (accountInfo != null) {
                                            observableEmitter.onNext(accountInfo);
                                        }
                                    }
                                });
                                return;
                            }
                            userAccountName = directorModuleApi2.getUserAccountName();
                            C0WWH.LIZ(userAccountName, 0, new C0WWK() { // from class: X.0WWI
                                @Override // X.C0WWK
                                public final void onError() {
                                    observableEmitter.onError(new Throwable("refreshSingleData failed"));
                                }

                                @Override // X.C0WWK
                                public final void LIZ(AccountInfo accountInfo) {
                                    if (accountInfo != null) {
                                        observableEmitter.onNext(accountInfo);
                                    }
                                }
                            });
                            return;
                        }
                        if (i == 1) {
                            C0WWH.LIZ(null, 1, new C0WWK() { // from class: X.0WWJ
                                @Override // X.C0WWK
                                public final void onError() {
                                    observableEmitter.onError(new Throwable("refreshAllData failed"));
                                }

                                @Override // X.C0WWK
                                public final void LIZ(AccountInfo accountInfo) {
                                    if (accountInfo != null) {
                                        observableEmitter.onNext(accountInfo);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    observableEmitter.onError(new Throwable("save data failed:" + observableEmitter));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19(aCListenerS32S0200000_19, 30), new AConsumerS106S0100000_19(aCListenerS32S0200000_19, 31));
            ((PassportDialog) aCListenerS32S0200000_19.l0).dismiss();
        } else {
            C823920WDr.LIZ("空错误!");
            LLog.LIZJ("PassportDialog", "空错误!", new Object[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.ui.set1.PassportDialog$onCreate$3", "com_bytedance_oscar_common_view_ui_settings_PassportDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String str;
        String simpleName;
        String cid;
        C817570VvU c817570VvU = (C817570VvU) aCListenerS32S0200000_19.l0;
        SeriesStructV2 seriesStructV2 = (SeriesStructV2) aCListenerS32S0200000_19.l1;
        String str2 = seriesStructV2.watchedItem;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c817570VvU.getClass();
        String str4 = seriesStructV2.seriesId;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "challenge");
        if (c817570VvU.p) {
            str = "new_watch";
        } else {
            str = "continue_watch";
        }
        eventMapBuilder.appendParam("enter_method", str);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilder.appendParam("playlet_id", str4);
        eventMapBuilder.appendParam("group_id", str2);
        Challenge challenge = c817570VvU.f2354m;
        if (challenge != null && (cid = challenge.getCid()) != null) {
            str3 = cid;
        }
        eventMapBuilder.appendParam("tag_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_play_playlet", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.header.widget.PlayableSeriesWidget", "com.ss.android.ugc.aweme.challenge.ui.header.widget.PlayableSeriesWidget", "reportClickPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        PlayletServiceProvider.INSTANCE.activity().LIZ(c817570VvU.a, new Uri.Builder().appendQueryParameter("playlet_id", seriesStructV2.seriesId).appendQueryParameter("from", "challenge").appendQueryParameter("enter_method", "click").appendQueryParameter("group_id", str2).appendQueryParameter("from_order", "none").appendQueryParameter("hide_panel", "true").appendQueryParameter("log_extra", seriesStructV2.extra).appendQueryParameter("entrance", "tag_play_playlet").build(), true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.PlayableSeriesWidget$bindSeriesSourceButton$1", "com_ss_android_ugc_aweme_challenge_ui_header_widget_PlayableSeriesWidget$bindSeriesSourceButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String cid;
        String str;
        String string;
        SeriesStructV2 seriesStructV2;
        C817580VvV c817580VvV = (C817580VvV) aCListenerS32S0200000_19.l0;
        c817580VvV.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "challenge");
        eventMapBuilder.appendParam("enter_method", "list");
        Challenge challenge = c817580VvV.f2354m;
        String str2 = "";
        if (challenge == null || (cid = challenge.getCid()) == null) {
            cid = "";
        }
        eventMapBuilder.appendParam("tag_id", cid);
        Challenge challenge2 = c817580VvV.f2354m;
        if (challenge2 == null || (seriesStructV2 = challenge2.relatedSeriesSource) == null || (str = seriesStructV2.seriesId) == null) {
            str = "";
        }
        eventMapBuilder.appendParam("playlet_id", str);
        eventMapBuilder.appendParam("target_page", "playlet_list");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlet_list", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.header.widget.SeriesWidget", "com.ss.android.ugc.aweme.challenge.ui.header.widget.SeriesWidget", "reportClickPlayletBillboard", "()V", "0");
        C817580VvV c817580VvV2 = (C817580VvV) aCListenerS32S0200000_19.l0;
        Challenge challenge3 = (Challenge) aCListenerS32S0200000_19.l1;
        SeriesStructV2 seriesStructV22 = challenge3.relatedSeriesSource;
        Intrinsics.checkNotNull(seriesStructV22);
        String str3 = seriesStructV22.seriesRankInfo.rankSchema;
        if (str3 != null) {
            str2 = str3;
        }
        c817580VvV2.getClass();
        String simpleName = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "long_video_media", false, 2, (Object) null)) {
            string = Uri.parse(str2).buildUpon().appendQueryParameter("from_tag_id", challenge3.getCid()).appendQueryParameter("enter_from", "challenge").appendQueryParameter("type", C1331180kdV.LIZ(challenge3)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = str2;
        }
        C2249061Cth.LIZLLL();
        if (!C2249061Cth.LJFF.LJI(ViewUtils.getActivity(c817580VvV2.c), string)) {
            LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(c817580VvV2.a, str2, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.SeriesWidget$bindRank$1", "com_ss_android_ugc_aweme_challenge_ui_header_widget_SeriesWidget$bindRank$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) throws JSONException {
        String aid;
        Long lValueOf;
        RelevantLive relevantLive;
        String str;
        JSONObject jsonObject;
        JSONObject jSONObject;
        String aid2;
        Long lValueOf2;
        RelevantLive relevantLive2;
        RelevantLive relevantLive3;
        String str2;
        JSONObject jsonObject2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        RelevantLive relevantLive4;
        String str3;
        JSONObject jsonObject3;
        JSONObject jSONObjectOptJSONObject2;
        RelevantLive relevantLive5;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            C819800Vz5 c819800Vz5 = (C819800Vz5) aCListenerS32S0200000_19.l1;
            c819800Vz5.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_hot");
            eventMapBuilderNewBuilder.appendParam("enter_method", "video_bar");
            Aweme awemeLJJIJLIJ = c819800Vz5.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("video_id", aid);
            Aweme awemeLJJIJLIJ2 = c819800Vz5.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (relevantLive5 = awemeLJJIJLIJ2.relevantLive) != null) {
                lValueOf = Long.valueOf(relevantLive5.videoRelevantCategory);
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("video_live_label", lValueOf);
            try {
                Aweme awemeLJJIJLIJ3 = c819800Vz5.LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (relevantLive4 = awemeLJJIJLIJ3.relevantLive) != null && (str3 = relevantLive4.extra) != null && (jsonObject3 = JsonUtilKt.toJsonObject(str3)) != null && (jSONObjectOptJSONObject2 = jsonObject3.optJSONObject("inroom_params")) != null) {
                    long jOptLong = jSONObjectOptJSONObject2.optLong("linkmic_ktv_song_id");
                    if (jOptLong != 0) {
                        eventMapBuilderNewBuilder.appendParam("song_id", jOptLong);
                    }
                }
                Aweme awemeLJJIJLIJ4 = c819800Vz5.LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (relevantLive3 = awemeLJJIJLIJ4.relevantLive) != null && (str2 = relevantLive3.extra) != null && (jsonObject2 = JsonUtilKt.toJsonObject(str2)) != null && (jSONObjectOptJSONObject = jsonObject2.optJSONObject("inroom_params")) != null && (strOptString = jSONObjectOptJSONObject.optString("linkmic_ktv_song_name")) != null && strOptString.length() > 0) {
                    eventMapBuilderNewBuilder.appendParam("song_name", strOptString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee72", "lclent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_video_bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelevantLivePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelevantLivePresenter", "logClickEntrance", "()V", "0");
            C819800Vz5 c819800Vz52 = (C819800Vz5) aCListenerS32S0200000_19.l1;
            Context context = c819800Vz52.getQContext().context();
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundle = new Bundle();
            try {
                Aweme awemeLJJIJLIJ5 = c819800Vz52.LJJIJLIJ();
                if (awemeLJJIJLIJ5 != null && (relevantLive = awemeLJJIJLIJ5.relevantLive) != null && (str = relevantLive.extra) != null && (jsonObject = JsonUtilKt.toJsonObject(str)) != null) {
                    if (jsonObject.has("feed_params")) {
                        bundle.putString("live.intent.extra.RELEVANT_LIVE_REQ_PARAMS", JSONObjectProtectorUtils.getString(jsonObject, "feed_params"));
                    }
                    if (jsonObject.has("inroom_params")) {
                        String string = JSONObjectProtectorUtils.getString(jsonObject, "inroom_params");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        jSONObject = JsonUtilKt.toJsonObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    Aweme awemeLJJIJLIJ6 = c819800Vz52.LJJIJLIJ();
                    if (awemeLJJIJLIJ6 != null) {
                        aid2 = awemeLJJIJLIJ6.getAid();
                    } else {
                        aid2 = null;
                    }
                    jSONObject.put("video_id", aid2);
                    Aweme awemeLJJIJLIJ7 = c819800Vz52.LJJIJLIJ();
                    if (awemeLJJIJLIJ7 != null && (relevantLive2 = awemeLJJIJLIJ7.relevantLive) != null) {
                        lValueOf2 = Long.valueOf(relevantLive2.videoRelevantCategory);
                    } else {
                        lValueOf2 = null;
                    }
                    jSONObject.put("video_live_label", lValueOf2);
                    bundle.putString("live.intent.extra.RELEVANT_LIVE_EXTRA_PARAMS", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.pre.fee72", "strel3liv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
            if (iLiveService != null) {
                iLiveService.relevantLiveEnterDrawerFeed(context, "homepage_hot", "video_bar", bundle);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.q.pre.FeedBottomRelevantLivePresenter$onAsyncBind$2", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomRelevantLivePresenter$onAsyncBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        boolean zIsPaused;
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC19891312lQ interfaceC19891312lQ;
        Aweme aweme2;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext;
        ISimPlayer iSimPlayerLJIIJJI;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        FeedPlayerContext feedPlayerContext2;
        ISimPlayer iSimPlayerLJIIJJI2;
        ISimPlayer.IPlayState playState;
        AnonymousClass1457 anonymousClass1457 = ((FeedLVideoMidAdsBtnPresenter) aCListenerS32S0200000_19.l0).d;
        if (anonymousClass1457 != null) {
            anonymousClass1457.g = FreeSpaceBox.TYPE;
        }
        VideoItemParams videoItemParams = ((FeedLVideoMidAdsBtnPresenter) aCListenerS32S0200000_19.l0).a;
        if (videoItemParams != null && (interfaceC1659530tB63 = videoItemParams.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB63.feedPlayerContext()) != null && (iSimPlayerLJIIJJI2 = feedPlayerContext2.LJIIJJI()) != null && (playState = iSimPlayerLJIIJJI2.getPlayState()) != null) {
            zIsPaused = playState.isPaused();
        } else {
            zIsPaused = false;
        }
        VideoItemParams videoItemParams2 = ((FeedLVideoMidAdsBtnPresenter) aCListenerS32S0200000_19.l0).videoItemParams;
        if (videoItemParams2 != null && (interfaceC1659530tB62 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null && (iSimPlayerLJIIJJI = feedPlayerContext.LJIIJJI()) != null) {
            iSimPlayerLJIIJJI.seek(((C817310Vv4) aCListenerS32S0200000_19.l1).LIZLLL);
        }
        FeedLVideoMidAdsBtnPresenter feedLVideoMidAdsBtnPresenter = (FeedLVideoMidAdsBtnPresenter) aCListenerS32S0200000_19.l0;
        String simpleName = null;
        if (zIsPaused) {
            VideoItemParams videoItemParams3 = feedLVideoMidAdsBtnPresenter.a;
            if (videoItemParams3 != null) {
                interfaceC1659530tB6 = videoItemParams3.mFeedContext;
            } else {
                interfaceC1659530tB6 = null;
            }
            if ((interfaceC1659530tB6 instanceof IBaseListFragmentPanel) && (interfaceC19891312lQ = (InterfaceC19891312lQ) interfaceC1659530tB6) != null) {
                if (videoItemParams3 != null) {
                    aweme2 = videoItemParams3.getAweme();
                } else {
                    aweme2 = null;
                }
                interfaceC19891312lQ.handlePlay(aweme2);
            }
        } else {
            feedLVideoMidAdsBtnPresenter.getClass();
        }
        FeedLVideoMidAdsBtnPresenter feedLVideoMidAdsBtnPresenter2 = (FeedLVideoMidAdsBtnPresenter) aCListenerS32S0200000_19.l0;
        VideoItemParams videoItemParams4 = feedLVideoMidAdsBtnPresenter2.a;
        if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_landscape", "0");
            linkedHashMap.put("bar_text", feedLVideoMidAdsBtnPresenter2.n);
            linkedHashMap.put("bar_content_type", "button");
            C1697090u9g.LJIILJJIL(feedLVideoMidAdsBtnPresenter2.videoItemParams.getEventType(), "interstitial_ad_bar_click", linkedHashMap, aweme, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.pre.FeedLVideoMidAdsBtnPresenter$enterMidAd$1", "com_ss_android_ugc_aweme_longvideoplus_feed_presenter_FeedLVideoMidAdsBtnPresenter$enterMidAd$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$33(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        int iIntValue;
        ((NewContentAvailableGuidePresenter) aCListenerS32S0200000_19.l0).LLJJL("play");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS32S0200000_19.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        NewContentAvailableGuidePresenter newContentAvailableGuidePresenter = (NewContentAvailableGuidePresenter) aCListenerS32S0200000_19.l0;
        C815870Vsk c815870Vsk = newContentAvailableGuidePresenter.d;
        if (c815870Vsk != null) {
            Intrinsics.checkNotNull(c815870Vsk);
            GuideContentType guideContentTypeLJ = c815870Vsk.LJ();
            if (guideContentTypeLJ != null) {
                int i = C0ULD.LIZIZ[guideContentTypeLJ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C815870Vsk c815870Vsk2 = newContentAvailableGuidePresenter.d;
                            Intrinsics.checkNotNull(c815870Vsk2);
                            String strLIZJ = c815870Vsk2.LIZJ();
                            C815870Vsk c815870Vsk3 = newContentAvailableGuidePresenter.d;
                            Intrinsics.checkNotNull(c815870Vsk3);
                            RelatedVideoEnterParams relatedVideoEnterParams = new RelatedVideoEnterParams(strLIZJ, c815870Vsk3.LIZIZ(), "long_video", "related_video_page", "", "", "", "related", null, "0", "red_dot_popup", 65, null, -1, null, null, null, new RelatedVideoExtraParams(), null, null);
                            relatedVideoEnterParams.LJIIZILJ();
                            C1700180uEf.LIZ(newContentAvailableGuidePresenter.getQContext().context(), relatedVideoEnterParams);
                        }
                    } else {
                        IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                        Context context = newContentAvailableGuidePresenter.getQContext().context();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://playlet?playlet_id=");
                        C815870Vsk c815870Vsk4 = newContentAvailableGuidePresenter.d;
                        Intrinsics.checkNotNull(c815870Vsk4);
                        sb.append(c815870Vsk4.LIZJ());
                        sb.append("&from=lvideo_page&enter_method=red_dot_popup&from_order=");
                        C815870Vsk c815870Vsk5 = newContentAvailableGuidePresenter.d;
                        Intrinsics.checkNotNull(c815870Vsk5);
                        Integer numLJII = c815870Vsk5.LJII();
                        if (numLJII != null) {
                            iIntValue = numLJII.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        sb.append(iIntValue);
                        iPlayletActivityStartServiceActivity.LIZ(context, Uri.parse(StringBuilderCache.release(sb)), true);
                    }
                } else {
                    Context context2 = newContentAvailableGuidePresenter.getQContext().context();
                    C815870Vsk c815870Vsk6 = newContentAvailableGuidePresenter.d;
                    Intrinsics.checkNotNull(c815870Vsk6);
                    C923160a1P c923160a1P = new C923160a1P(context2, Long.parseLong(c815870Vsk6.LIZJ()));
                    AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                    abstractC922680a0d.LJ = "lvideo_page";
                    abstractC922680a0d.LJFF = "red_dot_popup";
                    LiveOuterService.LLLLLLIL().LJJLIL();
                    C620150ODy.LIZ.LIZJ(c923160a1P);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pre.NewContentAvailableGuidePresenter$showGuide$1$bottomView$1$1", "com_ss_android_ugc_aweme_lvideo_theater_newui_presenter_NewContentAvailableGuidePresenter$showGuide$1$bottomView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String simpleName;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0200000_19.l0)) {
            String strLJJLIIIJ = ((IAPRePurchaseBtnPresenter) aCListenerS32S0200000_19.l1).LJJLIIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repurchaseBtnTv onClick ,statue = ");
            sb.append(((IAPRePurchaseBtnPresenter) aCListenerS32S0200000_19.l1).x.name());
            ALog.i(strLJJLIIIJ, StringBuilderCache.release(sb));
            final IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter = (IAPRePurchaseBtnPresenter) aCListenerS32S0200000_19.l1;
            CeRePurChaseButtonStatus ceRePurChaseButtonStatus = iAPRePurchaseBtnPresenter.x;
            if (ceRePurChaseButtonStatus == CeRePurChaseButtonStatus.PRICE) {
                final int currentTextColor = 0;
                if (!iAPRePurchaseBtnPresenter.LJJLI()) {
                    iAPRePurchaseBtnPresenter.LJJJLL(false);
                } else if (iAPRePurchaseBtnPresenter.x != CeRePurChaseButtonStatus.CONFIRM && !iAPRePurchaseBtnPresenter.C) {
                    ALog.i(iAPRePurchaseBtnPresenter.LJJLIIIJ(), "doOnPriceClick start do change2 confirm btn");
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f, 1.0f).setDuration(400L);
                    InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(0.25d, 0.1d, 0.25d, 1.0d);
                    DuxTextView duxTextView = iAPRePurchaseBtnPresenter.f11554t;
                    if (duxTextView != null) {
                        currentTextColor = duxTextView.getCurrentTextColor();
                    }
                    duration.setInterpolator(interpolatorC699100RNp);
                    duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Vrj
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float fFloatValue = ((Float) animatedValue).floatValue();
                            int alphaComponent = ColorUtils.setAlphaComponent(currentTextColor, (int) (255 * fFloatValue));
                            if (fFloatValue == 0.0f) {
                                iAPRePurchaseBtnPresenter.LJJLIIIJJI();
                            }
                            DuxTextView duxTextView2 = iAPRePurchaseBtnPresenter.f11554t;
                            if (duxTextView2 != null) {
                                duxTextView2.setTextColor(alphaComponent);
                            }
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0Vrk
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            String aid;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter2 = iAPRePurchaseBtnPresenter;
                            CeRePurChaseButtonStatus ceRePurChaseButtonStatus2 = CeRePurChaseButtonStatus.CONFIRM;
                            iAPRePurchaseBtnPresenter2.x = ceRePurChaseButtonStatus2;
                            NextLiveData<C815260Vrl> nextLiveData = iAPRePurchaseBtnPresenter2.LJJLIIIIJ().j;
                            IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter3 = iAPRePurchaseBtnPresenter;
                            String str2 = iAPRePurchaseBtnPresenter3.q;
                            Aweme awemeLJJIJLIJ = iAPRePurchaseBtnPresenter3.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null) {
                                aid = awemeLJJIJLIJ.getAid();
                            } else {
                                aid = null;
                            }
                            C094Z.LJI(nextLiveData, new C815260Vrl(str2, aid, CeRePurChaseButtonStatus.PRICE, ceRePurChaseButtonStatus2));
                            iAPRePurchaseBtnPresenter.LJJLIIIJJI();
                            iAPRePurchaseBtnPresenter.C = false;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation, boolean z) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation, z);
                            iAPRePurchaseBtnPresenter.C = true;
                        }
                    });
                    duration.start();
                }
            } else if (ceRePurChaseButtonStatus == CeRePurChaseButtonStatus.CONFIRM) {
                iAPRePurchaseBtnPresenter.LJJJLL(true);
            }
            IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter2 = (IAPRePurchaseBtnPresenter) aCListenerS32S0200000_19.l1;
            int i = C775420UNd.LIZ[iAPRePurchaseBtnPresenter2.x.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    str = "ce_paidcontent_iapbutton_doubleclick";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "ce_paidcontent_iapbutton_click";
            }
            String str2 = iAPRePurchaseBtnPresenter2.h;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            iAPRePurchaseBtnPresenter2.LJJJJLI(eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("button_type", iAPRePurchaseBtnPresenter2.D);
            C1697090u9g.LJIILJJIL(str2, str, eventMapBuilderNewBuilder.builder(), iAPRePurchaseBtnPresenter2.LJJIJLIJ(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.bot.IAPRePurchaseBtnPresenter$setViewsState$1$invoke$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_repurchase_bottom_IAPRePurchaseBtnPresenter$setViewsState$1$invoke$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String eventType;
        String str;
        SeriesStructV2 seriesStructV2;
        long j;
        String authorUid;
        String seriesId;
        SeriesStructV2 seriesStructV22;
        FeedParam feedParamLJJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((LinearLayout) aCListenerS32S0200000_19.l0)) {
            Aweme aweme = ((C817590VvW) aCListenerS32S0200000_19.l1).a;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            VideoItemParams videoItemParams = ((C817590VvW) aCListenerS32S0200000_19.l1).videoItemParams;
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                eventType = feedParamLJJ.getEventType();
            } else {
                eventType = null;
            }
            String str2 = "";
            if (Intrinsics.areEqual(eventType, "others_homepage")) {
                eventType = "postwork_list";
            } else if (Intrinsics.areEqual(eventType, "playlet")) {
                eventType = "profile_playlet_tab";
            } else if (eventType == null) {
                eventType = "";
            }
            JSONObject jSONObjectT = ((C817590VvW) aCListenerS32S0200000_19.l1).T();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createOne ");
            sb.append("playlet");
            sb.append(" + ");
            if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null) {
                str = seriesStructV22.seriesName;
            } else {
                str = null;
            }
            sb.append(str);
            ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb));
            if (!AccountProxyService.get().userService().isLogin()) {
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                    seriesId = aweme.getSeriesId();
                } else {
                    authorUid = null;
                    seriesId = null;
                }
                C1700740uFZ.LIZLLL(2, authorUid, seriesId);
            } else if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && seriesStructV2.stats != null) {
                String seriesId2 = aweme.getSeriesId();
                Intrinsics.checkNotNullExpressionValue(seriesId2, "getSeriesId(...)");
                if (seriesId2.length() != 0) {
                    SeriesItemPaidInfoStruct seriesItemPaidInfoStruct = aweme.seriesPaidInfo;
                    if (seriesItemPaidInfoStruct != null) {
                        j = seriesItemPaidInfoStruct.itemPrice;
                    } else {
                        j = 10;
                    }
                    String seriesId3 = aweme.getSeriesId();
                    Intrinsics.checkNotNullExpressionValue(seriesId3, "getSeriesId(...)");
                    SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                    Intrinsics.checkNotNull(seriesStructV23);
                    Long lValueOf = Long.valueOf(seriesStructV23.stats.currentEpisode);
                    String aid = aweme.getAid();
                    if (aid != null) {
                        str2 = aid;
                    }
                    C1700740uFZ.LJFF(seriesId3, lValueOf, str2, j, 2, jSONObjectT);
                    C1700740uFZ.LIZ(2, eventType, aweme.getSeriesId(), aweme.getAid(), jSONObjectT);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pay.pre.PlayletPaymentPresenter$onBindSafe$4", "com_ss_android_ugc_aweme_playlet_payment_presenter_PlayletPaymentPresenter$onBindSafe$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        String eventType;
        String str;
        long jLongValue;
        String uid;
        String str2;
        User user;
        FeedParam feedParamLJJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((LinearLayout) aCListenerS32S0200000_19.l0)) {
            Aweme aweme = ((C817590VvW) aCListenerS32S0200000_19.l1).a;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            VideoItemParams videoItemParams = ((C817590VvW) aCListenerS32S0200000_19.l1).videoItemParams;
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                eventType = feedParamLJJ.getEventType();
            } else {
                eventType = null;
            }
            if (Intrinsics.areEqual(eventType, "others_homepage")) {
                eventType = "postwork_list";
            } else if (Intrinsics.areEqual(eventType, "playlet")) {
                eventType = "profile_playlet_tab";
            } else if (eventType == null) {
                eventType = "";
            }
            JSONObject jSONObjectT = ((C817590VvW) aCListenerS32S0200000_19.l1).T();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAll ");
            sb.append("playlet");
            sb.append(" + ");
            if (seriesStructV2 != null) {
                str = seriesStructV2.seriesName;
            } else {
                str = null;
            }
            sb.append(str);
            ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb));
            if (!AccountProxyService.get().userService().isLogin()) {
                if (seriesStructV2 != null && (user = seriesStructV2.author) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                    if (seriesStructV2 == null) {
                        str2 = null;
                    }
                    C1700740uFZ.LIZLLL(1, uid, str2);
                }
                str2 = seriesStructV2.seriesId;
                C1700740uFZ.LIZLLL(1, uid, str2);
            } else if (seriesStructV2 != null && seriesStructV2.stats != null) {
                Long l = seriesStructV2.seriesPrice;
                if (l != null && l.longValue() > 0) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 15;
                }
                String seriesId = seriesStructV2.seriesId;
                Intrinsics.checkNotNullExpressionValue(seriesId, "seriesId");
                C1700740uFZ.LJFF(seriesId, Long.valueOf(seriesStructV2.stats.currentEpisode), "", jLongValue, 1, jSONObjectT);
                C1700740uFZ.LIZ(1, eventType, seriesStructV2.seriesId, null, jSONObjectT);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pay.pre.PlayletPaymentPresenter$onBindSafe$5", "com_ss_android_ugc_aweme_playlet_payment_presenter_PlayletPaymentPresenter$onBindSafe$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) {
        C0VXJ c0vxj;
        C812630VnW c812630VnW;
        VideoItemParams videoItemParams;
        Video video;
        String searchParams;
        String str;
        String eventType;
        String authorUid;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        VideoItemParams videoItemParams3;
        VideoItemParams videoItemParams4;
        FeedParam feedParamLJJ;
        Activity activityP;
        FeedPlayerContext feedPlayerContext;
        SearchVideoAbstractSectionViewHolder searchVideoAbstractSectionViewHolder = (SearchVideoAbstractSectionViewHolder) aCListenerS32S0200000_19.l0;
        String simpleName = null;
        if (searchVideoAbstractSectionViewHolder.h >= 0 && (c812630VnW = (c0vxj = (C0VXJ) aCListenerS32S0200000_19.l1).c) != null && (videoItemParams = c812630VnW.LIZ) != null && (video = videoItemParams.getAweme().getVideo()) != null) {
            float duration = (searchVideoAbstractSectionViewHolder.h / video.getDuration()) * 100.0f;
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.seek(videoItemParams.getAweme(), duration);
            }
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB62 != null && (activityP = interfaceC1659530tB62.getActivityP()) != null) {
                IDuxToastOperation iDuxToastOperation = c0vxj.d;
                if (iDuxToastOperation != null) {
                    iDuxToastOperation.dismiss();
                }
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已定位至 ");
                sb.append((Object) searchVideoAbstractSectionViewHolder.a.getText());
                c0vxj.d = duxToastV2.LJFF(activityP, new DuxToastContent.DuxToastTextContent(StringBuilderCache.release(sb)), null, new DuxToastCenterLocation(0, 0), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, false, false);
            }
            Integer value = c0vxj.a.LIZLLL.getValue();
            int adapterPosition = searchVideoAbstractSectionViewHolder.getAdapterPosition();
            if (value == null || value.intValue() != adapterPosition) {
                c0vxj.a.LIZLLL.setValue(Integer.valueOf(searchVideoAbstractSectionViewHolder.getAdapterPosition()));
            }
            SearchJson searchJson = SearchJson.LIZ;
            C812630VnW c812630VnW2 = c0vxj.c;
            if (c812630VnW2 != null && (videoItemParams4 = c812630VnW2.LIZ) != null && (feedParamLJJ = videoItemParams4.LJJ()) != null) {
                searchParams = feedParamLJJ.getSearchParams();
            } else {
                searchParams = null;
            }
            searchJson.getClass();
            JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
            C812630VnW c812630VnW3 = c0vxj.c;
            if (c812630VnW3 != null && c812630VnW3.LIZIZ) {
                str = "video_text";
            } else {
                str = "inner_video_abstract";
            }
            SearchVideoAbstractEvent searchVideoAbstractEvent = new SearchVideoAbstractEvent("video_abstract_page_click");
            searchVideoAbstractEvent.appendCustomParams("button_type", "click_timestamp");
            C812630VnW c812630VnW4 = c0vxj.c;
            if (c812630VnW4 != null && (videoItemParams3 = c812630VnW4.LIZ) != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            searchVideoAbstractEvent.enterFrom(eventType);
            SearchVideoAbstractEvent searchVideoAbstractEvent2 = searchVideoAbstractEvent;
            C812630VnW c812630VnW5 = c0vxj.c;
            if (c812630VnW5 != null && (videoItemParams2 = c812630VnW5.LIZ) != null && (aweme = videoItemParams2.getAweme()) != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            searchVideoAbstractEvent2.appendCustomParams("author_id", authorUid);
            searchVideoAbstractEvent2.LJIL(jSONObjectLJ.optString("search_id"));
            searchVideoAbstractEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
            searchVideoAbstractEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
            searchVideoAbstractEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
            searchVideoAbstractEvent2.appendCustomParams("source", str);
            searchVideoAbstractEvent2.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videoabstract.SearchVideoAbstractSectionAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_search_videoabstract_SearchVideoAbstractSectionAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View curItemView) {
        InterfaceC820910W2c interfaceC820910W2c;
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        aCListenerS32S0200000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS32S0200000_19.l0).setChecked(curItemView);
        int i = 1;
        if (curItemView.getId() == R.id.xxh && 1 == ((C0W0I) aCListenerS32S0200000_19.l1).d) {
            Object obj = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
            if ((obj instanceof Dialog) && (dialog3 = (Dialog) obj) != null) {
                dialog3.dismiss();
            }
        } else if (curItemView.getId() == R.id.xxt && 2 == ((C0W0I) aCListenerS32S0200000_19.l1).d) {
            Object obj2 = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
            if ((obj2 instanceof Dialog) && (dialog2 = (Dialog) obj2) != null) {
                dialog2.dismiss();
            }
        } else {
            C0W0I c0w0i = (C0W0I) aCListenerS32S0200000_19.l1;
            int i2 = c0w0i.d;
            if (i2 != 1 && i2 != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("entertainment tab status invalid, cur tab statis is ");
                sb.append(c0w0i.d);
                CrashlyticsWrapper.log(3, "PrivacyActivity", StringBuilderCache.release(sb));
            } else if (!c0w0i.e) {
                c0w0i.e = true;
                if (i2 != 2) {
                    i = 2;
                }
                PrivacySettingViewModel privacySettingViewModel = c0w0i.f;
                if (privacySettingViewModel != null && (interfaceC820910W2c = privacySettingViewModel.c) != null) {
                    interfaceC820910W2c.LIZLLL(0L);
                }
                PrivacySettingViewModel privacySettingViewModel2 = c0w0i.f;
                if (privacySettingViewModel2 != null) {
                    privacySettingViewModel2.al1(i, "entertainment_tab", new ALambdaS123S0101000_19(c0w0i, i, 8));
                }
            }
            Object obj3 = (ISettingControlItemDialog) aCListenerS32S0200000_19.l0;
            if ((obj3 instanceof Dialog) && (dialog = (Dialog) obj3) != null) {
                dialog.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS32S0200000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerEntertainmentFragment$setTabItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerEntertainmentFragment$setTabItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS32S0200000_19 aCListenerS32S0200000_19, View view) throws Resources.NotFoundException {
        String simpleName;
        boolean z;
        boolean z2;
        boolean z3;
        if (((C20634715i2) aCListenerS32S0200000_19.l1).isViewValid() && ((C20634715i2) aCListenerS32S0200000_19.l1).getActivity() != null && ((C20634715i2) aCListenerS32S0200000_19.l1).getContext() != null) {
            String str = (String) ((View) aCListenerS32S0200000_19.l0).getTag();
            ((C20634715i2) aCListenerS32S0200000_19.l1).P1 = true;
            if (TextUtils.equals(str, "digg_push") || TextUtils.equals(str, "comment_push") || TextUtils.equals(str, "collect_push") || TextUtils.equals(str, "mention_push") || TextUtils.equals(str, "follow_push") || TextUtils.equals(str, "mate_apply_push")) {
                C20634715i2 c20634715i2 = (C20634715i2) aCListenerS32S0200000_19.l1;
                int iIntValue = ((Integer) ((HashMap) c20634715i2.C1).get(str)).intValue();
                ArrayList arrayList = new ArrayList();
                SettingBottomPushCheckDialog settingBottomPushCheckDialog = new SettingBottomPushCheckDialog(c20634715i2.getActivity(), iIntValue, arrayList, null);
                c20634715i2.CV(str, arrayList, settingBottomPushCheckDialog);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingBottomPushCheckDialog);
            }
            if (TextUtils.equals(str, "update_video_push")) {
                C20634715i2 c20634715i22 = (C20634715i2) aCListenerS32S0200000_19.l1;
                int iIntValue2 = ((Integer) ((HashMap) c20634715i22.C1).get("update_video_push")).intValue();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                SettingBottomPushCheckDialog settingBottomPushCheckDialog2 = new SettingBottomPushCheckDialog(c20634715i22.getActivity(), iIntValue2, arrayList2, arrayList3, null, true);
                c20634715i22.CV("update_video_push", arrayList2, settingBottomPushCheckDialog2);
                if (C19471010zp.LIZIZ.LIZIZ() || C821460W4f.LIZ()) {
                    arrayList3.add(new C1291704um(R.id.xxg, c20634715i22.getString(R.string.__res_0x7f117fa3), 1, new ACListenerS32S0200000_19(c20634715i22, settingBottomPushCheckDialog2, 45)));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingBottomPushCheckDialog2);
            }
            if (TextUtils.equals(str, "update_live_push")) {
                C20634715i2 c20634715i23 = (C20634715i2) aCListenerS32S0200000_19.l1;
                int iIntValue3 = ((Integer) ((HashMap) c20634715i23.C1).get("update_live_push")).intValue();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                SettingBottomPushCheckDialog settingBottomPushCheckDialog3 = new SettingBottomPushCheckDialog(c20634715i23.getActivity(), iIntValue3, arrayList4, arrayList5, null, true);
                c20634715i23.CV("update_live_push", arrayList4, settingBottomPushCheckDialog3);
                if (LiveOuterService.LLLLLLIL().LJJLJ().LIZ() || C821460W4f.LIZ()) {
                    arrayList5.add(new C1291704um(R.id.xxg, c20634715i23.getString(R.string.__res_0x7f117b8c), 0, new ACListenerS16S0200000_2(c20634715i23, settingBottomPushCheckDialog3, 1014)));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingBottomPushCheckDialog3);
            }
            if (((HashSet) ((C20634715i2) aCListenerS32S0200000_19.l1).b2).contains(str)) {
                CommonItemView commonItemView = (CommonItemView) ((View) aCListenerS32S0200000_19.l0);
                int i = 1;
                int i2 = !commonItemView.LJIIIZ() ? 1 : 0;
                if (i2 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                commonItemView.setChecked(z3);
                if (str != null && str.equals("when_to_push")) {
                    ((C20634715i2) aCListenerS32S0200000_19.l1).getClass();
                    if (i2 != 1) {
                        i = 2;
                    }
                    i2 = i;
                }
                ((C20634715i2) aCListenerS32S0200000_19.l1).BV(i2, str);
            }
            if (TextUtils.equals(str, "familiar_tab_yellow_point") || TextUtils.equals(str, "follow_tab_yellow_point")) {
                CommonItemView commonItemView2 = (CommonItemView) ((View) aCListenerS32S0200000_19.l0);
                int i3 = !commonItemView2.LJIIIZ() ? 1 : 0;
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                commonItemView2.setChecked(z);
                ((C20634715i2) aCListenerS32S0200000_19.l1).BV(i3, str);
                Map<String, String> map = C0W50.LIZ;
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C0W50.LIZLLL(str, z2, "notification_setting");
            }
            if (TextUtils.equals(str, "im_chat_and_voip")) {
                HashMap map2 = new HashMap();
                map2.put("previous_page", "notification_setting");
                map2.put("enter_method", "click_button");
                Context context = ((C20634715i2) aCListenerS32S0200000_19.l1).getContext();
                if (context != null) {
                    Intent intent = new Intent(context, (Class<?>) IMPushSettingActivity.class);
                    intent.putExtra("mob_value", map2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0200000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.v3.NoticeSettingManagerFragmentV3$4", "com_ss_android_ugc_aweme_setting_serverpush_v3_NoticeSettingManagerFragmentV3$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS32S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
