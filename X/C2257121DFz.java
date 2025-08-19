package X;

import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257121DFz implements WsDataReceiveListener {
    public static final C2257121DFz a = new C2257121DFz();
    public static final int b;
    public static final int c;

    static {
        int i;
        if (BoeUtils.inst().isEnableBoe()) {
            i = 20017;
        } else {
            i = 20029;
        }
        b = i;
        BoeUtils.inst().isEnableBoe();
        c = 1;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
        if (wsChannelMsg.getService() == b && wsChannelMsg.getMethod() == c) {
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
            Iterator<C1DG2> it = liveHostWsMessageBridgeLIZ.LIZIZ.iterator();
            while (it.hasNext()) {
                C1DG2 next = it.next();
                if (next != null) {
                    next.LIZ(liveWsMessageLIZIZ);
                }
            }
            C2257111DFy c2257111DFyLIZ = C2257111DFy.LIZ();
            C2256991DFm c2256991DFm = new C2256991DFm(wsChannelMsg.getChannelId());
            c2256991DFm.LIZJ = wsChannelMsg.getLogId();
            c2256991DFm.LJ = wsChannelMsg.getMethod();
            c2256991DFm.LJIIIIZZ = wsChannelMsg.getSeqId();
            c2256991DFm.LIZLLL = wsChannelMsg.getService();
            c2256991DFm.LJI = wsChannelMsg.getPayloadType();
            c2256991DFm.LJII = wsChannelMsg.getPayloadEncoding();
            c2256991DFm.LJFF = wsChannelMsg.getPayload();
            c2256991DFm.LJIIIZ = wsChannelMsg.getReplayToComponentName();
            c2256991DFm.LJIIJ = 3;
            if (wsChannelMsg.getMsgHeaders() != null) {
                for (WsChannelMsg.MsgHeader msgHeader2 : wsChannelMsg.getMsgHeaders()) {
                    c2256991DFm.LIZ(msgHeader2.getKey(), msgHeader2.getValue());
                }
            }
            com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsMessage liveWsMessageLIZIZ2 = c2256991DFm.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(liveWsMessageLIZIZ2, "build(...)");
            Iterator<InterfaceC2257021DFp> it2 = c2257111DFyLIZ.LIZ.iterator();
            while (it2.hasNext()) {
                InterfaceC2257021DFp next2 = it2.next();
                if (next2 != null) {
                    next2.LIZ(liveWsMessageLIZIZ2);
                }
            }
        }
    }
}
