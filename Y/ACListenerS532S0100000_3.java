package Y;

import X.C04YE;
import X.C06AV;
import X.C070N;
import X.C070R;
import X.C070S;
import X.C071V;
import X.C071X;
import X.C0HJN;
import X.C15976067f;
import X.C1637570sbg;
import X.C1696306dq;
import X.C1706506fU;
import X.C1721806hx;
import X.C1804606vJ;
import X.C18364071b;
import X.C2359291HGy;
import X.C2397161Ilz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.widget.ScreenRecordMonitorServiceWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.discovery.LiveSceneWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.widget.crop.CustomEmojiCropFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dataplatform.ExperimentPanelDataManager;
import com.bytedance.dataplatform.panel.ExperimentActivity;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.Observable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ACListenerS532S0100000_3 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$7(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        AbsInteractionFragment.lambda$showPlayCloseFollowDialog$52((Runnable) aCListenerS532S0100000_3.l0, dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, dialogInterface, i);
                break;
            case 26:
                onClick$26(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, dialogInterface, i);
                break;
            case 28:
                onClick$28(this, dialogInterface, i);
                break;
            case 29:
                onClick$29(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS532S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACListenerS532S0100000_3(Runnable runnable, int i) {
        this.$t = i;
        if (6 - i != 0) {
            this.l0 = runnable;
        } else {
            this.l0 = runnable;
        }
    }

    public static final void onClick$11(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.TRUE);
        dialogInterface.dismiss();
    }

    public static final void onClick$12(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.FALSE);
        dialogInterface.dismiss();
    }

    public static final void onClick$13(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.TRUE);
        dialogInterface.dismiss();
    }

    public static final void onClick$14(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.FALSE);
        dialogInterface.dismiss();
    }

    public static final void onClick$15(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        C06AV.LIZ(((CustomEmojiCropFragment) aCListenerS532S0100000_3.l0).mRequestPage, false);
        dialogInterface.dismiss();
    }

    public static final void onClick$16(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.FALSE);
        dialogInterface.dismiss();
    }

    public static final void onClick$17(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.TRUE);
        dialogInterface.dismiss();
    }

    public static final void onClick$18(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.TRUE);
    }

    public static final void onClick$19(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS532S0100000_3.l0).invoke(Boolean.FALSE);
    }

    public static final void onClick$2(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C04YE c04ye = (C04YE) aCListenerS532S0100000_3.l0;
        if (c04ye != null) {
            c04ye.accept(Boolean.FALSE);
        }
    }

    public static final void onClick$21(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Function1 function1 = (Function1) aCListenerS532S0100000_3.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void onClick$22(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Function1 function1 = (Function1) aCListenerS532S0100000_3.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public static final void onClick$23(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Function1 function1 = (Function1) aCListenerS532S0100000_3.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void onClick$24(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Function1 function1 = (Function1) aCListenerS532S0100000_3.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public static final void onClick$27(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((C18364071b) aCListenerS532S0100000_3.l0).LIZIZ.LJIIIZ.LJIL.setValue("click");
    }

    public static final void onClick$3(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((LiveSceneWidget) aCListenerS532S0100000_3.l0).Ig("cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        if (((ReplayPortraitInteractionFragment) aCListenerS532S0100000_3.l0).isViewValid()) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$6(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Runnable) aCListenerS532S0100000_3.l0).run();
    }

    public static final void onClick$8(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveSwitchButton) aCListenerS532S0100000_3.l0).setChecked(true);
    }

    public static final void onClick$20(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        try {
            ((Runnable) aCListenerS532S0100000_3.l0).run();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.syn5", "lam51ssywardia4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onClick$5(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        if (((ReplayPortraitInteractionFragment) aCListenerS532S0100000_3.l0).isViewValid()) {
            ((ReplayPortraitInteractionFragment) aCListenerS532S0100000_3.l0).startActivity(new Intent("android.settings.SETTINGS"));
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$9(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ((C15976067f) aCListenerS532S0100000_3.l0).getClass();
        C15976067f.Jg("livesdk_anchor_elderly_midnight1_popup_click", "continue");
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        map.put("_param_live_platform", "live");
        map.put("anchor_id", ((IUser) aCListenerS532S0100000_3.l0).getSecUid());
        map.put("result", "confirm");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_appeal_popup_click", map, new Object[0]);
    }

    public static final void onClick$25(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        MobLogger.with(((C1804606vJ) aCListenerS532S0100000_3.l0).f).send("dismiss_admin_popup", "cancel");
        Map<String, String> mapH2 = ((C1804606vJ) aCListenerS532S0100000_3.l0).h2();
        ((HashMap) mapH2).put("action_type", "no");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_admin_cancel_toast_click", mapH2, new Object[0]);
        dialogInterface.dismiss();
    }

    public static final void onClick$28(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C071X c071xLIZ = ((C18364071b) aCListenerS532S0100000_3.l0).LIZ();
        RoomError roomError = new RoomError(208);
        roomError.LIZIZ = 208;
        roomError.LIZJ = "user cancel";
        roomError.LJ = EndReason.ENTER_FAILED.INSTANCE;
        c071xLIZ.LIZ(C071V.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
    }

    public static final void onClick$29(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        ExperimentPanelDataManager.getInstance().clearAppData();
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(((ExperimentActivity) ((ACListenerS41S0100000_3) aCListenerS532S0100000_3.l0).l0).getPackageManager(), ((ExperimentActivity) ((ACListenerS41S0100000_3) aCListenerS532S0100000_3.l0).l0).getPackageName());
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((ExperimentActivity) ((ACListenerS41S0100000_3) aCListenerS532S0100000_3.l0).l0, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
    }

    public static final void onClick$0(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        ALogger.i("ScreenRecordMonitorService", "click to record panel");
        ScreenRecordMonitorServiceWidget screenRecordMonitorServiceWidget = (ScreenRecordMonitorServiceWidget) aCListenerS532S0100000_3.l0;
        screenRecordMonitorServiceWidget.getClass();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        RoomContext dataContext = screenRecordMonitorServiceWidget.getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LiveEvent liveEvent = new LiveEvent(26, value);
        liveEvent.LJI = "AutoRecordMonitor";
        rxBusLIZJ.LIZ(liveEvent);
        ((ScreenRecordMonitorServiceWidget) aCListenerS532S0100000_3.l0).Ig("ok");
        dialogInterface.dismiss();
    }

    public static final void onClick$10(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Intent intentLIZ;
        Context context = (Context) aCListenerS532S0100000_3.l0;
        if (!StringUtils.isEmpty("com.ss.android.ugc.aweme") && C0HJN.LIZIZ(context, "com.ss.android.ugc.aweme") && (intentLIZ = C0HJN.LIZ(context, "com.ss.android.ugc.aweme")) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentLIZ);
        } else if (!StringUtils.isEmpty(null)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.VIEW", Uri.parse(null)));
            } catch (Exception unused) {
            }
        } else if (!StringUtils.isEmpty("com.ss.android.ugc.aweme")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("market://details?id=");
            sb.append("com.ss.android.ugc.aweme");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb)));
            intent.addFlags(268435456);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (Exception unused2) {
            }
        }
        dialogInterface.cancel();
    }

    public static final void onClick$26(ACListenerS532S0100000_3 aCListenerS532S0100000_3, DialogInterface dialogInterface, int i) {
        Observable observableError;
        C070S c070s = (C070S) aCListenerS532S0100000_3.l0;
        c070s.getClass();
        dialogInterface.dismiss();
        if (c070s.H.getFollowInfo() != null) {
            C070R c070r = c070s.N;
            Activity activity = c070s.q;
            String str = c070s.K;
            DataCenter dataCenter = c070s.r;
            C070N c070n = c070s.S;
            String str2 = c070n.LIZIZ;
            String str3 = c070n.LIZJ;
            c070r.getClass();
            Map<String, String> map = c070n.LIZLLL;
            LiveFollowScene liveFollowScene = LiveFollowScene.REPLAY_USER_INFO;
            HashMap map2 = new HashMap();
            str.toString();
            map2.put("to_user_id", str);
            map2.put("vs_click_relation_type", str3);
            map2.put("vs_follow_position", str2);
            if (map != null) {
                map2.putAll(map);
            }
            C1721806hx.LIZ(dataCenter).LIZLLL("unfollow", map2, new Object[0]);
            if (activity != null) {
                observableError = C1696306dq.LIZ().LJIIIIZZ(str, activity, liveFollowScene).compose(new C2397161Ilz(C1706506fU.LIZ().LJJ(), Collections.singletonMap("author_id", str)));
                if (!C1696306dq.LIZ().isLogin()) {
                    observableError = C1696306dq.LIZ().LIZLLL(activity, C1696306dq.LIZ().LJIIJJI(), "replay", "follow", C1696306dq.LIZ().LJII(), null, 0).flatMap(new AFunctionS439S0100000_3(observableError, 0));
                }
            } else {
                observableError = Observable.error(new IllegalArgumentException("activity or user id is null"));
            }
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableError.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(c070r, 653), new AConsumerS91S0100000_3(c070r, 654));
        }
    }
}
