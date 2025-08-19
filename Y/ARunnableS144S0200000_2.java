package Y;

import X.C04IU;
import X.C04IX;
import X.C04JH;
import X.C04MS;
import X.C04QX;
import X.C07F3;
import X.C1114804Hn;
import X.C1116204Ib;
import X.C1116304Ic;
import X.C1121804Kf;
import X.C1122104Ki;
import X.C1461740o25;
import X.C1588460rKT;
import X.C2572909vw;
import X.C284470Ayg;
import X.C285720B1r;
import X.InterfaceC1117404In;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.room.log.EndLogHelper;
import com.bytedance.android.livesdk.floatview.PipFloatDialog;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.Pair;

/* loaded from: classes23.dex */
public class ARunnableS144S0200000_2 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$0(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        ((LivePlayFragment) aRunnableS144S0200000_2.l0).lambda$showInteractionFragment$61((Room) aRunnableS144S0200000_2.l1);
    }

    public static final void run$1(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        ((LivePlayFragment) aRunnableS144S0200000_2.l0).lambda$continueShowInteractionFragment$60((Room) aRunnableS144S0200000_2.l1);
    }

    public static final void run$2(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        ((LivePlayFragment) aRunnableS144S0200000_2.l0).lambda$tryJump2Other$114((C285720B1r) aRunnableS144S0200000_2.l1);
    }

    public static final void run$3(ARunnableS144S0200000_2 aRunnableS144S0200000_2) throws NumberFormatException {
        ((LivePlayFragment) aRunnableS144S0200000_2.l0).lambda$postOnViewModulePreparedAction$64((Room) aRunnableS144S0200000_2.l1);
    }

    public static final void run$4(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        ((LivePlayFragment) aRunnableS144S0200000_2.l0).lambda$tryDisposeRoomContextOnRoomExit$43(aRunnableS144S0200000_2.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$5(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((FrameLayout) aRunnableS144S0200000_2.l0, (View) aRunnableS144S0200000_2.l1);
    }

    public static final void run$7(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((FrameLayout) aRunnableS144S0200000_2.l0, (View) aRunnableS144S0200000_2.l1);
    }

    public static final void run$8(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        C1114804Hn c1114804Hn = (C1114804Hn) aRunnableS144S0200000_2.l0;
        Room room = (Room) aRunnableS144S0200000_2.l1;
        C04QX c04qx = ((C1121804Kf) c1114804Hn.a).LIZJ;
        if (c04qx != null) {
            c04qx.postOnViewModulePrepared(new ARunnableS144S0200000_2(c1114804Hn, room, 9));
        }
    }

    public static final void run$10(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        C1114804Hn c1114804Hn = (C1114804Hn) aRunnableS144S0200000_2.l0;
        Room room = (Room) aRunnableS144S0200000_2.l1;
        if (!c1114804Hn.d) {
            c1114804Hn.p.LIZ(new C1122104Ki(room));
            if (!C284470Ayg.LIZIZ()) {
                c1114804Hn.LJJ("complete_show_no_opt");
                return;
            }
            return;
        }
        ALogger.e("RoomInteracrionNode", "InteractionFragment is destoryed.");
    }

    public static final void run$11(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        IRoomEngine iRoomEngine;
        String str;
        C1116304Ic c1116304Ic = (C1116304Ic) aRunnableS144S0200000_2.l0;
        C285720B1r c285720B1r = (C285720B1r) aRunnableS144S0200000_2.l1;
        EndLogHelper.markEndMicAsync(6, ((C04MS) c1116304Ic.d.LJII).U3());
        if (!c1116304Ic.LJIILL(c285720B1r) && (iRoomEngine = c1116304Ic.b.LIZJ) != null) {
            EndReason.JUMP_TO_OTHER jump_to_other = EndReason.JUMP_TO_OTHER.INSTANCE;
            if (c285720B1r == null || (str = c285720B1r.LJIIIIZZ) == null) {
                str = "";
            }
            iRoomEngine.endRoomV2(jump_to_other, "key_jump_to_other_source", str);
        }
        InterfaceC1117404In interfaceC1117404In = c1116304Ic.b.LJII;
        if (interfaceC1117404In != null) {
            interfaceC1117404In.Y6(c285720B1r);
        }
    }

    public static final void run$9(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        C1114804Hn c1114804Hn = (C1114804Hn) aRunnableS144S0200000_2.l0;
        Room room = (Room) aRunnableS144S0200000_2.l1;
        IEnterRoomController iEnterRoomController = c1114804Hn.c.LIZLLL.LJIIZILJ;
        if (iEnterRoomController != null) {
            iEnterRoomController.firePendingMsgsAndStopCollecting();
        }
        if (room.getStatus() == 3) {
            ControlMessage controlMessageLIZ = C2572909vw.LIZ(c1114804Hn.c.LIZLLL.LJIIL);
            IMessageManager iMessageManagerLJ = C1461740o25.LJ(c1114804Hn.b.LJIIZILJ);
            if (iMessageManagerLJ != null) {
                C1588460rKT.LIZLLL(controlMessageLIZ, PSMessageAction.SYSTEM);
                iMessageManagerLJ.insertMessage(controlMessageLIZ, true);
            }
        }
        ((C04MS) c1114804Hn.b.LJII).U3().jB0();
        C04IU.LIZLLL(c1114804Hn.b).Im1().LIZLLL(((C04JH) c1114804Hn.b.LIZ(C04JH.class)).Fm());
        InterfaceC1117404In interfaceC1117404In = c1114804Hn.c.LJII;
        if (interfaceC1117404In != null) {
            interfaceC1117404In.oS(room);
        }
    }

    public static final void run$6(ARunnableS144S0200000_2 aRunnableS144S0200000_2) {
        C04IX c04ix = (C04IX) aRunnableS144S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aRunnableS144S0200000_2.l1;
        ILivePlayerClient iLivePlayerClient = c04ix.d.LIZLLL;
        if (iLivePlayerClient != null) {
            Pair<Integer, Integer> videoSize = iLivePlayerClient.getVideoSize();
            if (videoSize.getFirst().intValue() != 0 && videoSize.getSecond().intValue() != 0) {
                c04ix.d.LIZJ.resizeVideoView(UIUtils.getScreenWidth(c1116204Ib.LJIIJ), "onPipModeChange");
            }
        }
        View view = c1116204Ib.LJIIJJI;
        if (view != null) {
            UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp), 0);
        }
        PipFloatDialog pipFloatDialog = c04ix.g.LJIILL;
        if (pipFloatDialog != null) {
            View videoView = pipFloatDialog.getVideoView();
            if (videoView != null) {
                ViewParent parent = videoView.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, videoView);
                }
                if (videoView instanceof SurfaceView) {
                    ((IInteractService) ServiceManager.getService(IInteractService.class)).resetAnchorLinkmicSurfaceView((SurfaceView) videoView);
                } else {
                    c04ix.d.LIZJ.getPlayerView().addView(videoView);
                }
            }
            c04ix.g.LJIILL.dismiss();
            c04ix.g.LJIILL = null;
            C07F3.LIZLLL().LJFF();
        }
    }

    public ARunnableS144S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
