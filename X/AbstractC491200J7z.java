package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC491200J7z extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        new Object(apiInvokeInfo) { // from class: X.0J80
            {
                apiInvokeInfo.getApiName();
                boolean z = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class) instanceof String;
                boolean z2 = apiInvokeInfo.getParam("style", JSONObject.class) instanceof JSONObject;
                boolean z3 = apiInvokeInfo.getParam("url", String.class) instanceof String;
                boolean z4 = apiInvokeInfo.getParam("hide", Integer.class) instanceof Integer;
            }
        };
        final C0J82 c0j82 = (C0J82) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((InnerService) c0j82.LIZ.getService(InnerService.class)).openModalWebView(apiInvokeInfo.getJsonParams().toString(), new InnerService.ICallbackResult() { // from class: X.0J7y
            @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
            public final void onSuccess(JSONObject jSONObject) {
                Intrinsics.checkNotNull(jSONObject);
                String strOptString = jSONObject.optString("id");
                C0J82 c0j822 = c0j82;
                C0J81 c0j81 = new C0J81();
                c0j81.LIZ.put("id", strOptString);
                c0j822.callbackOk(c0j81.LIZ);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
            public final void onFail(Integer num, String str) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == InnerService.PATH_AND_URL_EMPTY) {
                        C0J82 c0j822 = c0j82;
                        c0j822.callbackData(ApiCallbackData.Builder.createFail(c0j822.getApiName(), "path and url are both empty", 21101, 2, "D").build());
                        return;
                    }
                    if (iIntValue == InnerService.PATH_PARAM_ERROR) {
                        C0J82 c0j823 = c0j82;
                        c0j823.callbackData(ApiCallbackData.Builder.createFail(c0j823.getApiName(), "path param error", 21102, 3, "D").build());
                        return;
                    } else {
                        if (iIntValue == InnerService.LOAD_FAIL) {
                            C0J82 c0j824 = c0j82;
                            c0j824.callbackData(ApiCallbackData.Builder.createFail(c0j824.getApiName(), "load failed", 21103, 4, "F").build());
                            return;
                        }
                        C0J82 c0j825 = c0j82;
                        if (str == null) {
                            str = "unknown error";
                        }
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("errCode", num);
                        c0j825.callbackOpenFail(str, sandboxJsonObject);
                        return;
                    }
                }
                C0J82 c0j826 = c0j82;
                if (str == null) {
                    str = "unknown error";
                }
                SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                sandboxJsonObject2.put("errCode", num);
                c0j826.callbackOpenFail(str, sandboxJsonObject2);
            }
        });
    }

    public AbstractC491200J7z(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }

    public final void callbackOpenFail(String str, SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("openModalWebviewFail:%s", str), 21300, 1, "F");
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }
}
