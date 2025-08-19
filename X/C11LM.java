package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11LM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LM implements C11LN {
    @Override // X.C11LN
    public final void LIZ(GameCPWsMessage gameCPWsMessage) {
        Intrinsics.checkNotNullParameter(gameCPWsMessage, "gameCPWsMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start dispatchMessage gameCPWsMessage = ");
        sb.append(gameCPWsMessage);
        GameCPLogger.LIZ("WebSocket", StringBuilderCache.release(sb));
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            GameCPLogger.LIZ("WebSocket", "start dispatchMessage gameCPService not null");
            gameCPService.handleWsMessage(gameCPWsMessage);
        } else {
            GameCPLogger.LIZ("WebSocket", "start dispatchMessage gameCPService is null");
        }
    }
}
