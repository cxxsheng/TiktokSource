package X;

import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q3T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3T extends C0Q89 implements OnMessageListener {
    @Override // X.C0Q8Q
    public final void detach() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this);
        }
    }

    @Override // X.C0Q8Q
    public final void LIZIZ() {
        boolean zLIZLLL;
        IWRDSMessageManager iWRDSMessageManager;
        int iLJJLIIIJLJLI = LJ().LJJLIIIJLJLI();
        if (iLJJLIIIJLJLI == 0) {
            zLIZLLL = C668970Q5s.LIZJ();
        } else if (!C666900Pz3.LIZ(iLJJLIIIJLJLI)) {
            return;
        } else {
            zLIZLLL = C668970Q5s.LIZLLL();
        }
        if (zLIZLLL) {
            MessageHub messageHub = LJ().getMessageHub();
            if ((messageHub instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) messageHub) != null) {
                iWRDSMessageManager.addWRDSMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this);
            }
        }
    }

    @Override // X.C0Q89
    public final void LJFF(InterfaceC666300Py5 proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = proxy;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof IRoomTextBgMessage) {
            LJ().LJJZZIII((IRoomTextBgMessage) iMessage);
        }
    }
}
