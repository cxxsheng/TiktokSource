package X;

import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409010mf2 implements InterfaceC1417320msR, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1417320msR
    public final void cm(C2237351Cao traceMeta, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
        TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
    }
}
