package X;

import com.bytedance.android.livesdk.message.model.OpenGameOpenRewardMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATU implements InterfaceC1466170o9E<C1389905Pi>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
    }

    public C0ATU(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = messageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        this.a.addMessageListener(MessageType.OPEN_GAME_OPEN_REWARD_MESSAGE.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        InterfaceC1466190o9G interfaceC1466190o9G;
        Intrinsics.checkNotNullParameter(message, "message");
        if ((message instanceof OpenGameOpenRewardMessage) && (interfaceC1466190o9G = this.b) != null) {
            OpenGameOpenRewardMessage openGameOpenRewardMessage = (OpenGameOpenRewardMessage) message;
            interfaceC1466190o9G.LIZ(new C1389905Pi(openGameOpenRewardMessage.c, openGameOpenRewardMessage.d, openGameOpenRewardMessage.e, openGameOpenRewardMessage.a, openGameOpenRewardMessage.b, openGameOpenRewardMessage.f));
        }
    }
}
