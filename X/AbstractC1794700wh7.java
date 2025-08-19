package X;

import android.app.Activity;
import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.live.BdpLiveService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0wh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1794700wh7 extends AbsSyncApiHandler {
    public final BdpAppContext LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        InteractButton.TYPE typeValueOf;
        final C1794720wh9 c1794720wh9 = new C1794720wh9(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1794720wh9.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        final C1794710wh8 c1794710wh8 = (C1794710wh8) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            String str = c1794720wh9.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.usage");
            String upperCase = str.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            typeValueOf = InteractButton.TYPE.valueOf(upperCase);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.api.CreateInteractiveButtonApiHandler", "hapi", "java/lang/Exception", ProfileManager.VERSION);
            typeValueOf = InteractButton.TYPE.UNKNOWN;
        }
        if (typeValueOf == InteractButton.TYPE.UNKNOWN) {
            return c1794710wh8.buildInternalError("");
        }
        if (((NativeViewManager) c1794710wh8.LIZ.getService(NativeViewManager.class)).checkInteractButtonExist(typeValueOf)) {
            return ApiCallbackData.Builder.createFail(c1794710wh8.getApiName(), "only one instance can exist for this type", 21101, 2, "D").build();
        }
        if (!((BdpLiveService) BdpManager.getInst().getService(BdpLiveService.class)).checkMediaPermission(typeValueOf.getValue())) {
            return ApiCallbackData.Builder.createFail(c1794710wh8.getApiName(), "no media permission", 21100, 1, "U").build();
        }
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        String str2 = c1794720wh9.LIZIZ;
        int iHashCode = str2.hashCode();
        if (iHashCode != -1367751899) {
            if (iHashCode == 108103 && str2.equals("mic")) {
                linkedHashSet.add("android.permission.RECORD_AUDIO");
            }
        } else if (str2.equals("camera")) {
            linkedHashSet.add("android.permission.CAMERA");
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c1794710wh8.buildInternalError("");
        if (linkedHashSet.isEmpty()) {
            objectRef.element = c1794710wh8.LIZ(c1794720wh9);
        } else {
            if (c1794710wh8.LIZ.getCurrentActivity() == null) {
                objectRef.element = c1794710wh8.buildInternalError("activity is null");
            }
            BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
            Activity currentActivity = c1794710wh8.LIZ.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            bdpPermissionService.requestPermissions(currentActivity, linkedHashSet, new PermissionRequestAction() { // from class: X.0wh6
                /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public final void onGranted() {
                    objectRef.element = c1794710wh8.LIZ(c1794720wh9);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public final void onDenied(List<BdpPermissionResult> permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    objectRef.element = c1794710wh8.buildAuthDeny();
                }
            });
        }
        return (ApiCallbackData) objectRef.element;
    }

    public AbstractC1794700wh7(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
