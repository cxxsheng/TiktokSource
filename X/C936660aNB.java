package X;

import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0aNB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936660aNB {
    public final ILivePlayerClient LIZ;
    public final int LIZIZ;
    public long LIZJ = -1;
    public boolean LIZLLL = true;
    public long LJ = System.currentTimeMillis();
    public long LJFF;
    public long LJI;

    public final void LIZ(JSONObject jSONObject) {
        JSONObject statsLog;
        HashMap map = new HashMap();
        ILivePlayerClient iLivePlayerClient = this.LIZ;
        if (iLivePlayerClient != null && (statsLog = iLivePlayerClient.getStatsLog()) != null) {
            map.put("play_protocol", statsLog.optString("play_protocol:"));
            map.put("stream_cdn_play_url", statsLog.optString("url:"));
        }
        IRoom iRoomLIZIZ = LinkPanelUtilKt.LIZIZ();
        if (iRoomLIZIZ != null) {
            map.put("room_id", String.valueOf(iRoomLIZIZ.getRoomId()));
        }
        map.put(Scene.SCENE_SERVICE, String.valueOf(LinkPanelUtilKt.LIZJ()));
        map.put("ui_layout", String.valueOf(LinkPanelUtilKt.LIZLLL()));
        map.put("feed_type", String.valueOf(this.LIZIZ));
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
    }

    public C936660aNB(ILivePlayerClient iLivePlayerClient, int i) {
        this.LIZ = iLivePlayerClient;
        this.LIZIZ = i;
    }

    public final void LIZIZ(long j, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_status", z);
        jSONObject.put("to_status", z2);
        jSONObject.put("duration", j);
        LIZ(jSONObject);
        C0CKT.LJIJJ(LinkMonitorData.CdnSeiValidStatusChanged, jSONObject, 0, null, false, 28);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.BackupSei, MultiTraceData$TraceEvent.BackupSei, "cdn_sei_valid_status_changed", 0, null, jSONObject, 88);
        HashMap map = new HashMap();
        map.put("from_status", String.valueOf(z));
        map.put("to_status", String.valueOf(z2));
        map.put("duration", String.valueOf(j));
        MiddlewareLiveLogger.inst().sendLog("livesdk_cdn_sei_invalid", map, IRoom.class);
    }
}
