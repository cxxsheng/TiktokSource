package com.byted.mgl.merge.ext.engine.sonic.permission;

import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.sonic.permission.PermissionType;
import com.bytedance.sonic.permission.SonicDeviceType;
import com.bytedance.sonic.permission.SonicPermissionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicPermissionServiceImpl extends SonicPermissionService {
    public final String TAG;
    public final BdpAppContext appContext;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionType.values().length];
            try {
                iArr[PermissionType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionType.RECORD_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.sonic.permission.SonicPermissionService
    public boolean isDevicesOccupied(int i, List<? extends SonicDeviceType> devices) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        return false;
    }

    public SonicPermissionServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.TAG = "SonicPermissionServiceImpl";
    }

    @Override // com.bytedance.sonic.permission.SonicPermissionService
    public boolean requestGranted(List<? extends PermissionType> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Iterator<T> it = permissions.iterator();
        while (it.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((PermissionType) it.next()).ordinal()];
            if (i != 1) {
                if (i == 2 && !((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.RECORD_AUDIO)) {
                    return false;
                }
            } else if (!((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.CAMERA)) {
                return false;
            }
        }
        return true;
    }

    private final void requestMglPermission(List<? extends BdpPermission> list, final Function1<? super Boolean, Unit> function1) {
        AuthorizationService authorizationService = (AuthorizationService) this.appContext.getService(AuthorizationService.class);
        final AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(list, null), new AppAuthorizeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.permission.SonicPermissionServiceImpl.requestMglPermission.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(Boolean.FALSE);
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

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(Boolean.FALSE);
                List<AppPermissionResult.ResultEntity> list2 = result.authResult;
                if (list2.isEmpty()) {
                    BdpLogger.logOrThrow("AppAuthorizeCallback", "authorize result is null");
                }
                AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                for (AppPermissionResult.ResultEntity resultEntity : list2) {
                    AppPermissionResult.AppAuthResult appAuthResult = resultEntity.appAuthResult;
                    if (appAuthResult.isFirstAuth) {
                        if (appAuthResult.isGranted && !resultEntity.isGranted()) {
                            authorizeEventManager2.reportAppPermissionSystemAuthDeny(resultEntity.permission.getPermissionId());
                        } else {
                            authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(final AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it = result.authResult.iterator();
                while (it.hasNext()) {
                    String[] systemPermission = ((AppPermissionResult.ResultEntity) it.next()).permission.getSystemPermission();
                    if (systemPermission != null) {
                        CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, systemPermission);
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    function1.invoke(Boolean.TRUE);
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
                String permitToken = PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine");
                final Function1<Boolean, Unit> function12 = function1;
                final AuthorizeEventManager authorizeEventManager3 = authorizeEventManager;
                authorizeManager2.requestSystemPermission(permitToken, linkedHashSet, new AbsPermitListener() { // from class: com.byted.mgl.merge.ext.engine.sonic.permission.SonicPermissionServiceImpl$requestMglPermission$1$onGranted$3
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onGranted() {
                        function12.invoke(Boolean.TRUE);
                        List<AppPermissionResult.ResultEntity> list3 = result.authResult;
                        AuthorizeEventManager authorizeEventManager4 = authorizeEventManager3;
                        for (AppPermissionResult.ResultEntity resultEntity2 : list3) {
                            if (resultEntity2.appAuthResult.isFirstAuth) {
                                authorizeEventManager4.reportAppPermissionSuccess(resultEntity2.permission.getPermissionId());
                            }
                        }
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onDenied(List<PermitResult> permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        function12.invoke(Boolean.FALSE);
                        List<AppPermissionResult.ResultEntity> list3 = result.authResult;
                        AuthorizeEventManager authorizeEventManager4 = authorizeEventManager3;
                        for (AppPermissionResult.ResultEntity resultEntity2 : list3) {
                            if (resultEntity2.appAuthResult.isFirstAuth) {
                                authorizeEventManager4.reportAppPermissionSystemAuthDeny(resultEntity2.permission.getPermissionId());
                            }
                        }
                    }
                });
            }
        }, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine"));
    }

    @Override // com.bytedance.sonic.permission.SonicPermissionService
    public void requestPermission(List<? extends PermissionType> permissions, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = permissions.iterator();
        while (it.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((PermissionType) it.next()).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    arrayList.add(MiniGamePermissions.RECORD_AUDIO);
                }
            } else {
                arrayList.add(MiniGamePermissions.CAMERA);
            }
        }
        requestMglPermission(arrayList, callback);
    }
}
