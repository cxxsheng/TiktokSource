package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.ChooseLocationEntity;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.cpapi.impl.handler.location.ChooseLocationApiHandler;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497670JWw extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        AppPermissionRequest appPermissionRequest;
        final C1793300wer c1793300wer = new C1793300wer(apiInvokeInfo);
        final ChooseLocationApiHandler chooseLocationApiHandler = (ChooseLocationApiHandler) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AuthorizeManager authorizeManager = ((AuthorizationService) chooseLocationApiHandler.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
        boolean zCanUseAccuracyLocation = ((LocationService) chooseLocationApiHandler.LIZ.getService(LocationService.class)).canUseAccuracyLocation();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(5));
        builder.setSystemAuthOnceOnly(((Boolean) chooseLocationApiHandler.LIZIZ.getValue()).booleanValue());
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        if (zCanUseAccuracyLocation) {
            appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.LOCATION), requestExtraBuild);
        } else {
            appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.CACHE_LOCATION), requestExtraBuild);
        }
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0JWx
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    chooseLocationApiHandler.callbackAuthDeny();
                } else {
                    chooseLocationApiHandler.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0JOH.LIZ[result.getResultType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            ChooseLocationApiHandler chooseLocationApiHandler2 = chooseLocationApiHandler;
                            String errMsg = result.getErrMsg();
                            if (errMsg == null) {
                                errMsg = "internal auth error";
                            }
                            chooseLocationApiHandler2.callbackInternalError(errMsg);
                            return;
                        }
                        chooseLocationApiHandler.callbackAuthDeny();
                        return;
                    }
                    chooseLocationApiHandler.callbackPrivacyAuthDeny();
                    return;
                }
                chooseLocationApiHandler.callbackPrivacyScopeBeyond();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!((DeviceServiceCn) chooseLocationApiHandler.LIZ.getService(DeviceServiceCn.class)).getLocationManager().isGpsProviderEnable()) {
                    chooseLocationApiHandler.callbackSystemAuthDeny();
                    return;
                }
                LocationService locationService = (LocationService) chooseLocationApiHandler.LIZ.getService(LocationService.class);
                C1793300wer c1793300wer2 = c1793300wer;
                ChooseLocationEntity chooseLocationEntity = new ChooseLocationEntity(c1793300wer2.LIZ, c1793300wer2.LIZIZ, null, null, c1793300wer2.LIZJ);
                final ChooseLocationApiHandler chooseLocationApiHandler2 = chooseLocationApiHandler;
                locationService.chooseLocation(chooseLocationEntity, new SimpleDataFetchListenerWrapper<ChooseLocationEntity>() { // from class: X.0wnO
                    {
                        super(this.LIZ);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                    public final void onSuccess(Object obj) {
                        ChooseLocationEntity data = (ChooseLocationEntity) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C1793310wes c1793310wes = new C1793310wes();
                        String str = data.name;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        c1793310wes.LIZ.put("name", str);
                        String str3 = data.address;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        c1793310wes.LIZ.put("address", str2);
                        Double d = data.latitude;
                        Intrinsics.checkNotNull(d);
                        c1793310wes.LIZ.put("latitude", d);
                        Double d2 = data.longitude;
                        Intrinsics.checkNotNull(d2);
                        c1793310wes.LIZ.put("longitude", d2);
                        SandboxJsonObject sandboxJsonObject = c1793310wes.LIZ;
                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().name(data.name.…data.longitude!!).build()");
                        this.LIZ.callbackOk(sandboxJsonObject);
                    }
                });
            }
        });
    }

    public AbstractC497670JWw(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
