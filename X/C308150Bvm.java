package X;

import com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* renamed from: X.0Bvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308150Bvm extends C0CHR implements OnMessageListener {
    @Override // X.C0CHV
    public final void LIZIZ() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 270));
        }
    }

    @Override // X.C0CHV
    public final void detach() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 271));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ILinkmicEnlargeGuestMessage) {
            ILinkmicEnlargeGuestMessage iLinkmicEnlargeGuestMessage = (ILinkmicEnlargeGuestMessage) iMessage;
            int msg_type = iLinkmicEnlargeGuestMessage.getMsg_type();
            EnlargeGuestInfo enlargeGuestInfo = null;
            if (msg_type == ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_TurnOn.ordinal()) {
                LinkmicEnlargeGuestTurnOnContent turn_on_content = iLinkmicEnlargeGuestMessage.getTurn_on_content();
                if (turn_on_content != null) {
                    enlargeGuestInfo = turn_on_content.getEnlargeGuestInfo();
                }
                LJFF(true, enlargeGuestInfo);
                return;
            }
            if (msg_type == ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_ChangeUser.ordinal()) {
                LinkmicEnlargeGuestChangeUserContent change_user_content = iLinkmicEnlargeGuestMessage.getChange_user_content();
                if (change_user_content != null) {
                    enlargeGuestInfo = change_user_content.getEnlargeGuestInfo();
                }
                LJFF(true, enlargeGuestInfo);
                return;
            }
            if (msg_type != ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_TurnOff.ordinal()) {
                return;
            }
            EnlargeGuestInfo enlargeGuestInfo2 = (EnlargeGuestInfo) C21248617yr.LIZLLL(EnlargeGuestInfo.class);
            enlargeGuestInfo2.setEnlargeGuestType(EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal());
            LJFF(false, enlargeGuestInfo2);
        }
    }

    public final void LJFF(boolean z, EnlargeGuestInfo enlargeGuestInfo) {
        Integer numValueOf;
        C664610PvM c664610PvMLJJLIIJ = LIZ().LJJLIIJ();
        EnlargeGuestInfo.EnlargeGuestType.Companion companion = EnlargeGuestInfo.EnlargeGuestType.Companion;
        if (enlargeGuestInfo != null) {
            numValueOf = Integer.valueOf(enlargeGuestInfo.getEnlargeGuestType());
        } else {
            numValueOf = null;
        }
        LIZ().LJJLL(C664610PvM.LIZ(c664610PvMLJJLIIJ, z, companion.getEnlargeGuestType(numValueOf), false, 4));
    }
}
