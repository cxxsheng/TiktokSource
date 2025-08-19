package X;

import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.lynx.tasm.LynxViewClientV2;
import com.lynx.tasm.performance.performanceobserver.PerformanceEntry;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547050qFg extends LynxViewClientV2 {
    public final String LIZ;

    public C1547050qFg(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
    }

    @Override // com.lynx.tasm.LynxViewClientV2
    public void onPerformanceEvent(PerformanceEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        super.onPerformanceEvent(entry);
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String sessionId = this.LIZ;
        HashMap<String, Object> hashMap = entry.toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap, "entry.toHashMap()");
        sLMonitorCompat.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (SLMonitorCompat.LIZIZ && C1547190qFu.LIZ.LIZJ.LIZ) {
            C1547190qFu.LIZ.LIZ(sessionId).LJI(MapsKt__MapsKt.toMutableMap(hashMap));
        }
    }
}
