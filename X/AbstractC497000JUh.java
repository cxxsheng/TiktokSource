package X;

import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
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
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497000JUh extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        final C497050JUm c497050JUm = new C497050JUm(apiInvokeInfo);
        final C497060JUn c497060JUn = (C497060JUn) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HandleMediaApiHelper.Companion companion = HandleMediaApiHelper.Companion;
        JSONArray jSONArray = c497050JUm.LIZIZ;
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        final int iHandleSourceType = companion.handleSourceType(jSONArray);
        if (iHandleSourceType == 3) {
            ((UserPrivacyAgreementService) c497060JUn.LIZ.getService(UserPrivacyAgreementService.class)).weakPrivacyScopeAuthorize(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{9, 10}), new PrivacyScopeAuthorizeCallback() { // from class: X.0JUk
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                public final void onSuccess() {
                    C497060JUn c497060JUn2 = c497060JUn;
                    C497050JUm c497050JUm2 = c497050JUm;
                    int i = iHandleSourceType;
                    c497060JUn2.getClass();
                    BdpPool.runOnMain(new ALambdaS104S0201000_11(c497060JUn2, c497050JUm2, i, 2));
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                public final void onFailed(PrivacyScopeAuthorizeCallback.FailType failType) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    int i = C0JOB.LIZ[failType.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            c497060JUn.callbackPrivacyAuthDeny();
                            return;
                        }
                        return;
                    }
                    c497060JUn.callbackPrivacyScopeBeyond();
                }
            });
            return;
        }
        String apiName = c497060JUn.getApiName();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(MediaType.READ_VIDEO);
        BdpAppContext context = c497060JUn.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        HandleMediaApiHelper.Companion.LIZJ(iHandleSourceType, apiName, listListOf, context, new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JUj
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    c497060JUn.callbackAuthDeny();
                } else {
                    c497060JUn.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C497060JUn c497060JUn2 = c497060JUn;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "internal auth error";
                }
                c497060JUn2.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C497060JUn c497060JUn2 = c497060JUn;
                C497050JUm c497050JUm2 = c497050JUm;
                int i = iHandleSourceType;
                c497060JUn2.getClass();
                BdpPool.runOnMain(new ALambdaS104S0201000_11(c497060JUn2, c497050JUm2, i, 2));
            }
        });
    }

    public AbstractC497000JUh(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
