package X;

import com.bytedance.android.livesdk.message.model.OpenGamePerfFinishMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATY implements InterfaceC1466170o9E<C0AZH>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
    }

    public C0ATY(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = messageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        this.a.addMessageListener(MessageType.OPEN_GAME_PERFORMANCE_FINISH_MESSAGE.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        InterfaceC1466190o9G interfaceC1466190o9G;
        Intrinsics.checkNotNullParameter(message, "message");
        if ((message instanceof OpenGamePerfFinishMessage) && (interfaceC1466190o9G = this.b) != null) {
            OpenGamePerfFinishMessage openGamePerfFinishMessage = (OpenGamePerfFinishMessage) message;
            interfaceC1466190o9G.LIZ(new C0AZH(openGamePerfFinishMessage.a, openGamePerfFinishMessage.b));
        }
    }
}
