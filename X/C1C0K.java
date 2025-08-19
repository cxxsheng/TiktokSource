package X;

import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.ParamCheckModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C0K, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0K extends AbstractC2227201BzX {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1C0K(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.1BzX
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
                ApiCallbackData apiCallbackData = new C2395061Iib(apiInvokeInfo).LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                final C1C0K c1c0k = (C1C0K) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                AdSiteService adSiteService = (AdSiteService) c1c0k.LIZ.getService(AdSiteService.class);
                if (!adSiteService.isSupportDxppManager()) {
                    c1c0k.callbackFeatureNotSupport();
                    return;
                }
                JSONObject json = apiInvokeInfo.getJsonParams().toJson();
                ParamCheckModel paramCheckModelCheckParams = AdSiteDxppModel.checkParams(json);
                if (paramCheckModelCheckParams != null) {
                    if (paramCheckModelCheckParams.required) {
                        AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                        String apiName = c1c0k.getApiName();
                        String str = paramCheckModelCheckParams.name;
                        Intrinsics.checkNotNullExpressionValue(str, "invalidResult.name");
                        c1c0k.callbackData(companion.buildParamsIsRequired(apiName, str));
                        return;
                    }
                    AbsApiHandler.Companion companion2 = AbsApiHandler.Companion;
                    String apiName2 = c1c0k.getApiName();
                    String str2 = paramCheckModelCheckParams.name;
                    Intrinsics.checkNotNullExpressionValue(str2, "invalidResult.name");
                    String simpleName = paramCheckModelCheckParams.type.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "invalidResult.type.simpleName");
                    c1c0k.callbackData(companion2.buildParamTypeInvalid(apiName2, str2, simpleName));
                    return;
                }
                AdSiteDxppModel model = AdSiteDxppModel.fromJson(json);
                Intrinsics.checkNotNullExpressionValue(model, "model");
                adSiteService.subscribeAppAd(model, new AdSiteDxppListener() { // from class: X.1909
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onDownloadFailure() {
                        c1c0k.LIZ(apiInvokeInfo, "download_failed");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onDownloadFinished() {
                        c1c0k.LIZ(apiInvokeInfo, "download_finished");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onDownloadStart() {
                        c1c0k.LIZ(apiInvokeInfo, "download_start");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onIdle() {
                        c1c0k.LIZ(apiInvokeInfo, "idle");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onInstalled() {
                        c1c0k.LIZ(apiInvokeInfo, "installed");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onDownloadPaused(long j, long j2) {
                        c1c0k.LIZIZ(apiInvokeInfo, "download_paused", j, j2);
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener
                    public final void onDownloading(long j, long j2) {
                        c1c0k.LIZIZ(apiInvokeInfo, "download_active", j, j2);
                    }
                }, new AdSiteCallback<Object>() { // from class: X.1BzZ
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                    public final void onSuccess(Object obj) {
                        c1c0k.callbackOk();
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                    public final void onFailure(int i, String str3, Throwable th) {
                        if (i != -2) {
                            if (i != -1) {
                                if (th != null) {
                                    c1c0k.callbackNativeException(th);
                                    return;
                                } else {
                                    c1c0k.callbackUnknownError("subscribeAppAd");
                                    return;
                                }
                            }
                            c1c0k.callbackFeatureNotSupport();
                            return;
                        }
                        c1c0k.callbackInternalError("ipc failure");
                    }
                });
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void LIZ(ApiInvokeInfo apiInvokeInfo, String str) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        C1C0M c1c0m = new C1C0M();
        c1c0m.LIZ.put("appad", apiInvokeInfo.getJsonParams().toJson());
        c1c0m.LIZ.put("status", str);
        c1c0m.LIZ.put("message", "success");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onDxppAdStatusChange", new BdpCpApiInvokeParam(c1c0m.LIZ)).build());
    }

    public final void LIZIZ(ApiInvokeInfo apiInvokeInfo, String str, long j, long j2) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        C1C0M c1c0m = new C1C0M();
        c1c0m.LIZ.put("appad", apiInvokeInfo.getJsonParams().toJson());
        c1c0m.LIZ.put("status", str);
        c1c0m.LIZ.put("total_bytes", Long.valueOf(j));
        c1c0m.LIZ.put("current_bytes", Long.valueOf(j2));
        c1c0m.LIZ.put("message", "success");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onDxppAdStatusChange", new BdpCpApiInvokeParam(c1c0m.LIZ)).build());
    }
}
