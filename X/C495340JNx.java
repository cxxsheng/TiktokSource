package X;

import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495340JNx extends AbsApiPreHandler {
    public final String LIZ;
    public final Lazy LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C495340JNx(IApiRuntime apiRuntime) {
        super(apiRuntime, null);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.LIZ = "AppPermissionPreHandler";
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 248));
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0JNu, X.0JO4] */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
    public final ApiInvokeResult preHandleApi(final ApiInvokeInfo apiInvokeInfo, final AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        if (!(apiHandler instanceof AbsAsyncApiHandler)) {
            return null;
        }
        PermissionInfoEntity permissionInfo = apiHandler.getApiInfoEntity().getPermissionInfo();
        if (!permissionInfo.isDependPermissions()) {
            return null;
        }
        final ?? r9 = new C0JO4() { // from class: X.0JNu
            @Override // X.C0JO4
            public final void onGranted() {
                C495340JNx c495340JNx = this.LIZ;
                c495340JNx.continuePreHandleApi(new AbsApiPreHandler.BlockHandleApiInfo(c495340JNx, apiInvokeInfo, apiHandler));
            }
        };
        if (permissionInfo.getDependAppPermissions() == null) {
            if (permissionInfo.getDependPrivacyScopes() != null) {
                final AbsAsyncApiHandler absAsyncApiHandler = (AbsAsyncApiHandler) apiHandler;
                int[] dependPrivacyScopes = permissionInfo.getDependPrivacyScopes();
                final String[] dependSystemPermissions = permissionInfo.getDependSystemPermissions();
                ((UserPrivacyAgreementService) this.LIZIZ.getValue()).weakPrivacyScopeAuthorize(ArraysKt___ArraysKt.toList(dependPrivacyScopes), new PrivacyScopeAuthorizeCallback() { // from class: X.0JNy
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                    public final void onSuccess() {
                        String[] strArr = dependSystemPermissions;
                        if (strArr != null) {
                            C495340JNx c495340JNx = this;
                            AbsAsyncApiHandler absAsyncApiHandler2 = absAsyncApiHandler;
                            C0JO4 c0jo4 = r9;
                            c495340JNx.getClass();
                            BdpThreadUtil.runOnWorkThread(new C0JO1(absAsyncApiHandler2, c0jo4, c495340JNx, strArr));
                            return;
                        }
                        r9.onGranted();
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
                    public final void onFailed(PrivacyScopeAuthorizeCallback.FailType failType) {
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        int i = C0JO5.LIZ[failType.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                absAsyncApiHandler.callbackPrivacyScopeBeyond();
                                return;
                            }
                            return;
                        }
                        absAsyncApiHandler.callbackPrivacyAuthDeny();
                    }
                });
            } else if (permissionInfo.getDependSystemPermissions() != null) {
                BdpThreadUtil.runOnWorkThread(new C0JO1((AbsAsyncApiHandler) apiHandler, r9, this, permissionInfo.getDependSystemPermissions()));
            }
        } else {
            final AbsAsyncApiHandler absAsyncApiHandler2 = (AbsAsyncApiHandler) apiHandler;
            final int[] dependAppPermissions = permissionInfo.getDependAppPermissions();
            final String[] dependSystemPermissions2 = permissionInfo.getDependSystemPermissions();
            final int[] dependPrivacyScopes2 = permissionInfo.getDependPrivacyScopes();
            BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0JO2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.LIZ(absAsyncApiHandler2, dependAppPermissions, dependSystemPermissions2, dependPrivacyScopes2, r9);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.app.cp.im.com.prehandler.AppPermissionPreHandler$requestPermission$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        absAsyncApiHandler2.callbackNativeException(th);
                    }
                }
            });
        }
        return ApiInvokeResult.ASYNC_HANDLE;
    }

    public final void LIZ(final AbsAsyncApiHandler absAsyncApiHandler, int[] iArr, final String[] strArr, int[] iArr2, final C0JO4 c0jo4) {
        List<Integer> list;
        AuthorizationService authorizationService = (AuthorizationService) getContext().getService(AuthorizationService.class);
        final AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            BdpPermission permissionById = authorizeManager.getPermissionById(i);
            if (Intrinsics.areEqual(permissionById, MiniAppPermissions.LOCATION) && !((LocationService) getContext().getService(LocationService.class)).canUseAccuracyLocation()) {
                permissionById = MiniAppPermissions.CACHE_LOCATION;
            }
            if (permissionById != null) {
                arrayList.add(permissionById);
            }
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(absAsyncApiHandler.getApiName());
        builder.setAutoSystemAuth(false);
        if (iArr2 != null) {
            list = ArraysKt___ArraysKt.toList(iArr2);
        } else {
            list = null;
        }
        builder.setNeedAuthPrivacyScopes(list);
        new AppPermissionSerialRequester(getContext(), new AppPermissionRequest(arrayList, builder.build()), true, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JNz
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list2 = result.authResult;
                if (!list2.isEmpty()) {
                    AppPermissionResult.ResultEntity resultEntity = list2.get(list2.size() - 1);
                    if (resultEntity.appAuthResult.isGranted && !resultEntity.isGranted()) {
                        absAsyncApiHandler.callbackSystemAuthDeny();
                    } else {
                        absAsyncApiHandler.callbackAuthDeny();
                    }
                } else {
                    BdpLogger.logOrThrow(this.LIZ, "authorize result is null");
                    absAsyncApiHandler.callbackInternalError("authorize result is null");
                }
                AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                for (AppPermissionResult.ResultEntity resultEntity2 : list2) {
                    AppPermissionResult.AppAuthResult appAuthResult = resultEntity2.appAuthResult;
                    if (appAuthResult.isFirstAuth) {
                        if (appAuthResult.isGranted && !resultEntity2.isGranted()) {
                            authorizeEventManager2.reportAppPermissionSystemAuthDeny(resultEntity2.permission.getPermissionId());
                        } else {
                            authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity2.permission.getPermissionId());
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.isPrivacyScopeBeyondError()) {
                    absAsyncApiHandler.callbackPrivacyScopeBeyond();
                } else if (result.isPrivacyAuthDeny()) {
                    absAsyncApiHandler.callbackPrivacyAuthDeny();
                } else {
                    absAsyncApiHandler.callbackAuthDeny();
                }
                AppPermissionResult data = result.getData();
                if (data != null) {
                    AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                    for (AppPermissionResult.ResultEntity resultEntity : data.authResult) {
                        if (resultEntity.appAuthResult.isFirstAuth) {
                            authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onGranted(final AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
                Iterator<T> it = result.authResult.iterator();
                while (it.hasNext()) {
                    String[] systemPermission = ((AppPermissionResult.ResultEntity) it.next()).permission.getSystemPermission();
                    if (systemPermission != null) {
                        CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, systemPermission);
                    }
                }
                String[] strArr2 = strArr;
                if (strArr2 != null) {
                    CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, strArr2);
                }
                if (linkedHashSet.isEmpty()) {
                    c0jo4.onGranted();
                    List<AppPermissionResult.ResultEntity> list2 = result.authResult;
                    AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                    for (AppPermissionResult.ResultEntity resultEntity : list2) {
                        if (resultEntity.appAuthResult.isFirstAuth) {
                            authorizeEventManager2.reportAppPermissionSuccess(resultEntity.permission.getPermissionId());
                        }
                    }
                    return;
                }
                AuthorizeManager authorizeManager2 = authorizeManager;
                final C0JO4 c0jo42 = c0jo4;
                final AuthorizeEventManager authorizeEventManager3 = authorizeEventManager;
                final AbsAsyncApiHandler absAsyncApiHandler2 = absAsyncApiHandler;
                authorizeManager2.requestSystemPermission(linkedHashSet, new PermissionRequestAction() { // from class: X.0JO0
                    @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                    public final void onGranted() {
                        c0jo42.onGranted();
                        List<AppPermissionResult.ResultEntity> list3 = result.authResult;
                        AuthorizeEventManager authorizeEventManager4 = authorizeEventManager3;
                        for (AppPermissionResult.ResultEntity resultEntity2 : list3) {
                            if (resultEntity2.appAuthResult.isFirstAuth) {
                                authorizeEventManager4.reportAppPermissionSuccess(resultEntity2.permission.getPermissionId());
                            }
                        }
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                    public final void onDenied(List<BdpPermissionResult> permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        absAsyncApiHandler2.callbackSystemAuthDeny();
                        List<AppPermissionResult.ResultEntity> list3 = result.authResult;
                        AuthorizeEventManager authorizeEventManager4 = authorizeEventManager3;
                        for (AppPermissionResult.ResultEntity resultEntity2 : list3) {
                            if (resultEntity2.appAuthResult.isFirstAuth) {
                                authorizeEventManager4.reportAppPermissionSystemAuthDeny(resultEntity2.permission.getPermissionId());
                            }
                        }
                    }
                }, "bpea-miniapp_AppPermissionPreHandler_permissionWithAppPermission");
            }
        });
    }
}
