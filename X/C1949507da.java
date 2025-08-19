package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1949507da {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "msg", msg);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        BaseMonitor.LJIIL(jSONObject3, "status_code", 0);
        LiveTracingMonitor.LJ("ttlive_anchor_screenshot_bw_probe_track", LiveTracingMonitor.EventModule.GAME_LIVE, jSONObject3, jSONObject2, jSONObject);
    }
}
