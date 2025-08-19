package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0JUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497080JUp extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackSingleAuthDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21102, 2, "U").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        boolean z;
        C497120JUt c497120JUt = new C497120JUt(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c497120JUt.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C497110JUs c497110JUs = (C497110JUs) this;
        if (TextUtils.isEmpty(c497120JUt.LIZIZ)) {
            c497110JUs.callbackData(ApiCallbackData.Builder.createFail(c497110JUs.getApiName(), "invalid scope", 21101, 1, "D").build());
            return;
        }
        AuthorizeManager authorizeManager = ((AuthorizationService) c497110JUs.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
        String[] strArrSplit = c497120JUt.LIZIZ.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        boolean z2 = false;
        for (String str : strArrSplit) {
            BdpPermission permissionByScope = authorizeManager.getPermissionByScope(str);
            if (permissionByScope == null) {
                z2 = true;
            } else {
                if (permissionByScope == MiniAppPermissions.USER_INFO) {
                    c497110JUs.LIZLLL = true;
                }
                ((ArrayList) c497110JUs.LIZJ).add(permissionByScope);
            }
        }
        if (((ArrayList) c497110JUs.LIZJ).size() > 1) {
            z = true;
        } else {
            z = false;
        }
        c497110JUs.LJ = z;
        if (z && !authorizeManager.isMultipleAuthEnable()) {
            c497110JUs.callbackData(ApiCallbackData.Builder.createFail(c497110JUs.getApiName(), "batched auth permission deny", 21103, 3, "D").build());
            return;
        }
        if (z2) {
            c497110JUs.callbackData(ApiCallbackData.Builder.createFail(c497110JUs.getApiName(), "invalid scope", 21101, 1, "D").build());
            return;
        }
        if (c497110JUs.LJ) {
            ArrayList arrayList = new ArrayList(c497110JUs.LIZJ);
            arrayList.retainAll(authorizeManager.getIndependentPermissionList());
            if (arrayList.size() > 0) {
                c497110JUs.callbackData(ApiCallbackData.Builder.createFail(c497110JUs.getApiName(), String.format("%s not support batched auth", ((BdpPermission) arrayList.get(0)).getPermissionScope()), 21104, 4, "D").build());
                return;
            }
        }
        if (c497110JUs.LIZLLL) {
            ((AccountService) c497110JUs.LIZ.getService(AccountService.class)).authorizeUserInfoPermission(new SimpleDataFetchListener<String>() { // from class: X.0JUr
                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onCommonError(DataFetchResult<String> dataFetchResult) {
                    if (dataFetchResult.isAuthDenyError()) {
                        c497110JUs.callbackSingleAuthDenied("auth deny");
                    } else {
                        C497110JUs c497110JUs2 = c497110JUs;
                        c497110JUs2.callbackData(c497110JUs2.buildCommonError(dataFetchResult));
                    }
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onSuccess(String str2) {
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put(MiniAppPermissions.USER_INFO.getPermissionScope(), "ok");
                    C497130JUu c497130JUu = new C497130JUu();
                    c497130JUu.LIZ.put("data", sandboxJsonObject.toJson());
                    c497110JUs.callbackOk(c497130JUu.LIZ);
                }
            });
            return;
        }
        if (!((LocationService) c497110JUs.LIZ.getService(LocationService.class)).canUseAccuracyLocation() && ((ArrayList) c497110JUs.LIZJ).remove(MiniAppPermissions.LOCATION)) {
            ((ArrayList) c497110JUs.LIZJ).add(MiniAppPermissions.CACHE_LOCATION);
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(c497110JUs.getApiName());
        builder.setAutoSystemAuth(true);
        if (((ArrayList) c497110JUs.LIZJ).contains(MiniAppPermissions.ALBUM)) {
            builder.setMediaTypes(MediaType.Companion.getAll());
        }
        c497110JUs.LIZIZ.getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(c497110JUs.LIZJ, builder.build()), new AppAuthorizeCallback() { // from class: X.0JUq
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                String errMsg;
                C497110JUs c497110JUs2 = c497110JUs;
                if (!TextUtils.isEmpty(extendDataFetchResult.getErrMsg())) {
                    errMsg = extendDataFetchResult.getErrMsg();
                } else {
                    errMsg = "internal auth error";
                }
                c497110JUs2.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult appPermissionResult) {
                int permissionId;
                AppPermissionResult.ResultEntity resultEntity = appPermissionResult.authResult.get(0);
                if (c497110JUs.LJ) {
                    permissionId = -1;
                } else {
                    permissionId = resultEntity.permission.getPermissionId();
                }
                if (!resultEntity.appAuthResult.isGranted) {
                    c497110JUs.LIZIZ.getAuthorizeEventManager().reportAppPermissionAuthDeny(permissionId);
                    C497110JUs c497110JUs2 = c497110JUs;
                    if (c497110JUs2.LJ) {
                        c497110JUs2.callbackData(ApiCallbackData.Builder.createFail(c497110JUs2.getApiName(), "", 21105, 5, "F").build());
                        return;
                    } else {
                        c497110JUs2.callbackSingleAuthDenied("auth deny");
                        return;
                    }
                }
                c497110JUs.LIZIZ.getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(permissionId);
                C497110JUs c497110JUs3 = c497110JUs;
                if (c497110JUs3.LJ) {
                    c497110JUs3.callbackData(ApiCallbackData.Builder.createFail(c497110JUs3.getApiName(), "", 21105, 5, "F").build());
                } else {
                    c497110JUs3.callbackSingleAuthDenied("system auth deny");
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult appPermissionResult) {
                int permissionId;
                String str2;
                List<AppPermissionResult.ResultEntity> list = appPermissionResult.authResult;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                for (AppPermissionResult.ResultEntity resultEntity : list) {
                    if (resultEntity.isGranted()) {
                        str2 = "ok";
                    } else if (!resultEntity.appAuthResult.isGranted) {
                        str2 = "auth deny";
                    } else {
                        str2 = "system auth deny";
                    }
                    String permissionScope = resultEntity.permission.getPermissionScope();
                    if (permissionScope == null) {
                        permissionScope = "";
                    }
                    sandboxJsonObject.put(permissionScope, str2);
                }
                if (c497110JUs.LJ) {
                    permissionId = -1;
                } else {
                    permissionId = list.get(0).permission.getPermissionId();
                }
                c497110JUs.LIZIZ.getAuthorizeEventManager().reportAppPermissionSuccess(permissionId);
                C497110JUs c497110JUs2 = c497110JUs;
                C497130JUu c497130JUu = new C497130JUu();
                c497130JUu.LIZ.put("data", sandboxJsonObject.toJson());
                c497110JUs2.callbackOk(c497130JUu.LIZ);
            }
        }, "bpea-miniapp_AuthorizeApiHandler_permission");
    }

    public AbstractC497080JUp(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
