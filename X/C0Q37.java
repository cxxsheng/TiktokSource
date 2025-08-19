package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Q37, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q37 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (C309430Bxq.LJJI() || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn() || C0Q6W.LJJLIIIJJIZ().getEnableFullLinkReport()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadSubWidget, bizId: ");
        sb.append(bizId);
        sb.append(", source: ");
        sb.append("jsb");
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb));
        if (!LIZ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz_id", bizId);
        jSONObject.put("source", "jsb");
        String str = String.format("loadSubWidget, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_native_sub_widget_load", 0, null, jSONObject, 88);
    }

    public static void LIZJ(String bizId, String source) throws JSONException {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadSubWidget, bizId: ");
        sb.append(bizId);
        sb.append(", source: ");
        sb.append(source);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb));
        if (!LIZ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz_id", bizId);
        jSONObject.put("source", source);
        String str = String.format("unloadSubWidget, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_native_sub_widget_unload", 0, null, jSONObject, 88);
    }
}
