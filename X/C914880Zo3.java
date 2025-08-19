package X;

import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "user TraceMonitor")
/* renamed from: X.0Zo3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914880Zo3 {
    public static final TraceMonitorConfig LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        return LIZ.getEnable();
    }

    static {
        TraceMonitorConfig value = LiveInfraSettingKeys.LIVE_TRACE_MONITOR_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value;
    }

    @JvmStatic
    public static final void LIZIZ(C2237351Cao traceMeta, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        TraceMonitor.LJI(traceMeta, null, null, jSONObject);
    }
}
