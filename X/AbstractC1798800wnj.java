package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1798800wnj extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        C1798820wnl c1798820wnl = new C1798820wnl(apiInvokeInfo);
        final C1798790wni c1798790wni = (C1798790wni) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        InnerService innerService = (InnerService) c1798790wni.LIZ.getService(InnerService.class);
        final JSONObject netCommonParams = innerService.getNetCommonParams();
        if (netCommonParams == null) {
            c1798790wni.callbackData(ApiCallbackData.Builder.createFail(c1798790wni.getApiName(), "get net common params fail", 21100, 1, "D").build());
            return;
        }
        netCommonParams.put("tma_jssdk_version", ((JsRuntimeService) c1798790wni.LIZ.getService(JsRuntimeService.class)).getBaseBundleVerString());
        netCommonParams.put("publish_type", innerService.getPublishType());
        AuthorizeManager authorizeManager = ((AuthorizationService) c1798790wni.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
        BdpPermission bdpPermission = MiniAppPermissions.GENERAL_INFO;
        if (authorizeManager.isAuthImmunity(bdpPermission)) {
            C1798830wnm c1798830wnm = new C1798830wnm();
            c1798830wnm.LIZ.put("info", netCommonParams);
            c1798790wni.callbackOk(c1798830wnm.LIZ);
        } else {
            if (!Intrinsics.areEqual(c1798820wnl.LIZ, Boolean.FALSE)) {
                AuthorizeManager authorizeManager2 = ((AuthorizationService) c1798790wni.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
                AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                builder.setApiName("getGeneralInfo");
                authorizeManager2.requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), builder.build()), new AppAuthorizeCallback() { // from class: X.0wnk
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onDenied(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        c1798790wni.callbackExceptPrivateData(netCommonParams);
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        c1798790wni.callbackExceptPrivateData(netCommonParams);
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onGranted(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        C1798790wni c1798790wni2 = c1798790wni;
                        C1798830wnm c1798830wnm2 = new C1798830wnm();
                        c1798830wnm2.LIZ.put("info", netCommonParams);
                        c1798790wni2.callbackOk(c1798830wnm2.LIZ);
                    }
                }, null);
                return;
            }
            c1798790wni.callbackExceptPrivateData(netCommonParams);
        }
    }

    public AbstractC1798800wnj(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
