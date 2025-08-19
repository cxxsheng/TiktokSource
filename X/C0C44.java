package X;

import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0C44, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C44 implements InterfaceC644650PAe {
    public static final C0C44 LIZ = new C0C44();

    public static String LIZIZ(Throwable th) {
        C1430760nE7 response;
        String str;
        if (th instanceof CustomApiServerException) {
            String xTtLogId = ((CustomApiServerException) th).getXTtLogId();
            Intrinsics.checkNotNull(xTtLogId);
            return xTtLogId;
        }
        if ((th instanceof ResponseNoDataException) && (response = ((ResponseNoDataException) th).getResponse()) != null && (str = response.logId) != null) {
            return str;
        }
        return "";
    }

    @Override // X.InterfaceC644650PAe
    public final void LIZ(int i, String event, String statusMsg, boolean z) {
        MultiTraceData$TraceEvent multiTraceData$TraceEvent;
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
        ALogger.i("LinkMicGameTraceMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = MultiTraceData$TraceBusiness.MultiRevenue;
        if (z) {
            multiTraceData$TraceEvent = MultiTraceData$TraceEvent.AnchorCloudGame;
        } else {
            multiTraceData$TraceEvent = MultiTraceData$TraceEvent.GuestCloudGame;
        }
        C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, event, i, statusMsg, jSONObject, 64);
    }
}
