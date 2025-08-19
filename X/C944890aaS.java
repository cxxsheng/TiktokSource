package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944890aaS {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Map<String, String> LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C944890aaS() {
        long j = 0;
        this(j, null, 0, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C944890aaS)) {
            return false;
        }
        C944890aaS c944890aaS = (C944890aaS) obj;
        return this.LIZ == c944890aaS.LIZ && Intrinsics.areEqual(this.LIZIZ, c944890aaS.LIZIZ) && this.LIZJ == c944890aaS.LIZJ && Intrinsics.areEqual(this.LIZLLL, c944890aaS.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.LIZLLL;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractivityMonitorData(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", extraInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(InteractivityMonitor.Event event) {
        IRoom value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LIZ;
        String statusMsg = this.LIZIZ;
        long j = this.LIZJ;
        Map<String, String> map = this.LIZLLL;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(event, value, null);
        c944720aaBLIZ.LJIILIIL(i);
        c944720aaBLIZ.LJII(j);
        c944720aaBLIZ.LJ("status", statusMsg);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c944720aaBLIZ.LJIIIIZZ(entry.getValue(), entry.getKey());
            }
        }
        c944720aaBLIZ.LIZ().LIZ();
    }

    public final void LIZIZ(InteractivityTraceMonitor.Event event) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LIZ;
        String statusMsg = this.LIZIZ;
        long j = this.LIZJ;
        Map<String, String> map = this.LIZLLL;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C494601pV.LIZ(entry.getKey(), entry.getValue(), jSONObject);
            }
        }
        C494601pV.LIZ("status_code", String.valueOf(i), jSONObject);
        C494601pV.LIZ("status_msg", statusMsg, jSONObject);
        C494601pV.LIZ("duration", String.valueOf(j), jSONObject);
        if (event.getNeedRoomCommonParams()) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && value.getId() > 0 && value.getOwner() != null && value != null) {
                C494601pV.LIZ("room_id", String.valueOf(value.getId()), jSONObject);
                C494601pV.LIZ("room_type", C0C7G.LIZ(value.getStreamType()), jSONObject);
                String ownerUserIdString = value.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                C494601pV.LIZ("anchor_id", ownerUserIdString, jSONObject);
            }
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "";
            }
            C494601pV.LIZ("user_id", currentUserIdStr, jSONObject);
        }
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(event.getEventType(), event.getBusinessType());
        c929660aBtLIZ.LJ = event.getProductId();
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = statusMsg;
        c929660aBtLIZ.LJI = jSONObject.optString("room_id");
        c929660aBtLIZ.LJII = jSONObject.optString("anchor_id");
        c929660aBtLIZ.LJIIIIZZ = jSONObject.optString("user_id");
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
    }

    public C944890aaS(int i, String statusMsg, long j, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.LIZ = i;
        this.LIZIZ = statusMsg;
        this.LIZJ = j;
        this.LIZLLL = map;
    }

    public /* synthetic */ C944890aaS(long j, String str, int i, Map map, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? null : map);
    }
}
