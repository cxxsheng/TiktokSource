package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.frontendapiinterface.ApiCallResult;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.event.ApiInvokeEventHelper;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JQ4, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JQ4 implements WebEventCallback {
    public int call;
    public String mApiName;
    public BdpAppContext mAppContext;
    public String mArgs;
    public int mCallBackId;
    public long mInvokeTime;
    public WebViewManager.IRender mRender;

    public abstract String act();

    public boolean canOverride() {
        return true;
    }

    public final String getApiName() {
        return this.mApiName;
    }

    public final BdpAppContext getAppContext() {
        return this.mAppContext;
    }

    public final void callbackOk() {
        invokeHandler(makeOkMsg());
    }

    public final String makeOkMsg() {
        return ApiCallResult.Builder.createOk(this.mApiName).build().toString();
    }

    public final String buildFeatureNotSupport() {
        return CallbackDataHelper.buildFeatureNotSupport(this.mApiName).toString();
    }

    public final String buildPrivacyAuthDeny() {
        return CallbackDataHelper.buildPrivacyAuthDeny(this.mApiName).toString();
    }

    public final String buildPrivacyScopeBeyond() {
        return CallbackDataHelper.buildPrivacyScopeBeyond(this.mApiName).toString();
    }

    public final String buildSystemAuthDeny() {
        return CallbackDataHelper.buildSystemAuthDeny(this.mApiName).toString();
    }

    public final String buildUserAuthDeny() {
        return CallbackDataHelper.buildAuthDeny(this.mApiName).toString();
    }

    public final void callbackAppUnSupportFeature() {
        callbackFail("feature is not supported in app", 87, "D");
    }

    public final void callbackFailInternalError(String str) {
        invokeHandler(buildInternalError(str));
    }

    public final void callbackFailNativeException(Throwable th) {
        invokeHandler(buildNativeException(th));
    }

    public static String buildFeatureNotSupport(String str) {
        return CallbackDataHelper.buildFeatureNotSupport(str).toString();
    }

    public static String buildPrivacyAuthDeny(String str) {
        return CallbackDataHelper.buildPrivacyAuthDeny(str).toString();
    }

    public static String buildPrivacyScopeBeyond(String str) {
        return CallbackDataHelper.buildPrivacyScopeBeyond(str).toString();
    }

    public static String buildSystemAuthDeny(String str) {
        return CallbackDataHelper.buildSystemAuthDeny(str).toString();
    }

    public static String buildUserAuthDeny(String str) {
        return CallbackDataHelper.buildAuthDeny(str).toString();
    }

    public final String buildInternalError(String str) {
        return CallbackDataHelper.buildInternalError(this.mApiName, str).toString();
    }

    public final String buildNativeException(Throwable th) {
        return CallbackDataHelper.buildNativeException(this.mApiName, th).toString();
    }

    public final void callbackAppUnSupportFeature(int i) {
        callbackFail(i, 10301, "feature is not supported in app", 87, "D");
    }

    public final void callbackFail(Throwable th) {
        invokeHandler(makeFailMsg(th));
    }

    public final void callbackFail(String str) {
        invokeHandler(makeFailMsg(str));
    }

    public final String makeOkMsg(JSONObject jSONObject) {
        ApiCallResult.Builder builderCreateOk = ApiCallResult.Builder.createOk(this.mApiName);
        builderCreateOk.responseData(jSONObject);
        return builderCreateOk.build().toString();
    }

    @Override // com.tt.option.ext.WebEventCallback
    public JSONObject buildErrorMsg(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, buildErrorMsg(this.mApiName, str));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.opt1.ext2.web88", "buerms", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @Override // com.tt.option.ext.WebEventCallback
    public void invokeHandler(String str) {
        if (this.mRender != null) {
            ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.mAppContext, this.mApiName, true, "webview", this.mInvokeTime, 0L, new JsonBuilder(str).build());
            if (BdpApiOptAb.isHitNoCallbackOpt(this.mApiName)) {
                return;
            }
            ((WebViewManager) getAppContext().getService(WebViewManager.class)).invokeHandler(this.mRender.getWebViewId(), this.mCallBackId, str);
        }
    }

    public final String buildNativeException(String str) {
        return makeFailMsg(str, 92, "F");
    }

    public final String makeFailMsg(Throwable th) {
        ApiCallResult.Builder builderCreateFail = ApiCallResult.Builder.createFail(this.mApiName);
        builderCreateFail.extraInfo(th);
        return builderCreateFail.build().toString();
    }

    public final String makeFailMsg(String str) {
        ApiCallResult.Builder builderCreateFail = ApiCallResult.Builder.createFail(this.mApiName);
        builderCreateFail.extraInfo(str);
        return builderCreateFail.build().toString();
    }

    public static String buildInternalError(String str, String str2) {
        return CallbackDataHelper.buildInternalError(str, str2).toString();
    }

    public static String buildNativeException(String str, Throwable th) {
        return CallbackDataHelper.buildNativeException(str, th).toString();
    }

    public final String buildErrorMsg(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String buildNativeException(String str, String str2) {
        return makeFailMsg(str, str2, 92, "F");
    }

    public final String makeFailMsg(JSONObject jSONObject, String str) {
        ApiCallResult.Builder builderCreateFail = ApiCallResult.Builder.createFail(this.mApiName);
        builderCreateFail.responseData(jSONObject);
        builderCreateFail.extraInfo(str);
        return builderCreateFail.build().toString();
    }

    public final void callbackFail(String str, int i, String str2) {
        invokeHandler(makeFailMsg(str, i, str2));
    }

    public final String makeFailMsg(String str, int i, String str2) {
        return ApiCallbackData.Builder.createFail(this.mApiName, str, 0, i, str2).build().toString();
    }

    public final void callbackFail(int i, int i2, String str) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", Integer.valueOf(i));
        jsonBuilder.put("errNo", Integer.valueOf(i2));
        invokeHandler(makeFailMsg(jsonBuilder.build(), str));
    }

    public final void callbackFail(int i, String str, String str2) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errorCode", Integer.valueOf(i));
        jsonBuilder.put("errorType", str2);
        invokeHandler(makeFailMsg(jsonBuilder.build(), str));
    }

    public final String makeFailMsg(String str, int i, int i2, String str2) {
        return ApiCallbackData.Builder.createFail(this.mApiName, str, i, i2, str2).build().toString();
    }

    public static String makeFailMsg(String str, String str2, int i, String str3) {
        return ApiCallbackData.Builder.createFail(str, str2, 0, i, str3).build().toString();
    }

    public final void callbackFail(int i, int i2, String str, String str2) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errNo", Integer.valueOf(i));
        jsonBuilder.put("errorCode", Integer.valueOf(i2));
        jsonBuilder.put("errorType", str2);
        invokeHandler(makeFailMsg(jsonBuilder.build(), str));
    }

    public final String makeMsg(boolean z, JSONObject jSONObject, String str, Throwable th) {
        if (z) {
            ApiCallResult.Builder builderCreateOk = ApiCallResult.Builder.createOk(this.mApiName);
            if (!TextUtils.isEmpty(str)) {
                builderCreateOk.extraInfo(str);
            } else if (th != null) {
                builderCreateOk.extraInfo(th);
            }
            builderCreateOk.responseData(jSONObject);
            return builderCreateOk.build().toString();
        }
        ApiCallResult.Builder builderCreateFail = ApiCallResult.Builder.createFail(this.mApiName);
        if (!TextUtils.isEmpty(str)) {
            builderCreateFail.extraInfo(str);
        } else if (th != null) {
            builderCreateFail.extraInfo(th);
        }
        builderCreateFail.responseData(jSONObject);
        return builderCreateFail.build().toString();
    }

    public final void callbackFail(int i, int i2, String str, int i3, String str2) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", Integer.valueOf(i));
        jsonBuilder.put("errNo", Integer.valueOf(i2));
        jsonBuilder.put("errorCode", Integer.valueOf(i3));
        jsonBuilder.put("errorType", str2);
        invokeHandler(makeFailMsg(jsonBuilder.build(), str));
    }

    public final String apply(BdpAppContext bdpAppContext, String str, WebViewManager.IRender iRender, String str2, int i, long j) {
        this.mAppContext = bdpAppContext;
        this.mApiName = str;
        this.mArgs = str2;
        this.mCallBackId = i;
        this.mRender = iRender;
        this.mInvokeTime = j;
        return act();
    }
}
