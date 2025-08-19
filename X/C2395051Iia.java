package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.1Iia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2395051Iia {
    public final ApiCallbackData LIZ;

    public C2395051Iia(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("cid", Long.class);
        if (!(param instanceof Long)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cid");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cid", "Long");
            }
        }
        Object param2 = apiInvokeInfo.getParam("app_name", String.class);
        if (!(param2 instanceof String)) {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "app_name");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "app_name", "String");
            }
        }
        Object param3 = apiInvokeInfo.getParam(Constants.PACKAGE_NAME, String.class);
        if (!(param3 instanceof String)) {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, Constants.PACKAGE_NAME);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, Constants.PACKAGE_NAME, "String");
            }
        }
        boolean z = apiInvokeInfo.getParam("source_avatar", String.class) instanceof String;
        Object param4 = apiInvokeInfo.getParam("download_url", String.class);
        if (!(param4 instanceof String)) {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "download_url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "download_url", "String");
            }
        }
        boolean z2 = apiInvokeInfo.getParam("open_url", String.class) instanceof String;
        boolean z3 = apiInvokeInfo.getParam("quick_app_url", String.class) instanceof String;
        boolean z4 = apiInvokeInfo.getParam("micro_app_url", String.class) instanceof String;
        boolean z5 = apiInvokeInfo.getParam("web_url", String.class) instanceof String;
        boolean z6 = apiInvokeInfo.getParam("web_title", String.class) instanceof String;
        boolean z7 = apiInvokeInfo.getParam("auto_open", Integer.class) instanceof Integer;
        boolean z8 = apiInvokeInfo.getParam("download_mode", Integer.class) instanceof Integer;
        boolean z9 = apiInvokeInfo.getParam("log_extra", JSONObject.class) instanceof JSONObject;
        boolean z10 = apiInvokeInfo.getParam("event_tag", String.class) instanceof String;
        boolean z11 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class) instanceof JSONObject;
    }
}
