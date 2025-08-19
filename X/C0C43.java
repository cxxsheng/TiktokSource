package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0C43, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C43 implements InterfaceC311650C3k {
    public static final C0C43 LIZ = new C0C43();

    public final void LIZ(int i, String event, String statusMsg, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trace, isAnchor: ");
        sb.append(z);
        sb.append(", event: ");
        sb.append(event);
        sb.append(", statusCode: ");
        sb.append(i);
        sb.append(", statusMsg: ");
        sb.append(statusMsg);
        ALogger.i("LinkMicXplayBasicTraceMonitor", StringBuilderCache.release(sb));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.InteractXplay, MultiTraceData$TraceEvent.InteractXplay, event, i, statusMsg, new JSONObject(), 64);
    }
}
