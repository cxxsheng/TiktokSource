package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17NR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NR {
    @JvmStatic
    public static final void LIZ(int i, String event, String str, String extraLog) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extraLog, "extraLog");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "event", event);
        BaseMonitor.LJIIL(jSONObject, "code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "msg", str);
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "trace_log", extraLog);
        LiveTracingMonitor.LJ("ttlive_game_link_trace", LiveTracingMonitor.EventModule.GAME_LIVE, jSONObject, new JSONObject(), jSONObject2);
    }
}
