package com.bytedance.android.gamecp_business_impl.service.ws;

import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameWsMessageHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(172));

    public static GameCPWsMessage LIZIZ(WsChannelMsg wsChannelMsg) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        return new GameCPWsMessage(wsChannelMsg.getService(), wsChannelMsg.getMethod(), wsChannelMsg.getPayload(), wsChannelMsg.getLogId(), 0L, 48);
    }

    public static GameCPWsMessage LIZ(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("service_id");
                int iOptInt2 = jSONObject.optInt("method_id");
                String strOptString = jSONObject.optString("payload");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                byte[] bytes = strOptString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return new GameCPWsMessage(iOptInt, iOptInt2, bytes, jSONObject.optLong("log_id"), jSONObject.optLong("client_timestamp"), 32);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.GameWsMessageHelper", "parseGameWsMessageByJsonString", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseGameCpWsMessageByJsonString e = ");
                sb.append(e);
                GameCPLogger.LIZIZ("WebSocket", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }
}
