package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294960BaV {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.PAID_LINK_MIC;

    public static long LIZIZ(long j) {
        if (j <= 0 || j >= System.currentTimeMillis()) {
            return 0L;
        }
        return System.currentTimeMillis() - j;
    }

    public static void LIZJ(String requestPage) throws JSONException {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_page", requestPage);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.OpenNormalPaidApplyPanel, jSONObject, LIZ, 0, null, false, null, 120);
    }

    public static void LIZ(int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mode", i2);
        jSONObject.put("state", i);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.AddPriceButtonClick, jSONObject, LIZ, 0, null, false, null, 120);
    }
}
