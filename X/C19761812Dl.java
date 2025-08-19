package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.12Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19761812Dl implements WsDataReceiveListener {
    public static final C19761812Dl a = new C19761812Dl();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static JSONObject LIZ(WsChannelMsg wsChannelMsg) {
        try {
            byte[] payload = wsChannelMsg.getPayload();
            Intrinsics.checkNotNull(payload);
            return new JSONObject(new String(payload, Charsets.UTF_8)).optJSONObject("data");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.TeamPlayRefundToastWsDataReceiveListener", "msgToPayloadJson", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZ("TeamPlayRefundToastWsDataReceiveListener", "handleMessage err " + e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
            if (wsChannelMsg.getService() == 33554814 && wsChannelMsg.getMethod() == 1) {
                GameCPLogger.LIZ("TeamPlayRefundToastWsDataReceiveListener", "onReceiveMsg data = " + data);
                JSONObject jSONObjectLIZ = LIZ(wsChannelMsg);
                if (jSONObjectLIZ == null) {
                    GameCPLogger.LIZ("TeamPlayRefundToastWsDataReceiveListener", "onReceiveMsg payLoadJson is null");
                    return;
                }
                String strOptString = jSONObjectLIZ.optString("text");
                String strOptString2 = jSONObjectLIZ.optString("promote_game_id");
                long jOptLong = jSONObjectLIZ.optLong("creator_id");
                long jOptLong2 = jSONObjectLIZ.optLong("room_id");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    ToastUtil.centerToast(strOptString);
                }
                String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
                IHostLogService logService = HostProxy.getHostService().getLogService();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("user_id", curUserId);
                linkedHashMap.put("promote_game_id", strOptString2);
                linkedHashMap.put("creator_id", String.valueOf(jOptLong));
                linkedHashMap.put("room_id", String.valueOf(jOptLong2));
                logService.logV3("livesdk_cg_teamplay_pay_cancel", linkedHashMap);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.TeamPlayRefundToastWsDataReceiveListener", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("TeamPlayRefundToastWsDataReceiveListener", "onReceiveMsg e = " + e);
        }
    }
}
