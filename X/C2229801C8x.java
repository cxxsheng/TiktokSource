package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.cpapi.impl.handler.host.businessmethod.CallBusinessIpcProvider;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.util.ProcessUtils;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229801C8x extends AbstractC2229791C8w {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2229801C8x(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsSyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1C8w
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
                C1C91 c1c91 = new C1C91(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1c91.LIZ;
                if (apiCallbackData != null) {
                    return apiCallbackData;
                }
                C2229801C8x c2229801C8x = (C2229801C8x) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String str = c1c91.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
                JSONObject jSONObject = c1c91.LIZJ;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put(Constants.APP_ID, c2229801C8x.LIZ.getAppInfo().getAppId());
                SchemaInfo schemeInfo = c2229801C8x.LIZ.getAppInfo().getSchemeInfo();
                if (schemeInfo != null) {
                    jSONObject.put("business_extra", schemeInfo.getCustomField("business_extra"));
                }
                String str2 = c2229801C8x.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("methodName=");
                sb.append(str);
                sb.append(", params=");
                sb.append(jSONObject);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                if (ProcessUtils.isMainProcess()) {
                    return c2229801C8x.LIZ(c1c91, ((BdpBusinessMethodService) BdpManager.getInst().getService(BdpBusinessMethodService.class)).syncExecuteBusinessMethod(str, jSONObject));
                }
                return c2229801C8x.LIZ(c1c91, ((CallBusinessIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(CallBusinessIpcProvider.class)).executeBusinessMethodSync(str, jSONObject));
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CallBusinessMethodSync";
    }

    public final ApiCallbackData LIZ(C1C91 c1c91, IHostBusinessMethodExecutor.BusinessMethodResult businessMethodResult) {
        ApiCallbackData apiCallbackDataBuildOkResult;
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle eventName=");
        sb.append(c1c91.LIZIZ);
        sb.append(", result=");
        sb.append(businessMethodResult);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (businessMethodResult == null) {
            return buildInternalError("get null result");
        }
        int status = businessMethodResult.getStatus();
        if (status != 0) {
            String str2 = "F";
            if (status != 1) {
                ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                String apiName = getApiName();
                String errMsg = businessMethodResult.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                int errNo = businessMethodResult.getErrNo();
                int errCode = businessMethodResult.getErrCode();
                String errType = businessMethodResult.getErrType();
                if (errType != null) {
                    str2 = errType;
                }
                apiCallbackDataBuildOkResult = companion.createFail(apiName, errMsg, errNo, errCode, str2).build();
            } else {
                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("method %s not registered", null), 21100, 1, "F");
                builderCreateFail.responseData(null);
                apiCallbackDataBuildOkResult = builderCreateFail.build();
            }
        } else {
            apiCallbackDataBuildOkResult = buildOkResult(new SandboxJsonObject(businessMethodResult.getData()));
        }
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOkResult, "{\n            when (resu…}\n            }\n        }");
        return apiCallbackDataBuildOkResult;
    }
}
