package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.cpapi.impl.handler.location.GetLocationApiHandler;
import com.tt.miniapp.event.InnerEventHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497490JWe extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        AppPermissionRequest appPermissionRequest;
        final C497500JWf c497500JWf = new C497500JWf(apiInvokeInfo);
        final GetLocationApiHandler getLocationApiHandler = (GetLocationApiHandler) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AuthorizeManager authorizeManager = ((AuthorizationService) getLocationApiHandler.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
        boolean zCanUseAccuracyLocation = ((LocationService) getLocationApiHandler.LIZ.getService(LocationService.class)).canUseAccuracyLocation();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(5));
        builder.setSystemAuthOnceOnly(((Boolean) getLocationApiHandler.LIZJ.getValue()).booleanValue());
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        if (zCanUseAccuracyLocation) {
            appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.LOCATION), requestExtraBuild);
        } else {
            appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.CACHE_LOCATION), requestExtraBuild);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0JWd
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    getLocationApiHandler.callbackAuthDeny();
                } else {
                    getLocationApiHandler.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0JOI.LIZ[result.getResultType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            GetLocationApiHandler getLocationApiHandler2 = getLocationApiHandler;
                            String errMsg = result.getErrMsg();
                            if (errMsg == null) {
                                errMsg = "internal auth error";
                            }
                            getLocationApiHandler2.callbackInternalError(errMsg);
                            return;
                        }
                        getLocationApiHandler.callbackAuthDeny();
                        return;
                    }
                    getLocationApiHandler.callbackPrivacyAuthDeny();
                    return;
                }
                getLocationApiHandler.callbackPrivacyScopeBeyond();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                final String str;
                Intrinsics.checkNotNullParameter(result, "result");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                final long j = jCurrentTimeMillis;
                final long j2 = jCurrentTimeMillis2 - j;
                final GetLocationApiHandler getLocationApiHandler2 = getLocationApiHandler;
                final C497500JWf c497500JWf2 = c497500JWf;
                if (!((DeviceServiceCn) getLocationApiHandler2.LIZ.getService(DeviceServiceCn.class)).getLocationManager().isGpsProviderEnable()) {
                    getLocationApiHandler2.callbackSystemAuthDeny();
                    return;
                }
                BdpAppContext context = getLocationApiHandler2.LIZ;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                if (Intrinsics.areEqual(C488940Izh.LIZ(context, getLocationApiHandler2.getApiName()), "logic_change")) {
                    str = "gcj02";
                } else {
                    str = c497500JWf2.LIZ;
                    if (str == null) {
                        str = "wgs84";
                    }
                }
                LocationService locationService = (LocationService) getLocationApiHandler2.LIZ.getService(LocationService.class);
                Boolean bool = c497500JWf2.LIZIZ;
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                locationService.getLocation(str, bool.booleanValue(), new ExtendDataFetchListenerWrapper<LocationEntity, LocationEntity.FailType>(c497500JWf2, j, j2, str) { // from class: X.0JWk
                    public final /* synthetic */ C497500JWf LIZJ;
                    public final /* synthetic */ long LIZLLL;
                    public final /* synthetic */ long LJ;
                    public final /* synthetic */ String LJFF;

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onSuccess(Object obj) {
                        LocationEntity data = (LocationEntity) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (this.LIZIZ.LIZIZ.compareAndSet(false, true)) {
                            C497540JWj c497540JWj = new C497540JWj();
                            c497540JWj.LIZ.put("latitude", Double.valueOf(data.latitude));
                            c497540JWj.LIZ.put("longitude", Double.valueOf(data.longitude));
                            c497540JWj.LIZ.put("altitude", Double.valueOf(data.altitude));
                            c497540JWj.LIZ.put("accuracy", Double.valueOf(data.accuracy));
                            c497540JWj.LIZ.put("verticalAccuracy", Double.valueOf(data.verticalAccuracy));
                            c497540JWj.LIZ.put("horizontalAccuracy", Double.valueOf(data.horizontalAccuracy));
                            c497540JWj.LIZ.put("speed", Double.valueOf(data.speed));
                            c497540JWj.LIZ.put("city", data.city);
                            c497540JWj.LIZ.put("province", data.province);
                            c497540JWj.LIZ.put("district", data.district);
                            if (Intrinsics.areEqual(this.LIZJ.LIZJ, Boolean.TRUE)) {
                                c497540JWj.LIZ.put("heading", null);
                                c497540JWj.LIZ.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                            }
                            this.LIZIZ.callbackOk(c497540JWj.LIZ);
                            GetLocationApiHandler getLocationApiHandler3 = this.LIZIZ;
                            long j3 = this.LIZLLL;
                            long j4 = this.LJ;
                            String str2 = this.LJFF;
                            BdpAppContext bdpAppContext = getLocationApiHandler3.LIZ;
                            String apiName = getLocationApiHandler3.getApiName();
                            Long lValueOf = Long.valueOf(data.locateTime);
                            Long lValueOf2 = Long.valueOf(System.currentTimeMillis() - j3);
                            Long lValueOf3 = Long.valueOf(j4);
                            AtomicBoolean atomicBoolean = GetLocationApiHandler.LIZLLL;
                            InnerEventHelper.mpGetLocationDetails(bdpAppContext, apiName, lValueOf, lValueOf2, lValueOf3, Boolean.valueOf(atomicBoolean.get()), data.from, Boolean.valueOf(data.isHighAccuracy), str2);
                            if (atomicBoolean.get()) {
                                atomicBoolean.set(false);
                            }
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onBusinessError(Enum r7, ExtendDataFetchResult operateResult) {
                        LocationEntity.FailType failType = (LocationEntity.FailType) r7;
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        if (this.LIZIZ.LIZIZ.compareAndSet(false, true)) {
                            if (C497470JWc.LIZ[failType.ordinal()] == 1) {
                                GetLocationApiHandler getLocationApiHandler3 = this.LIZIZ;
                                String errMsg = operateResult.getErrMsg();
                                if (errMsg == null) {
                                    errMsg = "";
                                }
                                getLocationApiHandler3.callbackData(ApiCallbackData.Builder.createFail(getLocationApiHandler3.getApiName(), String.format("locate fail, %s", errMsg), 21201, 1, "F").build());
                                return;
                            }
                            GetLocationApiHandler getLocationApiHandler4 = this.LIZIZ;
                            getLocationApiHandler4.callbackUnknownError(getLocationApiHandler4.getApiName());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.LIZIZ);
                        this.LIZJ = c497500JWf2;
                        this.LIZLLL = j;
                        this.LJ = j2;
                        this.LJFF = str;
                    }
                });
            }
        });
    }

    public AbstractC497490JWe(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
