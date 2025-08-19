package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578830r4w {
    public static final Boolean LIZ = new SettingKey<Boolean>() { // from class: X.082M
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    public static int LJFF(Throwable th) {
        if (th instanceof ApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        return 999;
    }

    public static String LJI(Throwable th) {
        if (th == null) {
            return "unknown";
        }
        if (th instanceof ApiServerException) {
            return "api error";
        }
        return "local error";
    }

    public static long LIZLLL(Long l) {
        if (l == null || l.longValue() <= 0 || l.longValue() >= System.currentTimeMillis()) {
            return 0L;
        }
        return System.currentTimeMillis() - l.longValue();
    }

    public static String LJ(Throwable th) {
        if (th == null) {
            return "unknown";
        }
        if (th instanceof ApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("api error, code is ");
            ApiServerException apiServerException = (ApiServerException) th;
            sb.append(apiServerException.getErrorCode());
            sb.append(", prompts is ");
            sb.append(apiServerException.getPrompt());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("message is ");
        sb2.append(th.getMessage());
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJ(Map map, InterfaceC1579180r5V interfaceC1579180r5V) {
        String str;
        map.put("channel_id", String.valueOf(interfaceC1579180r5V.getChannelId()));
        if (((Boolean) interfaceC1579180r5V.LIZ().c).booleanValue()) {
            str = "owner";
        } else {
            str = "guest";
        }
        map.put("channel_role", str);
        String idStr = ((User) interfaceC1579180r5V.getOwner().c).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        map.put("channel_owner_id", idStr);
        map.put("channel_member_count", String.valueOf(((Number) interfaceC1579180r5V.getMemberCount().c).longValue()));
        map.put("channel_current_link_mic_switch", String.valueOf(((Boolean) interfaceC1579180r5V.LIZJ().c).booleanValue()));
        map.put("channel_current_member_invite_switch", String.valueOf(((Boolean) interfaceC1579180r5V.LJIJJLI().c).booleanValue()));
    }

    public static void LIZJ(ChatChannel channel, String str, long j) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIJ(linkedHashMap, channel);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelCreate);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelCreate);
        }
    }

    public static void LJIIIIZZ(InterfaceC1579180r5V channel, String str, long j) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIJ(linkedHashMap, channel);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelInvite);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelInvite);
        }
    }

    public static void LJIIIZ(ChatChannel channel, String str, long j) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIJ(linkedHashMap, channel);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelJoin);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelJoin);
        }
    }

    public static void LJIIJJI(InterfaceC1579180r5V channel, String str, long j) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIJ(linkedHashMap, channel);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelQuit);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelQuit);
        }
    }

    public static void LJII(InterfaceC1579180r5V channel, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        int iLJFF = LJFF(th);
        String strLJI = LJI(th);
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIJ(linkedHashMap, channel);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, LJ(th));
        C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelInvite);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelInvite);
        }
    }

    public static void LIZ(InterfaceC1579180r5V interfaceC1579180r5V, String chatType, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        int iLJFF = LJFF(th);
        String strLJI = LJI(th);
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC1579180r5V != null) {
            LJIIJ(linkedHashMap, interfaceC1579180r5V);
        }
        linkedHashMap.put("comment_type", chatType);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, LJ(th));
        C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelComment);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelComment);
        }
    }

    public static void LIZIZ(InterfaceC1579180r5V interfaceC1579180r5V, String chatType, String str, long j) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        long jLIZLLL = LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC1579180r5V != null) {
            LJIIJ(linkedHashMap, interfaceC1579180r5V);
        }
        linkedHashMap.put("comment_type", chatType);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("message_id", str);
        C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelComment);
        Boolean reportTraceEnable = LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelComment);
        }
    }
}
