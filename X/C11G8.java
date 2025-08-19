package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpHybridMonitorService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import org.json.JSONObject;

/* renamed from: X.11G8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G8 implements BdpHybridMonitorService {
    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpHybridMonitorService
    public final void hybridMonitorEvent(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpHybridMonitorService
    public final void hybridMonitorEvent(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
    }
}
