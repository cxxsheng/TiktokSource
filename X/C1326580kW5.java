package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326580kW5 extends AbstractC1326600kW7 {
    public static void LIZ(Integer num, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        JSONObject jSONObjectPut = jSONObject.put("result", i).put("error_code", num);
        ApmAgent.monitorEvent("ep_classroom_plugin_install", jSONObjectPut, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ep_classroom_plugin_install", jSONObjectPut, "com.bytedance.ies.ugc.classroom_host_impl.bridge.check_plugin.ClassroomCheckPluginMethod", "com.bytedance.ies.ugc.classroom_host_impl.bridge.check_plugin.ClassroomCheckPluginMethod", "reportPluginInstall", "(ZLjava/lang/Integer;)V", "0");
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Hive hive = Hive.INSTANCE;
        hive.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.classroom")) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1326610kW8.class);
            ((InterfaceC1326610kW8) xBaseModelCreateXModel).setReady(Boolean.TRUE);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        hive.getPlugin("com.ss.android.ugc.aweme.classroom").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.0kW6
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) throws JSONException {
                boolean z = false;
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                boolean zCheckPluginInstalled = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.classroom");
                boolean zCheckPluginLoaded = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("com.ss.android.ugc.aweme.classroom");
                this.LIZ.getClass();
                C1326580kW5.LIZ(null, true);
                CompletionBlock<InterfaceC1326610kW8> completionBlock = callback;
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1326610kW8.class);
                InterfaceC1326610kW8 interfaceC1326610kW8 = (InterfaceC1326610kW8) xBaseModelCreateXModel2;
                if (zCheckPluginInstalled && zCheckPluginLoaded) {
                    z = true;
                }
                interfaceC1326610kW8.setReady(Boolean.valueOf(z));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" ClassroomCheckPluginMethod.handle -> Install plugin succeed ");
                sb.append(str);
                sb.append(" isPluginInstalled ");
                sb.append(zCheckPluginInstalled);
                sb.append(" isPluginLoaded ");
                sb.append(zCheckPluginLoaded);
                CrashlyticsWrapper.log(3, "log_tag_plugin", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: X.0jt3
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) throws JSONException {
                C1326580kW5 c1326580kW5 = this.LIZ;
                Integer numValueOf = Integer.valueOf(i);
                c1326580kW5.getClass();
                C1326580kW5.LIZ(numValueOf, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ClassroomCheckPluginMethod.handle -> Install plugin failed with errorCode: ");
                sb.append(i);
                CrashlyticsWrapper.log(6, "log_tag_plugin", StringBuilderCache.release(sb));
            }
        }).requireByUser("log_tag_plugin");
    }
}
