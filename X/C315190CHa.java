package X;

import com.bytedance.android.live.base.model.message.ILinkMicFriendOnlineMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* renamed from: X.0CHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315190CHa extends C0CHR implements OnMessageListener {
    @Override // X.C0CHV
    public final void LIZIZ() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 272));
        }
    }

    @Override // X.C0CHV
    public final void detach() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 273));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ILinkMicFriendOnlineMessage) {
            ALogger.d("ttlive_link", "receive ILinkMicFriendOnlineMessage.");
            boolean z = C0BST.LIZ;
            if (((Boolean) C0Q6W.S2.getValue(null, C0Q6W.LIZ[432])).booleanValue()) {
                ILinkMicFriendOnlineMessage iLinkMicFriendOnlineMessage = (ILinkMicFriendOnlineMessage) iMessage;
                LIZ().LJIILIIL(new C662760PsN(iLinkMicFriendOnlineMessage.getFriend(), iLinkMicFriendOnlineMessage.isIsInRoom()));
            }
        }
    }
}
