package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PQK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PQK extends C0PQC {
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LJJIIZI(String action, String source) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", action);
        jSONObject.put("source", source);
        LJJIII(LinkMonitorData.UpdateRtcStreamPushStatus, jSONObject);
    }

    @JvmStatic
    public static final void LJJIII(LinkMonitorData data, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C648800PQd.LIZ(extra);
        C0CKT.LJIJJLI(C0CKT.LIZ, data, extra, LiveTracingMonitor.EventModule.KTV_CHORUS, 0, null, false, null, 88);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("businessName:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        C0AZG.LIZ("RTChorusFullLinkMonitor", StringBuilderCache.release(sb));
    }

    public static void LJJIIJZLJL(int i, long j, String chorusId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorus_id", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(i));
        jSONObject.put("local_ntp", String.valueOf(j));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_engine_on", str);
        LJJIII(LinkMonitorData.RtcNtpTimeException, jSONObject);
    }

    public static void LJJIIZ(int i, String chorusId, String leaderSingerId, String leaderSingerInteractId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        Intrinsics.checkNotNullParameter(leaderSingerId, "leaderSingerId");
        Intrinsics.checkNotNullParameter(leaderSingerInteractId, "leaderSingerInteractId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorusId", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(i));
        jSONObject.put("lead_singer_uid", leaderSingerId);
        jSONObject.put("lead_singer_interactId", leaderSingerInteractId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_engine_on", str);
        LJJIII(LinkMonitorData.UpdateMixBaseUid, jSONObject);
    }

    public static void LJJIIJ(long j, long j2, int i, long j3, String chorusId, long j4, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorusId", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(i));
        jSONObject.put("audio_device_loop_delay", String.valueOf(i2));
        jSONObject.put("local_ntp", String.valueOf(j));
        jSONObject.put("local_progress", String.valueOf(j2));
        jSONObject.put("progress_diff", String.valueOf(j3));
        jSONObject.put("seek_diff", String.valueOf(j4));
        LJJIII(LinkMonitorData.ChorusBgmSeek, jSONObject);
    }
}
