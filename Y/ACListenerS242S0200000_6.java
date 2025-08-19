package Y;

import X.C0BGK;
import X.C0BGL;
import X.C0BPA;
import X.C0BTH;
import X.C0C57;
import X.C0C58;
import X.C0C5J;
import X.C0C7H;
import X.C0C8G;
import X.C0WW3;
import X.C1366480lYR;
import X.C1441520nVT;
import X.C1862607Bd;
import X.C21244117y8;
import X.C293090BUa;
import X.C299410Bhg;
import X.C299980Bib;
import X.C299990Bic;
import X.C300230Bj0;
import X.C301640BlH;
import X.C301660BlJ;
import X.C304780BqL;
import X.C304880BqV;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310470BzW;
import X.InterfaceC1445080nbD;
import X.InterfaceC1774330wAG;
import X.InterfaceC292990BTq;
import X.InterfaceC299080Bh9;
import X.InterfaceC313180C9h;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeManageDialog;
import com.bytedance.android.live.broadcast.preview.subbroadcast.ConfirmConnectDialog;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForAudience;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.livelink.api.guestlink.model.ChannelFinishReason;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.dialog.KeyWordReplyDeleteDialog;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackMob$mobDraftFeedbackPopupClick$1;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ACListenerS242S0200000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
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
            case 30:
                onClick$30(this, dialogInterface, i);
                break;
            case 31:
                onClick$31(this, dialogInterface, i);
                break;
            case 32:
                onClick$32(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS242S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    public static final void onClick$15(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        ((C304780BqL) aCListenerS242S0200000_6.l0).Kg((HashMap) aCListenerS242S0200000_6.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$10(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        c304780BqL.c.pp((HashMap) aCListenerS242S0200000_6.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$16(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((InteractAudienceGuestWidget) aCListenerS242S0200000_6.l0).f5873J = (Runnable) aCListenerS242S0200000_6.l1;
        C0C58.LJIIL().LJJIJ = "";
        ((InteractAudienceGuestWidget) aCListenerS242S0200000_6.l0).gd("leave_normally");
    }

    public static final void onClick$21(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        InterfaceC292990BTq interfaceC292990BTq = (InterfaceC292990BTq) aCListenerS242S0200000_6.l0;
        if (interfaceC292990BTq != null) {
            interfaceC292990BTq.LIZIZ();
        }
        Function0 function0 = (Function0) aCListenerS242S0200000_6.l1;
        InterfaceC292990BTq interfaceC292990BTq2 = (InterfaceC292990BTq) aCListenerS242S0200000_6.l0;
        function0.invoke();
        if (interfaceC292990BTq2 != null) {
            interfaceC292990BTq2.LIZJ();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$22(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LinkPkInteractAudienceGuestWidget) aCListenerS242S0200000_6.l0).F = (Runnable) aCListenerS242S0200000_6.l1;
        C0C58.LJIIL().LJJIJ = "";
        ((LinkPkInteractAudienceGuestWidget) aCListenerS242S0200000_6.l0).gd("leave_normally");
    }

    public static final void onClick$24(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C0C5J c0c5j = (C0C5J) aCListenerS242S0200000_6.l0;
        c0c5j.dataCenter.lambda$put$1("data_gift_message_board_linkmic_event", (C300230Bj0) aCListenerS242S0200000_6.l1);
        c0c5j.i.LJLJI("");
        dialogInterface.dismiss();
    }

    public static final void onClick$25(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C0C5J c0c5j = (C0C5J) aCListenerS242S0200000_6.l0;
        c0c5j.dataCenter.lambda$put$1("data_gift_message_board_linkmic_event", (C300230Bj0) aCListenerS242S0200000_6.l1);
        c0c5j.i.LJLILLLLZI();
        dialogInterface.dismiss();
    }

    public static final void onClick$30(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS242S0200000_6.l0).invoke();
        if (((Activity) aCListenerS242S0200000_6.l1).isFinishing()) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$6(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aCListenerS242S0200000_6.l1;
        c304780BqL.getClass();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "LiveBroadcastFragment");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        c304780BqL.c.pp((HashMap) aCListenerS242S0200000_6.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        ((C304780BqL) aCListenerS242S0200000_6.l0).Kg((HashMap) aCListenerS242S0200000_6.l1);
        C1441520nVT.LJIIJ("cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aCListenerS242S0200000_6.l1;
        c304780BqL.getClass();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "task_ending_blocking_close_room");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        Activity activityCastActivity = LiveWindowController.castActivity((Context) aCListenerS242S0200000_6.l0);
        if (activityCastActivity != null) {
            Context context = (Context) aCListenerS242S0200000_6.l0;
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activityCastActivity).LIZ(new InterfaceC1774330wAG() { // from class: X.0BlD
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("permission denied: ");
                    sb.append(permissions);
                    ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("permission granted: ");
                    sb.append(permissions);
                    ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
                }
            }, C301660BlJ.LIZ, C301660BlJ.LIZIZ(LiveMode.VIDEO, context));
        }
        TokenCert tokenCert = C301660BlJ.LIZ;
        C301660BlJ.LJ((Context) aCListenerS242S0200000_6.l0, LiveMode.VIDEO, 1);
        dialogInterface.dismiss();
        ((ConfirmConnectDialog) aCListenerS242S0200000_6.l1).canShowPermissionToast = false;
    }

    public static final void onClick$11(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aCListenerS242S0200000_6.l1;
        c304780BqL.getClass();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "float_close_room_dialog");
        C304880BqV.LIZ(0, c304780BqL.f1424t, "broadcast_window_close_live", "");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$12(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aCListenerS242S0200000_6.l1;
        C304880BqV.LIZ(0, c304780BqL.f1424t, "broadcast_window_close_live", "");
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LLJJIJI();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "mutil_anchor_link_dialog");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$13(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aCListenerS242S0200000_6.l1;
        c304780BqL.getClass();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "pk_room_dialog");
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().W2(true);
        C304880BqV.LIZ(0, c304780BqL.f1424t, "broadcast_window_close_live", "");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$14(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap map = (HashMap) aCListenerS242S0200000_6.l1;
        DataCenter dataCenter = c304780BqL.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_voice_chat_room_close_page", "close");
        }
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "anchor_support_close_room_dialog");
        c304780BqL.Lg(1, map);
        dialogInterface.dismiss();
    }

    public static final void onClick$19(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((MultiLinkVideoTalkRoomGuestWidget) aCListenerS242S0200000_6.l0).ik((Runnable) aCListenerS242S0200000_6.l1);
        ((MultiLinkVideoTalkRoomGuestWidget) aCListenerS242S0200000_6.l0).dk(true);
        ((MultiLinkVideoTalkRoomGuestWidget) aCListenerS242S0200000_6.l0).gd("leave_normally");
        ((MultiLinkVideoTalkRoomGuestWidget) aCListenerS242S0200000_6.l0).dk(true);
    }

    public static final void onClick$2(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        String strLIZ;
        TokenCert tokenCert = C301660BlJ.LIZ;
        Context context = (Context) aCListenerS242S0200000_6.l0;
        LiveMode liveMode = LiveMode.VIDEO;
        C301660BlJ.LJ(context, liveMode, 0);
        dialogInterface.dismiss();
        if (((ConfirmConnectDialog) aCListenerS242S0200000_6.l1).canShowPermissionToast && (strLIZ = C301660BlJ.LIZ(liveMode, (Context) aCListenerS242S0200000_6.l0)) != null) {
            ToastUtil.centerToast(strLIZ);
        }
        ((ConfirmConnectDialog) aCListenerS242S0200000_6.l1).canShowPermissionToast = false;
    }

    public static final void onClick$20(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        IRoom room = ((BaseDynamicEmojiDialog) aCListenerS242S0200000_6.l0).getRoom();
        if (room != null) {
            ((ChatMatchViewModel) aCListenerS242S0200000_6.l1).fl1(0, room, false);
        }
        ((ChatMatchViewModel) aCListenerS242S0200000_6.l1).dl1(false);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((BaseDynamicEmojiDialog) aCListenerS242S0200000_6.l0).dismiss();
    }

    public static final void onClick$26(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ALogger.i("voice_chat", "interceptCloseRoom");
        dialog.dismiss();
        MultiLinkVoiceChatRoomGuestWidget multiLinkVoiceChatRoomGuestWidget = (MultiLinkVoiceChatRoomGuestWidget) aCListenerS242S0200000_6.l0;
        multiLinkVoiceChatRoomGuestWidget.G2 = (Runnable) aCListenerS242S0200000_6.l1;
        multiLinkVoiceChatRoomGuestWidget.FK0();
        InterfaceC313180C9h interfaceC313180C9hGh = ((MultiLinkVoiceChatRoomGuestWidget) aCListenerS242S0200000_6.l0).Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LIZLLL("leave_normally", true);
        }
        C0C7H.LJIIJ().LJII.removeObservers((MultiLinkVoiceChatRoomGuestWidget) aCListenerS242S0200000_6.l0);
    }

    public static final void onClick$27(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialog, int i) {
        InterfaceC313180C9h interfaceC313180C9hGh;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ALogger.i("voice_chat", "interceptCloseRoom");
        dialog.dismiss();
        KtvRoomGuestWidget ktvRoomGuestWidget = (KtvRoomGuestWidget) aCListenerS242S0200000_6.l0;
        ktvRoomGuestWidget.C2 = (Runnable) aCListenerS242S0200000_6.l1;
        ktvRoomGuestWidget.FK0();
        C0C8G c0c8gMh = ((KtvRoomGuestWidget) aCListenerS242S0200000_6.l0).Mh();
        if (c0c8gMh != null && (interfaceC313180C9hGh = c0c8gMh.Gh()) != null) {
            interfaceC313180C9hGh.LIZLLL("leave_normally", true);
        }
        C0C7H.LJIIJ().LJII.removeObservers((KtvRoomGuestWidget) aCListenerS242S0200000_6.l0);
    }

    public static final void onClick$28(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ALogger.i("voice_chat", "interceptCloseRoom");
        dialog.dismiss();
        RealTimeChorusGuestWidget realTimeChorusGuestWidget = (RealTimeChorusGuestWidget) aCListenerS242S0200000_6.l0;
        realTimeChorusGuestWidget.C2 = (Runnable) aCListenerS242S0200000_6.l1;
        InterfaceC313180C9h interfaceC313180C9hGh = realTimeChorusGuestWidget.Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LIZLLL("leave_normally", true);
        }
        C0C7H.LJIIJ().LJII.removeObservers((RealTimeChorusGuestWidget) aCListenerS242S0200000_6.l0);
    }

    public static final void onClick$29(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        int i2;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        C0BGL c0bgl = (C0BGL) ((LinkedHashMap) ((C0BGK) aCListenerS242S0200000_6.l0).LIZ).get(Integer.valueOf(i));
        if (c0bgl != null) {
            i2 = c0bgl.LIZ;
        } else {
            i2 = -1;
        }
        Function0<Unit> function0 = ((C1366480lYR) ((List) aCListenerS242S0200000_6.l1).get(i2)).LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$31(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        CreativeMonitorExperiment.LJII("draft_feedback_popup_click", new DraftFeedbackMob$mobDraftFeedbackPopupClick$1(((Set) aCListenerS242S0200000_6.l0).size(), true));
        String str = DraftFeedbackHelper.LIZ;
        DraftFeedbackHelper.LIZIZ((FragmentActivity) aCListenerS242S0200000_6.l1, (Set) aCListenerS242S0200000_6.l0, null);
    }

    public static final void onClick$4(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        String strLIZ;
        StartLiveScene startLiveScene;
        InterfaceC1445080nbD interfaceC1445080nbD = ((C301640BlH) aCListenerS242S0200000_6.l0).f;
        LiveMode liveModeLIZLLL = null;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null) {
            liveModeLIZLLL = startLiveScene.LIZLLL();
        }
        TokenCert tokenCert = C301660BlJ.LIZ;
        C301660BlJ.LJ((Activity) aCListenerS242S0200000_6.l1, liveModeLIZLLL, 0);
        dialogInterface.dismiss();
        C301640BlH c301640BlH = (C301640BlH) aCListenerS242S0200000_6.l0;
        if (c301640BlH.f1421t && (strLIZ = C301660BlJ.LIZ(liveModeLIZLLL, c301640BlH.context)) != null) {
            ToastUtil.centerToast(strLIZ);
        }
        ((C301640BlH) aCListenerS242S0200000_6.l0).f1421t = false;
    }

    public static final void onClick$5(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS242S0200000_6.l0;
        HashMap<String, String> map = (HashMap) aCListenerS242S0200000_6.l1;
        c304780BqL.getClass();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "zero_link_close_room_dialog");
        C304880BqV.LIZ(0, c304780BqL.f1424t, "broadcast_window_close_live", "");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$23(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        long fromRoomId;
        C0C57 c0c57 = (C0C57) aCListenerS242S0200000_6.l0;
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) aCListenerS242S0200000_6.l1;
        c0c57.getClass();
        dialogInterface.dismiss();
        if (C299980Bib.Zk1() != null) {
            C299980Bib.Zk1().getClass();
            C299980Bib.d.getClass();
            C299410Bhg c299410BhgLIZIZ = C299990Bic.LIZIZ();
            if (c299410BhgLIZIZ != null && c299410BhgLIZIZ.LIZJ) {
                ALogger.i("LinkControlPresenter", "handleConfirmUnsilenceMessage return, cause: guestLink");
                ToastUtil.centerToast(R.string.__res_0x7f1199ec);
                return;
            }
        }
        if (iLinkerMessageBridge.getLinkerConfirmUnsilenceContent() != null) {
            fromRoomId = iLinkerMessageBridge.getLinkerConfirmUnsilenceContent().getFromRoomId();
        } else {
            fromRoomId = 0;
        }
        c0c57.LLFFF(fromRoomId, ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
    }

    public static final void onClick$3(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        StartLiveScene startLiveScene;
        InterfaceC1445080nbD interfaceC1445080nbD = ((C301640BlH) aCListenerS242S0200000_6.l0).f;
        LiveMode liveModeLIZLLL = null;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null) {
            liveModeLIZLLL = startLiveScene.LIZLLL();
        }
        Activity activity = (Activity) aCListenerS242S0200000_6.l1;
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activity).LIZ(new InterfaceC1774330wAG() { // from class: X.0BlE
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission denied: ");
                sb.append(permissions);
                ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission granted: ");
                sb.append(permissions);
                ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
            }
        }, C301660BlJ.LIZ, C301660BlJ.LIZIZ(liveModeLIZLLL, (Activity) aCListenerS242S0200000_6.l1));
        C301660BlJ.LJ((Activity) aCListenerS242S0200000_6.l1, liveModeLIZLLL, 1);
        dialogInterface.dismiss();
        ((C301640BlH) aCListenerS242S0200000_6.l0).f1421t = false;
    }

    public static final void onClick$32(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        C0BGL c0bgl = (C0BGL) ((LinkedHashMap) ((C0BGK) aCListenerS242S0200000_6.l0).LIZ).get(Integer.valueOf(i));
        if (c0bgl != null && c0bgl.LIZ == 5) {
            C0BPA c0bpa = (C0BPA) aCListenerS242S0200000_6.l1;
            c0bpa.getClass();
            Context context = c0bpa.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            KeyWordReplyDeleteDialog keyWordReplyDeleteDialog = new KeyWordReplyDeleteDialog(context);
            keyWordReplyDeleteDialog.setClickListener(new ACListenerS258S0200000_36(c0bpa, keyWordReplyDeleteDialog, 10));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(keyWordReplyDeleteDialog);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        Long lValueOf;
        String str;
        IVoiceLiveTheme theme = (IVoiceLiveTheme) aCListenerS242S0200000_6.l0;
        Intrinsics.checkNotNullParameter(theme, "theme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            lValueOf = Long.valueOf(currentRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("anchor_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("pic_uri", theme.getImageUri());
        linkedHashMap.put("template_id", String.valueOf(theme.getId()));
        if (lValueOf == null) {
            linkedHashMap.put("event_page", "live_take_page");
        } else {
            linkedHashMap.put("event_page", "live_take_detail");
        }
        int formatType = theme.getFormatType();
        if (formatType != 1) {
            if (formatType != 2) {
                str = "";
            } else {
                str = "dynamic";
            }
        } else {
            str = "static";
        }
        linkedHashMap.put("pic_type", str);
        C310470BzW.LIZJ(linkedHashMap);
        C0BTH.LIZ.getClass();
        C0BTH.LJ(linkedHashMap);
        if (lValueOf == null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_delect_success", linkedHashMap, new Object[0]);
        } else {
            linkedHashMap.put("room_id", lValueOf.toString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_delect_success", linkedHashMap, IRoom.class);
        }
        ((VoiceLiveThemeManageDialog) aCListenerS242S0200000_6.l1).realDeleteTheme((IVoiceLiveTheme) aCListenerS242S0200000_6.l0);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$17(ACListenerS242S0200000_6 aCListenerS242S0200000_6, DialogInterface dialogInterface, int i) {
        String str;
        String requestSource;
        ALogger.i("GuestLinkMainPageDialogForAudience", "click finishChannel, positive button");
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS242S0200000_6.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = ((GuestLinkMainPageDialogForAudience) aCListenerS242S0200000_6.l1).currentChannelInfo();
        if (iGuestLinkChannelInfoCurrentChannelInfo != null) {
            GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience = (GuestLinkMainPageDialogForAudience) aCListenerS242S0200000_6.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishChannel, channelId: ");
            sb.append(iGuestLinkChannelInfoCurrentChannelInfo.d);
            ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
            long jLIZJ = (TimeUtil.LIZJ() - iGuestLinkChannelInfoCurrentChannelInfo.h) / 1000;
            C293090BUa.LJFF(false, iGuestLinkChannelInfoCurrentChannelInfo, "double_end", Long.valueOf(jLIZJ));
            if (C309430Bxq.LJJI()) {
                str = "anchor";
            } else {
                str = "admin";
            }
            if (C309430Bxq.LJJI()) {
                requestSource = ChannelFinishReason.ANCHOR.getRequestSource();
            } else {
                requestSource = ChannelFinishReason.ADMIN.getRequestSource();
            }
            C293090BUa.LJ(false, iGuestLinkChannelInfoCurrentChannelInfo, str, jLIZJ);
            InterfaceC299080Bh9 mLinkService = guestLinkMainPageDialogForAudience.getMLinkService();
            if (mLinkService != null) {
                mLinkService.LJIIL(C309430Bxq.LJJJJZ(), iGuestLinkChannelInfoCurrentChannelInfo.d, requestSource, requestSource);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("click finishChannel, isAnchor: ");
            sb2.append(C309430Bxq.LJJI());
            sb2.append(", isAdmin: ");
            sb2.append(C1862607Bd.LIZ(guestLinkMainPageDialogForAudience.mDataCenter));
            ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb2));
            if (C309430Bxq.LJJI() || C1862607Bd.LIZ(guestLinkMainPageDialogForAudience.mDataCenter)) {
                guestLinkMainPageDialogForAudience.dismiss();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$18(Y.ACListenerS242S0200000_6 r11, android.content.DialogInterface r12, int r13) throws org.json.JSONException {
        /*
            java.lang.String r1 = "GuestLinkMainPageDialogForLinker"
            java.lang.String r0 = "click finishChannel, positive button"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            java.lang.Object r0 = r11.l0
            com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker r0 = (com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker) r0
            com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo r8 = r0.currentChannelInfo()
            if (r8 == 0) goto L5e
            long r1 = com.bytedance.android.livesdk.utils.TimeUtil.LIZJ()
            long r3 = r8.h
            long r1 = r1 - r3
            r0 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r0
            long r1 = r1 / r3
            java.lang.String r3 = "double_end"
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            r7 = 1
            X.C293090BUa.LJFF(r7, r8, r3, r0)
            java.util.List<com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser> r0 = r8.b
            r6 = 0
            if (r0 == 0) goto Led
            java.util.Iterator r5 = r0.iterator()
        L2f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r4 = r5.next()
            r0 = r4
            com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser r0 = (com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.b
            if (r0 == 0) goto Lea
            java.lang.String r3 = r0.getIdString()
        L44:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L2f
            r6 = r4
        L4f:
            com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser r6 = (com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser) r6
            if (r6 == 0) goto Led
            boolean r0 = r6.LIZ()
            if (r0 != r7) goto Led
            java.lang.String r0 = "audience"
        L5b:
            X.C293090BUa.LJ(r7, r8, r0, r1)
        L5e:
            java.lang.Object r0 = r11.l1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            android.app.Dialog r0 = (android.app.Dialog) r0
            if (r0 == 0) goto L6b
            r0.dismiss()
        L6b:
            java.lang.Object r0 = r11.l0
            com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker r0 = (com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker) r0
            com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo r0 = r0.getChannelInfo()
            java.lang.String r6 = ""
            if (r0 == 0) goto L83
            long r0 = r0.d
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r5 = r0.toString()
            if (r5 != 0) goto L84
        L83:
            r5 = r6
        L84:
            long r0 = X.C309430Bxq.LJJJJZ()
            java.lang.String r4 = java.lang.String.valueOf(r0)
            com.bytedance.android.live.livelink.api.guestlink.model.ChannelFinishReason r3 = com.bytedance.android.live.livelink.api.guestlink.model.ChannelFinishReason.LINKER
            java.lang.String r2 = r3.getRequestSource()
            java.lang.String r0 = "roomId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r0 = "channel_id"
            r9.put(r0, r5)
            java.lang.String r0 = "room_id"
            r9.put(r0, r4)
            java.lang.String r0 = "error"
            r9.put(r0, r6)
            r9.put(r1, r2)
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness r4 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness.GuestLink
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent r5 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent.GuestLinkerLink
            java.lang.String r6 = "guest_link_channel_finish_api_call"
            r7 = 0
            r8 = 0
            r10 = 88
            X.C936650aNA.LIZIZ(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r11.l0
            com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker r0 = (com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker) r0
            X.0Bh9 r4 = r0.getMLinkService()
            if (r4 == 0) goto Le6
            long r5 = X.C309430Bxq.LJJJJZ()
            java.lang.Object r0 = r11.l0
            com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker r0 = (com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker) r0
            com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo r0 = r0.currentChannelInfo()
            if (r0 == 0) goto Le7
            long r7 = r0.d
        Lda:
            java.lang.String r9 = r3.getRequestSource()
            java.lang.String r10 = r3.getRequestSource()
            r11 = 1
            r4.LJI(r5, r7, r9, r10, r11)
        Le6:
            return
        Le7:
            r7 = 0
            goto Lda
        Lea:
            r3 = r6
            goto L44
        Led:
            java.lang.String r0 = "user"
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS242S0200000_6.onClick$18(Y.ACListenerS242S0200000_6, android.content.DialogInterface, int):void");
    }
}
