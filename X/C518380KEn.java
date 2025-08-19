package X;

import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518380KEn extends AbstractC518360KEl {
    public static String d = "";
    public static final HashMap<String, C518390KEo> e = new HashMap<>();

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
        ArrayList<C1529230pmw> arrayList;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        InterfaceC518370KEm params = (InterfaceC518370KEm) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_predefine_monitor", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setUrl(d);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", d);
            jSONObject.put("group", params.getGroup());
            jSONObject.put("time_cull", params.getTimeCull());
            jSONObject.put("fe_duration", params.getFeDuration());
            jSONObject.put("schema_pkgs", params.getSchemaPkgs());
            jSONObject.put("schema_pkg_num", params.getSchemaPkgNum());
            jSONObject.put("predefine_pkgs", params.getPredefinePkgs());
            jSONObject.put("predefine_pkg_num", params.getPredefinePkgNum());
            jSONObject.put("predefine_state", params.getPredefineState());
            jSONObject.put(MiPushMessage.KEY_EXTRA, params.getExtra());
            HashMap<String, C518390KEo> map = e;
            C518390KEo c518390KEo = map.get(d);
            if (c518390KEo != null) {
                arrayList = c518390KEo.LIZJ;
            } else {
                arrayList = null;
            }
            jSONObject.put("client_file_preload_duration", String.valueOf(arrayList));
            C518390KEo c518390KEo2 = map.get(d);
            if (c518390KEo2 != null) {
                boolValueOf = Boolean.valueOf(c518390KEo2.LIZ);
            } else {
                boolValueOf = null;
            }
            jSONObject.put("client_meta_fetch", boolValueOf);
            C518390KEo c518390KEo3 = map.get(d);
            if (c518390KEo3 != null) {
                boolValueOf2 = Boolean.valueOf(c518390KEo3.LIZIZ);
            } else {
                boolValueOf2 = null;
            }
            reportInfo.setMetrics(jSONObject.put("client_predefine_enable", boolValueOf2));
            iMonitorReportService.report(reportInfo);
        }
        InterfaceC518340KEj interfaceC518340KEj = (InterfaceC518340KEj) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC518340KEj.class));
        interfaceC518340KEj.setCode(1);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC518340KEj, null, 2, null);
    }
}
