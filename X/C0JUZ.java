package X;

import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.cpapi.impl.helper.HandleMediaApiHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS60S0301000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JUZ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JUZ extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        final C496940JUb c496940JUb = new C496940JUb(apiInvokeInfo);
        final C496950JUc c496950JUc = (C496950JUc) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HandleMediaApiHelper.Companion companion = HandleMediaApiHelper.Companion;
        JSONArray jSONArray = c496940JUb.LIZJ;
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        final int iHandleSourceType = companion.handleSourceType(jSONArray);
        if (iHandleSourceType == 3) {
            ((UserPrivacyAgreementService) c496950JUc.LIZ.getService(UserPrivacyAgreementService.class)).weakPrivacyScopeAuthorize(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{9, 10}), new PrivacyScopeAuthorizeCallback() { // from class: X.0JUa
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                public final void onSuccess() {
                    C496950JUc c496950JUc2 = c496950JUc;
                    C496940JUb c496940JUb2 = c496940JUb;
                    int i = iHandleSourceType;
                    c496950JUc2.getClass();
                    BdpPool.runOnMain(new ALambdaS60S0301000_11(c496940JUb2, c496950JUc2, c496940JUb2.LIZIZ, i, 0));
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                public final void onFailed(PrivacyScopeAuthorizeCallback.FailType failType) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    int i = C0JOA.LIZ[failType.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            c496950JUc.callbackPrivacyAuthDeny();
                            return;
                        }
                        return;
                    }
                    c496950JUc.callbackPrivacyScopeBeyond();
                }
            });
            return;
        }
        String apiName = c496950JUc.getApiName();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(MediaType.READ_IMAGE);
        BdpAppContext context = c496950JUc.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        HandleMediaApiHelper.Companion.LIZJ(iHandleSourceType, apiName, listListOf, context, new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JUY
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C496950JUc c496950JUc2 = c496950JUc;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "internal auth error";
                }
                c496950JUc2.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                if (!list.isEmpty()) {
                    AppPermissionResult.ResultEntity resultEntity = list.get(list.size() - 1);
                    AppPermissionResult.AppAuthResult appAuthResult = resultEntity.appAuthResult;
                    boolean z = appAuthResult.isFirstAuth;
                    if (!appAuthResult.isGranted) {
                        c496950JUc.callbackAuthDeny();
                        if (z) {
                            ((AuthorizationService) c496950JUc.LIZ.getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                            return;
                        }
                        return;
                    }
                    c496950JUc.callbackSystemAuthDeny();
                    if (!z) {
                        return;
                    }
                    ((AuthorizationService) c496950JUc.LIZ.getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(resultEntity.permission.getPermissionId());
                    return;
                }
                c496950JUc.callbackInternalError("internal auth error");
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C496950JUc c496950JUc2 = c496950JUc;
                C496940JUb c496940JUb2 = c496940JUb;
                int i = iHandleSourceType;
                c496950JUc2.getClass();
                BdpPool.runOnMain(new ALambdaS60S0301000_11(c496940JUb2, c496950JUc2, c496940JUb2.LIZIZ, i, 0));
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                C496950JUc c496950JUc3 = c496950JUc;
                for (AppPermissionResult.ResultEntity resultEntity : list) {
                    if (resultEntity.appAuthResult.isFirstAuth) {
                        ((AuthorizationService) c496950JUc3.LIZ.getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSuccess(resultEntity.permission.getPermissionId());
                    }
                }
            }
        });
    }

    public C0JUZ(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
