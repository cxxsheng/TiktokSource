package cn.ever.cloud.utils.monitor;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class SimpleMonitor implements MonitorDelegate {
    @Override // cn.ever.cloud.utils.monitor.MonitorDelegate
    public void ensureNotNull(Object obj) {
    }

    @Override // cn.ever.cloud.utils.monitor.MonitorDelegate
    public void ensureNotReachHere(String str) {
    }

    @Override // cn.ever.cloud.utils.monitor.MonitorDelegate
    public void onEvent(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // cn.ever.cloud.utils.monitor.MonitorDelegate
    public void onSendMonitor(String serviceName, JSONObject numericJson, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(numericJson, "numericJson");
    }
}
