package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0x4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809380x4n {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1809380x4n(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        boolean z = apiInvokeInfo.getParam("id", Long.class) instanceof Long;
        Object param = apiInvokeInfo.getParam("guid", String.class);
        if (!(param instanceof String)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "guid");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "guid", "String");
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
        Object param3 = apiInvokeInfo.getParam("pkg_name", String.class);
        if (!(param3 instanceof String)) {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "pkg_name");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "pkg_name", "String");
            }
        }
        boolean z2 = apiInvokeInfo.getParam("icon", String.class) instanceof String;
        Object param4 = apiInvokeInfo.getParam("download_url", String.class);
        if (!(param4 instanceof String)) {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "download_url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "download_url", "String");
            }
        }
        boolean z3 = apiInvokeInfo.getParam("backup_urls", JSONArray.class) instanceof JSONArray;
        boolean z4 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class) instanceof JSONObject;
        Object param5 = apiInvokeInfo.getParam("operation", String.class);
        if (param5 instanceof String) {
            this.LIZIZ = (String) param5;
        } else {
            if (param5 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operation");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operation", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("resume") && !this.LIZIZ.equals("pause") && !this.LIZIZ.equals("cancel")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operation");
        }
    }
}
