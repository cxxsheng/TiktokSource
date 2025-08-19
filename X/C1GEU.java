package X;

import Y.ACallableS436S0100000_50;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GEU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GEU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(PoiLynxKitReportInfo poiLynxKitReportInfo) {
        Task.callInBackground(new ACallableS436S0100000_50(poiLynxKitReportInfo, 0));
    }

    public static void LIZJ(PoiLynxKitReportInfo info) throws JSONException {
        String[] teaWhiteList;
        Intrinsics.checkNotNullParameter(info, "info");
        String eventName = info.getEventName();
        if (eventName != null && eventName.length() != 0 && (teaWhiteList = CubeSettings.LIZIZ().getTeaWhiteList()) != null && ArraysKt___ArraysKt.contains(teaWhiteList, eventName)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            JSONObject metrics = info.getMetrics();
            if (metrics != null) {
                Iterator<String> itKeys = metrics.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, metrics.opt(next));
                }
            }
            JSONObject jSONObjectLIZ = LIZ(info.getUrl(), info.getEnterFrom(), info.getCategory());
            Iterator<String> itKeys2 = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                eventMapBuilderNewBuilder.appendParam(next2, jSONObjectLIZ.opt(next2));
            }
            eventMapBuilderNewBuilder.appendParam("url", C605002Hl.LIZ(info.getUrl()));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ(eventName, mapBuilder);
        }
    }

    public static JSONObject LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!jSONObject.has("_full_url")) {
            jSONObject.put("_full_url", str);
        }
        if (!jSONObject.has("view_type")) {
            jSONObject.put("view_type", "card");
        }
        jSONObject.put("_container", "poi_custom");
        jSONObject.put("hybrid_platform", "lynx");
        if (!jSONObject.has("enter_from")) {
            jSONObject.put("enter_from", str2);
        }
        return jSONObject;
    }
}
