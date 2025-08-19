package X;

import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DG4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DG4 implements WsDataReceiveListener {
    public final int a;
    public final int b;

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
        if (wsChannelMsg.getService() == this.a && wsChannelMsg.getMethod() == this.b) {
            C1DG0 c1dg0 = new C1DG0(wsChannelMsg.getChannelId());
            c1dg0.LIZJ = wsChannelMsg.getLogId();
            c1dg0.LJ = wsChannelMsg.getMethod();
            c1dg0.LJIIIIZZ = wsChannelMsg.getSeqId();
            c1dg0.LIZLLL = wsChannelMsg.getService();
            c1dg0.LJI = wsChannelMsg.getPayloadType();
            c1dg0.LJII = wsChannelMsg.getPayloadEncoding();
            c1dg0.LJFF = wsChannelMsg.getPayload();
            c1dg0.LJIIIZ = wsChannelMsg.getReplayToComponentName();
            c1dg0.LJIIJ = 3;
            if (wsChannelMsg.getMsgHeaders() != null) {
                for (WsChannelMsg.MsgHeader msgHeader : wsChannelMsg.getMsgHeaders()) {
                    c1dg0.LIZ(msgHeader.getKey(), msgHeader.getValue());
                }
            }
            LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
            LiveWsMessage liveWsMessageLIZIZ = c1dg0.LIZIZ();
            Iterator<C1DG2> it = liveHostWsMessageBridgeLIZ.LIZJ.iterator();
            while (it.hasNext()) {
                C1DG2 next = it.next();
                if (next != null) {
                    next.LIZ(liveWsMessageLIZIZ);
                }
            }
        }
    }

    public C1DG4(int i, int i2) {
        this.a = BoeUtils.inst().isEnableBoe() ? i2 : i;
        BoeUtils.inst().isEnableBoe();
        this.b = 1;
    }
}
