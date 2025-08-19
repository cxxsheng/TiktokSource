package X;

import com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0Pz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666890Pz2 extends C0Q89 implements OnMessageListener {
    @Override // X.C0Q8Q
    public final void LIZIZ() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getIntType(), this);
        }
    }

    @Override // X.C0Q8Q
    public final void detach() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getIntType(), this);
        }
    }

    public final void LJI(boolean z) {
        LJ().LJJLL(C664610PvM.LIZ(LJ().LJJLIIJ(), z, null, false, 6));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ILinkmicEnlargeGuestMessage) {
            int msg_type = ((ILinkmicEnlargeGuestMessage) iMessage).getMsg_type();
            if (msg_type == ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_TurnOn.ordinal()) {
                LJI(true);
            } else if (msg_type == ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_ChangeUser.ordinal()) {
                LJI(true);
            } else {
                if (msg_type != ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_TurnOff.ordinal()) {
                    return;
                }
                LJI(false);
            }
        }
    }
}
