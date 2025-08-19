package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.bdp.app.miniapp.se.facialverify.OnePixelFacialVerifyActivity;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494010JIu {
    public final BdpAppContext LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public C0JIY LJ;

    public C494010JIu(final BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
        new AbstractC494050JIy(bdpAppContext) { // from class: X.0JIx
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new AbsNetRequester(bdpAppContext) { // from class: X.0JIy
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(bdpAppContext);
                        Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                    }
                };
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
            }
        };
    }

    public final void LIZ(final Activity activity) {
        AuthorizeManager authorizeManager = ((AuthorizationService) this.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("name", null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniAppPermissions.FACIAL_VERIFY);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(11);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName("FacialVerify");
        builder.setNeedAuthPrivacyScopes(arrayList2);
        builder.setExtraData(sandboxJsonObject);
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: X.0JIv
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult appPermissionResult) {
                BdpLogger.i("AppAuthorizeCallback", "permission denied");
                C0JIY c0jiy = this.LIZIZ.LJ;
                if (c0jiy != null) {
                    c0jiy.LIZ(2200, null, "");
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                BdpLogger.i("AppAuthorizeCallback", "permission denied");
                if (this.LIZIZ.LJ != null) {
                    if (extendDataFetchResult.isPrivacyScopeBeyondError()) {
                        this.LIZIZ.LJ.LIZ(2202, null, "");
                    } else if (extendDataFetchResult.isPrivacyAuthDeny()) {
                        this.LIZIZ.LJ.LIZ(2204, null, "");
                    } else {
                        this.LIZIZ.LJ.LIZ(2200, null, "");
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult appPermissionResult) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("AppAuthorizeCallback", "auth pass,start do facial verify");
                }
                BdpLogger.i("AppAuthorizeCallback", "onGranted startFaceLive called");
                final C494010JIu c494010JIu = this.LIZIZ;
                Activity activity2 = activity;
                c494010JIu.getClass();
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, c494010JIu.LIZJ);
                map.put("ticket", c494010JIu.LIZIZ);
                map.put(Constants.APP_ID, c494010JIu.LIZLLL);
                map.put("mode", "0");
                Intent intent = new Intent(activity2, (Class<?>) OnePixelFacialVerifyActivity.class);
                intent.putExtra("dataMap", map);
                new BdpActivityResultRequest(activity2).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: X.0JIw
                    /* JADX WARN: Removed duplicated region for block: B:102:0x0148  */
                    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
                    /* JADX WARN: Removed duplicated region for block: B:109:0x0164  */
                    /* JADX WARN: Removed duplicated region for block: B:110:0x0168  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
                    @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onActivityResult(int r11, int r12, android.content.Intent r13) {
                        /*
                            Method dump skipped, instructions count: 396
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C494030JIw.onActivityResult(int, int, android.content.Intent):void");
                    }
                });
            }
        }, null);
    }
}
