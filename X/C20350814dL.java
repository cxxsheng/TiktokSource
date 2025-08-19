package X;

import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.gamecp.ILiveGameTraceProxyService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20350814dL implements ILiveGameTraceProxyService {
    public final ILiveGameTraceMonitor LIZ;

    public C20350814dL() {
        ILiveGameTraceMonitor gameTraceMonitor;
        ILiveService service = Live.getService();
        if (service != null) {
            gameTraceMonitor = service.getGameTraceMonitor();
        } else {
            gameTraceMonitor = null;
        }
        this.LIZ = gameTraceMonitor;
    }

    @Override // com.ss.android.ugc.aweme.live.gamecp.ILiveGameTraceProxyService
    public final void reportTraceEvent(String business_type, String event_type, String step, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(business_type, "business_type");
        Intrinsics.checkNotNullParameter(event_type, "event_type");
        Intrinsics.checkNotNullParameter(step, "step");
        ILiveGameTraceMonitor iLiveGameTraceMonitor = this.LIZ;
        if (iLiveGameTraceMonitor != null) {
            iLiveGameTraceMonitor.reportTraceEvent(business_type, event_type, step, str, str2, str3, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
