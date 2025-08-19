package Y;

import X.C0C5J;
import X.C0C8B;
import X.C274780Aj3;
import X.C304610Bq4;
import X.C313420CAf;
import X.InterfaceC292650BSi;
import X.InterfaceC309910Byc;
import android.content.DialogInterface;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class ACListenerS62S0101000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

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
        }
    }

    public ACListenerS62S0101000_6(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }

    public static final void onClick$3(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialogInterface, int i) {
        C0C5J c0c5j = (C0C5J) aCListenerS62S0101000_6.l0;
        int i2 = aCListenerS62S0101000_6.i1;
        c0c5j.getClass();
        if (i2 == 0 || i2 == 4) {
            c0c5j.i.LJLJJI(VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationBoth(c0c5j.j));
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        if (LinkPanelUtilKt.LIZIZ.LIZ()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.LLIIZ(aCListenerS62S0101000_6.i1, Integer.valueOf(((Ref.IntRef) aCListenerS62S0101000_6.l0).element), null);
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        }
        LinkPanelUtilKt.LJJIIZ(null, "confirm");
    }

    public static final void onClick$2(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialogInterface, int i) {
        C0C5J c0c5j = (C0C5J) aCListenerS62S0101000_6.l0;
        int i2 = aCListenerS62S0101000_6.i1;
        if (i2 == 0) {
            c0c5j.i.LJLILLLLZI();
        } else if (i2 == 9) {
            ((IInteractService) ServiceManager.getService(IInteractService.class)).switchScene(9, 5, "", Integer.valueOf(((Integer) c0c5j.dataCenter.get("data_room_audio_chat_ui_layout", (String) 21)).intValue()));
        } else {
            c0c5j.getClass();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (((MultiLinkVoiceChatRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            c304610Bq4.LIZIZ = Integer.valueOf(aCListenerS62S0101000_6.i1);
            ((MultiLinkVoiceChatRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
        dialog.dismiss();
    }

    public static final void onClick$5(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (((MultiLinkVoiceChatRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            c304610Bq4.LIZIZ = Integer.valueOf(aCListenerS62S0101000_6.i1);
            ((MultiLinkVoiceChatRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
    }

    public static final void onClick$6(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (((KtvRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            c304610Bq4.LIZIZ = Integer.valueOf(aCListenerS62S0101000_6.i1);
            ((KtvRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
        dialog.dismiss();
    }

    public static final void onClick$7(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (((KtvRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            c304610Bq4.LIZIZ = Integer.valueOf(aCListenerS62S0101000_6.i1);
            ((KtvRoomGuestWidget) aCListenerS62S0101000_6.l0).dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
    }

    public static final void onClick$8(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (((RealTimeChorusGuestWidget) aCListenerS62S0101000_6.l0).dataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            c304610Bq4.LIZIZ = Integer.valueOf(aCListenerS62S0101000_6.i1);
            ((RealTimeChorusGuestWidget) aCListenerS62S0101000_6.l0).dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
        dialog.dismiss();
    }

    public static final void onClick$9(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (((RealTimeChorusGuestWidget) aCListenerS62S0101000_6.l0).dataCenter != null) {
            C304610Bq4 c304610Bq4 = new C304610Bq4(5);
            c304610Bq4.LIZIZ = Integer.valueOf(aCListenerS62S0101000_6.i1);
            ((RealTimeChorusGuestWidget) aCListenerS62S0101000_6.l0).dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
    }

    public static final void onClick$1(ACListenerS62S0101000_6 aCListenerS62S0101000_6, DialogInterface dialogInterface, int i) {
        String str;
        HashMap map = new HashMap();
        map.put("live_type", "voice_live");
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS62S0101000_6.l0;
        if (LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "party";
        } else {
            str = "radio";
        }
        audioTalkSettingFragment.CV(str, "confirm", map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change_popup_click", map, C274780Aj3.class, IRoom.class);
        ((AudioTalkSettingFragment) aCListenerS62S0101000_6.l0).SV(5, 5, aCListenerS62S0101000_6.i1);
        dialogInterface.dismiss();
    }
}
