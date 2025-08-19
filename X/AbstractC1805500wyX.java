package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.ad.AdApiService;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1805500wyX extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackData = new C1805210wy4(apiInvokeInfo).LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C1805570wye c1805570wye = (C1805570wye) this;
        final MiniAppAdModel miniAppAdModel = new MiniAppAdModel(apiInvokeInfo.getJsonParams().toString());
        miniAppAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: X.0wya
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public final void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                String strOptString;
                int iOptInt;
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                C1805580wyf c1805580wyf = new C1805580wyf();
                c1805580wyf.LIZ.put("adUnitId", str);
                c1805580wyf.LIZ.put("state", str2);
                c1805580wyf.LIZ.put("data", jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onVideoAdStateChange", new BdpCpApiInvokeParam(c1805580wyf.LIZ)).build());
                if ("error".equals(str2)) {
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("errCode");
                        strOptString = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                    } else {
                        strOptString = "none";
                        iOptInt = 0;
                    }
                    ((AdEventService) BdpManager.getInst().getService(AdEventService.class)).invalidAdUnitid(c1805570wye.LIZ, "video1", str, iOptInt, strOptString);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adUnitId:");
                    sb.append(str);
                    sb.append(", errCode:");
                    sb.append(iOptInt);
                    sb.append(", errMsg:");
                    sb.append(strOptString);
                    BdpLogger.e("OperateVideoAdApiHandler", "onAdStateChange", StringBuilderCache.release(sb));
                }
            }
        });
        ((AdApiService) c1805570wye.LIZ.getService(AdApiService.class)).operateVideoAd(miniAppAdModel, new AdCallback() { // from class: X.0wyY
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                C1805570wye c1805570wye2 = c1805570wye;
                c1805570wye2.callbackData(ApiCallbackData.Builder.createFail(c1805570wye2.getApiName(), "context exception", 21300, 91, "F").build());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() throws JSONException {
                miniAppAdModel.onAdError(1003, "feature is not supported in app", 87, "D");
                callbackFeatureNotSupport();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(String str) {
                callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported(String str) throws JSONException {
                miniAppAdModel.onAdError(1003, "feature is not supported in app", 87, "D");
                callbackFeatureNotSupport();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, String str, Throwable th, int i2, String str2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errCode", i);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.ad.OperateVideoAdApiHandler$2", "ofai1", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1805570wye c1805570wye2 = c1805570wye;
                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(c1805570wye2.getApiName(), str, 21101, i2, str2);
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("data", jSONObject);
                builderCreateFail.responseData(sandboxJsonObject);
                c1805570wye2.callbackData(builderCreateFail.build());
            }
        });
    }

    public AbstractC1805500wyX(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
