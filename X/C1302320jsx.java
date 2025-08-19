package X;

import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302320jsx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.android.xrtc.utils.XrHostMonitorUtils", "com.bytedance.android.xrtc.utils.XrHostMonitorUtils", "monitorUpload", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        XrALogGlobal.LIZ.LJ("XrHostMonitorUtils", "monitorUpload key=" + str + ", param=" + jSONObject, true);
    }

    public static void LIZ(int i, String str, String pluginStatus) {
        Intrinsics.checkNotNullParameter(pluginStatus, "pluginStatus");
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 115029) {
                if (iHashCode != 106433028) {
                    if (iHashCode != 1852186250 || !str.equals("action_bar")) {
                        return;
                    }
                } else if (!str.equals("panel")) {
                    return;
                }
            } else if (!str.equals("top")) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("click_from", str);
            eventMapBuilderNewBuilder.appendParam("mode", i);
            eventMapBuilderNewBuilder.appendParam("is_xrtc_plugin_ready", pluginStatus);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("xrtc_plugin_load_info", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xrtc.utils.XrHostMonitorUtils", "com.bytedance.android.xrtc.utils.XrHostMonitorUtils", "logXrtcPluginLoadInfo", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
        }
    }
}
