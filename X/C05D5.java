package X;

import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05D5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05D5 {
    public static void LIZ(long j) {
        PluginProperty<Map<String, Long>> pluginProperty = LivePluginProperties.LJJ;
        Map<String, Long> mapLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        mapLIZ.put("show_times", Long.valueOf(j));
        Map<String, Long> mapLIZ2 = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ2, "getValue(...)");
        mapLIZ2.put("last_show_time", Long.valueOf(System.currentTimeMillis()));
    }
}
