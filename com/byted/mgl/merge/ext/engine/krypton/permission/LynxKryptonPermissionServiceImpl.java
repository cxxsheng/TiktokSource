package com.byted.mgl.merge.ext.engine.krypton.permission;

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
import com.lynx.canvas.KryptonPermissionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonPermissionServiceImpl extends KryptonPermissionService {
    public final BdpAppContext appContext;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KryptonPermissionService.PermissionType.values().length];
            try {
                iArr[KryptonPermissionService.PermissionType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KryptonPermissionService.PermissionType.RECORD_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LynxKryptonPermissionServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.lynx.canvas.KryptonPermissionService
    public boolean requestGranted(List<KryptonPermissionService.PermissionType> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$0[((KryptonPermissionService.PermissionType) it.next()).ordinal()];
                if (i != 1) {
                    if (i == 2 && !((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().isGrantedAndHasAllPermissions(this.appContext.getApplicationContext(), MiniGamePermissions.RECORD_AUDIO)) {
                        return false;
                    }
                } else if (!((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().isGrantedAndHasAllPermissions(this.appContext.getApplicationContext(), MiniGamePermissions.CAMERA)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void requestMglPermission(List<? extends BdpPermission> list, final KryptonPermissionService.Responder responder) {
        AuthorizationService authorizationService = (AuthorizationService) this.appContext.getService(AuthorizationService.class);
        final AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(list, null), new AppAuthorizeCallback() { // from class: com.byted.mgl.merge.ext.engine.krypton.permission.LynxKryptonPermissionServiceImpl.requestMglPermission.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                KryptonPermissionService.Responder responder2 = responder;
                if (responder2 != null) {
                    responder2.onResponse(false);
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

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                KryptonPermissionService.Responder responder2 = responder;
                if (responder2 != null) {
                    responder2.onResponse(false);
                }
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
                    KryptonPermissionService.Responder responder2 = responder;
                    if (responder2 != null) {
                        responder2.onResponse(true);
                    }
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
                final KryptonPermissionService.Responder responder3 = responder;
                final AuthorizeEventManager authorizeEventManager3 = authorizeEventManager;
                authorizeManager2.requestSystemPermission(permitToken, linkedHashSet, new AbsPermitListener() { // from class: com.byted.mgl.merge.ext.engine.krypton.permission.LynxKryptonPermissionServiceImpl$requestMglPermission$1$onGranted$3
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onGranted() {
                        KryptonPermissionService.Responder responder4 = responder3;
                        if (responder4 != null) {
                            responder4.onResponse(true);
                        }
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
                        KryptonPermissionService.Responder responder4 = responder3;
                        if (responder4 != null) {
                            responder4.onResponse(false);
                        }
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

    @Override // com.lynx.canvas.KryptonPermissionService
    public void requestPermission(List<KryptonPermissionService.PermissionType> list, KryptonPermissionService.Responder responder) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$0[((KryptonPermissionService.PermissionType) it.next()).ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        arrayList.add(MiniGamePermissions.RECORD_AUDIO);
                    }
                } else {
                    arrayList.add(MiniGamePermissions.CAMERA);
                }
            }
        }
        requestMglPermission(arrayList, responder);
    }
}
