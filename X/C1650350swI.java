package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0swI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650350swI implements InterfaceC1639920sfT, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1639920sfT
    public final void vi(String serviceName, String eventModule, JSONObject category, JSONObject metric, JSONObject extraLog, String eventType) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extraLog, "extraLog");
        LiveTracingMonitor.LJFF(serviceName, eventModule, category, metric, extraLog, eventType);
    }
}
