package Y;

import X.AbstractC1161500gDp;
import X.C01NK;
import X.C0L2B;
import X.C0WDG;
import X.C0XNL;
import X.C1078390e3m;
import X.C1107970epU;
import X.C1107980epV;
import X.C1109520erz;
import X.C1109660esD;
import X.C1111930evs;
import X.C1127160fKR;
import X.C1128390fMQ;
import X.C1128930fNI;
import X.C1131030fQg;
import X.C1131060fQj;
import X.C1131220fQz;
import X.C1132950fTm;
import X.C1132960fTn;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133120fU3;
import X.C1133560fUl;
import X.C1133660fUv;
import X.C1133690fUy;
import X.C1134330fW0;
import X.C1134350fW2;
import X.C1134720fWd;
import X.C1139270fdy;
import X.C1143790flG;
import X.C1148560fsx;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1153140g0L;
import X.C1153150g0M;
import X.C1154170g20;
import X.C1154470g2U;
import X.C1225700htN;
import X.C1230260i0j;
import X.C1234050i6q;
import X.C1311810k8G;
import X.C1312100k8j;
import X.C1425805bJ;
import X.C1669160tQd;
import X.C1697090u9g;
import X.C1740710vI2;
import X.C1866710yZG;
import X.C20548015Lv;
import X.C20936016pX;
import X.C2249061Cth;
import X.C2318031Fhe;
import X.C943390aY2;
import X.InterfaceC1107760ep9;
import X.InterfaceC1109530es0;
import X.InterfaceC1110430etS;
import X.InterfaceC1111910evq;
import X.InterfaceC1123430fEQ;
import X.InterfaceC1131130fQq;
import X.InterfaceC1136200fZ1;
import X.InterfaceC20867216eR;
import X.InterfaceC2209291BSa;
import X.InterfaceViewOnClickListenerC1127150fKQ;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRankUnlockView;
import com.bytedance.android.live.vip.presenter.VipEmojiTemplatePresenter;
import com.bytedance.android.live.vip.view.GetPictureMethodDialog;
import com.bytedance.android.live.vip.view.VipEmojiTemplatePanel;
import com.bytedance.android.livesdk.chatroom.ui.ThrowableRemindDialog;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftConfirmNewDialog;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.android.ug.legacy.material.AuctionAdsActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.widget.guide.xiaomi.XiaomiPermissionDialog;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.push.NewShoppingInnerPushWidget;
import com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingInnerPushWidget;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget;
import com.ss.android.ugc.aweme.goldbooster.innerpush.view.StationLetterViewWidget;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterViewContent;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.StationLetterViewContent;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.IMFriendWidgetGuideDialog;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDDateOuterDialog;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.guide.MarketingWidgetGuideDialog;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.playlet.feed.recommend.PlayletRecommendInfoPresenter;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.NLETimeLine;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.TrackBean;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView;
import com.ss.android.ugc.aweme.template.view.TemplateDetailFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.utils.TemplateInfoTestActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.gamora.editor.cutsame.scene.SmartVideoTestActivity;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.pendant_base.playlet_tab.PlayletTabPendantComponent;
import com.ss.android.ugc.pendant_base.presenter.TopViewPresenter;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS42S2100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS947S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class ACListenerS62S0100000_25 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$10(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        XiaomiPermissionDialog.m675onViewCreated$lambda3((XiaomiPermissionDialog) aCListenerS62S0100000_25.l0, view);
    }

    public static final void onClick$3(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ((ThrowableRemindDialog) aCListenerS62S0100000_25.l0).lambda$onCreate$0(view);
    }

    public static final void onClick$9(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        XiaomiPermissionDialog.m674onViewCreated$lambda2((XiaomiPermissionDialog) aCListenerS62S0100000_25.l0, view);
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
        }
    }

    public ACListenerS62S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$0(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$1(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$1(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$12(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$6(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$13(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$7(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$14(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$8(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$15(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$9(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$16(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$10(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$17(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$11(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$18(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$12(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$2(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$2(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$20(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$13(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$21(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$14(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$22(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$15(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$23(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$16(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$24(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$17(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$25(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$18(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$26(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$19(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$27(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$20(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$28(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$21(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$29(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$22(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$30(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$23(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$31(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$24(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$32(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$25(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$33(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$26(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$34(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$27(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$35(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$28(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$36(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$29(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$37(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$30(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$38(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$31(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$39(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$32(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$40(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$33(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$42(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$34(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$43(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$35(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$6(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$3(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$7(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$4(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$8(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS62S0100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
            LIZ$5(aCListenerS62S0100000_25, view);
        }
    }

    public static final void onClick$11(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ((C1230260i0j) aCListenerS62S0100000_25.l0).getQContext().vmOfFragment(AbstractC1161500gDp.class).getClass();
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
        ((C1230260i0j) aCListenerS62S0100000_25.l0).getQContext().vmOfFragment(AbstractC1161500gDp.class).getClass();
        throw null;
    }

    public static final void onClick$4(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ((FastGiftConfirmNewDialog) aCListenerS62S0100000_25.l0).getMDialogOnClickListener();
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
        ((FastGiftConfirmNewDialog) aCListenerS62S0100000_25.l0).getMDialogOnClickListener();
        throw null;
    }

    public static final void onClick$5(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ((FastGiftConfirmNewDialog) aCListenerS62S0100000_25.l0).getMDialogOnClickListener();
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS62S0100000_25.class.getName());
        ((FastGiftConfirmNewDialog) aCListenerS62S0100000_25.l0).getMDialogOnClickListener();
        throw null;
    }

    public static void LIZ$31(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        aCListenerS62S0100000_25.getClass();
        UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
        UGAllLinksManager.ID id = UGAllLinksManager.ID.TOP_VIEW;
        uGAllLinksManager.getClass();
        UGAllLinksManager.LJ(id);
        ((TopViewPresenter) aCListenerS62S0100000_25.l0).getClass();
        VideoCountPresenter videoCountPresenterG = TopViewPresenter.g();
        String simpleName = null;
        if (videoCountPresenterG != null) {
            videoCountPresenterG.LLLJ("main_float_pendant", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pre.TopViewPresenter$initNormalPendant$1", "com_ss_android_ugc_pendant_base_presenter_TopViewPresenter$initNormalPendant$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        aCListenerS62S0100000_25.getClass();
        UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
        UGAllLinksManager.ID id = UGAllLinksManager.ID.TOP_VIEW;
        uGAllLinksManager.getClass();
        UGAllLinksManager.LJ(id);
        ((TopViewPresenter) aCListenerS62S0100000_25.l0).getClass();
        VideoCountPresenter videoCountPresenterG = TopViewPresenter.g();
        String simpleName = null;
        if (videoCountPresenterG != null) {
            videoCountPresenterG.LLLJ("main_float_pendant", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pre.TopViewPresenter$resetClick$1", "com_ss_android_ugc_pendant_base_presenter_TopViewPresenter$resetClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$19(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        final C1154170g20 c1154170g20 = (C1154170g20) aCListenerS62S0100000_25.l0;
        c1154170g20.getClass();
        C1143790flG.LJII = System.currentTimeMillis();
        if (C1139270fdy.LJII()) {
            Fragment fragment = c1154170g20.e;
            if (fragment != null && (fragment instanceof C1154470g2U)) {
                ((C1154470g2U) fragment).onEvent(new IEvent() { // from class: X.0fm0
                    public final /* synthetic */ String LIZ = "leavePage";
                    public final /* synthetic */ JSONObject LIZIZ = null;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }
                });
            }
        } else {
            C0WDG.LIZ.LJIIIIZZ("luckycatLeavePage", null);
        }
        TimonTransmit.android_view_View_postDelayed(c1154170g20.f, new Runnable() { // from class: X.0flz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1144260fm1 interfaceC1144260fm1 = c1154170g20.g;
                if (interfaceC1144260fm1 != null) {
                    interfaceC1144260fm1.onClose();
                }
            }
        }, SettingsManager.getInstance().getLongValue("hide_money_growth_timeout_duration", 0L));
    }

    public static final void onClick$41(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ((PKRankUnlockView) aCListenerS62S0100000_25.l0).k.invoke();
        HashMap map = new HashMap();
        map.put("btn_type", "change_to_pk");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_season_rank_detail_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$0(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        VipEmojiTemplatePanel vipEmojiTemplatePanel = (VipEmojiTemplatePanel) aCListenerS62S0100000_25.l0;
        if (vipEmojiTemplatePanel.hasPortrait && vipEmojiTemplatePanel.hasText) {
            VipEmojiTemplatePresenter vipEmojiTemplatePresenter = vipEmojiTemplatePanel.presenter;
            if (vipEmojiTemplatePresenter != null) {
                vipEmojiTemplatePresenter.LIZLLL();
            }
            String requestPage = ((VipEmojiTemplatePanel) aCListenerS62S0100000_25.l0).mRequestPage;
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage));
            if (!C1148560fsx.LIZ()) {
                mapMutableMapOf.put("anchor_id", C1148560fsx.LIZIZ());
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_sample_emoji_upload", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.vip.v.VipEmojiTemplatePanel$initView$2", "com_bytedance_android_live_vip_view_VipEmojiTemplatePanel$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String schema;
        aCListenerS62S0100000_25.getClass();
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZ("LongLinkStationLetterViewWidget", "on LongLinkStationLetterView root click");
        ((LongLinkStationLetterViewWidget) aCListenerS62S0100000_25.l0).mobClick();
        Activity activityLJ = C1740710vI2.LJ();
        String simpleName = null;
        if (activityLJ != null) {
            LongLinkStationLetterViewWidget longLinkStationLetterViewWidget = (LongLinkStationLetterViewWidget) aCListenerS62S0100000_25.l0;
            longLinkStationLetterViewWidget.recordBtmInfo();
            IIMMainProxy imMainProxy = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getImMainProxy();
            if (imMainProxy != null) {
                LongLinkStationLetterViewContent longLinkStationLetterViewContent = longLinkStationLetterViewWidget.mStationLetterViewContent;
                if (longLinkStationLetterViewContent != null) {
                    schema = longLinkStationLetterViewContent.getSchema();
                } else {
                    schema = null;
                }
                imMainProxy.jumpToDeepLink(activityLJ, schema);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.inn.v.LongLinkStationLetterViewWidget$showBannerContent$1$1", "com_ss_android_ugc_aweme_goldbooster_innerpush_view_LongLinkStationLetterViewWidget$showBannerContent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String schema;
        aCListenerS62S0100000_25.getClass();
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZ("StationLetterViewWidget", "on StationLetterViewWidget root click");
        ((StationLetterViewWidget) aCListenerS62S0100000_25.l0).mobClick();
        Activity activityLJ = C1740710vI2.LJ();
        String simpleName = null;
        if (activityLJ != null) {
            StationLetterViewWidget stationLetterViewWidget = (StationLetterViewWidget) aCListenerS62S0100000_25.l0;
            stationLetterViewWidget.recordBtmInfo();
            IIMMainProxy imMainProxy = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getImMainProxy();
            if (imMainProxy != null) {
                StationLetterViewContent stationLetterViewContent = stationLetterViewWidget.mStationLetterViewContent;
                if (stationLetterViewContent != null) {
                    schema = stationLetterViewContent.getSchema();
                } else {
                    schema = null;
                }
                imMainProxy.jumpToDeepLink(activityLJ, schema);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.inn.v.StationLetterViewWidget$showBannerContent$1$1", "com_ss_android_ugc_aweme_goldbooster_innerpush_view_StationLetterViewWidget$showBannerContent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        String simpleName;
        Set<Map.Entry<String, String>> setEntrySet;
        PopupV2Processor popupV2Processor = (PopupV2Processor) aCListenerS62S0100000_25.l0;
        popupV2Processor.LJI.mobCloseEvent(DialogCloseWay.CLOSE_BTN, popupV2Processor.LJII);
        if (((PopupV2Processor) aCListenerS62S0100000_25.l0).LJFF) {
            JSONObject jSONObject = new JSONObject();
            Map<String, String> logExtra = ((PopupV2Processor) aCListenerS62S0100000_25.l0).LIZIZ.getLogExtra();
            if (logExtra != null && (setEntrySet = logExtra.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("button_type", "close");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", jSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor", "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor$onImageRequestSuccess$2$1$3$1$2", "com_ss_android_ugc_aweme_goldbooster_popup_activity_PopupV2Processor$onImageRequestSuccess$2$1$3$1$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        ((PopupV2Processor) aCListenerS62S0100000_25.l0).LIZJ.dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.act.PopupV2Processor$onImageRequestSuccess$2$1$3$1$2", "com_ss_android_ugc_aweme_goldbooster_popup_activity_PopupV2Processor$onImageRequestSuccess$2$1$3$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        C20548015Lv fireWidgetHelper = ((IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0).getFireWidgetHelper();
        SingleSessionInfo singleSessionInfo = ((IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0).getSingleSessionInfo();
        fireWidgetHelper.getClass();
        C20548015Lv.LIZJ(true, singleSessionInfo);
        if (C1669160tQd.LIZIZ()) {
            ((IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0).dismiss();
            ((IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0).playFloatGuideVideo();
        } else {
            IMFriendWidgetGuideDialog iMFriendWidgetGuideDialog = (IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0;
            Context context = iMFriendWidgetGuideDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iMFriendWidgetGuideDialog.setHasRequestPermission(C1669160tQd.LIZ(context));
            if (!((IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0).getHasRequestPermission()) {
                IMFriendWidgetGuideDialog iMFriendWidgetGuideDialog2 = (IMFriendWidgetGuideDialog) aCListenerS62S0100000_25.l0;
                Context context2 = iMFriendWidgetGuideDialog2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iMFriendWidgetGuideDialog2.backToLauncher(context2);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("widget_type", "friend_message_widget");
        String simpleName = null;
        CommonExtKt.LJJL(jSONObject, null);
        C1866710yZG.LJI("click_im_widget_guide_page", jSONObject);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1123430fEQ ug = platformAbility.getUg();
        platformAbility.getUg().LJIL();
        ug.LJIJJ("confirm");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.IMFriendWidgetGuideDialog$initView$1", "com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        WeakReference<Surface> weakReference;
        Surface surface;
        String simpleName;
        ((IMFloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZJ();
        if (((IMFloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LJI()) {
            IMFloatGuideVideoPlayerManager.LJIIIIZZ((IMFloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0, false, 3);
        } else {
            IMFloatGuideVideoPlayerManager iMFloatGuideVideoPlayerManager = (IMFloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0;
            if (iMFloatGuideVideoPlayerManager.LJFF() && !iMFloatGuideVideoPlayerManager.LJI() && (weakReference = iMFloatGuideVideoPlayerManager.LJIILIIL) != null && (surface = weakReference.get()) != null) {
                ISimPlayer iSimPlayer = iMFloatGuideVideoPlayerManager.LJI;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(surface, true);
                }
                ISimPlayer iSimPlayer2 = iMFloatGuideVideoPlayerManager.LJI;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.resume();
                }
            }
        }
        ((IMFloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZIZ(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.top2.wid5.IMFloatGuideVideoPlayerManager$playOrPauseAction$1", "com_ss_android_ugc_aweme_im_sdk_chat_rips_topbar_widgetguide_IMFloatGuideVideoPlayerManager$playOrPauseAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$15(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String strLIZ;
        String str;
        C1107980epV c1107980epVLIZ;
        aCListenerS62S0100000_25.getClass();
        ICoinFriendDiggTaskService iCoinFriendDiggTaskServiceLJI = CoinFriendDiggTaskServiceImpl.LJI();
        C1107970epU c1107970epU = (C1107970epU) ((Ref.ObjectRef) aCListenerS62S0100000_25.l0).element;
        String simpleName = null;
        if (c1107970epU != null && (c1107980epVLIZ = c1107970epU.LIZ()) != null) {
            strLIZ = c1107980epVLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        iCoinFriendDiggTaskServiceLJI.LIZ(strLIZ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_id", "collect_friend_like");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "android");
        eventMapBuilderNewBuilder.appendParam("target", "task_detail");
        C1107970epU c1107970epU2 = (C1107970epU) ((Ref.ObjectRef) aCListenerS62S0100000_25.l0).element;
        if (c1107970epU2 != null) {
            str = c1107970epU2.LJFF;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        String strLIZIZ = CoinFriendDiggTaskServiceImpl.LJI().LIZIZ(false);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_collect_like_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget", "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget$inflateHeadLayout$4$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_SharePanelWidget$inflateHeadLayout$4$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.SharePanelWidget$inflateHeadLayout$4$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_SharePanelWidget$inflateHeadLayout$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        MarketingWidgetGuideDialog marketingWidgetGuideDialog = (MarketingWidgetGuideDialog) aCListenerS62S0100000_25.l0;
        marketingWidgetGuideDialog.autoDismissed = true;
        marketingWidgetGuideDialog.dismissSafely();
        C1111930evs c1111930evs = C1111930evs.LIZ;
        String showFrom = ((MarketingWidgetGuideDialog) aCListenerS62S0100000_25.l0).getShowFrom();
        c1111930evs.getClass();
        C1111930evs.LIZIZ(showFrom, "close");
        InterfaceC1111910evq listener = ((MarketingWidgetGuideDialog) aCListenerS62S0100000_25.l0).getListener();
        String simpleName = null;
        if (listener != null) {
            listener.LIZLLL(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.app3.gu.MarketingWidgetGuideDialog$initView$1", "com_ss_android_ugc_aweme_marketing_impl_appwidget_guide_MarketingWidgetGuideDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        aCListenerS62S0100000_25.getClass();
        C1111930evs c1111930evs = C1111930evs.LIZ;
        String showFrom = ((MarketingWidgetGuideDialog) aCListenerS62S0100000_25.l0).getShowFrom();
        c1111930evs.getClass();
        C1111930evs.LIZIZ(showFrom, "finish");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.addFlags(268435456);
        InterfaceC1111910evq listener = ((MarketingWidgetGuideDialog) aCListenerS62S0100000_25.l0).getListener();
        String simpleName = null;
        if (listener != null) {
            listener.LIZIZ(null);
        }
        ((MarketingWidgetGuideDialog) aCListenerS62S0100000_25.l0).startActivity(intent);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.app3.gu.MarketingWidgetGuideDialog$updateView$2", "com_ss_android_ugc_aweme_marketing_impl_appwidget_guide_MarketingWidgetGuideDialog$updateView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        aCListenerS62S0100000_25.getClass();
        String requestPage = ((VipEmojiTemplatePanel) aCListenerS62S0100000_25.l0).mRequestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage));
        if (!C1148560fsx.LIZ()) {
            mapMutableMapOf.put("anchor_id", C1148560fsx.LIZIZ());
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_sample_emoji_word_edit", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS62S0100000_25.toString());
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vip.v.VipEmojiTemplatePanel$initView$7", "com_bytedance_android_live_vip_view_VipEmojiTemplatePanel$initView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$20(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        String simpleName;
        JSONObject jSONObject;
        ShoppingPendantManager shoppingPendantManager = (ShoppingPendantManager) aCListenerS62S0100000_25.l0;
        shoppingPendantManager.getClass();
        ShoppingPendantManager.LIZIZ("click_pendant", new JSONObject());
        InterfaceC1131130fQq interfaceC1131130fQq = shoppingPendantManager.d;
        if (interfaceC1131130fQq != null) {
            JSONObject jSONObject2 = new JSONObject();
            C1131030fQg value = shoppingPendantManager.h.getValue();
            if (value == null || (jSONObject = FastJSONObject.anyToJSONObject(value)) == null) {
                jSONObject = new JSONObject("{}");
            }
            jSONObject2.put("taskInfo", jSONObject);
            jSONObject2.put("countDownTime", shoppingPendantManager.f);
            interfaceC1131130fQq.sendEvent("onAdShoppingPendantClick", jSONObject2);
        }
        C1131220fQz c1131220fQz = shoppingPendantManager.i;
        if (c1131220fQz != null) {
            c1131220fQz.LIZ();
        }
        C1131060fQj.LIZ.storeBoolean("can_show_guide_page", false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.pen1.ShoppingPendantManager$initPendantForMainPage$1$1", "com_ss_android_ugc_aweme_rewarded_ad_pendant_ShoppingPendantManager$initPendantForMainPage$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        CountDownTimerFloatView countDownTimerFloatView = (CountDownTimerFloatView) aCListenerS62S0100000_25.l0;
        if (countDownTimerFloatView.r != 1) {
            if (!countDownTimerFloatView.x) {
                CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "current is expand, do fold animation");
                ((CountDownTimerFloatView) aCListenerS62S0100000_25.l0).LJJII();
            } else {
                CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "current is fold, do expand action");
                ((CountDownTimerFloatView) aCListenerS62S0100000_25.l0).LJJIFFI();
            }
            InterfaceC1107760ep9 interfaceC1107760ep9 = ((CountDownTimerFloatView) aCListenerS62S0100000_25.l0).C;
            if (interfaceC1107760ep9 != null) {
                interfaceC1107760ep9.LIZJ(false);
            }
        } else {
            countDownTimerFloatView.LJJIIJZLJL();
            InterfaceC1107760ep9 interfaceC1107760ep92 = ((CountDownTimerFloatView) aCListenerS62S0100000_25.l0).C;
            if (interfaceC1107760ep92 != null) {
                interfaceC1107760ep92.LIZJ(true);
            }
            CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "finish, close button click, remove view");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerFloatView$setCloseButtonClickListener$1", "com_ss_android_ugc_aweme_task_commonmodule_commontemplate_countdowntimer_impl_CountDownTimerFloatView$setCloseButtonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        boolean z;
        C1134330fW0 c1134330fW0LIZLLL;
        C1133690fUy c1133690fUy;
        C1134350fW2 c1134350fW2LJ;
        FrameLayout frameLayout = ((MainPendantView) aCListenerS62S0100000_25.l0).P;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            MainPendantView mainPendantView = (MainPendantView) aCListenerS62S0100000_25.l0;
            Intrinsics.checkNotNull(view);
            mainPendantView.q2(view);
        } else {
            InterfaceC1136200fZ1 onClickListener = ((MainPendantView) aCListenerS62S0100000_25.l0).getOnClickListener();
            if (onClickListener != null) {
                Intrinsics.checkNotNull(view);
                C1134720fWd c1134720fWd = ((MainPendantView) aCListenerS62S0100000_25.l0).f14049m;
                if (c1134720fWd != null && (c1133690fUy = c1134720fWd.LIZ) != null && (c1134350fW2LJ = c1133690fUy.LJ()) != null) {
                    c1134330fW0LIZLLL = c1134350fW2LJ.LIZLLL();
                } else {
                    c1134330fW0LIZLLL = null;
                }
                onClickListener.LIZ(view, c1134330fW0LIZLLL);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.MainPendantView$init$1$1$3", "com_ss_android_ugc_luckybird_pendant_core_view_MainPendantView$init$1$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String strLIZLLL;
        C1133660fUv c1133660fUvLIZ;
        C1132990fTq c1132990fTqLIZJ;
        C1132980fTp c1132980fTpLIZJ;
        C1132950fTm c1132950fTmLJI;
        C1133120fU3 c1133120fU3LIZLLL;
        aCListenerS62S0100000_25.getClass();
        C943390aY2 value = C1133560fUl.LJ.getValue();
        String simpleName = null;
        if (value != null && (c1133660fUvLIZ = value.LIZ()) != null && (c1132990fTqLIZJ = c1133660fUvLIZ.LIZJ()) != null && (c1132980fTpLIZJ = c1132990fTqLIZJ.LIZJ()) != null && (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) != null && (c1133120fU3LIZLLL = c1132950fTmLJI.LIZLLL()) != null) {
            strLIZLLL = c1133120fU3LIZLLL.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        ((PlayletTabPendantComponent) aCListenerS62S0100000_25.l0).LJLIL(strLIZLLL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla28.PlayletTabPendantComponent$showBubbleAndCapsule$1$onAnimationEnd$1", "com_ss_android_ugc_pendant_base_playlet_tab_PlayletTabPendantComponent$showBubbleAndCapsule$1$onAnimationEnd$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String strLIZLLL;
        C1133660fUv c1133660fUvLIZ;
        C1132990fTq c1132990fTqLIZJ;
        C1132960fTn c1132960fTnLIZLLL;
        C1133120fU3 c1133120fU3LIZLLL;
        aCListenerS62S0100000_25.getClass();
        C943390aY2 value = C1133560fUl.LJ.getValue();
        String simpleName = null;
        if (value != null && (c1133660fUvLIZ = value.LIZ()) != null && (c1132990fTqLIZJ = c1133660fUvLIZ.LIZJ()) != null && (c1132960fTnLIZLLL = c1132990fTqLIZJ.LIZLLL()) != null && (c1133120fU3LIZLLL = c1132960fTnLIZLLL.LIZLLL()) != null) {
            strLIZLLL = c1133120fU3LIZLLL.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        ((PlayletTabPendantComponent) aCListenerS62S0100000_25.l0).LJLIL(strLIZLLL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla28.PlayletTabPendantComponent$showBubbleExtend$data$1", "com_ss_android_ugc_pendant_base_playlet_tab_PlayletTabPendantComponent$showBubbleExtend$data$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        WeakReference<Surface> weakReference;
        Surface surface;
        String simpleName;
        ((FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZLLL();
        if (((FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LJII()) {
            FloatGuideVideoPlayerManager.LJIIIZ((FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0, false, 3);
        } else {
            FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = (FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0;
            if (floatGuideVideoPlayerManager.LJI() && !floatGuideVideoPlayerManager.LJII() && (weakReference = floatGuideVideoPlayerManager.LJIILJJIL) != null && (surface = weakReference.get()) != null) {
                ISimPlayer iSimPlayer = floatGuideVideoPlayerManager.LJII;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(surface, true);
                }
                ISimPlayer iSimPlayer2 = floatGuideVideoPlayerManager.LJII;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.resume();
                }
            }
        }
        ((FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZJ(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.gu.FloatGuideVideoPlayerManager$playOrPauseAction$1", "com_bytedance_android_ug_expore_widget_guide_FloatGuideVideoPlayerManager$playOrPauseAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String strLIZLLL;
        C1133660fUv c1133660fUvLIZ;
        C1132990fTq c1132990fTqLIZJ;
        C1132980fTp c1132980fTpLIZJ;
        C1132950fTm c1132950fTmLJI;
        C1133120fU3 c1133120fU3LIZLLL;
        aCListenerS62S0100000_25.getClass();
        C943390aY2 value = C1133560fUl.LJ.getValue();
        String simpleName = null;
        if (value != null && (c1133660fUvLIZ = value.LIZ()) != null && (c1132990fTqLIZJ = c1133660fUvLIZ.LIZJ()) != null && (c1132980fTpLIZJ = c1132990fTqLIZJ.LIZJ()) != null && (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) != null && (c1133120fU3LIZLLL = c1132950fTmLJI.LIZLLL()) != null) {
            strLIZLLL = c1133120fU3LIZLLL.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        ((PlayletTabPendantComponent) aCListenerS62S0100000_25.l0).LJLIL(strLIZLLL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla28.PlayletTabPendantComponent$updatePendant$1$1$onAnimationEnd$1", "com_ss_android_ugc_pendant_base_playlet_tab_PlayletTabPendantComponent$updatePendant$1$1$onAnimationEnd$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        C1311810k8G c1311810k8G = ((C1312100k8j) aCListenerS62S0100000_25.l0).j;
        int i = c1311810k8G.e;
        if (i == 2) {
            c1311810k8G.b.LIZIZ().pause();
            c1311810k8G.e = 3;
        } else if (i == 3) {
            c1311810k8G.b.LIZIZ().resume();
            c1311810k8G.e = 2;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.uiwidget.com3.PlayerComponent$syncBind$1", "com_ss_android_ugc_aweme_compliance_business_guestmode_uiwidget_component_PlayerComponent$syncBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        if (Intrinsics.areEqual(((C1127160fKR) aCListenerS62S0100000_25.l0).a, "ShoppingInner")) {
            View.OnClickListener onClickListener = (View.OnClickListener) C1128390fMQ.LIZ(InterfaceViewOnClickListenerC1127150fKQ.class);
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } else {
            View.OnClickListener onClickListener2 = (View.OnClickListener) C1128930fNI.LIZ(InterfaceViewOnClickListenerC1127150fKQ.class);
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.blo.ShoppingInnerViceBlock$initView$1", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_block_ShoppingInnerViceBlock$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        WeakReference<Surface> weakReference;
        Surface surface;
        String simpleName;
        ((com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZLLL();
        if (((com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LJI()) {
            com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager.LJIIIIZZ((com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0, false, 3);
        } else {
            com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = (com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0;
            FloatWinMgr floatWinMgr = floatGuideVideoPlayerManager.LJIIJ;
            if (floatWinMgr != null && floatWinMgr.LJ() && !floatGuideVideoPlayerManager.LJI() && (weakReference = floatGuideVideoPlayerManager.LJIILL) != null && (surface = weakReference.get()) != null) {
                ISimPlayer iSimPlayer = floatGuideVideoPlayerManager.LJIIIIZZ;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(surface, true);
                }
                ISimPlayer iSimPlayer2 = floatGuideVideoPlayerManager.LJIIIIZZ;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.resume();
                }
            }
        }
        ((com.bytedance.android.ug.expore.widget.refactor.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZJ(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.re.FloatGuideVideoPlayerManager$playOrPauseAction$1", "com_bytedance_android_ug_expore_widget_refactor_FloatGuideVideoPlayerManager$playOrPauseAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        String simpleName;
        String str = (String) ((AuctionAdsActivity) aCListenerS62S0100000_25.l0).f.getValue();
        String str2 = (String) ((AuctionAdsActivity) aCListenerS62S0100000_25.l0).g.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", "auction_ads_for_desktop_app");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(str, str2, "none_guide", "passAll", "0", StringBuilderCache.release(sb), jSONObject);
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL((String) ((AuctionAdsActivity) aCListenerS62S0100000_25.l0).f.getValue(), (String) ((AuctionAdsActivity) aCListenerS62S0100000_25.l0).g.getValue(), new InterfaceC1110430etS() { // from class: X.0esG
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZ(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(failType, "failType");
                if (new C1110630etm().LJFF(sceneInfo.LIZLLL, sceneInfo.LIZJ)) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AuctionAdsActivity$initListener$2$1_onDesktopShowFailed");
                    transmitHandler.post(new Runnable() { // from class: X.0HJP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "小组件已添加至桌面");
                        }
                    });
                } else {
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "AuctionAdsActivity$initListener$2$1_onDesktopShowFailed");
                    transmitHandler2.post(new Runnable() { // from class: X.07q5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "添加失败请重新添加");
                        }
                    });
                }
            }
        });
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(false, desktopRequestData);
        AuctionAdsActivity auctionAdsActivity = (AuctionAdsActivity) aCListenerS62S0100000_25.l0;
        auctionAdsActivity.j = true;
        auctionAdsActivity.X3("install");
        ((AuctionAdsActivity) aCListenerS62S0100000_25.l0).onBackPressed();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.AuctionAdsActivity$initListener$2", "com_bytedance_android_ug_legacy_material_AuctionAdsActivity$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        WeakReference<Surface> weakReference;
        Surface surface;
        String simpleName;
        ((com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZLLL();
        if (((com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LJII()) {
            com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager.LJIIIZ((com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0, false, 3);
        } else {
            com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = (com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0;
            if (floatGuideVideoPlayerManager.LJI() && !floatGuideVideoPlayerManager.LJII() && (weakReference = floatGuideVideoPlayerManager.LJIILJJIL) != null && (surface = weakReference.get()) != null) {
                ISimPlayer iSimPlayer = floatGuideVideoPlayerManager.LJII;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(surface, true);
                }
                ISimPlayer iSimPlayer2 = floatGuideVideoPlayerManager.LJII;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.resume();
                }
            }
        }
        ((com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager) aCListenerS62S0100000_25.l0).LIZJ(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.w.gu.FloatGuideVideoPlayerManager$playOrPauseAction$1", "com_ss_android_ugc_aweme_closefriends_widget_guide_FloatGuideVideoPlayerManager$playOrPauseAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        NewShoppingInnerPushWidget newShoppingInnerPushWidget = (NewShoppingInnerPushWidget) aCListenerS62S0100000_25.l0;
        InnerPushContent innerPushContent = newShoppingInnerPushWidget.curInAppPushMessage;
        String simpleName = null;
        if (innerPushContent != null) {
            newShoppingInnerPushWidget.logInAppPushEvent("click");
            String schema = newShoppingInnerPushWidget.getSchema(innerPushContent);
            newShoppingInnerPushWidget.recordBtmInfo(schema);
            C2249061Cth.LIZLLL();
            boolean zLJIIJJI = C2249061Cth.LJFF.LJIIJJI(null, schema);
            String str = newShoppingInnerPushWidget.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RouterManager open result: ");
            sb.append(zLJIIJJI);
            sb.append(" with url: ");
            sb.append(schema);
            IMLog.i(str, StringBuilderCache.release(sb));
            if (!zLJIIJJI) {
                newShoppingInnerPushWidget.openByDeepLink(schema);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.NewShoppingInnerPushWidget$1", "com_ss_android_ugc_aweme_commerce_sdk_push_NewShoppingInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        ShoppingInnerPushWidget shoppingInnerPushWidget = (ShoppingInnerPushWidget) aCListenerS62S0100000_25.l0;
        InnerPushContent innerPushContent = shoppingInnerPushWidget.curInAppPushMessage;
        String simpleName = null;
        if (innerPushContent != null) {
            shoppingInnerPushWidget.logInAppPushEvent("click");
            shoppingInnerPushWidget.recordBtmInfo();
            String schema = shoppingInnerPushWidget.getSchema(innerPushContent);
            C2249061Cth.LIZLLL();
            boolean zLJIIJJI = C2249061Cth.LJFF.LJIIJJI(null, schema);
            String str = shoppingInnerPushWidget.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RouterManager open result: ");
            sb.append(zLJIIJJI);
            sb.append(" with url: ");
            sb.append(schema);
            IMLog.i(str, StringBuilderCache.release(sb));
            if (ABManager.getInstance().getBooleanValue(true, "eccs_im_push_fix_double_enter", 31744, false)) {
                IMLog.i(shoppingInnerPushWidget.TAG, "EcomCsPushFixDoubleEnterAB.isOpen");
            } else if (!zLJIIJJI) {
                shoppingInnerPushWidget.openByDeepLink(schema);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.ShoppingInnerPushWidget$1", "com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        C1225700htN c1225700htN = (C1225700htN) aCListenerS62S0100000_25.l0;
        c1225700htN.getClass();
        if (AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan()) {
            Context context = c1225700htN.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("//studio/create?enter_scan=1&enter_scan_from=visual_feed_top_bar&shoot_way=reality&enter_from=");
            sb.append(c1225700htN.g);
            sb.append("&enable_publish=false");
            SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
        } else {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1225700htN.getContext(), "//aweme/scan");
            smartRouteBuildRoute.withParam("finishAfterScan", false);
            smartRouteBuildRoute.withParam("enter_from", c1225700htN.g);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.TopSearchSuperellipseBarView$initAction$3", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_topsearch_TopSearchSuperellipseBarView$initAction$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String simpleName;
        aCListenerS62S0100000_25.getClass();
        String requestPage = ((VipEmojiTemplatePanel) aCListenerS62S0100000_25.l0).mRequestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage));
        if (!C1148560fsx.LIZ()) {
            mapMutableMapOf.put("anchor_id", C1148560fsx.LIZIZ());
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        LogCommon logCommon = LogCommon.ROOM;
        c20936016pX.LIZIZ(logCommon);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_sample_emoji_photo_upload", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            Context context = ((VipEmojiTemplatePanel) aCListenerS62S0100000_25.l0).getContext();
            if (context != null) {
                VipEmojiTemplatePanel vipEmojiTemplatePanel = (VipEmojiTemplatePanel) aCListenerS62S0100000_25.l0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new GetPictureMethodDialog(context, vipEmojiTemplatePanel.onGetPictureMethodListener));
                String requestPage2 = vipEmojiTemplatePanel.mRequestPage;
                Intrinsics.checkNotNullParameter(requestPage2, "requestPage");
                Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage2));
                if (!C1148560fsx.LIZ()) {
                    mapMutableMapOf2.put("anchor_id", C1148560fsx.LIZIZ());
                }
                C1148580fsz c1148580fsz2 = new C1148580fsz();
                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(mapMutableMapOf2);
                C20936016pX c20936016pX2 = new C20936016pX();
                c20936016pX2.LIZIZ(logCommon);
                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF2 != null) {
                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_livevip_sample_emoji_photo_upload_page_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS62S0100000_25.toString());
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vip.v.VipEmojiTemplatePanel$initView$4", "com_bytedance_android_live_vip_view_VipEmojiTemplatePanel$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$16(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String strRelease;
        String simpleName;
        if (((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getSelectTime() == 0) {
            LiveCDDateOuterDialog liveCDDateOuterDialog = (LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0;
            liveCDDateOuterDialog.setSelectTime(liveCDDateOuterDialog.initLiveNoticeTime);
        }
        C1109520erz liveDate = ((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getLiveDate();
        Long lValueOf = Long.valueOf(((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getSelectTime());
        String strRelease2 = "";
        if (lValueOf == null) {
            strRelease = "";
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(lValueOf.longValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(gregorianCalendar.get(2) + 1);
            sb.append((char) 26376);
            sb.append(gregorianCalendar.get(5));
            sb.append((char) 26085);
            strRelease = StringBuilderCache.release(sb);
        }
        liveDate.getClass();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        liveDate.LIZ = strRelease;
        C1109520erz liveDate2 = ((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getLiveDate();
        Long lValueOf2 = Long.valueOf(((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getSelectTime());
        if (lValueOf2 != null) {
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
            gregorianCalendar2.setTime(new Date(lValueOf2.longValue()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C01NK.LIZ(gregorianCalendar2.get(11)));
            sb2.append(':');
            sb2.append(C01NK.LIZ(gregorianCalendar2.get(12)));
            strRelease2 = StringBuilderCache.release(sb2);
        }
        liveDate2.getClass();
        Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
        liveDate2.LIZIZ = strRelease2;
        ((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getLiveDate().LIZJ = ((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getSelectTime();
        InterfaceC1109530es0 callback = ((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getCallback();
        if (callback != null) {
            callback.LIZIZ(((LiveCDDateOuterDialog) aCListenerS62S0100000_25.l0).getLiveDate());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS62S0100000_25.toString());
                sb3.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.datepickerouter.LiveCDDateOuterDialog$onCreate$2", "com_ss_android_ugc_aweme_livenoticesticker_widget_datepickerouter_LiveCDDateOuterDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) throws JSONException {
        String str;
        String eventType;
        String aid;
        Context context;
        String eventType2;
        String eventType3;
        String groupId;
        String string;
        String aid2;
        long seriesCurrentEpisode;
        String seriesId;
        GrantByStrategyConfig grantByStrategyConfig;
        String str2;
        String seriesId2;
        String eventType4;
        SeriesPlayDetailInfo seriesPlayDetailInfo;
        PlayletRecommendInfoPresenter playletRecommendInfoPresenter = (PlayletRecommendInfoPresenter) aCListenerS62S0100000_25.l0;
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) playletRecommendInfoPresenter.x.getValue();
        String simpleName = null;
        if (entertainmentButtonInfo != null) {
            str = entertainmentButtonInfo.schema;
        } else {
            str = null;
        }
        if (str != null) {
            VideoItemParams videoItemParamsLJJIZ = playletRecommendInfoPresenter.LJJIZ();
            String str3 = "";
            if (videoItemParamsLJJIZ == null || (eventType = videoItemParamsLJJIZ.getEventType()) == null) {
                eventType = "";
            }
            Aweme awemeLJJIJLIJ = playletRecommendInfoPresenter.LJJIJLIJ();
            Aweme awemeLJJIJLIJ2 = playletRecommendInfoPresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                aid = awemeLJJIJLIJ2.getAid();
            } else {
                aid = null;
            }
            String strLJIL = C1697090u9g.LJIL(awemeLJJIJLIJ, str, eventType, "innerplay_recommend", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_group_id", String.valueOf(aid))));
            if (strLJIL != null) {
                IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                QContext qContext = playletRecommendInfoPresenter.getQContext();
                if (qContext != null) {
                    context = qContext.context();
                } else {
                    context = null;
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLJIL).buildUpon();
                VideoItemParams videoItemParamsLJJIZ2 = playletRecommendInfoPresenter.LJJIZ();
                if (videoItemParamsLJJIZ2 != null) {
                    eventType2 = videoItemParamsLJJIZ2.getEventType();
                } else {
                    eventType2 = null;
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("from", eventType2);
                VideoItemParams videoItemParamsLJJIZ3 = playletRecommendInfoPresenter.LJJIZ();
                if (videoItemParamsLJJIZ3 != null) {
                    eventType3 = videoItemParamsLJJIZ3.getEventType();
                } else {
                    eventType3 = null;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("previous_page", eventType3);
                Aweme awemeLJJIJLIJ3 = playletRecommendInfoPresenter.LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null) {
                    groupId = awemeLJJIJLIJ3.getGroupId();
                } else {
                    groupId = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId).appendQueryParameter("hide_panel", ProfileManager.VERSION);
                Aweme awemeLJJIJLIJ4 = playletRecommendInfoPresenter.LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (seriesPlayDetailInfo = awemeLJJIJLIJ4.seriesPlayInfo) != null) {
                    string = Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex).toString();
                } else {
                    string = null;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("series_aweme_index", string);
                Aweme awemeLJJIJLIJ5 = playletRecommendInfoPresenter.LJJIJLIJ();
                if (awemeLJJIJLIJ5 != null) {
                    aid2 = awemeLJJIJLIJ5.getAid();
                } else {
                    aid2 = null;
                }
                builderAppendQueryParameter4.appendQueryParameter("aid", aid2);
                VideoItemParams videoItemParamsLJJIZ4 = playletRecommendInfoPresenter.LJJIZ();
                if (videoItemParamsLJJIZ4 != null && (eventType4 = videoItemParamsLJJIZ4.getEventType()) != null) {
                    str3 = eventType4;
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(str3, null, null, playletRecommendInfoPresenter.LJJIJLIJ(), null, Boolean.FALSE);
                if (mapLJII != null) {
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        builderAppendQueryParameter4.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
                Aweme awemeLJJIJLIJ6 = playletRecommendInfoPresenter.LJJIJLIJ();
                if (awemeLJJIJLIJ6 != null) {
                    seriesCurrentEpisode = awemeLJJIJLIJ6.getSeriesCurrentEpisode();
                } else {
                    seriesCurrentEpisode = 0;
                }
                builderAppendQueryParameter4.appendQueryParameter("from_order", String.valueOf((int) seriesCurrentEpisode));
                HashMap map = new HashMap();
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                    ViewModel viewModel = playletRecommendInfoPresenter.w;
                    Aweme awemeLJJIJLIJ7 = playletRecommendInfoPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ7 != null) {
                        seriesId2 = awemeLJJIJLIJ7.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    String strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ.LJFF(seriesId2, viewModel);
                    if (strLJFF != null) {
                        map.put("pre_current_episode", strLJFF);
                    }
                }
                Aweme awemeLJJIJLIJ8 = playletRecommendInfoPresenter.LJJIJLIJ();
                if (awemeLJJIJLIJ8 != null && (grantByStrategyConfig = awemeLJJIJLIJ8.grantByStrategyConfig) != null && (str2 = grantByStrategyConfig.grantStrategyType) != null) {
                    map.put("strategy_type", str2);
                }
                builderAppendQueryParameter4.appendQueryParameter("log_extra", FormatExtensionKtKt.toJSONString(map));
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null) {
                    ViewModel viewModel2 = playletRecommendInfoPresenter.w;
                    Aweme awemeLJJIJLIJ9 = playletRecommendInfoPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ9 != null) {
                        seriesId = awemeLJJIJLIJ9.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    String strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LIZ(seriesId, viewModel2);
                    if (strLIZ != null) {
                        builderAppendQueryParameter4.appendQueryParameter("recommend_info", strLIZ);
                    }
                }
                iPlayletActivityStartServiceActivity.LIZ(context, builderAppendQueryParameter4.build(), true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.rec2.PlayletRecommendInfoPresenter$initData$2", "com_ss_android_ugc_aweme_playlet_feed_recommend_PlayletRecommendInfoPresenter$initData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String str;
        String schoolId;
        String schoolName;
        C1153150g0M c1153150g0M;
        Function1<? super Boolean, Unit> function1;
        Function1<? super Boolean, Unit> function12;
        final FragmentActivity activity = ((C1425805bJ) aCListenerS62S0100000_25.l0).getActivity();
        if (activity != null) {
            C1425805bJ c1425805bJ = (C1425805bJ) aCListenerS62S0100000_25.l0;
            c1425805bJ.getClass();
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (!companion.isLocationServiceEnabled()) {
                Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                intent.setFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 101);
                C1153140g0L c1153140g0L = c1425805bJ.c;
                if (c1153140g0L != null && (function12 = c1153140g0L.a) != null) {
                    function12.invoke(Boolean.TRUE);
                }
            } else {
                final AFLambdaS323S0000000_25 onGranted = AFLambdaS323S0000000_25.get$arr$(417);
                final AFLambdaS323S0000000_25 onDenied = AFLambdaS323S0000000_25.get$arr$(418);
                Intrinsics.checkNotNullParameter(onGranted, "onGranted");
                Intrinsics.checkNotNullParameter(onDenied, "onDenied");
                SimpleLocationHelper instance = companion.getINSTANCE();
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-friends_school_info_location_permission");
                tokenCertWith.auth("iikc");
                instance.requestLocationPermissionWithCertification(activity, tokenCertWith, new C0L2B() { // from class: X.0Kwp
                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        onGranted.invoke();
                    }

                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        Activity activity2 = activity;
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity2);
                        duxAlertDialogBuilder.title(R.string.__res_0x7f11bbfe);
                        duxAlertDialogBuilder.message(R.string.__res_0x7f11bbfd);
                        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f11bbfb, AFLambdaS417S0000000_4.get$arr$(105));
                        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11bbfc, new ALambdaS947S0100000_10((Context) activity2, 6));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                        onDenied.invoke();
                    }
                });
                C1153140g0L c1153140g0L2 = c1425805bJ.c;
                if (c1153140g0L2 != null && (function1 = c1153140g0L2.a) != null) {
                    function1.invoke(Boolean.TRUE);
                }
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1153140g0L c1153140g0L3 = ((C1425805bJ) aCListenerS62S0100000_25.l0).c;
        String simpleName = null;
        if (c1153140g0L3 != null && (c1153150g0M = c1153140g0L3.f) != null) {
            str = c1153150g0M.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        FragmentActivity activity2 = ((C1425805bJ) aCListenerS62S0100000_25.l0).getActivity();
        if (activity2 != null) {
            schoolId = C1078390e3m.LIZ(activity2).getSchoolId();
        } else {
            schoolId = null;
        }
        eventMapBuilderNewBuilder.appendParam("school_detail_id", schoolId);
        FragmentActivity activity3 = ((C1425805bJ) aCListenerS62S0100000_25.l0).getActivity();
        if (activity3 != null) {
            schoolName = C1078390e3m.LIZ(activity3).getSchoolName();
        } else {
            schoolName = null;
        }
        eventMapBuilderNewBuilder.appendParam("school_detail_name", schoolName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("turn_on_location_authorization", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.location.LocationPermissionFragment", "com.ss.android.ugc.aweme.school.campus2023.location.LocationPermissionFragment$onViewCreated$3", "com_ss_android_ugc_aweme_school_campus2023_location_LocationPermissionFragment$onViewCreated$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.cam21.loc2.LocationPermissionFragment$onViewCreated$3", "com_ss_android_ugc_aweme_school_campus2023_location_LocationPermissionFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        String string;
        ConstraintLayout constraintLayout;
        NLEModel nLEModelInvoke;
        C1109660esD c1109660esD = (C1109660esD) aCListenerS62S0100000_25.l0;
        Function0<? extends NLEModel> function0 = c1109660esD.LIZJ;
        String simpleName = null;
        if (function0 != null && (nLEModelInvoke = function0.invoke()) != null) {
            string = nLEModelInvoke.toString();
        } else {
            string = null;
        }
        if (c1109660esD.LIZLLL != null && (constraintLayout = c1109660esD.LJ) != null && string != null) {
            Intrinsics.checkNotNull(constraintLayout);
            constraintLayout.setVisibility(0);
            TextView textView = c1109660esD.LJIIIIZZ;
            if (textView != null) {
                textView.setVisibility(0);
            }
            Button button = c1109660esD.LJIIIZ;
            if (button != null) {
                button.setVisibility(0);
            }
            NLETimeLine nLETimeLine = c1109660esD.LIZLLL;
            Intrinsics.checkNotNull(nLETimeLine);
            nLETimeLine.getTrackApi().reset();
            JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("Track");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                int i = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    int length = next.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (Character.isDigit(next.charAt(i2))) {
                                i2++;
                            }
                        } else {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optBoolean("MainTrack")) {
                                TrackBean trackBean = new TrackBean(jSONObjectOptJSONObject2);
                                trackBean.LIZIZ = i;
                                NLETimeLine nLETimeLine2 = c1109660esD.LIZLLL;
                                Intrinsics.checkNotNull(nLETimeLine2);
                                nLETimeLine2.getTrackApi().LIZ(trackBean);
                                i++;
                            }
                        }
                    }
                }
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    Intrinsics.checkNotNull(next2);
                    int length2 = next2.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 < length2) {
                            if (Character.isDigit(next2.charAt(i3))) {
                                i3++;
                            }
                        } else {
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(next2);
                            if (jSONObjectOptJSONObject3 != null && !jSONObjectOptJSONObject3.optBoolean("MainTrack")) {
                                TrackBean trackBean2 = new TrackBean(jSONObjectOptJSONObject3);
                                trackBean2.LIZIZ = i;
                                NLETimeLine nLETimeLine3 = c1109660esD.LIZLLL;
                                Intrinsics.checkNotNull(nLETimeLine3);
                                nLETimeLine3.getTrackApi().LIZ(trackBean2);
                                i++;
                            }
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
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.NLEDebugToolHelper$setup$2$1$4", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_NLEDebugToolHelper$setup$2$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        DoubleColorBallAnimationView doubleColorBallAnimationView = ((TemplateDetailFragment) aCListenerS62S0100000_25.l0).y;
        String simpleName = null;
        if (doubleColorBallAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLoadingView");
            doubleColorBallAnimationView = null;
        }
        if (doubleColorBallAnimationView.getVisibility() != 0) {
            TemplateDetailFragment templateDetailFragment = (TemplateDetailFragment) aCListenerS62S0100000_25.l0;
            if (templateDetailFragment.C) {
                ISimPlayer iSimPlayer = templateDetailFragment.u;
                if (iSimPlayer != null) {
                    iSimPlayer.pause();
                }
                ImageView imageView = ((TemplateDetailFragment) aCListenerS62S0100000_25.l0).j;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playPause");
                    imageView = null;
                }
                imageView.setVisibility(0);
                imageView.setScaleX(2.5f);
                imageView.setScaleY(2.5f);
                imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                imageView.setSelected(false);
                ViewGroup viewGroup = ((TemplateDetailFragment) aCListenerS62S0100000_25.l0).g;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                    viewGroup = null;
                }
                viewGroup.setContentDescription(((TemplateDetailFragment) aCListenerS62S0100000_25.l0).getString(R.string.__res_0x7f118ace));
            } else {
                ISimPlayer iSimPlayer2 = templateDetailFragment.u;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.resume();
                }
                final ImageView imageView2 = ((TemplateDetailFragment) aCListenerS62S0100000_25.l0).j;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playPause");
                    imageView2 = null;
                }
                imageView2.setVisibility(0);
                imageView2.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0Uam
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView2.setVisibility(8);
                    }
                }).start();
                ViewGroup viewGroup2 = ((TemplateDetailFragment) aCListenerS62S0100000_25.l0).g;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                    viewGroup2 = null;
                }
                viewGroup2.setContentDescription(((TemplateDetailFragment) aCListenerS62S0100000_25.l0).getString(R.string.__res_0x7f118acd));
            }
            ((TemplateDetailFragment) aCListenerS62S0100000_25.l0).C = !r1.C;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.v.TemplateDetailFragment$setClickListener$1", "com_ss_android_ugc_aweme_template_view_TemplateDetailFragment$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        boolean z;
        final TemplateInfoTestActivity templateInfoTestActivity = (TemplateInfoTestActivity) aCListenerS62S0100000_25.l0;
        String string = StringsKt__StringsKt.trim((CharSequence) ((EditText) templateInfoTestActivity._$_findCachedViewById(R.id.hyl)).getText().toString()).toString();
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setPrettyPrinting();
            Gson gsonCreate = gsonBuilder.create();
            NewMvItem newMvItem = templateInfoTestActivity.e;
            if (newMvItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newMvItem");
                newMvItem = null;
            }
            final String json = GsonProtectorUtils.toJson(gsonCreate, newMvItem);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模板-");
            NewMvItem newMvItem2 = templateInfoTestActivity.e;
            if (newMvItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newMvItem");
                newMvItem2 = null;
            }
            sb.append(newMvItem2.getId());
            sb.append('-');
            NewMvItem newMvItem3 = templateInfoTestActivity.e;
            if (newMvItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newMvItem");
                newMvItem3 = null;
            }
            sb.append(newMvItem3.getTemplateName());
            final String strRelease = StringBuilderCache.release(sb);
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0IEp
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<File> it) throws IOException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb2 = StringBuilderCache.get();
                    Context applicationContext = templateInfoTestActivity.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext);
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getPath());
                    sb2.append('/');
                    sb2.append(strRelease);
                    sb2.append(".txt");
                    File file = new File(StringBuilderCache.release(sb2));
                    file.createNewFile();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));
                    bufferedWriter.write(json);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    it.onSuccess(file);
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            singleCreate.flatMap(new AFunctionS458S0100000_25(new ALambdaS909S0100000_25(templateInfoTestActivity, 219), 17)).flatMap(new AFunctionS458S0100000_25(new ALambdaS42S2100000_25(templateInfoTestActivity, string, strRelease, 1), 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25(templateInfoTestActivity, 125), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(573), 124));
            ((Keva) templateInfoTestActivity.b.getValue()).storeString("email", string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.ut.TemplateInfoTestActivity$initView$1", "com_ss_android_ugc_aweme_tools_cutsamemv_utils_TemplateInfoTestActivity$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        boolean z;
        final SmartVideoTestActivity smartVideoTestActivity = (SmartVideoTestActivity) aCListenerS62S0100000_25.l0;
        String string = StringsKt__StringsKt.trim((CharSequence) ((EditText) smartVideoTestActivity._$_findCachedViewById(R.id.hyl)).getText().toString()).toString();
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setPrettyPrinting();
            Gson gsonCreate = gsonBuilder.create();
            EpTemplateWrapper epTemplateWrapper = smartVideoTestActivity.e;
            if (epTemplateWrapper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                epTemplateWrapper = null;
            }
            final String json = GsonProtectorUtils.toJson(gsonCreate, epTemplateWrapper);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("一键成片-");
            EpTemplateWrapper epTemplateWrapper2 = smartVideoTestActivity.e;
            if (epTemplateWrapper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                epTemplateWrapper2 = null;
            }
            sb.append(epTemplateWrapper2.getId());
            sb.append('-');
            EpTemplateWrapper epTemplateWrapper3 = smartVideoTestActivity.e;
            if (epTemplateWrapper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                epTemplateWrapper3 = null;
            }
            sb.append(epTemplateWrapper3.getTitle());
            final String strRelease = StringBuilderCache.release(sb);
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0IEo
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<File> it) throws IOException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb2 = StringBuilderCache.get();
                    Context applicationContext = smartVideoTestActivity.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext);
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getPath());
                    sb2.append('/');
                    sb2.append(strRelease);
                    sb2.append(".txt");
                    File file = new File(StringBuilderCache.release(sb2));
                    file.createNewFile();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));
                    bufferedWriter.write(json);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    it.onSuccess(file);
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            singleCreate.flatMap(new AFunctionS458S0100000_25(new ALambdaS909S0100000_25(smartVideoTestActivity, 268), 20)).flatMap(new AFunctionS458S0100000_25(new ALambdaS42S2100000_25(smartVideoTestActivity, string, strRelease, 2), 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25(smartVideoTestActivity, 141), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(621), 140));
            ((Keva) smartVideoTestActivity.b.getValue()).storeString("email", string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.cut1.sce.SmartVideoTestActivity$initView$1", "com_ss_android_ugc_gamora_editor_cutsame_scene_SmartVideoTestActivity$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS62S0100000_25 aCListenerS62S0100000_25, View view) {
        IMFPageAbility iMFPageAbility;
        IGrowthShoppingService iGrowthShoppingServiceLJIL;
        String simpleName;
        aCListenerS62S0100000_25.getClass();
        C1234050i6q.LIZ.getClass();
        if (C1234050i6q.LJ()) {
            if (C1234050i6q.LJFF()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                FeedNetworkStateManager.LIZ.getClass();
                eventMapBuilderNewBuilder.appendParam("no_network_type", FeedNetworkStateManager.LIZLLL());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_network_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager", "com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager$obtainClickListener$1", "com_ss_android_ugc_aweme_nonetopt_FeedNetworkStateManager$obtainClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Intent intent = new Intent("android.settings.SETTINGS");
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent);
            } else {
                ((View.OnClickListener) aCListenerS62S0100000_25.l0).onClick(view);
            }
        } else if (C1234050i6q.LIZLLL()) {
            if (C1234050i6q.LIZJ()) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_follow");
                FeedNetworkStateManager.LIZ.getClass();
                eventMapBuilderNewBuilder2.appendParam("no_network_type", FeedNetworkStateManager.LIZLLL());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_network_setting", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager", "com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager$obtainClickListener$1", "com_ss_android_ugc_aweme_nonetopt_FeedNetworkStateManager$obtainClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                Intent intent2 = new Intent("android.settings.SETTINGS");
                intent2.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext2, intent2);
            } else {
                ((View.OnClickListener) aCListenerS62S0100000_25.l0).onClick(view);
            }
        } else {
            ComponentCallbacks2 topActivity = ActivityStack.getTopActivity();
            if (topActivity != null && (topActivity instanceof IMainActivity) && (((IMainActivity) topActivity).getCurFragment() instanceof InterfaceC2209291BSa) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.W70() && (iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL()) != null) {
                iGrowthShoppingServiceLJIL.LJIILIIL();
            }
            ((View.OnClickListener) aCListenerS62S0100000_25.l0).onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0100000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.non2.FeedNetworkStateManager$obtainClickListener$1", "com_ss_android_ugc_aweme_nonetopt_FeedNetworkStateManager$obtainClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
