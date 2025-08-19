package X;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565880qk3 {
    public static void LIZ(String serviceName, JSONObject category, JSONObject metric) {
        C1565900qk5 c1565900qk5;
        SDKMonitor sDKMonitor;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (c1565900qk5 = c190bLIZ.LJIIIIZZ) != null && (sDKMonitor = c1565900qk5.LIZ) != null) {
            sDKMonitor.monitorEvent(serviceName, category, metric, null);
        }
    }
}
