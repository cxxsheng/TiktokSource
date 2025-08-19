package com.bytedance.android.live.network.impl.interceptor;

import X.C2359291HGy;
import X.C284520Ayl;
import X.C630990OiE;
import X.C667850Q1k;
import android.text.TextUtils;
import com.bytedance.android.live.network.MonitorTimeCostCallAdapterFactoryV2;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class DelegateInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        String value;
        Request request = chain.request();
        Intrinsics.checkNotNullParameter(request, "request");
        Header firstHeader = request.getFirstHeader("live_monitor_cost_call_adapter_key");
        if (firstHeader == null || (value = firstHeader.getValue()) == null) {
            value = "";
        }
        String str = (String) ((ConcurrentHashMap) MonitorTimeCostCallAdapterFactoryV2.LIZIZ).remove(value);
        Request.Builder builderNewBuilder = request.newBuilder();
        ArrayList arrayList = new ArrayList(request.getHeaders());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!TextUtils.equals(((Header) next).getName(), "live_monitor_cost_call_adapter_key")) {
                arrayList2.add(next);
            }
        }
        builderNewBuilder.headers(arrayList2);
        Request requestBuild = builderNewBuilder.build();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SsResponse ssResponseProceed = chain.proceed(requestBuild);
        if (!TextUtils.isEmpty(str)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            HashMap map = new HashMap(4);
            map.put(Scene.SCENE_SERVICE, str);
            map.put("duration", String.valueOf(jCurrentTimeMillis2));
            C2359291HGy.LIZLLL().sendLog("network_request_receiving_time_cost", map, new Object[0]);
        }
        long jLIZ = 0;
        long jLIZ2 = 0;
        for (Header header : ssResponseProceed.headers()) {
            if ("Webcast-Ntp-T2".equalsIgnoreCase(header.getName())) {
                jLIZ = C284520Ayl.LIZ(header.getValue());
            } else if ("Webcast-Ntp-T3".equalsIgnoreCase(header.getName())) {
                jLIZ2 = C284520Ayl.LIZ(header.getValue());
            }
        }
        if (jLIZ > 0 && jLIZ2 > 0) {
            C630990OiE c630990OiE = C630990OiE.LIZ;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            c630990OiE.getClass();
            long j = jLIZ - jCurrentTimeMillis;
            long j2 = 2;
            C630990OiE.LIZIZ = (j - (jCurrentTimeMillis3 - jLIZ2)) / j2;
            C667850Q1k.LIZ = (j - (System.currentTimeMillis() - jLIZ2)) / j2;
        }
        return ssResponseProceed;
    }
}
