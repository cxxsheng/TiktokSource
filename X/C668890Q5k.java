package X;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.message.model.RoomTextBg;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Q5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668890Q5k {
    public static final /* synthetic */ int LJFF = 0;
    public final RadioTextBoardView LIZ;
    public final int LIZIZ;
    public final DataCenter LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final boolean LIZIZ() {
        boolean zLIZLLL;
        int i = this.LIZIZ;
        if (i == 0) {
            zLIZLLL = C668970Q5s.LIZJ();
        } else {
            if (!C666900Pz3.LIZ(i)) {
                return false;
            }
            zLIZLLL = C668970Q5s.LIZLLL();
        }
        if (!zLIZLLL) {
            return false;
        }
        if (!C666900Pz3.LIZ(this.LIZIZ) && this.LIZIZ != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(IRoomTextBgMessage iRoomTextBgMessage) {
        if (iRoomTextBgMessage != null && iRoomTextBgMessage.getPlaceholder() == 1 && iRoomTextBgMessage.getTextBg() != null) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(IRoomTextBgMessage iRoomTextBgMessage) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        String anchorId;
        IRoom value;
        String idStr;
        IRoom value2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        if (LIZIZ() && iRoomTextBgMessage != null) {
            if (LIZJ(iRoomTextBgMessage)) {
                this.LIZLLL = true;
                RadioTextBoardView radioTextBoardView = this.LIZ;
                if (radioTextBoardView != null && radioTextBoardView.getVisibility() == 8 && this.LIZIZ == 0 && this.LIZJ != null) {
                    int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b0a);
                    if (C668970Q5s.LJ()) {
                        iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b0b);
                    }
                    C1593530rSe.A.getClass();
                    C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                    if (c1593530rSeLIZ != null && (interfaceC1162204ZtBl12 = c1593530rSeLIZ.bl1()) != null) {
                        interfaceC1162204ZtBl12.setValue(Integer.valueOf(iLJIIIIZZ));
                    }
                    this.LIZJ.lambda$put$1("cmd_live_audio_room_request_text_message_height_change", new C1587250rIW(false, true, "MultiLinkRadioMainSeatLayer show"));
                }
                if (this.LIZLLL) {
                    RadioTextBoardView radioTextBoardView2 = this.LIZ;
                    if (radioTextBoardView2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(radioTextBoardView2);
                    }
                    RadioTextBoardView radioTextBoardView3 = this.LIZ;
                    if (radioTextBoardView3 != null) {
                        radioTextBoardView3.f = -1;
                    }
                    if (this.LIZIZ == 0 && !this.LJ) {
                        this.LJ = true;
                        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                        HashMap map = new HashMap();
                        map.put("live_type", "voice_live");
                        map.put("function_type2", "live");
                        map.put("voice_mode", "head");
                        map.put("action_type", "show");
                        InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPsLJIIJ.getRoom();
                        String str = "0";
                        if (room == null || (value2 = room.getValue()) == null || (anchorId = value2.getAnchorId()) == null) {
                            anchorId = "0";
                        }
                        map.put("anchor_id", anchorId);
                        InterfaceC1162204Zt<IRoom> room2 = interfaceC1591810rPsLJIIJ.getRoom();
                        if (room2 != null && (value = room2.getValue()) != null && (idStr = value.getIdStr()) != null) {
                            str = idStr;
                        }
                        map.put("room_id", str);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_live_text_show_play", map, new Object[0]);
                    }
                }
                RadioTextBoardView radioTextBoardView4 = this.LIZ;
                if (radioTextBoardView4 != null) {
                    RoomTextBg textBg = iRoomTextBgMessage.getTextBg();
                    Intrinsics.checkNotNull(textBg);
                    radioTextBoardView4.H1(C259990A0s.LIZ(textBg));
                    return;
                }
                return;
            }
            RadioTextBoardView radioTextBoardView5 = this.LIZ;
            if (radioTextBoardView5 != null && radioTextBoardView5.getVisibility() == 0 && this.LIZIZ == 0 && this.LIZJ != null) {
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtBl1 = c1593530rSeLIZ2.bl1()) != null) {
                    interfaceC1162204ZtBl1.setValue(0);
                }
                this.LIZJ.lambda$put$1("cmd_live_audio_room_request_text_message_height_change", new C1587250rIW(false, true, "MultiLinkRadioMainSeatLayer gone"));
            }
            this.LIZLLL = false;
            RadioTextBoardView radioTextBoardView6 = this.LIZ;
            if (radioTextBoardView6 != null) {
                radioTextBoardView6.E1();
                radioTextBoardView6.g = null;
            }
            RadioTextBoardView radioTextBoardView7 = this.LIZ;
            if (radioTextBoardView7 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(radioTextBoardView7);
        }
    }

    public final void LIZ(final int i, final IRoomTextBgMessage iRoomTextBgMessage) {
        final RadioTextBoardView radioTextBoardView = this.LIZ;
        if (radioTextBoardView != null) {
            TimonTransmit.android_view_View_post(radioTextBoardView, new Runnable() { // from class: X.0Q5l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.LayoutParams layoutParams = radioTextBoardView.getLayoutParams();
                    if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(12) + i;
                    }
                    this.LIZLLL(iRoomTextBgMessage);
                }
            });
        }
    }

    public C668890Q5k(RadioTextBoardView radioTextBoardView, int i, DataCenter dataCenter) {
        this.LIZ = radioTextBoardView;
        this.LIZIZ = i;
        this.LIZJ = dataCenter;
    }
}
