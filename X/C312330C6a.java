package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0C6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312330C6a {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String apiName, long j, long j2, String uid, long j3, TalkRoomBusinessFullLinkMonitor.WrdsStatusType wrdsStatusType) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(wrdsStatusType, "wrdsStatusType");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", wrdsStatusType.getCode());
        jSONObject.put("api_name", apiName);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", jCurrentTimeMillis);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("version", j2);
        jSONObject3.put("room_id", j3);
        jSONObject3.put("uid", uid);
        LiveTracingMonitor.LJ("ttlive_wrds_request_duration", LiveTracingMonitor.EventModule.WRDS, jSONObject, jSONObject2, jSONObject3);
    }
}
