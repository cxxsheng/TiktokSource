package X;

import android.os.Build;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import java.util.LinkedHashSet;
import org.json.JSONObject;

/* renamed from: X.0x4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809350x4k extends AbstractC1809320x4h {
    public C1809350x4k(final IApiRuntime iApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0x4h
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                ApiCallbackData apiCallbackData = new C1809390x4o(apiInvokeInfo).LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C1809350x4k c1809350x4k = (C1809350x4k) this;
                DownloadService downloadService = (DownloadService) c1809350x4k.LIZ.getService(DownloadService.class);
                if (downloadService != null && downloadService.isSupported()) {
                    DownloadModel downloadModelFromJson = DownloadModel.fromJson(apiInvokeInfo.getJsonParams().toJson());
                    BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
                    if ((Build.VERSION.SDK_INT < 33 || BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion < 33) && !bdpPermissionService.hasPermission(c1809350x4k.LIZ.getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
                        linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
                        ((AuthorizationService) c1809350x4k.LIZ.getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(linkedHashSet, new C1809330x4i(c1809350x4k, apiInvokeInfo, downloadService, downloadModelFromJson), "bpea-miniapp_createDxppTaskApiHandler_permission");
                        return;
                    }
                    downloadService.createDownloadTask(downloadModelFromJson, new C1809340x4j(c1809350x4k, apiInvokeInfo, downloadModelFromJson));
                    return;
                }
                c1809350x4k.callbackFeatureNotSupport();
            }

            {
                super(iApiRuntime, apiInfoEntity);
                this.LIZ = iApiRuntime.getAppContext();
            }
        };
    }

    public final void onDxppTaskStateChanged(ApiInvokeInfo apiInvokeInfo, String str, String str2, JSONObject jSONObject) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        C1809440x4t c1809440x4t = new C1809440x4t();
        c1809440x4t.LIZ.put("guid", str);
        c1809440x4t.LIZ.put("state", str2);
        c1809440x4t.LIZ.put("data", jSONObject);
        apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onDxppTaskStateChange", new BdpCpApiInvokeParam(c1809440x4t.LIZ)).build());
    }
}
