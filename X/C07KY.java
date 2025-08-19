package X;

import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabSlardarMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTeaMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07KY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KY {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Map<String, String> LIZLLL;

    public /* synthetic */ C07KY(Map map) {
        this(0, "", 0L, map);
    }

    public final void LIZ(TabSlardarMonitor.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZLLL != null) {
            C07KZ.LIZJ(event, this.LIZ, this.LIZIZ, this.LIZJ, new HashMap(this.LIZLLL));
        } else {
            C07KZ.LIZJ(event, this.LIZ, this.LIZIZ, this.LIZJ, new HashMap());
        }
    }

    public final void LIZIZ(TabSlardarMonitor.Event event) {
        IRoom iRoomRoom;
        MatchRoomInfo matchRoomInfo;
        MatchData matchData;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LIZ;
        String statusMsg = this.LIZIZ;
        long j = this.LIZJ;
        Map<String, String> map = this.LIZLLL;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Long lValueOf = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
        if (c07jvLJIJI != null) {
            iRoomRoom = c07jvLJIJI.room();
        } else {
            iRoomRoom = null;
        }
        C944720aaB c944720aaB = new C944720aaB(event.getEventName(), event.getEventModule());
        if (iRoomRoom != null) {
            c944720aaB.LJIIIIZZ(String.valueOf(iRoomRoom.getRoomId()), "room_id");
            EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomRoom);
            if (episodeExtraInfoLIZ != null && (matchRoomInfo = episodeExtraInfoLIZ.matchRoomInfo) != null && (matchData = matchRoomInfo.getMatchData()) != null) {
                lValueOf = Long.valueOf(matchData.getMatchId());
            }
            c944720aaB.LJIIIIZZ(lValueOf, "match_id");
        }
        c944720aaB.LJFF = event.getExtraALog();
        c944720aaB.LJI = event.getReportInLocalTest();
        c944720aaB.LJ("status_code", String.valueOf(i));
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c944720aaB.LJIIIIZZ(entry.getValue(), entry.getKey());
            }
        }
        c944720aaB.LJIIIIZZ(statusMsg, "status");
        Long.valueOf(j).longValue();
        c944720aaB.LJIIIIZZ(Long.valueOf(j), "duration");
        c944720aaB.LIZ().LIZ();
    }

    public final void LIZJ(TabTeaMonitor.Event event) {
        IRoom iRoomRoom;
        MatchRoomInfo matchRoomInfo;
        MatchData matchData;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LIZ;
        String statusMsg = this.LIZIZ;
        Map<String, String> map = this.LIZLLL;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        HashMap map2 = new HashMap();
        TabTeaMonitor.LIZ("status_code", String.valueOf(i), map2);
        TabTeaMonitor.LIZ("status", statusMsg, map2);
        HashMap map3 = new HashMap();
        Iterator it = map2.entrySet().iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) entry.getValue();
            if (str3 != null) {
                str = str3;
            }
            TabTeaMonitor.LIZ(str2, str, map3);
        }
        Long lValueOf = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
        if (c07jvLJIJI != null) {
            iRoomRoom = c07jvLJIJI.room();
        } else {
            iRoomRoom = null;
        }
        if (IRoom.CC.isValid(iRoomRoom) && iRoomRoom != null) {
            TabTeaMonitor.LIZ("room_id", String.valueOf(iRoomRoom.getId()), map3);
            EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomRoom);
            if (episodeExtraInfoLIZ != null && (matchRoomInfo = episodeExtraInfoLIZ.matchRoomInfo) != null && (matchData = matchRoomInfo.getMatchData()) != null) {
                lValueOf = Long.valueOf(matchData.getMatchId());
            }
            TabTeaMonitor.LIZ("match_id", String.valueOf(lValueOf), map3);
        }
        String strCurrentUserId = AnonymousClass0701.LIZLLL().currentUserId();
        strCurrentUserId.toString();
        TabTeaMonitor.LIZ("user_id", strCurrentUserId, map3);
        if (map != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                String key = entry2.getKey();
                if (key == null) {
                    key = "";
                }
                String value = entry2.getValue();
                if (value == null) {
                    value = "";
                }
                TabTeaMonitor.LIZ(key, value, map3);
            }
        }
        AnonymousClass0701.LJIIJJI().sendLog(event.getEventName(), map3, C274780Aj3.class, Integer.TYPE);
    }

    public final void LIZLLL(TabTraceMonitor.Event event) {
        boolean z;
        IRoom iRoomRoom;
        MatchRoomInfo matchRoomInfo;
        MatchData matchData;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LIZ;
        String statusMsg = this.LIZIZ;
        long j = this.LIZJ;
        Map<String, String> map = this.LIZLLL;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                TabTraceMonitor.LIZ(jSONObject, entry.getKey(), entry.getValue());
                arrayList.add(Unit.INSTANCE);
            }
        }
        TabTraceMonitor.LIZ(jSONObject, "status_code", String.valueOf(i));
        TabTraceMonitor.LIZ(jSONObject, "status_msg", statusMsg);
        Long lValueOf = Long.valueOf(j);
        lValueOf.longValue();
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf2 = null;
        if (!z) {
            lValueOf = null;
        }
        TabTraceMonitor.LIZ(jSONObject, "duration", String.valueOf(lValueOf));
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
        if (c07jvLJIJI != null) {
            iRoomRoom = c07jvLJIJI.room();
        } else {
            iRoomRoom = null;
        }
        if (iRoomRoom != null && IRoom.CC.isValid(iRoomRoom) && event.getNeedRoomCommonParams()) {
            TabTraceMonitor.LIZ(jSONObject, "room_id", String.valueOf(iRoomRoom.getId()));
            EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomRoom);
            if (episodeExtraInfoLIZ != null && (matchRoomInfo = episodeExtraInfoLIZ.matchRoomInfo) != null && (matchData = matchRoomInfo.getMatchData()) != null) {
                lValueOf2 = Long.valueOf(matchData.getMatchId());
            }
            TabTraceMonitor.LIZ(jSONObject, "match_id", String.valueOf(lValueOf2));
        }
        String strCurrentUserId = AnonymousClass0701.LIZLLL().currentUserId();
        strCurrentUserId.toString();
        TabTraceMonitor.LIZ(jSONObject, "user_id", strCurrentUserId);
        String strCurrentUserId2 = AnonymousClass0701.LIZLLL().currentUserId();
        strCurrentUserId2.toString();
        TabTraceMonitor.LIZ(jSONObject, "trace_id", strCurrentUserId2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("aid", String.valueOf(AnonymousClass0701.LIZLLL().appId()));
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(event.getEventType(), event.getBusinessType());
        c929660aBtLIZ.LJ = event.getProductId();
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = statusMsg;
        c929660aBtLIZ.LJI = jSONObject.optString("room_id");
        c929660aBtLIZ.LJII = jSONObject.optString("anchor_id");
        c929660aBtLIZ.LJIIIIZZ = jSONObject.optString("user_id");
        c929660aBtLIZ.LIZJ = jSONObject.optString("trace_id");
        c929660aBtLIZ.LJIIJJI = linkedHashMap;
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
    }

    public C07KY(int i, String statusMsg, long j, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.LIZ = i;
        this.LIZIZ = statusMsg;
        this.LIZJ = j;
        this.LIZLLL = map;
    }
}
