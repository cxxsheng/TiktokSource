package Y;

import X.AbstractC922540a0P;
import X.C0XNL;
import X.C1027220cjF;
import X.C1281390jLC;
import X.C1295704vQ;
import X.C1320190kLm;
import X.C1485210odw;
import X.C1486070ofK;
import X.C1665280tKN;
import X.C17K7;
import X.C19UD;
import X.C19UQ;
import X.C19UX;
import X.C19V0;
import X.C1EWD;
import X.C1EWF;
import X.C21588019Tv;
import X.C21590019Up;
import X.C21621519co;
import X.C2329561G0p;
import X.C269030AZm;
import X.C274780Aj3;
import X.C289910BHu;
import X.C300850Bk0;
import X.C405390FoE;
import X.C620150ODy;
import X.C914510ZnS;
import X.C914520ZnT;
import X.C915720ZpP;
import X.C916540Zqj;
import X.C917780Zsj;
import X.C917790Zsk;
import X.C920120ZwV;
import X.C920620ZxJ;
import X.C921650Zyy;
import X.C922550a0Q;
import X.C923160a1P;
import X.C930390aD4;
import X.C930420aD7;
import X.C932890aH6;
import X.C937470aOU;
import X.C940470aTK;
import X.C940830aTu;
import X.C945520abT;
import X.C945940ac9;
import X.C945960acB;
import X.C946340acn;
import X.C946380acr;
import X.C946620adF;
import X.C946840adb;
import X.C952920anP;
import X.C952950anS;
import X.C953280anz;
import X.C954440apr;
import X.C954450aps;
import X.C957930avU;
import X.C987930bhs;
import X.C997350bx4;
import X.InterfaceC21621619cp;
import X.InterfaceC2270331Dmu;
import X.InterfaceC647430PKw;
import X.InterfaceC921980ZzV;
import X.InterfaceC946280ach;
import X.InterfaceC946940adl;
import X.InterfaceC954850aqW;
import X.InterfaceC958000avb;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.ActionConfig;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBroadcastConfig;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.event.EventHub;
import com.bytedance.android.live.profile.event.SpreadStateType;
import com.bytedance.android.live.profile.ui.component.ProfileCommonComponent;
import com.bytedance.android.live.profile.ui.component.ProfileDynamicOperateComponent;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import com.bytedance.android.livesdk.commerce.LiveGoodsDialogFragment;
import com.bytedance.android.livesdk.config.LIVE_FINISH_URGE_LIVE_CONFIG;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.V3Utils$TYPE;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewLiveAnchorPointData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiteEnterContainerOpt;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.viewholder.FormatLivePlayerViewHolder;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget;
import com.ss.android.ugc.aweme.feed.widget.PreviewBottomFollowWidget;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor.BroadcastAnchorFrequencyCheckHelper;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor.LiveBroadcastAnchorGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler;
import com.ss.android.ugc.aweme.feed.widget.extendarea.view.GoldTaskPlatformExtendAreaView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.header.PlayletCommentHeaderView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.others.LiveNotice;
import com.ss.android.ugc.aweme.others.LiveNoticeSubscribeResponse;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS61S0200100_22;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ACListenerS35S0200000_22 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$0(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$0(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$1(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$1(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$10(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$10(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$11(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$11(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$12(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$12(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$13(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$13(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$14(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$14(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$15(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$15(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$16(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$16(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$17(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$17(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$18(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$18(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$19(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$19(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$2(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$2(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$20(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$20(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$21(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$21(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$22(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$22(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$23(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$23(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$24(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$24(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$25(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$25(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$26(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$26(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$27(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$27(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$28(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$28(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$29(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$29(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$3(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$3(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$30(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$30(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$31(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$31(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$32(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$32(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$33(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$33(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$34(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$34(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$35(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$35(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$36(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$36(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$37(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$37(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$38(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$38(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$39(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$39(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$4(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$4(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$40(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$40(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$41(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$41(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$42(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$42(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$43(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$43(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$44(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$44(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$45(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$45(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$5(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$5(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$6(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$6(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$7(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$7(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$8(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$8(aCListenerS35S0200000_22, view);
        }
    }

    public static final void onClick$9(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS35S0200000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0200000_22.class.getName());
            LIZ$9(aCListenerS35S0200000_22, view);
        }
    }

    public static void LIZ$0(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        ((C914510ZnS) aCListenerS35S0200000_22.l0).b.LJFF(0, 20, ((C914520ZnT) aCListenerS35S0200000_22.l1).e, "", true);
        ((C914510ZnS) aCListenerS35S0200000_22.l0).c.J(((C914520ZnT) aCListenerS35S0200000_22.l1).e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ada.PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_adapter_PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        ((C914510ZnS) aCListenerS35S0200000_22.l0).b.LJFF(0, 20, ((C914520ZnT) aCListenerS35S0200000_22.l1).e, "", true);
        ((C914510ZnS) aCListenerS35S0200000_22.l0).c.J(((C914520ZnT) aCListenerS35S0200000_22.l1).e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ada.PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$2", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_adapter_PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        ((C914510ZnS) aCListenerS35S0200000_22.l0).b.LJFF(0, 20, ((C914520ZnT) aCListenerS35S0200000_22.l1).e, "", true);
        ((C914510ZnS) aCListenerS35S0200000_22.l0).c.J(((C914520ZnT) aCListenerS35S0200000_22.l1).e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ada.PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$4", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_adapter_PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        EnterRoomManager enterRoomManager = ((LivePluginEnterGuideHandler) aCListenerS35S0200000_22.l0).LIZ.q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        final Aweme aweme = (Aweme) aCListenerS35S0200000_22.l1;
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpa
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "LivePluginEnterGuideHandler";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IRoom liveRoom = aweme.getLiveRoom();
                if (liveRoom != null) {
                    AwemeUtilsKt.toRoom(liveRoom);
                }
                C915840Zpb.LIZ(params);
                params.putBoolean("enter_room_from_button", true);
            }
        });
        String simpleName = null;
        executeManager.LIZ(null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.ha.LivePluginEnterGuideHandler$bind$1", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_handler_LivePluginEnterGuideHandler$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        aCListenerS35S0200000_22.getClass();
        C952920anP c952920anP = new C952920anP(V3Utils$TYPE.CLICK.mType);
        c952920anP.LIZ.put("room_id", String.valueOf(((LiveGoodsDialogFragment) aCListenerS35S0200000_22.l0).roomId));
        c952920anP.LIZ.put("anchor_id", String.valueOf(((LiveGoodsDialogFragment) aCListenerS35S0200000_22.l0).userId));
        c952920anP.LIZ.put("commodity_id", ((C952950anS) aCListenerS35S0200000_22.l1).LJ());
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("hotsoonlive_commodity_click", c952920anP.LIZ);
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().handleSchema(((LiveGoodsDialogFragment) aCListenerS35S0200000_22.l0).getActivity(), ((C952950anS) aCListenerS35S0200000_22.l1).LIZIZ(), new Bundle());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.com2.LiveGoodsDialogFragment$onViewCreated$4$bind$2", "com_bytedance_android_livesdk_commerce_LiveGoodsDialogFragment$onViewCreated$4$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$12(Y.ACListenerS35S0200000_22 r10, android.view.View r11) {
        /*
            r10.getClass()
            java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r2 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r2
            android.content.Context r1 = r11.getContext()
            java.lang.Object r0 = r10.l0
            com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage r0 = (com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage) r0
            java.lang.String r0 = r0.r
            r2.handle(r1, r0)
            java.lang.Object r0 = r10.l1
            com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager) r0
            com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui.ChatCarnivalView r0 = r0.LJIIJ()
            X.0ZpH r9 = r0.getCurrentMsg()
            java.lang.Object r0 = r10.l1
            com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager) r0
            java.lang.String r6 = r0.LJII()
            java.lang.String r0 = "carnivalType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r8 = 0
            if (r9 == 0) goto L9e
            long r0 = r9.LJ()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            if (r7 == 0) goto L9e
            long r3 = r7.longValue()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L91
            java.lang.String r1 = "prop"
        L4f:
            java.lang.String r0 = "trigger_type"
            r5.put(r0, r1)
            if (r9 == 0) goto L5e
            long r0 = r9.getMessageId()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
        L5e:
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r0 = "comment_carnival_ID"
            r5.put(r0, r1)
            if (r9 == 0) goto L72
            java.util.Map r0 = r9.LIZJ()
            if (r0 == 0) goto L72
            r5.putAll(r0)
        L72:
            java.lang.String r0 = "carnival_type"
            r5.put(r0, r6)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            X.0Aj3 r1 = new X.0Aj3
            r1.<init>()
            r0 = 0
            r2[r0] = r1
            r1 = 1
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_comment_carnival_tray_click"
            r3.sendLog(r0, r5, r2)
            goto La1
        L91:
            long r3 = r7.longValue()
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L9e
            java.lang.String r1 = "setting"
            goto L4f
        L9e:
            java.lang.String r1 = ""
            goto L4f
        La1:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Leb
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Leb
            if (r0 == 0) goto Lf7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Leb
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Leb
            if (r0 == 0) goto Lf7
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Leb
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Leb
            r2.<init>()     // Catch: java.lang.Exception -> Leb
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Leb
            r2.append(r0)     // Catch: java.lang.Exception -> Leb
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Leb
            java.lang.String r0 = r10.toString()     // Catch: java.lang.Exception -> Leb
            r2.append(r0)     // Catch: java.lang.Exception -> Leb
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Leb
            java.lang.Class r0 = r11.getClass()     // Catch: java.lang.Exception -> Leb
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Leb
            r2.append(r0)     // Catch: java.lang.Exception -> Leb
            r2.append(r1)     // Catch: java.lang.Exception -> Leb
            r2.append(r3)     // Catch: java.lang.Exception -> Leb
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Leb
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Leb
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Leb
            return
        Leb:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.int.pub.top4.car35.DanmakuCarnivalTrayManager$DanmakuCarnivalListener$setTrayClickListener$1"
            java.lang.String r2 = "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_carnival_DanmakuCarnivalTrayManager$DanmakuCarnivalListener$setTrayClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lf7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS35S0200000_22.LIZ$12(Y.ACListenerS35S0200000_22, android.view.View):void");
    }

    public static void LIZ$13(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Aweme awemeLJIJJ;
        AwemeRawAd awemeRawAdLIZIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            C997350bx4 c997350bx4 = (C997350bx4) aCListenerS35S0200000_22.l1;
            C987930bhs c987930bhs = c997350bx4.o;
            if (c987930bhs != null) {
                c987930bhs.f = c997350bx4.c.T();
                c987930bhs.g = true;
            }
            ((C997350bx4) aCListenerS35S0200000_22.l1).LJJI();
            Aweme awemeLJIJJ2 = ((C997350bx4) aCListenerS35S0200000_22.l1).LJIJJ();
            if (awemeLJIJJ2 != null && awemeLJIJJ2.isAd() && (awemeLJIJJ = ((C997350bx4) aCListenerS35S0200000_22.l1).LJIJJ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIJJ)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                AdLogService.LJI().onAdEventWithRefer("draw_ad", "otherclick", awemeRawAdLIZIZ, MiPushMessage.KEY_TITLE).LJIIIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2VideoCommonPresent$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2VideoCommonPresent$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Aweme awemeLJIJJ;
        AwemeRawAd awemeRawAdLIZIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            C997350bx4 c997350bx4 = (C997350bx4) aCListenerS35S0200000_22.l1;
            C987930bhs c987930bhs = c997350bx4.o;
            if (c987930bhs != null) {
                c987930bhs.f = c997350bx4.c.T();
                c987930bhs.g = true;
            }
            ((C997350bx4) aCListenerS35S0200000_22.l1).LJJI();
            Aweme awemeLJIJJ2 = ((C997350bx4) aCListenerS35S0200000_22.l1).LJIJJ();
            if (awemeLJIJJ2 != null && awemeLJIJJ2.isAd() && (awemeLJIJJ = ((C997350bx4) aCListenerS35S0200000_22.l1).LJIJJ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIJJ)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                AdLogService.LJI().onAdEventWithRefer("draw_ad", "otherclick", awemeRawAdLIZIZ, "cover").LJIIIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2VideoCommonPresent$initView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2VideoCommonPresent$initView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String aid;
        Boolean boolValueOf;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).useRecommendChapterDirectly();
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String chapterType = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getChapterType();
            DuxRadio duxRadio = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).bottomAutoApplyRadio;
            if (duxRadio != null) {
                boolValueOf = Boolean.valueOf(duxRadio.isChecked());
            } else {
                boolValueOf = null;
            }
            c21588019Tv.getClass();
            C21588019Tv.LJIIJ(boolValueOf, eventType, aid, chapterType, "use");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String eventType2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            C19UD c19ud = C19UD.LIZ;
            Context context = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext();
            ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
            Aweme aweme = chapterListDialogFragment.aweme;
            VideoItemParams videoItemParams = chapterListDialogFragment.videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            c19ud.getClass();
            C19UD.LJIIIIZZ(context, aweme, eventType, true, null);
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
            if (videoItemParams2 != null) {
                eventType2 = videoItemParams2.getEventType();
            } else {
                eventType2 = null;
            }
            Aweme aweme2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
            c21588019Tv.getClass();
            C21588019Tv.LIZIZ(eventType2, aweme2, 1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initChapterHeaderLabel$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initChapterHeaderLabel$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String eventType2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            C19UD c19ud = C19UD.LIZ;
            Context context = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext();
            ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
            Aweme aweme = chapterListDialogFragment.aweme;
            VideoItemParams videoItemParams = chapterListDialogFragment.videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            c19ud.getClass();
            C19UD.LJIIIIZZ(context, aweme, eventType, false, null);
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
            if (videoItemParams2 != null) {
                eventType2 = videoItemParams2.getEventType();
            } else {
                eventType2 = null;
            }
            Aweme aweme2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
            c21588019Tv.getClass();
            C21588019Tv.LIZIZ(eventType2, aweme2, 2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initChapterHeaderLabel$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initChapterHeaderLabel$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        C17K7 c17k7 = ((C914510ZnS) aCListenerS35S0200000_22.l0).b;
        TypeIntrinsics.asMutableCollection(c17k7.LIZJ).remove(((C914520ZnT) aCListenerS35S0200000_22.l1).e);
        Map<String, List<String>> mapLJII = c17k7.LJII();
        mapLJII.put(String.valueOf(c17k7.LJIIIIZZ), c17k7.LIZJ);
        PluginProperty<Map<String, List<String>>> pluginProperty = LivePluginProperties.GAME_RIVALS_SEARCH_HISTORY_UID_MAP;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mapLJII);
        c17k7.LIZLLL.postValue(c17k7.LIZJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ada.PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$3", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_adapter_PKRivalsSearchHistoryAdapter$SearchHistoryViewHolder$bindView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String eventType2;
        String aid;
        Boolean boolValueOf;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            if (Intrinsics.areEqual(((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).dialogShowStatus, "0")) {
                ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).showDoubleBackDialog();
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                VideoItemParams videoItemParams = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
                if (videoItemParams != null) {
                    eventType2 = videoItemParams.getEventType();
                } else {
                    eventType2 = null;
                }
                Aweme aweme = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                String chapterType = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getChapterType();
                DuxRadio duxRadio = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).bottomAutoApplyRadio;
                if (duxRadio != null) {
                    boolValueOf = Boolean.valueOf(duxRadio.isChecked());
                } else {
                    boolValueOf = null;
                }
                c21588019Tv.getClass();
                C21588019Tv.LJIIJ(boolValueOf, eventType2, aid, chapterType, "close");
            } else {
                ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).dismiss();
                C21588019Tv c21588019Tv2 = C21588019Tv.LIZ;
                VideoItemParams videoItemParams2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
                Aweme aweme2 = chapterListDialogFragment.aweme;
                String str = chapterListDialogFragment.dialogShowStatus;
                c21588019Tv2.getClass();
                C21588019Tv.LJIILIIL(aweme2, eventType, "close", str);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initHeader$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initHeader$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            C19UX c19ux = ChapterRecommendListDialogFragment.Companion;
            FragmentManager childFragmentManager = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getChildFragmentManager();
            ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
            VideoItemParams videoItemParams = chapterListDialogFragment.videoItemParams;
            List<C19UQ> list = chapterListDialogFragment.originChapterList;
            List<C19UQ> list2 = chapterListDialogFragment.recommendChapterList;
            ALambdaS981S0100000_44 aLambdaS981S0100000_44 = new ALambdaS981S0100000_44(chapterListDialogFragment, 30);
            c19ux.getClass();
            C19UX.LIZ(childFragmentManager, videoItemParams, list, list2, aLambdaS981S0100000_44);
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c21588019Tv.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (eventType == null) {
                eventType = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_suggestion_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiRecommendEnterClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initHeader$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initHeader$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            ((ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1).gotoEditChapter();
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams = ((ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme = ((ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            ChapterRecommendListDialogFragment chapterRecommendListDialogFragment = (ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1;
            String str = chapterRecommendListDialogFragment.chapterListBeans.get(chapterRecommendListDialogFragment.currentSelectedIndex).LIZIZ;
            c21588019Tv.getClass();
            C21588019Tv.LIZJ(eventType, aid, str, "go_edit");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterRecommendListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterRecommendListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            Context context = ((View) aCListenerS35S0200000_22.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(R.string.__res_0x7f1111a1);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1111a3, new DialogInterface.OnClickListener() { // from class: X.0aVz
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1111a4, new ACListenerS548S0100000_22((ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1, 6), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams = ((ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme = ((ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            ChapterRecommendListDialogFragment chapterRecommendListDialogFragment = (ChapterRecommendListDialogFragment) aCListenerS35S0200000_22.l1;
            String str = chapterRecommendListDialogFragment.chapterListBeans.get(chapterRecommendListDialogFragment.currentSelectedIndex).LIZIZ;
            c21588019Tv.getClass();
            C21588019Tv.LIZJ(eventType, aid, str, "use");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterRecommendListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterRecommendListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String str;
        ViewGroup viewGroup;
        Context context;
        C19UQ c19uq = (C19UQ) aCListenerS35S0200000_22.l0;
        String simpleName = null;
        if (c19uq != null && (str = c19uq.LJ) != null && str.length() != 0 && (viewGroup = ((C19V0) aCListenerS35S0200000_22.l1).i) != null && (context = viewGroup.getContext()) != null) {
            C19UQ c19uq2 = (C19UQ) aCListenerS35S0200000_22.l0;
            C19V0 c19v0 = (C19V0) aCListenerS35S0200000_22.l1;
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            String str2 = c19uq2.LJ;
            String str3 = c19v0.l;
            String str4 = c19v0.f4512m;
            c21588019Tv.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotNull("words_source", "feed_chapter_video");
            eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", str2);
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str3);
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_group_id", str4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_words_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobSearchChapterWordsClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://search");
            smartRouteBuildRoute.withParam("enter_from", c19v0.l);
            smartRouteBuildRoute.withParam("keyword", c19uq2.LJ);
            smartRouteBuildRoute.withParam("search_from", "feed_chapter_video");
            smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            smartRouteBuildRoute.withParam("group_id", c19v0.f4512m);
            smartRouteBuildRoute.withParam("needBack2Origin", 1);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterViewHolder$bindTvTitleSearchUI$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterViewHolder$bindTvTitleSearchUI$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$26(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String uid;
        String simpleName;
        User author;
        AnimationImageView animationImageView = ((FormatLivePlayerViewHolder) aCListenerS35S0200000_22.l0).j;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "anim_follow_people_style_new.json";
        }
        animationImageView.setAnimation((String) callScope.getCallResult().value);
        ((FormatLivePlayerViewHolder) aCListenerS35S0200000_22.l0).j.playAnimation();
        final FormatLivePlayerViewHolder formatLivePlayerViewHolder = (FormatLivePlayerViewHolder) aCListenerS35S0200000_22.l0;
        Aweme aweme = (Aweme) aCListenerS35S0200000_22.l1;
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        formatLivePlayerViewHolder.getClass();
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ != null) {
            iFormatOuterServiceLJIIIIZZ.LIZ(new C21621519co("homepage_hot", "live_cell_button", "", "", ""), new C300850Bk0(uid, 1), new InterfaceC21621619cp() { // from class: X.0aA3
                @Override // X.InterfaceC21621619cp
                public final void LIZJ() {
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZ() {
                    DmtToast dmtToast = formatLivePlayerViewHolder.y;
                    if (dmtToast != null) {
                        dmtToast.cancel();
                    }
                    FormatLivePlayerViewHolder formatLivePlayerViewHolder2 = formatLivePlayerViewHolder;
                    formatLivePlayerViewHolder2.y = DmtToast.makeNeutralToast(formatLivePlayerViewHolder2.f, "已关注", 1);
                    DmtToast dmtToast2 = formatLivePlayerViewHolder.y;
                    if (dmtToast2 != null) {
                        dmtToast2.show();
                    }
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZIZ(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC21621619cp
                public final void onFollowFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DmtToast dmtToast = formatLivePlayerViewHolder.y;
                    if (dmtToast != null) {
                        dmtToast.cancel();
                    }
                    FormatLivePlayerViewHolder formatLivePlayerViewHolder2 = formatLivePlayerViewHolder;
                    formatLivePlayerViewHolder2.y = DmtToast.makeNeutralToast(formatLivePlayerViewHolder2.f, "网络错误", 1);
                    DmtToast dmtToast2 = formatLivePlayerViewHolder.y;
                    if (dmtToast2 != null) {
                        dmtToast2.show();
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
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vie.FormatLivePlayerViewHolder$bind$6", "com_ss_android_ugc_aweme_feed_viewholder_FormatLivePlayerViewHolder$bind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Uri uri;
        BroadcastAnchorFrequencyCheckHelper broadcastAnchorFrequencyCheckHelper = ((LiveBroadcastAnchorGuideWidget) aCListenerS35S0200000_22.l0).A;
        broadcastAnchorFrequencyCheckHelper.getClass();
        broadcastAnchorFrequencyCheckHelper.LIZ(System.currentTimeMillis(), "anchor_point_last_click_timestamp");
        broadcastAnchorFrequencyCheckHelper.LIZ(0L, "anchor_point_exposure_count");
        broadcastAnchorFrequencyCheckHelper.LIZ(0L, "anchor_point_consecutive_no_click");
        broadcastAnchorFrequencyCheckHelper.LIZ(0L, "anchor_point_no_show_until");
        ((LiveBroadcastAnchorGuideWidget) aCListenerS35S0200000_22.l0).zi(((PreviewLiveAnchorPointData) aCListenerS35S0200000_22.l1).getExtraMap(), false);
        ILiveService service = Live.getService();
        Context context = ((LiveBroadcastAnchorGuideWidget) aCListenerS35S0200000_22.l0).containerView.getContext();
        String schema = ((PreviewLiveAnchorPointData) aCListenerS35S0200000_22.l1).getSchema();
        String simpleName = null;
        if (schema != null) {
            uri = Uri.parse(schema);
        } else {
            uri = null;
        }
        service.handleSchema(context, uri);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bot7.broadcastanchor.LiveBroadcastAnchorGuideWidget$bindData$4$1", "com_ss_android_ugc_aweme_feed_widget_bottomsearch_broadcastanchor_LiveBroadcastAnchorGuideWidget$bindData$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Iterator<String> itKeys;
        String string;
        EnterRoomManager enterRoomManager;
        VHPreviewContext vHPreviewContextEh = ((LivePreviewLabelWidget) aCListenerS35S0200000_22.l0).Eh();
        String simpleName = null;
        if (vHPreviewContextEh != null && (enterRoomManager = vHPreviewContextEh.q) != null) {
            new EnterRoomManager.ExecuteManager(enterRoomManager).LIZ(null);
        }
        LivePreviewLabelWidget livePreviewLabelWidget = (LivePreviewLabelWidget) aCListenerS35S0200000_22.l0;
        Aweme aweme = livePreviewLabelWidget.o;
        String str = livePreviewLabelWidget.Eh().j;
        JSONObject jSONObject = (JSONObject) aCListenerS35S0200000_22.l1;
        if (aweme != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            if (str != null) {
                liveLogParamLJFF.LIZ = str;
            }
            liveLogParamLJFF.LIZIZ = "live_cell";
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str2 = "";
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
            }
            liveLogParamLJFF.LIZLLL(linkedHashMap);
            liveLogParamLJFF.LIZJ("follow_status", liveLogParamLJFF.LJ("is_fans"));
            liveLogParamLJFF.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
            String str3 = aweme.ecomPreviouspage;
            if (str3 != null) {
                str2 = str3;
            }
            liveLogParamLJFF.LIZJ("previous_page", str2);
            C921650Zyy.LIZ.LIZIZ("livesdk_preview_ecom_coin_label_click", liveLogParamLJFF);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePreviewLabelWidget$bindEcomCoinFeedLabel$1$3", "com_ss_android_ugc_aweme_feed_widget_LivePreviewLabelWidget$bindEcomCoinFeedLabel$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        int iLIZIZ = 0;
        ((AbsLiveGuideHandler) aCListenerS35S0200000_22.l0).LJIILIIL(false);
        AbsLiveGuideHandler.LJIIZILJ++;
        C920620ZxJ c920620ZxJLIZ = LivePreviewLiteEnterContainerOpt.LIZ();
        if (c920620ZxJLIZ != null && c920620ZxJLIZ.LIZIZ() != 0) {
            int i = AbsLiveGuideHandler.LJIIZILJ;
            C920620ZxJ c920620ZxJLIZ2 = LivePreviewLiteEnterContainerOpt.LIZ();
            if (c920620ZxJLIZ2 != null) {
                iLIZIZ = c920620ZxJLIZ2.LIZIZ();
            }
            if (i >= iLIZIZ) {
                AbsLiveGuideHandler absLiveGuideHandler = (AbsLiveGuideHandler) aCListenerS35S0200000_22.l0;
                if (absLiveGuideHandler.LJIILL) {
                    absLiveGuideHandler.LJIIIZ();
                }
            }
        }
        EnterRoomManager enterRoomManager = ((AbsLiveGuideHandler) aCListenerS35S0200000_22.l0).LIZ.q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        final AbsLiveGuideHandler absLiveGuideHandler2 = (AbsLiveGuideHandler) aCListenerS35S0200000_22.l0;
        final Aweme aweme = (Aweme) aCListenerS35S0200000_22.l1;
        executeManager.LIZIZ(new InterfaceC921980ZzV(aweme) { // from class: X.0ZxC
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "AbsLiveGuideHandler";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                View viewLJFF;
                Intrinsics.checkNotNullParameter(params, "params");
                C915840Zpb.LIZ(params);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                AbsLiveGuideHandler absLiveGuideHandler3 = this.LIZ;
                InterfaceC920560ZxD interfaceC920560ZxD = absLiveGuideHandler3.LJFF;
                if (interfaceC920560ZxD != null) {
                    viewLJFF = interfaceC920560ZxD.LJFF(absLiveGuideHandler3.LJIIJJI());
                } else {
                    viewLJFF = null;
                }
                PageFinder pageFinderVia = PageFinder.via(viewLJFF);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                params.putString("source_btm_token", btmSDK.createJumpSourceBtmToken("c3253.d7772", pageFinderVia, null));
                params.putBoolean("enter_room_from_button", true);
            }
        });
        String simpleName = null;
        executeManager.LIZ(null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.ha.AbsLiveGuideHandler$bindGuideView$3", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_handler_AbsLiveGuideHandler$bindGuideView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Integer numValueOf;
        final String str;
        EnterRoomManager enterRoomManager;
        String passThroughJson;
        GoldTaskPlatformExtendAreaView goldTaskPlatformExtendAreaView = (GoldTaskPlatformExtendAreaView) aCListenerS35S0200000_22.l0;
        Aweme mAweme = goldTaskPlatformExtendAreaView.getMAweme();
        if (mAweme != null) {
            PreviewExtendArea mExtendData = goldTaskPlatformExtendAreaView.getMExtendData();
            if (mExtendData == null || (passThroughJson = mExtendData.getPassThroughJson()) == null) {
                passThroughJson = "{}";
            }
            JSONObject jSONObject = new JSONObject(passThroughJson);
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(mAweme);
            liveLogParamLJFF.LIZ = "homepage_hot";
            liveLogParamLJFF.LIZIZ = "live_cell";
            liveLogParamLJFF.LJ = "click";
            liveLogParamLJFF.LIZJ("icon_name", "gem_task");
            liveLogParamLJFF.LIZJ("icon_position", "feed_task_banner");
            liveLogParamLJFF.LIZJ("task_key", jSONObject.optString("task_key"));
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_click", liveLogParamLJFF);
        }
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.o5o) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        VHPreviewContext vHPreviewContext = (VHPreviewContext) aCListenerS35S0200000_22.l1;
        if (vHPreviewContext != null && (enterRoomManager = vHPreviewContext.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            final GoldTaskPlatformExtendAreaView goldTaskPlatformExtendAreaView2 = (GoldTaskPlatformExtendAreaView) aCListenerS35S0200000_22.l0;
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a0G
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "LiveGoldTaskExtendAreaEnterProcessor";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) throws JSONException {
                    Object objCreateFailure;
                    String passThroughJson2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    List<String> list = C909400ZfD.LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        PreviewExtendArea mExtendData2 = goldTaskPlatformExtendAreaView2.getMExtendData();
                        if (mExtendData2 == null || (passThroughJson2 = mExtendData2.getPassThroughJson()) == null) {
                            passThroughJson2 = "{}";
                        }
                        JSONObject jSONObject3 = new JSONObject(passThroughJson2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("feed_task_banner.");
                        sb.append(jSONObject3.optString("task_key"));
                        objCreateFailure = jSONObject2.put("auto_open_task_panel_source", StringBuilderCache.release(sb));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.ext8.v.GoldTaskPlatformExtendAreaView$onExtendClickListener$1$onClick$1", "prp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C909400ZfD.LJFF(params, (JSONObject) objCreateFailure);
                    C909400ZfD.LIZJ(params, TuplesKt.to("from_expand_area", str));
                }
            });
            executeManager.LIZ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.GoldTaskPlatformExtendAreaView$onExtendClickListener$1", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_GoldTaskPlatformExtendAreaView$onExtendClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$34(Y.ACListenerS35S0200000_22 r8, android.view.View r9) throws org.json.JSONException {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = (com.bytedance.livesdk.preview.viewmodel.VHPreviewContext) r0
            r4 = 0
            if (r0 == 0) goto L1b
            com.bytedance.livesdk.preview.enter.EnterRoomManager r0 = r0.q
            if (r0 == 0) goto L1b
            com.bytedance.livesdk.preview.enter.EnterRoomManager$ExecuteManager r1 = new com.bytedance.livesdk.preview.enter.EnterRoomManager$ExecuteManager
            r1.<init>(r0)
            X.0a0E r0 = new X.0a0E
            r0.<init>()
            r1.LIZIZ(r0)
            r1.LIZ(r4)
        L1b:
            java.lang.Object r6 = r8.l1
            X.0a0R r6 = (X.C922560a0R) r6
            r6.getClass()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getMAweme()
            if (r0 == 0) goto L87
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r7 = r0.getLiveRoom()
            if (r7 == 0) goto L88
            java.lang.String r0 = r7.getOwnerUserIdString()
        L3c:
            long r0 = X.C918490Zts.LJFF(r0)
            java.lang.String r2 = "anchor_id"
            r3.put(r2, r0)
            if (r7 == 0) goto L85
            long r0 = r7.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L4f:
            java.lang.String r0 = "room_id"
            r3.put(r0, r1)
            java.lang.String r1 = "change_type"
            r0 = 1
            r3.put(r1, r0)
            java.lang.String r2 = "click_time"
            long r0 = java.lang.System.currentTimeMillis()
            r3.put(r2, r0)
            java.lang.String r0 = "ad_extra_data"
            r5.put(r0, r3)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "card"
            r5.put(r1, r0)
            com.ss.android.ugc.aweme.live.IAdSupportService r3 = r6.r
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getMAweme()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L7b:
            java.lang.String r1 = "draw_ad"
            java.lang.String r0 = "realtime_click"
            r3.onAdEvent(r1, r0, r2, r5)
            goto L8a
        L83:
            r2 = r4
            goto L7b
        L85:
            r1 = r4
            goto L4f
        L87:
            r7 = r4
        L88:
            r0 = r4
            goto L3c
        L8a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld6
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld6
            if (r0 == 0) goto Le2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld6
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld6
            if (r0 == 0) goto Le2
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld6
            r2.<init>()     // Catch: java.lang.Exception -> Ld6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld6
            r2.append(r0)     // Catch: java.lang.Exception -> Ld6
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld6
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Ld6
            r2.append(r0)     // Catch: java.lang.Exception -> Ld6
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld6
            if (r9 == 0) goto Lc3
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Ld6
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld6
        Lc3:
            r2.append(r4)     // Catch: java.lang.Exception -> Ld6
            r2.append(r1)     // Catch: java.lang.Exception -> Ld6
            r2.append(r3)     // Catch: java.lang.Exception -> Ld6
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld6
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld6
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld6
            return
        Ld6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.w.ext8.v.LiveAdPlatformExtendAreaView$onExtendClickListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_feed_widget_extendarea_view_LiveAdPlatformExtendAreaView$onExtendClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS35S0200000_22.LIZ$34(Y.ACListenerS35S0200000_22, android.view.View):void");
    }

    public static void LIZ$36(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        C945520abT c945520abT = (C945520abT) aCListenerS35S0200000_22.l0;
        HotSearchItem hotSearchItem = c945520abT.i;
        if (hotSearchItem != null) {
            View view2 = (View) aCListenerS35S0200000_22.l1;
            c945520abT.a.LIZ(hotSearchItem, view2);
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_click", (Map<String, String>) C1320190kLm.LIZLLL(context, hotSearchItem, false, Integer.valueOf(hotSearchItem.getPosition())), "com.ss.android.ugc.aweme.hotspot.list.RelatedHotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.RelatedHotSpotViewHolder$1", "com_ss_android_ugc_aweme_hotspot_list_RelatedHotSpotViewHolder$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.lis.RelatedHotSpotViewHolder$1", "com_ss_android_ugc_aweme_hotspot_list_RelatedHotSpotViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        boolean z;
        String str;
        C1665280tKN c1665280tKN;
        LiveNoticeStruct liveNoticeStruct;
        LiveNoticeStruct liveNoticeStruct2 = ((LiveInteractStickerView) aCListenerS35S0200000_22.l0).getLiveNoticeStruct();
        if (liveNoticeStruct2 != null && liveNoticeStruct2.getStatus() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z || ((liveNoticeStruct = ((LiveInteractStickerView) aCListenerS35S0200000_22.l0).getLiveNoticeStruct()) != null && liveNoticeStruct.getStatus() == 1)) {
            if (!AccountProxyService.userService().isLogin()) {
                Context context = ((LiveInteractStickerView) aCListenerS35S0200000_22.l0).getContext();
                InteractStickerParams interactStickerParams = (InteractStickerParams) aCListenerS35S0200000_22.l1;
                if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str = c1665280tKN.LIZ) == null) {
                    str = "";
                }
                final LiveInteractStickerView liveInteractStickerView = (LiveInteractStickerView) aCListenerS35S0200000_22.l0;
                AccountProxyService.showLogin(context, str, "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0acZ
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        liveInteractStickerView.T1();
                    }
                });
            } else {
                ((LiveInteractStickerView) aCListenerS35S0200000_22.l0).T1();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.LiveInteractStickerView$bindData$1", "com_ss_android_ugc_aweme_sticker_live_LiveInteractStickerView$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String str;
        String str2;
        C1665280tKN c1665280tKN;
        ((LiveInteractStickerView) aCListenerS35S0200000_22.l0).f2("trailer_product_click");
        LiveInteractStickerView liveInteractStickerView = (LiveInteractStickerView) aCListenerS35S0200000_22.l0;
        LiveNoticeStruct liveNoticeStruct = (LiveNoticeStruct) aCListenerS35S0200000_22.l1;
        String simpleName = null;
        if (liveNoticeStruct != null) {
            str = liveNoticeStruct.promotionDetail;
        } else {
            str = null;
        }
        liveInteractStickerView.getClass();
        if (str != null) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            InteractStickerParams interactStickerParams = liveInteractStickerView.d;
            if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                str2 = c1665280tKN.LIZ;
            } else {
                str2 = null;
            }
            SmartRouter.buildRoute(liveInteractStickerView.getContext(), builderBuildUpon.appendQueryParameter("enter_from_second", str2).build().toString()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.LiveInteractStickerView$setStickerProductStyle$1", "com_ss_android_ugc_aweme_sticker_live_LiveInteractStickerView$setStickerProductStyle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        Context context;
        aCListenerS35S0200000_22.getClass();
        if (view != null && (context = view.getContext()) != null) {
            ProfileCommonComponent profileCommonComponent = (ProfileCommonComponent) aCListenerS35S0200000_22.l0;
            profileCommonComponent.LIZ.LIZ().YH0(context, ((IImageModel) aCListenerS35S0200000_22.l1).getSchema());
            if (new SettingKey<Boolean>() { // from class: X.0800
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && !C953280anz.LIZ.getValue().booleanValue()) {
                profileCommonComponent.LIZ.LIZIZ().dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileCommonComponent$initGrade$1$1", "com_bytedance_android_live_profile_ui_component_ProfileCommonComponent$initGrade$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        String strLIZIZ;
        ILiveService liveService;
        Context context = ((LiveSkyLightComponent) aCListenerS35S0200000_22.l0).c.getContext();
        if (context != null) {
            C932890aH6 c932890aH6 = (C932890aH6) aCListenerS35S0200000_22.l1;
            LiveSkyLightComponent liveSkyLightComponent = (LiveSkyLightComponent) aCListenerS35S0200000_22.l0;
            C930420aD7 c930420aD7 = c932890aH6.LJI;
            if (c930420aD7 != null && (strLIZIZ = c930420aD7.LIZIZ()) != null && (liveService = TTLiveService.getLiveService()) != null) {
                liveService.handleSchema(context, Uri.parse(strLIZIZ));
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ = liveSkyLightComponent.c.LIZ();
            if (liveTabFeedCommonViewModelLIZ != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ.f13754t) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            HashMap map = new HashMap();
            map.put("module_name", "my_history_live_top");
            LiveChannelLogger.LJIIJJI("livesdk_tab_module_click", map);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2 = ((LiveSkyLightComponent) aCListenerS35S0200000_22.l0).c.LIZ();
        if (liveTabFeedCommonViewModelLIZ2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ2.A) != null) {
            mutableLiveData.setValue(RevisitAreaBizTag.HISTORY_RECORD);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.com3.LiveSkyLightComponent$handleTopHistoryRecordArea$1", "com_ss_android_ugc_aweme_xtab_newtab_component_LiveSkyLightComponent$handleTopHistoryRecordArea$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws NumberFormatException {
        long liveStartTime;
        long j;
        String simpleName;
        String aid;
        InterfaceC946280ach extra;
        String promotionAnchorId;
        C946340acn c946340acn = (C946340acn) aCListenerS35S0200000_22.l0;
        LiveNotice liveNotice = c946340acn.f2750m;
        LiveNoticeStruct liveNoticeStruct = c946340acn.getLiveNoticeStruct();
        long j2 = 0;
        if (liveNoticeStruct != null) {
            liveStartTime = liveNoticeStruct.getLiveStartTime();
        } else {
            liveStartTime = 0;
        }
        LiveNoticeStruct liveNoticeStruct2 = ((C946340acn) aCListenerS35S0200000_22.l0).getLiveNoticeStruct();
        if (liveNoticeStruct2 != null && (extra = liveNoticeStruct2.getExtra()) != null && (promotionAnchorId = extra.getPromotionAnchorId()) != null) {
            j = Long.parseLong(promotionAnchorId);
        } else {
            j = 0;
        }
        boolean zAreEqual = Intrinsics.areEqual(((C946340acn) aCListenerS35S0200000_22.l0).o, C946380acr.LIZ);
        Aweme aweme = (Aweme) aCListenerS35S0200000_22.l1;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            j2 = Long.parseLong(aid);
        }
        Observable<LiveNoticeSubscribeResponse> observableObserveOn = liveNotice.subscribe(22, liveStartTime, j, zAreEqual ? 1 : 0, j2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final C946340acn c946340acn2 = (C946340acn) aCListenerS35S0200000_22.l0;
        observableObserveOn.subscribe(new Observer<LiveNoticeSubscribeResponse>() { // from class: X.0aco
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                c946340acn2.n.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onNext(LiveNoticeSubscribeResponse liveNoticeSubscribeResponse) {
                String promotionSubscribeSucceed;
                InterfaceC946280ach extra2;
                Resources resources;
                int i;
                String str;
                C1665280tKN c1665280tKN;
                String str2;
                C1665280tKN c1665280tKN2;
                LiveNoticeSubscribeResponse t2 = liveNoticeSubscribeResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.status_code == 0) {
                    if (t2.getReservationStatus() == 0) {
                        c946340acn2.D1();
                        LiveNoticeStruct liveNoticeStruct3 = c946340acn2.getLiveNoticeStruct();
                        if (liveNoticeStruct3 != null) {
                            liveNoticeStruct3.setHasSubscribe(false);
                        }
                    } else {
                        c946340acn2.E1();
                        LiveNoticeStruct liveNoticeStruct4 = c946340acn2.getLiveNoticeStruct();
                        if (liveNoticeStruct4 != null) {
                            liveNoticeStruct4.setHasSubscribe(true);
                        }
                        Context context = c946340acn2.getContext();
                        LiveNoticeStruct liveNoticeStruct5 = c946340acn2.getLiveNoticeStruct();
                        if (liveNoticeStruct5 != null && (extra2 = liveNoticeStruct5.getExtra()) != null) {
                            promotionSubscribeSucceed = extra2.getPromotionSubscribeSucceed();
                        } else {
                            promotionSubscribeSucceed = null;
                        }
                        String str3 = String.format(String.valueOf(promotionSubscribeSucceed), Arrays.copyOf(new Object[]{Long.valueOf(t2.getReservationCount())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        DmtToast.makeNeutralToast(context, str3).show();
                    }
                    C946340acn c946340acn3 = c946340acn2;
                    c946340acn3.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                    if (Intrinsics.areEqual(c946340acn3.o, C946380acr.LIZ)) {
                        resources = c946340acn3.getResources();
                        i = R.string.__res_0x7f117148;
                    } else {
                        resources = c946340acn3.getResources();
                        i = R.string.__res_0x7f117149;
                    }
                    eventMapBuilderNewBuilder.appendParam("button_type", resources.getString(i));
                    InteractStickerParams interactStickerParams = c946340acn3.d;
                    String str4 = "";
                    if (interactStickerParams == null || (c1665280tKN2 = interactStickerParams.LJIJI) == null || (str = c1665280tKN2.LIZJ) == null) {
                        str = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", str);
                    InteractStickerParams interactStickerParams2 = c946340acn3.d;
                    if (interactStickerParams2 != null && (c1665280tKN = interactStickerParams2.LJIJI) != null && (str2 = c1665280tKN.LIZIZ) != null) {
                        str4 = str2;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str4);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_ecom_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.promotion.PromotionSaleInteractStickerView", "com.ss.android.ugc.aweme.sticker.promotion.PromotionSaleInteractStickerView", "mobPromotionShowAndClick", "(Ljava/lang/String;)V", "0");
                }
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro17.PromotionSaleInteractStickerView$bindData$1", "com_ss_android_ugc_aweme_sticker_promotion_PromotionSaleInteractStickerView$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        C915720ZpP c915720ZpP = (C915720ZpP) aCListenerS35S0200000_22.l0;
        Bundle bundle = new Bundle();
        bundle.putBoolean("pre_entry_like_event", true);
        c915720ZpP.LIZJ(bundle, "like");
        int i = BottomGuideWidget.B;
        C916540Zqj.LIZJ(((C915720ZpP) aCListenerS35S0200000_22.l0).getMAweme(), (VHPreviewContext) aCListenerS35S0200000_22.l1, 2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "like")));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.LikeCountBottomGuideView$bindViewData$1", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_LikeCountBottomGuideView$bindViewData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        ((C954450aps) aCListenerS35S0200000_22.l0).getClass();
        MiddlewareLiveLogger.inst().sendLog("livesdk_my_live_profile_card_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_area", "gift_and_pk")), IRoom.class, C274780Aj3.class);
        SpreadStateType spreadStateType = ((EventHub) aCListenerS35S0200000_22.l1).LIZIZ.c.LIZ;
        SpreadStateType spreadStateType2 = SpreadStateType.Close;
        if (spreadStateType == spreadStateType2) {
            ((C954450aps) aCListenerS35S0200000_22.l0).LJIIJJI(false);
            PropertyOwner<C954440apr> propertyOwner = ((EventHub) aCListenerS35S0200000_22.l1).LIZIZ;
            C954440apr c954440apr = new C954440apr(SpreadStateType.Open);
            propertyOwner.getClass();
            propertyOwner.LIZJ(c954440apr);
        } else if (spreadStateType == SpreadStateType.Open) {
            ((C954450aps) aCListenerS35S0200000_22.l0).LJIIJJI(true);
            PropertyOwner<C954440apr> propertyOwner2 = ((EventHub) aCListenerS35S0200000_22.l1).LIZIZ;
            C954440apr c954440apr2 = new C954440apr(spreadStateType2);
            propertyOwner2.getClass();
            propertyOwner2.LIZJ(c954440apr2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.myl.ProfileSpreadMoreComponent$bindUserData$1", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_mylive_ProfileSpreadMoreComponent$bindUserData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        HSImageView hSImageView;
        int width;
        int height;
        if (((ProfileDynamicOperateComponent) aCListenerS35S0200000_22.l0).LIZ.LIZ().kl1() && view != null) {
            view.performHapticFeedback(1, 2);
        }
        String str = ((ActionConfig) aCListenerS35S0200000_22.l1).actionName;
        String simpleName = null;
        if (str != null) {
            ((ProfileDynamicOperateComponent) aCListenerS35S0200000_22.l0).LIZ.LIZIZ().jb1(str, null);
        }
        ProfileDynamicOperateComponent profileDynamicOperateComponent = (ProfileDynamicOperateComponent) aCListenerS35S0200000_22.l0;
        profileDynamicOperateComponent.LIZ.LIZ().al1(profileDynamicOperateComponent.LIZ.LIZLLL().getContext(), ((ActionConfig) aCListenerS35S0200000_22.l1).extraInfo);
        if (profileDynamicOperateComponent.LJIIL.booleanValue()) {
            FrameLayout frameLayoutLJIIJ = profileDynamicOperateComponent.LJIIJ();
            if (frameLayoutLJIIJ != null) {
                width = frameLayoutLJIIJ.getWidth();
            } else {
                width = 0;
            }
            float f = width / 2;
            FrameLayout frameLayoutLJIIJ2 = profileDynamicOperateComponent.LJIIJ();
            if (frameLayoutLJIIJ2 != null) {
                height = frameLayoutLJIIJ2.getHeight();
            } else {
                height = 0;
            }
            PointF pointF = new PointF(f, (height - (ProfileDynamicOperateComponent.LJJII / 2)) - ProfileDynamicOperateComponent.LJJIII);
            InterfaceC958000avb interfaceC958000avb = profileDynamicOperateComponent.LJIIJJI;
            if (interfaceC958000avb != null) {
                interfaceC958000avb.LIZJ(pointF, false);
            }
        } else {
            C957930avU c957930avU = profileDynamicOperateComponent.LJIIJ;
            if (c957930avU != null) {
                int i = c957930avU.LJFF;
                if (i == 0) {
                    c957930avU.LJFF = c957930avU.LJ;
                    c957930avU.LIZ(c957930avU.LIZLLL);
                } else if (i == c957930avU.LJ && (hSImageView = c957930avU.LIZJ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c957930avU.LIZ, hSImageView);
                    c957930avU.LIZ(c957930avU.LIZLLL);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileDynamicOperateComponent$processDiggButton$2", "com_bytedance_android_live_profile_ui_component_ProfileDynamicOperateComponent$processDiggButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Long appointmentId;
        Disposable disposableSubscribeAnnouncementOpt;
        NewProfileTrackUseCase newProfileTrackUseCasePh;
        InterfaceC954850aqW profileContext = ((C945940ac9) aCListenerS35S0200000_22.l0).getProfileContext();
        String simpleName = null;
        if (profileContext != null && (newProfileTrackUseCasePh = profileContext.ph()) != null) {
            newProfileTrackUseCasePh.LJIL(((C945940ac9) aCListenerS35S0200000_22.l0).getComponentViewName(), null);
        }
        C945940ac9 c945940ac9 = (C945940ac9) aCListenerS35S0200000_22.l0;
        NewProfileUser user = (NewProfileUser) aCListenerS35S0200000_22.l1;
        c945940ac9.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        IBroadcastConfig iBroadcastConfig = user.anchorLiveConfig;
        if (iBroadcastConfig != null && (appointmentId = iBroadcastConfig.getAppointmentId()) != null) {
            long jLongValue = appointmentId.longValue();
            Disposable disposable = c945940ac9.f;
            if (disposable != null) {
                disposable.dispose();
            }
            IMiddlewareAnnouncementService iMiddlewareAnnouncementService = (IMiddlewareAnnouncementService) ServiceManager.getService(IMiddlewareAnnouncementService.class);
            if (iMiddlewareAnnouncementService != null) {
                disposableSubscribeAnnouncementOpt = iMiddlewareAnnouncementService.subscribeAnnouncementOpt(jLongValue, c945940ac9.d, "webcast_user_profile", !c945940ac9.g, "10041", new ALambdaS61S0200100_22(c945940ac9, user, jLongValue, 1));
            } else {
                disposableSubscribeAnnouncementOpt = null;
            }
            c945940ac9.f = disposableSubscribeAnnouncementOpt;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfileAnnounceView$initData$1", "com_bytedance_android_live_profile_ui_component_view_ProfileAnnounceView$initData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String simpleName;
        if (!NotificationManagerCompat.from(((C945960acB) aCListenerS35S0200000_22.l0).getContext()).areNotificationsEnabled() && C946840adb.LIZ() && !((C945960acB) aCListenerS35S0200000_22.l0).getCurSubscribeStatus()) {
            if (!((C945960acB) aCListenerS35S0200000_22.l0).getUgDialogDataList().contains((NewProfileUser) aCListenerS35S0200000_22.l1)) {
                C945960acB c945960acB = (C945960acB) aCListenerS35S0200000_22.l0;
                NewProfileUser newProfileUser = (NewProfileUser) aCListenerS35S0200000_22.l1;
                Map<String, String> mapLIZLLL = c945960acB.LIZLLL(newProfileUser);
                mapLIZLLL.put("event_author_name", newProfileUser.getDisplayName());
                mapLIZLLL.put("event_author_id", newProfileUser.baseProfileInfo.getIdStr());
                MiddlewareLiveLogger.inst().sendLog("live_start_notice", mapLIZLLL, new Object[0]);
                ((C945960acB) aCListenerS35S0200000_22.l0).getUgDialogDataList().add((NewProfileUser) aCListenerS35S0200000_22.l1);
            }
        } else {
            ((C945960acB) aCListenerS35S0200000_22.l0).LJ((NewProfileUser) aCListenerS35S0200000_22.l1, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfilePushView$initData$2", "com_bytedance_android_live_profile_ui_component_view_ProfilePushView$initData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String string;
        String simpleName;
        String currentUserIdStr;
        String secUid;
        final LiveEndTitleWidget liveEndTitleWidget = (LiveEndTitleWidget) aCListenerS35S0200000_22.l0;
        Room room = (Room) aCListenerS35S0200000_22.l1;
        if (liveEndTitleWidget.T) {
            string = liveEndTitleWidget.getContext().getString(R.string.__res_0x7f11b1be);
        } else {
            string = liveEndTitleWidget.getContext().getString(R.string.__res_0x7f11b1bf);
        }
        Intrinsics.checkNotNull(string);
        if (liveEndTitleWidget.U) {
            liveEndTitleWidget.Ch(room, "livesdk_update_reward_button_click");
            String schema = LIVE_FINISH_URGE_LIVE_CONFIG.INSTANCE.getValue().getSchema();
            String str = "";
            if (schema == null) {
                schema = "";
            }
            IExternalGiftService iExternalGiftService = (IExternalGiftService) ServiceManager.LJIIJ(IExternalGiftService.class);
            Context context = liveEndTitleWidget.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InterfaceC946940adl interfaceC946940adlCreateLynxUrgeGiftPanel = iExternalGiftService.createLynxUrgeGiftPanel(context, schema);
            interfaceC946940adlCreateLynxUrgeGiftPanel.setTitle(string);
            IMiddlewareUserCenter iMiddlewareUserCenter = liveEndTitleWidget.p1;
            if (iMiddlewareUserCenter == null || (currentUserIdStr = iMiddlewareUserCenter.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            interfaceC946940adlCreateLynxUrgeGiftPanel.setUserId(currentUserIdStr);
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            interfaceC946940adlCreateLynxUrgeGiftPanel.setToUserId(ownerUserIdString);
            com.bytedance.android.live.base.model.user.User owner = room.getOwner();
            if (owner != null && (secUid = owner.getSecUid()) != null) {
                str = secUid;
            }
            interfaceC946940adlCreateLynxUrgeGiftPanel.setToUserSecId(str);
            interfaceC946940adlCreateLynxUrgeGiftPanel.setCallback(new InterfaceC647430PKw() { // from class: X.0adn
                @Override // X.InterfaceC647430PKw
                public final void LIZ() {
                }

                @Override // X.InterfaceC647430PKw
                public final void onCancel() {
                }

                @Override // X.InterfaceC647430PKw
                public final void onSuccess() {
                    ToastUtil.centerToast(R.string.__res_0x7f11b1bd);
                    liveEndTitleWidget.T = true;
                }
            });
            Activity activityLIZ = C1295704vQ.LIZ(liveEndTitleWidget.context);
            if (activityLIZ instanceof FragmentActivity) {
                interfaceC946940adlCreateLynxUrgeGiftPanel.asFragment().show(((FragmentActivity) activityLIZ).getSupportFragmentManager(), "UrgeGiftPanel");
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a107);
            ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).sendUrgeRequest(room.getOwnerUserIdString(), CollectionsKt__CollectionsJVMKt.listOf("live"), "live_end", new ALambdaS495S0200000_22(liveEndTitleWidget, room, 39));
            liveEndTitleWidget.Ch(room, "livesdk_urge_open_live_button_click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndTitleWidget$showOldAnnouncementSubscribe$2", "com_bytedance_android_livesdk_chatroom_end_LiveEndTitleWidget$showOldAnnouncementSubscribe$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String string;
        String string2;
        String string3;
        String eventType2;
        String aid;
        Boolean boolValueOf;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            if (Intrinsics.areEqual(((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).dialogShowStatus, "0")) {
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                VideoItemParams videoItemParams = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
                if (videoItemParams != null) {
                    eventType2 = videoItemParams.getEventType();
                } else {
                    eventType2 = null;
                }
                Aweme aweme = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                String chapterType = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getChapterType();
                DuxRadio duxRadio = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).bottomAutoApplyRadio;
                if (duxRadio != null) {
                    boolValueOf = Boolean.valueOf(duxRadio.isChecked());
                } else {
                    boolValueOf = null;
                }
                c21588019Tv.getClass();
                C21588019Tv.LJIIJ(boolValueOf, eventType2, aid, chapterType, "go_edit");
            } else {
                C21588019Tv c21588019Tv2 = C21588019Tv.LIZ;
                VideoItemParams videoItemParams2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
                Aweme aweme2 = chapterListDialogFragment.aweme;
                String str = chapterListDialogFragment.dialogShowStatus;
                c21588019Tv2.getClass();
                C21588019Tv.LJIILIIL(aweme2, eventType, "go_edit", str);
            }
            ChapterListDialogFragment chapterListDialogFragment2 = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
            if (chapterListDialogFragment2.isCreateTooLong(chapterListDialogFragment2.aweme)) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context contextRequireContext = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Context context = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext();
                if (context != null) {
                    string3 = context.getString(R.string.__res_0x7f1119f6);
                } else {
                    string3 = null;
                }
                DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, string3, null, null, 0, false, null, false, 252, null);
            } else {
                ChapterListDialogFragment chapterListDialogFragment3 = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
                if (chapterListDialogFragment3.isChapterReviewing(chapterListDialogFragment3.aweme) && ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext() != null) {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context contextRequireContext2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    Context context2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext();
                    if (context2 != null) {
                        string2 = context2.getString(R.string.__res_0x7f1119f7);
                    } else {
                        string2 = null;
                    }
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, contextRequireContext2, string2, null, null, 0, false, null, false, 252, null);
                } else {
                    Set<String> set = C21590019Up.LIZ;
                    if (C21590019Up.LIZJ(((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme)) {
                        DuxToastV2 duxToastV23 = DuxToastV2.INSTANCE;
                        Context contextRequireContext3 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                        Context context3 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext();
                        if (context3 != null) {
                            string = context3.getString(R.string.__res_0x7f11116d);
                        } else {
                            string = null;
                        }
                        DuxToastV2.makeShowSystemToast$default(duxToastV23, contextRequireContext3, string, null, null, 0, false, null, false, 252, null);
                    } else {
                        ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).gotoEditChapter(false);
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
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initBottomBar$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String eventType;
        String aid;
        String authorUid;
        String eventType2;
        String string;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0200000_22.l0)) {
            Set<String> set = C21590019Up.LIZ;
            if (C21590019Up.LIZJ(((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme)) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context contextRequireContext = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Context context = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11116c);
                } else {
                    string = null;
                }
                DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, string, null, null, 0, false, null, false, 252, null);
            } else {
                Context contextRequireContext2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext2);
                duxAlertDialogBuilder.title(R.string.__res_0x7f111184);
                duxAlertDialogBuilder.message(R.string.__res_0x7f111181);
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111183, new ACListenerS548S0100000_22((ChapterListDialogFragment) aCListenerS35S0200000_22.l1, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                simpleName = null;
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111182, new ACListenerS548S0100000_22((ChapterListDialogFragment) aCListenerS35S0200000_22.l1, 5), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                final ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
                DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0aVw
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        String eventType3;
                        String aid2;
                        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                        VideoItemParams videoItemParams = chapterListDialogFragment.videoItemParams;
                        String authorUid2 = null;
                        if (videoItemParams != null) {
                            eventType3 = videoItemParams.getEventType();
                        } else {
                            eventType3 = null;
                        }
                        Aweme aweme = chapterListDialogFragment.aweme;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        Aweme aweme2 = chapterListDialogFragment.aweme;
                        if (aweme2 != null) {
                            authorUid2 = aweme2.getAuthorUid();
                        }
                        c21588019Tv.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (eventType3 == null) {
                            eventType3 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", eventType3);
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                        if (authorUid2 == null) {
                            authorUid2 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", authorUid2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_chapter_confirm_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobDeleteChapterConfirmPopShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                };
                duxAlertDialogBuilder.getClass();
                duxAlertDialogBuilder.LIZIZ = onShowListener;
                duxAlertDialogBuilder.show();
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                VideoItemParams videoItemParams = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                Aweme aweme = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).aweme;
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                c21588019Tv.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (eventType == null) {
                    eventType = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                if (aid == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (authorUid == null) {
                    authorUid = "";
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_chapter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobDeleteChapter", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                VideoItemParams videoItemParams2 = ((ChapterListDialogFragment) aCListenerS35S0200000_22.l1).videoItemParams;
                if (videoItemParams2 != null) {
                    eventType2 = videoItemParams2.getEventType();
                } else {
                    eventType2 = null;
                }
                ChapterListDialogFragment chapterListDialogFragment2 = (ChapterListDialogFragment) aCListenerS35S0200000_22.l1;
                C21588019Tv.LJIILIIL(chapterListDialogFragment2.aweme, eventType2, "delete", chapterListDialogFragment2.dialogShowStatus);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterListDialogFragment$initDeleteChaptersBtn$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterListDialogFragment$initDeleteChaptersBtn$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        Integer numValueOf;
        com.bytedance.android.live.base.model.user.User owner;
        String uid;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILive live;
        String secUid;
        Observable<C1485210odw> observableSubscribeOn;
        Observable<C1485210odw> observableObserveOn;
        com.bytedance.android.live.base.model.user.User owner2;
        FollowInfo followInfo;
        Room room = (Room) aCListenerS35S0200000_22.l0;
        String simpleName = null;
        if (room != null && (owner2 = room.getOwner()) != null && (followInfo = owner2.getFollowInfo()) != null) {
            numValueOf = Integer.valueOf((int) followInfo.followStatus);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || (numValueOf.intValue() != 0 && numValueOf.intValue() != 3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomid = ");
            sb.append(((PreviewBottomFollowWidget) aCListenerS35S0200000_22.l1).f10175t);
            sb.append("   已经关注过了  直接进房");
            C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
            ((PreviewBottomFollowWidget) aCListenerS35S0200000_22.l1).Hi();
            ((PreviewBottomFollowWidget) aCListenerS35S0200000_22.l1).Li(false);
        } else {
            PreviewBottomFollowWidget previewBottomFollowWidget = (PreviewBottomFollowWidget) aCListenerS35S0200000_22.l1;
            if (!previewBottomFollowWidget.u) {
                Room room2 = (Room) aCListenerS35S0200000_22.l0;
                if (room2 != null) {
                    owner = room2.getOwner();
                } else {
                    owner = null;
                }
                User userLIZJ = C269030AZm.LIZJ(owner);
                if (userLIZJ != null) {
                    uid = userLIZJ.getUid();
                } else {
                    uid = null;
                }
                if (!TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                    if (!NetworkStateManager.getInstance().LIZ()) {
                        DmtToast.makeNegativeToast(previewBottomFollowWidget.context, R.string.network_unavailable).show();
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("roomid = ");
                        sb2.append(previewBottomFollowWidget.f10175t);
                        sb2.append("   开始请求关注接口");
                        C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb2));
                        previewBottomFollowWidget.u = true;
                        if (room2 != null && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                            String ownerUserIdString = room2.getOwnerUserIdString();
                            long roomId = room2.getRoomId();
                            com.bytedance.android.live.base.model.user.User owner3 = room2.getOwner();
                            if (owner3 != null) {
                                secUid = owner3.getSecUid();
                            } else {
                                secUid = null;
                            }
                            Observable<C1485210odw> followService = live.getFollowService(ownerUserIdString, roomId, secUid, "preview_feed", MapsKt__MapsKt.hashMapOf(TuplesKt.to("report_from_pre", "13"), TuplesKt.to("report_from_label", "16"), TuplesKt.to("report_from_action", "1601")));
                            if (followService != null && (observableSubscribeOn = followService.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(previewBottomFollowWidget, room2, 96), 167), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(previewBottomFollowWidget, room2, 97), 167));
                            }
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS35S0200000_22.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.PreviewBottomFollowWidget$createStartDispose$1$1", "com_ss_android_ugc_aweme_feed_widget_PreviewBottomFollowWidget$createStartDispose$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws JSONException {
        Integer numValueOf;
        final String str;
        boolean z;
        EnterRoomManager enterRoomManager;
        Room room;
        String ownerUserIdString;
        Long lValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg;
        Map<String, String> actionParam;
        String str2;
        Map<String, String> actionParam2;
        Integer areaAction;
        Integer areaAction2;
        aCListenerS35S0200000_22.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.o5o) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg2 = ((PreviewExtendArea) aCListenerS35S0200000_22.l0).getActionCfg();
        if (actionCfg2 != null && (areaAction2 = actionCfg2.getAreaAction()) != null && areaAction2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z || ((actionCfg = ((PreviewExtendArea) aCListenerS35S0200000_22.l0).getActionCfg()) != null && (areaAction = actionCfg.getAreaAction()) != null && areaAction.intValue() == 0)) {
            C1EWD.LIZJ(4, "ExtendAreaWidget_", "enter_room");
            VHPreviewContext previewContext = ((AbstractC922540a0P) aCListenerS35S0200000_22.l1).getPreviewContext();
            if (previewContext != null && (enterRoomManager = previewContext.q) != null) {
                EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
                final PreviewExtendArea previewExtendArea = (PreviewExtendArea) aCListenerS35S0200000_22.l0;
                final AbstractC922540a0P abstractC922540a0P = (AbstractC922540a0P) aCListenerS35S0200000_22.l1;
                executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a0N
                    @Override // X.InterfaceC921980ZzV
                    public final String tag() {
                        return "extend_enter";
                    }

                    @Override // X.InterfaceC921980ZzV
                    public final void LIZ(Bundle params) {
                        Integer areaAction3;
                        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg3;
                        Map<String, String> actionParam3;
                        Intrinsics.checkNotNullParameter(params, "params");
                        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg4 = previewExtendArea.getActionCfg();
                        if (actionCfg4 != null && (areaAction3 = actionCfg4.getAreaAction()) != null && areaAction3.intValue() == 1 && (actionCfg3 = previewExtendArea.getActionCfg()) != null && (actionParam3 = actionCfg3.getActionParam()) != null) {
                            for (Map.Entry<String, String> entry : actionParam3.entrySet()) {
                                params.putString(entry.getKey(), entry.getValue());
                            }
                        }
                        List<String> list = C909400ZfD.LIZ;
                        C909400ZfD.LIZJ(params, TuplesKt.to("from_expand_area", str));
                        Aweme mAweme = abstractC922540a0P.getMAweme();
                        if (mAweme != null && mAweme.isAd()) {
                            FragmentBundleDataDelegateKt.put(params, "isFromAdCardClick", Boolean.TRUE);
                        }
                    }
                });
                executeManager.LIZ(null);
            }
        } else {
            com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg3 = ((PreviewExtendArea) aCListenerS35S0200000_22.l0).getActionCfg();
            if (actionCfg3 != null && (actionParam = actionCfg3.getActionParam()) != null && actionParam.containsKey("schema")) {
                C1EWD.LIZJ(4, "ExtendAreaWidget_", "open_schema");
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null) {
                    Context context = ((AbstractC922540a0P) aCListenerS35S0200000_22.l1).getContext();
                    com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg4 = ((PreviewExtendArea) aCListenerS35S0200000_22.l0).getActionCfg();
                    if (actionCfg4 != null && (actionParam2 = actionCfg4.getActionParam()) != null) {
                        str2 = actionParam2.get("schema");
                    } else {
                        str2 = null;
                    }
                    liveService.handleSchema(context, Uri.parse(str2));
                }
            }
        }
        AbstractC922540a0P abstractC922540a0P2 = (AbstractC922540a0P) aCListenerS35S0200000_22.l1;
        Room mRoom = abstractC922540a0P2.getMRoom();
        if (mRoom != null) {
            room = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(mRoom);
        } else {
            room = null;
        }
        Aweme mAweme = abstractC922540a0P2.getMAweme();
        if (mAweme != null && mAweme.isAd()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = new JSONObject();
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            jSONObject.put("anchor_id", ownerUserIdString);
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("room_id", lValueOf);
            jSONObject.put("change_type", 1);
            jSONObject.put("click_time", System.currentTimeMillis());
            linkedHashMap.put("ad_extra_data", jSONObject);
            linkedHashMap.put("refer", "card");
            IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
            Aweme mAweme2 = abstractC922540a0P2.getMAweme();
            if (mAweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(mAweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            iAdSupportServiceLJIJ.onAdEvent("draw_ad", "realtime_click", awemeRawAdLIZIZ, linkedHashMap);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.AbsPreviewExtendAreaView$setClick$onClickListener$1", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_AbsPreviewExtendAreaView$setClick$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String aid;
        String uid;
        String id;
        String title;
        String titleTag;
        String id2;
        String uid2;
        String id3;
        Integer type;
        String title2;
        String titleTag2;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        User author;
        aCListenerS35S0200000_22.getClass();
        Aweme awemeLIZLLL = ((PlayletCommentHeaderView) aCListenerS35S0200000_22.l0).LIZLLL();
        String strLJI = ((PlayletCommentHeaderView) aCListenerS35S0200000_22.l0).LJI();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_type", "ysz_structure_anchor");
        String simpleName = null;
        if (awemeLIZLLL != null) {
            aid = awemeLIZLLL.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (awemeLIZLLL != null && (author = awemeLIZLLL.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", strLJI);
        if (awemeLIZLLL != null && (anchorInfo4 = awemeLIZLLL.getAnchorInfo()) != null) {
            id = anchorInfo4.getId();
        } else {
            id = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "entertainment");
        if (awemeLIZLLL != null && (anchorInfo3 = awemeLIZLLL.getAnchorInfo()) != null) {
            title = anchorInfo3.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        if (awemeLIZLLL != null && (anchorInfo2 = awemeLIZLLL.getAnchorInfo()) != null) {
            titleTag = anchorInfo2.getTitleTag();
        } else {
            titleTag = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", titleTag);
        if (awemeLIZLLL != null && (anchorInfo = awemeLIZLLL.getAnchorInfo()) != null) {
            id2 = anchorInfo.getId();
        } else {
            id2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("ysz_cid", id2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_topbar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.PlayletCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.PlayletCommentStatistics", "mobPlayletCommentBoardTopBarClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        PlayletCommentHeaderView playletCommentHeaderView = (PlayletCommentHeaderView) aCListenerS35S0200000_22.l0;
        String openUrl = ((AnchorInfo) aCListenerS35S0200000_22.l1).getOpenUrl();
        playletCommentHeaderView.getClass();
        if (openUrl != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(openUrl).buildUpon().appendQueryParameter("from", "video_comment_top_anchor").appendQueryParameter("previous_page", playletCommentHeaderView.LJII());
            User author2 = playletCommentHeaderView.LIZLLL().getAuthor();
            if (author2 != null) {
                uid2 = author2.getUid();
            } else {
                uid2 = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("author_id", uid2).appendQueryParameter("group_id", playletCommentHeaderView.LIZLLL().getAid());
            AnchorInfo anchorInfo5 = playletCommentHeaderView.LIZLLL().getAnchorInfo();
            if (anchorInfo5 != null) {
                id3 = anchorInfo5.getId();
            } else {
                id3 = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("anchor_id", id3);
            AnchorInfo anchorInfo6 = playletCommentHeaderView.LIZLLL().getAnchorInfo();
            if (anchorInfo6 != null) {
                type = anchorInfo6.getType();
            } else {
                type = null;
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_type", String.valueOf(type));
            AnchorInfo anchorInfo7 = playletCommentHeaderView.LIZLLL().getAnchorInfo();
            if (anchorInfo7 != null) {
                title2 = anchorInfo7.getTitle();
            } else {
                title2 = null;
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("anchor_title", title2);
            AnchorInfo anchorInfo8 = playletCommentHeaderView.LIZLLL().getAnchorInfo();
            if (anchorInfo8 != null) {
                titleTag2 = anchorInfo8.getTitleTag();
            } else {
                titleTag2 = null;
            }
            SmartRouter.buildRoute(playletCommentHeaderView.a, builderAppendQueryParameter5.appendQueryParameter("anchor_title_tag", titleTag2).build().toString()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.PlayletCommentHeaderView$displayView$1", "com_ss_android_ugc_aweme_header_PlayletCommentHeaderView$displayView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        boolean z;
        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg;
        Integer areaAction;
        PreviewExtendArea previewExtendArea;
        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg2;
        Map<String, String> actionParam;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILive live;
        String str;
        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg3;
        Map<String, String> actionParam2;
        User author;
        User author2;
        com.bytedance.android.livesdkapi.depend.model.live.ActionConfig actionCfg4;
        Integer areaAction2;
        PreviewExtendArea previewExtendArea2 = (PreviewExtendArea) aCListenerS35S0200000_22.l0;
        if (previewExtendArea2 != null && (actionCfg4 = previewExtendArea2.getActionCfg()) != null && (areaAction2 = actionCfg4.getAreaAction()) != null && areaAction2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            final C922550a0Q c922550a0Q = (C922550a0Q) aCListenerS35S0200000_22.l1;
            c922550a0Q.getClass();
            boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
            final long j = 0;
            if (AppContextManager.INSTANCE.isDouyinLite() && !zIsLiveAvailable) {
                Aweme mAweme = c922550a0Q.getMAweme();
                if (mAweme != null && (author2 = mAweme.getAuthor()) != null) {
                    j = author2.roomId;
                }
                final C1281390jLC c1281390jLC = new C1281390jLC(c922550a0Q.getMEnterFromMerge(), "video_head_extend", "");
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
                LiveOuterService.LLLLLLIL().LLIILZL();
                C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a0O
                    @Override // X.InterfaceC2270331Dmu
                    public final void onSuccess() {
                        c922550a0Q.LJIIIZ(j, c1281390jLC);
                    }

                    @Override // X.InterfaceC2270331Dmu
                    public final void onFail(int i) {
                        LiveOuterService.LLLLLLIL().LLIILZL();
                        C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                        CrashlyticsWrapper.log(6, "FeedKtAsyncPresenter", "install live plugin fail");
                    }
                }, c1281390jLC);
            } else {
                Aweme mAweme2 = c922550a0Q.getMAweme();
                if (mAweme2 != null && (author = mAweme2.getAuthor()) != null) {
                    j = author.roomId;
                }
                c922550a0Q.LJIIIZ(j, new C1281390jLC(c922550a0Q.getMEnterFromMerge(), "video_head_extend", ""));
            }
        } else {
            PreviewExtendArea previewExtendArea3 = (PreviewExtendArea) aCListenerS35S0200000_22.l0;
            if (previewExtendArea3 != null && (actionCfg = previewExtendArea3.getActionCfg()) != null && (areaAction = actionCfg.getAreaAction()) != null && areaAction.intValue() == 2 && (previewExtendArea = (PreviewExtendArea) aCListenerS35S0200000_22.l0) != null && (actionCfg2 = previewExtendArea.getActionCfg()) != null && (actionParam = actionCfg2.getActionParam()) != null && actionParam.containsKey("schema") && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                Context context = ((C922550a0Q) aCListenerS35S0200000_22.l1).getContext();
                PreviewExtendArea previewExtendArea4 = (PreviewExtendArea) aCListenerS35S0200000_22.l0;
                if (previewExtendArea4 != null && (actionCfg3 = previewExtendArea4.getActionCfg()) != null && (actionParam2 = actionCfg3.getActionParam()) != null) {
                    str = actionParam2.get("schema");
                } else {
                    str = null;
                }
                live.handleSchema(context, Uri.parse(str));
            }
        }
        ((C922550a0Q) aCListenerS35S0200000_22.l1).getClickCallBack().invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ext4.FeedLiveBottomExtendView$setClick$1", "com_ss_android_ugc_aweme_live_extend_FeedLiveBottomExtendView$setClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        boolean z;
        String anchorIdStr;
        String anchorIdStr2;
        String anchorIdStr3;
        String anchorIdStr4;
        String str;
        LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder = (LiveAnnouncementXtabViewHolder) aCListenerS35S0200000_22.l0;
        FeedItem feedItem = (FeedItem) aCListenerS35S0200000_22.l1;
        liveAnnouncementXtabViewHolder.getClass();
        if (feedItem.getRoom() != null) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            ((LiveAnnouncementXtabViewHolder) aCListenerS35S0200000_22.l0).q2((FeedItem) aCListenerS35S0200000_22.l1);
        } else {
            Appointment appointment = ((FeedItem) aCListenerS35S0200000_22.l1).appointment;
            if (appointment != null) {
                anchorIdStr = appointment.getAnchorIdStr();
            } else {
                anchorIdStr = null;
            }
            if (!TextUtils.isEmpty(anchorIdStr)) {
                LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder2 = (LiveAnnouncementXtabViewHolder) aCListenerS35S0200000_22.l0;
                FeedItem feedItem2 = (FeedItem) aCListenerS35S0200000_22.l1;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(liveAnnouncementXtabViewHolder2.itemView.getContext(), "//user/profile");
                smartRouteBuildRoute.withParam("enter_from", liveAnnouncementXtabViewHolder2.b);
                smartRouteBuildRoute.withParam("enter_method", liveAnnouncementXtabViewHolder2.c);
                Appointment appointment2 = feedItem2.appointment;
                String str2 = "";
                if (appointment2 == null || (anchorIdStr2 = appointment2.getAnchorIdStr()) == null) {
                    anchorIdStr2 = "";
                }
                smartRouteBuildRoute.withParam("uid", anchorIdStr2);
                smartRouteBuildRoute.open();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Appointment appointment3 = feedItem2.appointment;
                if (appointment3 == null || (anchorIdStr3 = appointment3.getAnchorIdStr()) == null) {
                    anchorIdStr3 = "";
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", anchorIdStr3);
                eventMapBuilderNewBuilder.appendParam("enter_from", liveAnnouncementXtabViewHolder2.b);
                Appointment appointment4 = feedItem2.appointment;
                if (appointment4 != null && (anchorIdStr4 = appointment4.getAnchorIdStr()) != null) {
                    str2 = anchorIdStr4;
                }
                eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
                eventMapBuilderNewBuilder.appendParam("enter_method", liveAnnouncementXtabViewHolder2.c);
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", liveAnnouncementXtabViewHolder2.b);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "enterProfile", "(Lcom/bytedance/android/live/base/model/feed/FeedItem;)V", "0");
            }
        }
        FeedItem feedItem3 = (FeedItem) aCListenerS35S0200000_22.l1;
        LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder3 = (LiveAnnouncementXtabViewHolder) aCListenerS35S0200000_22.l0;
        HashMap mapLIZ = C940470aTK.LIZ(feedItem3, liveAnnouncementXtabViewHolder3.b, liveAnnouncementXtabViewHolder3.c);
        LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder4 = (LiveAnnouncementXtabViewHolder) aCListenerS35S0200000_22.l0;
        FeedItem feedItem4 = (FeedItem) aCListenerS35S0200000_22.l1;
        liveAnnouncementXtabViewHolder4.getClass();
        if (LiveAnnouncementXtabViewHolder.s2(feedItem4)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLIZ.put("is_paidlive", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_vs_cover_click", mapLIZ, "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder$bindContainer$1", "com_ss_android_ugc_aweme_xtab_skylight_LiveAnnouncementXtabViewHolder$bindContainer$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sky.LiveAnnouncementXtabViewHolder$bindContainer$1", "com_ss_android_ugc_aweme_xtab_skylight_LiveAnnouncementXtabViewHolder$bindContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String anchorId;
        long roomId;
        String simpleName;
        String str6;
        Room room;
        Long gameTagId;
        Room room2;
        Room room3;
        aCListenerS35S0200000_22.getClass();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        C923160a1P c923160a1P = new C923160a1P((Context) aCListenerS35S0200000_22.l0, ((C917790Zsk) aCListenerS35S0200000_22.l1).getRoom());
        C920120ZwV previewContext = ((C917790Zsk) aCListenerS35S0200000_22.l1).getPreviewContext();
        String str7 = "";
        if (previewContext == null || (str = previewContext.j) == null) {
            str = "";
        }
        c923160a1P.LIZIZ.LJ = str;
        String str8 = "leave_window_recommend";
        if (Intrinsics.areEqual(((C917790Zsk) aCListenerS35S0200000_22.l1).e, "game_live")) {
            str2 = "leave_window_recommend";
        } else {
            str2 = "leave_window";
        }
        c923160a1P.LIZIZ.LJFF = str2;
        c923160a1P.LIZLLL("content_category", String.valueOf(((C917790Zsk) aCListenerS35S0200000_22.l1).getCardsResponse().LIZ()));
        PreviewCardConditionRecord record = ((C917790Zsk) aCListenerS35S0200000_22.l1).getRecord();
        if (record == null || (str3 = record.LIZ) == null) {
            str3 = "0";
        }
        c923160a1P.LIZLLL("similar_anchor_id", str3);
        C920120ZwV previewContext2 = ((C917790Zsk) aCListenerS35S0200000_22.l1).getPreviewContext();
        if (previewContext2 == null || (str4 = previewContext2.o) == null) {
            str4 = "";
        }
        c923160a1P.LIZLLL("live.intent.extra.REQUEST_ID", str4);
        if (((C917790Zsk) aCListenerS35S0200000_22.l1).getCardsResponse().LIZ() == 2) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "2";
        }
        c923160a1P.LIZLLL("aggr_room_type", str5);
        c937470aOU.LIZJ(c923160a1P);
        ((ArrayList) ((C917790Zsk) aCListenerS35S0200000_22.l1).getCardsResponse().LJ).add(((C917790Zsk) aCListenerS35S0200000_22.l1).getRoom());
        ((C917790Zsk) aCListenerS35S0200000_22.l1).getOnCardClick().invoke();
        C917790Zsk c917790Zsk = (C917790Zsk) aCListenerS35S0200000_22.l1;
        c917790Zsk.getClass();
        LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, c917790Zsk.a);
        liveLogParamFromRoom.LIZJ("enter_method", "leave_window_recommend");
        C920120ZwV c920120ZwV = c917790Zsk.d;
        if (c920120ZwV == null || (room3 = c920120ZwV.G) == null || (anchorId = room3.getAnchorId()) == null) {
            anchorId = "";
        }
        liveLogParamFromRoom.LIZJ("background_anchor_id", anchorId);
        C920120ZwV c920120ZwV2 = c917790Zsk.d;
        long jLongValue = 0;
        if (c920120ZwV2 != null && (room2 = c920120ZwV2.G) != null) {
            roomId = room2.getRoomId();
        } else {
            roomId = 0;
        }
        liveLogParamFromRoom.LIZIZ(Long.valueOf(roomId), "background_room_id");
        C920120ZwV c920120ZwV3 = c917790Zsk.d;
        if (c920120ZwV3 != null && (room = c920120ZwV3.G) != null && (gameTagId = room.getGameTagId()) != null) {
            jLongValue = gameTagId.longValue();
        }
        liveLogParamFromRoom.LIZIZ(Long.valueOf(jLongValue), "background_game_tag_id");
        if (!Intrinsics.areEqual(c917790Zsk.e, "game_live")) {
            str8 = "leave_window";
        }
        liveLogParamFromRoom.LIZIZ = str8;
        C920120ZwV c920120ZwV4 = c917790Zsk.d;
        if (c920120ZwV4 != null && (str6 = c920120ZwV4.j) != null) {
            str7 = str6;
        }
        liveLogParamFromRoom.LIZ = str7;
        LiveOuterService.LLLLLLIL().LLIIIJ();
        C921650Zyy.LIZ.LIZIZ("livesdk_leave_window_click", liveLogParamFromRoom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.backCard.v.RoomLargeCardView$1", "com_ss_android_ugc_aweme_feed_widget_backCard_view_RoomLargeCardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String anchorId;
        long roomId;
        String simpleName;
        String str6;
        Room room;
        Long gameTagId;
        Room room2;
        Room room3;
        aCListenerS35S0200000_22.getClass();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        C923160a1P c923160a1P = new C923160a1P((Context) aCListenerS35S0200000_22.l0, ((C917780Zsj) aCListenerS35S0200000_22.l1).getRoom());
        C920120ZwV previewContext = ((C917780Zsj) aCListenerS35S0200000_22.l1).getPreviewContext();
        String str7 = "";
        if (previewContext == null || (str = previewContext.j) == null) {
            str = "";
        }
        c923160a1P.LIZIZ.LJ = str;
        String str8 = "leave_window_recommend";
        if (Intrinsics.areEqual(((C917780Zsj) aCListenerS35S0200000_22.l1).e, "game_live")) {
            str2 = "leave_window_recommend";
        } else {
            str2 = "leave_window";
        }
        c923160a1P.LIZIZ.LJFF = str2;
        c923160a1P.LIZLLL("content_category", String.valueOf(((C917780Zsj) aCListenerS35S0200000_22.l1).getCardsResponse().LIZ()));
        PreviewCardConditionRecord record = ((C917780Zsj) aCListenerS35S0200000_22.l1).getRecord();
        if (record == null || (str3 = record.LIZ) == null) {
            str3 = "0";
        }
        c923160a1P.LIZLLL("similar_anchor_id", str3);
        C920120ZwV previewContext2 = ((C917780Zsj) aCListenerS35S0200000_22.l1).getPreviewContext();
        if (previewContext2 == null || (str4 = previewContext2.o) == null) {
            str4 = "";
        }
        c923160a1P.LIZLLL("live.intent.extra.REQUEST_ID", str4);
        if (((C917780Zsj) aCListenerS35S0200000_22.l1).getCardsResponse().LIZ() == 2) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "2";
        }
        c923160a1P.LIZLLL("aggr_room_type", str5);
        c937470aOU.LIZJ(c923160a1P);
        ((ArrayList) ((C917780Zsj) aCListenerS35S0200000_22.l1).getCardsResponse().LJ).add(((C917780Zsj) aCListenerS35S0200000_22.l1).getRoom());
        ((C917780Zsj) aCListenerS35S0200000_22.l1).getOnCardClick().invoke();
        C917780Zsj c917780Zsj = (C917780Zsj) aCListenerS35S0200000_22.l1;
        c917780Zsj.getClass();
        LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, c917780Zsj.a);
        liveLogParamFromRoom.LIZJ("enter_method", "leave_window_recommend");
        C920120ZwV c920120ZwV = c917780Zsj.d;
        if (c920120ZwV == null || (room3 = c920120ZwV.G) == null || (anchorId = room3.getAnchorId()) == null) {
            anchorId = "";
        }
        liveLogParamFromRoom.LIZJ("background_anchor_id", anchorId);
        C920120ZwV c920120ZwV2 = c917780Zsj.d;
        long jLongValue = 0;
        if (c920120ZwV2 != null && (room2 = c920120ZwV2.G) != null) {
            roomId = room2.getRoomId();
        } else {
            roomId = 0;
        }
        liveLogParamFromRoom.LIZIZ(Long.valueOf(roomId), "background_room_id");
        C920120ZwV c920120ZwV3 = c917780Zsj.d;
        if (c920120ZwV3 != null && (room = c920120ZwV3.G) != null && (gameTagId = room.getGameTagId()) != null) {
            jLongValue = gameTagId.longValue();
        }
        liveLogParamFromRoom.LIZIZ(Long.valueOf(jLongValue), "background_game_tag_id");
        if (!Intrinsics.areEqual(c917780Zsj.e, "game_live")) {
            str8 = "leave_window";
        }
        liveLogParamFromRoom.LIZIZ = str8;
        C920120ZwV c920120ZwV4 = c917780Zsj.d;
        if (c920120ZwV4 != null && (str6 = c920120ZwV4.j) != null) {
            str7 = str6;
        }
        liveLogParamFromRoom.LIZ = str7;
        LiveOuterService.LLLLLLIL().LLIIIJ();
        C921650Zyy.LIZ.LIZIZ("livesdk_leave_window_click", liveLogParamFromRoom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.backCard.v.RoomSmallCardView$1", "com_ss_android_ugc_aweme_feed_widget_backCard_view_RoomSmallCardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) {
        String nickName;
        String nickName2;
        String nickName3;
        boolean z = ((LiveEndTitleWidget) aCListenerS35S0200000_22.l0).F;
        Room room = (Room) aCListenerS35S0200000_22.l1;
        HashMap map = new HashMap();
        map.put("event_page", "live_end");
        String simpleName = null;
        if (z) {
            map.put("status", "set");
            map.put("click_type", "cancel");
            IUser iUserAuthor = room.author();
            if (iUserAuthor != null) {
                nickName3 = iUserAuthor.getNickName();
            } else {
                nickName3 = null;
            }
            map.put("event_author_name", nickName3);
            map.put("event_author_id", room.getAnchorId());
        } else {
            map.put("status", "not_set");
            map.put("click_type", "watch");
            IUser iUserAuthor2 = room.author();
            if (iUserAuthor2 != null) {
                nickName = iUserAuthor2.getNickName();
            } else {
                nickName = null;
            }
            map.put("event_author_name", nickName);
            map.put("event_author_id", room.getAnchorId());
        }
        LiveEndTitleWidget.Bh("livesdk_watch_express_click", map);
        if (!NotificationManagerCompat.from(((LiveEndTitleWidget) aCListenerS35S0200000_22.l0).context).areNotificationsEnabled() && C946840adb.LIZ() && !((LiveEndTitleWidget) aCListenerS35S0200000_22.l0).F) {
            Room room2 = (Room) aCListenerS35S0200000_22.l1;
            HashMap map2 = new HashMap();
            map2.put("event_page", "live_end");
            IUser iUserAuthor3 = room2.author();
            if (iUserAuthor3 != null) {
                nickName2 = iUserAuthor3.getNickName();
            } else {
                nickName2 = null;
            }
            map2.put("event_author_name", nickName2);
            map2.put("event_author_id", room2.getAnchorId());
            LiveEndTitleWidget.Bh("live_start_notice", map2);
            ((LiveEndTitleWidget) aCListenerS35S0200000_22.l0).b2.add(new C940830aTu((Room) aCListenerS35S0200000_22.l1));
        } else {
            ((LiveEndTitleWidget) aCListenerS35S0200000_22.l0).wh((Room) aCListenerS35S0200000_22.l1, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndTitleWidget$showNewLiveSubscribe$1$1", "com_bytedance_android_livesdk_chatroom_end_LiveEndTitleWidget$showNewLiveSubscribe$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS35S0200000_22 aCListenerS35S0200000_22, View view) throws JSONException {
        String simpleName;
        String strOptString;
        String strOptString2;
        String aid;
        String authorUid;
        String extra;
        Integer numValueOf;
        String requestId;
        String aid2;
        String authorUid2;
        String strOptString3;
        String strOptString4;
        String string;
        String authorUid3;
        AwemeRawAd awemeRawAdLIZIZ;
        String string2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        AnchorInfo anchorInfo;
        String str = ((CommerceLabelStruct) aCListenerS35S0200000_22.l0).schema;
        if (str != null && StringUtilKt.isNotNullOrEmpty(str)) {
            CommerceLabelStruct commerceLabelStruct = (CommerceLabelStruct) aCListenerS35S0200000_22.l0;
            C946620adF c946620adF = (C946620adF) aCListenerS35S0200000_22.l1;
            JSONObject jSONObjectLIZ = C405390FoE.LIZ(commerceLabelStruct);
            String str2 = "";
            if (jSONObjectLIZ == null) {
                strOptString = "";
                strOptString2 = "";
            } else {
                strOptString2 = jSONObjectLIZ.optString("shop_id", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                strOptString = jSONObjectLIZ.optString("entrance_location", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            }
            ALog.i("EcomTagStorePresenter", "updateStore, shopId: " + strOptString2 + ", entranceLocation: " + strOptString);
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            pairArr[1] = TuplesKt.to("store_type", "shop");
            pairArr[2] = TuplesKt.to("shop_id", strOptString2);
            pairArr[3] = TuplesKt.to("entrance_location", strOptString);
            String str3 = c946620adF.h;
            if (str3 == null) {
                str3 = "";
            }
            pairArr[4] = TuplesKt.to("store_source_page", str3);
            pairArr[5] = TuplesKt.to("store_group_type", UGCMonitor.TYPE_VIDEO);
            Aweme awemeLJJIJLIJ = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            pairArr[6] = TuplesKt.to("pre_group_id", aid);
            Aweme awemeLJJIJLIJ2 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                authorUid = awemeLJJIJLIJ2.getAuthorUid();
            } else {
                authorUid = null;
            }
            pairArr[7] = TuplesKt.to("pre_group_user_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_store_entrance", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter$updateStore$1$1", "com_ss_android_ugc_aweme_feed_ecom_store_EcomTagStorePresenter$updateStore$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            Aweme awemeLJJIJLIJ3 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (anchorInfo = awemeLJJIJLIJ3.getAnchorInfo()) != null) {
                extra = anchorInfo.getExtra();
            } else {
                extra = null;
            }
            JSONObject jSONObjectLJJJJLI = c946620adF.LJJJJLI(extra);
            Pair[] pairArr2 = new Pair[12];
            pairArr2[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            String str4 = c946620adF.h;
            if (str4 == null) {
                str4 = "";
            }
            pairArr2[1] = TuplesKt.to("enter_from", str4);
            pairArr2[2] = TuplesKt.to("shop_id", strOptString2);
            Aweme awemeLJJIJLIJ4 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                numValueOf = Integer.valueOf(awemeLJJIJLIJ4.getFollowStatus());
            } else {
                numValueOf = null;
            }
            pairArr2[3] = TuplesKt.to("follow_status", String.valueOf(numValueOf));
            Aweme awemeLJJIJLIJ5 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null) {
                requestId = awemeLJJIJLIJ5.getRequestId();
            } else {
                requestId = null;
            }
            pairArr2[4] = TuplesKt.to("request_id", requestId);
            pairArr2[5] = TuplesKt.to("video_toshop_type", "up");
            Aweme awemeLJJIJLIJ6 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null) {
                aid2 = awemeLJJIJLIJ6.getAid();
            } else {
                aid2 = null;
            }
            pairArr2[6] = TuplesKt.to("group_id", aid2);
            Aweme awemeLJJIJLIJ7 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ7 != null) {
                authorUid2 = awemeLJJIJLIJ7.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            pairArr2[7] = TuplesKt.to("author_id", authorUid2);
            if (jSONObjectLJJJJLI == null || (strOptString3 = jSONObjectLJJJJLI.optString("promotion_id")) == null) {
                strOptString3 = "";
            }
            pairArr2[8] = TuplesKt.to("commodity_id", strOptString3);
            if (jSONObjectLJJJJLI == null || (strOptString4 = jSONObjectLJJJJLI.optString("promotion_source")) == null) {
                strOptString4 = "";
            }
            pairArr2[9] = TuplesKt.to("commodity_type", strOptString4);
            Aweme awemeLJJIJLIJ8 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ8 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ8)) == null || (creativeId = awemeRawAdLIZIZ2.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            pairArr2[10] = TuplesKt.to("cid", string);
            Aweme awemeLJJIJLIJ9 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ9 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ9)) != null && (string2 = Integer.valueOf(awemeRawAdLIZIZ.getAdType()).toString()) != null) {
                str2 = string2;
            }
            pairArr2[11] = TuplesKt.to("ad_type", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_click_toshop", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter$updateStore$1$1", "com_ss_android_ugc_aweme_feed_ecom_store_EcomTagStorePresenter$updateStore$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            Aweme awemeLJJIJLIJ10 = c946620adF.LJJIJLIJ();
            if (awemeLJJIJLIJ10 != null && awemeLJJIJLIJ10.isAd()) {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("shop_id", strOptString2);
                Aweme awemeLJJIJLIJ11 = c946620adF.LJJIJLIJ();
                if (awemeLJJIJLIJ11 != null) {
                    authorUid3 = awemeLJJIJLIJ11.getAuthorUid();
                } else {
                    authorUid3 = null;
                }
                jSONObject.putOpt("author_id", authorUid3);
                map.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                FeedRawAdLogServiceImpl.LJLLI().LJJLIIIJLJLI(c946620adF.getQContext().context(), c946620adF.LJJIJLIJ(), "shop_unit_top", map);
            }
            C1027220cjF.LIZIZ().openCommerceRouterSchema(c946620adF.getQContext().activity(), str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0200000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.sto.EcomTagStorePresenter$updateStore$1$1", "com_ss_android_ugc_aweme_feed_ecom_store_EcomTagStorePresenter$updateStore$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS35S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
