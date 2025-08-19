package Y;

import X.C1486800ogV;
import X.C15979067i;
import X.C1639270seQ;
import X.C20893716ii;
import X.C20901916k2;
import X.C20903816kL;
import X.C20962016tj;
import X.C20990616yL;
import X.C210200177j;
import X.C21047817Ib;
import X.C21052017Jr;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20961816th;
import X.InterfaceC21050717Je;
import X.InterfaceC21050917Jg;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorWidget;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACListenerS26S1300000_43 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS26S1300000_43 aCListenerS26S1300000_43, DialogInterface dialogInterface, int i) {
        InterfaceC21050717Je linkOutManager;
        String idString;
        String secUid;
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget = (MediaMultiLinkAnchorWidget) aCListenerS26S1300000_43.l1;
        AnchorLinkUser anchorLinkUser = (AnchorLinkUser) aCListenerS26S1300000_43.l2;
        String str = aCListenerS26S1300000_43.s0;
        LinkerKickOutContent.KickOutSource kickOutSource = (LinkerKickOutContent.KickOutSource) aCListenerS26S1300000_43.l3;
        mediaMultiLinkAnchorWidget.getClass();
        if (C21047817Ib.LJI() <= 2) {
            ALogger.e("MediaLinkTracer", "drop kick out operation for window count no more than 2");
        } else if (anchorLinkUser == null) {
            ALogger.e("MediaLinkTracer", "drop kick out operation for info null");
        } else {
            InterfaceC21050917Jg.W3.getClass();
            InterfaceC21050917Jg interfaceC21050917JgLIZ = C21052017Jr.LIZ();
            if (interfaceC21050917JgLIZ != null && (linkOutManager = interfaceC21050917JgLIZ.getLinkOutManager()) != null) {
                MediaMultiAnchorLinkContext.o.getClass();
                long jLIZ = C20893716ii.LIZ();
                User user = anchorLinkUser.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                User user2 = anchorLinkUser.getUser();
                if (user2 == null || (secUid = user2.getSecUid()) == null) {
                    secUid = "";
                }
                linkOutManager.LJ(new C20990616yL(17, jLIZ, idString, secUid, str, kickOutSource, 64));
            }
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS26S1300000_43 aCListenerS26S1300000_43, DialogInterface dialog, int i) {
        IRoom iRoomK6;
        long jLIZJ;
        C210200177j c210200177j = (C210200177j) aCListenerS26S1300000_43.l1;
        IRoom iRoom = (IRoom) aCListenerS26S1300000_43.l2;
        IRivalExtraInfo iRivalExtraInfo = (IRivalExtraInfo) aCListenerS26S1300000_43.l3;
        String str = aCListenerS26S1300000_43.s0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        } else {
            iRoomK6 = null;
        }
        if (!c210200177j.e.getLinkUserCenter().LJFF().isEmpty()) {
            IBaseUser iBaseUser = c210200177j.e.getLinkUserCenter().LJFF().get(0);
            if (iRoomK6 != null) {
                InterfaceC20961816th interfaceC20961816thB9 = c210200177j.e.B9();
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                interfaceC20961816thB9.LJFF(new C20962016tj(jLIZJ, iBaseUser.getLiveRoomId(), 7, C1639270seQ.LIZ(iBaseUser), iBaseUser.getSecUid(), "cancel_for_invite", "", 1), null);
            }
        }
        c210200177j.j.iG(iRoom, c210200177j.d, iRivalExtraInfo, c210200177j.i, str);
        dialog.dismiss();
    }

    public ACListenerS26S1300000_43(MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget, AnchorLinkUser anchorLinkUser, LinkerKickOutContent.KickOutSource kickOutSource, int i) {
        this.$t = i;
        this.l1 = mediaMultiLinkAnchorWidget;
        this.l2 = anchorLinkUser;
        this.s0 = "MultiMicPanel";
        this.l3 = kickOutSource;
    }

    public ACListenerS26S1300000_43(C210200177j c210200177j, IRoom iRoom, IRivalExtraInfo iRivalExtraInfo, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = c210200177j;
        this.l2 = iRoom;
        this.l3 = iRivalExtraInfo;
        this.s0 = str;
    }
}
