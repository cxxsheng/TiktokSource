package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Q38, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q38 {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static MultiSceneEnterRoomStatisticsUtils LIZIZ() {
        Object value;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ = C309360Bxj.LJFF().LJIIJ();
        if (interfaceC1162704ZyLJIIJ != null) {
            value = interfaceC1162704ZyLJIIJ.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof MultiSceneEnterRoomStatisticsUtils)) {
            return null;
        }
        return (MultiSceneEnterRoomStatisticsUtils) value;
    }

    public static void LIZ() {
        long jLJFF;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZIZ = LIZIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZIZ != null) {
            jLJFF = multiSceneEnterRoomStatisticsUtilsLIZIZ.LJFF();
        } else {
            jLJFF = 0;
        }
        LIZ = jLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multilink dynamic widget start: ");
        sb.append(System.currentTimeMillis() - LIZ);
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
    }

    public static void LJ(String lynxUrl, String cardType, String bizId) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load card:");
        sb.append(cardType);
        sb.append("_biz:");
        sb.append(bizId);
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "card_create");
        linkedHashMap.put("card_type", cardType);
        linkedHashMap.put("biz_id", bizId);
        MiddlewareLiveLogger.inst().sendLog("livesdk_multilink_dynamic_element", linkedHashMap, IRoom.class, C274780Aj3.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hybridCardLoadStart, bizId: ");
        sb2.append(bizId);
        sb2.append(", cardType: ");
        sb2.append(cardType);
        sb2.append(", lynxUrl: ");
        sb2.append(lynxUrl);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb2));
        if (C0Q37.LIZ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lynx_url", lynxUrl);
            jSONObject.put("biz_id", bizId);
            jSONObject.put("card_type", cardType);
            String str = String.format("hybridCardLoadStart, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_element_load_start", 0, null, jSONObject, 88);
        }
    }

    public static void LJI(long j, String lynxUrl, String cardType, String bizId) throws JSONException {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card:");
        sb.append(cardType);
        sb.append("_biz:");
        sb.append(bizId);
        sb.append(" unload");
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_type", cardType);
        linkedHashMap.put("biz_id", bizId);
        linkedHashMap.put("duration", String.valueOf(j));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hybridCardUnload, bizId: ");
        sb2.append(bizId);
        sb2.append(", cardType: ");
        sb2.append(cardType);
        sb2.append(", lynxUrl: ");
        sb2.append(lynxUrl);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb2));
        if (C0Q37.LIZ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lynx_url", lynxUrl);
            jSONObject.put("biz_id", bizId);
            jSONObject.put("card_type", cardType);
            String str = String.format("hybridCardInnerError, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_element_unload", 0, null, jSONObject, 88);
        }
    }

    public static void LJFF(long j, String lynxUrl, String cardType, String bizId) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success load card:");
        sb.append(cardType);
        sb.append("_biz:");
        sb.append(bizId);
        sb.append(" useTime:");
        sb.append(j);
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "card_load_success");
        linkedHashMap.put("card_type", cardType);
        linkedHashMap.put("biz_id", bizId);
        linkedHashMap.put("duration", String.valueOf(j));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(cardType);
        sb2.append('_');
        sb2.append(bizId);
        sb2.append("_load_suc");
        linkedHashMap.put("loaded_element", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dynamic load ");
        sb3.append(cardType);
        sb3.append(" card suc: ");
        sb3.append(System.currentTimeMillis() - LIZ);
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb3));
        MiddlewareLiveLogger.inst().sendLog("livesdk_multilink_dynamic_element", linkedHashMap, IRoom.class, C274780Aj3.class);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("hybridCardLoadSuccess, bizId: ");
        sb4.append(bizId);
        sb4.append(", cardType: ");
        sb4.append(cardType);
        sb4.append(", duration: ");
        sb4.append(j);
        sb4.append(", lynxUrl: ");
        sb4.append(lynxUrl);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb4));
        if (C0Q37.LIZ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lynx_url", lynxUrl);
            jSONObject.put("biz_id", bizId);
            jSONObject.put("card_type", cardType);
            jSONObject.put("duration", j);
            String str = String.format("hybridCardLoadSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_element_load_success", 0, null, jSONObject, 88);
        }
    }

    public static void LIZLLL(long j, String lynxUrl, String cardType, String bizId, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail load card:");
        sb.append(cardType);
        sb.append("_biz:");
        sb.append(bizId);
        sb.append(" useTime:");
        sb.append(j);
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "card_load_fail");
        linkedHashMap.put("card_type", cardType);
        linkedHashMap.put("biz_id", bizId);
        linkedHashMap.put("duration", String.valueOf(j));
        MiddlewareLiveLogger.inst().sendLog("livesdk_multilink_dynamic_element", linkedHashMap, IRoom.class, C274780Aj3.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hybridCardLoadFail, bizId: ");
        sb2.append(bizId);
        sb2.append(", cardType: ");
        sb2.append(cardType);
        sb2.append(", duration: ");
        sb2.append(j);
        sb2.append(", lynxUrl: ");
        sb2.append(lynxUrl);
        sb2.append(", reason: ");
        sb2.append(str);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb2));
        if (C0Q37.LIZ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lynx_url", lynxUrl);
            jSONObject.put("biz_id", bizId);
            jSONObject.put("card_type", cardType);
            jSONObject.put("duration", j);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            String str2 = String.format("hybridCardLoadFail, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            ALogger.d("MultiLinkDynamicFullLinkMonitor", str2);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_element_load_fail", 0, null, jSONObject, 88);
        }
    }

    public static void LIZJ(long j, String actionType, int i, String lynxUrl, String cardType, String bizId, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card:");
        sb.append(cardType);
        sb.append("_biz:");
        sb.append(bizId);
        sb.append(" inner error errorCode:");
        sb.append(i);
        sb.append(" errMsg:");
        sb.append(errorMessage);
        ALogger.e("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", actionType);
        linkedHashMap.put("card_type", cardType);
        linkedHashMap.put("biz_id", bizId);
        linkedHashMap.put("duration", String.valueOf(j));
        linkedHashMap.put("error_code", String.valueOf(i));
        MiddlewareLiveLogger.inst().sendLog("livesdk_multilink_dynamic_element", linkedHashMap, IRoom.class, C274780Aj3.class);
        Integer numValueOf = Integer.valueOf(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hybridCardInnerError, bizId: ");
        sb2.append(bizId);
        sb2.append(", cardType: ");
        sb2.append(cardType);
        sb2.append(", lynxUrl: ");
        sb2.append(lynxUrl);
        sb2.append(", errorCode: ");
        sb2.append(numValueOf);
        sb2.append(", errorMessage: ");
        sb2.append(errorMessage);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb2));
        if (C0Q37.LIZ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lynx_url", lynxUrl);
            jSONObject.put("biz_id", bizId);
            jSONObject.put("card_type", cardType);
            jSONObject.put("error_code", numValueOf);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, errorMessage);
            String str = String.format("hybridCardInnerError, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_element_inner_error", 0, null, jSONObject, 88);
        }
    }
}
