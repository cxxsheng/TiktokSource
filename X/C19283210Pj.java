package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper;
import com.ss.android.ugc.aweme.profile.panda.network.PandaLongConnectionApi;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.10Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19283210Pj implements WsDataReceiveListener, WsStateListener, InterfaceC20341614br {
    public static WsChannelBridgeService c;
    public static final C19283210Pj a = new C19283210Pj();
    public static final HashMap<String, PandaLongConnectionApi> b = new HashMap<>();
    public static final int d = 33554846;

    @Override // X.InterfaceC20341614br
    public final void LIZIZ() {
    }

    public static void LJ(PandaLongConnectionApi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        b.put(listener.getBizId(), listener);
    }

    @Override // X.InterfaceC20341614br
    public final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ(message);
    }

    public final void LIZJ(String str) {
        try {
            C367701Oe c367701Oe = (C367701Oe) JsonParseUtils.LIZJ(str, C367701Oe.class);
            if (c367701Oe != null && !c367701Oe.LIZ().isEmpty()) {
                Lazy lazy = PandaLog.LIZ;
                LIZLLL(c367701Oe);
            } else {
                PandaLog.LIZIZ("ProfileWsService", "message is null");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.n.pro94", "hme", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZIZ("ProfileWsService", O.C("parse json error: ", th.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceiveConnectEvent(com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState r4) {
        /*
            r3 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.common.wschannel.event.ConnectEvent r0 = r4.getConnectEvent()
            if (r0 == 0) goto L68
            com.bytedance.common.wschannel.event.ConnectionState r0 = r0.connectionState
            if (r0 == 0) goto L68
            int[] r1 = X.C11K2.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L65
            r0 = 2
            if (r1 == r0) goto L62
            r0 = 3
            if (r1 == r0) goto L5f
            r0 = 4
            if (r1 != r0) goto L68
            java.lang.String r2 = "断开连接"
        L25:
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl> r0 = com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "长链接状态改变了："
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker.LIZ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "connection state: "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "长链接状态："
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C415230G9u.LIZ(r0)
            return
        L5f:
            java.lang.String r2 = "连接失败"
            goto L25
        L62:
            java.lang.String r2 = "连接中"
            goto L25
        L65:
            java.lang.String r2 = "建连成功"
            goto L25
        L68:
            java.lang.String r2 = "未知"
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19283210Pj.onReceiveConnectEvent(com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState):void");
    }

    public static void LIZLLL(C367701Oe payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        for (Map.Entry<String, C19279910Oc> entry : payload.LIZ().entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processing data group (biz_id: ");
            sb.append(entry.getKey());
            sb.append(") logId=");
            sb.append(payload.LIZIZ());
            sb.append(' ');
            StringBuilderCache.release(sb);
            Lazy lazy = PandaLog.LIZ;
            PandaLongConnectionApi pandaLongConnectionApi = b.get(entry.getKey());
            if (pandaLongConnectionApi == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("message (biz_id: ");
                sb2.append(entry.getKey());
                sb2.append(") has not listener");
                PandaLog.LIZIZ("ProfileWsService", StringBuilderCache.release(sb2));
                return;
            }
            pandaLongConnectionApi.onReceivedMsg(entry.getValue());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("message (biz_id: ");
            sb3.append(entry.getKey());
            sb3.append(") is distributed to ");
            sb3.append(pandaLongConnectionApi.name());
            PandaLog.LIZIZ("ProfileWsService", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        String strRelease;
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] payload = data.getWsChannelMsg().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        Charset charset = Charsets.UTF_8;
        String str = new String(payload, charset);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive Msg:\t ");
        WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
        if (wsChannelMsg == null) {
            strRelease = "null";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("service:");
            sb2.append(wsChannelMsg.getService());
            sb2.append(",\tmethod:");
            sb2.append(wsChannelMsg.getMethod());
            sb2.append(",\tseqId:");
            sb2.append(wsChannelMsg.getSeqId());
            sb2.append(",\tlogId:");
            sb2.append(wsChannelMsg.getLogId());
            sb2.append(",\tpayload:");
            byte[] payload2 = wsChannelMsg.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
            sb2.append(new String(payload2, charset));
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        StringBuilderCache.release(sb);
        Lazy lazy = PandaLog.LIZ;
        if (data.getWsChannelMsg().getService() == d && data.getWsChannelMsg().getMethod() == 1) {
            try {
                C405610Foa c405610Foa = (C405610Foa) JsonParseUtils.LIZJ(str, C405610Foa.class);
                String strLIZIZ = c405610Foa.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    boolean z = FollowerNoticeHelper.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ProfileWsService success! log_id is ");
                    sb3.append(c405610Foa.LIZ());
                    StringBuilderCache.release(sb3);
                    if (Intrinsics.areEqual(AccountProxyService.userService().getCurUser().getUid(), c405610Foa.LIZIZ())) {
                        FollowerNoticeHelper.LIZ(Integer.valueOf(FollowerNoticeHelper.Scene.FRONTIER.getVALUE()), null);
                        return;
                    }
                    return;
                }
                boolean z2 = FollowerNoticeHelper.LIZ;
                PandaLog.LIZIZ("FollowerNotice", "ProfileWsService message is null");
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.n.pro94", "handleProfileNotice", "java/lang/Throwable", ProfileManager.VERSION);
                boolean z3 = FollowerNoticeHelper.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ProfileWsService parse ProfileNotice json error: ");
                sb4.append(th.getMessage());
                PandaLog.LIZIZ("FollowerNotice", StringBuilderCache.release(sb4));
                return;
            }
        }
        LIZJ(str);
    }
}
