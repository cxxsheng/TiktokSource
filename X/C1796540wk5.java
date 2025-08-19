package X;

import com.bytedance.bdp.app.interactgame.biz.api.CreateLiveInteractButtonApiHandler;
import com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796540wk5 implements IApiHandlerFetcher {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        apiName.getClass();
        switch (apiName.hashCode()) {
            case -1938696700:
                if (!apiName.equals("operateLiveInteractiveButton")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity = C1796550wk6.LJ;
                return new AbstractC1796460wjx(iApiRuntime, apiInfoEntity) { // from class: X.0wk1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wjx
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                C1796470wjy c1796470wjy = new C1796470wjy(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796470wjy.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1796500wk1 c1796500wk1 = (C1796500wk1) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                JSONObject jSONObject = c1796470wjy.LJFF;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                jSONObject.put("text", c1796470wjy.LIZLLL);
                                jSONObject.put("image", c1796470wjy.LJ);
                                NativeViewManager nativeViewManager = (NativeViewManager) c1796500wk1.LIZ.getService(NativeViewManager.class);
                                String str = c1796470wjy.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
                                String str2 = c1796470wjy.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.buttonId");
                                nativeViewManager.operateNativeView(str, str2, jSONObject, new ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError>() { // from class: X.0wjl
                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                    public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> operateResult) {
                                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                        callbackInternalError("operate button fail");
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                    public final void onSuccess(SandboxJsonObject sandboxJsonObject) {
                                        SandboxJsonObject data = sandboxJsonObject;
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        callbackOk(data);
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                    public final void onBusinessError(Enum r5, ExtendDataFetchResult operateResult) {
                                        NativeViewManager.NativeViewError failType = (NativeViewManager.NativeViewError) r5;
                                        Intrinsics.checkNotNullParameter(failType, "failType");
                                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                        int i = C1796330wjk.LIZ[failType.ordinal()];
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i == 3) {
                                                    callbackInternalError("operate value error");
                                                    return;
                                                }
                                                return;
                                            } else {
                                                C1796500wk1 c1796500wk12 = c1796500wk1;
                                                c1796500wk12.callbackData(AbsApiHandler.Companion.buildParamInvalid(c1796500wk12.getApiName(), "type"));
                                                return;
                                            }
                                        }
                                        C1796500wk1 c1796500wk13 = c1796500wk1;
                                        c1796500wk13.callbackData(AbsApiHandler.Companion.buildParamInvalid(c1796500wk13.getApiName(), "buttonId"));
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                    }
                };
            case -1706616436:
                if (!apiName.equals("createLiveInteractiveButton")) {
                    return null;
                }
                return new CreateLiveInteractButtonApiHandler(iApiRuntime, C1796550wk6.LIZLLL);
            case -1507856263:
                if (!apiName.equals("payGameDiamonds")) {
                    return null;
                }
                return new C1796570wk8(iApiRuntime, C1796550wk6.LIZ);
            case -1006171601:
                if (!apiName.equals("createCanvasSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity2 = C1796550wk6.LJI;
                return new AbstractC473000IZz(iApiRuntime, apiInfoEntity2) { // from class: X.0IZy
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        InteractViewService interactViewService = (InteractViewService) this.LIZ.getService(InteractViewService.class);
                        int viewHeight = interactViewService.getViewHeight();
                        int viewWidth = interactViewService.getViewWidth();
                        String sonicViewIdOrNull = interactViewService.getSonicViewIdOrNull();
                        if (sonicViewIdOrNull != null) {
                            C473010Ia0 c473010Ia0 = new C473010Ia0();
                            c473010Ia0.LIZ.put("height", Integer.valueOf(viewHeight));
                            c473010Ia0.LIZ.put("width", Integer.valueOf(viewWidth));
                            c473010Ia0.LIZ.put("sonicId", sonicViewIdOrNull);
                            return buildOkResult(c473010Ia0.LIZ);
                        }
                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "", 20000, 99, "D").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n            //获取到的Soni…alidSonicView()\n        }");
                        return apiCallbackDataBuild;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity2);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
                    }
                };
            case 465084304:
                if (!apiName.equals("operateInteractiveButton")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity3 = C1796550wk6.LIZJ;
                return new AbstractC1796450wjw(iApiRuntime, apiInfoEntity3) { // from class: X.0wk0
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity3) { // from class: X.0wjw
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1796480wjz c1796480wjz = new C1796480wjz(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796480wjz.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1796490wk0 c1796490wk0 = (C1796490wk0) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                JSONObject jSONObject = c1796480wjz.LIZLLL;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                NativeViewManager nativeViewManager = (NativeViewManager) c1796490wk0.LIZ.getService(NativeViewManager.class);
                                String str = c1796480wjz.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
                                String str2 = c1796480wjz.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.buttonId");
                                nativeViewManager.operateNativeView(str, str2, jSONObject, new ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError>() { // from class: X.0wjn
                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                    public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> operateResult) {
                                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                        callbackInternalError("operate button fail");
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                    public final void onSuccess(SandboxJsonObject sandboxJsonObject) {
                                        SandboxJsonObject data = sandboxJsonObject;
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        callbackOk(data);
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                    public final void onBusinessError(Enum r7, ExtendDataFetchResult operateResult) {
                                        NativeViewManager.NativeViewError failType = (NativeViewManager.NativeViewError) r7;
                                        Intrinsics.checkNotNullParameter(failType, "failType");
                                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                        int i = C1796350wjm.LIZ[failType.ordinal()];
                                        if (i != 1) {
                                            if (i == 2) {
                                                C1796490wk0 c1796490wk02 = c1796490wk0;
                                                c1796490wk02.callbackData(ApiCallbackData.Builder.createFail(c1796490wk02.getApiName(), "no button found", 21100, 1, "D").build());
                                                return;
                                            }
                                            return;
                                        }
                                        callbackInternalError("operate type error");
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity3);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity3, "apiInfoEntity");
                    }
                };
            case 541681965:
                if (!apiName.equals("createLoadSubPackageTask")) {
                    return null;
                }
                return new CreateLoadSubPkgTaskHandler(iApiRuntime, C1796550wk6.LJFF);
            case 1133307672:
                if (!apiName.equals("createInteractiveButton")) {
                    return null;
                }
                return new C1794710wh8(iApiRuntime, C1796550wk6.LIZIZ);
            default:
                return null;
        }
    }
}
