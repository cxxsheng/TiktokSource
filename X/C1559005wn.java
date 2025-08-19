package X;

import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import java.util.HashMap;

/* renamed from: X.05wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1559005wn implements OnMessageListener, IStreamMessageListener {
    public InterfaceC1551405vZ a;
    public final DataCenter b;
    public IMessageManager c;
    public MessageStreamManager d;
    public final boolean e;

    public C1559005wn(DataCenter dataCenter) {
        this.b = dataCenter;
        this.e = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageListener
    public final void onConsumeMessage(IStreamMessage iStreamMessage) {
        InterfaceC1551405vZ interfaceC1551405vZ = this.a;
        if (interfaceC1551405vZ != null) {
            interfaceC1551405vZ.onControlMessage((ControlMessage) iStreamMessage);
            return;
        }
        HashMap map = new HashMap();
        map.put("action", Long.valueOf(((ControlMessage) iStreamMessage).getAction()));
        C936910aNa.LJII("ttlive_control_message_status", 1, map);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1551405vZ interfaceC1551405vZ = this.a;
        if (interfaceC1551405vZ != null) {
            interfaceC1551405vZ.onControlMessage((ControlMessage) iMessage);
            return;
        }
        HashMap map = new HashMap();
        map.put("action", Long.valueOf(((ControlMessage) iMessage).getAction()));
        C936910aNa.LJII("ttlive_control_message_status", 1, map);
    }

    public final void LIZ(InterfaceC1551405vZ interfaceC1551405vZ) {
        this.a = interfaceC1551405vZ;
        this.c = (IMessageManager) this.b.get("data_message_manager");
        this.d = (MessageStreamManager) this.b.get("data_stream_message_manager");
        if (C1559105wo.LIZ.getValue().booleanValue() && !this.e) {
            MessageStreamManager messageStreamManager = this.d;
            if (messageStreamManager != null) {
                messageStreamManager.addMessageListener(MessageType.CONTROL.getIntType(), this);
                return;
            }
            return;
        }
        IMessageManager iMessageManager = this.c;
        if (iMessageManager == null) {
            return;
        }
        iMessageManager.addMessageListener(MessageType.CONTROL.getIntType(), this);
    }
}
