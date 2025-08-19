package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928610aAC implements InterfaceC928620aAD {
    public static final C928610aAC LIZ = new C928610aAC();

    public static void LIZIZ(String eventName, int i, String statusMsg, JSONObject category, JSONObject metric, JSONObject extra, String ownerId, String roomId) {
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_");
        sb.append(eventName);
        String strRelease = StringBuilderCache.release(sb);
        String name = LiveTracingMonitor.EventModule.FORMAT_LIVE.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(strRelease, name);
        c929660aBtLIZ.LIZLLL = extra.optString("logid");
        c929660aBtLIZ.LJ = "webcast_client_format_live";
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        c929660aBtLIZ.LJII = ownerId;
        c929660aBtLIZ.LJI = roomId;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = statusMsg;
        TraceMonitor.LJI(c929660aBtLIZ.LIZ(), category, metric, extra);
    }

    @Override // X.InterfaceC928620aAD
    public final void LIZ(String eventName, int i, String statusMsg, JSONObject category, JSONObject metric, JSONObject extra, String ownerId, String formatId) {
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(formatId, "formatId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_");
        sb.append(eventName);
        String strRelease = StringBuilderCache.release(sb);
        String name = LiveTracingMonitor.EventModule.FORMAT.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(strRelease, name);
        c929660aBtLIZ.LIZLLL = extra.optString("logid");
        c929660aBtLIZ.LJ = "webcast_client_format_room";
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        c929660aBtLIZ.LJII = ownerId;
        c929660aBtLIZ.LJI = formatId;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = statusMsg;
        TraceMonitor.LJI(c929660aBtLIZ.LIZ(), category, metric, extra);
    }
}
