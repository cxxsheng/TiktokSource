package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.change.BreakingChangeService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.cpapi.impl.handler.location.StartLocationUpdateApiHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.event.InnerEventHelper;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497520JWh extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        AppPermissionRequest appPermissionRequest;
        final C497530JWi c497530JWi = new C497530JWi(apiInvokeInfo);
        final StartLocationUpdateApiHandler startLocationUpdateApiHandler = (StartLocationUpdateApiHandler) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AuthorizeManager authorizeManager = ((AuthorizationService) startLocationUpdateApiHandler.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
        boolean zCanUseAccuracyLocation = ((LocationService) startLocationUpdateApiHandler.LIZ.getService(LocationService.class)).canUseAccuracyLocation();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(5));
        builder.setSystemAuthOnceOnly(((Boolean) startLocationUpdateApiHandler.LIZIZ.getValue()).booleanValue());
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        if (zCanUseAccuracyLocation) {
            appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.LOCATION), requestExtraBuild);
        } else {
            appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.CACHE_LOCATION), requestExtraBuild);
        }
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0JWg
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    startLocationUpdateApiHandler.callbackAuthDeny();
                } else {
                    startLocationUpdateApiHandler.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0JOJ.LIZ[result.getResultType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            StartLocationUpdateApiHandler startLocationUpdateApiHandler2 = startLocationUpdateApiHandler;
                            String errMsg = result.getErrMsg();
                            if (errMsg == null) {
                                errMsg = "internal auth error";
                            }
                            startLocationUpdateApiHandler2.callbackInternalError(errMsg);
                            return;
                        }
                        startLocationUpdateApiHandler.callbackAuthDeny();
                        return;
                    }
                    startLocationUpdateApiHandler.callbackPrivacyAuthDeny();
                    return;
                }
                startLocationUpdateApiHandler.callbackPrivacyScopeBeyond();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                final String str;
                Intrinsics.checkNotNullParameter(result, "result");
                LocationService locationService = (LocationService) startLocationUpdateApiHandler.LIZ.getService(LocationService.class);
                if (!locationService.canUseAccuracyLocation()) {
                    StartLocationUpdateApiHandler startLocationUpdateApiHandler2 = startLocationUpdateApiHandler;
                    startLocationUpdateApiHandler2.callbackData(ApiCallbackData.Builder.createFail(startLocationUpdateApiHandler2.getApiName(), "the app does not apply for high-precision location permission", 21100, 1, "D").build());
                    return;
                }
                if (!((DeviceServiceCn) startLocationUpdateApiHandler.LIZ.getService(DeviceServiceCn.class)).getLocationManager().isGpsProviderEnable()) {
                    startLocationUpdateApiHandler.callbackSystemAuthDeny();
                    return;
                }
                if (locationService.hasStartedLocation()) {
                    StartLocationUpdateApiHandler startLocationUpdateApiHandler3 = startLocationUpdateApiHandler;
                    startLocationUpdateApiHandler3.callbackData(ApiCallbackData.Builder.createFail(startLocationUpdateApiHandler3.getApiName(), "locationUpdate has started", 21101, 2, "D").build());
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (Intrinsics.areEqual(BreakingChangeService.getNativeBreakingChangeType$default((BreakingChangeService) startLocationUpdateApiHandler.LIZ.getService(BreakingChangeService.class), startLocationUpdateApiHandler.getApiName(), null, 2, null), "logic_change")) {
                    str = "gcj02";
                } else {
                    str = c497530JWi.LIZ;
                    if (str == null) {
                        str = "wgs84";
                    }
                }
                final StartLocationUpdateApiHandler startLocationUpdateApiHandler4 = startLocationUpdateApiHandler;
                final ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                locationService.startLocation(str, new ExtendDataFetchListenerWrapper<LocationEntity, LocationEntity.FailType>(apiInvokeInfo2, jCurrentTimeMillis, str) { // from class: X.0JWl
                    public final /* synthetic */ ApiInvokeInfo LIZJ;
                    public final /* synthetic */ long LIZLLL;
                    public final /* synthetic */ String LJ;

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onSuccess(Object obj) {
                        LocationEntity data = (LocationEntity) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        IApiRuntimeBase apiRuntime = this.LIZJ.getApiRuntime();
                        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                        IApiRuntimeBase currentApiRuntime = this.LIZIZ.getCurrentApiRuntime();
                        C497570JWm c497570JWm = new C497570JWm();
                        c497570JWm.LIZ.put("latitude", Double.valueOf(data.latitude));
                        c497570JWm.LIZ.put("longitude", Double.valueOf(data.longitude));
                        c497570JWm.LIZ.put("accuracy", Double.valueOf(data.accuracy));
                        c497570JWm.LIZ.put("altitude", Double.valueOf(data.altitude));
                        c497570JWm.LIZ.put("city", data.city);
                        c497570JWm.LIZ.put("horizontalAccuracy", Double.valueOf(data.horizontalAccuracy));
                        c497570JWm.LIZ.put("verticalAccuracy", Double.valueOf(data.verticalAccuracy));
                        c497570JWm.LIZ.put("speed", Double.valueOf(data.speed));
                        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onLocationChange", new BdpCpApiInvokeParam(c497570JWm.LIZ)).build());
                        StartLocationUpdateApiHandler startLocationUpdateApiHandler5 = this.LIZIZ;
                        InnerEventHelper.mpGetLocationDetails(startLocationUpdateApiHandler5.LIZ, startLocationUpdateApiHandler5.getApiName(), Long.valueOf(data.locateTime), Long.valueOf(System.currentTimeMillis() - this.LIZLLL), 0L, Boolean.TRUE, data.from, Boolean.valueOf(data.isHighAccuracy), this.LJ);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        IApiRuntimeBase apiRuntime = this.LIZJ.getApiRuntime();
                        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                        IApiRuntimeBase currentApiRuntime = this.LIZIZ.getCurrentApiRuntime();
                        C497580JWn c497580JWn = new C497580JWn();
                        String errMsg = operateResult.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        c497580JWn.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onLocationChangeError", new BdpCpApiInvokeParam(c497580JWn.LIZ)).build());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.LIZIZ);
                        this.LIZJ = apiInvokeInfo2;
                        this.LIZLLL = jCurrentTimeMillis;
                        this.LJ = str;
                    }
                });
                startLocationUpdateApiHandler.callbackOk();
            }
        });
    }

    public AbstractC497520JWh(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
