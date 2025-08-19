package X;

import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239091Cdc {
    public final long LIZ;
    public final InterfaceC2239111Cde LIZIZ;

    public C2239091Cdc(long j, InterfaceC2239111Cde router) {
        Intrinsics.checkNotNullParameter(router, "router");
        this.LIZ = j;
        this.LIZIZ = router;
    }

    public final void LIZ(String str, boolean z) {
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("run_time", System.currentTimeMillis() - this.LIZ);
            this.LIZIZ.tag();
            jSONObject.put("tag", "iesec_goods_detail");
            jSONObject.put("js_enable", this.LIZIZ.settings().enableJs());
            jSONObject.put("js_success", z);
            jSONObject.put("error_reason", str);
            iECMonitorService.monitorEvent("iesec_eztf_invoke_quality", jSONObject, null, null);
        }
    }
}
