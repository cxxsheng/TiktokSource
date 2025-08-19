package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531230Kli extends AbstractC531200Klf {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
        Integer numValueOf;
        InterfaceC531240Klj params = (InterfaceC531240Klj) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            if (params.getLogType().length() != 0 && params.getStatus() != null && params.getValue() != null) {
                String logType = params.getLogType();
                String service = params.getService();
                if (service == null) {
                    service = "";
                }
                Number status = params.getStatus();
                if (status != null) {
                    numValueOf = Integer.valueOf(status.intValue());
                } else {
                    numValueOf = null;
                }
                if (Intrinsics.areEqual("service_monitor", logType) && service.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("service is required while log_type=");
                    sb.append(logType);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb), null, 4, null);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", numValueOf);
                jSONObject.put("value", new JSONObject(params.getValue()));
                try {
                    if (service.length() > 0) {
                        jSONObject.put("service", service);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.log.XReportMonitorLogMethod", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                MonitorUtils.monitorCommonLog(logType, jSONObject);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531210Klg.class)), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.log.XReportMonitorLogMethod", "h", "java/lang/NullPointerException", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
    }
}
