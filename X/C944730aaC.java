package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944730aaC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, String logId, String str) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("room_tag", str);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("log_id", logId);
        C944720aaB c944720aaB = new C944720aaB("ttlive_realtime_msg_http_pull_error", LiveTracingMonitor.EventModule.LIVE_MESSAGE);
        c944720aaB.LJIILIIL(i);
        c944720aaB.LIZIZ(jSONObject);
        c944720aaB.LJ = jSONObject2;
        c944720aaB.LJFF = true;
        c944720aaB.LIZ().LIZ();
    }
}
