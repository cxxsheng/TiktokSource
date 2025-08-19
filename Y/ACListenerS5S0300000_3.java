package Y;

import X.C06R7;
import X.C06RF;
import X.C06TT;
import X.C078V;
import X.C078W;
import X.C07BO;
import X.C07GT;
import X.C07NN;
import X.C07OR;
import X.C07OY;
import X.C0BXH;
import X.C0XNL;
import X.C1336740kmT;
import X.C1337510kni;
import X.C1385980m3t;
import X.C1385990m3u;
import X.C1438100nPx;
import X.C1578470r4M;
import X.C1621630sBy;
import X.C1746306lu;
import X.C1819606xj;
import X.C1873307Fg;
import X.C1874407Fr;
import X.C1874507Fs;
import X.C1947307dE;
import X.C2324711FsQ;
import X.C2324971Fsq;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C295780Bbp;
import X.C615860Nyv;
import X.C913880ZmR;
import X.InterfaceC1652406Sh;
import X.InterfaceC1652506Si;
import X.InterfaceC1874207Fp;
import X.InterfaceC316780CNd;
import X.RunnableC913710ZmA;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.room.share.ui.ScreenShotAutoObserveLandscapeDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ConversationCoreInfo;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.interactivity.item.CommentProtectModeItem;
import com.bytedance.android.livesdk.interactivity.item.MarkUserItem;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.ScreenShotShareDialog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PaidLiveCamBaseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.musicdsp.MDPromotedMusicStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ACListenerS5S0300000_3 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onClick$3(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ((AnchorPortraitInteractionFragment) aCListenerS5S0300000_3.l0).lambda$initTips$25((View) aCListenerS5S0300000_3.l1, (View) aCListenerS5S0300000_3.l2, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$0(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$0(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$1(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$10(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$7(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$11(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$8(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$12(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$9(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$13(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$10(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$14(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$11(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$15(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$12(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$16(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$13(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$17(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$14(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$18(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$15(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$19(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$16(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$2(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$2(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$20(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$17(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$21(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$18(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$22(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$19(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$23(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$20(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$24(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$21(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$25(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$22(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$26(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$23(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$27(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$24(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$28(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$25(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$4(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$3(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$5(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$4(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$7(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        C1819606xj c1819606xj = (C1819606xj) aCListenerS5S0300000_3.l0;
        C1438100nPx c1438100nPx = (C1438100nPx) aCListenerS5S0300000_3.l1;
        View view2 = (View) aCListenerS5S0300000_3.l2;
        c1819606xj.getClass();
        c1438100nPx.LIZLLL();
        view2.performClick();
        c1819606xj.l = null;
    }

    public static final void onClick$8(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$5(aCListenerS5S0300000_3, view);
        }
    }

    public static final void onClick$9(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS5S0300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0300000_3.class.getName());
            LIZ$6(aCListenerS5S0300000_3, view);
        }
    }

    public static void LIZ$13(ACListenerS5S0300000_3 aCListenerS5S0300000_3, final View view) {
        aCListenerS5S0300000_3.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06Rm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324711FsQ) aCListenerS5S0300000_3.l1).y0((View) aCListenerS5S0300000_3.l0, (C2324971Fsq) aCListenerS5S0300000_3.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS5S0300000_3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS5S0300000_3 aCListenerS5S0300000_3, final View view) {
        aCListenerS5S0300000_3.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06Rn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324711FsQ) aCListenerS5S0300000_3.l1).y0((View) aCListenerS5S0300000_3.l0, (C2324971Fsq) aCListenerS5S0300000_3.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS5S0300000_3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS5S0300000_3 aCListenerS5S0300000_3, final View view) {
        aCListenerS5S0300000_3.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06Ro
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324711FsQ) aCListenerS5S0300000_3.l1).F1((View) aCListenerS5S0300000_3.l0, (C2324971Fsq) aCListenerS5S0300000_3.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS5S0300000_3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS5S0300000_3 aCListenerS5S0300000_3, final View view) {
        aCListenerS5S0300000_3.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06Rp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324711FsQ) aCListenerS5S0300000_3.l1).F1((View) aCListenerS5S0300000_3.l0, (C2324971Fsq) aCListenerS5S0300000_3.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS5S0300000_3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ChatReceiveFeedbackViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((C1336740kmT) aCListenerS5S0300000_3.l0)) {
            ((InterfaceC1652506Si) aCListenerS5S0300000_3.l1).LLZLI((C1336740kmT) aCListenerS5S0300000_3.l0, (MusicDetail) aCListenerS5S0300000_3.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.ui.MusicMultiSelectView$bindData$1", "com_ss_android_ugc_aweme_music_v2_ui_MusicMultiSelectView$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0)) {
            InterfaceC1652406Sh interfaceC1652406Sh = ((C1385980m3t) aCListenerS5S0300000_3.l1).b;
            if (interfaceC1652406Sh != null) {
                interfaceC1652406Sh.LIZJ(1);
            }
            ((Function0) aCListenerS5S0300000_3.l2).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$doExchange$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$doExchange$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0)) {
            InterfaceC1652406Sh interfaceC1652406Sh = ((C1385980m3t) aCListenerS5S0300000_3.l1).b;
            if (interfaceC1652406Sh != null) {
                interfaceC1652406Sh.LIZ();
            }
            C1385990m3u c1385990m3u = (C1385990m3u) aCListenerS5S0300000_3.l2;
            if (c1385990m3u != null) {
                c1385990m3u.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0)) {
            InterfaceC1652406Sh interfaceC1652406Sh = ((C1385980m3t) aCListenerS5S0300000_3.l1).b;
            if (interfaceC1652406Sh != null) {
                interfaceC1652406Sh.LIZJ(0);
            }
            C1385990m3u c1385990m3u = (C1385990m3u) aCListenerS5S0300000_3.l2;
            if (c1385990m3u != null) {
                c1385990m3u.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        InterfaceC1652406Sh interfaceC1652406Sh;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0) && (interfaceC1652406Sh = ((C1385980m3t) aCListenerS5S0300000_3.l1).b) != null) {
            interfaceC1652406Sh.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$5", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        InterfaceC1652406Sh interfaceC1652406Sh;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0) && (interfaceC1652406Sh = ((C1385980m3t) aCListenerS5S0300000_3.l1).b) != null) {
            interfaceC1652406Sh.LIZJ(0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$6", "com_ss_android_ugc_gamora_editor_toolbar_ImStorySendMediaBaseScene$initViewInner$$inlined$setDebounceClickListener$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        ((C1947307dE) aCListenerS5S0300000_3.l0).h2((AudienceResolutionItemInfo) aCListenerS5S0300000_3.l1);
        ((Function1) aCListenerS5S0300000_3.l2).invoke(((AudienceResolutionItemInfo) aCListenerS5S0300000_3.l1).LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LandscapeVideoQualityViewHolder$bindData$2", "com_bytedance_android_livesdk_chatroom_ui_LandscapeVideoQualityViewHolder$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        ToolbarBubble toolbarBubble = (ToolbarBubble) aCListenerS5S0300000_3.l0;
        IconBubbleCommand iconBubbleCommand = (IconBubbleCommand) aCListenerS5S0300000_3.l1;
        toolbarBubble.LIZIZ(iconBubbleCommand.LJII, "click", iconBubbleCommand.LJIIIIZZ);
        ((C07BO) aCListenerS5S0300000_3.l2).LIZ();
        ((ToolbarBubble) aCListenerS5S0300000_3.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.ToolbarBubble$show$onBackgroundReady$1$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_ToolbarBubble$show$onBackgroundReady$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$6(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        C078V c078v = (C078V) aCListenerS5S0300000_3.l0;
        ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) aCListenerS5S0300000_3.l1;
        C078W c078w = (C078W) aCListenerS5S0300000_3.l2;
        c078v.getClass();
        if (extendedToolbarButton == ToolbarButton.COMMERCE.extended()) {
            ALogger.i("ToolbarPreload", "click new");
        }
        if (c078v.LJIJ(extendedToolbarButton)) {
            String strLJIILJJIL = c078v.LJIILJJIL(extendedToolbarButton);
            if (!TextUtils.isEmpty(strLJIILJJIL)) {
                ((IUtilsCommonService) ServiceManager.getService(IUtilsCommonService.class)).showCenterToast(strLJIILJJIL);
                return;
            }
            return;
        }
        c078w.onClick(view);
        if (c078v.LJIIIZ == null) {
            return;
        }
        C07GT c07gtLIZLLL = C07GT.LIZLLL();
        int iLJIIIIZZ = c078v.LJIIIZ.LJIIIIZZ(extendedToolbarButton);
        c07gtLIZLLL.getClass();
        C07GT.LJI("livesdk_toolbar_icon_click", extendedToolbarButton, iLJIIIIZZ);
    }

    public static void LIZ$0(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        Bitmap bitmap = ((C913880ZmR) aCListenerS5S0300000_3.l2).a;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((C913880ZmR) aCListenerS5S0300000_3.l2).c = Integer.parseInt(((EditText) aCListenerS5S0300000_3.l0).getText().toString());
            ((C913880ZmR) aCListenerS5S0300000_3.l2).d = Integer.parseInt(((EditText) aCListenerS5S0300000_3.l1).getText().toString());
            C913880ZmR c913880ZmR = (C913880ZmR) aCListenerS5S0300000_3.l2;
            int i = c913880ZmR.c;
            if (i > 0) {
                c913880ZmR.c = i - 1;
                GlobalHandler.LIZIZ().postDelayed(new RunnableC913710ZmA(c913880ZmR), c913880ZmR.d);
            }
        } else {
            ToastUtil.centerToast("invalid image");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.VisionDebugView$4", "com_bytedance_android_live_ai_impl_devtools_VisionDebugView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (((C295780Bbp) aCListenerS5S0300000_3.l0).c == 0 && ((ILinkPlayerInfoBridge) aCListenerS5S0300000_3.l1).isAnonymous()) {
            ALogger.i("ttlive_interact_audience_item_binder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            UserProfileEvent userProfileEvent = new UserProfileEvent((IBaseUser) aCListenerS5S0300000_3.l2);
            userProfileEvent.setClickUserPosition("pk_linked_audience");
            userProfileEvent.setReportSource("audience_audio");
            userProfileEvent.setReportType("data_card_linked_audience");
            rxBusLIZJ.LIZ(userProfileEvent);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.fra.InteractAudienceItemBinder$onBindViewHolder$1$1", "com_bytedance_android_live_liveinteract_interact_audience_fragment_InteractAudienceItemBinder$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String string;
        Function1 function1 = (Function1) aCListenerS5S0300000_3.l0;
        if (function1 != null) {
            function1.invoke(((C615860Nyv) aCListenerS5S0300000_3.l1).LJ);
        }
        Function2 function2 = (Function2) aCListenerS5S0300000_3.l2;
        String simpleName = null;
        if (function2 != null) {
            Integer num = ((C615860Nyv) aCListenerS5S0300000_3.l1).LJFF;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            function2.invoke("bubble_click", string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.WindowHeadBubbleBaseCard$bindData$1", "com_bytedance_android_window_shop_widget_WindowHeadBubbleBaseCard$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String string;
        Function1 function1 = (Function1) aCListenerS5S0300000_3.l0;
        if (function1 != null) {
            function1.invoke(((C615860Nyv) aCListenerS5S0300000_3.l1).LJ);
        }
        Function2 function2 = (Function2) aCListenerS5S0300000_3.l2;
        String simpleName = null;
        if (function2 != null) {
            Integer num = ((C615860Nyv) aCListenerS5S0300000_3.l1).LJFF;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            function2.invoke("bubble_click", string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.WindowHeadBubbleDoubleCard$bindData$1", "com_bytedance_android_window_shop_widget_WindowHeadBubbleDoubleCard$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String string;
        Function1 function1 = (Function1) aCListenerS5S0300000_3.l0;
        if (function1 != null) {
            function1.invoke(((C615860Nyv) aCListenerS5S0300000_3.l1).LJ);
        }
        Function2 function2 = (Function2) aCListenerS5S0300000_3.l2;
        String simpleName = null;
        if (function2 != null) {
            Integer num = ((C615860Nyv) aCListenerS5S0300000_3.l1).LJFF;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            function2.invoke("bubble_click", string);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.WindowHeadBubbleSingleCard$bindData$1", "com_bytedance_android_window_shop_widget_WindowHeadBubbleSingleCard$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        HashMap<String, String> map;
        aCListenerS5S0300000_3.getClass();
        String simpleName = null;
        if (C0BXH.LIZ.getValue().booleanValue()) {
            ScreenShotAutoObserveLandscapeDialog screenShotAutoObserveLandscapeDialog = (ScreenShotAutoObserveLandscapeDialog) aCListenerS5S0300000_3.l0;
            map = new HashMap<>();
            screenShotAutoObserveLandscapeDialog.getCommonParams(map);
            Room room = (Room) aCListenerS5S0300000_3.l2;
            map.put("report_type", "report_anchor");
            map.put("to_user_id", room.getOwnerUserIdString());
        } else {
            ScreenShotAutoObserveLandscapeDialog screenShotAutoObserveLandscapeDialog2 = (ScreenShotAutoObserveLandscapeDialog) aCListenerS5S0300000_3.l0;
            map = new HashMap<>();
            screenShotAutoObserveLandscapeDialog2.getCommonParams(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_user_report", map, Room.class, C274780Aj3.class, ReportPkParamLog.Companion.generateFromCompat(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().d0()));
        C1746306lu.LIZ = ((ScreenShotAutoObserveLandscapeDialog) aCListenerS5S0300000_3.l0).imageUrl;
        IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
        if (iReportService != null) {
            iReportService.screenShotReport(ReportConstant$BusinessSource.LandscapeScreenShot, ((ScreenShotAutoObserveLandscapeDialog) aCListenerS5S0300000_3.l0).getContext(), (User) aCListenerS5S0300000_3.l1, (Room) aCListenerS5S0300000_3.l2, new ADListenerS697S0100000_3((ScreenShotAutoObserveLandscapeDialog) aCListenerS5S0300000_3.l0, 4));
        }
        ((ScreenShotAutoObserveLandscapeDialog) aCListenerS5S0300000_3.l0).dismissSelf();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.ui.ScreenShotAutoObserveLandscapeDialog$initInformView$1", "com_bytedance_android_live_room_share_ui_ScreenShotAutoObserveLandscapeDialog$initInformView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0)) {
            C06RF c06rf = ((C1337510kni) aCListenerS5S0300000_3.l1).LIZ;
            if (c06rf != null) {
                String schemaUrl = ((MDPromotedMusicStruct) aCListenerS5S0300000_3.l2).getSchemaUrl();
                if (schemaUrl == null) {
                    schemaUrl = "";
                }
                c06rf.LJIILIIL(schemaUrl);
            }
            ((C1337510kni) aCListenerS5S0300000_3.l1).LJ(2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.de.MusicDetailPromotionViewController$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_music_detail_MusicDetailPromotionViewController$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0300000_3.l0)) {
            C06RF c06rf = ((C1337510kni) aCListenerS5S0300000_3.l1).LIZ;
            if (c06rf != null) {
                String schemaUrl = ((MDPromotedMusicStruct) aCListenerS5S0300000_3.l2).getSchemaUrl();
                if (schemaUrl == null) {
                    schemaUrl = "";
                }
                c06rf.LJIILIIL(schemaUrl);
            }
            ((C1337510kni) aCListenerS5S0300000_3.l1).LJ(1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.de.MusicDetailPromotionViewController$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_music_detail_MusicDetailPromotionViewController$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        int i;
        String simpleName;
        ConversationCoreInfo conversationCoreInfo = (ConversationCoreInfo) aCListenerS5S0300000_3.l0;
        boolean z = !conversationCoreInfo.isChosen;
        conversationCoreInfo.isChosen = z;
        C1874407Fr c1874407Fr = (C1874407Fr) aCListenerS5S0300000_3.l1;
        C1874507Fs holder = (C1874507Fs) aCListenerS5S0300000_3.l2;
        c1874407Fr.getClass();
        Intrinsics.checkNotNullParameter(holder, "holder");
        ImageView imageView = holder.d;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ConversationCoreInfo conversationCoreInfo2 = (ConversationCoreInfo) aCListenerS5S0300000_3.l0;
        if (conversationCoreInfo2.isChosen) {
            Set<String> set = ((C1874407Fr) aCListenerS5S0300000_3.l1).d;
            String conId = conversationCoreInfo2.conId;
            Intrinsics.checkNotNullExpressionValue(conId, "conId");
            set.add(conId);
        } else {
            ((C1874407Fr) aCListenerS5S0300000_3.l1).d.remove(conversationCoreInfo2.conId);
        }
        C1874407Fr c1874407Fr2 = (C1874407Fr) aCListenerS5S0300000_3.l1;
        InterfaceC1874207Fp interfaceC1874207Fp = c1874407Fr2.c;
        if (interfaceC1874207Fp != null) {
            interfaceC1874207Fp.LIZ(c1874407Fr2.d);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha.ada.FansGroupAdapter$onBindViewHolder$3", "com_bytedance_android_livesdk_share_adapter_FansGroupAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        aCListenerS5S0300000_3.getClass();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(((C1578470r4M) aCListenerS5S0300000_3.l0).LIZIZ, Uri.parse((String) ((Ref.ObjectRef) aCListenerS5S0300000_3.l1).element));
        }
        ((CommentProtectModeItem) aCListenerS5S0300000_3.l2).LJFF();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.it.CommentProtectModeItem$onShow$1$1", "com_bytedance_android_livesdk_interactivity_item_CommentProtectModeItem$onShow$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        TextView textView = ((MarkUserItem) aCListenerS5S0300000_3.l0).LJII;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        ((MarkUserItem) aCListenerS5S0300000_3.l0).LJIIJ = RangesKt___RangesKt.coerceAtLeast(400, (int) C1621630sBy.LJJIJ(((C06R7) aCListenerS5S0300000_3.l1).getTotalHeight()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((MarkUserItem) aCListenerS5S0300000_3.l0).LJIIIZ);
        sb.append(((MarkUserItem) aCListenerS5S0300000_3.l0).LJIIJ);
        String strRelease = StringBuilderCache.release(sb);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(((C1578470r4M) aCListenerS5S0300000_3.l2).LIZIZ, Uri.parse(strRelease));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.it.MarkUserItem$onShow$5", "com_bytedance_android_livesdk_interactivity_item_MarkUserItem$onShow$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String simpleName;
        aCListenerS5S0300000_3.getClass();
        if (!C06TT.LIZ(((C1873307Fg) aCListenerS5S0300000_3.l0).getId()) && ((C1873307Fg) aCListenerS5S0300000_3.l0).c.invoke().booleanValue()) {
            C1873307Fg c1873307Fg = (C1873307Fg) aCListenerS5S0300000_3.l0;
            ControllerState state = (ControllerState) ((Function1) aCListenerS5S0300000_3.l1).invoke(c1873307Fg.d);
            Intrinsics.checkNotNullParameter(state, "state");
            c1873307Fg.d = state;
            Integer num = c1873307Fg.a.get(state);
            if (num != null) {
                c1873307Fg.setImageResource(num.intValue());
            }
            ((Function1) aCListenerS5S0300000_3.l2).invoke(((C1873307Fg) aCListenerS5S0300000_3.l0).d);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.w.ECControllerViewGroup$ControllerView$1", "com_bytedance_android_window_shop_innerflow_widget_ECControllerViewGroup$ControllerView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        Long lValueOf;
        Long lValueOf2;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo2;
        ((C07OY) aCListenerS5S0300000_3.l0).a.LJIIIZ().invoke();
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("is_paid_machine", ProfileManager.VERSION);
        pairArr[1] = TuplesKt.to("vs_machine_id", String.valueOf(((VSCameraInfo) aCListenerS5S0300000_3.l1).cameraId));
        CameraPaidInfo cameraPaidInfo = ((IMainVSCameraInfo) aCListenerS5S0300000_3.l2).getCameraPaidInfo();
        String simpleName = null;
        if (cameraPaidInfo != null && (paidLiveCamBaseInfo2 = cameraPaidInfo.e) != null) {
            lValueOf = Long.valueOf(paidLiveCamBaseInfo2.c);
        } else {
            lValueOf = null;
        }
        pairArr[2] = TuplesKt.to("select_ticket_id", String.valueOf(lValueOf));
        pairArr[3] = TuplesKt.to("vs_machine_type", C07OR.LIZ((VSCameraInfo) aCListenerS5S0300000_3.l1, ((C07OY) aCListenerS5S0300000_3.l0).l));
        String str = ((VSCameraInfo) aCListenerS5S0300000_3.l1).title;
        if (str == null) {
            str = "";
        }
        pairArr[4] = TuplesKt.to("vs_machine_title", str);
        pairArr[5] = TuplesKt.to("from_content_type", "live");
        CameraPaidInfo cameraPaidInfo2 = ((IMainVSCameraInfo) aCListenerS5S0300000_3.l2).getCameraPaidInfo();
        if (cameraPaidInfo2 != null && (paidLiveCamBaseInfo = cameraPaidInfo2.e) != null) {
            lValueOf2 = Long.valueOf(paidLiveCamBaseInfo.d);
        } else {
            lValueOf2 = null;
        }
        pairArr[6] = TuplesKt.to("pay_num", String.valueOf(lValueOf2));
        pairArr[7] = TuplesKt.to("ticket_entrance", "live_machine_entrance");
        C07NN.LIZLLL(((C07OY) aCListenerS5S0300000_3.l0).l).yg(PaidSceneEnum.PAID_CAMERA, MapsKt__MapsKt.hashMapOf(pairArr), true, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraListHolder$bind$c$1", "com_bytedance_android_livesdk_vscore_impl_component_multicamera_linkedroom_ui_MultiCameraListHolder$bind$c$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS5S0300000_3 aCListenerS5S0300000_3, View view) {
        String ownerUserIdString;
        aCListenerS5S0300000_3.getClass();
        InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
        HashMap<String, String> map = new HashMap<>();
        ScreenShotShareDialog screenShotShareDialog = (ScreenShotShareDialog) aCListenerS5S0300000_3.l0;
        String simpleName = null;
        HashMap<String, String> map2 = new HashMap<>();
        screenShotShareDialog.getCommonParams(map2);
        map.putAll(map2);
        map.put("report_type", "report_anchor");
        Room room = (Room) aCListenerS5S0300000_3.l1;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map.put("to_user_id", ownerUserIdString);
        if (!C0BXH.LIZ.getValue().booleanValue()) {
            ScreenShotShareDialog screenShotShareDialog2 = (ScreenShotShareDialog) aCListenerS5S0300000_3.l0;
            map = new HashMap<>();
            screenShotShareDialog2.getCommonParams(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_user_report", map, Room.class, C274780Aj3.class, ReportPkParamLog.Companion.generateFromCompat(multiDataHolderExternal.d0()));
        C1746306lu.LIZ = ((ScreenShotShareDialog) aCListenerS5S0300000_3.l0).imageUrl;
        IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
        if (iReportService != null) {
            iReportService.screenShotReport(ReportConstant$BusinessSource.ScreenShot, ((ScreenShotShareDialog) aCListenerS5S0300000_3.l0).getContext(), (User) aCListenerS5S0300000_3.l2, (Room) aCListenerS5S0300000_3.l1, null);
        }
        ((ScreenShotShareDialog) aCListenerS5S0300000_3.l0).dismissSelf();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ScreenShotShareDialog$initInformView$1", "com_bytedance_android_livesdk_widget_ScreenShotShareDialog$initInformView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S0300000_3(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
