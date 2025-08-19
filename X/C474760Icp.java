package X;

import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Icp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474760Icp extends AbsAsyncApiHandler {
    public final String LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String strOptString;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object param = apiInvokeInfo.getParam("taskConfig", JSONObject.class);
        if ((param instanceof JSONObject) && (strOptString = ((JSONObject) param).optString("key")) != null && strOptString.length() != 0) {
            TaskConfig taskConfig = new TaskConfig(strOptString);
            JSONObject jSONObject = new JSONObject();
            Object param2 = apiInvokeInfo.getParam("data", JSONObject.class);
            if (param2 instanceof JSONObject) {
                jSONObject = (JSONObject) param2;
            }
            HashMap map = new HashMap();
            Object param3 = apiInvokeInfo.getParam("imgData", JSONObject.class);
            if (param3 instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) param3;
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "imgDataTemp.keys()");
                while (itKeys.hasNext()) {
                    String it = itKeys.next();
                    String value = jSONObject2.optString(it);
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    if (value.length() > 0) {
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        map.put(it, value);
                    }
                }
            }
            ((IRegulusApiService) BdpManager.getInst().getService(IRegulusApiService.class)).runPitayaTask(taskConfig, jSONObject, map, new TaskResultCallback() { // from class: X.0Ico
                @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
                public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject3, JSONObject jSONObject4, PitayaPackageInfo pitayaPackageInfo) throws JSONException {
                    String summary;
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put("success", Boolean.valueOf(z));
                    JSONObject jSONObject5 = null;
                    if (strategyError != null) {
                        summary = strategyError.getSummary();
                    } else {
                        summary = null;
                    }
                    sandboxJsonObject.put("error", summary);
                    sandboxJsonObject.put("outputData", jSONObject3);
                    sandboxJsonObject.put("extraParams", jSONObject4);
                    if (pitayaPackageInfo != null) {
                        jSONObject5 = new JSONObject();
                        jSONObject5.put("name", pitayaPackageInfo.LIZIZ);
                        jSONObject5.put("version", pitayaPackageInfo.LIZJ);
                        jSONObject5.put("deployment", pitayaPackageInfo.LIZLLL);
                    }
                    sandboxJsonObject.put("packageInfo", jSONObject5);
                    if (DebugUtil.DEBUGLOG) {
                        String str = this.LIZ.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("runPitayaTask result：");
                        sb.append(sandboxJsonObject);
                        BdpLogger.d(str, StringBuilderCache.release(sb));
                    }
                    this.LIZ.callbackOk(sandboxJsonObject);
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param ");
        sb.append("taskConfig.key");
        sb.append(" is required");
        callbackFail(StringBuilderCache.release(sb), 20000, 99, "D");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C474760Icp(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "RegulusAPI-RunPitayaTaskApiHandler";
    }
}
