package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531150Kla extends AbstractC531160Klb {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
        InterfaceC531170Klc params = (InterfaceC531170Klc) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (params.getLogType().length() != 0 && params.getStatus() != null && params.getValue() != null) {
                String logType = params.getLogType();
                String service = params.getService();
                if (service == null) {
                    service = "";
                }
                if (params.getStatus() != null) {
                    Number status = params.getStatus();
                    Intrinsics.checkNotNull(status);
                    int iAsDouble = (int) asDouble(status);
                    if (Intrinsics.areEqual("service_monitor", logType) && service.length() == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("service is required while log_type=");
                        sb.append(logType);
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb), null, 4, null);
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", iAsDouble);
                    jSONObject.put("value", new JSONObject(params.getValue()));
                    try {
                        if (service.length() > 0) {
                            jSONObject.put("service", service);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.log.idl3.XReportMonitorLogMethod", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    MonitorUtils.monitorCommonLog(logType, jSONObject);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531180Kld.class)), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.log.idl3.XReportMonitorLogMethod", "h", "java/lang/NullPointerException", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
    }
}
