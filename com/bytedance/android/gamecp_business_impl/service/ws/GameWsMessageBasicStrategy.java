package com.bytedance.android.gamecp_business_impl.service.ws;

import X.C11LM;
import X.C11LN;
import X.InterfaceC19762112Do;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameWsMessageBasicStrategy implements InterfaceC19762112Do, WsDataReceiveListener {
    public volatile C11LN a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 171));

    @Override // X.InterfaceC19762112Do
    public final Pair<PsmIdentifier, WsDataReceiveListener> LIZ() {
        return (Pair) this.b.getValue();
    }

    @Override // X.InterfaceC19762112Do
    public final void LIZIZ(C11LM callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.b.getValue()) {
            this.a = callback;
            try {
                GameCPLogger.LIZ("WebSocket", "GameWsMessageBasicStrategy registerMessageCallback...");
                WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) ((Pair) this.b.getValue()).getFirst(), (WsDataReceiveListener) ((Pair) this.b.getValue()).getSecond());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.GameWsMessageBasicStrategy", "registerMessageCallback", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("WebSocket", "GameWsMessageBasicStrategy registerMessageCallback e = " + e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
            if (wsChannelMsg.getService() == 16778218 && wsChannelMsg.getMethod() == 1) {
                synchronized (((Pair) this.b.getValue())) {
                    GameCPLogger.LIZ("WebSocket", "GameWsMessageBasicStrategy onReceiveMsg data = " + data);
                    GameCPWsMessage gameCPWsMessageLIZIZ = GameWsMessageHelper.LIZIZ(wsChannelMsg);
                    C11LN c11ln = this.a;
                    if (c11ln != null) {
                        c11ln.LIZ(gameCPWsMessageLIZIZ);
                    }
                    if (this.a == null) {
                        GameCPLogger.LIZ("WebSocket", "callback is null...");
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.GameWsMessageBasicStrategy", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "onReceiveMsg e = " + e);
        }
    }
}
