package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.ReconnectMonitor;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0nl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451150nl0 {
    @JvmStatic
    public static void LIZ(int i) {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "push_url", ReconnectMonitor.LJIIIZ);
        BaseMonitor.LJIILIIL(jSONObject, "push_valid_time", ReconnectMonitor.LJIIJ);
        BaseMonitor.LJIILIIL(jSONObject, "push_start_time", ReconnectMonitor.LJIIJJI);
        BaseMonitor.LJIILIIL(jSONObject, "first_reconnect_time", ReconnectMonitor.LJIIL);
        BaseMonitor.LJIILIIL(jSONObject, "reconnect_duration", ReconnectMonitor.LJIILIIL);
        BaseMonitor.LJIILJJIL(jSONObject, "screen_state", ReconnectMonitor.LJIILJJIL.getValue());
        C936910aNa.LJIIIIZZ("ttlive_screenshot_reconnect_monitor", i, jSONObject);
    }
}
