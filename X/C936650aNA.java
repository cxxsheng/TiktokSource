package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.MultiTraceBlackList;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936650aNA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(MultiTraceData$TraceBusiness traceBusiness, MultiTraceData$TraceEvent traceEvent, String traceStep, int i, String str, JSONObject jSONObject, int i2) {
        LinkedHashMap traceIndexMap;
        JSONObject extraInfo = jSONObject;
        String str2 = str;
        int i3 = i;
        if ((i2 & 8) != 0) {
            i3 = 0;
        }
        if ((i2 & 16) != 0) {
            str2 = "";
        }
        if ((i2 & 32) != 0) {
            extraInfo = new JSONObject();
        }
        if ((i2 & 64) != 0) {
            traceIndexMap = new LinkedHashMap();
        } else {
            traceIndexMap = null;
        }
        Intrinsics.checkNotNullParameter(traceBusiness, "traceBusiness");
        Intrinsics.checkNotNullParameter(traceEvent, "traceEvent");
        Intrinsics.checkNotNullParameter(traceStep, "traceStep");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(traceIndexMap, "traceIndexMap");
        LIZ(traceBusiness.getBusName(), traceEvent.getEventName(), traceStep, i3, str2, extraInfo, traceIndexMap);
    }

    public static void LIZ(String traceBusiness, String traceEvent, String traceStep, int i, String str, JSONObject extraInfo, Map traceIndexMap) {
        String currentUserIdStr;
        String ownerUserIdString;
        String idStr;
        IRoom value;
        IRoom value2;
        Intrinsics.checkNotNullParameter(traceBusiness, "traceBusiness");
        Intrinsics.checkNotNullParameter(traceEvent, "traceEvent");
        Intrinsics.checkNotNullParameter(traceStep, "traceStep");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(traceIndexMap, "traceIndexMap");
        C1957207ep.LIZ(extraInfo);
        C0CKU.LIZ(extraInfo);
        C309370Bxk.LIZ(extraInfo);
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(traceEvent, traceBusiness);
        c929660aBtLIZ.LJ = "webcast_client_multi_scene";
        c929660aBtLIZ.LJFF = traceStep;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value2 = room.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = null;
        }
        c929660aBtLIZ.LJII = ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        c929660aBtLIZ.LJI = idStr;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = str;
        c929660aBtLIZ.LJIIJJI = traceIndexMap;
        C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
        if (!C0C7H.LJIIJ().LJIIL()) {
            MultiTraceBlackList multiTraceBlackList = (MultiTraceBlackList) C668970Q5s.x0.getValue(null, C668970Q5s.LIZ[308]);
            if (multiTraceBlackList.getBusinessBlackList().contains(c2237351CaoLIZ.LIZIZ) || multiTraceBlackList.getEventBlackList().contains(c2237351CaoLIZ.LIZ) || CollectionsKt___CollectionsKt.contains(multiTraceBlackList.getStepBlackList(), c2237351CaoLIZ.LJFF)) {
                ALogger.w("MultiTraceMonitor", "current trace event in blackList skip");
                return;
            }
        }
        TraceMonitor.monitorEvent(c2237351CaoLIZ, extraInfo);
    }

    @Deprecated(message = "新增trace使用多人场景monitor接口上报")
    public static void LIZJ(LinkMonitorData linkMonitorData, String productId, String businessType, JSONObject extra, LiveTracingMonitor.EventModule eventModule, int i, String statusMsg) {
        String currentUserIdStr;
        String ownerUserIdString;
        IRoom value;
        IRoom value2;
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tracing_event_type", linkMonitorData.getServiceName());
        linkedHashMap.put("tracing_event_module", eventModule.getName());
        linkedHashMap.put("tracing_common_key", C0CKT.LJJIII(linkMonitorData.getEventType()));
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(linkMonitorData.getServiceName(), businessType);
        c929660aBtLIZ.LIZJ = extra.optString("channel_id");
        c929660aBtLIZ.LIZLLL = extra.optString("log_id");
        c929660aBtLIZ.LJ = productId;
        c929660aBtLIZ.LJFF = linkMonitorData.getEventTypeValue();
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String idStr = null;
        if (room == null || (value2 = room.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = null;
        }
        c929660aBtLIZ.LJII = ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            idStr = value.getIdStr();
        }
        c929660aBtLIZ.LJI = idStr;
        c929660aBtLIZ.LJIIJJI = linkedHashMap;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = statusMsg;
        TraceMonitor.monitorEvent(c929660aBtLIZ.LIZ(), extra);
    }
}
