package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17IX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17IX extends BaseMonitor {
    public final Room LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final InterfaceC21056017Lf LIZLLL;
    public final String LJ;

    public final Map<String, Object> LJIJ() {
        long id;
        String ownerUserIdString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Room room = this.LIZ;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        linkedHashMap.put("room_id", Long.valueOf(id));
        Room room2 = this.LIZ;
        if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[PHI: r4
      0x0031: PHI (r4v1 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser) = 
      (r4v0 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser)
      (r4v3 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser)
     binds: [B:3:0x0002, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(java.util.List r6, java.util.Map r7) {
        /*
            r5 = 1
            r4 = 0
            if (r6 == 0) goto L31
            java.util.Iterator r3 = r6.iterator()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r2 = r3.next()
            com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser r2 = (com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser) r2
            if (r2 == 0) goto L8
            com.bytedance.android.live.liveinteract.multianchor.model.ListUserContent r0 = r2.getContent()
            if (r0 == 0) goto L8
            com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent r0 = r0.getLinkMicContent()
            if (r0 == 0) goto L8
            int r1 = r0.anchorAuthRole
            com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent$AnchorAuthRole r0 = com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent.AnchorAuthRole.AnchorAuthRoleOrganizer
            int r0 = r0.ordinal()
            if (r1 != r0) goto L8
            r4 = r2
            goto L8
        L2e:
            if (r4 == 0) goto L31
            goto L32
        L31:
            r5 = 0
        L32:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            java.lang.String r0 = "has_organizer"
            r7.put(r0, r1)
            if (r4 == 0) goto L49
            com.bytedance.android.live.base.model.user.User r0 = r4.getUser()
            if (r0 == 0) goto L49
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto L4b
        L49:
            java.lang.String r1 = ""
        L4b:
            java.lang.String r0 = "organizer_id"
            r7.put(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17IX.LJIJI(java.util.List, java.util.Map):void");
    }

    public final void LJIJJ(String event, Map<String, Object> params) {
        String str;
        LiveTracingMonitor.EventModule module;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject(params);
        BaseMonitor.LJIILL(jSONObject, "common", new JSONObject(LJIJ()));
        if (this.LIZIZ) {
            str = "anchor";
        } else {
            str = "audience";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "role_type", str);
        BaseMonitor.LJIILIIL(jSONObject, "channel_id", this.LIZLLL.getChannelId());
        BaseMonitor.LJIILJJIL(jSONObject, "event", event);
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String str2 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(event);
        sb.append(" params=");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(str2, strRelease);
        int iOptInt = jSONObject.optInt("error_code");
        String strOptString = jSONObject.optString("error_msg");
        HashMap map = new HashMap();
        int i = this.LIZJ;
        if (i == 1) {
            module = LiveTracingMonitor.EventModule.PK;
        } else if (i == 17) {
            module = LiveTracingMonitor.EventModule.MEDIA_MULTI_LINKER;
        } else if (i == 14) {
            module = LiveTracingMonitor.EventModule.SCREEN_LINKER;
        } else {
            module = LiveTracingMonitor.EventModule.MULTI_LINKER;
        }
        C21058017Lz c21058017Lz = C21058017Lz.LIZ;
        map.put("android_event_key", event);
        Intrinsics.checkNotNull(module);
        Intrinsics.checkNotNullParameter(module, "module");
        if (C0Q76.LIZ.getValue().booleanValue() && !C21058017Lz.LIZJ(event)) {
            C21058017Lz.LIZ(jSONObject);
            C2237351Cao traceMeta = C21058017Lz.LIZIZ(c21058017Lz, event, module, map, iOptInt, strOptString, null, 0L, 96);
            TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            TraceMonitor.LJI(traceMeta, null, null, jSONObject);
        }
    }

    public final void LJIIZILJ(String source, String logID, List list) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(logID, "logID");
        if (this.LIZIZ && list != null && !list.isEmpty() && C0AQ2.LIZ(list) == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("source", source);
            String strLIZIZ = C0AQ2.LIZIZ(list);
            if (strLIZIZ == null) {
                strLIZIZ = "null";
            }
            linkedHashMap.put("online_list", strLIZIZ);
            linkedHashMap.put("log_id", logID);
            LJIJJ("miss_multi_anchor_organizer", linkedHashMap);
        }
    }

    public C17IX(Room room, boolean z, int i, InterfaceC21056017Lf channelIdGetter) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(channelIdGetter, "channelIdGetter");
        this.LIZ = room;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = channelIdGetter;
        this.LJ = "LinkUserCenterMonitor";
    }
}
