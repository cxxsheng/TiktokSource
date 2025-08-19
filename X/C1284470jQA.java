package X;

import android.content.Context;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0jQA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284470jQA implements BdpMonitorService {
    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService
    public final BdpMonitor createMonitor(final Context context, final String str, final JSONObject jSONObject, final List<String> list) {
        return new BdpMonitor(context, str, jSONObject, list) { // from class: X.0jQ7
            public final SDKMonitor LIZ;

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void flushBuffer() {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.flushBuffer();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void flushReport() {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.flushReport();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorCommonLog(String str2, JSONObject jSONObject2) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorCommonLog(str2, jSONObject2);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorDuration(String str2, JSONObject jSONObject2, JSONObject jSONObject3) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorDuration(str2, jSONObject2, jSONObject3);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorStatusRate(String str2, int i, JSONObject jSONObject2) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorStatusRate(str2, i, jSONObject2);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorEvent(String str2, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorEvent(str2, jSONObject2, jSONObject3, jSONObject4);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorStatusAndDuration(String str2, int i, JSONObject jSONObject2, JSONObject jSONObject3) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorStatusAndDuration(str2, i, jSONObject2, jSONObject3);
                }
            }

            {
                SDKMonitorUtils.setConfigUrl(str, list);
                SDKMonitorUtils.initMonitor(context, str, jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0jQB
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final Map<String, String> getCommonParams() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final String getSessionId() {
                        return null;
                    }
                });
                this.LIZ = SDKMonitorUtils.getInstance(str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorApiError(Long l, Long l2, String str2, String str3, String str4, int i, JSONObject jSONObject2) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorApiError(l.longValue(), l2.longValue(), str2, str3, str4, i, jSONObject2);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor
            public final void monitorSLA(Long l, Long l2, String str2, String str3, String str4, int i, JSONObject jSONObject2) {
                SDKMonitor sDKMonitor = this.LIZ;
                if (sDKMonitor != null) {
                    sDKMonitor.monitorSLA(l.longValue(), l2.longValue(), str2, str3, str4, i, jSONObject2);
                }
            }
        };
    }
}
