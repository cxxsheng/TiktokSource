package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239121Cdf {
    public static void LIZ(String errType, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(errType, "errType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "decode_err");
        jSONObject.put("err_type", errType);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        jSONObject.put("content_type", str2);
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.monitorEvent("ec_live_message_usability", jSONObject, null, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorMessageError: contentType=");
        sb.append(str);
        sb.append(", errType=");
        sb.append(errType);
        ECExceptionMonitor.ensureNotReachHere(new AssertionError(StringBuilderCache.release(sb)));
    }
}
