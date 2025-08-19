package Y;

import X.AbstractC1805820wz3;
import X.C0J4F;
import X.C0J4H;
import X.C0J4X;
import X.C0J50;
import X.C0J9U;
import X.C0JBW;
import X.C0JP0;
import X.C0JP3;
import X.C0JVG;
import X.C0XNL;
import X.C1804890wxY;
import X.C473260IaP;
import X.C482310Ip0;
import X.C484090Irs;
import X.C488130IyO;
import X.C488160IyR;
import X.C488200IyV;
import X.C488240IyZ;
import X.C489340J0v;
import X.C490180J4b;
import X.C491240J8d;
import X.C491370J8q;
import X.C491410J8u;
import X.C491800JAh;
import X.C491840JAl;
import X.C492590JDi;
import X.C494630JLe;
import X.C494770JLs;
import X.C496360JRv;
import X.InterfaceC2162208Sj;
import X.InterfaceC2162308Sk;
import X.InterfaceC487020Iwb;
import X.InterfaceC492940JEr;
import X.InterfaceC494840JLz;
import X.RunnableC482470IpG;
import X.RunnableC490220J4f;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog2;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.ServiceCallback;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.activity.OpenSchemaRelayActivity;
import com.minigame.merge.miniapp.exit.popup.RecommendGameDialog;
import com.minigame.merge.miniapp.favorite.CollectionDialog;
import com.minigame.merge.miniapp.favorite.CollectionToast;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.feedback.entrance.FAQActivity;
import com.minigame.merge.miniapp.follow.MicroGameFollowDialog;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.more.v1.ui.MGListDialog;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.minigame.merge.miniapp.share.ShareScreenshotDialog;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgRequestDialog;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.minigame.merge.miniapp.subscribe.SubscriptionSettingsActivity;
import com.minigame.merge.miniapp.subscribe.util.SubscribeMsgShowRecordUtil;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.more.AbsDialog;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ACListenerS48S0100000_11 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$36(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ((FAQActivity) aCListenerS48S0100000_11.l0).onBackPressed();
    }

    public static final void onClick$37(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ((FAQActivity) aCListenerS48S0100000_11.l0).finish();
    }

    public ACListenerS48S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$29(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        InterfaceC492940JEr interfaceC492940JEr = (InterfaceC492940JEr) aCListenerS48S0100000_11.l0;
        if (interfaceC492940JEr != null) {
            interfaceC492940JEr.btnClick();
        }
    }

    public static final void onClick$0(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$0(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$1(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$1(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$10(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$9(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$11(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$10(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$12(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$11(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$13(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$12(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$14(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$13(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$15(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$14(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$16(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$15(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$17(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$16(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$18(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$17(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$19(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$18(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$2(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$2(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$20(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$19(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$21(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$20(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$22(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$21(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$23(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$22(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$24(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$23(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$25(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$24(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$26(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$25(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$27(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$26(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$28(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$27(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$3(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$3(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$30(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$28(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$31(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$29(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$32(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$30(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$33(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$31(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$34(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$32(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$35(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$33(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$38(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$34(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$4(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$4(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$5(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$5(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$6(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$6(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$7(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$7(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$8(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS48S0100000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0100000_11.class.getName());
            LIZ$8(aCListenerS48S0100000_11, view);
        }
    }

    public static final void onClick$9(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        OpenSchemaRelayActivity openSchemaRelayActivity = (OpenSchemaRelayActivity) aCListenerS48S0100000_11.l0;
        openSchemaRelayActivity.getClass();
        AppBrandLogger.i("OpenSchemaRelayActivity", "finish RelayActivity by user click mFromAppId:");
        if (!openSchemaRelayActivity.isFinishing()) {
            openSchemaRelayActivity.finish();
        }
    }

    public static void LIZ$22(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        C482310Ip0.LJJIIZ(((AbsMoreMenuDialog) aCListenerS48S0100000_11.l0).getMAppContext(), "mp_more_selected_btn_click", MenuItemEventType.CANCEL.getTypeName(), ((AbsMoreMenuDialog) aCListenerS48S0100000_11.l0).getMShowAllBtn());
        ((AbsMoreMenuDialog) aCListenerS48S0100000_11.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.AbsMoreMenuDialog$generateCancelTextView$1", "com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog$generateCancelTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((MoreMenuV2Dialog) aCListenerS48S0100000_11.l0).dismiss();
        C482310Ip0.LJJIIZ(((MoreMenuV2Dialog) aCListenerS48S0100000_11.l0).getMAppContext(), "mp_more_selected_btn_show", MenuItemEventType.CANCEL.getTypeName(), ((MoreMenuV2Dialog) aCListenerS48S0100000_11.l0).getMShowAllBtn());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.MoreMenuV2Dialog$getBottomView$1", "com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(final ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((ChooseMediaMenuDialog) aCListenerS48S0100000_11.l0).requestSystemPermission("android.permission.CAMERA", new C0JVG() { // from class: X.0JVE
            @Override // X.C0JVG
            public final void onGranted() {
                BdpMediaService bdpMediaService = (BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class);
                ChooseMediaMenuDialog chooseMediaMenuDialog = (ChooseMediaMenuDialog) this.LIZ.l0;
                bdpMediaService.openImageCapture(chooseMediaMenuDialog.mActivity, chooseMediaMenuDialog.mCallback);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.v.ChooseMediaMenuDialog$2", "com_bytedance_bdp_appbase_media_chooser_view_ChooseMediaMenuDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(final ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((ChooseMediaMenuDialog) aCListenerS48S0100000_11.l0).requestSystemPermission("android.permission.CAMERA", new C0JVG() { // from class: X.0JVD
            @Override // X.C0JVG
            public final void onGranted() {
                BdpMediaService bdpMediaService = (BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class);
                ChooseMediaMenuDialog chooseMediaMenuDialog = (ChooseMediaMenuDialog) this.LIZ.l0;
                bdpMediaService.openVideoCapture(chooseMediaMenuDialog.mActivity, chooseMediaMenuDialog.mMaxDuration, chooseMediaMenuDialog.mCallback);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.v.ChooseMediaMenuDialog$3", "com_bytedance_bdp_appbase_media_chooser_view_ChooseMediaMenuDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((MicroApkConfirmDialog) aCListenerS48S0100000_11.l0).dismiss();
        C1804890wxY.LJII(((MicroApkConfirmDialog) aCListenerS48S0100000_11.l0).getAppContext(), "cancel");
        ((MicroApkConfirmDialog) aCListenerS48S0100000_11.l0).getListener().cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.di.MicroApkConfirmDialog$onCreate$1", "com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((MicroApkConfirmDialog) aCListenerS48S0100000_11.l0).dismiss();
        C1804890wxY.LJII(((MicroApkConfirmDialog) aCListenerS48S0100000_11.l0).getAppContext(), "success");
        ((MicroApkConfirmDialog) aCListenerS48S0100000_11.l0).getListener().confirm();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.di.MicroApkConfirmDialog$onCreate$2", "com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).dismiss();
        C1804890wxY.LJII(((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).getAppContext(), "cancel");
        ((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).getListener().cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.di.MicroApkConfirmDialog2$onCreate$1", "com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmDialog2$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        String simpleName;
        aCListenerS48S0100000_11.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click button, id=");
        sb.append(((LiveInteractButton) aCListenerS48S0100000_11.l0).LIZLLL);
        BdpLogger.i("LiveInteractButton", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("buttonId", String.valueOf(((LiveInteractButton) aCListenerS48S0100000_11.l0).LIZLLL));
        ((JsRuntimeService) ((LiveInteractButton) aCListenerS48S0100000_11.l0).LIZ.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onClickInteractiveButton", jSONObject).start();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.but.LiveInteractButton$buttonView$1$1", "com_bytedance_bdp_app_interactgame_biz_ui_button_LiveInteractButton$buttonView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ((C491800JAh) aCListenerS48S0100000_11.l0).LIZIZ(false);
        String simpleName = null;
        Event.Builder builder = Event.builder("mp_collect_guide_click", ((C491800JAh) aCListenerS48S0100000_11.l0).LIZ, null, null);
        builder.kv("duration", Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT));
        builder.flush();
        ((C491800JAh) aCListenerS48S0100000_11.l0).LIZLLL.onClickAddButton();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fav3.FavoriteGuideBarView$1", "com_bytedance_bdp_app_miniapp_se_favorite_FavoriteGuideBarView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((CollectionDialog) aCListenerS48S0100000_11.l0).dismissAllowingStateLoss();
        ((CollectionDialog) aCListenerS48S0100000_11.l0).getClickEvent().onClickClose();
        C482310Ip0.LJJIIZI(((CollectionDialog) aCListenerS48S0100000_11.l0).getBdpContext(), ((CollectionDialog) aCListenerS48S0100000_11.l0).getSTART_TYPE_COLLECT_TYPE(), "leave");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.CollectionDialog$onViewCreated$3", "com_minigame_merge_miniapp_favorite_CollectionDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((CollectionDialog) aCListenerS48S0100000_11.l0).dismissAllowingStateLoss();
        ((CollectionDialog) aCListenerS48S0100000_11.l0).getClickEvent().onClickExit();
        C482310Ip0.LJJIIZI(((CollectionDialog) aCListenerS48S0100000_11.l0).getBdpContext(), ((CollectionDialog) aCListenerS48S0100000_11.l0).getSTART_TYPE_COLLECT_TYPE(), "cancel");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.CollectionDialog$onViewCreated$4", "com_minigame_merge_miniapp_favorite_CollectionDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((CollectionDialog) aCListenerS48S0100000_11.l0).dismissAllowingStateLoss();
        ((CollectionDialog) aCListenerS48S0100000_11.l0).getClickEvent().onClickIKnow();
        C482310Ip0.LJJIIZI(((CollectionDialog) aCListenerS48S0100000_11.l0).getBdpContext(), ((CollectionDialog) aCListenerS48S0100000_11.l0).getSTART_TYPE_COLLECT_TYPE(), "iknow");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.CollectionDialog$onViewCreated$5", "com_minigame_merge_miniapp_favorite_CollectionDialog$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName = null;
        ((FavoriteUtils) ((CollectionToast) aCListenerS48S0100000_11.l0).bdpContext.getService(FavoriteUtils.class)).clickRemoveMiniAppFromFavoriteList(((CollectionToast) aCListenerS48S0100000_11.l0).bdpContext.getCurrentActivity(), ((CollectionToast) aCListenerS48S0100000_11.l0).getAppId(), false).start(null);
        ((CollectionToast) aCListenerS48S0100000_11.l0).isShowing = false;
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("isFavorited", Boolean.FALSE);
        ServiceCallback handler = ((CollectionToast) aCListenerS48S0100000_11.l0).getHandler();
        if (handler != null) {
            handler.callBack(sandboxJsonObject);
        }
        ((CollectionToast) aCListenerS48S0100000_11.l0).dismiss();
        CollectionToast collectionToast = (CollectionToast) aCListenerS48S0100000_11.l0;
        C482310Ip0.LJJIIZI(collectionToast.bdpContext, collectionToast.getSTART_TYPE_COLLECT_TOAST(), "cancel");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.CollectionToast$onViewCreated$1", "com_minigame_merge_miniapp_favorite_CollectionToast$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ((C491840JAl) aCListenerS48S0100000_11.l0).LIZIZ(false);
        String simpleName = null;
        C473260IaP c473260IaP = new C473260IaP("mp_collect_guide_click", ((C491840JAl) aCListenerS48S0100000_11.l0).LIZ, null, null);
        c473260IaP.LIZ.kv("duration", Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT));
        c473260IaP.LIZ();
        ((C491840JAl) aCListenerS48S0100000_11.l0).LIZLLL.onClickAddButton();
        C482310Ip0.LJJIIZI(((C491840JAl) aCListenerS48S0100000_11.l0).LIZ, "collect_bar", "collect");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.FavoriteGuideBarView$1", "com_minigame_merge_miniapp_favorite_FavoriteGuideBarView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName = null;
        if (((MicroGameFollowDialog) aCListenerS48S0100000_11.l0).isShowing()) {
            ((MicroGameFollowDialog) aCListenerS48S0100000_11.l0).dismiss();
            InterfaceC2162308Sk interfaceC2162308Sk = ((MicroGameFollowDialog) aCListenerS48S0100000_11.l0).mOnClickListener;
            if (interfaceC2162308Sk != null) {
                C488200IyV c488200IyV = (C488200IyV) interfaceC2162308Sk;
                c488200IyV.LIZJ.LIZ(1, "user close dialog");
                C488240IyZ c488240IyZ = c488200IyV.LIZJ;
                BdpAppContext bdpAppContext = c488200IyV.LIZ;
                c488240IyZ.getClass();
                new C473260IaP("mp_follow_cancel", bdpAppContext, null, null).LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fo.MicroGameFollowDialog$1", "com_minigame_merge_miniapp_follow_MicroGameFollowDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ((PlayableMiniGameService) ((MiniGameView) aCListenerS48S0100000_11.l0).getAppContext().getService(PlayableMiniGameService.class)).reportCommerceActionEvent("game_ad", "otherclick", "return");
        ((MiniAppStatusService) ((MiniGameView) aCListenerS48S0100000_11.l0).getAppContext().getService(MiniAppStatusService.class)).setStopReason("click_close_btn");
        C484090Irs.LIZ = "btn";
        C484090Irs.LIZIZ = false;
        ((LaunchScheduler) ((MiniGameView) aCListenerS48S0100000_11.l0).getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.CAPSULE_BTN, "");
        String simpleName = null;
        MiniGameEventBridge.INSTANCE.dispatchEvent(((MiniGameView) aCListenerS48S0100000_11.l0).getAppContext().getAppInfo().getAppId(), "on_exit_playable_game", null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.MiniGameView$initPlayableCountDownView$1$1", "com_minigame_merge_miniapp_game_directplay_MiniGameView$initPlayableCountDownView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        if (!((MGUtil) ((MGListDialog) aCListenerS48S0100000_11.l0).mContext.getService(MGUtil.class)).disableClick()) {
            ((MoreGameManager) ((MGListDialog) aCListenerS48S0100000_11.l0).mContext.getService(MoreGameManager.class)).getDialogHelper().LIZIZ(((MGListDialog) aCListenerS48S0100000_11.l0).getActivity(), ((MGListDialog) aCListenerS48S0100000_11.l0).mCallback);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v1.ui.MGListDialog$2", "com_minigame_merge_miniapp_game_more_v1_ui_MGListDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        ShareScreenshotDialog shareScreenshotDialog = (ShareScreenshotDialog) aCListenerS48S0100000_11.l0;
        BdpAppContext bdpAppContext = shareScreenshotDialog.appContext;
        String str = shareScreenshotDialog.shareId;
        int i = C482310Ip0.LIZIZ;
        String simpleName = null;
        C0J9U.LJFF(new RunnableC482470IpG(bdpAppContext, "screenshot", null, str), ThreadPools.backGround(), true);
        ShareScreenshotDialog shareScreenshotDialog2 = (ShareScreenshotDialog) aCListenerS48S0100000_11.l0;
        shareScreenshotDialog2.shareClickListener.invoke(shareScreenshotDialog2.shareId);
        ((ShareScreenshotDialog) aCListenerS48S0100000_11.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sha.ShareScreenshotDialog$initView$1", "com_minigame_merge_miniapp_share_ShareScreenshotDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        SubscribeMsgRequestDialog subscribeMsgRequestDialog = (SubscribeMsgRequestDialog) aCListenerS48S0100000_11.l0;
        InterfaceC494840JLz interfaceC494840JLz = subscribeMsgRequestDialog.callback;
        Map<String, Boolean> map = subscribeMsgRequestDialog.resultMap;
        final boolean z = subscribeMsgRequestDialog.neverAsk;
        C494770JLs c494770JLs = (C494770JLs) interfaceC494840JLz;
        final BdpAppContext bdpAppContext = c494770JLs.LJ.LIZ;
        final String str = c494770JLs.LIZ;
        final String strLIZIZ = C494630JLe.LIZIZ(c494770JLs.LIZIZ);
        c494770JLs.LJ.getClass();
        final String strLIZ = C494630JLe.LIZ(map);
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0JLn
            public CallbackRunnable _d_p;
            public final /* synthetic */ String f = "close";

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_notify_auth_click", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("auth_type", str);
                c473260IaPLIZ.LIZ.kv("default_check_content", strLIZIZ);
                c473260IaPLIZ.LIZ.kv("final_check_content", strLIZ);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                c473260IaPLIZ.LIZ.kv("is_keep_choice", str2);
                c473260IaPLIZ.LIZ.kv("click_position", this.f);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
        c494770JLs.LJ.LIZIZ.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.USER_CANCEL));
        ((SubscribeMsgRequestDialog) aCListenerS48S0100000_11.l0).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.SubscribeMsgRequestDialog$onViewCreated$1", "com_minigame_merge_miniapp_subscribe_SubscribeMsgRequestDialog$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName = null;
        if (((com.bytedance.bdp.app.miniapp.se.follow.MicroGameFollowDialog) aCListenerS48S0100000_11.l0).isShowing()) {
            ((com.bytedance.bdp.app.miniapp.se.follow.MicroGameFollowDialog) aCListenerS48S0100000_11.l0).dismiss();
            InterfaceC2162208Sj interfaceC2162208Sj = ((com.bytedance.bdp.app.miniapp.se.follow.MicroGameFollowDialog) aCListenerS48S0100000_11.l0).mOnClickListener;
            if (interfaceC2162208Sj != null) {
                C488160IyR c488160IyR = (C488160IyR) interfaceC2162208Sj;
                c488160IyR.LIZJ.LIZ(1, "user close dialog");
                C488130IyO c488130IyO = c488160IyR.LIZJ;
                BdpAppContext bdpAppContext = c488160IyR.LIZ;
                c488130IyO.getClass();
                Event.builder("mp_follow_cancel", bdpAppContext, null, null).flush();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fo.MicroGameFollowDialog$1", "com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$23(Y.ACListenerS48S0100000_11 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog r0 = (com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getMAppContext()
            android.app.Activity r3 = r0.getCurrentActivity()
            r4 = 0
            if (r3 == 0) goto L3b
            java.lang.Object r1 = r5.l0
            com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog r1 = (com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog) r1
            r1.dismiss()
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.minigame.merge.miniapp.about.AboutActivity> r0 = com.minigame.merge.miniapp.about.AboutActivity.class
            r2.<init>(r3, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r1.getMAppContext()
            java.lang.String r1 = r0.getUniqueId()
            java.lang.String r0 = "key_unique_id"
            r2.putExtra(r0, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r2)
            int r1 = X.C496360JRv.LJIIIZ()
            r0 = 2130772522(0x7f01022a, float:1.7148165E38)
            r3.overridePendingTransition(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L48
        L3b:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r0 = "current activity is null，jump failed"
            r2[r1] = r0
            java.lang.String r0 = "MoreMenuV2Dialog"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
        L48:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L94
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto La0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L94
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto La0
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L94
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L94
            r2.<init>()     // Catch: java.lang.Exception -> L94
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L94
            r2.append(r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L94
            r2.append(r0)     // Catch: java.lang.Exception -> L94
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L94
            if (r6 == 0) goto L81
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L94
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L94
        L81:
            r2.append(r4)     // Catch: java.lang.Exception -> L94
            r2.append(r1)     // Catch: java.lang.Exception -> L94
            r2.append(r3)     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L94
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L94
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L94
            return
        L94:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.tit2.mor.MoreMenuV2Dialog$fillGameAccountView$clickToAbout$1"
            java.lang.String r2 = "com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog$fillGameAccountView$clickToAbout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0100000_11.LIZ$23(Y.ACListenerS48S0100000_11, android.view.View):void");
    }

    public static void LIZ$25(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        AbsDialog menuDialog = ((MenuDialogService) ((C491370J8q) aCListenerS48S0100000_11.l0).a.getService(MenuDialogService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.dismissDirectly();
        }
        AbstractC1805820wz3.LJIJJ = "quick_share_more";
        IApiRuntime apiRuntime = ((CpApiService) ((C491370J8q) aCListenerS48S0100000_11.l0).a.getService(CpApiService.class)).getApiRuntime();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((C491370J8q) aCListenerS48S0100000_11.l0).a.getService(JsRuntimeService.class);
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        String simpleName = null;
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("position", "quick_share_more");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.v.ContactListAdapter$MoreContactViewHolder$1", "com_minigame_merge_miniapp_titlemenu_view_ContactListAdapter$MoreContactViewHolder$1__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
        }
        onShareAppMessageApiInvokeParamBuilderCreate.extra(jSONObject);
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onShareAppMessageApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …               }).build()");
        jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onShareAppMessage", bdpCpApiInvokeParamBuild).build());
        C482310Ip0.LJJIIZ(((C491370J8q) aCListenerS48S0100000_11.l0).a, "mp_more_selected_btn_click", MenuItemEventType.QUICK_SHARE_MORE.getTypeName(), menuDialog.getShowAllBtn());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tit2.v.ContactListAdapter$MoreContactViewHolder$1", "com_minigame_merge_miniapp_titlemenu_view_ContactListAdapter$MoreContactViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        ((C0J50) aCListenerS48S0100000_11.l0).getClass();
        BdpLogger.i("MiniAppContainerView", "updateCloseWhenClickOutside !!!");
        BdpAppContext bdpAppContext = ((C0J50) aCListenerS48S0100000_11.l0).v;
        if (bdpAppContext != null) {
            ((ExitReasonService) bdpAppContext.getService(ExitReasonService.class)).setExitReason(ExitReason.X_SCREEN_TOUCH_OUTSIDE_AREA, "");
        }
        ((C0J50) aCListenerS48S0100000_11.l0).LJIIJ(101);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.MiniAppContainerView$10", "com_minigame_merge_miniapp_view_MiniAppContainerView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        if (!((C489340J0v) aCListenerS48S0100000_11.l0).g.getCloseOnTouchOutside()) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS48S0100000_11.toString());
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.men.it.InteractMenuPage$1", "com_bytedance_bdp_app_interactgame_biz_ui_container_menu_item_InteractMenuPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        ((C489340J0v) aCListenerS48S0100000_11.l0).f.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("An operation is not implemented: ");
        sb2.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb2));
    }

    public static void LIZ$30(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        MoreGameManager moreGameManager = (MoreGameManager) ((C0JP0) aCListenerS48S0100000_11.l0).LJFF.getService(MoreGameManager.class);
        C0JP0 c0jp0 = (C0JP0) aCListenerS48S0100000_11.l0;
        moreGameManager.onV2EntranceTrigger("banner", new C492590JDi(c0jp0.LJI, c0jp0.LJII));
        C0JP0 c0jp02 = (C0JP0) aCListenerS48S0100000_11.l0;
        C0JP3 c0jp3 = c0jp02.LJ;
        if (c0jp3 != null) {
            c0jp3.onClick(c0jp02.LIZIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.MGBoxAPI4OriginUtil$2$2", "com_minigame_merge_miniapp_game_more_v2_MGBoxAPI4OriginUtil$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        RunnableC490220J4f runnableC490220J4f = ((C0J4X) aCListenerS48S0100000_11.l0).LJI;
        if (runnableC490220J4f != null) {
            BdpPool.cancelRunnable(runnableC490220J4f);
        }
        if (((MGDataManager) ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getService(MGDataManager.class)).removeGuide()) {
            ((MoreGameManager) ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getService(MoreGameManager.class)).refreshBoxGuide(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.ui.MGGuideViewHolder$2", "com_minigame_merge_miniapp_game_more_v2_ui_MGGuideViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String str;
        String simpleName;
        ((MoreGameManager) ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getService(MoreGameManager.class)).onV2EntranceTrigger("tips", new C492590JDi(((MoreGameManager) ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getService(MoreGameManager.class)).getCallbackApiRuntime(), ((CpApiService) ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getService(CpApiService.class)).getApiRuntime()));
        C0J4H setting = ((MGDataManager) ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getService(MGDataManager.class)).getSetting();
        if ("schema".equals(setting.LJIIIIZZ)) {
            str = setting.LJIJ;
        } else {
            str = setting.LJII;
        }
        BdpAppContext bdpAppContext = ((C0J4X) aCListenerS48S0100000_11.l0).LJFF;
        C482310Ip0.LJJJJJL(bdpAppContext, Boolean.TRUE, bdpAppContext.getAppInfo().getAppId(), ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getAppInfo().getTtId(), ((C0J4X) aCListenerS48S0100000_11.l0).LJFF.getAppInfo().getAppName(), "airpocket", str, setting.LJIILJJIL, setting.LJIILL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.ui.MGGuideViewHolder$3", "com_minigame_merge_miniapp_game_more_v2_ui_MGGuideViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        aCListenerS48S0100000_11.getClass();
        Intent intent = new Intent((PermissionSettingActivity) aCListenerS48S0100000_11.l0, (Class<?>) SubscriptionSettingsActivity.class);
        intent.putExtra("key.app.context.unique.id", ((PermissionSettingActivity) aCListenerS48S0100000_11.l0).f.getUniqueId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((PermissionSettingActivity) aCListenerS48S0100000_11.l0, intent);
        ((PermissionSettingActivity) aCListenerS48S0100000_11.l0).overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.per.PermissionSettingActivity$3", "com_minigame_merge_miniapp_permission_PermissionSettingActivity$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        if (((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).getCheckBoxChecked()) {
            ((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).dismiss();
            C1804890wxY.LJII(((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).getAppContext(), "success");
            ((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).getListener().confirm();
        } else {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Context context = ((MicroApkConfirmDialog2) aCListenerS48S0100000_11.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            toastUtils.showToast(context, "请同意用户协议及隐私政策", 0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.di.MicroApkConfirmDialog2$onCreate$2", "com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmDialog2$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        String simpleName;
        aCListenerS48S0100000_11.getClass();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        RecommendGameDialog recommendGameDialog = (RecommendGameDialog) aCListenerS48S0100000_11.l0;
        jSONObject.put("appId", recommendGameDialog.findGameCenterId(recommendGameDialog.bdpContext));
        jSONObject.put("startPage", "pages/online-game-page/index");
        jSONArray.put(jSONObject);
        ((MGDataManager) ((RecommendGameDialog) aCListenerS48S0100000_11.l0).bdpContext.getService(MGDataManager.class)).initLaunchOptions(jSONArray);
        ((MoreGameManager) ((RecommendGameDialog) aCListenerS48S0100000_11.l0).bdpContext.getService(MoreGameManager.class)).onV2EntranceTrigger("exit_popups", new C492590JDi(((MoreGameManager) ((RecommendGameDialog) aCListenerS48S0100000_11.l0).bdpContext.getService(MoreGameManager.class)).getCallbackApiRuntime(), ((CpApiService) ((RecommendGameDialog) aCListenerS48S0100000_11.l0).bdpContext.getService(CpApiService.class)).getApiRuntime()));
        RecommendGameDialog recommendGameDialog2 = (RecommendGameDialog) aCListenerS48S0100000_11.l0;
        C482310Ip0.LJIIZILJ(recommendGameDialog2.bdpContext, recommendGameDialog2.getEventName(), "moregame", "", -1, "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.exi1.po.RecommendGameDialog$onViewCreated$2", "com_minigame_merge_miniapp_exit_popup_RecommendGameDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        SubscribeMsgRequestDialog subscribeMsgRequestDialog = (SubscribeMsgRequestDialog) aCListenerS48S0100000_11.l0;
        InterfaceC494840JLz interfaceC494840JLz = subscribeMsgRequestDialog.callback;
        Map<String, Boolean> map = subscribeMsgRequestDialog.resultMap;
        final boolean z = subscribeMsgRequestDialog.neverAsk;
        C494770JLs c494770JLs = (C494770JLs) interfaceC494840JLz;
        c494770JLs.getClass();
        AppBrandLogger.i("SubscribeMessageProcessor", "auth denied");
        final BdpAppContext bdpAppContext = c494770JLs.LJ.LIZ;
        final String str = c494770JLs.LIZ;
        final String strLIZIZ = C494630JLe.LIZIZ(c494770JLs.LIZIZ);
        c494770JLs.LJ.getClass();
        final String strLIZ = C494630JLe.LIZ(map);
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0JLo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_notify_auth_reject", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("auth_type", str);
                c473260IaPLIZ.LIZ.kv("default_check_content", strLIZIZ);
                c473260IaPLIZ.LIZ.kv("final_check_content", strLIZ);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                c473260IaPLIZ.LIZ.kv("is_keep_choice", str2);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
        Iterator<Map.Entry<String, Boolean>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c494770JLs.LJ.LIZJ, key, "reject");
            int i2 = c494770JLs.LIZJ;
            if (2 == i2) {
                c494770JLs.LIZLLL.add(new C0JBW(key, 3));
            } else if (i2 == 1 && z) {
                c494770JLs.LIZLLL.add(new C0JBW(key, 3));
            }
        }
        ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = c494770JLs.LJ.LIZIZ;
        if (extendDataFetchListener != null) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(SubscribeMsgError.AUTH_DENY));
        }
        if (!c494770JLs.LIZLLL.isEmpty()) {
            c494770JLs.LJ.LIZJ(c494770JLs.LIZLLL);
        }
        ((SubscribeMsgRequestDialog) aCListenerS48S0100000_11.l0).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.SubscribeMsgRequestDialog$onViewCreated$2", "com_minigame_merge_miniapp_subscribe_SubscribeMsgRequestDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        SubscribeMsgRequestDialog subscribeMsgRequestDialog = (SubscribeMsgRequestDialog) aCListenerS48S0100000_11.l0;
        String simpleName = null;
        if (subscribeMsgRequestDialog.openSwitchCount != 0) {
            InterfaceC494840JLz interfaceC494840JLz = subscribeMsgRequestDialog.callback;
            Map<String, Boolean> map = subscribeMsgRequestDialog.resultMap;
            final boolean z = subscribeMsgRequestDialog.neverAsk;
            final C494770JLs c494770JLs = (C494770JLs) interfaceC494840JLz;
            final BdpAppContext bdpAppContext = c494770JLs.LJ.LIZ;
            final String str = c494770JLs.LIZ;
            final String strLIZIZ = C494630JLe.LIZIZ(c494770JLs.LIZIZ);
            c494770JLs.LJ.getClass();
            final String strLIZ = C494630JLe.LIZ(map);
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new Runnable() { // from class: X.0JLm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2;
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_notify_auth_allow", bdpAppContext, null, null);
                    c473260IaPLIZ.LIZ.kv("auth_type", str);
                    c473260IaPLIZ.LIZ.kv("default_check_content", strLIZIZ);
                    c473260IaPLIZ.LIZ.kv("final_check_content", strLIZ);
                    if (z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    c473260IaPLIZ.LIZ.kv("is_keep_choice", str2);
                    c473260IaPLIZ.LIZ();
                }
            }, ThreadPools.backGround(), true);
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue().booleanValue()) {
                    if (c494770JLs.LIZJ != 2 && !z) {
                        c494770JLs.LIZLLL.add(new C0JBW(key, 1));
                    } else {
                        c494770JLs.LIZLLL.add(new C0JBW(key, 2));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c494770JLs.LJ.LIZJ, key, "accept");
                } else {
                    if (c494770JLs.LIZJ == 2 || z) {
                        c494770JLs.LIZLLL.add(new C0JBW(key, 3));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c494770JLs.LJ.LIZJ, key, "reject");
                }
            }
            if (!((UserInfoManager) c494770JLs.LJ.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJFF) {
                ((UserInfoManager) c494770JLs.LJ.LIZ.getService(UserInfoManager.class)).requestLoginHostClient(new InterfaceC487020Iwb() { // from class: X.0JLi
                    @Override // X.InterfaceC487020Iwb
                    public final void onLoginUnSupport() {
                        AppBrandLogger.i("SubscribeMessageProcessor", "onLoginUnSupport");
                        ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = c494770JLs.LJ.LIZIZ;
                        if (extendDataFetchListener != null) {
                            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, "login unsupported"));
                        }
                    }

                    @Override // X.InterfaceC487020Iwb
                    public final void onLoginWhenBackground() {
                        AppBrandLogger.i("SubscribeMessageProcessor", "onLoginWhenBackground");
                        ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = c494770JLs.LJ.LIZIZ;
                        if (extendDataFetchListener != null) {
                            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.LOGIN_DENY, "login when background"));
                        }
                    }

                    @Override // X.InterfaceC487020Iwb
                    public final void onTriggerHostClientLogin(String str2) {
                        AppBrandLogger.d("SubscribeMessageProcessor", "onTriggerHostClientLogin");
                    }

                    @Override // X.InterfaceC487020Iwb
                    public final void onLoginFail(String str2) {
                        AppBrandLogger.i("SubscribeMessageProcessor", "onLoginFail");
                        ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = c494770JLs.LJ.LIZIZ;
                        if (extendDataFetchListener != null) {
                            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(SubscribeMsgError.LOGIN_DENY));
                        }
                    }

                    @Override // X.InterfaceC487020Iwb
                    public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
                        C494770JLs c494770JLs2 = c494770JLs;
                        c494770JLs2.LJ.LIZJ(c494770JLs2.LIZLLL);
                        ((SubscribeMsgShowRecordUtil) c494770JLs.LJ.LIZ.getService(SubscribeMsgShowRecordUtil.class)).updateUser();
                        SubscribeMsgService subscribeMsgService = c494770JLs.LJ.LIZLLL;
                        if (subscribeMsgService != null) {
                            subscribeMsgService.notifyUserUpdate(bdpUserInfo.userId);
                        }
                    }
                }, null, null);
            } else {
                c494770JLs.LJ.LIZJ(c494770JLs.LIZLLL);
            }
            ((SubscribeMsgRequestDialog) aCListenerS48S0100000_11.l0).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.SubscribeMsgRequestDialog$onViewCreated$3$1", "com_minigame_merge_miniapp_subscribe_SubscribeMsgRequestDialog$onViewCreated$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) throws JSONException {
        aCListenerS48S0100000_11.getClass();
        BdpShareService bdpShareService = (BdpShareService) BdpManager.getInst().getService(BdpShareService.class);
        AppCompatEditText appCompatEditText = ((C491240J8d) aCListenerS48S0100000_11.l0).LJIIIIZZ;
        String simpleName = null;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            appCompatEditText = null;
        }
        String strValueOf = String.valueOf(appCompatEditText.getText());
        C491240J8d c491240J8d = (C491240J8d) aCListenerS48S0100000_11.l0;
        Set<Integer> set = c491240J8d.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((ArrayList) c491240J8d.LIZLLL).get(it.next().intValue()));
        }
        bdpShareService.addShareInfo(TuplesKt.to(strValueOf, arrayList));
        ((C491240J8d) aCListenerS48S0100000_11.l0).LIZ.dismissDirectly();
        AbstractC1805820wz3.LJIJJ = "quick_share";
        IApiRuntime apiRuntime = ((CpApiService) ((C491240J8d) aCListenerS48S0100000_11.l0).LIZIZ.getService(CpApiService.class)).getApiRuntime();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((C491240J8d) aCListenerS48S0100000_11.l0).LIZIZ.getService(JsRuntimeService.class);
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("position", "quick_share");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.v.ContactShareLayout$initSendButton$1", "com_minigame_merge_miniapp_titlemenu_view_ContactShareLayout$initSendButton$1__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
        }
        onShareAppMessageApiInvokeParamBuilderCreate.extra(jSONObject);
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onShareAppMessageApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …               }).build()");
        jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onShareAppMessage", bdpCpApiInvokeParamBuild).build());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tit2.v.ContactShareLayout$initSendButton$1", "com_minigame_merge_miniapp_titlemenu_view_ContactShareLayout$initSendButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String simpleName;
        if (!((MGUtil) ((C491410J8u) aCListenerS48S0100000_11.l0).h.getService(MGUtil.class)).disableClick()) {
            Object tag = view.getTag(R.id.q3n);
            C491410J8u c491410J8u = (C491410J8u) aCListenerS48S0100000_11.l0;
            if (c491410J8u.b != null && (tag instanceof Integer)) {
                int iIntValue = ((Integer) tag).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemClick: ");
                sb.append(iIntValue);
                AppBrandLogger.d("_MG_Adapter", StringBuilderCache.release(sb));
                if (iIntValue >= 0 && iIntValue <= ((C491410J8u) aCListenerS48S0100000_11.l0).b.size()) {
                    MetaInfo metaInfo = ((C491410J8u) aCListenerS48S0100000_11.l0).b.get(iIntValue).LIZ;
                    if (metaInfo == null) {
                        C491410J8u c491410J8u2 = (C491410J8u) aCListenerS48S0100000_11.l0;
                        C492590JDi c492590JDi = c491410J8u2.g;
                        if (c492590JDi != null) {
                            c492590JDi.LIZ(1, "no appInfo", c491410J8u2.f);
                        }
                    } else {
                        ((MoreGameManager) ((C491410J8u) aCListenerS48S0100000_11.l0).h.getService(MoreGameManager.class)).getDialogHelper().LIZ(metaInfo, false, ((C491410J8u) aCListenerS48S0100000_11.l0).g);
                        final BdpAppContext bdpAppContext = ((C491410J8u) aCListenerS48S0100000_11.l0).h;
                        final String str = metaInfo.appId;
                        int i = C482310Ip0.LIZIZ;
                        C0J9U.LJFF(new Runnable() { // from class: X.0Ip7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_jump_icon_click", bdpAppContext, null, null);
                                c473260IaPLIZ.LIZ.kv("dest_mp_id", str);
                                c473260IaPLIZ.LIZ();
                            }
                        }, ThreadPools.backGround(), true);
                    }
                } else {
                    C491410J8u c491410J8u3 = (C491410J8u) aCListenerS48S0100000_11.l0;
                    C492590JDi c492590JDi2 = c491410J8u3.g;
                    if (c492590JDi2 != null) {
                        c492590JDi2.LIZ(1, "no appInfo", c491410J8u3.f);
                    }
                }
            } else {
                C492590JDi c492590JDi3 = c491410J8u.g;
                if (c492590JDi3 != null) {
                    c492590JDi3.LIZ(1, "no appInfo", c491410J8u.f);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v1.ui.MGDialogAdapter$1", "com_minigame_merge_miniapp_game_more_v1_ui_MGDialogAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS48S0100000_11 aCListenerS48S0100000_11, View view) {
        String str;
        ((MoreGameManager) ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ.getService(MoreGameManager.class)).onV2EntranceTrigger("fixed", new C492590JDi(((MoreGameManager) ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ.getService(MoreGameManager.class)).getCallbackApiRuntime(), ((CpApiService) ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ.getService(CpApiService.class)).getApiRuntime()));
        C490180J4b c490180J4b = ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZIZ;
        String simpleName = null;
        if (c490180J4b != null && c490180J4b.LIZ()) {
            BdpAppContext bdpAppContext = c490180J4b.LJI;
            String string = c490180J4b.LJ.getText().toString();
            int i = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP = new C473260IaP("mp_sdk_coin_lottery_clilck", bdpAppContext, null, null);
            c473260IaP.LIZ.kv(MiPushMessage.KEY_CONTENT, string);
            c473260IaP.LIZ();
        }
        C0J4H setting = ((MGDataManager) ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ.getService(MGDataManager.class)).getSetting();
        if ("schema".equals(setting.LJIIIIZZ)) {
            str = setting.LJIJ;
        } else {
            str = setting.LJII;
        }
        if (!TextUtils.isEmpty(setting.LJII)) {
            str = setting.LJII;
        }
        BdpAppContext bdpAppContext2 = ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ;
        C482310Ip0.LJJJJJL(bdpAppContext2, Boolean.TRUE, bdpAppContext2.getAppInfo().getAppId(), ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ.getAppInfo().getTtId(), ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ.getAppInfo().getAppName(), "small_house", str, setting.LJIILJJIL, setting.LJIILL);
        final BdpAppContext bdpAppContext3 = ((C0J4F) aCListenerS48S0100000_11.l0).LIZJ.LIZJ;
        final String str2 = setting.LJII;
        final String str3 = setting.LJIILL;
        final String hostSettingsScene = SettingsHelper.INSTANCE.getHostSettingsScene("in_mp");
        C0J9U.LJFF(new Runnable() { // from class: X.0IzC
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "mico_app";
            public final /* synthetic */ String e = "in_mp";
            public final /* synthetic */ String f = "fixed";

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_click", bdpAppContext3, null, null);
                c473260IaPLIZ.LIZ.kv("_param_for_special", this.b);
                c473260IaPLIZ.LIZ.kv("mp_id", str2);
                c473260IaPLIZ.LIZ.kv("mp_name", str3);
                c473260IaPLIZ.LIZ.kv("launch_from", this.e);
                c473260IaPLIZ.LIZ.kv("location", this.f);
                c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, hostSettingsScene);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0100000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.MGBoxHelper$3$1", "com_minigame_merge_miniapp_game_more_v2_MGBoxHelper$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
