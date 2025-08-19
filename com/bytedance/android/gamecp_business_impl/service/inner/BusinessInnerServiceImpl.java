package com.bytedance.android.gamecp_business_impl.service.inner;

import X.C11K8;
import X.C709802j7;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPConnectionState;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_api.service.IBusinessInnerService;
import com.bytedance.android.gamecp_business_impl.service.inner.BusinessInnerServiceImpl;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BusinessInnerServiceImpl implements IBusinessInnerService {
    public static volatile BusinessInnerServiceImpl LIZIZ;
    public final AtomicBoolean LIZ = new AtomicBoolean();

    public static BusinessInnerServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (BusinessInnerServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BusinessInnerServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.gamecp_business_api.service.IBusinessInnerService
    public final boolean isLiveAvailable() {
        return LiveOuterService.LLLLLLIL().isLiveAvailable();
    }

    @Override // com.bytedance.android.gamecp_business_api.service.IBusinessInnerService
    public final void LIZIZ() {
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        ConnectionState lastConnectionState = wsServiceManager.getWsChannelBridgeService().getLastConnectionState();
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.A(LIZJ(lastConnectionState));
        }
        wsServiceManager.getWsChannelBridgeService().registerConnectStateListener(new WsStateListener() { // from class: X.11LL
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
            public final void onReceiveConnectEvent(WsConnectState state) {
                ConnectionState connectionState;
                Intrinsics.checkNotNullParameter(state, "state");
                ConnectEvent connectEvent = state.getConnectEvent();
                IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                if (gameCPService2 != null) {
                    BusinessInnerServiceImpl businessInnerServiceImpl = this.a;
                    if (connectEvent != null) {
                        connectionState = connectEvent.connectionState;
                    } else {
                        connectionState = null;
                    }
                    businessInnerServiceImpl.getClass();
                    gameCPService2.A(BusinessInnerServiceImpl.LIZJ(connectionState));
                }
            }
        });
    }

    @Override // com.bytedance.android.gamecp_business_api.service.IBusinessInnerService
    public final void LIZ() {
        if (!this.LIZ.compareAndSet(false, true)) {
            GameCPLogger.LIZ("WebSocket", "registerWsMessage finish...");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerWsMessage isMainProcess = ");
        sb.append(C709802j7.LIZIZ());
        sb.append("---currentThread=");
        sb.append(ThreadMethodProxy.currentThread());
        GameCPLogger.LIZ("WebSocket", StringBuilderCache.release(sb));
        if (C709802j7.LIZIZ()) {
            ThreadsKt.thread$default(false, false, null, null, 0, AFLambdaS337S0000000_39.get$arr$(170), 31, null);
        }
    }

    public static GameCPConnectionState LIZJ(ConnectionState connectionState) {
        int i;
        GameCPConnectionState gameCPConnectionState = GameCPConnectionState.CONNECTION_UNKNOWN;
        if (connectionState != null && (i = C11K8.LIZ[connectionState.ordinal()]) != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return GameCPConnectionState.CONNECTED;
                        }
                        return gameCPConnectionState;
                    }
                    return GameCPConnectionState.CONNECT_CLOSED;
                }
                return GameCPConnectionState.CONNECT_FAILED;
            }
            return GameCPConnectionState.CONNECTING;
        }
        return gameCPConnectionState;
    }
}
