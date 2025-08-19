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
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JUJ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JUJ extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        List listListOf;
        final C0JUL c0jul = new C0JUL(apiInvokeInfo);
        final C0JUK c0juk = (C0JUK) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HandleMediaApiHelper.Companion companion = HandleMediaApiHelper.Companion;
        JSONArray jSONArray = c0jul.LIZJ;
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        final int iHandleSourceType = companion.handleSourceType(jSONArray);
        if (iHandleSourceType == 3) {
            ((UserPrivacyAgreementService) c0juk.LIZ.getService(UserPrivacyAgreementService.class)).weakPrivacyScopeAuthorize(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{9, 10}), new PrivacyScopeAuthorizeCallback() { // from class: X.0JUH
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                public final void onSuccess() {
                    C0JUK c0juk2 = c0juk;
                    C0JUL c0jul2 = c0jul;
                    int i = iHandleSourceType;
                    c0juk2.getClass();
                    BdpPool.runOnMain(new ALambdaS104S0201000_11(c0jul2, i, c0juk2, 1));
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                public final void onFailed(PrivacyScopeAuthorizeCallback.FailType failType) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    int i = C0JO9.LIZ[failType.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            c0juk.callbackPrivacyAuthDeny();
                            return;
                        }
                        return;
                    }
                    c0juk.callbackPrivacyScopeBeyond();
                }
            });
            return;
        }
        JSONArray jSONArray2 = c0jul.LIZIZ;
        if (jSONArray2 != null && jSONArray2.length() == 1 && c0jul.LIZIZ.get(0).equals("image")) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(MediaType.READ_IMAGE);
        } else {
            JSONArray jSONArray3 = c0jul.LIZIZ;
            if (jSONArray3 != null && jSONArray3.length() == 1 && c0jul.LIZIZ.get(0).equals(UGCMonitor.TYPE_VIDEO)) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(MediaType.READ_VIDEO);
            } else {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new MediaType[]{MediaType.READ_VIDEO, MediaType.READ_IMAGE});
            }
        }
        String apiName = c0juk.getApiName();
        BdpAppContext context = c0juk.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        HandleMediaApiHelper.Companion.LIZJ(iHandleSourceType, apiName, listListOf, context, new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JUI
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C0JUK c0juk2 = c0juk;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "internal auth error";
                }
                c0juk2.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C0JUK c0juk2 = c0juk;
                C0JUL c0jul2 = c0jul;
                int i = iHandleSourceType;
                c0juk2.getClass();
                BdpPool.runOnMain(new ALambdaS104S0201000_11(c0jul2, i, c0juk2, 1));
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
                        c0juk.callbackAuthDeny();
                        if (z) {
                            ((AuthorizationService) c0juk.LIZ.getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                            return;
                        }
                        return;
                    }
                    c0juk.callbackSystemAuthDeny();
                    if (!z) {
                        return;
                    }
                    ((AuthorizationService) c0juk.LIZ.getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(resultEntity.permission.getPermissionId());
                    return;
                }
                c0juk.callbackInternalError("internal auth error");
            }
        });
    }

    public C0JUJ(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
