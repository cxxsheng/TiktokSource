package X;

import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DFC, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DFC implements C1DFZ {
    public final /* synthetic */ WsChannel LIZ;

    @Override // X.C1DFZ
    public final void LIZ() {
        this.LIZ.unregister();
    }

    @Override // X.C1DFZ
    public final boolean isConnected() {
        WsChannel wsChannel = this.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(wsChannel, "wsChannel");
        return wsChannel.isConnected();
    }

    public C1DFC(WsChannel wsChannel) {
        this.LIZ = wsChannel;
    }

    @Override // X.C1DFZ
    public final void LIZIZ(LiveWsMessage liveWsMessage) {
        WsChannelMsg.Builder builder = new WsChannelMsg.Builder(liveWsMessage.j);
        builder.setLogId(liveWsMessage.b);
        builder.setMethod(liveWsMessage.d);
        builder.setSeqId(liveWsMessage.a);
        builder.setService(liveWsMessage.c);
        builder.setPayloadType(liveWsMessage.g);
        builder.setPayloadEncoding(liveWsMessage.f);
        if (liveWsMessage.h == null) {
            liveWsMessage.h = new byte[1];
        }
        builder.setPayload(liveWsMessage.h);
        builder.setReplyComponentName(liveWsMessage.i);
        List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
        if (list != null) {
            for (LiveWsMessage.MsgHeader msgHeader : list) {
                Intrinsics.checkExpressionValueIsNotNull(msgHeader, "msgHeader");
                builder.addMsgHeader(msgHeader.a, msgHeader.b);
            }
        }
        this.LIZ.sendMsg(builder.build(), null);
    }
}
