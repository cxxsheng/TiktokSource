package X;

import X.C2229811C8y;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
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

/* renamed from: X.1C8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229811C8y extends AbstractC2229821C8z {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2229811C8y(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1C8z
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
                final C1C90 c1c90 = new C1C90(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1c90.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                final C2229811C8y c2229811C8y = (C2229811C8y) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String str = c1c90.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
                JSONObject jSONObject = c1c90.LIZJ;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put(Constants.APP_ID, c2229811C8y.LIZ.getAppInfo().getAppId());
                SchemaInfo schemeInfo = c2229811C8y.LIZ.getAppInfo().getSchemeInfo();
                if (schemeInfo != null) {
                    jSONObject.put("business_extra", schemeInfo.getCustomField("business_extra"));
                }
                String str2 = c2229811C8y.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("methodName=");
                sb.append(str);
                sb.append(", params=");
                sb.append(jSONObject);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                if (ProcessUtils.isMainProcess()) {
                    ((BdpBusinessMethodService) BdpManager.getInst().getService(BdpBusinessMethodService.class)).asyncExecuteBusinessMethod(str, jSONObject, new IHostBusinessMethodExecutor.IHostBusinessMethodCallback() { // from class: X.1C93
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor.IHostBusinessMethodCallback
                        public final void onResponse(IHostBusinessMethodExecutor.BusinessMethodResult businessMethodResult) {
                            c2229811C8y.LIZ(c1c90, businessMethodResult);
                        }
                    });
                } else {
                    ((CallBusinessIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(CallBusinessIpcProvider.class)).executeBusinessMethod(str, jSONObject, new IpcBaseCallback<IHostBusinessMethodExecutor.BusinessMethodResult>() { // from class: com.bytedance.bdp.cpapi.impl.handler.host.businessmethod.CallBusinessMethodApiHandler$handleApi$2
                        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                        public void onResponse(int i, String str3, IHostBusinessMethodExecutor.BusinessMethodResult businessMethodResult) {
                            if (i == 100) {
                                c2229811C8y.LIZ(c1c90, businessMethodResult);
                                return;
                            }
                            C2229811C8y c2229811C8y2 = c2229811C8y;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ipc fail, errMsg=");
                            sb2.append(str3);
                            c2229811C8y2.callbackInternalError(StringBuilderCache.release(sb2));
                        }
                    });
                }
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CallBusinessMethod";
    }

    public final void LIZ(C1C90 c1c90, IHostBusinessMethodExecutor.BusinessMethodResult businessMethodResult) {
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle eventName=");
        sb.append(c1c90.LIZIZ);
        sb.append(", result=");
        sb.append(businessMethodResult);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (businessMethodResult == null) {
            callbackInternalError("get null result");
            return;
        }
        int status = businessMethodResult.getStatus();
        if (status != 0) {
            String str2 = "F";
            if (status != 1) {
                if (status == 2) {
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
                    callbackData(companion.createFail(apiName, errMsg, errNo, errCode, str2).build());
                    return;
                }
                return;
            }
            ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("method %s not registered", null), 21100, 1, "F");
            builderCreateFail.responseData(null);
            callbackData(builderCreateFail.build());
            return;
        }
        callbackOk(new SandboxJsonObject(businessMethodResult.getData()));
    }
}
