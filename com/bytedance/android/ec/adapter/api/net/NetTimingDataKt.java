package com.bytedance.android.ec.adapter.api.net;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class NetTimingDataKt {
    public static final JSONObject buildNetMetrics(NetTimingData netTimingData) throws JSONException {
        Intrinsics.checkNotNullParameter(netTimingData, "<this>");
        JSONObject jSONObject = new JSONObject();
        buildNetMetrics(netTimingData, jSONObject);
        return jSONObject;
    }

    public static final JSONObject buildNetMetrics(NetTimingData netTimingData, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(netTimingData, "<this>");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Long l = netTimingData.LIZ;
        if (l != null) {
            jsonObject.put("net_duration", l.longValue());
        }
        Long l2 = netTimingData.LIZIZ;
        if (l2 != null) {
            jsonObject.put("parse_duration", l2.longValue());
        }
        Long l3 = netTimingData.LIZJ;
        if (l3 != null) {
            jsonObject.put("timing_connect", l3.longValue());
        }
        Long l4 = netTimingData.LIZLLL;
        if (l4 != null) {
            jsonObject.put("timing_dns", l4.longValue());
        }
        Long l5 = netTimingData.LJ;
        if (l5 != null) {
            jsonObject.put("timing_ssl", l5.longValue());
        }
        Long l6 = netTimingData.LJFF;
        if (l6 != null) {
            jsonObject.put("timing_send", l6.longValue());
        }
        Long l7 = netTimingData.LJI;
        if (l7 != null) {
            jsonObject.put("timing_waiting", l7.longValue());
        }
        Long l8 = netTimingData.LJII;
        if (l8 != null) {
            jsonObject.put("timing_receive", l8.longValue());
        }
        return jsonObject;
    }
}
