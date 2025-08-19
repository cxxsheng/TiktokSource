package com.bytedance.android.gamecp_business_impl.service.ws;

import X.C11LM;
import X.C11LN;
import X.InterfaceC19762012Dn;
import X.InterfaceC19762112Do;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameWsMessageStickyStrategy implements InterfaceC19762112Do, WsDataReceiveListener {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(175));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 172));
    public volatile C11LN c;

    @Override // X.InterfaceC19762112Do
    public final Pair<PsmIdentifier, WsDataReceiveListener> LIZ() {
        return (Pair) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
            if (wsChannelMsg.getService() == 16778218 && wsChannelMsg.getMethod() == 1) {
                GameCPLogger.LIZ("WebSocket", "GameWsMessageStickyStrategy onReceiveMsg data = " + data);
                synchronized (((InterfaceC19762012Dn) this.a.getValue())) {
                    GameCPWsMessage gameCPWsMessageLIZIZ = GameWsMessageHelper.LIZIZ(wsChannelMsg);
                    if (this.c == null) {
                        ((InterfaceC19762012Dn) this.a.getValue()).LIZIZ(gameCPWsMessageLIZIZ);
                    } else {
                        C11LN c11ln = this.c;
                        if (c11ln != null) {
                            c11ln.LIZ(gameCPWsMessageLIZIZ);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.GameWsMessageStickyStrategy", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "onReceiveMsg e = " + e);
        }
    }

    @Override // X.InterfaceC19762112Do
    public final void LIZIZ(C11LM callback) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.a.getValue()) {
            this.c = callback;
            try {
                ConcurrentHashMap<Long, GameCPWsMessage> all = ((InterfaceC19762012Dn) this.a.getValue()).getAll();
                StringBuilder sb = new StringBuilder("registerMessageCallback cacheMessageData.size=");
                if (all == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(all.size());
                }
                sb.append(numValueOf);
                GameCPLogger.LIZ("WebSocket", sb.toString());
                if (all != null) {
                    Iterator<Map.Entry<Long, GameCPWsMessage>> it = all.entrySet().iterator();
                    while (it.hasNext()) {
                        callback.LIZ(it.next().getValue());
                    }
                    ((InterfaceC19762012Dn) this.a.getValue()).LIZ(all);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.GameWsMessageStickyStrategy", "registerMessageCallback", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("WebSocket", "GameWsMessageStickyStrategy registerMessageCallback e = " + e);
            }
        }
    }
}
