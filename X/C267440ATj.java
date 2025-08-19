package X;

import com.bytedance.android.livesdk.message.model.InteractControlMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267440ATj implements InterfaceC1466170o9E<C267450ATk>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public C267440ATj(IMessageManager iMessageManager) {
        this.a = iMessageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.INTERACT_OPEN_PLATFORM_CONTROL_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1466190o9G interfaceC1466190o9G;
        if ((iMessage instanceof InteractControlMessage) && (interfaceC1466190o9G = this.b) != null) {
            interfaceC1466190o9G.LIZ(new C267450ATk((InteractControlMessage) iMessage));
        }
    }
}
