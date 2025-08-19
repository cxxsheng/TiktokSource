package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CKS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKS implements C0PBD {
    public static String LIZIZ;
    public static boolean LJ;
    public static long LJFF;
    public static long LJI;
    public static int LJII;
    public static final C0CKS LIZ = new C0CKS();
    public static String LIZJ = "";
    public static String LIZLLL = "";

    @Override // X.C0PBD
    public final void LIZJ(LinkMonitorData linkMonitorData, long j, Throwable th, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        if (LinkMonitorData.StartDanmuGameApi == linkMonitorData) {
            LJI = j;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("create_type", LIZIZ);
        jSONObject.put("game_id", LIZJ);
        jSONObject.put("game_name", LIZLLL);
        jSONObject.put("xplay_join_room_type", LJII);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        C0CKT.LIZ.LJJ(linkMonitorData, LiveTracingMonitor.EventModule.DANMU_GAME, j, th, jSONObject, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(linkMonitorData.getEventTypeValue());
        sb.append(", createType: ");
        sb.append(LIZIZ);
        ALogger.d("LinkMicGameFullLinkMonitor", StringBuilderCache.release(sb));
    }

    @Override // X.C0PBD
    public final void LIZIZ(LinkMonitorData linkMonitorData, long j, String logId, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (LinkMonitorData.StartDanmuGameApi == linkMonitorData) {
            LJI = j;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("create_type", LIZIZ);
        jSONObject.put("game_id", LIZJ);
        jSONObject.put("game_name", LIZLLL);
        jSONObject.put("xplay_join_room_type", LJII);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        C0CKT.LJJIFFI(linkMonitorData, LiveTracingMonitor.EventModule.DANMU_GAME, j, logId, jSONObject, 96);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(linkMonitorData.getEventTypeValue());
        sb.append(", createType: ");
        sb.append(LIZIZ);
        ALogger.d("LinkMicGameFullLinkMonitor", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    @Override // X.C0PBD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r14, java.lang.String r15, java.lang.String r16, int r17, java.lang.Integer r18, java.lang.String r19, java.lang.String r20, java.lang.Integer r21, java.util.Map<java.lang.String, ? extends java.lang.Object> r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CKS.LIZ(com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData, java.lang.String, java.lang.String, int, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.util.Map):void");
    }
}
